package com.emulator.gba.gbcfree.gameboyadvance.patches.iap

import app.morphe.patcher.patch.resourcePatch
import com.emulator.gba.gbcfree.gameboyadvance.patches.shared.Constants.GBA
import org.w3c.dom.Element

/**
 * Resource patch that points the manifest at the real app class.
 *
 * `com.pairip.application.Application` extends `EmulatorApp` and only adds an
 * `attachBaseContext` that calls `VMRunner.setContext`,
 * `SignatureCheck.verifyIntegrity` and `LicenseClient.checkLicense`. Replacing
 * it with `com.from90s.emulators.play.application.EmulatorApp` removes that
 * hook entirely. The app class still extends `yk2`, whose `<clinit>` keeps
 * launching the PairIP VM — which is required, because the VM initialises the
 * reflective `Method` fields and the encrypted strings the virtualised app
 * methods depend on.
 *
 * Part of the PairIP bypass; the bytecode patch depends on it.
 */
@Suppress("unused")
val bypassPairIpManifestPatch = resourcePatch(
    name = "Bypass PairIP manifest",
    description = "Changes the application class from " +
        "com.pairip.application.Application to " +
        "com.from90s.emulators.play.application.EmulatorApp so the PairIP " +
        "attachBaseContext hook never runs. The PairIP VM still starts from " +
        "yk2.<clinit> and keeps initialising the virtualised methods.",
    default = true,
) {
    compatibleWith(GBA)

    execute {
        document("AndroidManifest.xml").use { document ->
            val applicationElement =
                document.getElementsByTagName("application").item(0) as Element

            applicationElement.setAttribute(
                "android:name",
                "com.from90s.emulators.play.application.EmulatorApp",
            )
        }
    }
}
