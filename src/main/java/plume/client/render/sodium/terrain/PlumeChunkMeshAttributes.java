/*
 * This file is part of the Plume Client distribution.
 * Copyright (c) 2026 pivosos2007.
 *
 * Licensed under the GNU General Public License v3.0.
 */

package plume.client.render.sodium.terrain;

/**
 * Sodium 26.2 uses Mojang VertexFormat/GpuFormat attributes instead of the old
 * net.caffeinemc.mods.sodium.client.gl.attribute layer. Keep the Plume
 * terrain attribute name centralized because Vulkan reflection matches shader
 * inputs by attribute name.
 */
public enum PlumeChunkMeshAttributes {
    ;
    public static final String SURFACE_FLAGS = "a_PlumeSurfaceFlags";

}
