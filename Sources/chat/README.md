# chat

`chat` is a social messaging product you can use to share posts, browse
Feed and Reels, discover content on Explore, message friends, and place
calls.

The Spring Boot API lives under `server/`; Next.js web and admin under
`web/` and `admin/`; Expo mobile under `mobile/`; and a native SwiftUI
hello-world under `ios/`. Clients talk only to the Spring API over HTTPS
and Socket.IO (plus WebRTC signaling). Optional AI, vision,
recommendation, and RAG side services stay behind the API. Local Java
defaults use H2 and Liquibase.

Cross-language IM wire shapes are documented in
[`im-contract/openapi.yaml`](im-contract/openapi.yaml).

## Get started

### Requirements

You need JDK 25+, Node.js 24+, pnpm 11+, and Git. Optional:
[Ollama](https://ollama.com/) and the sibling
[`ml`](../ml/README.md) product for recommendation and media helpers.

### Initial install

From the lab workspace root:

```bash
git clone https://github.com/felixzhu97/lab.git
cd lab
pnpm install
```

### Run your first product

```bash
pnpm dev chat
```

This starts the HTTP API on port 9001, Socket.IO on port 9002, web on
port 4000, admin on port 4001, and the local services they need.

Start mobile in a second terminal:

```bash
pnpm --dir Sources/chat/mobile start
```

With IAM Bearer validation:

```bash
CHAT_IAM_ISSUER_URI=http://localhost:9100 pnpm dev chat iam
```

Demo user (seeded on API boot): `alice@example.com` / `123456`.

### Configuration

- Java API —
  [`server/src/main/resources/application.yml`](server/src/main/resources/application.yml)
- IAM (optional) — `CHAT_IAM_ISSUER_URI=http://localhost:9100` (blank
  by default; disables IAM Bearer validation)
- Web — `NEXT_PUBLIC_API_URL=http://localhost:9001/api/v1` ·
  `NEXT_PUBLIC_SOCKET_IO_URL=http://localhost:9002`
- Admin — `NEXT_PUBLIC_API_URL=http://localhost:9001/api/v1`
- Mobile — `EXPO_PUBLIC_API_URL=http://localhost:9001` ·
  `EXPO_PUBLIC_SOCKET_IO_URL=http://localhost:9002`
- iOS — IAM client `chat-ios` · redirect
  `com.lab.chat://oauth/callback` · see [`ios/README.md`](ios/README.md)

## Next steps

- Read the [Guideline](../../docs/chat/Guideline.md),
  [Glossary](../../docs/chat/Glossary.md), and
  [References](../../docs/chat/References.md).
- Browse the [C4 model](../../docs/chat/c4-model/) and
  [User Story Map](../../docs/chat/User-Story-Map.md).
- Open the native iOS skeleton under [`ios/`](ios/).

Run checks with
`./gradlew :chat-server:checkstyleMain :chat-server:checkstyleTest :chat-server:test`
from the workspace root.

## Contributing

Contributions to `chat` are welcome and encouraged. Please see
[CONTRIBUTING.md](../../CONTRIBUTING.md). Keep Glossary terms and C4
docs in sync when packages or APIs change. Participation is governed by
the [Code of Conduct](../../CODE_OF_CONDUCT.md).

Report vulnerabilities privately as described in
[SECURITY.md](../../SECURITY.md).

## Project status

`chat` is under active development. Surfaces, ports, and module flags
may change before a 1.0 release. In-app Explore stays the discovery
surface for content; it is not product branding.

## License

[Apache License 2.0](../../LICENSE)
