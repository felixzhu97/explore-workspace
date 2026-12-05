# ml web

The model-test UI is a local Angular app for exercising the modules of
the ML app under `../server/`. Each module gets one page. Controls use
NG-ZORRO, layout uses Tailwind CSS, and charts use D3.

Keep this directory a sibling of `server/`. Do not nest the UI under the
API tree.

## Get started

### Requirements

You need Node.js 24+ (Angular 22).

### Run

From the lab workspace root, `pnpm dev ml` already starts this UI on
port 4210. Product-only:

```bash
cd Sources/ml/web
pnpm install
pnpm start
```

Start the Python app first (`uvicorn` on port 8000). The overview page
shows which modules are up.

### Backend proxy

The browser only talks to the UI origin. The dev server proxies `/ml/*`
to `http://127.0.0.1:8000` with the prefix stripped, WebSockets
included, so the app needs no CORS setup. The rule lives in
[`proxy.conf.json`](proxy.conf.json).

### Pages

- `#/` — `GET /health` every 15 s
- `#/recommendation` — `{feeds,explores,reels}:rank`, `feeds:recall`
- `#/vision` — `images:predict`, `{images,videos}:moderate`
- `#/rag` — collections, documents, query, stream query, …
- `#/image` — `images:generate` and job polling
- `#/speech` — synthesize, transcribe, live ASR WebSocket
- `#/video` — `videos:generate` and job polling

## Next steps

- Product overview: [`../README.md`](../README.md)
- Server modules: [`../server/README.md`](../server/README.md)

## Contributing

See [CONTRIBUTING.md](../../../CONTRIBUTING.md).
