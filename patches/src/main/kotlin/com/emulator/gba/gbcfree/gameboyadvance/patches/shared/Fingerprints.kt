package com.emulator.gba.gbcfree.gameboyadvance.patches.shared

import app.morphe.patcher.Fingerprint
import app.morphe.patcher.methodCall
import app.morphe.patcher.string
import com.android.tools.smali.dexlib2.AccessFlags

/**
 * Lo5.d(Z)V — the single setter of the app's subscription state ("AdEligibility").
 *
 * The class logs with the "AdEligibility" tag; d(Z) logs "subscription unchanged: "
 * when the state does not change and "subscribed: X -> Y" when it does. It is called
 * from the startup cache restore (Application.onCreate), the RevenueCat
 * UpdatedCustomerInfoListener and the manual sync path — forcing its argument to
 * true makes the app believe it is subscribed everywhere.
 */
object SubscribedStateFingerprint : Fingerprint(
    definingClass = "Lo5;",
    accessFlags = listOf(AccessFlags.PUBLIC, AccessFlags.FINAL),
    returnType = "V",
    parameters = listOf("Z"),
    filters = listOf(string("subscription unchanged: "))
)

/**
 * Lk20.c()Z — the master "should show ads" gate of the ad manager.
 *
 * It returns "!subscribed" and guards the rewarded-ad flow (including the
 * full-screen "The ad is loading..." wait dialog), the interstitial and
 * app-open preload paths v()/w() and the settings helpers.
 */
object ShowAdsGateFingerprint : Fingerprint(
    definingClass = "Lk20;",
    name = "c",
    accessFlags = listOf(AccessFlags.PUBLIC, AccessFlags.FINAL),
    returnType = "Z",
    parameters = emptyList(),
)

/**
 * Lvv1.d(Landroid/content/Context;)Z — interstitial frequency gate.
 *
 * Called directly by MainActivity (outside the k20 ad manager). Returning false
 * makes it skip the interstitial show branch.
 */
object InterstitialGateFingerprint : Fingerprint(
    definingClass = "Lvv1;",
    accessFlags = listOf(AccessFlags.PUBLIC, AccessFlags.FINAL),
    returnType = "Z",
    parameters = listOf("Landroid/content/Context;"),
)

/**
 * PairIP SignatureCheck.verifyIntegrity(Context) — APK signature verification.
 *
 * Runs in com.pairip.application.Application.attachBaseContext BEFORE the
 * license check. It hashes the current signing certificate (SHA-256, Base64)
 * and compares it with the Play Store certificate pinned in the class
 * ("JW7ECjn78WXyld/SYWG8GYaf5oStDhevLOHv371rCy8="). A build re-signed by
 * Morphe has a different certificate, so it throws
 * SignatureTamperedException("Apk signature is invalid.") and the app crashes
 * during startup.
 */
object SignatureCheckVerifyIntegrityFingerprint : Fingerprint(
    definingClass = "Lcom/pairip/SignatureCheck;",
    name = "verifyIntegrity",
    accessFlags = listOf(AccessFlags.PUBLIC, AccessFlags.STATIC),
    returnType = "V",
    parameters = listOf("Landroid/content/Context;"),
)

/**
 * PairIP SignatureCheck.verifySignatureMatches(String) — certificate predicate.
 *
 * verifyIntegrity() is its only caller in this build, but it is forced to true
 * as well so any other path that consults it (the PairIP VM calls Java methods
 * through JNI, including private ones) also accepts the re-signed certificate.
 */
object SignatureCheckVerifySignatureMatchesFingerprint : Fingerprint(
    definingClass = "Lcom/pairip/SignatureCheck;",
    name = "verifySignatureMatches",
    accessFlags = listOf(AccessFlags.PUBLIC, AccessFlags.STATIC),
    returnType = "Z",
    parameters = listOf("Ljava/lang/String;"),
)

/**
 * PairIP LicenseClient.checkLicense(Context) — Play Store license verification.
 */
object LicenseCheckFingerprint : Fingerprint(
    definingClass = "Lcom/pairip/licensecheck/LicenseClient;",
    accessFlags = listOf(AccessFlags.PUBLIC, AccessFlags.STATIC),
    returnType = "V",
    parameters = listOf("Landroid/content/Context;"),
    filters = listOf(
        methodCall(
            definingClass = "Lcom/pairip/licensecheck/LicenseClient;",
            name = "isIsolatedProcess",
        ),
    )
)

/**
 * PairIP LicenseClient.initializeLicenseCheck() — installs the license check
 * hooks at startup.
 */
