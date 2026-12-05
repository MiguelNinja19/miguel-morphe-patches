package com.emulator.gba.gbcfree.gameboyadvance.patches.iap

import app.morphe.patcher.extensions.InstructionExtensions.addInstructions
import app.morphe.patcher.patch.bytecodePatch
import com.emulator.gba.gbcfree.gameboyadvance.patches.shared.Constants.GBA
import com.emulator.gba.gbcfree.gameboyadvance.patches.shared.InitializeLicenseCheckFingerprint
import com.emulator.gba.gbcfree.gameboyadvance.patches.shared.LicenseCheckFingerprint

@Suppress("unused")
val bypassPairIpPatch = bytecodePatch(
    name = "Bypass PairIP license check",
    description = "No-ops LicenseClient.checkLicense(Context) and " +
        "LicenseClient.initializeLicenseCheck() to prevent the PairIP license " +
        "verification from running. Required for the app to start when installed " +
        "via Morphe/SAI (not from the Play Store).",
    default = true,
) {
    compatibleWith(GBA)

    execute {
        LicenseCheckFingerprint.method.addInstructions(0, "return-void")
        InitializeLicenseCheckFingerprint.method.addInstructions(0, "return-void")
    }
}
