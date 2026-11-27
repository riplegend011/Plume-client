/*
 * This file is part of the Plume Client distribution.
 * Copyright (c) 2026 pivosos2007.
 *
 * Licensed under the GNU General Public License v3.0.
 */

package plume.client.features.module.modules.visuals;

import net.minecraft.client.Minecraft;
import net.minecraft.util.Mth;
import plume.client.config.values.BooleanValue;
import plume.client.config.values.NumberValue;
import plume.client.config.values.RGBAColorValue;
import plume.client.features.module.Module;
import plume.client.features.module.ModuleCategory;
import plume.client.features.module.ModuleInfo;
import plume.client.render.engine.renderer.Renderer2D;

@ModuleInfo(
        id = "low-health-warning",
        displayName = "Low Health Warning",
        category = ModuleCategory.VISUALS,
        description = "Pulses a screen-edge warning when health is low."
)
public final class LowHealthWarning extends Module {
    private final Minecraft mc = Minecraft.getInstance();
    private final NumberValue<Float> warnBelow =
            num("lowHealthWarnBelow", "warn_below", 7.0f, 2.0f, 20.0f);
    private final BooleanValue countAbsorption =
            bool("lowHealthCountAbsorption", "count_absorption", true);
    private final NumberValue<Float> intensity =
            num("lowHealthIntensity", "intensity", 0.7f, 0.2f, 1.0f);
    private final NumberValue<Float> reach =
            num("lowHealthReach", "reach", 0.16f, 0.06f, 0.35f);
    private final RGBAColorValue color =
            color("lowHealthColor", "color", "#FFFF3344");
    private float level;
    private long lastFrame;

    @Override
    public void onDisable() {
        level = 0.0f;
        lastFrame = 0L;
    }

    @Override
    public void onRenderHudEngine(Renderer2D renderer,
                                  plume.client.render.engine.text.TextRenderer textRenderer,
                                  net.minecraft.client.gui.GuiGraphicsExtractor ctx,
                                  float tickDelta) {
        if (!isEnabled() || mc.player == null) {
            level = 0.0f;
            lastFrame = 0L;
            return;
        }

        long now = System.nanoTime();
        float deltaSeconds = lastFrame == 0L
                ? 0.0f
                : Mth.clamp((now - lastFrame) / 1_000_000_000.0f, 0.0f, 0.1f);
        lastFrame = now;

        float health = mc.player.getHealth();
        if (countAbsorption.get()) {
            health += mc.player.getAbsorptionAmount();
        }
        float threshold = warnBelow.get();
        float danger = Mth.clamp((threshold - health) / threshold, 0.0f, 1.0f);
        float target = health < threshold && !mc.player.isDeadOrDying() ? 1.0f : 0.0f;
        float rate = target > level ? 5.0f : 2.6f;
        level += (target - level) * (1.0f - (float) Math.exp(-rate * deltaSeconds));
        if (level < 0.003f && target == 0.0f) {
            level = 0.0f;
            return;
        }

        float pulse = 0.5f + 0.5f * (float) Math.sin(now / 450_000_000.0);
        float strength = intensity.get() * level * (0.45f + 0.55f * danger);
        float edge = reach.get() * Math.min(mc.getWindow().getGuiScaledWidth(), mc.getWindow().getGuiScaledHeight());
        int baseColor = color.getArgb();
        int clear = baseColor & 0x00FFFFFF;
        int alpha = Math.round(255.0f * strength * (0.6f + 0.4f * pulse));
        int warning = (baseColor & 0x00FFFFFF) | (alpha << 24);
        int halfWarning = (baseColor & 0x00FFFFFF) | ((alpha / 2) << 24);
        int width = mc.getWindow().getGuiScaledWidth();
        int height = mc.getWindow().getGuiScaledHeight();

        renderer.quad(0, 0, width, edge, warning, warning, clear, clear);
        renderer.quad(0, height - edge, width, edge, clear, clear, warning, warning);
        renderer.quad(0, 0, edge, height, warning, clear, clear, warning);
        renderer.quad(width - edge, 0, edge, height, clear, warning, warning, clear);
        renderer.quad(0, 0, width, 1, halfWarning);
        renderer.quad(0, height - 1, width, 1, halfWarning);
        renderer.quad(0, 0, 1, height, halfWarning);
        renderer.quad(width - 1, 0, 1, height, halfWarning);
    }
}
