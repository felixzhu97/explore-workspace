# Machine learning helpers

One FastAPI app on port 8000 serves six modules. Sibling APIs and the
model-test UI call it over loopback.

Modules under `/api/v1`:

- Recommendation (`recommendation`) — Feed / Explore / Reels rank and
  recall (`feeds:rank`, `explores:rank`, `reels:rank`, `feeds:recall`)
- Vision (`vision`) — image labels and image / video moderation
- RAG (`rag`) — document, webpage, and post Q&A
- Image Playground (`image_playground`) — text-to-image jobs
- Speech (`speech`) — TTS and ASR (file and WebSocket)
- Video (`video`) — text-to-video jobs

Every operation lives under `/api/v1/<collection>:<method>` with no
module prefix ([AIP-136](https://google.aip.dev/136)). Layout and module
contract: [`docs/ml/python-services.md`](../../../docs/ml/python-services.md)
when present.

## Get started

### Run

From this directory:

```bash
uv venv && source .venv/bin/activate
uv pip install -r requirements.txt --override overrides.txt
cp .env.example .env
uvicorn main:app --port 8000
```

`overrides.txt` pins `transformers==4.57.6`. Heavy model libraries load
lazily, so the app starts without weights. RAG reports `degraded` in
`/health` until its embedding model in Ollama is reachable.

### Shared endpoints

- `GET /health` — `{status, modules: {…}}`
- `GET /docs` — OpenAPI UI for all modules

### Settings

Settings are constants in code. Edit `config.py` and each
`<module>/config.py` in place. Only secrets come from `.env`
(`DATABASE_URL`, `REDIS_PASSWORD`, `OPENAI_API_KEY`).

### Checks

```bash
pytest -q
pytest -q tests rag/tests
```

## Next steps

- Product overview: [`../README.md`](../README.md)
- Living docs: [`../../../docs/ml/`](../../../docs/ml/)

## Contributing

See [CONTRIBUTING.md](../../../CONTRIBUTING.md).
