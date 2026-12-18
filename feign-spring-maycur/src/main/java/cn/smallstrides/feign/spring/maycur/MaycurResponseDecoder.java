package cn.smallstrides.feign.spring.maycur;

import cn.smallstrides.feign.spring.HttpMessageConverterCodec;
import cn.smallstrides.feign.spring.maycur.platform.formsubtype.model.PlatformFormSubTypeResponse;
import cn.smallstrides.feign.spring.maycur.platform.login.model.PlatformAuthorizeResponse;
import cn.smallstrides.feign.spring.maycur.reimburse.model.ReimburseImportResponse;
import cn.smallstrides.feign.spring.maycur.sign.model.SmartSignQueryResponse;
import cn.smallstrides.feign.spring.maycur.thirdparty.model.ThirdPartyPlatformResponse;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import feign.Response;
import feign.codec.Decoder;
import java.io.IOException;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;

/**
 * Converts supported Maycur business envelopes into typed results or detailed exceptions.
 *
 * @author smallstrides
 */
public final class MaycurResponseDecoder implements Decoder {
  private final HttpMessageConverterCodec codec = new HttpMessageConverterCodec();
  private final ObjectMapper mapper =
      new ObjectMapper()
          .enable(com.fasterxml.jackson.databind.DeserializationFeature.USE_BIG_DECIMAL_FOR_FLOATS);

  @Override
  public Object decode(Response response, Type type) throws IOException {
    if (type instanceof ParameterizedType
        && ((ParameterizedType) type).getRawType() == MaycurResponse.class)
      return decodeEnterprise(readEnvelope(response), type);
    if (type != ReimburseImportResponse.class
        && type != SmartSignQueryResponse.class
        && type != ThirdPartyPlatformResponse.class
        && type != PlatformAuthorizeResponse.class
        && type != PlatformFormSubTypeResponse.class) return codec.decode(response, type);
    JsonNode envelope = readEnvelope(response);
    if (type == PlatformAuthorizeResponse.class) return decodePlatformAuthorization(envelope);
    if (type == PlatformFormSubTypeResponse.class) return decodePlatformFormSubtypes(envelope);
    if (type == SmartSignQueryResponse.class) return decodeSignQuery(envelope);
    if (type == ThirdPartyPlatformResponse.class) return decodePlatforms(envelope);
    if (envelope == null
        || !"ACK".equals(envelope.path("code").asText())
        || !envelope.path("success").asBoolean()) {
      throw new MaycurException(
          envelope == null ? "EMPTY_RESPONSE" : envelope.path("code").asText("INVALID_RESPONSE"),
          envelope);
    }
    JsonNode code = envelope.path("data");
    if (!code.isTextual() || code.asText().trim().isEmpty())
      throw new MaycurException("INVALID_RESPONSE", envelope);
    return new ReimburseImportResponse(code.asText());
  }

  /** Preserves each enterprise API's declared payload type instead of falling back to maps. */
  private Object decodeEnterprise(JsonNode envelope, Type type) {
    if (envelope == null
        || !envelope.isObject()
        || !"ACK".equals(envelope.path("code").asText())
        || envelope.path("success").isBoolean() && !envelope.path("success").asBoolean())
      throw new MaycurException(
          envelope == null ? "EMPTY_RESPONSE" : envelope.path("code").asText("INVALID_RESPONSE"),
          envelope);
    try {
      return mapper.readerFor(mapper.getTypeFactory().constructType(type)).readValue(envelope);
    } catch (java.io.IOException invalid) {
      throw new MaycurException("INVALID_RESPONSE", null);
    }
  }

