# Changelog

## Unreleased

### Changed

- Prototype consumers must update their dependency group, imports, scanning settings, main classes, and logger category; no old-identity compatibility aliases are supplied.
- Migrated project-owned packages and Maven coordinates to `cn.smallstrides` and maintainer identity to Small Strides.
- Updated repository and publication metadata for `smallstrides/feign-spring`.
- Standardized comments, Javadoc, configuration guidance, and documentation in English; retained one root Chinese README.
- Included only core, Alibaba Cloud, and the two demonstration modules in the supported build.
- Consolidated support, attribution, and release documentation; removed speculative design notes and migration-only checks.
- Retained plain Spring support without Spring Cloud dependencies and kept retries disabled by default.

### Added

- ECS DescribeRegions query objects, typed responses, and ACS3 signing with required Action and Version declarations.
- Configuration-injected HTTP log detail, credential-header filtering, and an explicit Alibaba Cloud live-call demo.
- Binary, source, and Javadoc publications for both libraries, plus isolated consumer verification.
- JaCoCo coverage reports without restoring removed style gates.

### Security

- Removed hard-coded demo credentials and credential fallbacks. Cloud credentials must be supplied externally.
- Historical commits and prior artifacts still require review before publication; credential rotation is external to this checkout.
