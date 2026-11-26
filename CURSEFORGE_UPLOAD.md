# CurseForge upload notes (Memory Leak Fix modern port)

## Credentials
- Legacy author API token: `~/.config/curseforge/legacy_api_token` (0600)
- Studios API key: `~/.config/curseforge/api_token` (0600)
- In the parent workspace: `KeepInventoryPorts/CURSEFORGE_KEYS.md` (gitignored)

## Project
- Project ID: `1793144` (`memory-leak-fix-modern-port`)
- Upload endpoint: `POST https://minecraft.curseforge.com/api/projects/1793144/upload-file`
- Auth header: `X-Api-Token: <legacy token>`
- Multipart fields: `file=@<jar>` and `metadata=<json string>`
- Display name: `Memory Leak Fix — Itamio Modern Port 1.0.0 (<loader> <version>)`

Metadata shape:
```json
{
  "displayName": "Memory Leak Fix — Itamio Modern Port 1.0.0 (fabric 1.21.4)",
  "gameVersions": [12281, 7499, 11135, 9639],
  "releaseType": "release",
  "changelog": "Modern port build for Minecraft 1.21.4 / Fabric.",
  "changelogType": "text"
}
```

`gameVersions` must include one project-specific Minecraft version, the
mod loader, the Java version, and the environment (`Server`).

## Version IDs
Minecraft (project-specific version types):
- 1.20.1 → `9990`
- 1.21.1 → `11779`, 1.21.4 → `12281`, 1.21.8 → `13620`, 1.21.11 → `14406`
- 26.3 → `17045`

Mod loaders: Forge `7498`, Fabric `7499`, NeoForge `10150`

Java: Java 17 `8326`, Java 21 `11135`, Java 25 `14454`

Environment: Server `9639`, Client `9638`

## Rule
Upload ONLY jars named `memoryleakfix-<variant>-1.0.0.jar` whose matching
GitHub `build` and `runtime-test` legs are green. Never upload probe or
test jars. After upload, verify the file appears on the authors files page
with the correct display name, game version, loader, and status.
