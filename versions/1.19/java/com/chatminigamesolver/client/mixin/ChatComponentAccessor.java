package com.chatminigamesolver.client.mixin;

import java.util.List;
import net.minecraft.client.GuiMessage;
import net.minecraft.client.gui.components.ChatComponent;
import net.minecraft.util.FormattedCharSequence;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(ChatComponent.class)
public interface ChatComponentAccessor {
	@Accessor("trimmedMessages")
	List<GuiMessage<FormattedCharSequence>> chatminigamesolver$getTrimmedMessages();

	@Accessor("chatScrollbarPos")
	int chatminigamesolver$getChatScrollbarPos();
}
