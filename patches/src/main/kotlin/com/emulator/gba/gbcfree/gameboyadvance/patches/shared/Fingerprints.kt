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
