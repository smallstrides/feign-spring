/*
 * Copyright 2002-present the original author or authors.
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *      https://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 *
 * Modified for feign-spring: package/module adaptation and Java 8 / Spring 5.3 support.
 */

package cn.smallstrides.feign.spring;

import feign.RequestTemplate;
import feign.Response;
import feign.codec.Decoder;
import feign.codec.EncodeException;
import feign.codec.Encoder;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.PushbackInputStream;
import java.lang.reflect.Type;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.springframework.core.io.InputStreamResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpInputMessage;
import org.springframework.http.HttpOutputMessage;
import org.springframework.http.MediaType;
import org.springframework.http.converter.GenericHttpMessageConverter;
import org.springframework.http.converter.HttpMessageConverter;
import org.springframework.http.converter.ResourceHttpMessageConverter;
import org.springframework.lang.Nullable;
import org.springframework.util.Assert;
import org.springframework.util.StreamUtils;

/**
 * Encode and decode Feign messages using Spring HTTP message converters.
 *
 * <p>Resource responses handled by the resource converter are buffered in memory, including {@link
 * InputStreamResource}, so they remain readable after Feign closes the HTTP response. This codec
 * does not provide streaming downloads.
 *
 * @author Spring Framework Contributors
 * @author smallstrides
 * @since 1.0
 */
public class HttpMessageConverterCodec implements Encoder, Decoder {

  /** Immutable ordered converter list; the first converter supporting a payload handles it. */
  private final List<HttpMessageConverter<?>> converters;

  /**
   * Create a codec with byte array, UTF-8 string, and resource converters. A Jackson JSON converter
   * is added when Jackson is present.
   *
   * @since 1.0
   */
  public HttpMessageConverterCodec() {
    this(defaultConverters());
  }

  /**
   * Create a codec with an explicit ordered list of converters. The list is copied; converter
   * instances are shared and must support concurrent client calls.
   *
   * @param converters nonempty ordered converter list
   * @throws IllegalArgumentException if the list is null or empty
   * @since 1.0
   */
  public HttpMessageConverterCodec(List<HttpMessageConverter<?>> converters) {
    Assert.notEmpty(converters, "Message converters must not be empty");
    this.converters = Collections.unmodifiableList(new ArrayList<>(converters));
  }

  private static List<HttpMessageConverter<?>> defaultConverters() {
    List<HttpMessageConverter<?>> converters = new ArrayList<>();
    converters.add(new org.springframework.http.converter.ByteArrayHttpMessageConverter());
    converters.add(
        new org.springframework.http.converter.StringHttpMessageConverter(StandardCharsets.UTF_8));
    converters.add(new ResourceHttpMessageConverter());
    if (org.springframework.util.ClassUtils.isPresent(
        "com.fasterxml.jackson.databind.ObjectMapper",
        HttpMessageConverterCodec.class.getClassLoader())) {
      converters.add(
          new org.springframework.http.converter.json.MappingJackson2HttpMessageConverter());
    }
    return converters;
  }

  /**
   * Encode a non-null body with the first compatible converter and update template headers. A null
   * value leaves the template unchanged.
   *
   * @param value request body, or null
   * @param bodyType declared body type, including generic arguments
   * @param template mutable request template receiving the body and converter headers
   * @throws EncodeException if no converter supports the body or writing fails with an I/O error
   */
  @Override
  @SuppressWarnings("unchecked")
  public void encode(Object value, Type bodyType, RequestTemplate template) {
    // Feign may invoke the encoder with null for an explicitly optional request body.
    if (value == null) {
      return;
    }
    HttpHeaders headers = new HttpHeaders();
    template.headers().forEach((name, values) -> headers.put(name, new ArrayList<>(values)));
    MediaType contentType = headers.getContentType();
    ByteArrayOutputStream bytes = new ByteArrayOutputStream();
    HttpOutputMessage message =
        new HttpOutputMessage() {
          @Override
          public OutputStream getBody() {
            return bytes;
          }

          @Override
          public HttpHeaders getHeaders() {
            return headers;
          }
        };
    try {
      for (HttpMessageConverter<?> candidate : this.converters) {
        if (candidate instanceof GenericHttpMessageConverter<?>
            && ((GenericHttpMessageConverter<?>) candidate)
                .canWrite(bodyType, value.getClass(), contentType)) {
          ((GenericHttpMessageConverter<Object>) candidate)
              .write(value, bodyType, contentType, message);
        } else if (candidate.canWrite(value.getClass(), contentType)) {
          ((HttpMessageConverter<Object>) candidate).write(value, contentType, message);
        } else {
          continue;
        }
        // A converter can set headers such as Content-Type. Replace the template values.
        headers.forEach(
            (name, values) -> {
              template.removeHeader(name);
              template.header(name, values);
            });
        template.body(bytes.toByteArray(), StandardCharsets.UTF_8);
        return;
      }
    } catch (IOException ex) {
      throw new EncodeException("Could not encode request body", ex);
    }
    throw new EncodeException("No message converter for " + bodyType);
  }

  /**
   * Decode the response using the first compatible converter.
   *
   * <p>Absent content types are treated as application/octet-stream. Response body ownership
   * remains with the caller; this method does not explicitly close its stream.
   *
   * @param response response whose body is consumed
   * @param type requested Java result type
   * @return decoded value, or null for an absent or empty body or HTTP 204/205
   * @throws IOException if reading fails or no converter supports the result type
   */
  @Override
  public @Nullable Object decode(Response response, Type type) throws IOException {
    if (response.body() == null || response.status() == 204 || response.status() == 205) {
      return null;
    }
    HttpHeaders headers = new HttpHeaders();
    response.headers().forEach((name, values) -> headers.put(name, new ArrayList<>(values)));
    MediaType contentType = headers.getContentType();
    if (contentType == null) {
      contentType = MediaType.APPLICATION_OCTET_STREAM;
    }
    // Probe the stream for an empty body without consuming bytes the converter needs.
    PushbackInputStream body = new PushbackInputStream(response.body().asInputStream());
    int firstByte = body.read();
    if (firstByte == -1) {
      return null;
    }
    body.unread(firstByte);
    HttpInputMessage message =
        new HttpInputMessage() {
          @Override
          public InputStream getBody() {
            return body;
          }

          @Override
          public HttpHeaders getHeaders() {
            return headers;
          }
        };
    for (HttpMessageConverter<?> candidate : this.converters) {
      if (candidate instanceof GenericHttpMessageConverter<?>
          && ((GenericHttpMessageConverter<?>) candidate).canRead(type, null, contentType)) {
        return ((GenericHttpMessageConverter<?>) candidate).read(type, null, message);
      }
      if (type instanceof Class<?> && candidate.canRead((Class<?>) type, contentType)) {
        Class<?> bodyClass = (Class<?>) type;
        @SuppressWarnings("unchecked")
        HttpMessageConverter<Object> converter = (HttpMessageConverter<Object>) candidate;
        Object decoded = converter.read(bodyClass, message);
        if (candidate instanceof ResourceHttpMessageConverter
            && decoded instanceof InputStreamResource) {
          InputStreamResource resource = (InputStreamResource) decoded;
          // Feign closes the HTTP response after decoding; detach this resource from its stream.
          byte[] content = StreamUtils.copyToByteArray(resource.getInputStream());
          return new InputStreamResource(new ByteArrayInputStream(content)) {
            @Override
            public String getFilename() {
              return resource.getFilename();
            }
          };
        }
        return decoded;
      }
    }
    throw new IOException("No message converter for " + type);
  }
}
