# GitHub configuration

Workflows and Dependabot live only under this directory. Do not add
`Sources/<product>/.github/workflows/` — GitHub Actions loads workflows
from the repository root, and nested copies never run.

## Workflows

- [`workflows/continuous-integration.yml`](workflows/continuous-integration.yml)
  — Continuous Integration. Verifies affected projects with
  `pnpm nx affected` (lint, test, and build).
- [`workflows/build-container-images.yml`](workflows/build-container-images.yml)
  — Build Container Images. Builds deploy images when server, shared, or
  Gradle paths change (native path filters).
- [`workflows/reusable-build-container-image.yml`](workflows/reusable-build-container-image.yml)
  — Build Container Image. Reusable workflow called by the images matrix.
- [`workflows/lint-api-contract.yml`](workflows/lint-api-contract.yml)
  — Lint API Contract. Runs Spectral on the chat OpenAPI document.
- [`workflows/test-python-services.yml`](workflows/test-python-services.yml)
  — Test Python Services. Runs pytest for the machine-learning server.

Path-scoped workflows use GitHub’s built-in `paths` filters so unrelated
pull requests skip them. Product differences belong in matrix entries or
path lists, not nested product workflow trees.

## Branch protection

Align required checks with workflow and job display names:

- Continuous Integration / Verify Affected Projects
- Build Container Images / Build Container Image (matrix legs as shown)
- Lint API Contract / Lint API Contract
- Test Python Services / Test Python Services

## Dependabot

See [`dependabot.yml`](dependabot.yml) for weekly GitHub Actions, npm, and
Gradle updates.

## Pull requests

PR body template: [`pull_request_template.md`](pull_request_template.md).
