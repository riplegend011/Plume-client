/*
 * This file is part of the Plume Client distribution.
 * Copyright (c) 2026 pivosos2007.
 *
 * Licensed under the GNU General Public License v3.0.
 */

package plume.client.api.v0.render;

import com.mojang.blaze3d.PrimitiveTopology;
import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.shaders.UniformType;
import com.mojang.blaze3d.vertex.VertexFormat;
import plume.client.render.engine.pipeline.PlumeRenderPipelines;
import plume.client.render.engine.pipeline.DepthTestFunction;
import plume.client.render.engine.pipeline.ExtendedRenderPipelineBuilder;
import plume.client.render.engine.rhi.clip.ShapeClipRenderPassContract;
import net.minecraft.resources.Identifier;

@SuppressWarnings("unused")
public final class PlumeRenderPipelineBuilder {
    private final ExtendedRenderPipelineBuilder delegate;

    private PlumeRenderPipelineBuilder(RenderPipeline.Snippet... snippets) {
        this.delegate = new ExtendedRenderPipelineBuilder(snippets);
    }

    public static PlumeRenderPipelineBuilder create(RenderPipeline.Snippet... snippets) {
        return new PlumeRenderPipelineBuilder(snippets);
    }

    public static RenderPipeline.Snippet meshUniforms() {
        return PlumeRenderPipelines.meshUniforms();
    }

    public PlumeRenderPipelineBuilder location(Identifier id) {
        delegate.withLocation(id);
        return this;
    }

    public PlumeRenderPipelineBuilder vertexFormat(VertexFormat format, PrimitiveTopology mode) {
        delegate.withVertexFormat(format, mode);
        return this;
    }

    public PlumeRenderPipelineBuilder vertexShader(Identifier id) {
        delegate.withVertexShader(id);
        return this;
    }

    public PlumeRenderPipelineBuilder fragmentShader(Identifier id) {
        delegate.withFragmentShader(id);
        return this;
    }

    public PlumeRenderPipelineBuilder depthTest(DepthTestFunction function) {
        delegate.withDepthTestFunction(function);
        return this;
    }

    public PlumeRenderPipelineBuilder depthWrite(boolean write) {
        delegate.withDepthWrite(write);
        return this;
    }

    public PlumeRenderPipelineBuilder blend(BlendFunction blend) {
        delegate.withBlend(blend);
        return this;
    }

    public PlumeRenderPipelineBuilder cull(boolean cull) {
        delegate.withCull(cull);
        return this;
    }

    public PlumeRenderPipelineBuilder sampler(String name) {
        delegate.withSampler(name);
        return this;
    }

    public PlumeRenderPipelineBuilder uniform(String name, UniformType type) {
        delegate.withUniform(name, type);
        return this;
    }

    public PlumeRenderPipelineBuilder lineSmooth() {
        delegate.withLineSmooth();
        return this;
    }

    public PlumeRenderPipelineBuilder shapeClipSupport() {
        delegate.withShapeClipSupport();
        return this;
    }

    public PlumeRenderPipelineBuilder shapeClipContract(ShapeClipRenderPassContract contract) {
        delegate.withShapeClipContract(contract);
        return this;
    }

    public RenderPipeline build() {
        return delegate.build();
    }

    public RenderPipeline buildAndRegister() {
        return PlumeRenderPipelines.registerAddonPipeline(build());
    }
}
