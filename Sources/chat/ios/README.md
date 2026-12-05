# Chat iOS（SwiftUI）
Native Chat client with password login and in-app IAM Sign in
(Authorization Code + PKCE via `ASWebAuthenticationSession`).

Layout mirrors Apple’s [Food Truck](https://github.com/apple/sample-food-truck)
sample: domain folders under `Chat/`, plus `Navigation/`, `General/`, and
`Brand/`. Files inside each folder stay flat. Entry is
`Chat/ExploreChatApp.swift`; keep `Assets.xcassets` and `Resources/` as
bundles.

The IAM button opens a system auth sheet over the app, not an external
Safari hand-off.

## Get started

### Requirements

You need Xcode 16+ / [XcodeGen](https://github.com/yonaskolb/XcodeGen),
iOS 17+, local IAM on port 9100, and Chat API on port 9001 with
`CHAT_IAM_ISSUER_URI=http://localhost:9100`.

### Open the project

From the lab workspace root:

```bash
cd Sources/chat/ios
xcodegen generate
open Chat.xcodeproj
```

### Sign in with IAM

1. Start IAM (`:9100`) and Chat (`:9001`).
2. On the login screen, tap **Sign in with IAM**.
3. Complete login in the system sheet — client `chat-ios`, redirect
   `com.lab.chat://oauth/callback`, demo `demo` / `demo-password`.
4. The app exchanges the code with PKCE, stores the IAM access token, and
   loads `/api/v1/auth/me`.

## Next steps

- Product overview: [`../README.md`](../README.md)
- Living docs: [`../../../docs/chat/`](../../../docs/chat/)

## Contributing

See [CONTRIBUTING.md](../../../CONTRIBUTING.md).
