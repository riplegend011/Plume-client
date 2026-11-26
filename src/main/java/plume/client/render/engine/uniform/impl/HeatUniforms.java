/*
 * This file is part of the Plume Client distribution.
 * Copyright (c) 2026 pivosos2007.
 *
 * Licensed under the GNU General Public License v3.0.
 */

package plume.client.render.engine.uniform.impl;

import plume.client.render.engine.core.PlumeRenderSystem;

import com.mojang.blaze3d.buffers.GpuBufferSlice;
import com.mojang.blaze3d.buffers.Std140Builder;
import com.mojang.blaze3d.buffers.Std140SizeCalculator;
import plume.client.render.engine.rhi.uniform.PlumeUniformAllocator;

public enum HeatUniforms {
    ;
    public static final int SIZE = new Std140SizeCalculator()
            .putFloat()
            .putFloat()
            .putFloat()
            .putFloat()
            .putFloat()
            .putFloat()
            .putFloat()
            .putFloat()
            .get();

    private static final Data DATA = new Data();
    private static final String UNIFORM_NAME = "Plume - HeatFX UBO";
    private static final int EXPECTED_WRITES_PER_FRAME = 16;

    public static void update(float intensity, float distortion, float scale, float speed,
                              float vignetteStrength, float vignetteRadius, float vignetteSoftness, float time) {
        DATA.intensity = intensity;
        DATA.distortion = distortion;
        DATA.scale = scale;
        DATA.speed = speed;
        DATA.vignetteStrength = vignetteStrength;
        DATA.vignetteRadius = vignetteRadius;
        DATA.vignetteSoftness = vignetteSoftness;
        DATA.time = time;
        PlumeRenderSystem.uniforms().write(UNIFORM_NAME, SIZE, EXPECTED_WRITES_PER_FRAME, DATA);
    }

    public static GpuBufferSlice get() {
        return PlumeRenderSystem.uniforms().current(UNIFORM_NAME);
    }

    private static final class Data implements PlumeUniformAllocator.UniformWriter {
        private float intensity;
        private float distortion;
        private float scale;
        private float speed;
        private float vignetteStrength;
        private float vignetteRadius;
        private float vignetteSoftness;
        private float time;

        @Override
        public void write(java.nio.ByteBuffer buffer) {
            Std140Builder.intoBuffer(buffer)
                    .putFloat(intensity)
                    .putFloat(distortion)
                    .putFloat(scale)
                    .putFloat(speed)
                    .putFloat(vignetteStrength)
                    .putFloat(vignetteRadius)
                    .putFloat(vignetteSoftness)
                    .putFloat(time);
        }

        @Override
        public boolean equals(Object o) {
            return false;
        }
    }

}
