# AI iOS（SwiftUI）
Native iOS app for AI with in-app IAM Sign in (Authorization Code + PKCE
via `ASWebAuthenticationSession`) and a ChatGPT-style chat surface
(text plus Qwen ASR/TTS via Speech).

Layout mirrors Apple’s [Food Truck](https://github.com/apple/sample-food-truck)
sample: domain folders under `AI/`, plus `Navigation/`, `General/`, and
`Brand/`. Entry is `AI/AIApp.swift`; keep `Assets.xcassets` as a bundle.
After sign-in the root shows Chat.

## Get started

### Requirements

You need Xcode 16+ / [XcodeGen](https://github.com/yonaskolb/XcodeGen),
iOS 17+, local IAM on port 9100, and AI API on port 9000 with
`SPRING_SECURITY_OAUTH2_RESOURCESERVER_JWT_ISSUERURI=http://localhost:9100`.
Voice and dictation use ml Speech on port 8000. A physical device uses
your Mac LAN host instead of `localhost`.

### Open the project

From the lab workspace root:

```bash
cd Sources/ai/ios
xcodegen generate
open AI.xcodeproj
```

### Sign in → Chat

1. Start IAM (`:9100`) and AI (`:9000`).
2. Run the AI scheme on the Simulator.
3. Tap **Sign in with IAM** — client `ai-ios`.
4. Demo user: `demo` / `demo`.
5. Land on Chat.

## Next steps

- Product overview: [`../README.md`](../README.md)
- Living docs: [`../../../docs/ai/`](../../../docs/ai/)

## Contributing

See [CONTRIBUTING.md](../../../CONTRIBUTING.md).
