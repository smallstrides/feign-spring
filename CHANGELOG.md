# Changelog

## Unreleased

### Added

- Added 26 company title, payment account, ledger, exchange-rate, location, tax, cost and credit operations with complete known fields, source-reviewed wrappers and local HTTP tests.

- Complete enterprise organization family: 38 department, employee, user group, position, grade and role operations with typed nested payloads, shared authentication, explicit field provenance and local protocol tests.


- Enterprise-authenticated third-party platform catalog API with complete documented response metadata and explicit source-to-code coverage checks.

- Reproducible Maycur documentation census with source hashes, operation/field ledgers, schema-reference gaps and independent route reconciliation.

- Declarative completed-signing query with typed pagination, preserved time representations and shared Maycur authentication.

- Maycur enterprise authentication with cached credentials, reimbursement import models, preserved business-error details, local HTTP tests and caller-owned credential configuration.

### Changed

- Include the top-level BIP business message in exceptions while keeping login failures and credential-bearing messages out of exception text.

- Preserve decimal precision when reading JSON responses before converting into typed Maycur payloads.

- Organized Maycur APIs by business domain with colocated request/response models; removed the Maycur demo module after live verification.

- Prototype consumers must update their dependency group, imports, scanning settings, main classes, and logger category; no old-identity compatibility aliases are supplied.
- Migrated project-owned packages and Maven coordinates to `cn.smallstrides` and maintainer identity to Small Strides.
- Updated repository and publication metadata for `smallstrides/feign-spring`.
- Standardized comments, Javadoc, configuration guidance, and documentation in English; retained one root Chinese README.
- Included core, Alibaba Cloud and Maycur integrations with their demonstration modules in the supported build.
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
