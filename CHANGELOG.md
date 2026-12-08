## [1.14.0-dev.18](https://github.com/MiguelNinja19/miguel-morphe-patches/compare/v1.14.0-dev.17...v1.14.0-dev.18) (2026-12-05)

### 🐛 Bug Fixes

* **gba:** neutralise PairIP VM license enforcement and all exit paths ([a349ac4](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/a349ac460443302722d854dcc80b61a169f415fa))
* **gba:** use the repo's Fingerprint-level returnEarly helpers ([98b0f08](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/98b0f084c336452e47691d867aa61deb43b2f8d4))

## [1.14.0-dev.17](https://github.com/MiguelNinja19/miguel-morphe-patches/compare/v1.14.0-dev.16...v1.14.0-dev.17) (2026-12-05)

### 🐛 Bug Fixes

* **gba:** bypass PairIP SignatureCheck (fix startup crash on re-signed builds) ([f295bd3](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/f295bd3230780c4d0db428e016f4734a8878bea3))

## [1.14.0-dev.16](https://github.com/MiguelNinja19/miguel-morphe-patches/compare/v1.14.0-dev.15...v1.14.0-dev.16) (2026-12-05)

### ✨ New Features

* **gba:** add patches for Emulador GBA - Jogos Retro ([7343458](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/734345848a79166aa0370cdcb917f001ac0032ca))

## [1.14.0-dev.15](https://github.com/MiguelNinja19/miguel-morphe-patches/compare/v1.14.0-dev.14...v1.14.0-dev.15) (2026-12-05)

### 🐛 Bug Fixes

* **build:** bump morphe-patcher to 1.14.1 for MicroG/spoof compilation ([580ed82](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/580ed82c3aca4ba5fff9c666eea4d3d1bbe03c47))
* **build:** correct guava groupId (com.google.guava, not com.google.code.guava) ([05fac63](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/05fac63745127f7ee71a69eaa06371f8493e2d2a))
* **build:** resolve MicroG/spoof patch compilation — add morphe-patches-library ([f22a502](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/f22a502f609341b83b2d1ce0b1f6025fa222f4ff))
* **build:** resolve MicroG/spoof patch compilation — add morphe-patches-library ([6371b75](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/6371b75e4bd1a12e881a03b7d1ca07835bf1864d))

### ✨ New Features

