# Feign Spring

[English](README.md) · [本地示例](feign-spring-demo/README.md) · [阿里云示例](feign-spring-aliyun-demo/README.md)

作者：**Small Strides** · [GitHub](https://github.com/smallstrides) · 域名：`smallstrides.cn`

基于 OpenFeign 的 Spring 声明式 HTTP 客户端。使用 Spring MVC 注解定义 Java 接口，显式注册后即可注入调用。核心库支持普通 Spring，不依赖 Spring Cloud，也不要求使用 Spring Boot。

本项目是独立社区项目，不是 Spring、OpenFeign 或阿里云官方模块。项目仓库为 [smallstrides/feign-spring](https://github.com/smallstrides/feign-spring)。

## 模块

| 模块 | 用途 | 产物 |
| --- | --- | --- |
| feign-spring | 客户端注册、MVC 契约、转换器、隔离配置 | 库、源码、Javadoc |
| feign-spring-aliyun | ACS3 签名、日志、ECS DescribeRegions | 库、源码、Javadoc |
| feign-spring-demo | 同进程本地 HTTP 调用示例 | 普通 JAR，通过 IDE 启动 |
| feign-spring-aliyun-demo | 阿里云 HTTP 示例与真实调用入口 | Spring Boot 可执行 JAR |
| feign-spring-maycur | 每刻接口认证与报销单导入 | Java 类库 |

空的 aliyun-market 原型不纳入构建。安全组接口仍为实验性占位代码，不属于承诺支持的接口。

## 兼容范围

- Java 8 起，CI 配置为 JDK 8 和 17。
- Spring Framework 5.3.39、OpenFeign 13.15、Jackson 2.13.5。
- 各 demo 在自己的 build.gradle 中管理 Spring Boot 版本，当前均为 2.7.18；构建使用 Gradle Wrapper 8.7。
- Maven groupId 和 Java 包名前缀统一为 `cn.smallstrides`。

当前支持 Spring 5 / Boot 2，不宣称兼容 Spring 6/7 或 Boot 3/4。依赖是否适合实际部署环境仍需评估。服务发现、负载均衡、熔断、fallback、响应式接口、自动刷新、multipart 上传及凭证生命周期管理不在本次发布范围内。

## 本地构建和引用

本地开发时，从项目根目录构建并安装到本地 Maven 仓库：

```sh
./gradlew clean build
./gradlew :feign-spring:publishToMavenLocal :feign-spring-aliyun:publishToMavenLocal
```

Maven 应用引用核心库：

```xml
<dependency>
    <groupId>cn.smallstrides</groupId>
    <artifactId>feign-spring</artifactId>
    <version>1.0.0-SNAPSHOT</version>
</dependency>
```

Gradle 应用需配置 `mavenLocal()`，再添加对应依赖。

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

定义自己的 User 模型，在 Spring 环境中设置 `users.url`，随后通过构造器注入 UserClient。Boot 应用可使用 application.properties；普通 Spring 应用提供属性源。未显式启用时不会自动注册客户端。

## 客户端配置

通过 `@FeignClient(configuration = ...)` 提供单独配置，不同配置使用不同 contextId。支持自定义 HTTP 传输、超时、编码解码器、错误解码器、日志、重试器、拦截器、Capability 和 BuilderCustomizer。

`inheritParentConfiguration=false` 可禁止继承应用中的 Bean，属性解析仍可用。客户端上下文延迟创建并随应用关闭。默认不自动重试。

MVC 契约支持请求映射、路径、查询、请求头、Cookie 和请求体。`@ModelAttribute` 将对象展开为查询参数，通过 `@Param` 指定远端字段名，空字段省略；它不是完整的 MVC 服务端绑定实现。转换器支持文本、字节、资源、JSON 和泛型响应；资源响应会缓冲，不承诺流式处理。

## 阿里云地域查询

引用 `cn.smallstrides:feign-spring-aliyun:1.0.0-SNAPSHOT`，该制品会导出核心库依赖。应用提供 AliYunProperties Bean，设置 `aliyun.enable=true`，并显式启用 DescribeRegionsApi。

```java
DescribeRegionsRequest request = new DescribeRegionsRequest();
request.setInstanceChargeType("PostPaid");
request.setResourceType("instance");
request.setAcceptLanguage("zh-CN");
DescribeRegionsResponse response = api.describeRegions(request);
```

请求对象位于 `cn.smallstrides.feign.spring.aliyun.ecs.describeregions.request`，响应位于对应的 response 包。`api.describeRegions()` 使用服务端默认条件。签名要求映射注解声明 Action、Version，缺失时会报错。支持长期凭证及 STS 临时凭证。

## 运行示例

本地示例无需云端凭证。通过 IDE 使用模块运行时类路径启动 `cn.smallstrides.feign.demo.FeignDemoApplication`，默认端口 8081：

```sh
curl http://localhost:8081/demo/users/1
```

阿里云示例需先在启动环境配置 `ALIBABA_CLOUD_ACCESS_KEY_ID`、`ALIBABA_CLOUD_ACCESS_KEY_SECRET`，STS 场景还需 `ALIBABA_CLOUD_SECURITY_TOKEN`。不提供真实默认值，不要将凭证写入代码。

```sh
./gradlew :feign-spring-aliyun-demo:bootRun
curl 'http://localhost:8182/demo/aliyun/regions?acceptLanguage=zh-CN'
```

一次真实调用后退出：

```sh
./gradlew :feign-spring-aliyun-demo:verifyDescribeRegions
```

普通构建和测试不会触发真实调用。

## 日志

```properties
aliyun.logging.level=FULL
logging.level.cn.smallstrides.feign.spring.aliyun.http=DEBUG
```

详细程度支持 NONE（默认关闭）、BASIC、HEADERS、FULL。示例还支持环境变量 ALIYUN_LOGGING_LEVEL。配置在客户端创建时注入，修改后重启生效；不提供运行时热刷新。日志通过 SLF4J 以 DEBUG 输出，具体日志实现由应用决定。

授权头、STS Token 和 Cookie 会过滤；URL 与正文不脱敏、不截断，开启详细日志前应确认适合记录。

## 验证与发布

```sh
./gradlew clean build coverageReport
./gradlew verifyConsumer
```

JaCoCo 报告位于两个库各自的 `build/reports/jacoco/test/`，不设置任意覆盖率门槛。独立消费者验证使用临时 Maven 仓库及合成凭证，确认仅通过发布坐标引用时仍可编译、注册、签名和解码。

自动风格检查保持关闭；JDK 17 可手动运行 `./gradlew formatJava`。两个库均生成 binary、sources、Javadoc 及协议来源元数据。

本文件是唯一中文项目文档，其余文档和代码注释使用英文。中文编码测试数据按用途保留。贡献和发布说明见 [CONTRIBUTING.md](CONTRIBUTING.md)，代码来源与署名见 [NOTICE](NOTICE)。问题和建议通过 [GitHub Issues](https://github.com/smallstrides/feign-spring/issues) 提交，附版本、最小复现及失败命令；支持中英文报告。

凭证安全要求见 [SECURITY.md](SECURITY.md)。凭证生命周期管理尚未实现。

[每刻开发与使用说明](feign-spring-maycur/README.md)
