package com.emulator.gba.gbcfree.gameboyadvance.patches.iap

import app.morphe.patcher.extensions.InstructionExtensions.addInstructions
import app.morphe.patcher.patch.bytecodePatch
import com.emulator.gba.gbcfree.gameboyadvance.patches.shared.Constants.GBA
import com.emulator.gba.gbcfree.gameboyadvance.patches.shared.SubscribedStateFingerprint

@Suppress("unused")
val unlockPremiumPatch = bytecodePatch(
    name = "Unlock Premium",
    description = "Unlocks Premium (VIP) permanently. The subscription state is " +
        "forced to active on every update (app start, RevenueCat refresh, restore), " +
        "which also closes every ad gate and skips the paywall.",
    default = true,
) {
    compatibleWith(GBA)

    execute {
        // Lo5.d(Z) is the single setter of the premium state. It is called from
        // the startup cache restore (Application.onCreate reads the purchase token
        // from SharedPreferences), from the RevenueCat UpdatedCustomerInfoListener
        // and from the manual sync path. Forcing its argument to true makes every
        // caller set "subscribed = true", no purchase or network required.
        SubscribedStateFingerprint.method.addInstructions(0, "const/4 p1, 0x1")
    }
}
