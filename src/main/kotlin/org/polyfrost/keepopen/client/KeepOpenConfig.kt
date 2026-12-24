package org.polyfrost.keepopen.client

import org.polyfrost.keepopen.KeepOpenConstants
import org.polyfrost.oneconfig.api.config.v1.Config
import org.polyfrost.oneconfig.api.config.v1.annotations.Switch

object KeepOpenConfig : Config(
    "${KeepOpenConstants.ID}.json",
    KeepOpenConstants.NAME,
    Category.QOL,
) {
    @JvmStatic
    @Switch(
        title = "Keep Chat Open on World Change",
        description = "Saves your open chat draft, cursor position, and text selection across world changes or server switches, and restores it once loading finishes.",
    )
    var keepChatOpen = true

    @JvmStatic
    @Switch(
        title = "Keep Client Menus Open on World Change",
        description = "Restores safe client-side menus (such as OneConfig, pause, options, video, controls, sound, language, and resource pack screens) after a world change or server switch.",
    )
    var keepClientMenusOpen = true
}
