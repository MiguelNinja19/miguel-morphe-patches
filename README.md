# 🧩 Miguel's Patches

Morphe patches by [@MiguelNinja19](https://github.com/MiguelNinja19).
Multiple apps supported — see the patch list below.

Everything here is AI‑generated

## 📥 Add to Morphe Manager

Tap this link on your Android device:

[➕Add Miguel's Patches to Morphe](https://morphe.software/add-source?github=MiguelNinja19/miguel-morphe-patches)

Or open Morphe Manager → **Sources → Add** and paste:

```
https://github.com/MiguelNinja19/miguel-morphe-patches
```

## 🩹 Patches

<!-- PATCHES_START EXPANDED -->
> **[v1.14.0-dev.18](https://github.com/MiguelNinja19/miguel-morphe-patches/releases/tag/v1.14.0-dev.18)**&nbsp;&nbsp;•&nbsp;&nbsp;`dev`&nbsp;&nbsp;•&nbsp;&nbsp;31 patches total
<details open>
<summary>📦 Hunter Assassin&nbsp;&nbsp;•&nbsp;&nbsp;2 patches</summary>
<br>

**🎯 Supported versions:**

| 2.041 |
| :---: |

| 💊&nbsp;Patch | 📜&nbsp;Description | ⚙️&nbsp;Options |
|----------|----------------|-----------|
| [Auto reward ads](#auto-reward-ads) | When a rewarded ad is closed, the game always thinks you watched the entire ad. You get the reward even if you skip or close the ad immediately. |  |
| [Unlimited gems, rubies & unlock all](#unlimited-gems-rubies-unlock-all) | Sets gems, rubies (diamonds), keys and tickets to 9999999. Unlocks VIP (removes ads + VIP rewards + Ninja Assassin VIP character), all assassin characters (2-44), including all Legendary characters (Scarecrow, Dracula, Thor, Wolverine, Myers, Santa, Grinch, Nutcracker, Cricket Player), and all special knives. |  |

</details>

<details open>
<summary>📦 Supreme Duelist Stickman&nbsp;&nbsp;•&nbsp;&nbsp;5 patches</summary>
<br>

**🎯 Supported versions:**

| 4.0.5 | 4.0.4 |
| :---: | :---: |

| 💊&nbsp;Patch | 📜&nbsp;Description | ⚙️&nbsp;Options |
|----------|----------------|-----------|
| [Bypass PairIP license check](#bypass-pairip-license-check) | No-ops LicenseClient.checkLicense(Context) and LicenseClient.initializeLicenseCheck() to prevent the PairIP license verification from running. Required for the app to start when installed via Morphe/SAI (not from Play Store). |  |
| [Free ads rewards (skip ad, grant unlock)](#free-ads-rewards-skip-ad-grant-unlock) | Patches ShowRewardedWeaponAd (and similar ad-reward methods) to skip the ad display and immediately grant the reward (weapon/skin/map unlock). Searches for the pattern 'ldr w9, [x8, #0xec]; cmp w9, #7; b.eq; cmp w9, #9; b.ne' and NOPs both conditional branches. This makes the code always fall through to the unlock branch regardless of ad state. Default OFF — enable only if you want all ad-rewarded content unlocked for free. |  |
| [Free in-app purchases (optional)](#free-in-app-purchases-optional) | Skips Google Play Billing and credits IAP items (Remove Ads) directly. OPTIONAL: The other patches already give you unlimited coins and no ads. |  |
| [Unlimited coins (real - patches coin deduction + branch)](#unlimited-coins-real-patches-coin-deduction-branch) | Real unlimited coins patch. Searches libil2cpp.so for the coin-deduction pattern (sub w8, w8, w21; ...; str w8, [xN, #0x18]; b.le/b.lt) and NOPs BOTH the str instruction AND the conditional branch that follows it. Previous version only NOPed the str, but the b.le still canceled purchases because the subs instruction set the 'less than' flag. |  |
| [Unlock all (weapons, skins, colors, modes, no ads + level bypass)](#unlock-all-weapons-skins-colors-modes-no-ads-level-bypass) | Hex patches libil2cpp.so to: (1) NOP level checks in AchatWeapon (pattern-based: searches for cmp w9, #51 + b.lt and cmp w9, #499 + b.lt). (2) NOP coin checks in AchatWeapon, AchatSkin, AchatColor (3x) (offset-based, verified on 67MB lib). (3) Patch RemoveAds.get_AdsRemoved to always return true. buyMiniGames is NOT patched (breaks mode init — use UnlimitedCoinsPatch to buy modes with infinite coins). Combined: unlimited coins + all weapons (no level req!) + all skins/colors + no ads. |  |

</details>

<details open>
<summary>📦 Emulador GBA - Jogos Retro&nbsp;&nbsp;•&nbsp;&nbsp;4 patches</summary>
<br>

**🎯 Supported versions:**

| 1.2.87 |
| :---: |

| 💊&nbsp;Patch | 📜&nbsp;Description | ⚙️&nbsp;Options |
|----------|----------------|-----------|
| [Bypass PairIP license check](#bypass-pairip-license-check) | Neutralises the complete PairIP enforcement chain, not only the public entry points: the SignatureCheck, the LicenseClient state machine and every failure/exit path (handleError, retryOrThrow, startErrorDialogActivity, startPaywallActivity, scheduleAppShutdown, exitAction, LicenseActivity). It also forces licenseCheckState to FULL_CHECK_OK at class-init time, so the PairIP VM startup program — which reads that field through JNI and initialises the virtualised methods/strings — sees a licensed app. Required for the app to start when installed via Morphe/SAI (not from the Play Store). |  |
| [Bypass PairIP manifest](#bypass-pairip-manifest) | Changes the application class from com.pairip.application.Application to com.from90s.emulators.play.application.EmulatorApp so the PairIP attachBaseContext hook never runs. The PairIP VM still starts from yk2.<clinit> and keeps initialising the virtualised methods. |  |
| [Remove ads](#remove-ads) | Removes all ads: rewarded videos, interstitials, app-open ads and the full-screen "The ad is loading..." wait dialog. Actions that required watching an ad (starting a game, saving/loading progress, downloading) proceed immediately. |  |
| [Unlock Premium](#unlock-premium) | Unlocks Premium (VIP) permanently. The subscription state is forced to active on every update (app start, RevenueCat refresh, restore), which also closes every ad gate and skips the paywall. |  |

</details>

<details open>
<summary>📦 Duck Life 4&nbsp;&nbsp;•&nbsp;&nbsp;2 patches</summary>
<br>

**🎯 Supported versions:**

| 2026.5.12 | 2026.4.30 | 2026.1.6 | 2025.3.21 | 2025.2.24 |
| :---: | :---: | :---: | :---: | :---: |

| 💊&nbsp;Patch | 📜&nbsp;Description | ⚙️&nbsp;Options |
|----------|----------------|-----------|
| [Bypass PairIP license check](#bypass-pairip-license-check) | No-ops LicenseClient.checkLicense(Context) and LicenseClient.initializeLicenseCheck() so the PairIP license verification never runs. Duck Life 4 ships the PairIP V2 client (Java only, no libpairipcore.so VM): the LicenseContentProvider starts the check before the Application class and shows a paywall / closes the app when it fails. Required for the app to start when installed via Morphe/SAI (not from the Play Store). |  |
| [Unlock full game (IAP entitlements)](#unlock-full-game-iap-entitlements) | Unlocks everything the paid/legacy version and the in-app purchases give in Duck Life 4: injects the four store product ids (full_game, ad_block, super_ad_block, upgrade_ad_block) as already-purchased into the Google Play Billing queryPurchases response, so the game's own entitlement pipeline marks the full version as bought and ads as blocked without contacting Google Play. Receipts are accepted because the game performs no signature validation. Requires the 'Bypass PairIP license check' patch to be enabled so the license screen doesn't block the app when installed outside the Play Store. |  |

</details>

<details open>
<summary>📦 The Battle of Polytopia&nbsp;&nbsp;•&nbsp;&nbsp;2 patches</summary>
<br>

**🎯 Supported versions:**

| 2.17.2.16299 |
| :---: |

| 💊&nbsp;Patch | 📜&nbsp;Description | ⚙️&nbsp;Options |
|----------|----------------|-----------|
| [Free in-app purchases](#free-in-app-purchases) | Patches the Google Play Billing bridge to report success and validate purchases. Handles crystal packs and other IAP items at the billing layer. For unlocking tribes and skins, use the 'Unlock all tribes' patch instead. |  |
| [Unlock all tribes](#unlock-all-tribes) | Unlocks all 20 tribes (Xinxi, Imperius, Bardur, Oumaji, Kickoo, Hoodrick, Luxidoor, Vengir, Zebasi, Aimo, Aquarion, Elyrion, Polaris, Magma, Yadakk, Quetzali, Cymanti, Swamp, Ikarus, Urkaz) and all skins by patching the native IL2CPP library (libil2cpp.so). Makes IsProductUnlocked return true, skips the purchase flow, and suppresses the 'Purchase error' dialog. Pure ARM64 hex patching, no smali, no extension. |  |

</details>

<details open>
<summary>📦 Plants vs. Zombies FREE&nbsp;&nbsp;•&nbsp;&nbsp;3 patches</summary>
<br>

**🎯 Supported versions:**

| 3.16.0 |
| :---: |

| 💊&nbsp;Patch | 📜&nbsp;Description | ⚙️&nbsp;Options |
|----------|----------------|-----------|
| [Free in-app purchases](#free-in-app-purchases) | When you try to buy something, the purchase is immediately marked as successful without contacting Google Play. The EA Nimble MTX system receives a null error (success) and grants the item. |  |
| [Free reward ads](#free-reward-ads) | When the game tries to show a rewarded ad, it immediately fires the ad-clicked and ad-closed callbacks without actually showing the ad. You get the reward instantly. |  |
| [Remove ads](#remove-ads) | Prevents video ads from loading. When the game tries to load an ad, nothing happens. Ads will not be shown. |  |

</details>

<details open>
<summary>📦 Climb!&nbsp;&nbsp;•&nbsp;&nbsp;2 patches</summary>
<br>

**🎯 Supported versions:**

| 6.0.6 | 6.0.5 |
| :---: | :---: |

| 💊&nbsp;Patch | 📜&nbsp;Description | ⚙️&nbsp;Options |
|----------|----------------|-----------|
| [Free in-app purchases](#free-in-app-purchases) | Skips purchase signature verification and forces billing to report success. Patches RunnerBillingSecurity.verifyPurchase to always return true, Purchase.isAcknowledged/getPurchaseState to return valid values, and the billing bridge callbacks. |  |
| [Remove ads](#remove-ads) | Simulates the purchase of the 'climbnoads' IAP product by injecting a fake Purchase into the purchase list when the game queries purchases. The game finds 'climbnoads' and treats No Ads as purchased. |  |

</details>

<details open>
<summary>📦 Oddmar&nbsp;&nbsp;•&nbsp;&nbsp;2 patches</summary>
<br>

**🎯 Supported versions:**

| 0.111 |
| :---: |

| 💊&nbsp;Patch | 📜&nbsp;Description | ⚙️&nbsp;Options |
|----------|----------------|-----------|
| [Free in-app purchases](#free-in-app-purchases) | Makes every IAP purchase succeed instantly without contacting Google Play Billing. When the user taps 'Buy' on any in-app product, the game credits the purchase immediately and skips the Play Store dialog. For Oddmar 0.111 the only IAP product is 'unlock_all_levels', so this patch gives a free full-game unlock on demand. Note: literal 'unlimited coins' (the in-game currency counter) requires native libil2cpp.so patching and is NOT covered by this Java patch. |  |
| [Unlock full game](#unlock-full-game) | Unlocks the full game (all levels, all worlds) by intercepting the IAP 'has product been purchased' check. Oddmar's only IAP product is 'unlock_all_levels' — this patch makes the game think it has already been purchased, so every level is unlocked from the start. No Google Play Billing connection is required. Also disables the startup 'acknowledge all purchases' query so the patch doesn't try to reach Google Play at boot. |  |

</details>

<details open>
<summary>📦 Anger of Stick 5&nbsp;&nbsp;•&nbsp;&nbsp;1 patch</summary>
<br>

**🎯 Supported versions:**

| 1.1.94 |
| :---: |

| 💊&nbsp;Patch | 📜&nbsp;Description | ⚙️&nbsp;Options |
|----------|----------------|-----------|
| [Free in-app purchases](#free-in-app-purchases) | Skips Google Play Billing and credits IAP items (gem packs, coin packs, starter packs) directly. Lets the original failure path run after crediting to close the Contacting screen naturally. Also disables the startup purchase-restore flow. |  |

</details>

<details open>
<summary>📦 Lara Croft: Guardian of Light&nbsp;&nbsp;•&nbsp;&nbsp;2 patches</summary>
<br>

**🎯 Supported versions:**

| 1.2.6RC1 | 1.2.7RC2 |
| :---: | :---: |

| 💊&nbsp;Patch | 📜&nbsp;Description | ⚙️&nbsp;Options |
|----------|----------------|-----------|
| [Load game data from device storage](#load-game-data-from-device-storage) | Fixes the infinite loading screen after the license bypass: the game's 1.3 GB data pack (data_core) normally ships as a Play Asset Delivery split that cannot be installed next to a re-signed APK, and Feral's FDR servers do not host the Android data (404). This patch makes the game load the data from a file YOU provide: extract data_core.apk from the full XAPK and copy it to Android/data/com.feralinteractive.laracroftgol_android/files/packs/data_core.apk. With the file in place the game boots the full data; without it this patch changes nothing. Use together with 'Unlock full game (TBYB bypass + license)'. Replaces the old 'Force FDR data download' patch (FDR cannot deliver the Android pack). |  |
| [Unlock full game (TBYB bypass + license)](#unlock-full-game-tbyb-bypass-license) | Unlocks the full game (all levels + DLC) of the try-before-you-buy version and bypasses the Google Play Licensing (LVL) startup check that blocks re-signed APKs. Injects 'Demo.FullGame' and 'Demo.FullGamePlusDLC' as already purchased into the Feral billing bridge, so the native game marks the full game as owned without contacting Google Play. Also patches every LVL Policy.allowAccess() to return true and the LicenseCheckerCallback failure callbacks to behave as licensed. Note: this game does NOT use PairIP (verified against the manifest and all split APKs). |  |

</details>

<details open>
<summary>📦 Duck Life 6: Space&nbsp;&nbsp;•&nbsp;&nbsp;1 patch</summary>
<br>

**🎯 Supported versions:**

| 2026.729.2 | 2025.11.30 | 2024.5.27 |
| :---: | :---: | :---: |

| 💊&nbsp;Patch | 📜&nbsp;Description | ⚙️&nbsp;Options |
|----------|----------------|-----------|
| [Unlock full game (IAP entitlements)](#unlock-full-game-iap-entitlements) | Unlocks everything the paid/legacy version and the in-app purchases give in Duck Life 6: Space: injects the three store product ids (ad_block_dl6, super_ad_block_dl6, upgrade_ad_block_dl6) as already-purchased into the Google Play Billing queryPurchases response, so the game's own entitlement pipeline marks ads as blocked (adBlock + superAdBlock) without contacting Google Play. Receipts are accepted because the game performs no signature validation and ships no license check. Note: this game does NOT use PairIP (verified against the manifest and all split APKs). |  |

</details>

<details open>
<summary>📦 CubeX Solver&nbsp;&nbsp;•&nbsp;&nbsp;1 patch</summary>
<br>

**🎯 Supported versions:**

| 4.1.1 | 4.1.0 |
| :---: | :---: |

| 💊&nbsp;Patch | 📜&nbsp;Description | ⚙️&nbsp;Options |
|----------|----------------|-----------|
| [Unlock premium](#unlock-premium) | Unlocks all premium-gated features (Advanced Solver / Kociemba, custom color schemes, VIP support, no relaunch screens). Returns true from PremiumHelper.hasActivePurchase() so the entire app behaves as if a premium subscription is active. |  |

</details>

<details open>
<summary>🌐 Universal&nbsp;&nbsp;•&nbsp;&nbsp;4 patches</summary>
<br>

| 💊&nbsp;Patch | 📜&nbsp;Description | ⚙️&nbsp;Options |
|----------|----------------|-----------|
| [Billing bypass](#billing-bypass) | Attempts to credit purchases by scanning the app for billing code and applying the appropriate bypass. Runs 5 phases: (1) Cocos2d-x helper, (2) GameMaker verifyPurchase, (3) Google Play Billing, (4) Unity billing bridge, (5) Fallback. Also depends on Unity IL2CPP hex patch. |  |
| [MicroG integration](#microg-integration) | Allows the app to work without root by using microG (ReVanced GmsCore) instead of Google Play Services. Use together with the 'Spoof signature' patch so Google Play Games / Google sign-in accepts the patched app (enables online multiplayer with your account in Polytopia, for example). |  |
| [Spoof signature](#spoof-signature) | Spoofs the package signature of the original APK so that Google Play Games / Google sign-in accepts the patched app. Use together with the 'MicroG integration' patch (required for online features, e.g. Polytopia multiplayer with your account). |  |
| [Unity IL2CPP hex patch](#unity-il2cpp-hex-patch) | Patches libil2cpp.so to bypass Unity IL2CPP billing validation. |  |

</details>

<!-- PATCHES_END -->

## 🚀 How to use

1. Install [Morphe Manager](https://morphe.software) on your Android device.
2. Add this repo as a source (see above).
3. Select the app you want to patch (from APKMirror, APKPure, or pulled from your device).
4. Choose the patches you want.
5. Tap **Patch** and install the resulting APK.

## 🛠️ Development

### Project structure

```
miguel-morphe-patches/
├── patches/
│   ├── build.gradle.kts
│   └── src/main/kotlin/
│       ├── <package>/                  # one folder per supported app
│       │   ├── shared/
│       │   │   ├── Constants.kt         # Compatibility / target version
│       │   │   └── Fingerprints.kt      # All fingerprints for the app
│       │   └── patches/
│       │       └── <category>/
│       │           └── <PatchName>.kt
│       └── util/
│           └── PatchListGenerator.kt    # From the Morphe template
├── extensions/                          # Optional .mpe extensions
├── settings.gradle.kts
└── gradle.properties
```

### Adding a new app

1. Create a new folder under `patches/src/main/kotlin/<package>/` for the new app.
2. Add a `Constants.kt` with the `Compatibility` declaration (package name, supported versions).
3. Add a `Fingerprints.kt` with fingerprints for the methods you want to patch.
4. Add patch files under `patches/<category>/` (e.g. `unlock/`, `ads/`, `protection/`).
5. Commit with `feat: add patches for <app name>` to trigger a new release.

### Building locally

```bash
git clone https://github.com/MiguelNinja19/miguel-morphe-patches.git
cd miguel-morphe-patches

# Set up a GitHub PAT with read:packages scope
export GITHUB_ACTOR=<your-github-username>
export GITHUB_TOKEN=<your-pat>

# Build the patch bundle
./gradlew buildAndroid

# Patch an APK using Morphe CLI
java -jar morphe-cli.jar patch \
    -a app.apk \
    -p patches/build/libs/patches-*.mpp \
    -o app_patched.apk
```

### Reversing notes

Patches are derived by decompiling the target APKs with `jadx` and `apktool`:

```bash
jadx --no-res -d jadx-out app.apk
apktool d -f -r -o apk-smali app.apk
```

Fingerprints are anchored on:

- Stable string literals (SharedPreferences keys, assertion strings, layout names)
- Unique method calls (e.g. SDK internal callbacks)
- Resource name strings (`ph_ad_close_view`, `activity_relaunch_premium`, etc.)

We avoid pinning `definingClass` when possible because obfuscated class names
can change between APK versions and build configurations.

## 📜 License

GPL-3.0 — see [LICENSE](LICENSE). Derived from the
[Morphe Patches template](https://github.com/MorpheApp/morphe-patches-template).
