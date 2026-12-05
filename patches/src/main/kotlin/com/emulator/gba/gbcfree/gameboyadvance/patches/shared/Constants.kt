package com.emulator.gba.gbcfree.gameboyadvance.patches.shared

import app.morphe.patcher.patch.ApkFileType
import app.morphe.patcher.patch.AppTarget
import app.morphe.patcher.patch.Compatibility

object Constants {
    val GBA = Compatibility(
        name = "Emulador GBA - Jogos Retro",
        packageName = "com.emulator.gba.gbcfree.gameboyadvance",
        apkFileType = ApkFileType.XAPK,
        appIconColor = 0xE53935,
        targets = listOf(
            AppTarget(version = "1.2.87"),
            AppTarget(version = null, isExperimental = true)
        )
    )
}
