package com.chatminigamesolver.client.compat;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.components.ChatComponent;
import net.minecraft.client.gui.screens.Screen;

public final class Chat {
	private Chat() {
	}

	public static ChatComponent getChat(Minecraft minecraft) {
		return minecraft.gui.hud.getChat();
	}

	public static int getGuiTicks(Minecraft minecraft) {
		return minecraft.gui.hud.getGuiTicks();
	}

	public static Screen getScreen(Minecraft minecraft) {
		return minecraft.gui.screen();
	}

	public static void setScreen(Minecraft minecraft, Screen screen) {
		minecraft.gui.setScreen(screen);
	}

	public static void sendChat(Minecraft minecraft, String message) {
		if (minecraft.getConnection() != null) {
			minecraft.getConnection().sendChat(message);
		}
	}
}
