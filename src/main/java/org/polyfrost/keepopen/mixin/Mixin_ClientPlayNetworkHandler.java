package org.polyfrost.keepopen.mixin;

//? if = 1.8.9 {
/*import com.llamalad7.mixinextras.injector.v2.WrapWithCondition;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.network.handler.ClientPlayNetworkHandler;
import org.polyfrost.keepopen.client.KeepOpenManager;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(ClientPlayNetworkHandler.class)
public class Mixin_ClientPlayNetworkHandler {
    @WrapWithCondition(
        method = "handlePlayerMove(Lnet/minecraft/network/packet/s2c/play/PlayerMoveS2CPacket;)V",
        at = @At(
            value = "INVOKE",
            target = "Lnet/minecraft/client/Minecraft;openScreen(Lnet/minecraft/client/gui/screen/Screen;)V"
        )
    )
    private boolean keepopen$preserveScreenOnInitialPlayerMove(Minecraft minecraft, Screen screen) {
        return KeepOpenManager.shouldAllowServerScreenClose(minecraft, screen);
    }
}
*///?} else {
import net.minecraft.client.Minecraft;
import org.spongepowered.asm.mixin.Mixin;

@Mixin(Minecraft.class)
public class Mixin_ClientPlayNetworkHandler {
}
//?}
