package cn.smallstrides.feign.spring.aliyun;

import feign.RequestInterceptor;
import feign.RequestTemplate;
import java.io.UnsupportedEncodingException;
import java.net.URI;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.TreeMap;
import java.util.UUID;
import java.util.function.Supplier;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

/**
 * Signs Alibaba Cloud requests with ACS3.
 *
 * @author smallstrides
 */
public class ACS3AuthRequestInterceptor implements RequestInterceptor {
  private static final String ALGORITHM = "ACS3-HMAC-SHA256";
  private final Supplier<AliYunProperties> propertiesSupplier;

  /**
   * Creates an interceptor with fixed credentials.
   *
   * @param properties outbound Alibaba Cloud credentials
   */
  public ACS3AuthRequestInterceptor(AliYunProperties properties) {
    Objects.requireNonNull(properties, "properties");
    this.propertiesSupplier = () -> properties;
  }

  /**
   * Looks up credentials by configuration ID for each request to allow credential renewal.
   *
   * @param configNo credential configuration ID
   * @param dao credential lookup
   */
  public ACS3AuthRequestInterceptor(String configNo, AliYunPropertiesDao dao) {
    Objects.requireNonNull(dao, "dao");
    requireText(configNo, "configNo");
    this.propertiesSupplier = () -> dao.aliYunProperties(configNo);
  }

  /**
   * Adds ACS3 authorization after parameter binding and body encoding.
   *
   * @param template request template; timestamps and nonces are regenerated on retry
   * @throws IllegalArgumentException if credentials, API metadata, or the endpoint are invalid
   * @throws IllegalStateException if a signing algorithm is unavailable
   */
  @Override
  public void apply(RequestTemplate template) {
    AliYunProperties properties = loadProperties();
    URI uri = resolveRequestUri(template);
    prepareSigningHeaders(template, uri, properties.securityToken());
    signRequest(template, uri, properties);
  }

  /**
   * Loads and validates credentials for this attempt without caching expired temporary credentials.
   */
  private AliYunProperties loadProperties() {
    AliYunProperties properties =
        Objects.requireNonNull(propertiesSupplier.get(), "AliYunProperties");
    requireText(properties.accessKeyId(), "accessKeyId");
    requireText(properties.accessKeySecret(), "accessKeySecret");
    return properties;
  }

  /** Resolves relative request paths against the Feign target, preserving its path prefix. */
  private static URI resolveRequestUri(RequestTemplate template) {
    String url = template.url();
    if (!url.startsWith("http://") && !url.startsWith("https://")) {
      if (template.feignTarget() == null) {
        throw new IllegalArgumentException("Signing requires an absolute URL or a Feign target");
      }
      url = template.feignTarget().url() + url;
    }
    URI uri = URI.create(url);
    if (uri.getHost() == null || uri.getUserInfo() != null) {
      throw new IllegalArgumentException("Signing requires a valid HTTP endpoint");
    }
    return uri;
  }

  /**
   * Sets signing headers and replaces the timestamp, nonce, and security token for each attempt.
   */
  private static void prepareSigningHeaders(
      RequestTemplate template, URI uri, String securityToken) {
    normalizeApiHeader(template, "x-acs-action", "Action");
    normalizeApiHeader(template, "x-acs-version", "Version");
    setHeader(template, "host", uri.getRawAuthority());
    setHeader(template, "x-acs-date", Instant.now().truncatedTo(ChronoUnit.SECONDS).toString());
    setHeader(template, "x-acs-signature-nonce", UUID.randomUUID().toString());
    replaceSecurityToken(template, securityToken);
  }

  /**
   * Maps the Action and Version declarations parsed by the contract to ACS3 headers.
   *
   * <p>Reads the original metadata template so runtime headers cannot replace required declarations
   * and retries can still resolve removed aliases.
   */
  private static void normalizeApiHeader(RequestTemplate template, String name, String alias) {
    String value = requireMappingHeader(template, alias);
    setHeader(template, name, value);
    template.removeHeader(alias);
  }

