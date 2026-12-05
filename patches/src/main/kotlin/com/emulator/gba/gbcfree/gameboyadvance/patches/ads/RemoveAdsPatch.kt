package com.emulator.gba.gbcfree.gameboyadvance.patches.ads

import app.morphe.patcher.extensions.InstructionExtensions.addInstructions
import app.morphe.patcher.patch.bytecodePatch
import com.emulator.gba.gbcfree.gameboyadvance.patches.shared.Constants.GBA
import com.emulator.gba.gbcfree.gameboyadvance.patches.shared.InterstitialGateFingerprint
import com.emulator.gba.gbcfree.gameboyadvance.patches.shared.ShowAdsGateFingerprint

@Suppress("unused")
val removeAdsPatch = bytecodePatch(
    name = "Remove ads",
    description = "Removes all ads: rewarded videos, interstitials, app-open ads " +
        "and the full-screen \"The ad is loading...\" wait dialog. Actions that " +
        "required watching an ad (starting a game, saving/loading progress, " +
        "downloading) proceed immediately.",
    default = true,
) {
    compatibleWith(GBA)

    execute {
        // k20.c() returns "!subscribed" — the master "should show ads" gate. Its
        // callers take the ad-free branch when it returns false, so the rewarded
        // flow never starts and the "The ad is loading..." wait dialog (ar1) is
        // never shown; the interstitial/app-open preload paths v()/w() and the
        // settings helpers also become no-ops because they check c() internally.
        ShowAdsGateFingerprint.method.addInstructions(0, """
            const/4 p0, 0x0
            return p0
        """.trimIndent())

        // vv1.d(Context) is the interstitial frequency gate MainActivity calls
        // directly, outside the k20 ad manager. Returning false skips that
        // interstitial show branch as well.
        InterstitialGateFingerprint.method.addInstructions(0, """
            const/4 p0, 0x0
            return p0
        """.trimIndent())
    }
}
