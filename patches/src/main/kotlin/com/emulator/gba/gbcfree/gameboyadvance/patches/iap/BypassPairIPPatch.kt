package com.emulator.gba.gbcfree.gameboyadvance.patches.iap

import app.morphe.patcher.extensions.InstructionExtensions.addInstructions
import app.morphe.patcher.patch.bytecodePatch
import app.morphe.patcher.util.returnEarly
import com.emulator.gba.gbcfree.gameboyadvance.patches.shared.Constants.GBA
import com.emulator.gba.gbcfree.gameboyadvance.patches.shared.InitializeLicenseCheckFingerprint
import com.emulator.gba.gbcfree.gameboyadvance.patches.shared.LicenseActivityCloseAllTasksFingerprint
import com.emulator.gba.gbcfree.gameboyadvance.patches.shared.LicenseActivityCloseAppFingerprint
import com.emulator.gba.gbcfree.gameboyadvance.patches.shared.LicenseActivityExitAppFingerprint
import com.emulator.gba.gbcfree.gameboyadvance.patches.shared.LicenseActivityOnStartFingerprint
import com.emulator.gba.gbcfree.gameboyadvance.patches.shared.LicenseCheckFingerprint
import com.emulator.gba.gbcfree.gameboyadvance.patches.shared.LicenseClientClinitFingerprint
import com.emulator.gba.gbcfree.gameboyadvance.patches.shared.LicenseClientExitActionRunFingerprint
import com.emulator.gba.gbcfree.gameboyadvance.patches.shared.LicenseClientHandleErrorFingerprint
import com.emulator.gba.gbcfree.gameboyadvance.patches.shared.LicenseClientIsLocalCheckPassedFingerprint
import com.emulator.gba.gbcfree.gameboyadvance.patches.shared.LicenseClientPerformLocalInstallerCheckFingerprint
import com.emulator.gba.gbcfree.gameboyadvance.patches.shared.LicenseClientReportSuccessFingerprint
import com.emulator.gba.gbcfree.gameboyadvance.patches.shared.LicenseClientRetryOrThrow3Fingerprint
import com.emulator.gba.gbcfree.gameboyadvance.patches.shared.LicenseClientRetryOrThrowFingerprint
import com.emulator.gba.gbcfree.gameboyadvance.patches.shared.LicenseClientScheduleShutdownFingerprint
import com.emulator.gba.gbcfree.gameboyadvance.patches.shared.LicenseClientStartErrorDialogFingerprint
import com.emulator.gba.gbcfree.gameboyadvance.patches.shared.LicenseClientStartPaywallFingerprint
import com.emulator.gba.gbcfree.gameboyadvance.patches.shared.LicenseValidateResponseFingerprint
import com.emulator.gba.gbcfree.gameboyadvance.patches.shared.SignatureCheckVerifyIntegrityFingerprint
import com.emulator.gba.gbcfree.gameboyadvance.patches.shared.SignatureCheckVerifySignatureMatchesFingerprint

@Suppress("unused")
val bypassPairIpPatch = bytecodePatch(
    name = "Bypass PairIP license check",
    description = "Neutralises the complete PairIP enforcement chain, not only " +
        "the public entry points: the SignatureCheck, the LicenseClient state " +
        "machine and every failure/exit path (handleError, retryOrThrow, " +
        "startErrorDialogActivity, startPaywallActivity, scheduleAppShutdown, " +
        "exitAction, LicenseActivity). It also forces licenseCheckState to " +
        "FULL_CHECK_OK at class-init time, so the PairIP VM startup program — " +
        "which reads that field through JNI and initialises the virtualised " +
        "methods/strings — sees a licensed app. Required for the app to start " +
        "when installed via Morphe/SAI (not from the Play Store).",
    default = true,
) {
    compatibleWith(GBA)

    dependsOn(bypassPairIpManifestPatch)

    execute {
        // ------------------------------------------------------------------
        // 1. SignatureCheck — the VM reaches it through JNI as well, so both
        //    methods are neutralised, not only the attachBaseContext caller.
        // ------------------------------------------------------------------
        SignatureCheckVerifyIntegrityFingerprint.method.returnEarly()
        SignatureCheckVerifySignatureMatchesFingerprint.methodOrNull?.returnEarly(true)

        // ------------------------------------------------------------------
        // 2. Public license entry points.
        // ------------------------------------------------------------------
        LicenseCheckFingerprint.method.returnEarly()
        InitializeLicenseCheckFingerprint.method.returnEarly()

        // ------------------------------------------------------------------
        // 3. Force the license state to FULL_CHECK_OK.
        //
        //    <clinit> sets licenseCheckState = CHECK_REQUIRED. The PairIP VM
        //    startup program reads the field via JNI and treats CHECK_REQUIRED
        //    as "not licensed", driving it into handleError() -> System.exit.
        //    Appending the assignment after the original initialisation means
        //    the field is already FULL_CHECK_OK before the VM can read it.
        // ------------------------------------------------------------------
        LicenseClientClinitFingerprint.method.apply {
            addInstructions(
                implementation!!.instructions.size - 1,
                """
                    sget-object t0, Lcom/pairip/licensecheck/LicenseClient${'$'}LicenseCheckState;->FULL_CHECK_OK:Lcom/pairip/licensecheck/LicenseClient${'$'}LicenseCheckState;
                    sput-object t0, Lcom/pairip/licensecheck/LicenseClient;->licenseCheckState:Lcom/pairip/licensecheck/LicenseClient${'$'}LicenseCheckState;
                    new-instance t0, Landroid/os/Bundle;
                    invoke-direct { t0 }, Landroid/os/Bundle;-><init>()V
                    sput-object t0, Lcom/pairip/licensecheck/LicenseClient;->responsePayload:Landroid/os/Bundle;
                """.trimIndent(),
            )
        }

        // ------------------------------------------------------------------
        // 4. Every failure / exit path. The VM calls private methods through
        //    JNI as well, so all of them are patched, not just the public API.
        // ------------------------------------------------------------------
        LicenseClientHandleErrorFingerprint.method.returnEarly()
        LicenseClientRetryOrThrowFingerprint.method.returnEarly()
        LicenseClientRetryOrThrow3Fingerprint.method.returnEarly()
        LicenseClientStartErrorDialogFingerprint.method.returnEarly()
        LicenseClientStartPaywallFingerprint.method.returnEarly()
        LicenseClientScheduleShutdownFingerprint.method.returnEarly()
        LicenseClientReportSuccessFingerprint.method.returnEarly()
        LicenseClientIsLocalCheckPassedFingerprint.method.returnEarly(true)
        LicenseClientPerformLocalInstallerCheckFingerprint.method.returnEarly(true)
        LicenseClientExitActionRunFingerprint.method.returnEarly()
        LicenseValidateResponseFingerprint.method.returnEarly()

        // ------------------------------------------------------------------
        // 5. LicenseActivity — if it is ever started (e.g. directly by native
        //    code), it finishes immediately and can never close the app.
        // ------------------------------------------------------------------
        LicenseActivityOnStartFingerprint.method.addInstructions(
            0,
            """
                invoke-virtual { p0 }, Landroid/app/Activity;->finish()V
                return-void
            """.trimIndent(),
        )
        LicenseActivityExitAppFingerprint.method.returnEarly()
        LicenseActivityCloseAppFingerprint.method.returnEarly()
        LicenseActivityCloseAllTasksFingerprint.method.returnEarly()
    }
}
