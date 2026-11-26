# Memory Leak Fix — Itamio Modern Port

Unofficial modern port of **Memory Leak Fix** by FX (PR0CESS), licensed
LGPL-2.1-only. The original mod bundled small fixes for known vanilla
memory leaks; this project ports it across the modern Minecraft/loader
matrix and is verified in GitHub Actions by compile + headless launcher
tests with an in-game behavior marker.

## Variant matrix

| Variant | Loader | Java | Fix status |
|---|---|---|---|
| 1.20.1-forge | Forge 47.4.20 | 17 | **3 fixes ported** (real mixins) |
| 1.20.1-fabric | Fabric 0.15.11 | 21 | Loadable; vanilla-absorbed / not applicable |
| 1.21.1-fabric | Fabric 0.16.9 | 21 | Loadable; vanilla-absorbed / not applicable |
| 1.21.1-forge | Forge 52.1.21 | 21 | Loadable; vanilla-absorbed / not applicable |
| 1.21.1-neoforge | NeoForge 21.1.234 | 21 | Loadable; vanilla-absorbed / not applicable |
| 1.21.4-fabric | Fabric 0.16.14 | 21 | Loadable; vanilla-absorbed / not applicable |
| 1.21.4-neoforge | NeoForge 21.4.161 | 21 | Loadable; vanilla-absorbed / not applicable |
| 1.21.8-fabric | Fabric 0.16.10 | 21 | Loadable; vanilla-absorbed / not applicable |
| 1.21.8-neoforge | NeoForge 21.8.57 | 21 | Loadable; vanilla-absorbed / not applicable |
| 1.21.11-fabric | Fabric 0.19.3 | 21 | Loadable; vanilla-absorbed / not applicable |
| 1.21.11-neoforge | NeoForge 21.11.48 | 21 | Loadable; vanilla-absorbed / not applicable |
| 26.3-fabric | Fabric 0.20.1 | 25 | Loadable; vanilla-absorbed / not applicable |
| 26.3-forge | Forge 66.1.5 | 25 | Loadable; vanilla-absorbed / not applicable |
| 26.3-neoforge | NeoForge 26.3.0.101 | 25 | Loadable; vanilla-absorbed / not applicable |

Only `1.20.1-forge` carries the original's working mixins. Every other
variant intentionally ships a small entrypoint that logs an honest
status marker rather than dead mixins whose targets no longer exist.

## Per-fix status

| Original fix | 1.20.1 Forge | 1.21.x / 26.3 |
|---|---|---|
| Biome temperature `ThreadLocal` cache | Ported (`BiomeThreadLocalMixin`) | Target rewritten; vanilla-equivalent / not ported |
| TextureUtil free buffer (MC-226729) | Ported (`TextureUtilFreeBufferMixin`) | Target internals changed; not ported |
| Crosshair target clear | Ported (`MinecraftTargetClearMixin`) | `runTick` shape changed; not ported |
| TagKey interner leak (MC-248621) | Rewritten `TagKey`; not applicable | Not applicable |
| Entity memories leak (MC-260605) | Vanilla fixed in 1.19.4 | Vanilla fixed |
| Drowned navigation leak (MC-202246) | Original targeted 1.16.x only | Not applicable |
| Huge screenshot leak | Needs MixinExtras; not ported | Not ported |

No variant claims parity it cannot verify.

## Verification

Two GitHub Actions workflows run on every push:

- `build.yml` — 14 matrix legs, one per variant, each producing
  `memoryleakfix-<variant>-1.0.0.jar`.
- `runtime-test.yml` — 14 launcher legs plus 3 vanilla negative controls.
  Each positive leg must launch Minecraft headlessly and find the log line
  `MEMORYLEAKFIX_TEST_RESULT: PASS product=true mode=<ported|vanilla> variant=<variant>`;
  negative legs must NOT emit it.

Uploads to CurseForge happen only after those legs are green.

## Installation

1. Install the matching mod loader for your Minecraft version (see table).
2. Drop `memoryleakfix-<variant>-1.0.0.jar` into your `mods` folder.
3. For Fabric variants, Fabric API is required.

## Credit

Unofficial port by **Itamio**. Original mod and all credit for the
concept, design, and logic go to **FX (PR0CESS)**.

- Original mod: https://modrinth.com/mod/memoryleakfix
- Original source: https://github.com/fxmorin/memoryLeakFix
- Leak explanations: https://github.com/fxmorin/memoryLeakFix/wiki/Current-Fixes
- License: LGPL-2.1-only — see `LICENSE` and `NOTICE`.
