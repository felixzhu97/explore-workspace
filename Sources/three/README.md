# three

`three` is an interactive 3D globe you can rotate, with twinkling land
dots and animated flying lines between geographic coordinates. It is
built with Angular and Three.js.

The app lives under `web/`. Living docs live under
[`docs/three/`](../../docs/three/).

## Get started

### Requirements

You need Node.js 24+ (see `web/.nvmrc`), pnpm 11+, and Git.

### Initial install

From the lab workspace root:

```bash
git clone https://github.com/felixzhu97/lab.git
cd lab
pnpm install
```

### Run your first product

```bash
pnpm dev three
```

This opens the globe at http://localhost:4230.

Product-only:

```bash
cd Sources/three/web
pnpm install
pnpm exec ng serve --host 0.0.0.0 --port 4230
```

## Next steps

- Browse the [Glossary](../../docs/three/Glossary.md),
  [References](../../docs/three/References.md), and
  [C4 model](../../docs/three/c4-model/).
- Review the [User Story Map](../../docs/three/User-Story-Map.md).
- Open spatial goals under [`docs/three/goals/`](../../docs/three/goals/).

## Contributing

Contributions to `three` are welcome and encouraged. Please see
[CONTRIBUTING.md](../../CONTRIBUTING.md). Participation is governed by
the [Code of Conduct](../../CODE_OF_CONDUCT.md).

Report vulnerabilities privately as described in
[SECURITY.md](../../SECURITY.md).

## Project status

`three` is under active development. Rendering paths and deploy roots
may change before a 1.0 release.

## License

[Apache License 2.0](../../LICENSE)
