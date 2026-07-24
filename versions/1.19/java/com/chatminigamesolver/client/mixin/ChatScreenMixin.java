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
import net.minecraft.util.FormattedCharSequence;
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

	// Mirrors ChatComponent#getClickedComponentStyleAt's line lookup math; 1.19 has no invokable helper for it.
	@Inject(method = "mouseClicked", at = @At("HEAD"), cancellable = true)
	private void chatminigamesolver$fillInputFromClickedMessage(double mouseX, double mouseY, int button, CallbackInfoReturnable<Boolean> cir) {
		if (button != 0) {
			return;
		}

		ChatComponent chatComponent = Chat.getChat(this.minecraft);
		ChatComponentAccessor chat = (ChatComponentAccessor) chatComponent;

		double chatX = Math.floor((mouseX - 2.0) / chatComponent.getScale());
		double chatY = Math.floor(
			(this.minecraft.getWindow().getGuiScaledHeight() - mouseY - 40.0)
				/ (chatComponent.getScale() * (this.minecraft.options.chatLineSpacing().get() + 1.0))
		);
		if (chatX < 0.0 || chatY < 0.0) {
			return;
		}

		List<GuiMessage<FormattedCharSequence>> lines = chat.chatminigamesolver$getTrimmedMessages();
		int visibleLines = Math.min(chatComponent.getLinesPerPage(), lines.size());
		if (chatX > Math.floor(chatComponent.getWidth() / chatComponent.getScale()) || chatY >= 9 * visibleLines + visibleLines) {
			return;
		}

		int lineIndex = (int) (chatY / 9.0 + chat.chatminigamesolver$getChatScrollbarPos());
		if (lineIndex < 0 || lineIndex >= lines.size()) {
			return;
		}

		String plainLine = Words.plain(lines.get(lineIndex).getMessage());
		int localX = Mth.clamp((int) chatX, 0, this.font.width(plainLine));
		int charIndex = this.font.plainSubstrByWidth(plainLine, localX).length();
		String word = Words.wordAt(plainLine, charIndex);
		if (!word.isEmpty()) {
			this.input.setValue(word);
			cir.setReturnValue(true);
		}
	}
}
