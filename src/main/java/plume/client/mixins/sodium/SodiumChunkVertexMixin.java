/*
 * This file is part of the Plume Client distribution.
 * Copyright (c) 2026 pivosos2007.
 *
 * Licensed under the GNU General Public License v3.0.
 */

package plume.client.mixins.sodium;

import net.caffeinemc.mods.sodium.client.render.chunk.vertex.format.ChunkVertexEncoder;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import plume.client.render.sodium.terrain.PlumeChunkVertexExtension;

@Mixin(ChunkVertexEncoder.Vertex.class)
public abstract class SodiumChunkVertexMixin implements PlumeChunkVertexExtension {
    @Unique
    private int plume$surfaceFlags;

    @Inject(method = "copyVertexTo", at = @At("HEAD"))
    private static void plume$copyVertexData(ChunkVertexEncoder.Vertex from, ChunkVertexEncoder.Vertex to, CallbackInfo ci) {
        ((PlumeChunkVertexExtension) from).plume$copyData((PlumeChunkVertexExtension) to);
    }

    @Override
    public void plume$setSurfaceFlags(int surfaceFlags) {
        this.plume$surfaceFlags = surfaceFlags;
    }

    @Override
    public int plume$getSurfaceFlags() {
        return this.plume$surfaceFlags;
    }

    @Override
    public void plume$copyData(PlumeChunkVertexExtension dest) {
        dest.plume$setSurfaceFlags(this.plume$surfaceFlags);
    }
}
