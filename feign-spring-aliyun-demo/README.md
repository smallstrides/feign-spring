# Alibaba Cloud Spring Boot demo

This module applies the Spring Boot Gradle plugin and explicitly registers `DescribeRegionsApi`. The library uses direct HTTP clients with ACS3-HMAC-SHA256 signing rather than wrapping the Alibaba Cloud SDK transport; mapping declarations supply Action and Version. It provides HTTP and one-shot live-call entry points. The library itself does not depend on Spring Boot.

## Credentials

Supply `ALIBABA_CLOUD_ACCESS_KEY_ID` and `ALIBABA_CLOUD_ACCESS_KEY_SECRET` in the process environment. For STS credentials, also supply `ALIBABA_CLOUD_SECURITY_TOKEN`. No real defaults are included; missing values fail startup. Keep credentials outside Git and never pass them in a command that will be committed or logged.

## Start the HTTP server

```sh
./gradlew :feign-spring-aliyun-demo:bootRun
curl 'http://localhost:8182/demo/aliyun/regions?acceptLanguage=en-US&resourceType=instance'
```

The optional filters are `instanceChargeType`, `resourceType`, and `acceptLanguage`. The endpoint returns `DescribeRegionsResponse`.

## Explicit live verification

```sh
./gradlew :feign-spring-aliyun-demo:verifyDescribeRegions
```

This starts the Spring client context, calls the real ECS API, prints the request ID and regions, then exits. It is not part of normal tests or builds. IDE entry points are `cn.smallstrides.feign.aliyun.demo.AliYunDemoApplication` and `cn.smallstrides.feign.aliyun.demo.DescribeRegionsDemo`.

Build an executable application with `./gradlew :feign-spring-aliyun-demo:bootJar`. Run the resulting versioned JAR with `java -jar` and the same environment credentials.

The security-group client remains an unsupported prototype; marketplace support is not implemented.

## HTTP logging

```properties
aliyun.logging.level=FULL
logging.level.cn.smallstrides.feign.spring.aliyun.http=DEBUG
```

Detail levels are NONE (default), BASIC, HEADERS, and FULL. `ALIYUN_LOGGING_LEVEL` can supply the detail setting. It is injected when the client is created; restart after changing it. SLF4J output uses DEBUG.

Authorization, Proxy-Authorization, STS token, Cookie, and Set-Cookie headers are filtered. URL and body content are not redacted or truncated. Enable detailed logging only for suitable requests. The application selects the logging backend; the library does not install one.

Ordinary tests use synthetic credentials and in-memory responses to verify Spring configuration, signing, query binding, and decoding.
