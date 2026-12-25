package cn.smallstrides.feign.spring.bip;

import cn.smallstrides.feign.spring.bip.supplychain.purchase.requisition.model.PurchaseRequisitionSaveResponse;
import com.fasterxml.jackson.databind.*;
import feign.*;
import feign.codec.*;
import java.io.*;
import java.lang.reflect.*;
import java.nio.charset.StandardCharsets;

/**
 * Serializes JSON once for signing and decodes complete, precisely typed source envelopes.
 *
 * @author smallstrides
 */
public final class BipCodec implements Encoder, Decoder {
  private final ObjectMapper mapper =
      new ObjectMapper().enable(DeserializationFeature.USE_BIG_DECIMAL_FOR_FLOATS);

  @Override
  public void encode(Object body, Type type, RequestTemplate template) {
    try {
      template.removeHeader("Content-Type");
      template.header("Content-Type", "application/json;charset=UTF-8");
      template.body(mapper.writeValueAsBytes(body), StandardCharsets.UTF_8);
    } catch (IOException failure) {
      throw new BipException("ENCODING_FAILED", null);
    }
  }

  @Override
  public Object decode(Response response, Type type) throws IOException {
    JsonNode envelope = read(response);
    boolean requisition = type == PurchaseRequisitionSaveResponse.class;
    if (!requisition && envelope != null && envelope.isTextual() && "true".equals(envelope.textValue())) {
      com.fasterxml.jackson.databind.node.ObjectNode synthetic = mapper.createObjectNode();
      synthetic.put("success", true);
      synthetic.put("code", "1000000000");
      synthetic.putNull("data");
      envelope = synthetic;
    }
    JavaType target = mapper.constructType(type);
    boolean login =
        target
            .containedTypeOrUnknown(0)
            .hasRawClass(cn.smallstrides.feign.spring.bip.login.model.BipLoginResult.class);
    if (envelope == null || !envelope.isObject()) throw new BipException("INVALID_RESPONSE", null);
    String code = envelope.path("code").asText();
    if (!envelope.path("success").asBoolean()
        || !("1000000000".equals(code) || (requisition && "1".equals(code))))
      throw new BipException(
          login ? "LOGIN_REJECTED" : envelope.path("code").asText("INVALID_RESPONSE"),
          login ? null : envelope);
    try {
      return mapper.readerFor(target).readValue(envelope);
    } catch (IOException invalid) {
      throw new BipException("INVALID_RESPONSE", null);
    }
  }

  /** Reads JSON independently of mislabeled media types and suppresses raw parser excerpts. */
  private JsonNode read(Response response) {
    if (response.body() == null) throw new BipException("EMPTY_RESPONSE", null);
    try (InputStream stream = response.body().asInputStream()) {
      return mapper.readTree(stream);
    } catch (com.fasterxml.jackson.core.JsonProcessingException invalid) {
      throw new BipException("INVALID_JSON_RESPONSE", null);
    } catch (IOException failure) {
      throw new BipException("RESPONSE_READ_ERROR", null);
    }
  }
}
