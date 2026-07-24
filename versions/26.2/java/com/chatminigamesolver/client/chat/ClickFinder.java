package com.chatminigamesolver.client.chat;

import net.minecraft.client.gui.ActiveTextCollector;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.TextAlignment;
import net.minecraft.client.renderer.state.gui.GuiTextRenderState;
import net.minecraft.network.chat.Component;
import net.minecraft.util.ARGB;
import net.minecraft.util.FormattedCharSequence;
import org.joml.Matrix3x2f;
import org.joml.Vector2f;
import org.jspecify.annotations.Nullable;

public final class ClickFinder implements ActiveTextCollector {
	private final Font font;
	private final int testX;
	private final int testY;
	private ActiveTextCollector.Parameters defaultParameters = new ActiveTextCollector.Parameters(new Matrix3x2f());

	@Nullable
	private FormattedCharSequence hit;
	private int hitLocalX;

	public ClickFinder(Font font, int testX, int testY) {
		this.font = font;
		this.testX = testX;
		this.testY = testY;
	}

	@Nullable
	public FormattedCharSequence hit() {
		return this.hit;
	}

	public int hitLocalX() {
		return this.hitLocalX;
	}

	@Override
	public ActiveTextCollector.Parameters defaultParameters() {
		return this.defaultParameters;
	}

	@Override
	public void defaultParameters(final ActiveTextCollector.Parameters newParameters) {
		this.defaultParameters = newParameters;
	}

	@Override
	public void accept(
		final TextAlignment alignment, final int anchorX, final int y, final ActiveTextCollector.Parameters parameters, final FormattedCharSequence text
	) {
		if (this.hit == null) {
			int leftX = alignment.calculateLeft(anchorX, this.font, text);
			GuiTextRenderState renderState = new GuiTextRenderState(
				this.font, text, parameters.pose(), leftX, y, ARGB.white(parameters.opacity()), 0, true, true, parameters.scissor()
			);
			Vector2f local = parameters.pose().invert(new Matrix3x2f()).transformPosition(new Vector2f(this.testX, this.testY));
			ActiveTextCollector.findElementUnderCursor(renderState, this.testX, this.testY, style -> {
				this.hit = text;
				this.hitLocalX = Math.round(local.x()) - leftX;
			});
		}
	}

	@Override
	public void acceptScrolling(
		final Component message, final int centerX, final int left, final int right, final int top, final int bottom,
		final ActiveTextCollector.Parameters parameters
	) {
	}
}