  /** Separates numeric platform authorization codes from ACK/NACK business results. */
  private PlatformAuthorizeResponse decodePlatformAuthorization(JsonNode envelope) {
    if (envelope == null || !envelope.path("response_code").isIntegralNumber())
      throw new MaycurException("INVALID_PLATFORM_AUTH_RESPONSE", null);
    if (envelope.path("response_code").asInt() != 0) {
      com.fasterxml.jackson.databind.node.ObjectNode safe = mapper.createObjectNode();
      safe.set("response_code", envelope.path("response_code"));
      safe.set("response_message", envelope.path("response_message"));
      throw new MaycurException("PLATFORM_AUTH_" + envelope.path("response_code").asInt(), safe);
    }
    if (!envelope.path("data").isObject())
      throw new MaycurException("INVALID_PLATFORM_AUTH_RESPONSE", null);
    try {
      return mapper.treeToValue(envelope, PlatformAuthorizeResponse.class);
    } catch (JsonProcessingException invalid) {
      throw new MaycurException("INVALID_PLATFORM_AUTH_RESPONSE", null);
    }
  }

  /** Decodes the platform form-subtype endpoint's ACK envelope and page. */
  private PlatformFormSubTypeResponse decodePlatformFormSubtypes(JsonNode envelope) {
    if (envelope == null
        || !"ACK".equals(envelope.path("code").asText())
        || envelope.has("success") && !envelope.path("success").asBoolean())
      throw new MaycurException(
          envelope == null ? "EMPTY_RESPONSE" : envelope.path("code").asText("INVALID_RESPONSE"),
          envelope);
    JsonNode page = envelope.path("data");
    if (!page.isObject() || !page.path("hasNextPage").isBoolean() || !page.path("list").isArray())
      throw new MaycurException("INVALID_RESPONSE", envelope);
    try {
      return mapper.treeToValue(envelope, PlatformFormSubTypeResponse.class);
    } catch (JsonProcessingException invalid) {
      throw new MaycurException("INVALID_RESPONSE", null);
    }
  }

  /** Decodes all documented platform-list metadata while preserving business failures. */
  private ThirdPartyPlatformResponse decodePlatforms(JsonNode envelope) {
    if (envelope == null
        || !"ACK".equals(envelope.path("code").asText())
        || envelope.has("success") && !envelope.path("success").asBoolean()) {
      throw new MaycurException(
          envelope == null ? "EMPTY_RESPONSE" : envelope.path("code").asText("INVALID_RESPONSE"),
          envelope);
    }
    if (!envelope.path("data").isArray()) throw new MaycurException("INVALID_RESPONSE", envelope);
    try {
      return mapper.treeToValue(envelope, ThirdPartyPlatformResponse.class);
    } catch (JsonProcessingException invalidModel) {
      throw new MaycurException("INVALID_RESPONSE", null);
    }
  }

  /** Reads this JSON endpoint contract independently of inconsistent response media types. */
  private JsonNode readEnvelope(Response response) {
    if (response.body() == null) return null;
    try (java.io.InputStream input = response.body().asInputStream()) {
      return mapper.readTree(input);
    } catch (JsonProcessingException invalidJson) {
      // Parser exceptions can include response excerpts; do not retain them in the cause chain.
      throw new MaycurException("INVALID_JSON_RESPONSE", null);
    } catch (IOException readFailure) {
      throw new MaycurException("RESPONSE_READ_ERROR", null);
    }
  }

  /** Validates the query-specific envelope, which does not require a success flag. */
  private SmartSignQueryResponse decodeSignQuery(JsonNode envelope) throws IOException {
    if (envelope == null
        || !"ACK".equals(envelope.path("code").asText())
        || envelope.has("success") && !envelope.path("success").asBoolean()) {
      throw new MaycurException(
          envelope == null ? "EMPTY_RESPONSE" : envelope.path("code").asText("INVALID_RESPONSE"),
          envelope);
    }
    JsonNode data = envelope.path("data");
    if (!data.isObject() || !data.path("list").isArray() || !data.path("hasNextPage").isBoolean())
      throw new MaycurException("INVALID_RESPONSE", envelope);
    try {
      return mapper.treeToValue(envelope, SmartSignQueryResponse.class);
    } catch (JsonProcessingException invalidModel) {
      throw new MaycurException("INVALID_RESPONSE", null);
    }
  }
}