* **all:** add MicroG integration patch (GmsCore/microG support) and add Spoof signature patch ([acb240a](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/acb240aee1431a9eea4ff26f410258ec8b235b93)), closes [#27](https://github.com/MiguelNinja19/miguel-morphe-patches/issues/27)

## [1.14.0-dev.14](https://github.com/MiguelNinja19/miguel-morphe-patches/compare/v1.14.0-dev.13...v1.14.0-dev.14) (2026-09-13)

### ✨ New Features

* **Lara Croft: Guardian of Light:** add load game data from storage patch ([8f4a990](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/8f4a990448e06a1983354540673d5786ff2f81f8))

## [1.14.0-dev.13](https://github.com/MiguelNinja19/miguel-morphe-patches/compare/v1.14.0-dev.12...v1.14.0-dev.13) (2026-09-08)

### 🐛 Bug Fixes

* **Lara Croft: Guardian of Light:** repair force FDR patch compilation (mutable class lookup) ([2580d45](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/2580d456aa23d194d822c6914a8d5f597984de38))

### ✨ New Features

* **Lara Croft: Guardian of Light:** add force FDR download patch (fix Play asset delivery block) ([44ee6f9](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/44ee6f9da40a836428a2acd1ffd5a05541d18dfd)), closes [#4](https://github.com/MiguelNinja19/miguel-morphe-patches/issues/4)

## [1.14.0-dev.12](https://github.com/MiguelNinja19/miguel-morphe-patches/compare/v1.14.0-dev.11...v1.14.0-dev.12) (2026-09-08)

### 🐛 Bug Fixes

* **Duck Life 6: Space:** repair broken inline smali in unlock full game patch ([96cfcb4](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/96cfcb4f67fe262452139bceb7d5d5786ee9f392))

### ✨ New Features

* **Duck Life 4:** add bypass PairIP + unlock full game patches ([fde6289](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/fde6289d672cd990725c2a7ca5d4be070725f4dd))

## [1.14.0-dev.11](https://github.com/MiguelNinja19/miguel-morphe-patches/compare/v1.14.0-dev.10...v1.14.0-dev.11) (2026-09-07)

### ✨ New Features

* **Duck Life 6: Space:** add unlock full game patch (billing entitlements) ([51c22ef](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/51c22ef7ce33fa4f3292da8dbaa8d41f1bd8b4f2))

## [1.14.0-dev.10](https://github.com/MiguelNinja19/miguel-morphe-patches/compare/v1.14.0-dev.9...v1.14.0-dev.10) (2026-09-07)

### ✨ New Features

* **Lara Croft: Guardian of Light:** add unlock full game patch (TBYB + LVL bypass) ([4876fc3](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/4876fc3aac96173c78b7ebc4831d1fa4848106d7))

## [1.14.0-dev.9](https://github.com/MiguelNinja19/miguel-morphe-patches/compare/v1.14.0-dev.8...v1.14.0-dev.9) (2026-08-22)

### 🐛 Bug Fixes

* **supreme:** NOP both str AND b.le after coin deduction ([8823c21](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/8823c215d653432ff2d25a0fe11b3ca35fbdb480)), closes [#0x18](https://github.com/MiguelNinja19/miguel-morphe-patches/issues/0x18) [#0x18](https://github.com/MiguelNinja19/miguel-morphe-patches/issues/0x18) [#fail](https://github.com/MiguelNinja19/miguel-morphe-patches/issues/fail)

## [1.14.0-dev.8](https://github.com/MiguelNinja19/miguel-morphe-patches/compare/v1.14.0-dev.7...v1.14.0-dev.8) (2026-08-22)

### 🐛 Bug Fixes

* **supreme:** remove buyMiniGames NOP that breaks mode initialization ([35e48f2](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/35e48f2dc8b97d039c8bca8c31c6fb271fe9ee61))

## [1.14.0-dev.7](https://github.com/MiguelNinja19/miguel-morphe-patches/compare/v1.14.0-dev.6...v1.14.0-dev.7) (2026-08-22)

### 🐛 Bug Fixes

* **supreme:** revert to 67MB lib offsets + pattern-based level checks ([cd0af9e](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/cd0af9edf18a9cb52cc7d3d0a1167406bae4398d)), closes [#51](https://github.com/MiguelNinja19/miguel-morphe-patches/issues/51) [#499](https://github.com/MiguelNinja19/miguel-morphe-patches/issues/499)

## [1.14.0-dev.6](https://github.com/MiguelNinja19/miguel-morphe-patches/compare/v1.14.0-dev.5...v1.14.0-dev.6) (2026-08-22)

### 🐛 Bug Fixes

* **supreme:** use triple-quoted string for smali dollar signs ([254a28b](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/254a28bba89389b05ea77ffb33e71ad1c2d813d6))

## [1.14.0-dev.5](https://github.com/MiguelNinja19/miguel-morphe-patches/compare/v1.14.0-dev.4...v1.14.0-dev.5) (2026-08-22)

### 🐛 Bug Fixes

* **supreme:** add missing .toInt() on 0x94000000 Long literal ([49b8bb0](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/49b8bb02e2e8d0e48b3c87faf629d2cc23fbbd48))
* **supreme:** correct morphe imports, use hb() helper, fix type mismatches ([ccfd6d1](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/ccfd6d1450b1af7a025357788a7ff67d9098ce8e))
* **supreme:** correct morphe imports, use hb() helper, fix type mismatches ([6a25215](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/6a252156de23f7a25f6b3a34ce0ec5e3e97c5151))
* **supreme:** correct morphe imports, use hb() helper, fix type mismatches ([9094807](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/909480771d162d44ce184bf3cabe7ff8dbb94df3))
* **supreme:** correct morphe imports, use hb() helper, fix type mismatches ([8b67d8a](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/8b67d8a6c9640b923d02de4480202394d7998334))
* **supreme:** correct morphe imports, use hb() helper, fix type mismatches ([86d53c1](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/86d53c1bcb8083fdb96d8344e5179cbd81351188))
* **supreme:** correct morphe imports, use hb() helper, fix type mismatches ([104334d](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/104334d810c7768cb991c160f0eafe8b636406f4))
* **supreme:** correct morphe imports, use hb() helper, fix type mismatches ([9ec80c5](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/9ec80c57e23e9fc970a4c1eb3e9eaf3fdda895a5))
* **supreme:** escape dollar signs in smali strings, type hex literals as Int ([d57e841](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/d57e841d16b74002c645ee83aee1b8ba8330baec))
* **supreme:** escape dollar signs in smali strings, type hex literals as Int ([3641360](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/36413609743fad6edcc0c539f2bcea6a2ae8bd5e))
* **supreme:** escape dollar signs in smali strings, type hex literals as Int ([8afcff5](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/8afcff53369cde5dff71800a52339bb9eac74539))
* **supreme:** use .toInt() instead of const val for Long hex literals ([f67dd73](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/f67dd73e156445abc933c0ca7044f32f1bdf4bfa))
* **supreme:** use .toInt() instead of const val for Long hex literals ([7c97b02](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/7c97b02a620609937a957c8e8335d193ee203750))

### ✨ New Features

* **supreme:** add unlock all + level bypass + unlimited coins for v4.0.5 ([dcca631](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/dcca6310511a7ec60514b976b72ecb690a67214a))
* **supreme:** add unlock all + level bypass + unlimited coins for v4.0.5 ([375714d](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/375714da1c8f3b36cd0968beb9e934629401b654))
* **supreme:** add unlock all + level bypass + unlimited coins for v4.0.5 ([380c139](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/380c1393d1316a71957e519aa9bfa0afe537b129))
* **supreme:** add unlock all + level bypass + unlimited coins for v4.0.5 ([a1f199c](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/a1f199cccd6767ef48f22b48d46fd33b4a7aaad7))
* **supreme:** add unlock all + level bypass + unlimited coins for v4.0.5 ([df23380](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/df23380b13460a84a71e2c482b889e3b68e909ac))
* **supreme:** add unlock all + level bypass + unlimited coins for v4.0.5 ([56dccb6](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/56dccb66fa9ddc7d56972338a81bfe34bfc8f42d))
* **supreme:** add unlock all + level bypass + unlimited coins for v4.0.5 ([b030ab4](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/b030ab4f9c706abd453b7b876ea87084f2d627a6))

## [1.14.0-dev.4](https://github.com/MiguelNinja19/miguel-morphe-patches/compare/v1.14.0-dev.3...v1.14.0-dev.4) (2026-08-16)

### 🐛 Bug Fixes

* **supreme:** fix black screen crash by removing unsafe hex patches ([fe3c040](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/fe3c0407d494ca8af3f635b68062b1400ab74124))
* **supreme:** fix black screen crash by removing unsafe hex patches ([e020eb6](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/e020eb61fc7c140760aa532e726f1b54578d7609))

## [1.14.0-dev.3](https://github.com/MiguelNinja19/miguel-morphe-patches/compare/v1.14.0-dev.2...v1.14.0-dev.3) (2026-08-16)

### 🐛 Bug Fixes

* **supreme:** expand hex patches to 14 unlock + 3 coin methods (fixes weapons, skins, ads) ([ebbf919](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/ebbf919f65ed017fb7a4cdc063b48d045ab71895))
* **supreme:** expand hex patches to 14 unlock + 3 coin methods (fixes weapons, skins, ads)" ([a1e0907](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/a1e0907cfe6bbec51eab6a0a8c87277c1cb644e7))

## [1.14.0-dev.2](https://github.com/MiguelNinja19/miguel-morphe-patches/compare/v1.14.0-dev.1...v1.14.0-dev.2) (2026-08-16)

### 🐛 Bug Fixes

* **supreme:** fix LaunchBillingFlowFingerprint match (use name instead of filter) ([1b470a9](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/1b470a951f8e0ad068872a5345e5490d215ecc68))

## [1.14.0-dev.1](https://github.com/MiguelNinja19/miguel-morphe-patches/compare/v1.13.6...v1.14.0-dev.1) (2026-08-16)

### ✨ New Features

* **supreme:** add 4 patches for Supreme Duelist Stickman v4.0.5 ([39b02ed](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/39b02edd571c430e3b63658040af4c03e2b2e921))
* **supreme:** add 4 patches for Supreme Duelist Stickman v4.0.5 ([b5b460e](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/b5b460e92c089fb0a075c68b6f9a44c0cb27e69f))
* **supreme:** add 4 patches for Supreme Duelist Stickman v4.0.5 ([fbaea0b](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/fbaea0b157f3bc1517f50452b2ce12d2ff7c7ebd))
* **supreme:** add 4 patches for Supreme Duelist Stickman v4.0.5 ([8252689](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/8252689bdbe91dbb20bbe72cd322f05821694e2f))
* **supreme:** add 4 patches for Supreme Duelist Stickman v4.0.5 ([d87e20c](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/d87e20c25c684281aa532fa43681e204b95e3594))
* **supreme:** add 4 patches for Supreme Duelist Stickman v4.0.5 ([8c4a683](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/8c4a68310522f08217909a2c7a5c86b01f1c94d5))

## [1.13.6](https://github.com/MiguelNinja19/miguel-morphe-patches/compare/v1.13.5...v1.13.6) (2026-08-16)

### 🐛 Bug Fixes

* **cubesolver:** remove ([d69291c](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/d69291c49da4c7868bc026af2d4cd74408b061af))

## [1.13.5](https://github.com/MiguelNinja19/miguel-morphe-patches/compare/v1.13.4...v1.13.5) (2026-07-31)

### 🐛 Bug Fixes

* **cubesolver:** disable PairIP VM entirely and replace onCreate ([8f600b1](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/8f600b16adaa44b27771c42270ca95426ed8639b))
* **cubesolver:** disable PairIP VM entirely and replace onCreate ([4037504](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/40375042791850a50c5f093c97424f186f56e2ce))
* **cubesolver:** move openPlayStore no-op to BypassPairIPPatch ([4b40d64](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/4b40d648df123e7cdc0cc75462a8c33b5f5d3ce8))
* **cubesolver:** split PairIP bypass into resource + bytecode patches (fixes CI) ([a187a6a](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/a187a6a6ca63cd5c0041ce44fbde56a62f7e4d2d))
* **cubesolver:** split PairIP bypass into resource + bytecode patches (fixes CI) ([31f49bc](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/31f49bcf79841cc6c4b3d77e967c091906865073))

## [1.13.4](https://github.com/MiguelNinja19/miguel-morphe-patches/compare/v1.13.3...v1.13.4) (2026-07-30)

### 🐛 Bug Fixes

* **cubesolver:** bypass PairIP via manifest modification instead of bytecode no-ops ([0c4a27d](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/0c4a27df2fc98f6c2ecce80b6511560b9d4c3a5d))
* **cubesolver:** bypass PairIP via manifest modification instead of bytecode no-ops ([b8f2613](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/b8f261389a58173e1b7dd76e275b9dfb597c2ae7))

## [1.13.3](https://github.com/MiguelNinja19/miguel-morphe-patches/compare/v1.13.2...v1.13.3) (2026-07-30)

### 🐛 Bug Fixes

* **cubesolver:** fix compile error and add initializeLicenseCheck hook ([ed1d17d](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/ed1d17d7fcc13c931d9eae71f86ede723be50754))
* **cubesolver:** fix compile error and add initializeLicenseCheck hook ([683b18c](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/683b18c34a15c2da43e050399f1dd4a272ab5821))
* **cubesolver:** improve PairIP bypass ([f2f16f7](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/f2f16f70e9610078f09d495f97679aaff246230c))
* **cubesolver:** improve PairIP bypass ([66ae6f4](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/66ae6f4394e72798eb92d54ff65dd85da49e591c))

## [1.13.2](https://github.com/MiguelNinja19/miguel-morphe-patches/compare/v1.13.1...v1.13.2) (2026-07-30)

### 🐛 Bug Fixes

* **cubesolver:** improve PairIP bypass with single attachBaseContext hook ([cc19bbd](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/cc19bbdf08045a76d530ed66d33038b5bbdc2575))
* **cubesolver:** improve PairIP bypass with single attachBaseContext hook ([5ff103a](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/5ff103a90d09f3d0bc542f811be6f32865d13566))

## [1.13.1](https://github.com/MiguelNinja19/miguel-morphe-patches/compare/v1.13.0...v1.13.1) (2026-07-30)

### 🐛 Bug Fixes

* **cubesolver:** add PairIP bypass patch (fixes app crash on patched APK) ([e0ff35c](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/e0ff35c32bb6c5e9e47ad16c24f1460e17b851d7))
* **cubesolver:** add PairIP bypass patch (fixes app crash on patched APK) ([f4d0fa3](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/f4d0fa3b445ccb2d920914ce626d5b60ccd5948c))
* **cubesolver:** add PairIP bypass patch (fixes app crash on patched APK) ([ddf136e](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/ddf136eb52be8377f326e812daa14e0c3b27cff0))
* **cubesolver:** add PairIP bypass patch (fixes app crash on patched APK) ([d80d792](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/d80d79200736a8878856d96d59ed58a451f49772))

## [1.13.0](https://github.com/MiguelNinja19/miguel-morphe-patches/compare/v1.12.4...v1.13.0) (2026-07-29)

### ✨ New Features

* **cubesolver:** add remove ads and unlock all designs patches for v5.0.3 ([bf35143](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/bf35143010fb72a408b25d5d09f701a1133280d4))
* **cubesolver:** add remove ads and unlock all designs patches for v5.0.3 ([0d9f9a8](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/0d9f9a830de99c100a442f37de973949d423f8b2))
* **cubesolver:** add remove ads and unlock all designs patches for v5.0.3 ([fd235bf](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/fd235bf36aaee062ef1df578cd2acd545b1920ed))
* **cubesolver:** add remove ads and unlock all designs patches for v5.0.3 ([f88932e](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/f88932eb49b877328580dc9e749eb477a57a06a0))

## [1.12.4](https://github.com/MiguelNinja19/miguel-morphe-patches/compare/v1.12.3...v1.12.4) (2026-07-27)

### 🐛 Bug Fixes

* delete DisableSighInPromptPatch.kt ([b46f407](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/b46f407aeb1a397bd76556cf6811077f5bca32d5))

## [1.12.3](https://github.com/MiguelNinja19/miguel-morphe-patches/compare/v1.12.2...v1.12.3) (2026-07-27)

### 🐛 Bug Fixes

* remove Zombie cathers ([1bca721](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/1bca72153fbddbc63952fd81b57e019bb0aa90e5))

## [1.12.2](https://github.com/MiguelNinja19/miguel-morphe-patches/compare/v1.12.1...v1.12.2) (2026-07-21)

### 🐛 Bug Fixes

* **oddmar:** add missing DisplayLoginDialogIfNecessaryFingerprint to Fingerprints.kt ([66087e8](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/66087e8c608833b4b5925c3105443336906eafb8))
* **oddmar:** suppress Google Play Games popup only when already signed in (fixes [#4](https://github.com/MiguelNinja19/miguel-morphe-patches/issues/4)) ([f5da909](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/f5da9092e6f3a633be985ae09c8858b3d9e2430e))

## [1.12.1](https://github.com/MiguelNinja19/miguel-morphe-patches/compare/v1.12.0...v1.12.1) (2026-07-18)

### 🐛 Bug Fixes

* **oddmar:** add unlock full game and free IAP patches for v0.111 ([6b5ca91](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/6b5ca91b79a457542acd4c4b92e31326694e79e3))
* **oddmar:** add unlock full game and free IAP patches for v0.111 ([7ccbb03](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/7ccbb03b550c541aad8f6e38a7c7b5d61b69769e))
* **oddmar:** add unlock full game and free IAP patches for v0.111 ([3b5b264](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/3b5b2649bae2f62d72acab50ed9d42d55dd79091))
* **oddmar:** add unlock full game and free IAP patches for v0.111 ([cdf8cf4](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/cdf8cf4de5cd3428b795dac6ac4d08a3c8182008))

## [1.12.0](https://github.com/MiguelNinja19/miguel-morphe-patches/compare/v1.11.13...v1.12.0) (2026-07-18)

### ✨ New Features

* **oddmar:** add Unlock full game patch ([4d6965c](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/4d6965cbfdb4a41ebde7047942e34a158d4c818c))
* **oddmar:** add Unlock full game patch ([4b63f67](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/4b63f67928efd8e81f55e44952f9aabf9733fb2a))
* **oddmar:** add Unlock full game patch ([34c1eb3](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/34c1eb3c9304b4868e458c6be01122bc4f0287a5))

## [1.11.13](https://github.com/MiguelNinja19/miguel-morphe-patches/compare/v1.11.12...v1.11.13) (2026-07-18)

### 🐛 Bug Fixes

* **zombie-catchers:** remove StartupLauncher.launch() from ComponentFactory ([0c569b8](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/0c569b8b959fd6a8824bfbf41b1cf4c814b80aff))
* **zombie-catchers:** remove StartupLauncher.launch() from ComponentFactory ([6f6cb98](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/6f6cb9815c1f764a2694bc365840703e2d4f7dd2))
* **zombie-catchers:** split into resourcePatch + bytecodePatch ([a634e8b](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/a634e8bb9f5705368ae8a66b60f6208cf2bb7a42))

## [1.11.12](https://github.com/MiguelNinja19/miguel-morphe-patches/compare/v1.11.11...v1.11.12) (2026-07-18)

### 🐛 Bug Fixes

* **zombie-catchers:** match working mod approach exactly ([0ff9f5a](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/0ff9f5a79dfd1422371e260376318ccf8a4cc7ab))

## [1.11.11](https://github.com/MiguelNinja19/miguel-morphe-patches/compare/v1.11.10...v1.11.11) (2026-07-18)

### 🐛 Bug Fixes

* **zombie-catchers:** use single resourcePatch for manifest + hex patch ([8f96861](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/8f96861c505c14ac88be7bd1282d28fec4d9c113))

## [1.11.10](https://github.com/MiguelNinja19/miguel-morphe-patches/compare/v1.11.9...v1.11.10) (2026-07-17)

### 🐛 Bug Fixes

* **zombie-catchers:** remove PairIP from manifest + hex patch .so ([bccab6e](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/bccab6e6346eb197f9da05647f2447bc5b64cc5c))

## [1.11.9](https://github.com/MiguelNinja19/miguel-morphe-patches/compare/v1.11.8...v1.11.9) (2026-07-17)

### 🐛 Bug Fixes

* **zombie-catchers:** integrate Nai64's 10 PairIP bypass strategies ([798b539](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/798b53929ee6ca529a915fa8ea414b3a737d8f68))
* **zombie-catchers:** integrate Nai64's 10 PairIP bypass strategies ([6ec3dac](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/6ec3dacc311a886203a37e4f51e9a3861d8b2399))

## [1.11.8](https://github.com/MiguelNinja19/miguel-morphe-patches/compare/v1.11.7...v1.11.8) (2026-07-17)

### 🐛 Bug Fixes

* **zombie-catchers:** remove trailing zeros from hex patterns ([0216500](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/0216500415d66c355f6a5342713d51f7d79882e3))

## [1.11.7](https://github.com/MiguelNinja19/miguel-morphe-patches/compare/v1.11.6...v1.11.7) (2026-07-16)

### 🐛 Bug Fixes

* **zombie-catchers:** native hex patch on libcocos2dcpp.so ([c095781](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/c09578184e2f3a3507f1488b41706078180c5324))
* **zombie-catchers:** use hb() helper to avoid Int vs Byte errors ([641ba27](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/641ba277ddba2c04caaba75045507b639cbcbe01))

## [1.11.6](https://github.com/MiguelNinja19/miguel-morphe-patches/compare/v1.11.5...v1.11.6) (2026-07-16)

### 🐛 Bug Fixes

* **zombie-catchers:** inject SharedPreferences at END of onCreate ([b4fb6d6](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/b4fb6d66c73df628d07e3852eb24086adbba73ea))

## [1.11.5](https://github.com/MiguelNinja19/miguel-morphe-patches/compare/v1.11.4...v1.11.5) (2026-07-16)

### 🐛 Bug Fixes

* **zombie-catchers:** escape $ in SharedPreferences$Editor smali references ([ab5cb8a](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/ab5cb8a2444d21ac22de4d55b15fc2938dcdd4fa))
* **zombie-catchers:** stealth approach - write to SharedPreferences, don't modify game methods ([e40f7f1](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/e40f7f1ba8ed20658887e8f1322295549b2db70f))
* **zombie-catchers:** use line comments to avoid unclosed block comment ([a4ff3df](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/a4ff3dff66ae9de157f62a499f48a7cce8098f9e))

## [1.11.4](https://github.com/MiguelNinja19/miguel-morphe-patches/compare/v1.11.3...v1.11.4) (2026-07-16)

### 🐛 Bug Fixes

* **zombie-catchers:** escape $ in InAppServiceImpl$1 and val$callback ([7ade5ac](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/7ade5ac8d202a62b3fe0fcd83dcd96ec0de0a41c))
* **zombie-catchers:** fix "Get this app from Play" by forcing billing success ([cf4c809](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/cf4c809a50962eafd4713f3ab0e9972b12b900f4))
* **zombie-catchers:** fix "Get this app from Play" by forcing billing success ([0f37a7e](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/0f37a7e4bdc56ec8a3cef1d4c335c334e32a5f14))

## [1.11.3](https://github.com/MiguelNinja19/miguel-morphe-patches/compare/v1.11.2...v1.11.3) (2026-07-16)

### 🐛 Bug Fixes

* **zombie-catchers:** patch openPlayStoreZCPage to prevent Play Store redirect ([a477716](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/a4777168a13f5644e70f2931f77177377483467b))
* **zombie-catchers:** patch openPlayStoreZCPage to prevent Play Store redirect ([5f8dc2a](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/5f8dc2aeee3ac7b77bebb879623b553378701ecd))

## [1.11.2](https://github.com/MiguelNinja19/miguel-morphe-patches/compare/v1.11.1...v1.11.2) (2026-07-16)

### 🐛 Bug Fixes

* **zombie-catchers:** bypass all 3 layers of PairIP anti-tamper ([7d80d6d](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/7d80d6d354c000680fee136dc70b4c7c4cadd0da))
* **zombie-catchers:** bypass all 3 layers of PairIP anti-tamper ([1d83f89](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/1d83f89f3edb134a26d94681d042d8b2cd232611))
* **zombie-catchers:** escape $ in LicenseActivity$ActivityType fingerprint ([9ab2178](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/9ab2178d27a11d6807f9d4e2726928339b885dc2))

## [1.11.1](https://github.com/MiguelNinja19/miguel-morphe-patches/compare/v1.11.0...v1.11.1) (2026-07-16)

### 🐛 Bug Fixes

* **zombie-catchers:** bypass PairIP anti-tamper protection ([556f21e](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/556f21e7984d112532922814fc8dae00e87776a3))
* **zombie-catchers:** bypass PairIP anti-tamper protection ([94f6839](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/94f6839d9026f28ee5da23f2d1c3d5cb8da4ee44))

## [1.11.0](https://github.com/MiguelNinja19/miguel-morphe-patches/compare/v1.10.4...v1.11.0) (2026-07-16)

### 🐛 Bug Fixes

* **zombie-catchers:** call matchOrNull() as function, not property ([d0baff6](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/d0baff6e62e9a163f1d518d744214b728316fd17))

### ✨ New Features

* **zombie-catchers:** add Unlock All + Unlimited Everything patch ([efceac1](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/efceac1b217b47c5ff939ac920f87941c30360b1))
* **zombie-catchers:** add Unlock All + Unlimited Everything patch ([58316ac](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/58316ac909f8298db5d5abd9c404b5099e842f3d))
* **zombie-catchers:** add Unlock All + Unlimited Everything patch ([c2d67d7](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/c2d67d78260f30efa244a641bc362dd247955487))

## [1.10.4](https://github.com/MiguelNinja19/miguel-morphe-patches/compare/v1.10.3...v1.10.4) (2026-07-16)

### 🐛 Bug Fixes

* **climb:** create mutable ArrayList for fake Purchase injection ([8dce65e](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/8dce65e3e1d02ba1e01ef3aa4b25c4dca158c548))

## [1.10.3](https://github.com/MiguelNinja19/miguel-morphe-patches/compare/v1.10.2...v1.10.3) (2026-07-16)

### 🐛 Bug Fixes

* **climb:** escape JSON quotes in smali string literals ([41922ff](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/41922ffc48b374a32f328d3694f99aa2dc0f9e33))

## [1.10.2](https://github.com/MiguelNinja19/miguel-morphe-patches/compare/v1.10.1...v1.10.2) (2026-07-16)

### 🐛 Bug Fixes

* **climb:** inject fake climbnoads Purchase into purchase list ([895a54d](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/895a54de4bec56866e3d3af8522c8fbc9d44e611))

## [1.10.1](https://github.com/MiguelNinja19/miguel-morphe-patches/compare/v1.10.0...v1.10.1) (2026-07-15)

### 🐛 Bug Fixes

* **climb:** patch GPBilling_Purchase_GetState for No Ads instead of GetPurchases ([d71007e](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/d71007e16982703367f3352663b20f40f074cf3c))
* **climb:** patch GPBilling_Purchase_GetState for No Ads instead of GetPurchases ([de9bcd3](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/de9bcd37349dd3284dde911ee091908880b822ef))
* **climb:** patch GPBilling_Purchase_GetState for No Ads instead of GetPurchases ([f1aa7c8](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/f1aa7c860e15e0bc24708469e74d5dffedfe89f1))

## [1.10.0](https://github.com/MiguelNinja19/miguel-morphe-patches/compare/v1.9.12...v1.10.0) (2026-07-15)

### 🐛 Bug Fixes

* **climb:** call matchOrNull() as function, not property ([5066fe6](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/5066fe6ca48eb1398dce8e11b07c9960d69b2461))
* **climb:** simulate 'climbnoads' IAP purchase instead of patching ads ([e037cef](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/e037cef95855ee84ac9ed42d17988f7c8fc8cad9))

### ✨ New Features

* **climb:** add No Ads + Free IAP patches for Climb! ([02b7895](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/02b78957b22f9bf5d3b86af7805719022f1cc918))
* **climb:** add No Ads + Free IAP patches for Climb! ([cf4098d](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/cf4098d2370a836649c0688b00c2187e49b050f2))
* **climb:** add No Ads + Free IAP patches for Climb! ([24d5f23](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/24d5f239fb068f24699f47f782c6128100c12c12))
* **climb:** add No Ads + Free IAP patches for Climb! ([c4d3f7f](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/c4d3f7f3d95eece4f45b16419507e65eb50df8a7))
* **climb:** add No Ads + Free IAP patches for Climb! ([6ea15e6](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/6ea15e65252f546b5bde83c5ed8a10c5781c55f4))

## [1.9.12](https://github.com/MiguelNinja19/miguel-morphe-patches/compare/v1.9.11...v1.9.12) (2026-07-14)

### 🐛 Bug Fixes

* "}" ([31af059](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/31af05938ec3f1e83b3bcdc8082f20b1bc7f02fe))
* **billing:** add Phase 4 IL2CPP hex patch to universal + move hex to UnlockTribes UnlockAllTribesPatch (Polytopia) ([bf15319](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/bf153190f88527a1cafd62fc04ac99730cfa08d9))
* **billing:** add Phase 4 IL2CPP hex patch to universal + move hex to UnlockTribes UnlockAllTribesPatch (Polytopia) ([8ea53da](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/8ea53da8afa990f9edf6d8ad2c3b37b2412dd19c))
* **billing:** add Phase 4 IL2CPP hex patch to universal + move hex to UnlockTribes UnlockAllTribesPatch (Polytopia) ([3f97a2e](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/3f97a2e233fbfe1dc86600c21f6cfde621b4e4a1))
* **billing:** file was truncated - restore complete Phase 4 Fallback ([a48a741](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/a48a741151e9367a0afe8f050a52cf1c79fa8401))
* **billing:** file was truncated - restore complete Phase 4 Fallback ([8554780](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/8554780176e63103707ef3b7848e415dae798ff1))
* **billing:** file was truncated - restore complete Phase 4 Fallback ([a3ea0f4](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/a3ea0f416f64f1a1a3699962a15fac429c5b8f3c))
* **billing:** move findPattern before rawResourcePatch to fix resolution ([d5182e5](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/d5182e5d849adc9ee80b0bad79f7c198e9457afb))
* **billing:** replace triple-quoted strings with concatenation in Phase 3 ([7bba16f](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/7bba16f0ccf38e3345ed55f388a3dc9457d48ecb))
* **billing:** separate IL2CPP hex patch into rawResourcePatch ([b8f0923](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/b8f0923a1c130e4714d85fdfd4453a42e8a3b2d4))
* **billing:** use string concatenation for className in all phases ([8d5772f](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/8d5772fbc5996f92f31824ee0cc9d2befed5cb79))

## [1.9.11](https://github.com/MiguelNinja19/miguel-morphe-patches/compare/v1.9.10...v1.9.11) (2026-07-14)

### 🐛 Bug Fixes

* **polytopia:** native hex patch on libil2cpp.so for free IAP ([247e3c8](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/247e3c8c9eeade977ab396f5417df22371269a7f)), closes [#1](https://github.com/MiguelNinja19/miguel-morphe-patches/issues/1)

## [1.9.10](https://github.com/MiguelNinja19/miguel-morphe-patches/compare/v1.9.9...v1.9.10) (2026-07-13)

### 🐛 Bug Fixes

* **billing:** fix parameterTypes type mismatch + add per-method logs ([929f8b0](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/929f8b0f556ad76f2f0e6063c1af3998b3300a74))
* **billing:** rewrite universal billing bypass with 4 phases and compact logs ([2e75f7d](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/2e75f7d8fa4c08838f9e8daca6149d478fcba1f1))

## [1.9.9](https://github.com/MiguelNinja19/miguel-morphe-patches/compare/v1.9.8...v1.9.9) (2026-07-13)

### 🐛 Bug Fixes

* **polytopia:** fix Kotlin compilation errors in hex patch ([1e61d06](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/1e61d0608bd3de4218a75bb9b0d0935b5e86482f))
* **polytopia:** hex patch libil2cpp.so for unlock + fix IAP error ([2abd10c](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/2abd10c1fcf6d721356ab99088715056eefc7564)), closes [#1](https://github.com/MiguelNinja19/miguel-morphe-patches/issues/1)
* **polytopia:** hex patch libil2cpp.so for unlock + fix IAP error ([8ae3879](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/8ae3879e90e6dd2fc1dc8e1a8c918ea880b2ffde)), closes [#1](https://github.com/MiguelNinja19/miguel-morphe-patches/issues/1)
* **polytopia:** hex patch libil2cpp.so for unlock + fix IAP error ([936c52f](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/936c52fea8c47bad1b36db005e70127b5d42466d)), closes [#1](https://github.com/MiguelNinja19/miguel-morphe-patches/issues/1)
* **polytopia:** use native Morphe API for hex patch instead of morphe-ai wrappers ([1551b4a](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/1551b4aebd2e8bd52ab836ae7800fd7ca7b22b13))

## [1.9.8](https://github.com/MiguelNinja19/miguel-morphe-patches/compare/v1.9.7...v1.9.8) (2026-07-13)

### 🐛 Bug Fixes

* **polytopia:** re-add MainActivityOnCreateFingerprint to Fingerprints.kt ([5e83a48](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/5e83a48a186511feca5f03fb7a15924653452187))
* **polytopia:** simplify IAP patch to follow morphe-ai billing-bypass pattern ([fee271c](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/fee271cbefe0f73904536a914aa2db0c3fb19a41))
* **polytopia:** simplify IAP patch to follow morphe-ai billing-bypass pattern ([9253c7d](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/9253c7d3fef4a2bdcee20271af7d69b71bb317b9))

## [1.9.7](https://github.com/MiguelNinja19/miguel-morphe-patches/compare/v1.9.6...v1.9.7) (2026-07-13)

### 🐛 Bug Fixes

* move IAP fake purchase logic to Java extension ([60a64f6](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/60a64f63a0fab79dc0195a1382da91aeb8d5f292))
* move IAP fake purchase logic to Java extension ([ccf8b40](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/ccf8b4075ef1c2fb97e614528a1ec95719b616f3))

## [1.9.6](https://github.com/MiguelNinja19/miguel-morphe-patches/compare/v1.9.5...v1.9.6) (2026-07-13)

### 🐛 Bug Fixes

* **polytopia:** resolve register crashes in both patches ([8b5f1ec](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/8b5f1ec316a0ee4385c99c2ba5bea2b588a63383))
* **polytopia:** resolve register crashes in both patches ([bbf38a8](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/bbf38a82370249e7a9b328c352fe2287669a2150))
* **polytopia:** resolve register crashes in both patches ([fcab7a4](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/fcab7a48860db1c5dbfc0ee491f9889b935ac352))

## [1.9.5](https://github.com/MiguelNinja19/miguel-morphe-patches/compare/v1.9.4...v1.9.5) (2026-07-13)

### 🐛 Bug Fixes

* **polytopia:** add unlock all tribes and free IAP patches ([a6cce19](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/a6cce19edd1e724f426c3bf11451d5f0fe0273d7))
* **polytopia:** add unlock all tribes and free IAP patches ([7cb6faf](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/7cb6faf1bb37b913e5dd78deea40d2dade1c5d36))
* **polytopia:** add unlock all tribes and free IAP patches ([bddd7d7](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/bddd7d724e94deec252c055570e6cb208c46edc1))
* **polytopia:** add unlock all tribes and free IAP patches ([77f1d9e](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/77f1d9e08a5968ca73782cd8232e94093014d4f4))
* **polytopia:** correct imports and escape $ in smali inner class references ([4bb8e4d](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/4bb8e4d8bf679b281b7c34a024d38d29a130b55c))
* **polytopia:** correct imports and escape $ in smali inner class references ([15ee78c](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/15ee78c37f705d50e8f5905c8f099368148dffda))

## [1.9.4](https://github.com/MiguelNinja19/miguel-morphe-patches/compare/v1.9.3...v1.9.4) (2026-07-12)

### 🐛 Bug Fixes

* use extension for tribe unlock and force store connection ([ff37175](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/ff3717525f73302a556b44538538cc7ef26fb34b))
* use extension for tribe unlock and force store connection ([a9c979b](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/a9c979b8a270d444b58e1b23e330b4092dbd3ad7))
* use extension for tribe unlock and force store connection ([d5defdd](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/d5defdd979c600d5a0c03b3a87840911f89bcbdf))

## [1.9.3](https://github.com/MiguelNinja19/miguel-morphe-patches/compare/v1.9.2...v1.9.3) (2026-07-12)

### 🐛 Bug Fixes

* inject tribe unlock after super.onCreate and remove startConnection patch ([c4a5733](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/c4a573319a3bd22a71339f5e40e6c3de108b77b0))
* inject tribe unlock after super.onCreate and remove startConnection patch ([23ab05a](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/23ab05a21f0f9567826c6d937a398b80159ff893))
* inject tribe unlock after super.onCreate and remove startConnection patch ([f8cadec](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/f8cadec4f56997c2103f2ddbb974bde0d1d26a0a))

## [1.9.2](https://github.com/MiguelNinja19/miguel-morphe-patches/compare/v1.9.1...v1.9.2) (2026-07-12)

### 🐛 Bug Fixes

* use extension for tribe unlock and patch startConnection for billing ([fa0e327](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/fa0e3270d6e866f50823ea045a2c9450fb318bf6))
* use extension for tribe unlock and patch startConnection for billing ([34a714b](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/34a714b8b574d0033b048138db8a388d7bd247fb))
* use extension for tribe unlock and patch startConnection for billing ([a766765](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/a76676570da0625ae557b91ff275cd782d66178f))

## [1.9.1](https://github.com/MiguelNinja19/miguel-morphe-patches/compare/v1.9.0...v1.9.1) (2026-07-12)

### 🐛 Bug Fixes

* use p-registers for tribe unlock and fix billing bridge instance ([ca6f1ec](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/ca6f1ec77f66b93567eae7a82c35433c09995ff7))
* use p-registers for tribe unlock and fix billing bridge instance ([a25301c](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/a25301cdf6766a5665e3398cf6140b56fc7a714a))
* use p-registers for tribe unlock and fix billing bridge instance ([e4e084a](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/e4e084a3b62c49ba1ef32399642b1c1bd974b226))

## [1.9.0](https://github.com/MiguelNinja19/miguel-morphe-patches/compare/v1.8.8...v1.9.0) (2026-07-12)

### ✨ New Features

* add Polytopia tribe unlock and update universal billing bypass ([c4d70df](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/c4d70df428d578479040a33bcb94a6055e69d834))
* add Polytopia tribe unlock and update universal billing bypass ([297d1c0](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/297d1c0bd4bae837cecb99235bdb5e1c15725eaf))
* add Polytopia tribe unlock and update universal billing bypass ([ceae171](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/ceae171553446d9c8120a2b39b1d92f430f4f714))
* add Polytopia tribe unlock and update universal billing bypass ([29c8d10](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/29c8d109df2fd3a4f142438aa3e28ee4d5e16aa8))

## [1.8.8](https://github.com/MiguelNinja19/miguel-morphe-patches/compare/v1.8.7...v1.8.8) (2026-07-12)

### 🐛 Bug Fixes

* extract SKU dynamically and create real Purchase object ([8a713c9](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/8a713c9fb275caca966b2edc09d3e54611189cb1))
* extract SKU dynamically and create real Purchase object ([3f5fc96](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/3f5fc9672e3b9df6c6d16ead63c0ed695b7dac0f))
* extract SKU dynamically and create real Purchase object ([07dca56](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/07dca5665f7663d8c623779a967280b14acba8a3))

## [1.8.7](https://github.com/MiguelNinja19/miguel-morphe-patches/compare/v1.8.6...v1.8.7) (2026-07-12)

### 🐛 Bug Fixes

* unlock all tribes via debug SharedPreferences key ([ca9aa03](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/ca9aa03a6725125ecc3c311faa76a690999cb290))

## [1.8.6](https://github.com/MiguelNinja19/miguel-morphe-patches/compare/v1.8.5...v1.8.6) (2026-07-12)

### 🐛 Bug Fixes

* ensure store is connected and run on main thread ([37b468f](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/37b468f94bc5a6410f96f91ab51bb60ab8bd40d4))
* ensure store is connected and run on main thread ([ee42de3](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/ee42de358b8d6296c93ccc0a9bc66d933953d0c6))
* intercept onPurchasesUpdated instead of launchBillingFlow ([e65a7ac](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/e65a7ac86cd2001c7f3a6168c315bced8e19e554))
* intercept onPurchasesUpdated instead of launchBillingFlow ([e72dee2](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/e72dee26058cd1303c8f82a1b5d9388635e2871c))

## [1.8.5](https://github.com/MiguelNinja19/miguel-morphe-patches/compare/v1.8.4...v1.8.5) (2026-07-12)

### 🐛 Bug Fixes

* create fake Purchase object with SKU for Polytopia billing ([0900a01](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/0900a0166dab0d5677a0b5206c27dd7512ae1186))

## [1.8.4](https://github.com/MiguelNinja19/miguel-morphe-patches/compare/v1.8.3...v1.8.4) (2026-07-12)

### 🐛 Bug Fixes

* call nativeOnPurchasesUpdated directly via reflection ([b799b37](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/b799b378d4a531107c9147c3929c887fe4a1cba5))
* call nativeOnPurchasesUpdated directly via reflection ([9372b55](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/9372b55e611a5d5fe4accbccdaa88c64b112883b))

## [1.8.3](https://github.com/MiguelNinja19/miguel-morphe-patches/compare/v1.8.2...v1.8.3) (2026-07-12)

### 🐛 Bug Fixes

* pass correct parameters to billing bypass extension ([35eb639](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/35eb63927d3c67d73ee37aefd8e6039260905c62))
* pass correct parameters to billing bypass extension ([d7a7b30](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/d7a7b305fccf0c012018ed4afb2638ba94db63f4))

## [1.8.2](https://github.com/MiguelNinja19/miguel-morphe-patches/compare/v1.8.1...v1.8.2) (2026-07-12)

### 🐛 Bug Fixes

* use invoke-static/range to fix register overflow in Polytopia ([9841ead](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/9841eada434a901ef9e9a5627251ed11d04a7554))

## [1.8.1](https://github.com/MiguelNinja19/miguel-morphe-patches/compare/v1.8.0...v1.8.1) (2026-07-12)

### 🐛 Bug Fixes

* rewrite Polytopia patch to create fake Purchase object ([67b49af](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/67b49afd168cd671ab2101161117b74f55625daf))
* rewrite Polytopia patch to create fake Purchase object ([4733800](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/4733800614f19f6c7d8113f34c262db872db3ca2))

## [1.8.0](https://github.com/MiguelNinja19/miguel-morphe-patches/compare/v1.7.11...v1.8.0) (2026-07-12)

### 🐛 Bug Fixes

* correct import for POLYTOPIA in FreeInAppPurchasesPatch ([ce93f94](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/ce93f9490cbd325d291d2c6ef974dacfd4554c1c))

### ✨ New Features

* add Polytopia patch and Unity IL2CPP support to universal billing ([f80ae6b](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/f80ae6b10133fb890e072fd60eafa47f1287768d))
* add Polytopia patch and Unity IL2CPP support to universal billing ([d4b2f72](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/d4b2f72eb16433f8c2eefd15b242bebe4d7b0d63))
* add Polytopia patch and Unity IL2CPP support to universal billing ([5547501](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/5547501e4f8f822ffc3f3e2e09bd77df92ad776d))
* add Polytopia patch and Unity IL2CPP support to universal billing ([084d48d](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/084d48dc699c589be2bcd66ef2bcc02647adf803))

## [1.7.11](https://github.com/MiguelNinja19/miguel-morphe-patches/compare/v1.7.10...v1.7.11) (2026-07-12)

### 🐛 Bug Fixes

* pass both registers to success method VerifyErrorto fix  ([bf8e4f6](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/bf8e4f61d4fa5ac42e53f392d63493006e0bd7ea))

## [1.7.10](https://github.com/MiguelNinja19/miguel-morphe-patches/compare/v1.7.9...v1.7.10) (2026-07-12)

### 🐛 Bug Fixes

* smart billing bypass that finds and calls app's success method ([99baf72](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/99baf727eb13b67ac282ad3e318ce436361a4aef))

## [1.7.9](https://github.com/MiguelNinja19/miguel-morphe-patches/compare/v1.7.8...v1.7.9) (2026-07-12)

### 🐛 Bug Fixes

* stop crash by using addInstructions instead of removeInstructions ([4266c13](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/4266c137eda1d7f8159ba1ab4a324177bf4f26f1))

## [1.7.8](https://github.com/MiguelNinja19/miguel-morphe-patches/compare/v1.7.7...v1.7.8) (2026-07-11)

### 🐛 Bug Fixes

* remove extension to prevent crash, use simple returns only (test) ([9726b38](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/9726b388125106999a25045fdbf80588d56c98ce))

## [1.7.7](https://github.com/MiguelNinja19/miguel-morphe-patches/compare/v1.7.6...v1.7.7) (2026-07-11)

### 🐛 Bug Fixes

* rewrite billing bypass extension to use typed Billing API ([60f3394](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/60f33942fd3a726b28796649a979d847e90758c6))
* rewrite billing bypass extension to use typed Billing API ([a7bc270](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/a7bc270ba1a3420a171946c1fcd5581b71676fa9))
* rewrite billing bypass extension to use typed Billing API ([0b5ad93](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/0b5ad93f30031dc21fbeec946be48c7fc89cc6ed))

## [1.7.6](https://github.com/MiguelNinja19/miguel-morphe-patches/compare/v1.7.5...v1.7.6) (2026-07-11)

### 🐛 Bug Fixes

* fix VerifyError crash by correcting argument ([cc74aa3](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/cc74aa37872f3569e6f393eca88aa358e877fe9d))
* fix VerifyError crash by correcting argument ([2749f79](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/2749f79ea82b8f3b8ff1a8be700f28b9cd3506d3))

## [1.7.5](https://github.com/MiguelNinja19/miguel-morphe-patches/compare/v1.7.4...v1.7.5) (2026-07-11)

### 🐛 Bug Fixes

* prevent crash by ensuring BillingResult is never null ([1f763e4](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/1f763e45010f50dee19c937fc5b1269c66596328))

## [1.7.4](https://github.com/MiguelNinja19/miguel-morphe-patches/compare/v1.7.3...v1.7.4) (2026-07-11)

### 🐛 Bug Fixes

* use invoke-static/range to fix register overflow in billing bypass ([33b83eb](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/33b83eb10faf12acbc18e43ee8acc5b483ceb145))

## [1.7.3](https://github.com/MiguelNinja19/miguel-morphe-patches/compare/v1.7.2...v1.7.3) (2026-07-11)

### 🐛 Bug Fixes

* add billing bypass with callback invocation via extension ([2e97cda](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/2e97cdad71401edb6f91ba343c389539ed9070dd))
* add billing bypass with callback invocation via extension ([433b5da](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/433b5dad9c62cd4c256ab63daa8bc8bcdfc9f36a))

## [1.7.2](https://github.com/MiguelNinja19/miguel-morphe-patches/compare/v1.7.1...v1.7.2) (2026-07-11)

### 🐛 Bug Fixes

* add billing bypass patch (test) ([6a01749](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/6a017495fcf7e2a0a7fb60d6ec67119abea5fb73))

## [1.7.1](https://github.com/MiguelNinja19/miguel-morphe-patches/compare/v1.7.0...v1.7.1) (2026-07-11)

### 🐛 Bug Fixes

* remove ([e130d40](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/e130d40b6f5fff8c8ceb704083d787bb07e93df9))

## [1.7.0](https://github.com/MiguelNinja19/miguel-morphe-patches/compare/v1.6.9...v1.7.0) (2026-07-11)

### 🐛 Bug Fixes

* add universal patches — ads, billing, license, prefs, signature bypass ([de375c7](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/de375c79034192e4c3fbd92ebca5011e4c85b312))
* add universal patches — ads, billing, license, prefs, signature bypass ([10e7d29](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/10e7d295793a4dca3bd335f9eed280d1757e9e9c))
* add universal patches — ads, billing, license, prefs, signature bypass ([7591a9c](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/7591a9c75ee7fd70a9d8389d967b27665cf329da))
* add universal patches — ads, billing, license, prefs, signature bypass ([ea30653](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/ea30653a91143968b08ceeafd162bed7cd5cdcfb))
* add universal patches — ads, billing, license, prefs, signature bypass ([a895f87](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/a895f876102b43aecd170d16a76e821ab4f5ac0c))
* add universal patches — ads, billing, license, prefs, signature bypass ([b32560e](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/b32560e9973bd9c639fbae4acd38d161b0dbef76))
* add universal patches — ads, billing, license, prefs, signature bypass ([2a346d1](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/2a346d111ec19231dc5a41a9e81b43fcddc8f18d))

### ✨ New Features

* add universal patches — ads, billing, license, prefs, signature bypass ([692e3db](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/692e3dbdf0181faa1aa5a2f4621a159983aa159b))

## [1.6.9](https://github.com/MiguelNinja19/miguel-morphe-patches/compare/v1.6.8...v1.6.9) (2026-07-11)

### 🐛 Bug Fixes

* add Legendary characters (assassinOwned36-44) to Hunter Assassin patch ([65b11b2](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/65b11b2aa7537e07fffc5ac6f818b80c5263f6c2))

## [1.6.8](https://github.com/MiguelNinja19/miguel-morphe-patches/compare/v1.6.7...v1.6.8) (2026-07-10)

### 🐛 Bug Fixes

* use correct save keys for Hunter Assassin - rubyAmount for diamonds, add vipCancelled/removeAdsPurchased/freeTrialUsed, remove invalid CHARACTER_* keys ([1cfc97b](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/1cfc97bed0f96000c1db81827526ccde947025ef))

## [1.6.7](https://github.com/MiguelNinja19/miguel-morphe-patches/compare/v1.6.6...v1.6.7) (2026-07-10)

### 🐛 Bug Fixes

* add crystals, cash, all knives and all special characters to Hunter Assassin patch ([e6a0d11](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/e6a0d110964159bc649ad30572dcb4f14fe045a9))

## [1.6.6](https://github.com/MiguelNinja19/miguel-morphe-patches/compare/v1.6.5...v1.6.6) (2026-07-10)

### 🐛 Bug Fixes

* use onCreate with .locals 7 and insert after invoke-super to avoid register conflict ([fc59617](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/fc59617094c2e08cdb93da5d1023221257427747))
* use onCreate with .locals 7 and insert after invoke-super to avoid register conflict ([c71ab81](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/c71ab812f8864b0eb42aff662646e8d1d80fc0ba))

## [1.6.5](https://github.com/MiguelNinja19/miguel-morphe-patches/compare/v1.6.4...v1.6.5) (2026-07-10)

### 🐛 Bug Fixes

* access SharedPreferences directly instead of uninitialized Cocos2dxHelper ([ca16326](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/ca163269124ef543e9d8273b20300ce307b48597))
* escape $Editor in Kotlin string literals ([00b2326](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/00b23269f38904ee7b8e158d1c3eae81a6c5dc8e))
* patch onResume instead of onCreate to avoid early init crash ([08271ba](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/08271ba04f651e50843c1a467519536721684ab2))
* patch onResume instead of onCreate to avoid early init crash ([e4623f4](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/e4623f477ab92602705e0a3d5f58faf8f1494f74))

## [1.6.4](https://github.com/MiguelNinja19/miguel-morphe-patches/compare/v1.6.3...v1.6.4) (2026-07-10)

### 🐛 Bug Fixes

* rename patch to "Unlimited gems, keys & unlock all" ([9820b3e](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/9820b3e91e95d3bac8dee3842c6ee62c771e7ed1))

## [1.6.3](https://github.com/MiguelNinja19/miguel-morphe-patches/compare/v1.6.2...v1.6.3) (2026-07-10)

### 🐛 Bug Fixes

* rewrite Hunter Assassin patch to inject SharedPreferences (based on Lucky Patcher) ([9bc4d6f](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/9bc4d6f350f4584250e205ffe8b00b3117c61874))
* rewrite Hunter Assassin patch to inject SharedPreferences (based on Lucky Patcher) ([9494c8c](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/9494c8cddc423900f8e31d9337d2b646d6e31e3c))

## [1.6.2](https://github.com/MiguelNinja19/miguel-morphe-patches/compare/v1.6.1...v1.6.2) (2026-07-10)

### 🐛 Bug Fixes

* correct register layout - move sku from v3 to v2 before invoke-interface/range ([635d894](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/635d894fb8923240bf8575cbc91ada06e70c5e6c))

## [1.6.1](https://github.com/MiguelNinja19/miguel-morphe-patches/compare/v1.6.0...v1.6.1) (2026-07-10)

### 🐛 Bug Fixes

* use non-empty fake receipt data to avoid C++ validation error ([a19fb96](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/a19fb9666e91e7e87dd713d81d3832ac61ef018d))

## [1.6.0](https://github.com/MiguelNinja19/miguel-morphe-patches/compare/v1.5.1...v1.6.0) (2026-07-10)

### ✨ New Features

* add Hunter Assassin patches (free IAP + auto reward ads) ([5e24ebe](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/5e24ebe366f0638d95af41ae2b020f0646c77281))
* add Hunter Assassin patches (free IAP + auto reward ads) ([d0ae52a](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/d0ae52ad0ab764638e9e3abdf4e4a9f55e1b90f2))
* add Hunter Assassin patches (free IAP + auto reward ads) ([2c226d2](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/2c226d2fdd6e9dd88ea022e0ad3d305baf785aa6))
* add Hunter Assassin patches (free IAP + auto reward ads) ([fd20fc3](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/fd20fc3f565c6b7e2f731ae71c8bb15ac210b64c))

## [1.5.1](https://github.com/MiguelNinja19/miguel-morphe-patches/compare/v1.5.0...v1.5.1) (2026-07-10)

### 🐛 Bug Fixes

* return 1 from getResponseCode to trigger success path in na0 ([ea10a0a](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/ea10a0a4e33292854f7c84222ae7253849a6c26c))
* return 1 from getResponseCode to trigger success path in na0 ([358e720](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/358e7200af0cbe0d15a93e5b480432f45bd45bc6))

## [1.5.0](https://github.com/MiguelNinja19/miguel-morphe-patches/compare/v1.4.3...v1.5.0) (2026-07-10)

### 🐛 Bug Fixes

* add Johnny Trigger free in-app purchases patch ([d389436](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/d38943606664ad007c7a19814185fb886bba3b1a))
* add Johnny Trigger free in-app purchases patch ([294e9fd](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/294e9fdd7d24b67a42425d8cdafa030a234b5891))

### ✨ New Features

* add Johnny Trigger free in-app purchases patch ([9c59d96](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/9c59d96be5a09024eb505a191fc11829210449ed))

## [1.4.3](https://github.com/MiguelNinja19/miguel-morphe-patches/compare/v1.4.2...v1.4.3) (2026-07-10)

### 🐛 Bug Fixes

* use exact string match for PurchaseItemFingerprint ([e049330](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/e0493300a6dbb09ec8297d13cf12a387a31e9113))

## [1.4.2](https://github.com/MiguelNinja19/miguel-morphe-patches/compare/v1.4.1...v1.4.2) (2026-07-10)

### 🐛 Bug Fixes

* use exact string match for PurchaseItemFingerprint ([cb53572](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/cb53572d3c980aa3c5f5e56a482dc9b8305f1c82))

## [1.4.1](https://github.com/MiguelNinja19/miguel-morphe-patches/compare/v1.4.0...v1.4.1) (2026-07-10)

### 🐛 Bug Fixes

* simplify PurchaseItemFingerprint (remove definingClass and parameters) ([15d6d32](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/15d6d32775232320c2ed94471fb708c6efcc1509))

## [1.4.0](https://github.com/MiguelNinja19/miguel-morphe-patches/compare/v1.3.9...v1.4.0) (2026-07-10)

### ✨ New Features

* add Plants vs. Zombies patches (remove ads, free rewards, free IAP) ([57cbdc8](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/57cbdc81396e828d119b68d09035a6ecd478f8e2))
* add Plants vs. Zombies patches (remove ads, free rewards, free IAP) ([4db08bc](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/4db08bc1f21a058ba06e53aae05b4361531626e7))
* add Plants vs. Zombies patches (remove ads, free rewards, free IAP) ([4b5b2b7](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/4b5b2b76ec27dd4401362683e5f8b24185897e54))
* add Plants vs. Zombies patches (remove ads, free rewards, free IAP) ([839b3de](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/839b3de100fd1c11585308722ab10692f8dc94b6))
* add Plants vs. Zombies patches (remove ads, free rewards, free IAP) ([142332f](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/142332f8783d0994343f7c46284ebb5f281dd14d))

## [1.3.9](https://github.com/MiguelNinja19/miguel-morphe-patches/compare/v1.3.8...v1.3.9) (2026-07-10)

### 🐛 Bug Fixes

* add CubeX Solver 4.1.1 as supported version ([9180fb5](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/9180fb515682a13ef898b6ed1a1b576ec0ad884e))

## [1.3.8](https://github.com/MiguelNinja19/miguel-morphe-patches/compare/v1.3.7...v1.3.8) (2026-07-09)

### 🐛 Bug Fixes

* let original failure path run after nativeOnSuccess (no return-void) ([e085488](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/e0854882d8c393b69d9f8886133acc97d43b2088))

## [1.3.7](https://github.com/MiguelNinja19/miguel-morphe-patches/compare/v1.3.6...v1.3.7) (2026-07-09)

### 🐛 Bug Fixes

* use nativeOnFailure("") to close Contacting screen after crediting ([28748da](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/28748da67b9094f89e1fc2ae175bcf3f790ed2f0))

## [1.3.6](https://github.com/MiguelNinja19/miguel-morphe-patches/compare/v1.3.5...v1.3.6) (2026-07-09)

### 🐛 Bug Fixes

* add native .so patch to fix Contacting screen ([b94b435](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/b94b435d964021c08ae9080289bb05070e0cf98f))
* use UI thread + 500ms delay for nativeOnSuccess ($$ escaping fix) (file: 1 of 2)) ([db47f41](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/db47f41544b9560e83c82bca9682ca62c7f98430))
* use UI thread + 500ms delay for nativeOnSuccess ($$ escaping fix) (file: 2 of 2)) ([1b12e11](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/1b12e11b1e30a4828ff6966c5bee697dc74327ba))

## [1.3.5](https://github.com/MiguelNinja19/miguel-morphe-patches/compare/v1.3.4...v1.3.5) (2026-07-09)

### 🐛 Bug Fixes

* call nativeOnSuccess on UI thread with 500ms delay via Handler ([2e4e841](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/2e4e841d8bbe3c02cfde640c7f675cc1410c1577))
* call nativeOnSuccess on UI thread with 500ms delay via Handler ([5558733](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/555873350bb72a495f99e5dd05501a738e039402))
* remove ExternalSyntheticLambda3 (Kotlin $$ escaping issue) (file: 1 of 2)) ([0261bca](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/0261bca6085a664dcda8311a98fcfb196fd01936))
* remove ExternalSyntheticLambda3 (Kotlin $$ escaping issue) (file: 2 of 2) ([d347c75](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/d347c75ae0d5671ee5c7a870ff0f3e7ff7cf8aa7))

## [1.3.4](https://github.com/MiguelNinja19/miguel-morphe-patches/compare/v1.3.3...v1.3.4) (2026-07-09)

### 🐛 Bug Fixes

* call nativeOnCanceled after nativeOnSuccess to close Contacting UI ([4ec5499](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/4ec54997d92015e606363f8f324d6206bbab031f))

## [1.3.3](https://github.com/MiguelNinja19/miguel-morphe-patches/compare/v1.3.2...v1.3.3) (2026-07-09)

### 🐛 Bug Fixes

* intercept launchPurchaseFlow instead of purchase for proper C++ state (files: 1 of 2)) ([4dc3312](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/4dc3312cad8d84a32dbea737e38758e5545d2ff2))
* intercept launchPurchaseFlow instead of purchase for proper C++ state (files: 2 of 2)) ([7c5da4a](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/7c5da4ada224d53cc922ecb75af41bf1506b1b05))

## [1.3.2](https://github.com/MiguelNinja19/miguel-morphe-patches/compare/v1.3.1...v1.3.2) (2026-07-09)

### 🐛 Bug Fixes

* always pass true to nativeOnSuccess to close Contacting UI ([b05fcbc](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/b05fcbcbb3fbbcf7d6a077c8533ef1cf74c185fa))

## [1.3.1](https://github.com/MiguelNinja19/miguel-morphe-patches/compare/v1.3.0...v1.3.1) (2026-07-09)

### 🐛 Bug Fixes

* add fingerprints for setRestore and restorePurchases ([3a828cb](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/3a828cb6d4418a62a08236c4450916e2ba14042c))
* disable restore-purchases flow to prevent loading loop ([8f30915](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/8f30915623518018357f230f63e056e8cbd6cf4c))

## [1.3.0](https://github.com/MiguelNinja19/miguel-morphe-patches/compare/v1.2.0...v1.3.0) (2026-07-09)

### ✨ New Features

* add Anger of Stick 5 free IAP patch (file 3 of 3) ([1d1e166](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/1d1e16642d30dd9f58cb73cc02df2b7cff3eb6a9))

## [1.2.0](https://github.com/MiguelNinja19/miguel-morphe-patches/compare/v1.1.2...v1.2.0) (2026-07-08)

### ✨ New Features

* rename bundle to Miguel's Patches ([55de4c3](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/55de4c3c546ddf8395881f5beb0117fc8fe46f51))

## [1.1.2](https://github.com/MiguelNinja19/miguel-morphe-patches/compare/v1.1.1...v1.1.2) (2026-07-08)

### 🐛 Bug Fixes

* drop definingClass from premium fingerprint for robustness ([ea33919](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/ea33919b2f5fb612dc01b8958c609272444f37cd))

## [1.1.1](https://github.com/MiguelNinja19/miguel-morphe-patches/compare/v1.1.0...v1.1.1) (2026-07-08)

### 🐛 Bug Fixes

* remove problematic LaunchRelaunchActivityFingerprint ([d21f279](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/d21f2799dffa2c07cffea8c5160b03ff17b98f5d))
* simplify RemoveRelaunchProtectionPatch (drop n() patch) ([6fe5744](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/6fe57442c8b995bcaace3e029b91ab717339f349))

## [1.1.0](https://github.com/MiguelNinja19/miguel-morphe-patches/compare/v1.0.2...v1.1.0) (2026-07-08)

### ✨ New Features

* simplify patches to premium and relaunch only ([cedb0e7](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/cedb0e7ba2ef431ca0dd753117b514718a561e8d))

## [1.0.2](https://github.com/MiguelNinja19/miguel-morphe-patches/compare/v1.0.1...v1.0.2) (2026-07-08)

### 🐛 Bug Fixes

* remove AdManagerClassFingerprint, use direct definingClass ([c102eaf](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/c102eaf55e8a96988cdc4b05c700977b13446e6a))

## [1.0.1](https://github.com/MiguelNinja19/miguel-morphe-patches/compare/v1.0.0...v1.0.1) (2026-07-08)

### 🐛 Bug Fixes

* correct definingClass syntax in fingerprints ([30c8946](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/30c8946440b66b0924f1707461578026bd853ada))

## 1.0.0 (2026-07-08)

### 🐛 Bug Fixes

* mark gradlew as executable (EACCES fix) ([41ec51a](https://github.com/MiguelNinja19/miguel-morphe-patches/commit/41ec51a2735dc2b27b73901862208c44740c9709))
