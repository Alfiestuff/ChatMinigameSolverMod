package com.chatminigamesolver.client.util;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;

public final class Delay {
	private record Scheduled(long dueAtMillis, Runnable task) {
	}

	private static final List<Scheduled> PENDING = new ArrayList<>();

	private Delay() {
	}

	public static void register() {
		ClientTickEvents.END_CLIENT_TICK.register(client -> tick());
	}

	public static void runAfter(long delayMillis, Runnable task) {
		PENDING.add(new Scheduled(System.currentTimeMillis() + delayMillis, task));
	}

	private static void tick() {
		if (PENDING.isEmpty()) {
			return;
		}
		long now = System.currentTimeMillis();
		Iterator<Scheduled> it = PENDING.iterator();
		while (it.hasNext()) {
			Scheduled scheduled = it.next();
			if (now >= scheduled.dueAtMillis()) {
				it.remove();
				scheduled.task().run();
			}
		}
	}
}
