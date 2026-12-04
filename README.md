# lab

`lab` is the single repository for the products. You clone once, install
once, and run only what you are working on. Product code lives under
`Sources/`, shared tooling under `scripts/`, local infrastructure under
`infrastructure/`, and documentation under `docs/`.

One command starts a product together with the services it needs. Some
products also need a JDK, Docker Compose hosts, or API keys; follow the
product README when you go beyond the first run.

## Get started

### Requirements

You need macOS or Linux, [Node.js](https://nodejs.org/) 24+ (see
[`.nvmrc`](.nvmrc)), [pnpm](https://pnpm.io/) 11+ (see `packageManager`
in [`package.json`](package.json)), and Git.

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

This starts AI (API on port 9000, web on port 4200) and the local
services it needs. For API keys, Ollama embeddings, and troubleshooting,
see [`Sources/ai/README.md`](Sources/ai/README.md).

Start another product in the same command when you need it:

```bash
pnpm dev ai iam
```

Other `pnpm dev` entry points:

- `pnpm dev ai` — API 9000, web 4200, Ollama 11434
- `pnpm dev iam` — API 9100, console 4201
- `pnpm dev chat` — API 9001, Socket.IO 9002, web 4000, admin 4001, Kafka, Ollama
- `pnpm dev ml` — API 8000, web 4210
- `pnpm dev portfolio` — API 8801, analytics 8800, admin 4220, portal 3101
- `pnpm dev commerce` — API 3001, web 3000, admin 4240, MongoDB 27017
- `pnpm dev lowcode` — web 3020
- `pnpm dev three` — web 4230

Expo mobile apps stay out of `pnpm dev`. Start them with:

```bash
pnpm --dir Sources/portfolio/mobile start
pnpm --dir Sources/commerce/apps/mobile start
```

## Next steps

- Read a product README for deep setup: [ai](Sources/ai/README.md),
  [iam](Sources/iam/README.md), [chat](Sources/chat/README.md),
  [ml](Sources/ml/README.md), [portfolio](Sources/portfolio/README.md),
  [commerce](Sources/commerce/README.md),
  [lowcode](Sources/lowcode/README.md), [three](Sources/three/README.md).
- Open living docs under [`docs/<product>/`](docs/) — Glossary, C4,
  and User Story Map — for naming and boundaries.
- Open an issue or discussion when you want to propose a change; see
  [Contributing](#contributing).
- For historical monorepo context, see the meta-repo
  [migration plan](https://github.com/felixzhu97/explore/blob/main/docs/plans/monorepo-migration.md).

## Contributing

Contributions to `lab` are welcomed and encouraged. Please see
[CONTRIBUTING.md](CONTRIBUTING.md) for more information. Participation
is governed by the [Code of Conduct](CODE_OF_CONDUCT.md).

Report vulnerabilities privately as described in
[SECURITY.md](SECURITY.md). Do not open a public issue for unfixed
security problems.

## Project status

`lab` is under active development. Product APIs, module flags, and local
ports may change before stable 1.0 lines. Prefer each product's living
docs under [`docs/<product>/`](docs/) as the source of truth for naming
and boundaries while the surface evolves.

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
