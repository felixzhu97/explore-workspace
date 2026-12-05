# portfolio

`portfolio` is a wealth and portfolio product for holdings, markets,
risk insights, payments, and advisor workflows. Investors and advisors
use mobile and portal clients; operators use the admin console;
analytics runs as a shared event path.

The Java Spring Boot API is the primary entry on port 8801. Python
FastAPI analytics listens on port 8800. Admin and portal are web apps;
mobile uses React Native and Expo. Shared packages live under
`packages/` (`@lab/portfolio-analytics`, `@lab/portfolio-ui`,
`@lab/portfolio-utils`). Living docs live under
[`docs/portfolio/`](../../docs/portfolio/).

## Get started

### Requirements

You need JDK 25+, Node.js 24+, pnpm 11+, and Git. Local analytics and
data paths may also need Docker Compose hosts — follow
[`scripts/`](scripts/) and [`infrastructure/`](../../infrastructure/)
when you go beyond the first run.

### Initial install

From the lab workspace root:

```bash
git clone https://github.com/felixzhu97/lab.git
cd lab
pnpm install
```

### Run your first product

```bash
pnpm dev portfolio
```

This starts the API on port 8801, analytics on port 8800, admin on port
4220, and portal on port 3101, with the local services they need.

Start mobile in a second terminal:

```bash
pnpm --dir Sources/portfolio/mobile start
```

## Next steps

- Browse the [Glossary](../../docs/portfolio/Glossary.md),
  [References](../../docs/portfolio/References.md), and
  [C4 model](../../docs/portfolio/c4-model/).
- Review the [User Story Map](../../docs/portfolio/User-Story-Map.md).
- Open surface READMEs under [`admin/`](admin/),
  [`portal/`](portal/), and [`mobile/`](mobile/).

## Contributing

Contributions to `portfolio` are welcome and encouraged. Please see
[CONTRIBUTING.md](../../CONTRIBUTING.md). Keep domain names aligned
with the [Glossary](../../docs/portfolio/Glossary.md). Participation is
governed by the [Code of Conduct](../../CODE_OF_CONDUCT.md).

Report vulnerabilities privately as described in
[SECURITY.md](../../SECURITY.md).

## Project status

`portfolio` is under active development. APIs, ports, and analytics
hooks may change before a 1.0 release.

## License

[Apache License 2.0](../../LICENSE)