  /** Reads a required mapping header and identifies missing or blank declarations. */
  private static String requireMappingHeader(RequestTemplate template, String name) {
    String value =
        template.methodMetadata() == null
            ? null
            : header(template.methodMetadata().template(), name);
    if (value == null || value.trim().isEmpty()) {
      throw new IllegalArgumentException(
          "Mapping annotation headers must declare a non-blank " + name + "=value");
    }
    return value;
  }

  /** Replaces the STS token and removes stale tokens when switching to permanent credentials. */
  private static void replaceSecurityToken(RequestTemplate template, String token) {
    template.removeHeader("x-acs-security-token");
    if (token != null && !token.isEmpty()) {
      setHeader(template, "x-acs-security-token", token);
    }
  }

  /** Signs the payload digest and canonical request, then sets the authorization header. */
  private static void signRequest(RequestTemplate template, URI uri, AliYunProperties properties) {
    try {
      String payloadHash = hashPayload(template);
      Map<String, String> headers = collectSigningHeaders(template);
      String signedHeaders = String.join(";", headers.keySet());
      String canonicalRequest = buildCanonicalRequest(template, uri, headers, payloadHash);
      String signature = calculateSignature(canonicalRequest, properties.accessKeySecret());
      setHeader(
          template,
          "Authorization",
          buildAuthorization(properties.accessKeyId(), signedHeaders, signature));
    } catch (GeneralSecurityException e) {
      throw new IllegalStateException("Failed to sign Aliyun request", e);
    }
  }

  /** Hashes the encoded payload, using an empty byte array when no body is present. */
  private static String hashPayload(RequestTemplate template) throws GeneralSecurityException {
    String hash = sha256(template.body() == null ? new byte[0] : template.body());
    setHeader(template, "x-acs-content-sha256", hash);
    return hash;
  }

  /** Collects signed headers using lowercase names in sorted order. */
  private static Map<String, String> collectSigningHeaders(RequestTemplate template) {
    Map<String, String> headers = new TreeMap<>();
    template
        .headers()
        .forEach(
            (name, values) -> {
              String lower = name.toLowerCase(Locale.ROOT);
              if (isSigningHeader(lower)) {
                headers.put(lower, normalizeHeaderValues(values));
              }
            });
    return headers;
  }

  /** Selects Host, Content-Type, and x-acs- headers for ACS3 signing. */
  private static boolean isSigningHeader(String name) {
    return name.equals("host") || name.equals("content-type") || name.startsWith("x-acs-");
  }

  /** Trims header values and joins repeated values with commas. */
  private static String normalizeHeaderValues(Collection<String> values) {
    List<String> trimmed = new ArrayList<>();
    values.forEach(value -> trimmed.add(value.trim()));
    return String.join(",", trimmed);
  }

  /** Joins the six ACS3 canonical request fields with newline separators. */
  private static String buildCanonicalRequest(
      RequestTemplate template, URI uri, Map<String, String> headers, String payloadHash) {
    return String.join(
        "\n",
        template.method(),
        canonicalPath(uri.getRawPath()),
        canonicalQuery(uri.getRawQuery()),
        canonicalHeaders(headers),
        String.join(";", headers.keySet()),
        payloadHash);
  }

  /**
   * Terminates each canonical header with a newline, leaving a blank line before signed header
   * names.
   */
  private static String canonicalHeaders(Map<String, String> headers) {
    StringBuilder result = new StringBuilder();
    headers.forEach((name, value) -> result.append(name).append(':').append(value).append('\n'));
    return result.toString();
  }

  /**
   * Normalizes path segments without double encoding, preserving separators and trailing slashes.
   */
  private static String canonicalPath(String path) {
    if (path == null || path.isEmpty()) {
      return "/";
    }
    String[] segments = path.split("/", -1);
    for (int i = 0; i < segments.length; i++) {
      segments[i] = encode(decode(segments[i]));
    }
    return String.join("/", segments);
  }

