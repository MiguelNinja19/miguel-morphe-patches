package com.emulator.gba.gbcfree.gameboyadvance.patches.iap

import app.morphe.patcher.extensions.InstructionExtensions.addInstructions
import app.morphe.patcher.patch.bytecodePatch
import com.emulator.gba.gbcfree.gameboyadvance.patches.shared.Constants.GBA
import com.emulator.gba.gbcfree.gameboyadvance.patches.shared.InitializeLicenseCheckFingerprint
import com.emulator.gba.gbcfree.gameboyadvance.patches.shared.LicenseCheckFingerprint
import com.emulator.gba.gbcfree.gameboyadvance.patches.shared.SignatureCheckVerifyIntegrityFingerprint
import com.emulator.gba.gbcfree.gameboyadvance.patches.shared.SignatureCheckVerifySignatureMatchesFingerprint

@Suppress("unused")
val bypassPairIpPatch = bytecodePatch(
    name = "Bypass PairIP license check",
    description = "Neutralises PairIP's startup protection: " +
        "SignatureCheck.verifyIntegrity (crashes re-signed builds with " +
        "SignatureTamperedException), SignatureCheck.verifySignatureMatches, " +
        "LicenseClient.checkLicense(Context) and " +
        "LicenseClient.initializeLicenseCheck(). Required for the app to start " +
        "when installed via Morphe/SAI (not from the Play Store).",
    default = true,
) {
    compatibleWith(GBA)

    execute {
        // SignatureCheck.verifyIntegrity(Context) is the check that actually
        // kills re-signed builds: com.pairip.application.Application
        // .attachBaseContext calls it BEFORE LicenseClient.checkLicense, and it
        // throws SignatureTamperedException("Apk signature is invalid.") when
        // the APK certificate is not the Play Store one. Returning immediately
        // skips it entirely.
        SignatureCheckVerifyIntegrityFingerprint.method.addInstructions(0, "return-void")

        // Defensive: force the certificate predicate to true. It is the only
        // public entry point deciding whether a signature is accepted, so any
        // other caller (future PairIP versions, reflective/VM calls) also
        // accepts the Morphe certificate.
        SignatureCheckVerifySignatureMatchesFingerprint.methodOrNull?.addInstructions(
            0,
            """
                const/4 p0, 0x1
                return p0
            """.trimIndent(),
        )

        // LicenseClient.checkLicense(Context) and initializeLicenseCheck():
        // no-op so the Play Store licensing service is never bound and the
        // error dialog / paywall / exitApp flow can never start.
        LicenseCheckFingerprint.method.addInstructions(0, "return-void")
        InitializeLicenseCheckFingerprint.method.addInstructions(0, "return-void")
    }
}
