# Cursor config (lab root only)

Agents, rules, and skills for this monorepo live **only here**. Product
trees under `Sources/<product>/` must not host executable copies of
agents, rules, or skills.

- **Skills** — [`skills/`](../skills/) (symlinked as `.cursor/skills`).
  One skill per capability (e.g. `spring-ai`), not per product.
- **Agents** — [`.cursor/agents/`](agents/). One agent definition;
  scopes via description / skill, not `Sources/ai/.cursor/agents`.
- **Rules** — [`.cursor/rules/`](rules/). One rule file + `globs:`
  (e.g. `Sources/commerce/**`); never nest `.cursor/rules` under a
  product.

## AI tooling

- Agent: [`agents/ai-engineer.md`](agents/ai-engineer.md)
- Skill: [`skills/spring-ai/`](../skills/spring-ai/)
- Rule: [`rules/spring-ai.mdc`](rules/spring-ai.mdc)
  (`Sources/ai/**`, `Sources/shared/**`, `Tests/ai-server/**`)

GitHub Actions follow the same root-only rule — see
[`.github/README.md`](../.github/README.md).

Scrum / delivery skills and global architecture stay under
`~/.cursor/skills/` and `~/.cursor/rules/` (plus `public/.cursor/rules`
for the meta-repo). Do not fork them into product directories.
