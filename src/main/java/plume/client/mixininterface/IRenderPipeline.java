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

package plume.client.mixininterface;

import plume.client.render.engine.rhi.clip.ShapeClipRenderPassContract;

public interface IRenderPipeline {
    void plume$setLineSmooth(boolean lineSmooth);

    boolean plume$getLineSmooth();

    void plume$setShapeClipContract(ShapeClipRenderPassContract contract);

    ShapeClipRenderPassContract plume$getShapeClipContract();
}
