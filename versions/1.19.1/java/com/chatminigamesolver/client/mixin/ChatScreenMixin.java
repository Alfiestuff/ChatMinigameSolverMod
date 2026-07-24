package com.chatminigamesolver.client.mixin;

import com.chatminigamesolver.client.chat.Words;
import com.chatminigamesolver.client.compat.Chat;
import java.util.List;
import net.minecraft.client.GuiMessage;
import net.minecraft.client.gui.components.ChatComponent;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.client.gui.screens.ChatScreen;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import net.minecraft.util.Mth;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(ChatScreen.class)
public abstract class ChatScreenMixin extends Screen {

	@Shadow
	protected EditBox input;

	private ChatScreenMixin(Component title) {
		super(title);
	}

	@Inject(method = "mouseClicked", at = @At("HEAD"), cancellable = true)
	private void chatminigamesolver$fillInputFromClickedMessage(double mouseX, double mouseY, int button, CallbackInfoReturnable<Boolean> cir) {
		if (button != 0) {
			return;
		}

		ChatComponent chatComponent = Chat.getChat(this.minecraft);
		ChatComponentAccessor chat = (ChatComponentAccessor) chatComponent;
		double chatX = chat.chatminigamesolver$screenToChatX(mouseX);
		if (chatX < 0.0 || chatX > Math.floor(chatComponent.getWidth() / chatComponent.getScale())) {
			return;
		}

		double chatY = chat.chatminigamesolver$screenToChatY(mouseY);
		int lineIndex = chat.chatminigamesolver$getMessageIndexAt(chatY);
		if (lineIndex < 0) {
			return;
		}

		List<GuiMessage.Line> lines = chat.chatminigamesolver$getTrimmedMessages();
		if (lineIndex >= lines.size()) {
			return;
		}

		String plainLine = Words.plain(lines.get(lineIndex).content());
		int localX = Mth.clamp((int) Math.round(chatX), 0, this.font.width(plainLine));
		int charIndex = this.font.plainSubstrByWidth(plainLine, localX).length();
		String word = Words.wordAt(plainLine, charIndex);
		if (!word.isEmpty()) {
			this.input.setValue(word);
			cir.setReturnValue(true);
		}
	}
}
