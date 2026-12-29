# SATS Mobile Studio — Phase 2 Rebranding & First Branded APK Report

**Project:** SATS Mobile Studio  
**Developer / Company:** Smart Achiever Total Solutions Ltd.  
**Repository:** [https://github.com/deachiever/SATS-Mobile-Studio](https://github.com/deachiever/SATS-Mobile-Studio)  
**Branch:** `sats/phase-2-rebrand`  
**Build Commit:** `0a9e747` (`Rebrand application to SATS Mobile Studio (com.sats.mobilestudio)`)  
**Upstream Foundation:** [https://github.com/techjarves/Mobile-Harness](https://github.com/techjarves/Mobile-Harness) (`main` @ `96b1da08d03af4f2d63970a3794c7fda068948c4`)  
**Date:** December 29, 2026

---

## 1. Executive Summary

Phase 2 is complete. **SATS Mobile Studio** (`com.sats.mobilestudio`) has been cleanly refactored from the verified Phase 1 baseline, tested across all 19 JVM unit test suites (99/99 tests passing), compiled with Android NDK `28.2.13676358` and CMake `3.22.1` in GitHub Actions, and independently verified using `aapt2`, `apksigner`, and ELF symbol inspection.

Because the application package (`com.sats.mobilestudio`), FileProvider authority (`com.sats.mobilestudio.files`), Android Keystore alias (`sats-provider-key`), SharedPreferences stores (`sats_preferences`, `sats_secrets`), and native `libandroid-shmem` cache path (`/data/data/com.sats.mobilestudio/cache/`) are completely isolated from `com.jarves.mh`, this APK installs **side-by-side** on your Android device without touching or disturbing your existing Mobile Harness environment, DayMate, or SATS Radio Studio.

---

## 2. Rebranding & Package Refactoring Matrix Applied

| Component | Baseline (`sats/phase-1`) | SATS Mobile Studio (`sats/phase-2-rebrand`) | Verification |
| :--- | :--- | :--- | :--- |
| **Root Gradle Project** | `Mobile-Harness` | `SATS-Mobile-Studio` (`settings.gradle.kts`) | Verified |
| **Namespace & `applicationId`** | `com.jarves.mh` | `com.sats.mobilestudio` (`app/build.gradle.kts`) | `aapt2 dump badging` |
| **Kotlin Source Tree (39 files)** | `app/src/main/java/com/jarves/mh/**` | `app/src/main/java/com/sats/mobilestudio/**` | Compiled & packaged |
| **JVM Unit Test Tree (16 files)** | `app/src/test/java/com/jarves/mh/**` | `app/src/test/java/com/sats/mobilestudio/**` | 19 suites, 99 tests passed |
| **C/JNI Exports (`pocket_spawn.c`)** | `Java_com_jarves_mh_runtime_NativeSpawn_*` | `Java_com_sats_mobilestudio_runtime_NativeSpawn_{spawn,waitFor,kill}` | Verified in `libpocketspawn.so` |
| **Native Shared Memory (`CMakeLists.txt`)** | `/data/data/com.jarves.mh/cache/` | `/data/data/com.sats.mobilestudio/cache/` | Verified in `libandroid-shmem.so` |
| **FileProvider Authority** | `com.jarves.mh.files` | `com.sats.mobilestudio.files` (`${applicationId}.files`) | Isolated per app ID |
| **Keystore & Preferences** | `mh-provider-key`, `mh_preferences`, `mh_secrets` | `sats-provider-key`, `sats_preferences`, `sats_secrets` (+ backup exclusion rules) | Verified in source & XML |
| **Visual Identity & Theme** | `Theme.MobileHarness` / `PocketTheme` | `Theme.SatsMobileStudio` / `SatsMobileStudioTheme` (`#0A0F1C` deep navy, `#38BDF8` sky cyan, `#818CF8` indigo, `#34D399` emerald, `#FBBF24` gold) | Adaptive icons + Material 3 |
| **Launcher & Notification Icons** | Upstream icons | Custom SATS studio rounded tile with `< / >` code chevrons & gold AI spark (`ic_launcher_*`, `ic_notification.xml`) | Compiled in APK resources |
| **Localization (`en`, `ar`, `es`, `hi`, `ru`, `zh`)** | Mobile Harness strings | `SATS Mobile Studio` + `Smart Achiever Total Solutions Ltd. · Built on Mobile Harness (MIT)` | All 6 locales updated |
| **URLs & Signing Env Vars** | `techjarves/Mobile-Harness` update/privacy URLs; `MH_UPLOAD_*` | `deachiever/SATS-Mobile-Studio` update & `PRIVACY.md` URLs; `SATS_UPLOAD_*` (with `MH_UPLOAD_*` fallback); runtime TAR.ZST bundles kept on verified upstream `runtime-2026.09.4` release | Verified |
| **Open-Source Licensing** | MIT, GPL-2.0, LGPL-3.0+, BSD-3-Clause | Dual copyright (`Smart Achiever Total Solutions Ltd.` + `Mobile Harness Contributors`) in `LICENSE`; all 4 bundled license files preserved in `assets/licenses/` | Verified inside APK |

---

## 3. Cloud CI Build & Test Results

* **Workflow:** [`.github/workflows/android-build.yml`](.github/workflows/android-build.yml)
* **GitHub Actions Run:** [Run #52485818209](https://github.com/deachiever/SATS-Mobile-Studio/actions/runs/52485818209)
* **Status:** **Succeeded in 3m 56s**
* **Unit Test Report Artifact:** [`sats-mobile-studio-unit-test-reports` (Artifact #18130092263)](https://github.com/deachiever/SATS-Mobile-Studio/actions/runs/52485818209/artifacts/18130092263)
  * **Result:** `19` test suites, `99` tests executed, `0` failures, `0` errors, `0` skipped.
* **Debug APK Artifact:** [`sats-mobile-studio-online-debug` (Artifact #18128564056)](https://github.com/deachiever/SATS-Mobile-Studio/actions/runs/52485818209/artifacts/18128564056) (`59,565,509` bytes compressed ZIP)

---

## 4. Independent APK Verification

The built artifact (`app-online-debug.apk`) was downloaded and inspected directly against Android Build Tools `35.0.0`:

* **Filename:** `app-online-debug.apk`
* **Exact Size:** `106,599,258` bytes (~101.66 MiB)
* **SHA-256:** `c076e6735aff5ac05d9ba057b78f3e6b8a20eaf45974bdde7d726c350a44d225`
* **Package Badging (`aapt2 dump badging`):**
  * `package: name='com.sats.mobilestudio' versionCode='8' versionName='1.0.7' compileSdkVersion='36'`
  * `minSdkVersion:'28'`, `targetSdkVersion:'28'` (retains proven Android PRoot execution compatibility)
  * `application-label:'SATS Mobile Studio'` across all locales
* **Cryptographic Signature (`apksigner verify`):**
  * `Verifies` — `Verified using v2 scheme (APK Signature Scheme v2): true`
* **Bundled ARM64 Native Binaries (`lib/arm64-v8a/`):**
  * `libpocketspawn.so` (`9,432` B) — exports `Java_com_sats_mobilestudio_runtime_NativeSpawn_{spawn,waitFor,kill}`
  * `libproot.so` (`256,912` B) & `libprootloader.so` (`19,528` B) — 16 KiB page-aligned NDK 28 binaries
  * `libtalloc.so` (`42,808` B)
  * `libandroid-shmem.so` (`18,784` B) — configured with `/data/data/com.sats.mobilestudio/cache/ashv_key_%d`
  * `libzstd-jni-1.5.7-12.so` (`628,680` B)
  * `libandroidx.graphics.path.so` (`10,096` B)
* **Bundled Runtime & License Assets:**
  * `assets/runtime/pocketdev-agy-arm64-2026.09.1.tar.zst` (`41,870,025` B)
  * `assets/licenses/claude-code-android-MIT.txt`
  * `assets/licenses/libandroid-shmem-BSD-3-Clause.txt`
  * `assets/licenses/proot-GPL-2.0.txt`
  * `assets/licenses/talloc-LGPL-3.0-or-later.txt`

---

## 5. Recommended Next Steps (Phase 3)

1. **On-Device Side-by-Side Smoke Test:**
   * Download `sats-mobile-studio-online-debug` from [GitHub Actions Run #52485818209](https://github.com/deachiever/SATS-Mobile-Studio/actions/runs/52485818209), extract `app-online-debug.apk`, and install it on your Android device.
   * Confirm side-by-side launch alongside Mobile Harness, verify the SATS theme and onboarding flow, and run a quick terminal/agent check.
2. **Merge to `main` & Tag First Release (`v1.0.0-sats.1`):**
   * Once on-device smoke testing looks good, merge `sats/phase-2-rebrand` into `main` and publish a signed release APK + `sats-mobile-studio-update.json` manifest on GitHub Releases.
3. **Phase 3 Feature & Security Enhancements:**
   * Expose an explicit user opt-in/confirmation UI toggle for Antigravity CLI's `--dangerously-skip-permissions` mode (currently defaulted via `antigravitySkipPermissions`).
   * Add SATS-curated Android & web project templates and custom system prompts tailored to Smart Achiever Total Solutions Ltd. workflows.
