package org.polyfrost.keepopen.client

//? if = 1.8.9 {
/*import net.minecraft.client.Minecraft
import net.minecraft.client.gui.screen.ConfirmScreen
import net.minecraft.client.gui.screen.CreditsScreen
import net.minecraft.client.gui.screen.DemoScreen
import net.minecraft.client.gui.screen.FatalErrorScreen
import net.minecraft.client.gui.screen.OutOfMemoryScreen
import net.minecraft.client.gui.screen.Screen
import net.minecraft.client.gui.screen.game.BookEditScreen
import net.minecraft.client.gui.screen.game.ChatScreen
import net.minecraft.client.gui.screen.game.CommandBlockScreen
import net.minecraft.client.gui.screen.game.ConfirmChatLinkScreen
import net.minecraft.client.gui.screen.game.DeathScreen
import net.minecraft.client.gui.screen.game.SignEditScreen
import net.minecraft.client.gui.screen.game.SleepingChatScreen
import net.minecraft.client.gui.screen.game.inventory.InventoryMenuScreen
import net.minecraft.client.gui.screen.menu.GameMenuScreen
import net.minecraft.client.gui.screen.menu.TitleScreen
import net.minecraft.client.gui.screen.menu.multiplayer.AddServerScreen
import net.minecraft.client.gui.screen.menu.multiplayer.ConnectScreen
import net.minecraft.client.gui.screen.menu.multiplayer.DirectConnectScreen
import net.minecraft.client.gui.screen.menu.multiplayer.DisconnectedScreen
import net.minecraft.client.gui.screen.menu.multiplayer.DownloadingTerrainScreen
import net.minecraft.client.gui.screen.menu.multiplayer.MultiplayerScreen
import net.minecraft.client.gui.screen.menu.options.ChatOptionsScreen
import net.minecraft.client.gui.screen.menu.options.ControlsOptionsScreen
import net.minecraft.client.gui.screen.menu.options.LanguageOptionsScreen
import net.minecraft.client.gui.screen.menu.options.OptionsScreen
import net.minecraft.client.gui.screen.menu.options.SkinCustomizationScreen
import net.minecraft.client.gui.screen.menu.options.SnooperScreen
import net.minecraft.client.gui.screen.menu.options.SoundsScreen
import net.minecraft.client.gui.screen.menu.options.TwitchOptionsScreen
import net.minecraft.client.gui.screen.menu.options.VideoOptionsScreen
import net.minecraft.client.gui.screen.menu.resourcepacks.ResourcePacksScreen
import net.minecraft.client.gui.screen.menu.world.CreateWorldScreen
import net.minecraft.client.gui.screen.menu.world.OpenToLanScreen
import net.minecraft.client.gui.screen.menu.world.SelectWorldScreen
import net.minecraft.client.world.ClientWorld
import org.polyfrost.keepopen.mixin.accessor.ChatScreenAccessor
*///?}

object KeepOpenManager {
    private const val MAX_TICKS_WITHOUT_TERRAIN = 5

    private val BLOCKED_POLY_SCREEN_TOKENS = arrayOf(
        "Connecting",
        "Disconnected",
        "MainMenu",
        "LobbyScreen",
        "Loading",
        "Onboarding",
        "BadMods",
        "RamGuide",
        "WorldShell",
    )

    data class ChatDraft(
        val text: String,
        val cursor: Int,
        val selectionEnd: Int,
    )

    @JvmStatic
    fun isSafeClientClassName(className: String): Boolean {
        if (className.startsWith("dev.rdh.argentum.")) return true
        if (className.startsWith("io.github.fishstiz.packed_packs.gui.screens.")) return true
        if (className.startsWith("org.polyfrost.") || className.startsWith("cc.polyfrost.")) {
            val simpleName = className.substringAfterLast('.')
            return BLOCKED_POLY_SCREEN_TOKENS.none { simpleName.contains(it) }
        }
        return false
    }

    @JvmStatic
    fun shouldAllowServerScreenClose(
        nextIsNull: Boolean,
        worldLoaded: Boolean,
        playerAlive: Boolean,
        currentScreenPreserved: Boolean,
    ): Boolean {
        if (!nextIsNull) return true
        if (!worldLoaded || !playerAlive) return true
        return !currentScreenPreserved
    }

