# Contributing

Use the Gradle Wrapper with JDK 8 or 17. Discuss changes to public APIs, dependencies, or compatibility before implementation.

```sh
./gradlew clean build
./gradlew coverageReport
./gradlew verifyConsumer
```

Tests may open local HTTP ports. Standard build/test tasks need no cloud credentials and never intentionally call Alibaba Cloud. Live verification is an explicit opt-in task described in the cloud demo README.

## Style and documentation

Java comments, Javadoc, configuration comments, and project documentation are English. Only the root README.zh-CN.md is translated into Chinese. Unicode test data is intentional and should remain where it verifies encoding or localization. Preserve third-party copyright headers and author credits. Use Small Strides for project-owned author attribution.

Prefer focused methods and document behavior, configuration, defaults, failure cases, and resource ownership. Use `./gradlew formatJava` to format sources on JDK 17. Automatic Checkstyle and format gates are not enabled. Javadoc is built for published libraries and warnings fail artifact generation.

## Tests

Test the public behavior changed by the patch. Cover both success and relevant failure paths; keep synthetic credentials in fixtures. JaCoCo reports line and branch coverage for each library without an arbitrary global percentage gate. The isolated consumer check verifies the published Maven dependency graph, not project dependencies.

## Pull requests

Describe the concrete problem, resulting behavior, compatibility impact, and verification commands. Keep implementation and documentation aligned, update CHANGELOG.md, and retain source notices. Never commit local secrets, environment overrides, generated build output, or editor files.

## Releases

Validate the project on JDK 8 and 17 using the commands above. The verifyConsumer task publishes both libraries to a temporary repository and verifies a plain Spring consumer without cloud access. Inspect coverage for missing behavior; no percentage gate is enforced.

Set the shared `revision` in `gradle.properties` to the release version and update CHANGELOG.md. Local installation is available with:

```sh
./gradlew :feign-spring:publishToMavenLocal :feign-spring-aliyun:publishToMavenLocal
```

Push an annotated tag such as `feign-spring-v1.0.0` matching revision. The release workflow builds and creates a GitHub draft with eight JARs: binary/source/Javadoc for each library, the standard local demo, and the executable cloud demo. Inspect all attachments and notes before publishing. Keep published versions immutable and advance development to the next snapshot afterward.

Central upload and signing are not configured. Keep publishing credentials outside Git, configure the service, and verify dependency resolution from a clean consumer before documenting remote availability. Preserve LICENSE, NOTICE, and original source attribution. Private security reports follow SECURITY.md.
