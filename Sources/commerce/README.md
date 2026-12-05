# commerce

`commerce` brings buying and selling into everyday product work. Use it
to browse a shop, manage catalog and orders, and call a TypeScript
commerce API.

The Express API lives under `server/` (port 3001). The Next.js shop
lives under `apps/web/` (port 3000). The Angular admin lives under
`apps/admin/` (port 4240). Optional Expo mobile lives under
`apps/mobile/`. Local MongoDB comes from the workspace
`infrastructure/` compose profile for commerce.

## Get started

### Requirements

You need Node.js 24+, pnpm 11+, Git, and Docker when you want the local
MongoDB host from compose.

### Initial install

From the lab workspace root:

```bash
git clone https://github.com/felixzhu97/lab.git
cd lab
pnpm install
```

### Run your first product

```bash
pnpm dev commerce
```

This starts `commerce-server` on port 3001 with MongoDB, `commerce-web`
on port 3000, and `commerce-admin` on port 4240.

Start mobile in a second terminal when you need it:

```bash
pnpm --dir Sources/commerce/apps/mobile start
```

## Next steps

- Browse the [C4 model](../../docs/commerce/c4-model/),
  [Glossary](../../docs/commerce/Glossary.md), and
  [References](../../docs/commerce/References.md).
- Review the [User Story Map](../../docs/commerce/User-Story-Map.md).
- Read surface notes under [`server/`](server/) and
  [`apps/`](apps/).

## Contributing

Contributions to `commerce` are welcome and encouraged. Please see
[CONTRIBUTING.md](../../CONTRIBUTING.md). Participation is governed by
the [Code of Conduct](../../CODE_OF_CONDUCT.md).

Report vulnerabilities privately as described in
[SECURITY.md](../../SECURITY.md).

## Project status

`commerce` is under active development. Deploy roots and live project
settings stay documentation-only until cutover is intentional.

## License

[Apache License 2.0](../../LICENSE)
