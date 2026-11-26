/*
 * This file is part of the Plume Client distribution.
 * Copyright (c) 2026 pivosos2007.
 *
 * Licensed under the GNU General Public License v3.0.
 */

package plume.client.mixins;

import com.mojang.blaze3d.GpuFormat;
import com.mojang.blaze3d.systems.GpuDevice;
import com.mojang.blaze3d.textures.GpuTexture;
import org.spongepowered.asm.mixin.Mixin;
import plume.client.mixininterface.IGpuDevice;
import plume.client.mixininterface.IMsaaDevice;
import plume.client.render.engine.core.PlumeRenderSystem;
import plume.client.render.engine.rhi.scissor.GlobalScissorState;

@Mixin(GpuDevice.class)
public abstract class GpuDeviceMixin implements IGpuDevice, IMsaaDevice {
    @Override
    public void plume$pushScissor(int x, int y, int width, int height) {
        GlobalScissorState.push(x, y, width, height);
    }

    @Override
    public void plume$popScissor() {
        GlobalScissorState.pop();
    }

    @Override
    public GpuTexture plume$createMsaaTexture(String label, int usage, GpuFormat format, int width, int height, int samples) {
        return PlumeRenderSystem.rhi().msaa().createTexture(label, usage, format, width, height, samples);
    }
}
