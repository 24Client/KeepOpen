package org.polyfrost.keepopen.test

import org.junit.jupiter.api.Assertions.assertFalse
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.Test
import org.polyfrost.keepopen.client.KeepOpenManager

class KeepOpenClassifierTest {

    @Test
    fun `allows OneConfig, Polyfrost, Argentum, and Packed Packs client menus`() {
        assertTrue(KeepOpenManager.isSafeClientClassName("org.polyfrost.oneconfig.internal.ui.OneConfigScreen"))
        assertTrue(KeepOpenManager.isSafeClientClassName("org.polyfrost.oneconfig.internal.ui.compose.impls.OneConfigUIScreen"))
        assertTrue(KeepOpenManager.isSafeClientClassName("org.polyfrost.oneconfig.internal.ui.compose.impls.HudEditorUIScreen"))
        assertTrue(KeepOpenManager.isSafeClientClassName("cc.polyfrost.oneconfig.gui.OneConfigGui"))
        assertTrue(KeepOpenManager.isSafeClientClassName("org.polyfrost.polyplus.client.gui.pausescreen.OneClientPauseScreen"))
        assertTrue(KeepOpenManager.isSafeClientClassName("org.polyfrost.polyplus.client.gui.screens.settings.SettingsScreen"))
        assertTrue(KeepOpenManager.isSafeClientClassName("dev.rdh.argentum.impl.gui.VideoOptionsScreen"))
        assertTrue(KeepOpenManager.isSafeClientClassName("io.github.fishstiz.packed_packs.gui.screens.PackedPacksScreen"))
    }

    @Test
    fun `rejects unsafe or unknown screens`() {
        assertFalse(KeepOpenManager.isSafeClientClassName("org.polyfrost.polyplus.client.gui.screens.connection.ConnectingScreen"))
        assertFalse(KeepOpenManager.isSafeClientClassName("org.polyfrost.polyplus.client.gui.PolyPlusMainMenuScreen"))
        assertFalse(KeepOpenManager.isSafeClientClassName("org.polyfrost.polyplus.client.gui.PolyPlusLobbyScreen"))
        assertFalse(KeepOpenManager.isSafeClientClassName("com.example.somemod.gui.CustomServerNpcScreen"))
    }

    @Test
    fun `preserves safe screens on server-initiated null closes while allowing unsafe closes`() {
        assertFalse(
            KeepOpenManager.shouldAllowServerScreenClose(
                nextIsNull = true,
                worldLoaded = true,
                playerAlive = true,
                currentScreenPreserved = true,
            ),
        )
        assertTrue(
            KeepOpenManager.shouldAllowServerScreenClose(
                nextIsNull = true,
                worldLoaded = true,
                playerAlive = true,
                currentScreenPreserved = false,
            ),
        )
        assertTrue(
            KeepOpenManager.shouldAllowServerScreenClose(
                nextIsNull = true,
                worldLoaded = false,
                playerAlive = true,
                currentScreenPreserved = true,
            ),
        )
        assertTrue(
            KeepOpenManager.shouldAllowServerScreenClose(
                nextIsNull = true,
                worldLoaded = true,
                playerAlive = false,
                currentScreenPreserved = true,
            ),
        )
        assertTrue(
            KeepOpenManager.shouldAllowServerScreenClose(
                nextIsNull = false,
                worldLoaded = true,
                playerAlive = true,
                currentScreenPreserved = true,
            ),
        )
    }
}
