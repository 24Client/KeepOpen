package org.polyfrost.keepopen.mixin;

//? if = 1.8.9 {
/*import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.world.ClientWorld;
import org.polyfrost.keepopen.client.KeepOpenManager;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Minecraft.class)
public class Mixin_Minecraft {
    @Inject(
        method = "setWorld(Lnet/minecraft/client/world/ClientWorld;Ljava/lang/String;)V",
        at = @At("HEAD")
    )
    private void keepopen$captureOnWorldChange(ClientWorld world, String title, CallbackInfo ci) {
        KeepOpenManager.onSetWorld((Minecraft) (Object) this, world);
    }

    @ModifyVariable(
        method = "openScreen(Lnet/minecraft/client/gui/screen/Screen;)V",
        at = @At("HEAD"),
        argsOnly = true
    )
    private Screen keepopen$restoreAfterWorldChange(Screen next) {
        return KeepOpenManager.onOpenScreen((Minecraft) (Object) this, next);
    }

    @Inject(method = "tick()V", at = @At("TAIL"))
    private void keepopen$tickCleanup(CallbackInfo ci) {
        KeepOpenManager.onTick((Minecraft) (Object) this);
    }
}
*///?} else {
import net.minecraft.client.Minecraft;
import org.spongepowered.asm.mixin.Mixin;

@Mixin(Minecraft.class)
public class Mixin_Minecraft {
}
//?}
