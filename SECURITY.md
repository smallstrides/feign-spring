# Security

Do not include access keys, tokens, personal data, or undisclosed exploitable details in public issues, examples, logs, or pull requests. Demo credentials must come from environment variables. Tests use synthetic credentials and do not contact cloud endpoints.

Use [GitHub Security](https://github.com/smallstrides/feign-spring/security) → **Report a vulnerability** when private reporting is enabled. If it is unavailable, open an issue requesting a private contact channel without revealing vulnerability details. Include affected versions, a minimal reproduction, impact, and a workaround through that private channel.

If a real credential was committed, revoke or rotate it immediately. Deleting a working-tree value does not remove historical copies. Repository history and previously uploaded artifacts require separate review. See [GitHub's guidance](https://docs.github.com/en/authentication/keeping-your-account-and-data-secure/removing-sensitive-data-from-a-repository).

This project is pre-release. No long-term support or fixed response-time commitment is offered. The compatibility baseline is listed in README.md; dependency upgrades must be assessed against the application's environment.
