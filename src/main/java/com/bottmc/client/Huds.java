package com.bottmc.client;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElement;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import java.util.function.BiConsumer;

public final class Huds {
    public interface Original { void extractRenderState(GuiGraphicsExtractor g); }

    // wraps a vanilla element so it can be moved, hidden or replaced
    public static HudElement wrap(HudElement vanilla, BiConsumer<GuiGraphicsExtractor, Original> draw) {
        return (g, tick) -> draw.accept(g, gg -> vanilla.extractRenderState(gg, tick));
    }
}
