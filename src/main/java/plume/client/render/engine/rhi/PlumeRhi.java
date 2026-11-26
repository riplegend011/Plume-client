/*
 * This file is part of the Plume Client distribution.
 * Copyright (c) 2026 pivosos2007.
 *
 * Licensed under the GNU General Public License v3.0.
 */

package plume.client.render.engine.rhi;

import plume.client.render.engine.rhi.blit.TextureBlitter;
import plume.client.render.engine.rhi.clip.ShapeClipBackend;
import plume.client.render.engine.rhi.fullscreen.FullscreenBackend;
import plume.client.render.engine.rhi.msaa.MsaaControl;
import plume.client.render.engine.rhi.pipeline.RenderPipelineRegistry;
import plume.client.render.engine.rhi.resource.RenderResourceManager;
import plume.client.render.engine.rhi.state.PipelineStateBackend;
import plume.client.render.engine.rhi.upload.DynamicMeshBackend;

public interface PlumeRhi extends AutoCloseable {
    DynamicMeshBackend dynamicMeshes();

    FullscreenBackend fullscreen();

    TextureBlitter textureBlitter();

    MsaaControl msaa();

    ShapeClipBackend shapeClip();

    PipelineStateBackend pipelineState();

    RhiStats stats();

    RenderPipelineRegistry pipelines();

    RenderResourceManager resources();

    void beginFrame(long frameId);

    void endRenderSubmission();

    void framePresented();

    void drawMesh(RhiDrawCommand command);

    void drawFullscreen(FullscreenDrawCommand command);

    @Override
    void close();
}
