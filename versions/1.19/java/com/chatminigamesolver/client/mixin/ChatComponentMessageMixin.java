package com.chatminigamesolver.client.mixin;

import com.chatminigamesolver.client.compat.Chat;
import com.chatminigamesolver.client.puzzle.Detector;
import net.minecraft.client.gui.components.ChatComponent;
import net.minecraft.network.chat.Component;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ChatComponent.class)
public class ChatComponentMessageMixin {
	// No source/signature metadata exists here, so "secure server messages only" can't be enforced on 1.19.
	@Inject(method = "addMessage(Lnet/minecraft/network/chat/Component;)V", at = @At("RETURN"))
	private void chatminigamesolver$onAddMessage(Component contents, CallbackInfo ci) {
		if (Chat.isPostingAnswer()) {
			return;
		}
		Detector.handle((ChatComponent) (Object) this, contents, true);
	}
}