object InitializeLicenseCheckFingerprint : Fingerprint(
    definingClass = "Lcom/pairip/licensecheck/LicenseClient;",
    accessFlags = listOf(AccessFlags.PUBLIC),
    returnType = "V",
    parameters = emptyList(),
)

/**
 * PairIP LicenseClient.<clinit> — static initializer.
 *
 * It initialises licenseCheckState to CHECK_REQUIRED. The PairIP VM startup
 * program reads that field (through JNI) to decide whether the app is licensed;
 * while it is CHECK_REQUIRED it treats the app as unlicensed and calls the
 * failure path. Appending an assignment of FULL_CHECK_OK after the original
 * initialisation makes the VM see a licensed app from the very first moment,
 * before it can run its check.
 */
object LicenseClientClinitFingerprint : Fingerprint(
    definingClass = "Lcom/pairip/licensecheck/LicenseClient;",
    name = "<clinit>",
    accessFlags = listOf(AccessFlags.STATIC, AccessFlags.CONSTRUCTOR),
    returnType = "V",
    parameters = emptyList(),
)

/**
 * PairIP LicenseClient.handleError(LicenseCheckException) — failure handler.
 *
 * lambda$handleError$0 calls startErrorDialogActivity() whenever the state is
 * not FULL_CHECK_OK and isLocalCheckPassed() is false. No-oping it cuts the
 * "Something went wrong" dialog and the System.exit path at the root.
 */
object LicenseClientHandleErrorFingerprint : Fingerprint(
    definingClass = "Lcom/pairip/licensecheck/LicenseClient;",
    name = "handleError",
    accessFlags = listOf(AccessFlags.PRIVATE),
    returnType = "V",
    parameters = listOf("Lcom/pairip/licensecheck/LicenseCheckException;"),
)

/**
 * PairIP LicenseClient.retryOrThrow(LicenseCheckException) — retry entry point.
 */
object LicenseClientRetryOrThrowFingerprint : Fingerprint(
    definingClass = "Lcom/pairip/licensecheck/LicenseClient;",
    name = "retryOrThrow",
    accessFlags = listOf(AccessFlags.PRIVATE),
    returnType = "V",
    parameters = listOf("Lcom/pairip/licensecheck/LicenseCheckException;"),
)

/**
 * PairIP LicenseClient.retryOrThrow(LicenseCheckException, Z, Z) — retry logic.
 *
 * Schedules the retry lambda which eventually calls handleError().
 */
object LicenseClientRetryOrThrow3Fingerprint : Fingerprint(
    definingClass = "Lcom/pairip/licensecheck/LicenseClient;",
    name = "retryOrThrow",
    accessFlags = listOf(AccessFlags.PRIVATE),
    returnType = "V",
    parameters = listOf("Lcom/pairip/licensecheck/LicenseCheckException;", "Z", "Z"),
)

/**
 * PairIP LicenseClient.startErrorDialogActivity() — the app killer.
 *
 * It calls createCloseAppIntentOrExitIfAppInBackground(), which runs
 * exitAction (System.exit(0)) whenever the process is not in the foreground —
 * which is always the case during startup, before any Activity exists. That is
 * the silent "the app just closes" crash. It also calls scheduleAppShutdown()
 * (System.exit after 30 s) and starts LicenseActivity.
 */
object LicenseClientStartErrorDialogFingerprint : Fingerprint(
    definingClass = "Lcom/pairip/licensecheck/LicenseClient;",
    name = "startErrorDialogActivity",
    accessFlags = listOf(AccessFlags.PRIVATE),
    returnType = "V",
    parameters = emptyList(),
)

/**
 * PairIP LicenseClient.startPaywallActivity(PendingIntent) — paywall starter.
 */
object LicenseClientStartPaywallFingerprint : Fingerprint(
    definingClass = "Lcom/pairip/licensecheck/LicenseClient;",
    name = "startPaywallActivity",
    accessFlags = listOf(AccessFlags.PRIVATE),
    returnType = "V",
    parameters = listOf("Landroid/app/PendingIntent;"),
)

/**
 * PairIP LicenseClient.scheduleAppShutdown() — schedules exitAction after 30 s.
 */
object LicenseClientScheduleShutdownFingerprint : Fingerprint(
    definingClass = "Lcom/pairip/licensecheck/LicenseClient;",
    name = "scheduleAppShutdown",
    accessFlags = listOf(AccessFlags.PRIVATE),
    returnType = "V",
    parameters = emptyList(),
)

