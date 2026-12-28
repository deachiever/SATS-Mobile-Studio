# SATS Mobile Studio — Phase 1 Implementation Report

**Date:** December 28, 2026  
**Project:** SATS Mobile Studio  
**Organization:** Smart Achiever Total Solutions Ltd.  
**Repository:** [https://github.com/deachiever/SATS-Mobile-Studio](https://github.com/deachiever/SATS-Mobile-Studio)  
**Development Branch:** `sats/phase-1`  
**Upstream Tracking:** [https://github.com/techjarves/Mobile-Harness](https://github.com/techjarves/Mobile-Harness) (`main` @ `96b1da08d03af4f2d63970a3794c7fda068948c4`)  
**Target Android Package:** `com.sats.mobilestudio`  
**Current Phase:** Phase 1 — Codebase Establishment, Baseline Cloud Build & Rebranding Specification (**COMPLETE**)

---

## 1. Executive Summary

Phase 1 has established an independently maintained **SATS Mobile Studio** repository under `deachiever/SATS-Mobile-Studio`, preserving 100% of upstream Mobile Harness commit history, submodules, and open-source licenses.

A cloud-assisted Android build pipeline (`.github/workflows/android-build.yml`) was created, debugged, hardened, and executed on GitHub Actions (`ubuntu-24.04` with JDK 17, Android SDK 36, Build-Tools 35.0.0, NDK `28.2.13676358`, and CMake `3.22.1`), producing a cryptographically verified, installable baseline debug APK (`app-online-debug.apk`, **106,494,999 bytes**) without installing any heavy NDK/CMake toolchains on the Android device.

In accordance with Phase 1 discipline, zero package renames or branding mutations were applied prior to verifying the baseline build, and existing workspaces (`DayMate`, `SATS Radio Studio`, and the installed `Mobile Harness` host app) remain completely untouched.

---

## 2. GitHub Repository & Branch Details

| Property | Value |
|---|---|
| **Repository URL** | [https://github.com/deachiever/SATS-Mobile-Studio](https://github.com/deachiever/SATS-Mobile-Studio) |
| **Origin Remote** | `https://github.com/deachiever/SATS-Mobile-Studio.git` |
| **Upstream Remote** | `https://github.com/techjarves/Mobile-Harness.git` |
| **Upstream Base Commit (`main`)** | `96b1da08d03af4f2d63970a3794c7fda068948c4` (`release: prepare Mobile Harness v1.0.7`) |
| **Active Development Branch** | `sats/phase-1` |
| **Verified Baseline Build Commit** | `e7b9142be69731a4800bcfff9d97cb50b9d2d683` (`ci: fix Android SDK setup and harden baseline build workflow`) |
| **Submodule: `third_party/libandroid-shmem`** | `7f0bd7e25dbdd146265aff7c6a890029e374622d` |
| **Submodule: `third_party/proot`** | `61681c6481197e3c0cec6726075053adb740f235` |

### History & Attribution Integrity
* Full upstream commit history is intact on both `main` and `sats/phase-1` (no squashing, rebasing, or history rewriting).
* Original `LICENSE` (`MIT License — Copyright (c) 2026 Mobile Harness Contributors`) and bundled license notices under `app/src/main/assets/licenses/` are preserved verbatim.

---

## 3. Cloud Build Workflow & Baseline Build Results

### 3.1 Workflow Location & Configuration
* **Workflow Path:** `.github/workflows/android-build.yml`
* **Workflow Name:** `Android baseline build`
* **Triggers:** `push` on `sats/phase-1` and manual `workflow_dispatch`
* **Permissions:** Principle of least privilege (`contents: read`), zero hardcoded secrets or signing keys

### 3.2 Pinned Toolchain Environment

| Component | Pinned Version | Verification in CI |
|---|---|---|
| **Runner OS** | `ubuntu-24.04` | GitHub-hosted x86_64 Linux runner |
| **JDK** | Eclipse Temurin `17` (`actions/setup-java@v6.3.0`) | `17.0.21+2` verified via `java -version` |
| **Android SDK Setup** | `android-actions/setup-android@v4.0.4` | `cmdline-tools` `15859902` + `platform-tools` |
| **Android SDK Platform** | `platforms;android-36` | Matches `compileSdk = 36` |
| **Android Build-Tools** | `build-tools;35.0.0` | Verified present before Gradle launch |
| **Android NDK** | `ndk;28.2.13676358` (NDK r28c) | Required for 16 KiB page-size ELF LOAD segments (`-Wl,-z,max-page-size=16384`) |
| **CMake** | `cmake;3.22.1` | Required by `externalNativeBuild.cmake.version` |
| **Gradle / AGP / Kotlin** | Gradle `8.14` (`gradlew`), AGP `8.13.2`, Kotlin `2.2.21` | `gradle/actions/setup-gradle@v6.5.0` |
| **Bundled Agent Asset** | `pocketdev-agy-arm64-2026.09.1.tar.zst` | Downloaded from `runtime-2026.09.4` and SHA-256 verified (`a659ab9188956fc4721ca86fb21b5118e0e489f47a5e02ae6b4f2fb423659d78`) |

### 3.3 Build Execution & Remediation Record

1. **Initial Run (`41144730449`) — Failed in 32s (Root Cause Identified & Resolved):**
   * *Failure:* An earlier draft using `android-actions/setup-android@v3` aborted during `Set up Android SDK` because `v3` defaults to requesting the deprecated `tools` SDK package (`Warning: Failed to find package 'tools'`, `sdkmanager` exit code 1).
   * *Fix (`e7b9142`):* Upgraded to `android-actions/setup-android@v4.0.4` (`packages: "platform-tools"`), explicitly accepted SDK licenses prior to invoking `sdkmanager --install`, pinned all SDK/NDK/CMake packages, and verified SHA-256 integrity of the Antigravity runtime bundle.

2. **Verified Baseline Run (`52296399537`) — Succeeded in 3m 33s:**
   * **Run URL:** [https://github.com/deachiever/SATS-Mobile-Studio/actions/runs/52296399537](https://github.com/deachiever/SATS-Mobile-Studio/actions/runs/52296399537)
   * **Job ID:** `161732166852` (`Build online debug APK`)
   * **Gradle Task:** `./gradlew --no-daemon --stacktrace --console=plain :app:assembleOnlineDebug`
   * **Gradle Result:** `BUILD SUCCESSFUL in 2m 46s` (`42 actionable tasks: 42 executed`), including `:app:configureCMakeDebug[arm64-v8a]`, `:app:buildCMakeDebug[arm64-v8a]`, `:app:compileOnlineDebugKotlin`, and `:app:packageOnlineDebug`.

### 3.4 Verified APK Artifact Details

The uploaded artifact was downloaded and inspected using `aapt2`, `apksigner`, `unzip`, and `sha256sum`:

| Metric | Verified Value |
|---|---|
| **Artifact Name** | `sats-mobile-studio-baseline-online-debug` |
| **Artifact ID** | `18051481212` |
| **Artifact Download URL** | [https://github.com/deachiever/SATS-Mobile-Studio/actions/runs/52296399537/artifacts/18051481212](https://github.com/deachiever/SATS-Mobile-Studio/actions/runs/52296399537/artifacts/18051481212) |
| **Artifact Zip Size / Digest** | `59,537,551 bytes` / `sha256:d19fd7d6812eaf6da477f6478007cb4c6e6c9443eb7f70ffcdcc4838ea6d3079` |
| **Extracted APK Filename** | `app-online-debug.apk` |
| **Extracted APK Exact Size** | `106,494,999 bytes` (~101.56 MiB) |
| **Extracted APK SHA-256** | `e6f4db0c84cb3a900d85cfbaed0318a8b31bf50c71c0bb3d4962465fc580a7ce` |
| **APK Badging (`aapt2`)** | `package: name='com.jarves.mh' versionCode='8' versionName='1.0.7' compileSdkVersion='36' minSdkVersion='28' targetSdkVersion='28'` |
| **APK Signature (`apksigner`)** | `Verifies` — APK Signature Scheme v2 (`true`) |
| **Compiled ARM64 JNI Libraries** | `libpocketspawn.so`, `libproot.so`, `libprootloader.so`, `libtalloc.so`, `libandroid-shmem.so`, `libzstd-jni-1.5.7-12.so`, `libandroidx.graphics.path.so` |
| **Bundled Assets Verified** | `assets/runtime/pocketdev-agy-arm64-2026.09.1.tar.zst` (41,870,025 B) + all 4 license files under `assets/licenses/` |

---

## 4. Outstanding Problems & Technical Observations

1. **Non-Blocking Compiler & Gradle Notices:**
   * `gradle/actions/setup-gradle` emitted an informational notice that Gradle `8.14` has newer patch releases available (`8.14.3+`); `gradlew` currently matches upstream's tested wrapper and builds cleanly.
   * Upstream `third_party/proot` emits expected C compiler warnings under Clang (NDK 28) such as `-Wdeprecated-declarations` (`mktemp`, `talloc_autofree_context`) and `-Wsign-compare`. These originate in upstream PRoot C sources and do not affect binary execution or 16 KiB page alignment.
2. **Target SDK Dual-Mode Requirement:**
   * Direct-install APKs intentionally keep `targetSdk = 28` (`playBuild = false`) so Android allows executing binaries from the app's private data directory for PRoot without SELinux `W^X` untrusted-app exec blocks on newer Android versions. Phase 2 must preserve `targetSdk = 28` for direct installable SATS APKs so side-by-side installation and PRoot execution continue working identically on Android 10–16 devices.
3. **Upstream Hardcoded Update & Runtime URLs:**
   * `app/build.gradle.kts` currently points `appUpdateManifestUrl` to `techjarves/Mobile-Harness/releases/latest/download/mobile-harness-update.json` and `runtimeReleaseBaseUrl` to `techjarves/Mobile-Harness/releases/download/runtime-2026.09.4`. In Phase 2, `appUpdateManifestUrl` must be repointed to `deachiever/SATS-Mobile-Studio` (or disabled until SATS publishes signed release manifests) so `AppUpdater` never prompts to install an incompatible `com.jarves.mh` package over `com.sats.mobilestudio`. (Runtime tarballs can continue pulling from upstream releases or be mirrored to SATS releases.)

---

## 5. SATS Branding & Package Renaming Specification (Phase 2 Blueprint)

No branding or package mutations have been applied yet. Below is the complete, file-accurate refactoring specification required to produce the first `com.sats.mobilestudio` build in Phase 2.

### 5.1 Proposed Identity
* **Product Name:** `SATS Mobile Studio`
* **Developer / Company:** `Smart Achiever Total Solutions Ltd.`
* **Short Description:** `AI-powered mobile application development studio.`
* **Target Package / Application ID:** `com.sats.mobilestudio`

### 5.2 Complete Change Matrix Across the Codebase

#### 1. Namespace, Application ID & Build Endpoints (`app/build.gradle.kts`, `settings.gradle.kts`)
* `settings.gradle.kts`: `rootProject.name = "SATS-Mobile-Studio"`
* `app/build.gradle.kts`:
  * Line 55: `namespace = "com.sats.mobilestudio"`
  * Line 75: `applicationId = "com.sats.mobilestudio"`
  * Line 17: `privacyPolicyUrl` default -> `https://github.com/deachiever/SATS-Mobile-Studio/blob/main/PRIVACY.md`
  * Line 31: `appUpdateManifestUrl` -> `https://github.com/deachiever/SATS-Mobile-Studio/releases/latest/download/sats-mobile-studio-update.json`
  * Signing env var prefixes: support `SATS_UPLOAD_STORE_FILE` / `SATS_UPLOAD_STORE_PASSWORD` / `SATS_UPLOAD_KEY_ALIAS` / `SATS_UPLOAD_KEY_PASSWORD` (with fallback compatibility).

#### 2. Native C / JNI & CMake (`app/src/main/cpp/`)
* `app/src/main/cpp/pocket_spawn.c` — JNI symbol names are bound strictly to the Kotlin class package (`com.sats.mobilestudio.runtime.NativeSpawn`):
  * Line 18: `Java_com_jarves_mh_runtime_NativeSpawn_spawn` -> `Java_com_sats_mobilestudio_runtime_NativeSpawn_spawn`
  * Line 128: `Java_com_jarves_mh_runtime_NativeSpawn_waitFor` -> `Java_com_sats_mobilestudio_runtime_NativeSpawn_waitFor`
  * Line 140: `Java_com_jarves_mh_runtime_NativeSpawn_kill` -> `Java_com_sats_mobilestudio_runtime_NativeSpawn_kill`
* `app/src/main/cpp/CMakeLists.txt`:
  * Line 5: Update fatal arch error string to `"SATS Mobile Studio currently supports only arm64-v8a"`.
  * Line 28: Update default ashmem fallback tmp macro `_PATH_TMP="/data/data/com.sats.mobilestudio/cache/"` (at runtime `TMPDIR` is also passed dynamically via environment).

#### 3. Kotlin Source & Unit Test Package Hierarchy (`55` Kotlin files)
* Relocate main sources (`39` files):
  * `app/src/main/java/com/jarves/mh/**` -> `app/src/main/java/com/sats/mobilestudio/**`
* Relocate unit tests (`16` files):
  * `app/src/test/java/com/jarves/mh/**` -> `app/src/test/java/com/sats/mobilestudio/**`
* Update `package com.jarves.mh...` and `import com.jarves.mh...` declarations (including inline fully-qualified references in `MainViewModel.kt`, `AppPreferences.kt`, `RuntimeSetupService.kt`, `RuntimeInstaller.kt`, `ClaudeRuntimeBridge.kt`, `DshRuntimeBridge.kt`, `AntigravityRuntimeBridge.kt`, `AntigravityAuthController.kt`, `LocalFormatGateway.kt`, and `RuntimeBridge.kt`).

#### 4. Application Labels & Localized Strings (`app/src/main/res/values*/`)
* Across default `values/` and all 5 localized resource directories (`values-ar/`, `values-es/`, `values-hi/`, `values-ru/`, `values-zh/`):
  * `strings.xml` (Line 2): `<string name="app_name">SATS Mobile Studio</string>`
  * Replace user-facing occurrences of `"Mobile Harness"` and `"PocketDev"` across `strings.xml`, `strings_workspace.xml`, `strings_runtime.xml`, `strings_messages.xml`, `strings_android.xml`, and `strings_settings.xml` with `"SATS Mobile Studio"`, while preserving developer attribution in the About / Open-Source Licenses section.

#### 5. Launcher Icons, Notification Icon & Splash / Window Styling
* **Launcher Icons:**
  * `app/src/main/res/drawable/ic_launcher_background.xml` — SATS brand background gradient/solid vector.
  * `app/src/main/res/drawable/ic_launcher_foreground.xml` — SATS Mobile Studio emblem vector (adaptive 108dp safe-zone inset).
  * `app/src/main/res/drawable/ic_launcher.xml` — Combined legacy vector drawable.
  * `app/src/main/res/mipmap-anydpi-v26/ic_launcher.xml` & `ic_launcher_round.xml` — Adaptive icon bindings (`@drawable/ic_launcher_background` + `@drawable/ic_launcher_foreground`).
  * `app/src/main/res/drawable/ic_notification.xml` — Monochrome status-bar silhouette icon for foreground services.
* **Splash Screen / Launch Window:**
  * There is no separate `SplashActivity` or `androidx.core:core-splashscreen` dependency; Android 12+ system splash derives automatically from the window background in `app/src/main/res/values/themes.xml` and adaptive `@mipmap/ic_launcher`. Updating `themes.xml` (`android:windowBackground` / status & navigation bar colors) plus the adaptive icon styles the cold-start splash cleanly.

#### 6. App Themes & Colours
* `app/src/main/res/values/themes.xml`:
  * Rename style `Theme.PocketDev` -> `Theme.SatsMobileStudio` (and update `android:theme="@style/Theme.SatsMobileStudio"` in `AndroidManifest.xml` line 23).
* `app/src/main/java/com/sats/mobilestudio/ui/theme/Theme.kt`:
  * Define SATS brand palette tokens (e.g., SATS Deep Navy `#0A0F1C` background, `#111A2E` surface, SATS Electric Cyan/Blue `#2563EB` / `#38BDF8` primary, SATS Emerald/Gold accent) and provide `SatsMobileStudioTheme` composable (aliasing or replacing `PocketTheme` across `MainActivity.kt` and UI screens).

#### 7. Deep Links, OAuth Callbacks & Authentication Flows
* **AndroidManifest Deep Links:** Confirmed **none** exist in `AndroidManifest.xml` (only `MAIN`/`LAUNCHER` on `.MainActivity`). No custom URL scheme collisions exist.
* **GitHub OAuth (`GitHubClient.kt`):** Uses standard RFC 8628 Device Authorization Flow (`https://github.com/login/device/code` -> `https://github.com/login/device`) with no redirect URI callback dependency on package ID.
* **Antigravity OAuth (`AntigravityAuthController.kt`):** Launches official `agy` CLI inside a PRoot PTY with `SSH_CONNECTION="127.0.0.1 1 127.0.0.1 1"` to invoke Google's copy-paste authorization code flow, storing tokens at `${filesDir}/runtime/ubuntu/root/.gemini/antigravity-cli/antigravity-oauth-token`. Completely independent of Android deep links.
* **Claude Login:** Handled inside PRoot CLI session (`ClaudeRuntimeBridge.kt`), independent of Android intent filters.

#### 8. FileProvider Authorities
* `app/src/main/AndroidManifest.xml` (Line 54): Uses `android:authorities="${applicationId}.files"`, which automatically resolves to `com.sats.mobilestudio.files`.
* Kotlin callers (`AndroidAppInstaller.kt:49`, `MainViewModel.kt:1711,4498,4587`, `PocketDevApp.kt:6175`) all dynamically compute `"${context.packageName}.files"` / `"${app.packageName}.files"`. Because the authority is parameterized, `com.sats.mobilestudio` can coexist side-by-side on the same phone with `com.jarves.mh` without `INSTALL_FAILED_CONFLICTING_PROVIDER` errors!

#### 9. Runtime Paths, Intents, WakeLocks & Storage Identifiers
* **App Data & PRoot Paths:** Resolved dynamically via `context.filesDir` (`/data/user/0/com.sats.mobilestudio/files/runtime/ubuntu` and `/data/user/0/com.sats.mobilestudio/files/workspaces/<projectId>`), ensuring total filesystem isolation from the installed `com.jarves.mh` app.
* **Internal Runtime Compatibility Markers (Keep Stable):** Internal PRoot guest filenames like `/pocket-bridge`, `/root/.gradle/init.d/pocketdev-android.gradle`, and tarball names (`pocketdev-core-arm64-*.tar.zst`) match the prebuilt Ubuntu rootfs tarballs and should remain compatible unless custom runtime tarballs are built.
* **Broadcast & Service Action Constants / WakeLocks / Commands to Rename:**
  * `AndroidAppInstaller.kt` (Lines 112–115): `com.sats.mobilestudio.action.APK_INSTALL_RESULT` and `com.sats.mobilestudio.extra.*`
  * `RuntimeExecutionService.kt` (Lines 145, 162–167): WakeLock tag `"com.sats.mobilestudio:active-coding-task"` and `com.sats.mobilestudio.*_RUNTIME` actions
  * `RuntimeSetupService.kt` (Lines 357, 375–376): WakeLock tag `"com.sats.mobilestudio:runtime-setup"` and `com.sats.mobilestudio.START_SETUP` / `STOP_SETUP`
  * `MainViewModel.kt` (Line 5386): `LOGCAT_GRANT_COMMAND = "adb shell pm grant com.sats.mobilestudio android.permission.READ_LOGS"`
  * `AndroidProjectTemplateGenerator.kt` (Line 11): Default template package prefix `"com.sats.$suffix"` (optional enhancement for new client apps created in SATS Mobile Studio).
  * `TerminalScreen.kt` (Lines 376, 533) & `RuntimeInstaller.kt` (Line 1358): Shell display prompt `root@sats-studio:...#`.
  * `ApiKeyVault.kt` (`sats_secrets` / Keystore alias `sats-provider-key`), `data_extraction_rules.xml` (`<exclude domain="sharedpref" path="sats_secrets.xml" />`), `AppPreferences.kt` & `LocaleHelper.kt` (`sats_preferences`).

---

## 6. Licensing & Security Audit Findings

### 6.1 Licensing & Redistribution Compliance

| Component | License | Location in Repo / APK | SATS Redistribution Obligation |
|---|---|---|---|
| **Mobile Harness Host Code** | **MIT License** | `LICENSE`, `assets/licenses/claude-code-android-MIT.txt` | Keep `Copyright (c) 2026 Mobile Harness Contributors` alongside Smart Achiever Total Solutions Ltd. copyright notice in `LICENSE` and About UI. |
| **PRoot (`libproot.so`, `libprootloader.so`)** | **GPL v2.0** | `third_party/proot`, `assets/licenses/proot-GPL-2.0.txt` | **Strict Copyleft (Process-isolated binary):** PRoot is invoked via `execve` as separate processes (`libproot.so`), not linked into Kotlin/JVM app code. Any distributed SATS APK containing `libproot.so` must provide or point to the complete corresponding C source (`third_party/proot` + `app/src/main/cpp/CMakeLists.txt`). Keeping the repository source public (or providing a written source offer) satisfies GPL v2.0. |
| **Talloc (`libtalloc.so`)** | **LGPL v3.0+** | `third_party/talloc`, `assets/licenses/talloc-LGPL-3.0-or-later.txt` | Dynamically linked shared library (`libtalloc.so`) used by PRoot. Retain LGPL v3 notice and source in `third_party/talloc`. |
| **libandroid-shmem (`libandroid-shmem.so`)** | **BSD 3-Clause** | `third_party/libandroid-shmem`, `assets/licenses/libandroid-shmem-BSD-3-Clause.txt` | Retain 3-clause BSD copyright notice. |
| **AndroidX, Jetpack Compose, Kotlin Coroutines, Commons Compress** | **Apache License 2.0** | Maven dependencies (`app/build.gradle.kts`) | Permissive; retain standard Apache 2.0 attribution notices. |
| **zstd-jni (`1.5.7-12`)** | **BSD 2-Clause** | Maven AAR (`libzstd-jni-1.5.7-12.so`) | Permissive; include BSD notice in third-party attributions. |
| **Bundled / Downloaded Agent CLIs (`agy`, `claude`, `dsh`)** | **Proprietary / Respective Vendor Terms** | `pocketdev-agy-arm64-*.tar.zst` & on-demand bundles | Governed by Google Antigravity, Anthropic Claude Code, and DeepSeek Harness terms; users authenticate directly with their own accounts/API keys. |

### 6.2 Security Findings & Antigravity Permission-Bypass Review

1. **Antigravity `--dangerously-skip-permissions` Flag (`AntigravityRuntimeBridge.kt:680`):**
   * **Finding:** `antigravityCommand()` unconditionally appends `--dangerously-skip-permissions` (with `--print-timeout 60m`) when launching `agy --input-format stream-json --output-format stream-json`. Because `agy` closes `stdin` after sending the initial JSON request (`process.outputStream.close()` at line 365), interactive tool-approval prompts over `stdio` are not currently wired for Antigravity, and UI string `ws_agy_auto_approval_warning` warns the user that automatic tool approval is active.
   * **Containment & Mitigations Present:**
     * Execution runs unprivileged inside the app's private PRoot container; workspace prompt injection restricts operations to `/workspace/<projectSlug>`.
     * `WorkspaceCheckpoints` snapshots the workspace prior to every prompt so any unwanted file mutation can be reviewed in diff view and rolled back in one tap.
   * **Phase 2 / Phase 3 Security Recommendation:** Add an explicit user-controllable toggle in SATS Mobile Studio Settings (*"Autonomous Tool Execution for Antigravity"* — enabled only after explicit opt-in acknowledgment, or configurable per-project) and ensure sensitive paths outside `/workspace/<projectSlug>` are never bind-mounted writable.
2. **Credential Storage & Redaction Posture:**
   * **API Keys (`ApiKeyVault.kt`):** Encrypted with AES/GCM/NoPadding (`128-bit` auth tag) backed by Android Hardware Keystore (`KeyProperties.PURPOSE_ENCRYPT | PURPOSE_DECRYPT`), stored in `pocket_secrets.xml`, which is excluded from cloud backup and device transfer in `data_extraction_rules.xml` (`android:allowBackup="false"`).
   * **Network Transport (`network_security_config.xml`, `LocalNetwork.kt`):** `usesCleartextTraffic="false"`; plain `http://` is rejected for all public hosts and permitted strictly for loopback/RFC1918 local preview testing.
   * **No Credential Leakage:** Verified that zero OAuth tokens, personal access tokens, signing keys, or API keys exist anywhere in the repository, workflow YAML, or commit history (`test-secrets.properties` is untracked/absent and defaults to `""`).

---

## 7. Existing Projects & Device Environment Protection

* **Mobile Harness (`com.jarves.mh`):** Untouched and running normally.
* **DayMate & SATS Radio Studio:** Untouched; zero files outside `/workspace/swift-bose` were modified.
* **Phone Storage & Toolchain:** Zero NDK, CMake, or SDK packages were installed on the device. The temporary APK download used for cryptographic verification was immediately cleaned up after `aapt2`/`apksigner` inspection.

---

## 8. Phase 1 Completion Checklist

- [x] **1. SATS repository established:** `https://github.com/deachiever/SATS-Mobile-Studio` (`sats/phase-1` branch + `upstream` remote).
- [x] **2. Upstream history and licensing preserved:** Full commit history (`96b1da0`), submodules, `LICENSE`, and `assets/licenses/*` intact.
- [x] **3. Cloud build workflow runs successfully:** `.github/workflows/android-build.yml` succeeded in Run `#52296399537` (3m 33s).
- [x] **4. Valid baseline APK generated:** `app-online-debug.apk` (`106,494,999` bytes, APK Signature Scheme v2 verified, SHA-256 `e6f4db0c84cb3a900d85cfbaed0318a8b31bf50c71c0bb3d4962465fc580a7ce`).
- [x] **5. Branding specification documented:** Complete file-by-file refactoring blueprint documented in Section 5.
- [x] **6. Next steps for first SATS-branded APK presented:** Detailed Phase 2 execution plan outlined in Section 9.

---

## 9. Recommended Phase 2 Plan — Creating the First SATS-Branded APK

With a proven 3.5-minute cloud CI build baseline in place, Phase 2 should proceed incrementally on a dedicated branch (`sats/phase-2-rebrand` branched from `sats/phase-1`):

1. **Step 1 — Package & JNI Refactor (`com.sats.mobilestudio`):**
   * Create branch `sats/phase-2-rebrand`.
   * Update `namespace` and `applicationId` in `app/build.gradle.kts` to `com.sats.mobilestudio`, repoint `appUpdateManifestUrl` to `deachiever/SATS-Mobile-Studio`, and update `settings.gradle.kts`.
   * Rename JNI functions in `app/src/main/cpp/pocket_spawn.c` (`Java_com_sats_mobilestudio_runtime_NativeSpawn_*`) and `_PATH_TMP` in `CMakeLists.txt`.
   * Move `app/src/main/java/com/jarves/mh` and `app/src/test/java/com/jarves/mh` to `com/sats/mobilestudio`, updating package/import statements, service/installer Intent action prefixes, WakeLock tags, and `sats_secrets` / `sats_preferences` storage names (updating `data_extraction_rules.xml` in lockstep).
2. **Step 2 — SATS Visual Identity & Resource Rebranding:**
   * Apply SATS Mobile Studio colors and `Theme.SatsMobileStudio` in `themes.xml` and `Theme.kt`.
   * Replace adaptive launcher icon vectors (`ic_launcher_background.xml`, `ic_launcher_foreground.xml`, `ic_launcher.xml`) and `ic_notification.xml` with SATS Mobile Studio brand assets.
   * Update `app_name` and user-facing brand strings across `values/` and localized `values-*` resources while preserving upstream open-source attribution in the About / Licenses view.
3. **Step 3 — Security & Update Hardening:**
   * Add an explicit user confirmation / toggle around Antigravity's `--dangerously-skip-permissions` execution mode.
   * Update CI artifact naming to `sats-mobile-studio-online-debug` and execute `./gradlew testOnlineDebugUnitTest :app:assembleOnlineDebug` in GitHub Actions.
4. **Step 4 — Side-by-Side On-Device Verification:**
   * Download the signed `com.sats.mobilestudio` debug APK from GitHub Actions onto the Android phone.
   * Install it **side-by-side** alongside the existing `Mobile Harness` (`com.jarves.mh`) app (zero interference due to isolated package ID, FileProvider authority `com.sats.mobilestudio.files`, and app-private `/data/user/0/com.sats.mobilestudio` directory).
   * Verify cold launch, SATS branding, PRoot Ubuntu bootstrap, NativeSpawn PTY terminal, and AI provider connectivity on-device.
