# SmartTube Retro

Personal build of [SmartTube](https://github.com/yuliskov/SmartTube) with a custom
interface ("Familiar" layout by default, plus "Cinema" and "Classic SmartTube",
switchable in Settings → User interface → Layout style).

App id: `com.ahmad016.smarttube.retro` (installs next to official SmartTube).
App name on the TV: **SmartTube Retro**.

## How updates work

1. `.github/workflows/retro-release.yml` runs daily (and on pushes to `retro`).
2. It compares upstream's `versionCode` (yuliskov/SmartTube `master`,
   `smarttubetv/build.gradle`) with ours. If upstream is newer it merges
   upstream into `retro`.
3. `retro/apply-retro-config.sh` sets our app id, name, version and update URL
   at build time only (never committed), so upstream files stay untouched.
4. It builds signed APKs and publishes two releases:
   - `v<version>` (kept for history / rollback)
   - `latest` (the in-app updater reads `releases/download/latest/smarttube_retro.json`)
5. The app on the TV shows "Update available".

Version code = upstream versionCode × 10000 + workflow run number, so it always
increases.

## When it fails

- **Merge conflict**: the run fails, nothing is published, the TV keeps the last
  version. Resolve locally: merge `upstream/master` into `retro`, keep upstream's
  fixes and our customizations (listed in `MY_CHANGES.md`), push to `retro`.
- **Build failure**: same, nothing is published.

## Signing

Builds are signed with the SmartTube Retro key. Every update must be signed with
the same key or Android refuses to install it. A backup of the key lives outside
the repo (on the owner's Mac: `~/Developer/MyTube/retro-signing/`). Do not lose it.

## Branches

- `retro`: default branch, upstream + our customizations (what gets built)
- `master`: untouched copy of upstream at fork time
