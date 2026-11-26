package plume.client.mixins;

import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import plume.client.render.engine.rhi.backend.vulkan.debug.VulkanCrashDiagnostics;

@Mixin(RenderPass.class)
public abstract class RenderPassWrapperDiagnosticsMixin {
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

    @Unique
    private static String plume$pipelineId(RenderPipeline pipeline) {
        if (pipeline == null) return "<null>";
        try {
            return String.valueOf(pipeline.getLocation());
        } catch (Throwable ignored) {
            return pipeline.toString();
        }
    }

    @Inject(method = "setPipeline", at = @At("HEAD"))
    private void plume$setPipelineHead(RenderPipeline pipeline, CallbackInfo ci) {
        if (!plume$isVulkanBackend()) return;
        VulkanCrashDiagnostics.breadcrumbQuiet("renderpass.wrapper.setpipeline.head", "pipeline", plume$pipelineId(pipeline));
    }

    @Inject(
            method = "setPipeline",
            at = @At(value = "INVOKE", target = "Lcom/mojang/blaze3d/systems/RenderPassBackend;setPipeline(Lcom/mojang/blaze3d/pipeline/RenderPipeline;)V", shift = At.Shift.BEFORE)
    )
    private void plume$backendSetPipelineBefore(RenderPipeline pipeline, CallbackInfo ci) {
        if (!plume$isVulkanBackend()) return;
        VulkanCrashDiagnostics.breadcrumbQuiet("renderpass.wrapper.backend.setpipeline.before", "pipeline", plume$pipelineId(pipeline));
    }

    @Inject(
            method = "setPipeline",
            at = @At(value = "INVOKE", target = "Lcom/mojang/blaze3d/systems/RenderPassBackend;setPipeline(Lcom/mojang/blaze3d/pipeline/RenderPipeline;)V", shift = At.Shift.AFTER)
    )
    private void plume$backendSetPipelineAfter(RenderPipeline pipeline, CallbackInfo ci) {
        if (!plume$isVulkanBackend()) return;
        VulkanCrashDiagnostics.breadcrumbQuiet("renderpass.wrapper.backend.setpipeline.after", "pipeline", plume$pipelineId(pipeline));
    }

    @Inject(method = "close", at = @At("HEAD"))
    private void plume$closeHead(CallbackInfo ci) {
        if (!plume$isVulkanBackend()) return;
        VulkanCrashDiagnostics.breadcrumbQuiet("renderpass.wrapper.close.head");
    }

    @Inject(method = "close", at = @At(value = "INVOKE", target = "Ljava/lang/Runnable;run()V", shift = At.Shift.BEFORE))
    private void plume$closeOnFinishBefore(CallbackInfo ci) {
        if (!plume$isVulkanBackend()) return;
        VulkanCrashDiagnostics.breadcrumbQuiet("renderpass.wrapper.close.onfinish.before");
    }

    @Inject(method = "close", at = @At(value = "INVOKE", target = "Ljava/lang/Runnable;run()V", shift = At.Shift.AFTER))
    private void plume$closeOnFinishAfter(CallbackInfo ci) {
        if (!plume$isVulkanBackend()) return;
        VulkanCrashDiagnostics.breadcrumbQuiet("renderpass.wrapper.close.onfinish.after");
    }

    @Inject(method = "close", at = @At("TAIL"))
    private void plume$closeTail(CallbackInfo ci) {
        if (!plume$isVulkanBackend()) return;
        VulkanCrashDiagnostics.breadcrumbQuiet("renderpass.wrapper.close.tail");
    }
}
