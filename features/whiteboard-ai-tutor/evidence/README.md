# Evidence & provenance

## Target

| | |
|---|---|
| File | `C:\Users\HP\Downloads\Solvely.apk` |
| Package | `com.solvely.photo.math.solver.calculator.ai` |
| Version | 3.0.6 (126) |
| Codename | `panda` |
| SHA-256 | `60f3f35c92d1e96beb7e795e54721a29064285dac9e32e3e00341851544792a1` |
| Signing | Play App Signing, v2 + v3 |
| minSdk / targetSdk | 26 / 36 |

## Tools

| Tool | Version | Role |
|---|---|---|
| REA | `rea-agents` 6.10.1 (`scripts/rea.mjs`) | package inspection + class search |
| JADX headless MCP | 0.7.1 (`jadx-headless-mcp-0.7.1-all.jar`, SHA-256 `6e5eacf500b64292bfb73c49797c1958f6ee44646e43e868039ae7feb573ff75`) | decompilation (same engine REA wraps) |
| Node | 24.22.3 | REA host |

REA CLI was used instead of the MCP server because the MCP server process was started without `REA_JADX_MCP_JAR` and returned `capability_unavailable` / `unsupported_provider`. Required env for CLI:

```
REA_JADX_MCP_JAR=C:\Users\HP\AppData\Local\Temp\opencode\rea-jadx\jadx-headless-mcp-0.7.1-all.jar
REA_JADX_HEAP_MIB=1500
REA_JADX_OPERATION_TIMEOUT_MS=600000
```

Each Android call reloads the 133 MB APK into a fresh JVM (2–4 min) and copies it to `%TEMP%\rea-android-*` (168 MB).

## Successful REA evidence

| File | Bytes | SHA-256 | Notes |
|---|---|---|---|
| `rea-package.json` | 283,927 | `ec3cfba0c2d706ea9cb57fd1fa47ce5fe3bc135aa493044699185ac038d8ef8d` | `inspect-android-package` evidence bundle (artifacts/captures/records) |
| `rea-package-summary.json` | 130,127 | — | human-readable summary |
| `rea-search-tutor.json` | 9,870 | `a3e58b76e4e978a09e07a8c8c1b0785eb178ff3482de1a45122e4916fb946adc` | `search_android_classes Tutor`, evidence id `ev_4c167bc25922b38290976d34d92ba2d1232005251ede2d9e69962d59956697f7` |

The package evidence records the APK identity above and the provider/version used.

Notes:

* `search_android_classes Tutor` had no direct class-name hits in the summary (`items` empty), but REA's call record confirms the search ran against the APK with the expected JADX bridge hash; the tutor classes were located by package inspection + JADX output instead.
* `inspect-android-package` confirmed every DEX/provider source root used by the archive (`classes`…`classes8`).

## Failed REA step (documented, not hidden)

Method-level evidence (`inspect-android-method`) was attempted for:

```
com.mathsolvenow.panda.ui.main.aitutor.AiTutorViewModel#f
com.mathsolvenow.panda.ui.appweb.AppWebFragment#A0
```

Both failed during the JADX call:

```json
{
  "code": "execution_failure",
  "category": "execution_failure",
  "message": "The jadx provider could not complete inspect_android_method …",
  "details": {
    "provider_id": "jadx",
    "operation": "inspect_android_method",
    "diagnostics": {
      "reason": "ENOSPC: no space left on device, write"
    }
  }
}
```

Cause: analysis machine has 3.8 GB RAM and ~28 MB free disk at the time; JADX copies the APK (168 MB) plus caches before answering. The REA method job was terminated to avoid filling the system disk; `%TEMP%\rea-android-*` was removed and the disk recovered to ~195 MB.

**Consequence:** method-level REA evidence is absent. All Java in this folder comes from JADX decompilation of the same APK with the same JADX engine/version, and the code was cross-checked against the REA package/class inventory. The method bodies quoted in the docs are verbatim JADX output.

## H5 evidence

The H5 SPA is not shipped in the APK (`app-assets/h5/` only contains `design-tokens.css`, `exam-prep.html`, `study-set.html`, `mathpix/bundle.js`). It was fetched from production:

* shell: `https://solvely.ai/home/app/whiteboard-tutor?app_container=android_app&app_presentation=page&app_bootstrap=1` → HTTP 200, 23,996 B
* 283 JS/CSS chunks + 12 MB whiteboard media, all HTTP 200
* capture date: 2026-12-10
* URLs and sizes are recorded in `../frontend/h5/live/{urls.txt,wb-assets.txt,wb-video-urls.txt}`

Live authenticated API capture was **not** possible: unauthenticated visitors are redirected to the marketing home page (`<title>Solvely - Take a Picture Math Solver Online</title>`), so no `/tutor` calls fire. The API contract in `backend/api/` was extracted statically from the shipped JS.

## Reproduction

```powershell
$env:REA_JADX_MCP_JAR="C:\Users\HP\AppData\Local\Temp\opencode\rea-jadx\jadx-headless-mcp-0.7.1-all.jar"
$env:REA_JADX_HEAP_MIB="1500"
$env:REA_JADX_OPERATION_TIMEOUT_MS="600000"
node C:\Users\HP\AppData\Local\npm-cache\_npx\af752b90495482d7\node_modules\rea-agents\scripts\rea.mjs `
  inspect-android-package C:\Users\HP\Downloads\Solvely.apk `
  --format json --evidence_output rea-package.json
```

Class search:

```powershell
node ...\rea.mjs search-android-classes C:\Users\HP\Downloads\Solvely.apk Tutor `
  --format json --evidence_output rea-search-tutor.json
```

H5 capture:

```bash
curl -sSL "https://solvely.ai/home/app/whiteboard-tutor?app_container=android_app&app_presentation=page&app_bootstrap=1" -o page.html
# then follow /assets/*.js modulepreloads and ./ imports breadth-first (see urls.txt)
```
