package cn.smallstrides.feign.spring.bip;

import cn.smallstrides.feign.spring.FeignBuilderCustomizer;
import feign.*;
import feign.codec.*;
import java.util.concurrent.TimeUnit;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.*;

/**
 * Common stateless JSON, logging and no-retry transport policy; it owns no account credentials.
 *
 * @author smallstrides
 */
public class BipTransportConfiguration {
  /**
   * @return one codec bean serving both roles without duplicate runtime types
   */
  @Bean
  public BipCodec bipCodec() {
    return new BipCodec();
  }

  /**
   * @return redacting application-owned SLF4J logger
   */
  @Bean
  public Logger bipLogger() {
    return new BipSlf4jLogger();
  }

  /**
   * @param level NONE, BASIC, HEADERS or FULL
   * @return configured detail resolved at proxy construction
   */
  @Bean
  public Logger.Level bipLogLevel(@Value("${bip.logging.level:NONE}") String level) {
    return Logger.Level.valueOf(level.trim().toUpperCase(java.util.Locale.ROOT));
  }

  /**
   * @return HTTP error decoder retaining business diagnostics without attaching the raw request
   */
  @Bean
  public ErrorDecoder bipErrorDecoder() {
    return (method, response) -> {
      com.fasterxml.jackson.databind.JsonNode details = null;
      if (!response.request().url().contains("/opm/accesstoken") && response.body() != null) {
        try (java.io.InputStream stream = response.body().asInputStream()) {
          details = new com.fasterxml.jackson.databind.ObjectMapper().readTree(stream);
        } catch (java.io.IOException invalid) {
          /* Keep status without exposing raw response text. */
        }
      }
      return new BipException("HTTP_" + response.status(), details);
    };
  }

  /**
   * @param enabled explicit activation, including clients registered without package scanning
   * @return bounded, no-redirect transport which never automatically replays a business write
   */
  @Bean
  public FeignBuilderCustomizer bipPolicy(@Value("${bip.enable:false}") boolean enabled) {
    if (!enabled) throw new IllegalStateException("BIP clients require bip.enable=true");
    return builder ->
        builder
            .retryer(Retryer.NEVER_RETRY)
            .options(new Request.Options(10, TimeUnit.SECONDS, 180, TimeUnit.SECONDS, false))
            .invocationHandlerFactory(
                (target, dispatch) -> {
                  java.lang.reflect.InvocationHandler handler =
                      new InvocationHandlerFactory.Default().create(target, dispatch);
                  return (proxy, method, args) -> {
                    try {
                      return handler.invoke(proxy, method, args);
                    } catch (BipException failure) {
                      throw failure;
                    } catch (DecodeException failure) {
                      if (failure.getCause() instanceof BipException) throw failure.getCause();
                      throw new BipException("INVALID_RESPONSE", null);
                    } catch (FeignException failure) {
                      throw new BipException(
                          failure.status() >= 200 && failure.status() < 300
                              ? "RESPONSE_READ_ERROR"
                              : "HTTP_" + failure.status(),
                          null);
                    }
                  };
                });
  }
}
