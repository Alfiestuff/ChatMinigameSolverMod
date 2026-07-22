package com.chatminigamesolver.client.mixin;

import com.chatminigamesolver.client.chat.ClickFinder;
import com.chatminigamesolver.client.chat.Words;
import com.chatminigamesolver.client.compat.Chat;
import net.minecraft.client.gui.components.ChatComponent;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.client.gui.screens.ChatScreen;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.client.multiplayer.chat.GuiMessage;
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

	@Shadow
	private ChatComponent.DisplayMode displayMode;

	private ChatScreenMixin(Component title) {
		super(title);
	}

	@Inject(
		method = "mouseClicked",
		at = @At(
			value = "INVOKE",
			target = "Lnet/minecraft/client/gui/screens/Screen;mouseClicked(Lnet/minecraft/client/input/MouseButtonEvent;Z)Z"
		),
		cancellable = true
	)
	private void chatminigamesolver$fillInputFromClickedMessage(MouseButtonEvent event, boolean doubleClick, CallbackInfoReturnable<Boolean> cir) {
		if (event.button() != 0) {
			return;
		}

		ChatComponent chat = Chat.getChat(this.minecraft);
		ClickFinder finder = new ClickFinder(this.getFont(), (int) event.x(), (int) event.y());
		chat.captureClickableText(finder, this.minecraft.getWindow().getGuiScaledHeight(), Chat.getGuiTicks(this.minecraft), this.displayMode);

		FormattedCharSequence hitSequence = finder.hit();
		if (hitSequence == null) {
			return;
		}

		for (GuiMessage.Line line : ((ChatComponentAccessor) chat).chatminigamesolver$getTrimmedMessages()) {
			if (line.content() == hitSequence) {
				String plainLine = Words.plain(line.content());
				int localX = Mth.clamp(finder.hitLocalX(), 0, this.getFont().width(plainLine));
				int charIndex = this.getFont().plainSubstrByWidth(plainLine, localX).length();
				String word = Words.wordAt(plainLine, charIndex);
				if (!word.isEmpty()) {
					this.input.setValue(word);
					cir.setReturnValue(true);
				}
				return;
			}
		}
	}
}
