package cn.smallstrides.feign.spring.bip;

import java.io.ByteArrayOutputStream;
import java.nio.charset.StandardCharsets;
import java.security.*;
import java.security.spec.*;
import java.util.Base64;
import javax.crypto.Cipher;
import javax.crypto.spec.OAEPParameterSpec;
import javax.crypto.spec.PSource;

/**
 * Implements the existing source protocol without changing its salted digest or RSA chunk layout.
 *
 * @author smallstrides
 */
public final class BipCryptography {
  private BipCryptography() {}

  /**
   * @param value exact source signing content
   * @param publicKey public-key text used by the legacy deterministic salt generator
   * @return lowercase salted SHA-256 hex
   */
  public static String sign(String value, String publicKey) {
    try {
      SecureRandom random = SecureRandom.getInstance("SHA1PRNG");
      random.setSeed(publicKey.getBytes(StandardCharsets.UTF_8));
      byte[] salt = new byte[16];
      random.nextBytes(salt);
      String text = value + Base64.getEncoder().encodeToString(salt);
      byte[] digest =
          MessageDigest.getInstance("SHA-256").digest(text.getBytes(StandardCharsets.UTF_8));
      StringBuilder hex = new StringBuilder(64);
      for (byte part : digest)
        hex.append(Character.forDigit((part >> 4) & 15, 16))
            .append(Character.forDigit(part & 15, 16));
      return hex.toString();
    } catch (GeneralSecurityException | IllegalArgumentException failure) {
      throw new BipException("SIGNING_FAILED", null);
    }
  }

  /**
   * @param publicKey Base64 X.509 RSA public key
   * @param text plaintext encoded as UTF-8
   * @return standard Base64 of concatenated RSA OAEP blocks
   */
  public static String encrypt(String publicKey, String text) {
    try {
      PublicKey key =
          KeyFactory.getInstance("RSA")
              .generatePublic(new X509EncodedKeySpec(Base64.getDecoder().decode(publicKey)));
      Cipher cipher = Cipher.getInstance("RSA/ECB/OAEPWithSHA-256AndMGF1Padding");
      cipher.init(
          Cipher.ENCRYPT_MODE,
          key,
          new OAEPParameterSpec(
              "SHA-256", "MGF1", MGF1ParameterSpec.SHA256, PSource.PSpecified.DEFAULT));
      byte[] bytes = text.getBytes(StandardCharsets.UTF_8);
      ByteArrayOutputStream encrypted = new ByteArrayOutputStream();
      for (int start = 0; start < bytes.length; start += 117) {
        byte[] block = cipher.doFinal(bytes, start, Math.min(117, bytes.length - start));
        encrypted.write(block, 0, block.length);
      }
      return Base64.getEncoder().encodeToString(encrypted.toByteArray());
    } catch (GeneralSecurityException | IllegalArgumentException failure) {
      throw new BipException("ENCRYPTION_FAILED", null);
    }
  }
}
