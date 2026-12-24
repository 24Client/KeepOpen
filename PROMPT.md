Goal: Prevent world changes / server switches (e.g. Hypixel lobby warps or AFK Limbo) from closing an open chat input draft or safe client-side menus in Minecraft 1.8.9 (Ornithe).

Requirements:
1. Inspect 1.8.9 Feather mappings for `Minecraft.setWorld`, `Minecraft.openScreen`, `ClientPlayNetworkHandler` (join/respawn packets), `ChatScreen`, and `DownloadingTerrainScreen`.
2. Add two OneConfig toggles:
   - "Keep Chat Open on World Change" (default `true`): If the player has `ChatScreen` open when a world change occurs (including when `DownloadingTerrainScreen` briefly appears), save the current chat text field contents, cursor position, and selection range. As soon as the new world finishes loading and `DownloadingTerrainScreen` clears, automatically re-open `ChatScreen` with the exact saved text, cursor position, and selection intact.
   - "Keep Client Menus Open on World Change" (default `true`): If the player is inside a safe, purely client-side menu when a world change occurs, restore that screen after the world finishes loading.
3. CRITICAL safety allowlist/blocklist for menus:
   - NEVER restore server-backed inventory/container screens (`InventoryMenuScreen`, chests, NPC GUIs), `DeathScreen`, `DisconnectedScreen`, `DownloadingTerrainScreen`, or `TitleScreen`—those must still close normally so the client never desyncs or softlocks.
   - DO restore safe client-side screens: OneConfig screens (`org.polyfrost.*` / `cc.polyfrost.*`, including `HudEditorUIScreen` and `OneConfigUIScreen`), Vanilla Pause Menu, Options, Video Settings (including Argentum's video settings screen), Controls, Sound, Language, and Resource Packs screens (including Packed Packs).
   - Also keep open chat and safe client-side screens open when mods such as Sarcio skip `DownloadingTerrainScreen` (preventing `ClientPlayNetworkHandler.handlePlayerMove`'s initial `openScreen(null)` and server `CloseInventoryMenuS2CPacket` / `LocalClientPlayerEntity.doCloseMenu` from closing preserved screens while still closing containers/unsafe screens normally).
   - Make sure the saved screen reference is cleared properly once restored (or if the player disconnects to the title screen) so it never leaks memory or re-opens unexpectedly later.
4. Verify with the 1.8.9 Gradle build.
