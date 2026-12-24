package org.polyfrost.keepopen

import net.fabricmc.api.ClientModInitializer
import org.polyfrost.keepopen.client.KeepOpenClient

class KeepOpenEntrypoint : ClientModInitializer {
    override fun onInitializeClient() {
        KeepOpenClient.initialize()
    }
}
