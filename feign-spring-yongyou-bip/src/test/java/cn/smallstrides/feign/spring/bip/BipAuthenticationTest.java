package cn.smallstrides.feign.spring.bip;

import static org.junit.Assert.*;

import java.nio.charset.StandardCharsets;
import java.security.*;
import java.security.spec.MGF1ParameterSpec;
import java.util.Base64;
import javax.crypto.Cipher;
import javax.crypto.spec.OAEPParameterSpec;
import javax.crypto.spec.PSource;
import org.junit.Test;

/**
 * Checks BIP compatibility through independent legacy vectors and server-side decryption.
 *
 * @author smallstrides
 */
public class BipAuthenticationTest {
  /** The source helper computed this fixed salted signature for synthetic Unicode input. */
  @Test
  public void matchesLegacySaltedSignature() {
    assertEquals(
        "1bb44794b410ef845960e51e9212d77b8bf10e775b4ba569185bcee91507eb42",
        BipCryptography.sign("client-local{\"text\":\"测试\"}public-key-local", "public-key-local"));
  }

  /** A server decrypts each OAEP block independently, verifying the legacy 117-byte boundaries. */
  @Test
  public void encryptsRsaUsingLegacyChunkBoundaries() throws Exception {
    KeyPairGenerator generator = KeyPairGenerator.getInstance("RSA");
    generator.initialize(2048);
    KeyPair keys = generator.generateKeyPair();
    String publicKey = Base64.getEncoder().encodeToString(keys.getPublic().getEncoded());
    String input = String.join("", java.util.Collections.nCopies(90, "密钥-local"));
    byte[] encrypted = Base64.getDecoder().decode(BipCryptography.encrypt(publicKey, input));
    byte[] plain = input.getBytes(StandardCharsets.UTF_8);
    assertEquals((plain.length + 116) / 117 * 256, encrypted.length);
    java.io.ByteArrayOutputStream output = new java.io.ByteArrayOutputStream();
    Cipher cipher = Cipher.getInstance("RSA/ECB/OAEPWithSHA-256AndMGF1Padding");
    cipher.init(
        Cipher.DECRYPT_MODE,
        keys.getPrivate(),
        new OAEPParameterSpec(
            "SHA-256", "MGF1", MGF1ParameterSpec.SHA256, PSource.PSpecified.DEFAULT));
    for (int start = 0; start < encrypted.length; start += 256)
      output.write(cipher.doFinal(encrypted, start, 256));
    assertArrayEquals(plain, output.toByteArray());
  }
}
