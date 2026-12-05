# ml

`ml` is an optional Python FastAPI app you can run beside sibling
products. It serves recommendation, vision, RAG, and media generation —
including speech transcription — on loopback.

Product clients never call it directly. A Spring (or other) API proxies
over localhost. Six modules live under `server/` as packages of one
process on port 8000. `web/` is an Angular model-test front end with D3
charts for every module; `data/` holds small fixtures.

## Get started

### Requirements

You need Python 3.11+ and Git. The optional model-test UI needs Node.js
24+. Redis is optional for recommendation Celery workers. Some modules
also expect Ollama, a GPU stack, or local model weights — see each
module guide under `server/`.

### Initial install

From the lab workspace root:

```bash
git clone https://github.com/felixzhu97/lab.git
cd lab
pnpm install
cp Sources/ml/server/.env.example Sources/ml/server/.env
```

### Run your first product

```bash
pnpm dev ml
```

This starts the FastAPI app on port 8000 and the Angular model-test UI
on port 4210. `GET /health` reports each module’s status. Details:
[`server/README.md`](server/README.md).

Product-only (without Nx):

```bash
cd Sources/ml/server
uv venv && source .venv/bin/activate
uv pip install -r requirements.txt --override overrides.txt
uvicorn main:app --port 8000
```

Modules under `/api/v1`:

- Recommendation (`recommendation`) — `{feeds,explores,reels}:rank`,
  `feeds:recall` (includes Chat Explore hot list jobs such as
  `explore:hot`)
- Vision (`vision`) — `images:predict`, `{images,videos}:moderate`
- RAG (`rag`) — `documents:query`, `documents:streamQuery`, …
- Image Playground (`image_playground`) — `images:generate`,
  `imageJobs/{id}`
- Speech (`speech`) — `voices:synthesize`, `audios:transcribe`, WS
- Video (`video`) — `videos:generate`, `videoJobs/{id}`

Wire your product’s upstream to `http://127.0.0.1:8000`.

### Configuration

Settings are constants in `server/config.py` and each
`<module>/config.py`. `server/.env` holds only secrets
(`DATABASE_URL`, `REDIS_PASSWORD`, `OPENAI_API_KEY`); never commit it.
Large model weights stay out of git under `LOCAL_MODELS_ROOT`.

### Checks

```bash
cd Sources/ml/server && pytest -q tests
```

For the UI, run tests and build under `web/`.

## Next steps

- Read the [Guideline](../../docs/ml/Guideline.md) for ML practice
  boundaries.
- Browse the [Glossary](../../docs/ml/Glossary.md),
  [References](../../docs/ml/References.md), and
  [C4 model](../../docs/ml/c4-model/).
- Review the [User Story Map](../../docs/ml/User-Story-Map.md).
- Open the model-test UI guide under [`web/README.md`](web/README.md).

## Contributing

Contributions to `ml` are welcome and encouraged. Please see
[CONTRIBUTING.md](../../CONTRIBUTING.md). Keep Glossary and C4 in sync
when module boundaries change. Participation is governed by the
[Code of Conduct](../../CODE_OF_CONDUCT.md).

Report vulnerabilities privately as described in
[SECURITY.md](../../SECURITY.md).

## Project status

`ml` is under active development. Module surfaces and model paths may
change before stable 1.0 lines. Chat Explore ranking hooks such as
`explore:hot` remain feature names, not product branding.

## License

[Apache License 2.0](../../LICENSE)
