/*
 * This file is part of the Plume Client distribution.
 * Plume modifications copyright (c) 2026 pivosos2007.
 *
 * Portions of this file are based on, adapted from, or implemented
 * with reference to Meteor Client
 * (https://github.com/MeteorDevelopment/meteor-client).
 * Copyright (c) Meteor Development.
 *
 * Licensed under the GNU General Public License v3.0.
 * See THIRD_PARTY_NOTICES.md for details.
 */

package plume.client.mixins;

import com.mojang.blaze3d.pipeline.RenderPipeline;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import plume.client.mixininterface.IRenderPipeline;
import plume.client.render.engine.rhi.clip.ShapeClipRenderPassContract;

@Mixin(RenderPipeline.class)
public abstract class RenderPipelineMixin implements IRenderPipeline {
    @Unique
    private boolean plume$lineSmooth;

    @Unique
    private ShapeClipRenderPassContract plume$shapeClipContract = ShapeClipRenderPassContract.NONE;

    @Override
    public void plume$setLineSmooth(boolean lineSmooth) {
        this.plume$lineSmooth = lineSmooth;
    }

    @Override
    public boolean plume$getLineSmooth() {
        return plume$lineSmooth;
    }

    @Override
    public void plume$setShapeClipContract(ShapeClipRenderPassContract contract) {
        this.plume$shapeClipContract = contract == null ? ShapeClipRenderPassContract.NONE : contract;
    }

    @Override
    public ShapeClipRenderPassContract plume$getShapeClipContract() {
        return plume$shapeClipContract;
    }
}