    //? if = 1.8.9 {
    /*private var savedChat: ChatDraft? = null
    private var savedMenu: Screen? = null
    private var sawDownloadingTerrain = false
    private var ticksWithoutTerrain = 0
    private var pendingChatTarget: ChatScreen? = null
    private var pendingChatDraft: ChatDraft? = null

    @JvmStatic
    fun clearPending() {
        savedChat = null
        savedMenu = null
        sawDownloadingTerrain = false
        ticksWithoutTerrain = 0
        pendingChatTarget = null
        pendingChatDraft = null
    }

    @JvmStatic
    fun onSetWorld(mc: Minecraft, newWorld: ClientWorld?) {
        if (newWorld == null) {
            clearPending()
            return
        }
        val current = mc.screen
        if (current == null) {
            clearPending()
            return
        }
        if (current is DownloadingTerrainScreen) {
            // Preserve already-saved state across consecutive BungeeCord/lobby respawns.
            return
        }
        captureScreen(current)
    }

    @JvmStatic
    fun onOpenScreen(mc: Minecraft, next: Screen?): Screen? {
        if (next is DownloadingTerrainScreen) {
            if (savedChat == null && savedMenu == null) {
                val current = mc.screen
                if (current != null && current !is DownloadingTerrainScreen) {
                    captureScreen(current)
                }
            }
            if (savedChat != null || savedMenu != null) {
                sawDownloadingTerrain = true
                ticksWithoutTerrain = 0
            }
            return next
        }

        if (next == null && mc.screen is DownloadingTerrainScreen) {
            val player = mc.player
            if (mc.world == null || player == null || player.health <= 0f) {
                clearPending()
                return null
            }
            val chatDraft = savedChat
            if (chatDraft != null) {
                clearPending()
                val restored = ChatScreen(chatDraft.text)
                pendingChatTarget = restored
                pendingChatDraft = chatDraft
                return restored
            }
            val menu = savedMenu
            if (menu != null) {
                clearPending()
                return menu
            }
            return null
        }

        if (next !== pendingChatTarget) {
            clearPending()
        }
        return next
    }

    @JvmStatic
    fun onTick(mc: Minecraft) {
        if ((savedChat != null || savedMenu != null) && mc.screen !is DownloadingTerrainScreen) {
            if (sawDownloadingTerrain || ++ticksWithoutTerrain > MAX_TICKS_WITHOUT_TERRAIN) {
                clearPending()
            }
        }
        if (pendingChatTarget != null && mc.screen !== pendingChatTarget) {
            pendingChatTarget = null
            pendingChatDraft = null
        }
    }

    @JvmStatic
    fun consumeChatDraft(screen: ChatScreen): ChatDraft? {
        if (pendingChatTarget === screen) {
            val draft = pendingChatDraft
            pendingChatTarget = null
            pendingChatDraft = null
            return draft
        }
        return null
    }

    @JvmStatic
    fun shouldAllowServerScreenClose(mc: Minecraft, next: Screen?): Boolean {
        val current = mc.screen
        val player = mc.player
        val allow = shouldAllowServerScreenClose(
            nextIsNull = next == null,
            worldLoaded = mc.world != null,
            playerAlive = player != null && player.health > 0f,
            currentScreenPreserved = current != null && isPreservedOpenScreen(current),
        )
        if (!allow) {
            clearPending()
        }
        return allow
    }

    @JvmStatic
    fun isPreservedOpenScreen(screen: Screen): Boolean {
        if (screen is ChatScreen && screen !is SleepingChatScreen) {
            return KeepOpenConfig.keepChatOpen
        }
        return KeepOpenConfig.keepClientMenusOpen && isSafeClientMenu(screen)
    }

    private fun captureScreen(screen: Screen) {
        if (screen is ChatScreen && screen !is SleepingChatScreen) {
            if (!KeepOpenConfig.keepChatOpen) {
                clearPending()
                return
            }
            val field = (screen as ChatScreenAccessor).`keepopen$getChatField`()
            if (field == null) {
                clearPending()
                return
            }
            savedChat = ChatDraft(field.text.orEmpty(), field.cursor, field.selectionEnd)
            savedMenu = null
            sawDownloadingTerrain = false
            ticksWithoutTerrain = 0
            return
        }

        if (KeepOpenConfig.keepClientMenusOpen && isSafeClientMenu(screen)) {
            savedMenu = screen
            savedChat = null
            sawDownloadingTerrain = false
            ticksWithoutTerrain = 0
            return
        }

        clearPending()
    }

    @JvmStatic
    fun isSafeClientMenu(screen: Screen): Boolean {
        if (isBlockedScreen(screen)) return false
        if (isAllowedVanillaMenu(screen)) return true
        return isSafeClientClassName(screen.javaClass.name)
    }

    private fun isBlockedScreen(screen: Screen): Boolean =
        screen is InventoryMenuScreen ||
            screen is DeathScreen ||
            screen is DisconnectedScreen ||
            screen is DownloadingTerrainScreen ||
            screen is TitleScreen ||
            screen is ConnectScreen ||
            screen is ChatScreen ||
            screen is SleepingChatScreen ||
            screen is SignEditScreen ||
            screen is BookEditScreen ||
            screen is CommandBlockScreen ||
            screen is OpenToLanScreen ||
            screen is SelectWorldScreen ||
            screen is CreateWorldScreen ||
            screen is MultiplayerScreen ||
            screen is DirectConnectScreen ||
            screen is AddServerScreen ||
            screen is ConfirmScreen ||
            screen is ConfirmChatLinkScreen ||
            screen is CreditsScreen ||
            screen is DemoScreen ||
            screen is FatalErrorScreen ||
            screen is OutOfMemoryScreen

    private fun isAllowedVanillaMenu(screen: Screen): Boolean =
        screen is GameMenuScreen ||
            screen is OptionsScreen ||
            screen is VideoOptionsScreen ||
            screen is ControlsOptionsScreen ||
            screen is SoundsScreen ||
            screen is LanguageOptionsScreen ||
            screen is ResourcePacksScreen ||
            screen is ChatOptionsScreen ||
            screen is SkinCustomizationScreen ||
            screen is SnooperScreen ||
            screen is TwitchOptionsScreen
    *///?}
}