/**
 * PairIP LicenseClient.isLocalCheckPassed() — local check predicate.
 *
 * Returns true only for LOCAL_CHECK_OK / LOCAL_CHECK_REPORTED. Forced to true
 * so any caller (including the VM through JNI) treats the local check as
 * passed even though the state is FULL_CHECK_OK.
 */
object LicenseClientIsLocalCheckPassedFingerprint : Fingerprint(
    definingClass = "Lcom/pairip/licensecheck/LicenseClient;",
    name = "isLocalCheckPassed",
    accessFlags = listOf(AccessFlags.PRIVATE, AccessFlags.STATIC),
    returnType = "Z",
    parameters = emptyList(),
)

/**
 * PairIP LicenseClient.performLocalInstallerCheck() — installer check.
 *
 * Returns false when the app was not installed by com.android.vending, which is
 * always the case for a Morphe build. Forced to true.
 */
object LicenseClientPerformLocalInstallerCheckFingerprint : Fingerprint(
    definingClass = "Lcom/pairip/licensecheck/LicenseClient;",
    name = "performLocalInstallerCheck",
    accessFlags = listOf(AccessFlags.PRIVATE),
    returnType = "Z",
    parameters = emptyList(),
)

/**
 * PairIP LicenseClient.reportSuccessfulLicenseCheck(IBinder) — reports to Play.
 *
 * Talks to the Play Store licensing service again; no-op so nothing is sent.
 */
object LicenseClientReportSuccessFingerprint : Fingerprint(
    definingClass = "Lcom/pairip/licensecheck/LicenseClient;",
    name = "reportSuccessfulLicenseCheck",
    accessFlags = listOf(AccessFlags.PUBLIC),
    returnType = "V",
    parameters = listOf("Landroid/os/IBinder;"),
)

/**
 * PairIP LicenseClient$1.run() — the exitAction Runnable (System.exit(0)).
 *
 * Assigned to LicenseClient.exitAction in <clinit>. No-oping it means even a
 * direct exitAction.run() from native code cannot kill the process.
 */
object LicenseClientExitActionRunFingerprint : Fingerprint(
    definingClass = "Lcom/pairip/licensecheck/LicenseClient${'$'}1;",
    name = "run",
    accessFlags = listOf(AccessFlags.PUBLIC),
    returnType = "V",
    parameters = emptyList(),
)

/**
 * PairIP LicenseActivity.onStart() — shows the paywall / error dialog.
 *
 * Patched to finish() immediately so the activity never shows its UI and never
 * reaches closeApp()/exitApp().
 */
object LicenseActivityOnStartFingerprint : Fingerprint(
    definingClass = "Lcom/pairip/licensecheck/LicenseActivity;",
    name = "onStart",
    accessFlags = listOf(AccessFlags.PUBLIC),
    returnType = "V",
    parameters = emptyList(),
)

/**
 * PairIP LicenseActivity.exitApp() — finishAndRemoveTask + System.exit(0).
 */
object LicenseActivityExitAppFingerprint : Fingerprint(
    definingClass = "Lcom/pairip/licensecheck/LicenseActivity;",
    name = "exitApp",
    accessFlags = listOf(AccessFlags.PROTECTED),
    returnType = "V",
    parameters = emptyList(),
)

/**
 * PairIP LicenseActivity.closeApp() — graceful close / exit.
 */
object LicenseActivityCloseAppFingerprint : Fingerprint(
    definingClass = "Lcom/pairip/licensecheck/LicenseActivity;",
    name = "closeApp",
    accessFlags = listOf(AccessFlags.PRIVATE),
    returnType = "V",
    parameters = emptyList(),
)

/**
 * PairIP LicenseActivity.closeAllTasks() — finishAndRemoveTask on every task.
 */
object LicenseActivityCloseAllTasksFingerprint : Fingerprint(
    definingClass = "Lcom/pairip/licensecheck/LicenseActivity;",
    name = "closeAllTasks",
    accessFlags = listOf(AccessFlags.PROTECTED),
    returnType = "V",
    parameters = emptyList(),
)

/**
 * PairIP LicenseResponseHelper.validateResponse(Bundle, String) — JWS check.
 *
 * Verifies the RS256 signature of the Play Store response and the package
 * name. No-op so any response payload (including a fake one) validates.
 */
object LicenseValidateResponseFingerprint : Fingerprint(
    definingClass = "Lcom/pairip/licensecheck/LicenseResponseHelper;",
    name = "validateResponse",
    accessFlags = listOf(AccessFlags.PUBLIC, AccessFlags.STATIC),
    returnType = "V",
    parameters = listOf("Landroid/os/Bundle;", "Ljava/lang/String;"),
)
