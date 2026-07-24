package com.chatminigamesolver.client.mixin;

import java.util.List;
import net.minecraft.client.GuiMessage;
import net.minecraft.client.gui.components.ChatComponent;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(ChatComponent.class)
public interface ChatComponentAccessor {
	@Accessor("trimmedMessages")
	List<GuiMessage.Line> chatminigamesolver$getTrimmedMessages();

	@Invoker("screenToChatX")
	double chatminigamesolver$screenToChatX(double mouseX);

	@Invoker("screenToChatY")
	double chatminigamesolver$screenToChatY(double mouseY);

	@Invoker("getMessageLineIndexAt")
	int chatminigamesolver$getMessageLineIndexAt(double chatX, double chatY);
}
