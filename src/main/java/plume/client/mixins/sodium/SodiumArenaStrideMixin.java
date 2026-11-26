/*
 * This file is part of the Plume Client distribution.
 * Copyright (c) 2026 pivosos2007.
 *
 * Licensed under the GNU General Public License v3.0.
 */

package plume.client.mixins.sodium;

import com.mojang.blaze3d.vertex.VertexFormat;
import net.caffeinemc.mods.sodium.client.render.chunk.vertex.format.ChunkMeshFormats;
import net.caffeinemc.mods.sodium.client.render.chunk.vertex.format.ChunkVertexType;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

/**
 * Sodium 0.9.2+ sizes its shared geometry arenas from the hard-coded
 * {@code ChunkMeshFormats.COMPACT} stride, while Plume's extended terrain format
 * (which carries the surface-flag attribute) is four bytes larger. The arena
 * whitelist then rejects the extended stride with "Unsupported stride: 24" and
 * the world renderer crashes on the first chunk upload.
 * <p>
 * This redirect derives the geometry arena stride from the vertex type that is
 * actually active ({@code ChunkMeshFormats.getCurrent()}), so the arena matches
 * the extended format when Plume's terrain shader graph is enabled and stays at
 * sodium's own size otherwise. ArenaAggregator does not exist in sodium 0.9.1,
 * where this mixin is silently skipped through {@link Pseudo}.
 */
@Pseudo
@Mixin(targets = "net.caffeinemc.mods.sodium.client.gpu.arena.ArenaAggregator", remap = false)
public abstract class SodiumArenaStrideMixin {
    @Redirect(
            method = "<init>",
            at = @At(
                    value = "INVOKE",
                    target = "Lcom/mojang/blaze3d/vertex/VertexFormat;getVertexSize()I"
            ),
            remap = false
    )
    private int plume$arenaStrideForActiveTerrainFormat(VertexFormat format) {
        VertexFormat compact = ChunkMeshFormats.COMPACT.getVertexFormat();
        if (format == compact) {
            ChunkVertexType active = ChunkMeshFormats.getCurrent();
            if (active != null && active.getVertexFormat() != compact) {
                return active.getVertexFormat().getVertexSize();
            }
        }
        return format.getVertexSize();
    }
}