  /** Hashes the canonical request with SHA-256 and signs it with the access key secret. */
  private static String calculateSignature(String canonicalRequest, String secret)
      throws GeneralSecurityException {
    String stringToSign =
        ALGORITHM + "\n" + sha256(canonicalRequest.getBytes(StandardCharsets.UTF_8));
    Mac mac = Mac.getInstance("HmacSHA256");
    mac.init(new SecretKeySpec(secret.getBytes(StandardCharsets.UTF_8), "HmacSHA256"));
    return hex(mac.doFinal(stringToSign.getBytes(StandardCharsets.UTF_8)));
  }

  /**
   * Formats the access key ID, signed header names, and hexadecimal signature as ACS3
   * authorization.
   */
  private static String buildAuthorization(String keyId, String signedHeaders, String signature) {
    return ALGORITHM
        + " Credential="
        + keyId
        + ",SignedHeaders="
        + signedHeaders
        + ",Signature="
        + signature;
  }

  /** Normalizes and sorts query pairs, preserving repeated parameters and empty values. */
  private static String canonicalQuery(String query) {
    if (query == null || query.isEmpty()) {
      return "";
    }
    List<String> pairs = new ArrayList<>();
    for (String parameter : query.split("&", -1)) {
      String[] pair = parameter.split("=", 2);
      pairs.add(encode(decode(pair[0])) + "=" + (pair.length == 1 ? "" : encode(decode(pair[1]))));
    }
    Collections.sort(pairs);
    return String.join("&", pairs);
  }

  /**
   * Applies RFC 3986 UTF-8 encoding: spaces become %20, asterisks are encoded, and tildes are
   * preserved.
   */
  private static String encode(String value) {
    try {
      return URLEncoder.encode(value, "UTF-8")
          .replace("+", "%20")
          .replace("*", "%2A")
          .replace("%7E", "~");
    } catch (UnsupportedEncodingException e) {
      throw new IllegalStateException(e);
    }
  }

  /**
   * Decodes percent escapes while preserving literal plus signs instead of treating them as spaces.
   */
  private static String decode(String value) {
    try {
      return URLDecoder.decode(value.replace("+", "%2B"), "UTF-8");
    } catch (UnsupportedEncodingException e) {
      throw new IllegalStateException(e);
    }
  }

  /** Returns the first case-insensitive header value, or null if absent. */
  private static String header(RequestTemplate template, String name) {
    for (Map.Entry<String, Collection<String>> entry : template.headers().entrySet()) {
      if (entry.getKey().equalsIgnoreCase(name) && !entry.getValue().isEmpty()) {
        return entry.getValue().iterator().next();
      }
    }
    return null;
  }

  /** Replaces header values so retries do not append duplicate signing headers. */
  private static void setHeader(RequestTemplate template, String name, String value) {
    template.removeHeader(name);
    template.header(name, value);
  }

  /** Validates required text and returns the original value, naming the field on failure. */
  private static String requireText(String value, String name) {
    if (value == null || value.trim().isEmpty()) {
      throw new IllegalArgumentException(name + " must not be blank");
    }
    return value;
  }

  /** Returns the SHA-256 digest as lowercase hexadecimal. */
  private static String sha256(byte[] bytes) throws GeneralSecurityException {
    return hex(MessageDigest.getInstance("SHA-256").digest(bytes));
  }

  /** Encodes bytes as lowercase hexadecimal, preserving leading zeroes. */
  private static String hex(byte[] bytes) {
    char[] digits = "0123456789abcdef".toCharArray();
    StringBuilder result = new StringBuilder(bytes.length * 2);
    for (byte value : bytes) {
      result.append(digits[(value & 0xff) >>> 4]).append(digits[value & 0x0f]);
    }
    return result.toString();
  }
}
