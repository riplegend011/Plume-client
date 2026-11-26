/*
 * This file is part of the Plume Client distribution.
 * Copyright (c) 2026 pivosos2007.
 *
 * Licensed under the GNU General Public License v3.0.
 */

package plume.client.mixins.iris;

import net.minecraft.client.DeltaTracker;
import net.minecraft.client.renderer.GameRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import plume.client.render.iris.IrisPlumeFrameHooks;
import plume.client.render.iris.IrisSecondHandScene;

@Mixin(value = GameRenderer.class, priority = 900)
public abstract class IrisGameRendererInteropMixin {
    @Inject(
            method = "renderLevel",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/client/renderer/GameRenderer;renderItemInHand(Lnet/minecraft/client/renderer/state/level/CameraRenderState;FLorg/joml/Matrix4fc;)V",
                    shift = At.Shift.BEFORE
            )
    )
    private void plume$renderIrisHandInSecondScene(DeltaTracker tickCounter, CallbackInfo ci) {
        IrisSecondHandScene.finalizeWorld();
        IrisPlumeFrameHooks.renderAfterIrisFinalization();
    }

}
