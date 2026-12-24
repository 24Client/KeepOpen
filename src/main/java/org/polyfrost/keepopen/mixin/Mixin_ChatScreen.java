package org.polyfrost.keepopen.mixin;

//? if = 1.8.9 {
/*import net.minecraft.client.gui.screen.game.ChatScreen;
import net.minecraft.client.gui.widget.TextFieldWidget;
import org.polyfrost.keepopen.client.KeepOpenManager;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ChatScreen.class)
public class Mixin_ChatScreen {
    @Shadow
    protected TextFieldWidget chatField;

    @Inject(method = "init()V", at = @At("TAIL"))
    private void keepopen$restoreChatDraft(CallbackInfo ci) {
        if (this.chatField == null) return;
        KeepOpenManager.ChatDraft draft = KeepOpenManager.consumeChatDraft((ChatScreen) (Object) this);
        if (draft == null) return;
        this.chatField.setText(draft.getText());
        this.chatField.setCursor(draft.getCursor());
        this.chatField.setSelectionEnd(draft.getSelectionEnd());
    }
}
*///?} else {
import net.minecraft.client.Minecraft;
import org.spongepowered.asm.mixin.Mixin;

@Mixin(Minecraft.class)
public class Mixin_ChatScreen {
}
//?}
