/*
 * This file is part of the Plume Client distribution.
 * Copyright (c) 2026 pivosos2007.
 *
 * Licensed under the GNU General Public License v3.0.
 */

package plume.client.mixins.accessors;

import com.mojang.blaze3d.textures.GpuSampler;
import net.minecraft.client.renderer.*;
import net.minecraft.client.renderer.feature.FeatureRenderDispatcher;
import net.minecraft.client.renderer.state.level.LevelRenderState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(LevelRenderer.class)
public interface LevelRendererAccessor {

    @Accessor("levelRenderState")
    LevelRenderState plume$getWorldRenderState();

    @Accessor("skyRenderer")
    SkyRenderer plume$getSkyRendering();

    @Accessor("submitNodeStorage")
    SubmitNodeStorage plume$getEntityRenderCommandQueue();

    @Accessor("featureRenderDispatcher")
    FeatureRenderDispatcher plume$getEntityRenderDispatcher();

    @Accessor("renderBuffers")
    RenderBuffers plume$getRenderBuffers();

    @Accessor("renderBuffers")
    void plume$setRenderBuffers(RenderBuffers renderBuffers);

    @Accessor("chunkLayerSampler")
    GpuSampler plume$getTerrainSampler();

    @Accessor("chunkLayerSampler")
    void plume$setTerrainSampler(GpuSampler terrainSampler);

    @Invoker("submitEntities")
    void plume$invokeSubmitEntities(com.mojang.blaze3d.vertex.PoseStack poseStack,
                                        LevelRenderState levelRenderState,
                                        SubmitNodeCollector collector);

}
