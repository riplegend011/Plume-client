/*
 * This file is part of the Plume Client distribution.
 * Copyright (c) 2026 pivosos2007.
 *
 * Licensed under the GNU General Public License v3.0.
 */

package plume.client.mixins;

import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderPassDescriptor;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.GpuTextureView;
import org.jetbrains.annotations.Nullable;
import org.joml.Vector4fc;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import plume.client.render.engine.core.PlumeRenderSystem;
import plume.client.render.engine.rhi.scissor.GlobalScissorState;
import plume.client.util.logging.DebugLog;

import java.util.List;
import java.util.Optional;
import java.util.OptionalDouble;
import java.util.function.Supplier;

@Mixin(CommandEncoder.class)
public abstract class CommandEncoderMixin {
    @Unique
    private static String plume$label(Supplier<String> label) {
        try {
            return label != null ? label.get() : "<null-label>";
        } catch (Throwable t) {
            return "<label-threw-" + t.getClass().getSimpleName() + ">";
        }
    }

    @Unique
    private static @Nullable GpuTextureView plume$firstColorView(
            List<RenderPassDescriptor.Attachment<Optional<Vector4fc>>> colorAttachments
    ) {
        if (colorAttachments == null) {
            return null;
        }
        for (RenderPassDescriptor.Attachment<Optional<Vector4fc>> attachment : colorAttachments) {
            if (attachment != null) {
                return attachment.textureView();
            }
        }
        return null;
    }

    @Unique
    private static @Nullable GpuTextureView plume$depthView(
            @Nullable RenderPassDescriptor.Attachment<OptionalDouble> depthAttachment
    ) {
        return depthAttachment == null ? null : depthAttachment.textureView();
    }


    @Unique
    private static boolean plume$isVulkanBackend() {
        try {
            if (RenderSystem.getDevice() == null || RenderSystem.getDevice().getDeviceInfo() == null) return false;
            String backendName = RenderSystem.getDevice().getDeviceInfo().backendName();
            return backendName != null && backendName.toLowerCase(java.util.Locale.ROOT).contains("vulkan");
        } catch (Throwable ignored) {
            return false;
        }
    }

    @Inject(method = "createRenderPass(Lcom/mojang/blaze3d/systems/RenderPassDescriptor;)Lcom/mojang/blaze3d/systems/RenderPass;", at = @At("RETURN"))
    private void plume$onCreateRenderPass(
            RenderPassDescriptor descriptor,
            CallbackInfoReturnable<RenderPass> cir
    ) {
        RenderPass pass = cir.getReturnValue();
        if (pass == null || descriptor == null) {
            return;
        }
        try {
            GlobalScissorState.applyTo(pass, descriptor.renderArea);
        } catch (Throwable t) {
            DebugLog.error("[Scissor] render pass scissor hook failed for %s", t, plume$label(descriptor.label()));
        }

        try {
            PlumeRenderSystem.rhi().shapeClip().beginRenderPass(
                    plume$label(descriptor.label()),
                    plume$firstColorView(descriptor.colorAttachments()),
                    plume$depthView(descriptor.depthAttachment())
            );
        } catch (Throwable t) {
            DebugLog.error("[ShapeClip] beginRenderPass hook failed for %s", t, plume$label(descriptor.label()));
        }
    }

    @Inject(method = "submitRenderPass", at = @At("HEAD"))
    private void plume$resetRhiRenderPassState(CallbackInfo ci) {
        if (plume$isVulkanBackend()) {
            return;
        }
        try {
            PlumeRenderSystem.rhi().pipelineState().resetRenderPassState();
        } catch (Throwable t) {
            DebugLog.error("[ShapeClip/GL] render pass reset hook failed", t);
        }
    }
}
