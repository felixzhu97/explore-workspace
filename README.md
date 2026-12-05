# lab

`lab` is the single repository for the products. You clone once, install
once, and run only what you are working on. It is a pnpm and Gradle
workspace: product code lives under `Sources/`, Java tests under
`Tests/`, reusable Agent runtime under `Sources/shared/{llm,tools,mcp,agent}/`,
shared tooling under `scripts/`, editor skills under `skills/`, local
infrastructure under `infrastructure/`, and living documentation under
`docs/`.

One command starts a product together with the services it needs. Some
products also need a JDK, Docker Compose hosts, or API keys; follow the
product README when you go beyond the first run.

## Get started

### Requirements

You need macOS or Linux, [Node.js](https://nodejs.org/) 24 or later (see
[`.nvmrc`](.nvmrc)), [pnpm](https://pnpm.io/) 11 or later (see
`packageManager` in [`package.json`](package.json)), and Git.

### Initial install

```bash
git clone https://github.com/felixzhu97/lab.git
cd lab
pnpm install
```

### Run your first product

```bash
pnpm dev ai
```

This starts AI (API on port 9000, web on port 4200) and local services
such as Ollama when tagged under `scope:ai`. For API keys, embeddings,
and troubleshooting, see [`Sources/ai/README.md`](Sources/ai/README.md).

Start another product in the same command when you need it:

```bash
pnpm dev ai iam
```

Expo mobile apps stay out of `pnpm dev`. Start them from the product
tree, for example:

```bash
pnpm --dir Sources/portfolio/mobile start
```

## Next steps

- Take a guided look at a product by opening its README under
  [`Sources/`](Sources/) — for example
  [ai](Sources/ai/README.md), [iam](Sources/iam/README.md),
  [chat](Sources/chat/README.md), [ml](Sources/ml/README.md),
  [portfolio](Sources/portfolio/README.md),
  [commerce](Sources/commerce/README.md),
  [lowcode](Sources/lowcode/README.md), or
  [three](Sources/three/README.md).
- Learn how shared tooling, AI agent skills, and local hosts fit
  together under [`scripts/`](scripts/), [`skills/`](skills/), and
  [`infrastructure/`](infrastructure/).
- Explore living docs under [`docs/<product>/`](docs/) — Glossary, C4,
  and User Story Map — for naming and boundaries.
- [Build and run](CONTRIBUTING.md) changes on your own development
  system, or open an issue or discussion when you want to propose work.

## Contributing

Contributions to `lab` are welcome and encouraged. Please see
[CONTRIBUTING.md](CONTRIBUTING.md) for more information. Participation
is governed by the [Code of Conduct](CODE_OF_CONDUCT.md).

Report vulnerabilities privately as described in
[SECURITY.md](SECURITY.md). Do not open a public issue for unfixed
security problems.

## Project status

The lab project is under active development. Product APIs, module
flags, and local ports may change before stable 1.0 lines. Prefer each
product's living docs under [`docs/<product>/`](docs/) as the source of
truth for naming and boundaries while the surface evolves.

CI uses [Nx Cloud](https://nx.app) as a remote cache. Nx Cloud is a
third-party service hosted in the United States; it stores task outputs,
terminal logs, and commit metadata for runs. Cache artifacts are
end-to-end encrypted with `NX_CLOUD_ENCRYPTION_KEY`. Only pushes to
`main` write to the cache; pull requests read only, and fork pull
requests fall back to the local cache. The workspace ID in `nx.json`
grants no access by itself. To read the cache locally, run
`npx nx login` and export `NX_CLOUD_ENCRYPTION_KEY` — never commit the
key. To stop using it, remove `nxCloudId` from `nx.json` and the token
variables from `ci.yml`.

## License

[Apache License 2.0](LICENSE)
