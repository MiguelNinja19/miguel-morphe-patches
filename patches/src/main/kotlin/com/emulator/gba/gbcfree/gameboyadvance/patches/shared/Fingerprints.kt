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
 * during startup. This is the "PairIP error" that remains when only the
 * license check is bypassed.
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
 * as well so any other path that consults it (future PairIP versions,
 * reflective/VM calls) also accepts the re-signed certificate.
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
