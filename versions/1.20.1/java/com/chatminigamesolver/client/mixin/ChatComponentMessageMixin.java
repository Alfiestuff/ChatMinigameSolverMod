package com.chatminigamesolver.client.mixin;

import com.chatminigamesolver.client.compat.Chat;
import com.chatminigamesolver.client.puzzle.Detector;
import net.minecraft.client.GuiMessageTag;
import net.minecraft.client.gui.components.ChatComponent;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MessageSignature;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ChatComponent.class)
public class ChatComponentMessageMixin {
	@Inject(method = "addMessage(Lnet/minecraft/network/chat/Component;Lnet/minecraft/network/chat/MessageSignature;Lnet/minecraft/client/GuiMessageTag;)V", at = @At("RETURN"))
	private void chatminigamesolver$onAddMessage(Component contents, @Nullable MessageSignature signature, @Nullable GuiMessageTag tag, CallbackInfo ci) {
		if (Chat.isPostingAnswer()) {
			return;
		}
		Detector.handle((ChatComponent) (Object) this, contents, signature == null);
	}
}
