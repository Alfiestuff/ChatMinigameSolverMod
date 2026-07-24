package com.chatminigamesolver.client.compat;

import net.minecraft.client.GuiMessageTag;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.components.ChatComponent;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

public final class Chat {
	// Old ChatComponent has no notion of a "client-only" message source, so the mixin that watches for new
	// messages needs an explicit signal to ignore the answer this itself is about to post.
	private static boolean postingAnswer = false;

	private Chat() {
	}

	public static void postAnswer(ChatComponent chat, Component message) {
		postingAnswer = true;
		try {
			chat.addMessage(message, null, GuiMessageTag.systemSinglePlayer());
		} finally {
			postingAnswer = false;
		}
	}

	public static boolean isPostingAnswer() {
		return postingAnswer;
	}

	public static ChatComponent getChat(Minecraft minecraft) {
		return minecraft.gui.getChat();
	}

	public static int getGuiTicks(Minecraft minecraft) {
		return minecraft.gui.getGuiTicks();
	}

	public static Screen getScreen(Minecraft minecraft) {
		return minecraft.screen;
	}

	public static void setScreen(Minecraft minecraft, Screen screen) {
		minecraft.setScreen(screen);
	}

	public static Screen newChatScreen(String initial) {
		return new net.minecraft.client.gui.screens.ChatScreen(initial);
	}

	public static void sendChat(Minecraft minecraft, String message) {
		if (minecraft.getConnection() != null) {
			minecraft.getConnection().sendChat(message);
		}
	}
}
