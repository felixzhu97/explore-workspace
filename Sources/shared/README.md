# Shared Agent runtime

Cross-product Agent runtime lives under
`Sources/shared/{llm,tools,mcp,agent}/`. Only pieces that other services
will `implementation` belong here. AI demos, metering, JPA domain, and
HTTP stay in the product (for example `ai-server`).

## Modules

`:shared-llm` (`com.lab.llm`) holds `AgentLoop`, loop options,
`ToolEventChannel`, and the ChatClient SPI. Products keep prompts,
ChatMemory defaults, and concrete model beans.

`:shared-tools` (`com.lab.tools`) holds sandboxed system tools
(Grep/Glob/Read/Write/Bash) and search SPI interfaces. Weather and
DateTime demos, ToolsController, RAG/Serper implementations, and domain
CRUD tools stay in the product (toggle demos with
`app.tools.demo.enabled`).

`:shared-mcp` (`com.lab.mcp`) holds MCP client gateway and tool-callback
source ports. MCP server tools bound to Chat/RAG and product MCP HTTP
stay in the product.

`:shared-agent` (`com.lab.agent`) holds the Supervisor router port and
heuristic, the orchestration core, and Owner-free A2A wire shapes. JPA
CustomAgent, Pipeline HTTP, AgentController, and catalogs stay in the
product. `ai-server` still uses its product LLM supervisor today; add
`implementation(project(":shared-agent"))` when Pipeline adopts the
shared orchestration core.

Skills classpath loaders stay in the product until a second consumer
needs them.

## Product wiring

```kotlin
implementation(project(":shared-llm"))
implementation(project(":shared-tools"))
implementation(project(":shared-mcp"))   // MCP client port
implementation(project(":shared-agent")) // when adopting shared orchestration
```

Register product tools and adapters (`LoopChatClientProvider`, search
implementations, MCP gateway) in the product module. Enable sandboxed
system tools with `app.tools.system.enabled=true` and explicit
`allow-roots`; write and shell stay opt-in.

ArchUnit in each module asserts `com.lab.*` does not depend on
`com.ai.*`.
