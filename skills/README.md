# Skills (lab root)

Agent skills for this monorepo. **One skill per capability**, owned at
repo root — never fork a copy under `Sources/<product>/.cursor/skills/`.

`.cursor/skills` is a symlink to this directory.

## spring-ai

Spring AI ChatClient, structured output, RAG, tool calling, embeddings,
vector stores, and MCP for **any** lab Java surface that uses them
(`Sources/ai`, `Sources/shared`, and adopters). Detail lives in
`spring-ai/references/`; keep `SKILL.md` as the always-loaded surface.

## Editing

Prefer official Spring AI docs for flags and version-specific APIs —
they drift; the skill points the agent there.

Layout convention for agents and rules: [`.cursor/README.md`](../.cursor/README.md).
