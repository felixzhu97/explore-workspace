# iam

`iam` is a reusable identity and access module. Use it so people and
services can authenticate once, receive tokens through standard
protocols, and obtain only the access a job needs.

The module issues and validates OpenID Connect tokens for relying
parties, models lasting principals as IAM User, Group, and Role,
evaluates identity-based policy, issues short-lived STS sessions after
AssumeRole, and keeps management and authorization outcomes auditable.
An Angular login console covers form sign-in and the OAuth authorize
path. A native SwiftUI hello-world app (**IAM**) lives under `ios/`.

`iam` is built with Java 25, Spring Boot, Spring Authorization Server,
Spring Security, Spring Data JPA, and Liquibase. Trust boundaries and
integration rules live in the
[Guideline](../../docs/iam/Guideline.md).

## Get started

### Requirements

You need JDK 25+, Node.js 24+, pnpm 11+, and Git. PlantUML is optional
if you want to regenerate C4 diagrams locally.

### Initial install

From the lab workspace root:

```bash
git clone https://github.com/felixzhu97/lab.git
cd lab
cp Sources/iam/server/.env.example Sources/iam/server/.env
pnpm install
```

### Run your first product

```bash
pnpm dev iam
```

This starts the API on port 9100 and the console on port 4201.
OpenID Provider Configuration is published at:

```text
GET http://localhost:9100/.well-known/openid-configuration
```

### Sign in for the first time

With the default demo user enabled, open:

```text
http://localhost:4201/sign-in
```

Sign in with username `demo` and password `demo-password`.

The console on port 4201 proxies `/api`, `/login`, `/logout`, `/ott`,
and `/webauthn` to the server on port 9100. Sign-in pages live under
`/sign-in`. A packaged build serves the same pages from the server at
`http://localhost:9100/sign-in`.

### Register an OIDC client

Relying parties start at `/oauth2/authorize`. Keep `client_secret` on
the relying party’s back-channel token exchange — never in browser
URLs.

After signing in, register clients in the console
(`http://localhost:9100/clients`) or over the API
(`POST /api/v1/clients`). For confidential clients, the secret is
returned once on create. Optional seed clients can be declared under
`app.oidc.seed-clients` in `.env.example` for local development.

### Provision with SCIM

Enterprise IdPs provision users and groups at `/scim/v2` (SCIM 2.0,
`application/scim+json`) with the `scim-provisioner` client
(`client_credentials`, scope `write:iam_scim`). Set
`IAM_CLIENT_SCIM_PROVISIONER_SECRET` to enable it.

IAM can push users to AI’s `/scim/v2/Users` with `iam-scim-outbound`
(`write:ai_scim`). Push stays off until `AI_SCIM_URL` is set. See
[E8 SCIM provisioning](../../docs/iam/user-stories/E8-scim-provisioning.md).

### Configuration

- `SERVER_PORT` — HTTP port (default `9100`)
- `OIDC_ISSUER` — issuer URL (default `http://localhost:9100`)
- `APP_DEMO_USER_*` — local demo IAM User for form login
- `APP_TOTP_ENCRYPT_PASSWORD` — password for encrypting TOTP secrets
  at rest (required)
- `APP_TOTP_ENCRYPT_SALT` — hex salt for TOTP secret encryption
  (required)

See [`server/.env.example`](server/.env.example) for the full list.

## Next steps

- Read the [Guideline](../../docs/iam/Guideline.md) and
  [Glossary](../../docs/iam/Glossary.md).
- Browse the [C4 model](../../docs/iam/c4-model/) and
  [User Story Map](../../docs/iam/User-Story-Map.md).
- Open zero-trust goals under [`docs/iam/goals/`](../../docs/iam/goals/).
- Open the native iOS skeleton under [`ios/`](ios/).

Run tests with `./gradlew :iam-server:test` from the workspace root.

## Contributing

Contributions to `iam` are welcome and encouraged. Please see
[CONTRIBUTING.md](../../CONTRIBUTING.md). Keep domain and API names
aligned with the [Glossary](../../docs/iam/Glossary.md). Participation
is governed by the [Code of Conduct](../../CODE_OF_CONDUCT.md).

Report vulnerabilities privately as described in
[SECURITY.md](../../SECURITY.md).

## Project status

`iam` is under active development. Protocols stay standard-facing;
console UX, seed clients, and policy surfaces may change before a
1.0 release.

## License

[Apache License 2.0](../../LICENSE)
