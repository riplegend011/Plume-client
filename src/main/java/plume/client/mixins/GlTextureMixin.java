/*
 * This file is part of the Plume Client distribution.
 * Copyright (c) 2026 pivosos2007.
 *
 * Licensed under the GNU General Public License v3.0.
 */

package plume.client.mixins;

import com.mojang.blaze3d.opengl.GlTexture;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import plume.client.mixininterface.IMsaaTexture;
import plume.client.render.engine.core.PlumeRenderSystem;

@Mixin(GlTexture.class)
public abstract class GlTextureMixin implements IMsaaTexture {
    @Final
    @Shadow
    protected int id;

    @Unique
    private int plume$samples = 1;

    @Override
    public void plume$setSamples(int samples) {
        plume$samples = samples;
    }

    @Override
    public int plume$getSamples() {
        return plume$samples;
    }

    @Override
    public boolean plume$isMsaa() {
        return plume$samples > 1;
    }

    @Override
    public int plume$getGlId() {
        return id;
    }

    @Inject(method = "destroyImmediately", at = @At("HEAD"))
    private void plume$onFree(CallbackInfo ci) {
        PlumeRenderSystem.rhi().msaa().unregisterTexture(id);
    }
}




