/*
 * This file is part of the Plume Client distribution.
 * Copyright (c) 2026 pivosos2007.
 *
 * Licensed under the GNU General Public License v3.0.
 */

package plume.client.mixins;

import com.mojang.blaze3d.systems.GpuSurface;
import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.textures.GpuTextureView;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import plume.client.render.engine.core.PlumeRenderSystem;
import plume.client.render.engine.profiler.TracyGpuProfiler;
import plume.client.render.engine.profiler.TracyProfiler;
import plume.client.render.engine.renderer.Renderer2D;
import plume.client.util.FastFps;

@Mixin(GpuSurface.class)
public abstract class GpuSurfaceMixin {
    /**
     * This is the last safe point before Minecraft copies the main render target into the
     * window surface. Plume queued text/UI/RHI submission must be flushed here, not in
     * present(), otherwise those draws happen after the surface blit and are not visible in
     * the frame that produced them.
     */
    @Inject(method = "blitFromTexture", at = @At("HEAD"))
    private void plume$beforeSurfaceBlit(CommandEncoder encoder, GpuTextureView textureView, CallbackInfo info) {
        PlumeRenderSystem.endRenderSubmission();
    }

    @Inject(method = "present", at = @At("HEAD"))
    private void plume$onPresentHead(CallbackInfo info) {
        FastFps.onFrame();
    }

    @Inject(method = "present", at = @At("TAIL"))
    private void plume$onPresentTail(CallbackInfo info) {
        PlumeRenderSystem.onFramePresented();
        if (TracyGpuProfiler.isEnabled()) {
            TracyGpuProfiler.onFrameEnd();
        }
        if (TracyProfiler.isEnabled()) {
            Renderer2D.BatchStats stats = Renderer2D.getBatchStats();
            TracyProfiler.plotUiBatch(stats.getFrameDraws(), stats.getFrameVertices());
        }
        Renderer2D.getBatchStats().onFrameStart();
        Renderer2D.invalidateWorldGlassSource();
    }
}
