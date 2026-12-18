# Feign Spring

[Chinese](README.zh-CN.md) · [Local demo](feign-spring-demo/README.md) · [Alibaba Cloud demo](feign-spring-aliyun-demo/README.md) · [Contributing](CONTRIBUTING.md)

Maintained by **Small Strides** · [GitHub](https://github.com/smallstrides) · Domain: `smallstrides.cn`

Declarative HTTP clients for Spring, built on OpenFeign. Define an interface with Spring MVC annotations, explicitly register it, and inject the generated client. The core works in plain Spring without Spring Cloud or Spring Boot runtime dependencies.

This is an independent community project. It is not an official Spring, OpenFeign, or Alibaba Cloud module. The project repository is [smallstrides/feign-spring](https://github.com/smallstrides/feign-spring).

## Modules

| Module | Purpose | Artifact |
| --- | --- | --- |
| feign-spring | Spring registration, MVC contract, converters, isolated client configuration | Library, sources, Javadoc |
| feign-spring-aliyun | ACS3 signing, logging, ECS DescribeRegions | Library, sources, Javadoc |
| feign-spring-demo | Local downstream and facade in one Spring Boot process | Standard JAR, IDE entry point |
| feign-spring-aliyun-demo | HTTP facade and explicit real-cloud verification | Executable Boot JAR |
| feign-spring-maycur | Maycur authentication and reimbursement import | Library |

The empty marketplace prototype is excluded from the build. The security-group prototype is experimental and not part of the supported client surface.

## Compatibility

| Component | Baseline |
| --- | --- |
| Java | 8 minimum; CI matrix: 8 and 17 |
| Spring Framework | 5.3.39 |
| OpenFeign | 13.15 |
| Jackson | 2.13.5 |
| Demo applications | Each module owns its Boot version; both currently use 2.7.18 |
| Build | Gradle Wrapper 8.7 |
| Maven group / Java prefix | cn.smallstrides |

The supported generation is Spring 5 / Boot 2. Spring 6/7 and Boot 3/4 are not claimed to work. Review dependency suitability for your deployment. Service discovery, load balancing, fallbacks, reactive APIs, automatic refresh, multipart upload, and credential lifecycle management are outside this release.

## Build and use locally

For local development, build and install the libraries from the project root:

```sh
./gradlew clean build
./gradlew :feign-spring:publishToMavenLocal :feign-spring-aliyun:publishToMavenLocal
```

Add the local Maven repository when using locally installed artifacts. A Maven application can use:

```xml
<dependency>
    <groupId>cn.smallstrides</groupId>
    <artifactId>feign-spring</artifactId>
    <version>1.0.0-SNAPSHOT</version>
</dependency>
```

Gradle applications should add `mavenLocal()` and `implementation 'cn.smallstrides:feign-spring:1.0.0-SNAPSHOT'`.

```java
import cn.smallstrides.feign.spring.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "users", url = "${users.url}", path = "/api/users")
public interface UserClient {
  @GetMapping("/{id}")
  User getUser(@PathVariable("id") Long id);
}
```

```java
import cn.smallstrides.feign.spring.EnableFeignClients;
import org.springframework.context.annotation.Configuration;

@Configuration
@EnableFeignClients(clients = UserClient.class)
public class ClientConfiguration {}
```

Supply your own `User` model and `users.url`, such as `http://127.0.0.1:8080`. Inject `UserClient` through a constructor. In Boot use application properties; in plain Spring register a property source. Registration is explicit: clients are not automatically scanned unless enabled.

## Client configuration

Use `@FeignClient(configuration = ClientConfiguration.class)` to customize one client's child context. Clients with different configurations must use distinct `contextId` values. Configuration beans can select transport, timeout options, encoder/decoder, error decoder, logger/log level, retryer, request interceptors, capabilities, and builder customizers.

Use `inheritParentConfiguration = false` to prevent inheriting application beans when isolation is required. Property resolution remains available. Client contexts are lazy and close with the application. Automatic retries are disabled unless explicitly configured.

The MVC contract supports mapping paths, HTTP methods, consumes/produces values, static headers/query conditions, path/query/header/cookie arguments, and request bodies. `@ModelAttribute` expands a query object using Feign's field encoder; `@Param` aliases map Java fields to remote names and null fields are omitted. It does not implement full MVC server binding or enforce every required/default annotation flag.

Message converters support text, bytes, resources, JSON, and generic return types. Resource responses are buffered for correct lifetime after response closure; this is not a streaming guarantee.

## ECS DescribeRegions

Use `cn.smallstrides:feign-spring-aliyun:1.0.0-SNAPSHOT` for the cloud integration; it exports the core dependency. Provide an `AliYunProperties` bean and `aliyun.enable=true` in your application environment. Keep credentials external.

```java
import cn.smallstrides.feign.spring.aliyun.ecs.describeregions.DescribeRegionsApi;
import cn.smallstrides.feign.spring.aliyun.ecs.describeregions.request.DescribeRegionsRequest;
import cn.smallstrides.feign.spring.aliyun.ecs.describeregions.response.DescribeRegionsResponse;

DescribeRegionsRequest request = new DescribeRegionsRequest();
request.setInstanceChargeType("PostPaid");
request.setResourceType("instance");
request.setAcceptLanguage("en-US");
DescribeRegionsResponse response = api.describeRegions(request);
```

Here `api` is an injected, explicitly enabled `DescribeRegionsApi`. `api.describeRegions()` uses server defaults. Action and Version must be declared in the mapping annotation; the signer rejects missing declarations. Permanent credentials and optional STS tokens are supported. See the [cloud demo](feign-spring-aliyun-demo/README.md) for complete configuration and live verification.

## Demonstrations

The local demo needs no external backend or cloud credentials. Start `cn.smallstrides.feign.demo.FeignDemoApplication` from an IDE using the module runtime classpath; it listens on port 8081.

```sh
curl http://localhost:8081/demo/users/1
```

For the cloud demo, first configure `ALIBABA_CLOUD_ACCESS_KEY_ID`, `ALIBABA_CLOUD_ACCESS_KEY_SECRET`, and, for STS, `ALIBABA_CLOUD_SECURITY_TOKEN` in the launching process environment.

```sh
./gradlew :feign-spring-aliyun-demo:bootRun
curl 'http://localhost:8182/demo/aliyun/regions?acceptLanguage=en-US'
```

Or explicitly run one real cloud call and exit:

```sh
./gradlew :feign-spring-aliyun-demo:verifyDescribeRegions
```

Normal builds and tests do not invoke this task.

## Logging

```properties
aliyun.logging.level=FULL
logging.level.cn.smallstrides.feign.spring.aliyun.http=DEBUG
```

Detail levels: NONE (default), BASIC, HEADERS, FULL. `ALIYUN_LOGGING_LEVEL` is also supported by the demo. Detail is injected at client creation and changes require restart; this is not runtime refresh. SLF4J emits at DEBUG and the application supplies its backend. Sensitive authorization, STS, and cookie headers are filtered. URL/body values are not redacted or truncated; choose detailed logging accordingly.

## Verification

```sh
./gradlew clean build coverageReport
./gradlew verifyConsumer
```

Library coverage reports are generated under each library's `build/reports/jacoco/test/`. Coverage measures executed behavior and is not a guarantee of correctness; no arbitrary percentage gate is configured. The verifyConsumer task publishes both libraries to a temporary local repository and compiles/runs a plain Spring consumer using only the cloud artifact and its published transitive dependencies. It uses synthetic credentials and an in-memory response, not a cloud account.

Automatic style checks remain disabled. Manual formatting is available with `./gradlew formatJava` on JDK 17. Published libraries include binary, source, and Javadoc artifacts plus license/provenance metadata.

## Release and provenance

See [CONTRIBUTING.md](CONTRIBUTING.md) for contribution and release instructions, [NOTICE](NOTICE) for source attribution, and [SECURITY.md](SECURITY.md) for private vulnerability reporting. The only Chinese project document is the root [README.zh-CN.md](README.zh-CN.md); localized test data is intentionally preserved.

Questions and reproducible bugs belong in [GitHub Issues](https://github.com/smallstrides/feign-spring/issues). Include library, Java, and Spring versions, a minimal reproduction, and the failing command. English and Chinese reports are welcome; no SLA or fixed release schedule is offered.

[Maycur development and usage](feign-spring-maycur/README.md)
