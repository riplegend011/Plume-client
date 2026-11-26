package plume.client.mixins;

import net.minecraft.util.profiling.InactiveProfiler;
import net.minecraft.util.profiling.Profiler;
import net.minecraft.util.profiling.ProfilerFiller;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import plume.client.render.engine.profiler.DevTracyProfiler;

@Mixin(Profiler.class)
public abstract class ProfilersMixin {

    @Inject(method = "getDefaultFiller", at = @At("HEAD"), cancellable = true)
    private static void plume$limitVanillaTracyToRenderThread(CallbackInfoReturnable<ProfilerFiller> cir) {
        if (!DevTracyProfiler.isEnabled()) {
            return;
        }
        if (DevTracyProfiler.shouldTraceCurrentThread()) {
            return;
        }
        cir.setReturnValue(InactiveProfiler.INSTANCE);
    }
}
