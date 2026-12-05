# lowcode

`lowcode` is a visual page builder for everyday product work. You can
compose layouts on a canvas, bind data, theme tokens, and export front-end
code without standing up a separate design toolchain.

The Next.js App Router editor lives under `web/`. Source is organized by
business domain under `web/src/{domain}/`. Shared UI lives in
`web/src/components/`. See the [Glossary](../../docs/lowcode/Glossary.md)
for ubiquitous language.

**Live:** [https://low-code-platform-eta.vercel.app/](https://low-code-platform-eta.vercel.app/)

## Get started

### Requirements

You need Node.js 24+, pnpm 11+, and Git. No API keys are required for the
local editor.

### Initial install

From the lab workspace root:

```bash
git clone https://github.com/felixzhu97/lab.git
cd lab
pnpm install
```

### Run your first product

```bash
pnpm dev lowcode
```

This opens the editor at http://localhost:3020.

Product-only:

```bash
cd Sources/lowcode/web
pnpm install
pnpm dev
```

## Next steps

- Browse the [Glossary](../../docs/lowcode/Glossary.md),
  [References](../../docs/lowcode/References.md), and
  [C4 model](../../docs/lowcode/c4-model/).
- Review the [User Story Map](../../docs/lowcode/User-Story-Map.md).

## Contributing

Contributions to `lowcode` are welcome and encouraged. Please see
[CONTRIBUTING.md](../../CONTRIBUTING.md). Participation is governed by
the [Code of Conduct](../../CODE_OF_CONDUCT.md).

Report vulnerabilities privately as described in
[SECURITY.md](../../SECURITY.md).

## Project status

`lowcode` is under active development. Canvas features and export
shapes may change before a 1.0 release.

## License

[Apache License 2.0](../../LICENSE)
