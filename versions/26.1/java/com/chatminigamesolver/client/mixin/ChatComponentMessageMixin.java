package com.chatminigamesolver.client.mixin;

import com.chatminigamesolver.client.puzzle.Detector;
import net.minecraft.client.gui.components.ChatComponent;
import net.minecraft.client.multiplayer.chat.GuiMessageSource;
import net.minecraft.client.multiplayer.chat.GuiMessageTag;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MessageSignature;
import org.jspecify.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ChatComponent.class)
public class ChatComponentMessageMixin {
	@Inject(method = "addMessage", at = @At("RETURN"))
	private void chatminigamesolver$onAddMessage(
		Component contents, @Nullable MessageSignature signature, GuiMessageSource source, @Nullable GuiMessageTag tag, CallbackInfo ci
	) {
		if (source == GuiMessageSource.SYSTEM_CLIENT) {
			return;
		}
		Detector.handle((ChatComponent) (Object) this, contents, source == GuiMessageSource.SYSTEM_SERVER);
	}
}
