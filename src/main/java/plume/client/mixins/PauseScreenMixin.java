/*
 * This file is part of the Plume Client distribution.
 * Copyright (c) 2026 pivosos2007.
 *
 * Licensed under the GNU General Public License v3.0.
 */

package plume.client.mixins;

import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.Tooltip;
import net.minecraft.client.gui.screens.PauseScreen;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import plume.client.features.module.Modules;
import plume.client.features.module.modules.combat.PvpCooldowns;

@Mixin(PauseScreen.class)
public abstract class PauseScreenMixin {
    @Shadow
    @Nullable
    private Button disconnectButton;

    @Unique
    private Button plume$lastExitButton;
    @Unique
    private boolean plume$disconnectBlocked;
    @Unique
    private boolean plume$previousExitActive = true;

    @Inject(method = "init", at = @At("TAIL"))
    private void plume$blockDisconnectOnInit(CallbackInfo ci) {
        plume$syncDisconnectButton();
    }

    @Inject(method = "extractRenderState", at = @At("HEAD"))
    private void plume$blockDisconnectOnRender(GuiGraphicsExtractor context, int mouseX, int mouseY, float deltaTicks, CallbackInfo ci) {
        plume$syncDisconnectButton();
    }

    @Unique
    private void plume$syncDisconnectButton() {
        Button button = disconnectButton;
        if (button == null) {
            plume$lastExitButton = null;
            plume$disconnectBlocked = false;
            return;
        }

        if (button != plume$lastExitButton) {
            plume$lastExitButton = button;
            plume$disconnectBlocked = false;
            plume$previousExitActive = button.active;
        }

        PvpCooldowns cooldowns = Modules.get(PvpCooldowns.class);
        boolean shouldBlock = cooldowns != null && cooldowns.shouldBlockDisconnect();
        if (shouldBlock) {
            if (!plume$disconnectBlocked) {
                plume$previousExitActive = button.active;
            }
            plume$disconnectBlocked = true;
            button.active = false;
            button.setTooltip(Tooltip.create(cooldowns.getDisconnectBlockTooltip()));
            return;
        }

        if (plume$disconnectBlocked) {
            button.active = plume$previousExitActive;
            button.setTooltip(null);
            plume$disconnectBlocked = false;
        }
    }
}
