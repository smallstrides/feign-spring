package cn.smallstrides.feign.spring.maycur;

import cn.smallstrides.feign.spring.*;
import cn.smallstrides.feign.spring.authentication.*;
import cn.smallstrides.feign.spring.maycur.platform.formsubtype.model.PlatformFormSubTypeRequest;
import cn.smallstrides.feign.spring.maycur.reimburse.model.ReimburseImportRequest;
import cn.smallstrides.feign.spring.maycur.sign.model.SmartSignQueryRequest;
import feign.*;
import feign.codec.*;
import java.lang.reflect.InvocationHandler;
import java.util.concurrent.TimeUnit;
import org.springframework.context.annotation.Bean;

/**
 * Shared codec and transport policy with no account-specific authentication beans.
 *
 * @author smallstrides
 */
public class MaycurBusinessConfiguration {
  /**
   * @return business decoder preserving NACK details
   */
  @Bean
  public Decoder maycurDecoder() {
    return new MaycurResponseDecoder();
  }

  /**
   * @return encoder rejecting conflicting account components before authentication
   */
  @Bean
  public Encoder maycurEncoder() {
    HttpMessageConverterCodec codec = new HttpMessageConverterCodec();
    return (body, type, template) -> {
      if (body instanceof PlatformFormSubTypeRequest)
        ((PlatformFormSubTypeRequest) body).validate();
      if (body instanceof SmartSignQueryRequest) ((SmartSignQueryRequest) body).validate();
      if (body instanceof ReimburseImportRequest) {
        ReimburseImportRequest request = (ReimburseImportRequest) body;
        if (request.getPayerAccount() != null
            && request.getCollectionSchedule() != null
            && !request.getCollectionSchedule().isEmpty()) {
          throw new IllegalArgumentException(
              "Root payerAccount cannot be combined with collectionSchedule");
        }
      }
      codec.encode(body, type, template);
    };
  }

  /**
   * @return final builder policy disabling retries and redirects while preserving injected logging
   */
  @Bean
  public FeignBuilderCustomizer maycurPolicy() {
    return builder ->
        builder
            .retryer(Retryer.NEVER_RETRY)
            .options(options())
            .invocationHandlerFactory(
                (target, dispatch) -> {
                  InvocationHandler handler =
                      new InvocationHandlerFactory.Default().create(target, dispatch);
                  return (proxy, method, args) -> {
                    try {
                      return handler.invoke(proxy, method, args);
                    } catch (DecodeException failure) {
                      if (failure.getCause() instanceof MaycurException) throw failure.getCause();
                      throw new MaycurException("INVALID_RESPONSE", null);
                    } catch (EncodeException failure) {
                      if (failure.getCause() instanceof IllegalArgumentException)
                        throw failure.getCause();
                      throw failure;
                    } catch (MaycurException failure) {
                      throw failure;
                    } catch (FeignException failure) {
                      throw new MaycurException(
                          failure.status() >= 200 && failure.status() < 300
                              ? "RESPONSE_READ_ERROR"
                              : "HTTP_" + failure.status(),
                          null);
                    }
                  };
                });
  }

  /** Creates bounded request options and rejects credential-bearing redirects. */
  private static Request.Options options() {
    return new Request.Options(10, TimeUnit.SECONDS, 30, TimeUnit.SECONDS, false);
  }
}
