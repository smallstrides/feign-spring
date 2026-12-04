# Local Spring demo

This example starts both a downstream HTTP controller and Feign-based facade in one application. It uses Spring Boot at runtime, with the `java-library` Gradle plugin and a standard JAR.

Run `cn.smallstrides.feign.demo.FeignDemoApplication` from an IDE with the module runtime classpath. The default port is 8081.

```sh
curl http://localhost:8081/demo/users/1
curl -X POST http://localhost:8081/demo/users -H 'Content-Type: application/json' -d '{"name":"Alice"}'
curl http://localhost:8081/demo/users/1/protected
```

`demo.target-url` defaults to the same server. `demo.auth.token` is a synthetic demo token and can be overridden with `DEMO_AUTH_TOKEN`. The regular and authenticated clients demonstrate isolated configuration. No external service is required.

Build and test with `./gradlew :feign-spring-demo:build` from the project root. See the [root README](../README.md) for library usage and limitations.
