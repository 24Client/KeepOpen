package org.polyfrost.keepopen.mixin;

//? if = 1.8.9 {
/*import com.llamalad7.mixinextras.injector.v2.WrapWithCondition;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.living.player.LocalClientPlayerEntity;
import net.minecraft.client.gui.screen.Screen;
import org.polyfrost.keepopen.client.KeepOpenManager;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(LocalClientPlayerEntity.class)
public class Mixin_LocalClientPlayerEntity {
    @WrapWithCondition(
        method = "doCloseMenu()V",
        at = @At(
            value = "INVOKE",
            target = "Lnet/minecraft/client/Minecraft;openScreen(Lnet/minecraft/client/gui/screen/Screen;)V"
        )
    )
    private boolean keepopen$preserveScreenOnServerCloseMenu(Minecraft minecraft, Screen screen) {
        return KeepOpenManager.shouldAllowServerScreenClose(minecraft, screen);
    }
}
*///?} else {
import net.minecraft.client.Minecraft;
import org.spongepowered.asm.mixin.Mixin;

@Mixin(Minecraft.class)
public class Mixin_LocalClientPlayerEntity {
}
//?}
