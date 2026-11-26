/*
 * This file is part of the Plume Client distribution.
 * Copyright (c) 2026 pivosos2007.
 *
 * Licensed under the GNU General Public License v3.0.
 */

package plume.client.mixins;

import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import plume.client.render.ViewObstructionFadeState;

@Mixin(LivingEntityRenderState.class)
public abstract class LivingEntityRenderStateMixin implements ViewObstructionFadeState {
    @Unique
    private boolean plume$viewObstructionFadeActive;

    @Unique
    private float plume$viewObstructionFadeAlpha = 1.0f;

    @Unique
    private boolean plume$seeInvisibleFadeActive;

    @Override
    public boolean plume$isViewObstructionFadeActive() {
        return plume$viewObstructionFadeActive;
    }

    @Override
    public float plume$getViewObstructionFadeAlpha() {
        return plume$viewObstructionFadeAlpha;
    }

    @Override
    public void plume$setViewObstructionFadeActive(boolean active) {
        this.plume$viewObstructionFadeActive = active;
    }

    @Override
    public void plume$setViewObstructionFadeAlpha(float alpha) {
        this.plume$viewObstructionFadeAlpha = alpha;
    }

    @Override
    public boolean plume$isSeeInvisibleFadeActive() {
        return plume$seeInvisibleFadeActive;
    }

    @Override
    public void plume$setSeeInvisibleFadeActive(boolean active) {
        this.plume$seeInvisibleFadeActive = active;
    }
}
