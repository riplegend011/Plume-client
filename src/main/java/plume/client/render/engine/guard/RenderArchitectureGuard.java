/*
 * This file is part of the Plume Client distribution.
 * Copyright (c) 2026 pivosos2007.
 *
 * Licensed under the GNU General Public License v3.0.
 */

package plume.client.render.engine.guard;

import plume.client.render.engine.core.PlumeRenderSystem;

/**
 * Final architecture lock for the Plume RHI migration.
 * <p>
 * This class is intentionally small and dependency-light: it is used from low-level legacy facades to make sure old
 * render paths cannot silently become production paths again. A path can only be enabled through an explicit system
 * property, and every use is counted in RHI stats.
 */
public enum RenderArchitectureGuard {
    ;
    public static final boolean DEBUG = Boolean.getBoolean("plume.render.debug");
    public static final boolean STRICT = !Boolean.getBoolean("plume.render.allowLegacyPaths");
    public static final boolean ALLOW_LEGACY_MESH_RENDERER = Boolean.getBoolean("plume.render.allowLegacyMeshRenderer");
    public static final boolean ALLOW_LEGACY_FULLSCREEN_MESH = Boolean.getBoolean("plume.render.allowLegacyFullscreenMesh");
    public static final boolean ALLOW_IMMEDIATE_UPLOAD = Boolean.getBoolean("plume.rhi.allowImmediateFallback")
            || Boolean.getBoolean("plume.render.allowImmediateUpload");

    public static void requireAllowed(LegacyRenderPath path, String owner) {
        boolean allowed = switch (path) {
            case IMMEDIATE_MESH_UPLOAD -> ALLOW_IMMEDIATE_UPLOAD;
            case LEGACY_FULLSCREEN_MESH -> ALLOW_LEGACY_FULLSCREEN_MESH;
            case LEGACY_MESH_RENDERER -> ALLOW_LEGACY_MESH_RENDERER;
            default -> !STRICT;
        };

        record(path);
        if (allowed) return;

        throw new IllegalStateException("Legacy render path is locked: " + path.description()
                + " owner=" + owner
                + ". Use PlumeRHI/SodiumGlBackend path instead. "
                + "Temporary override: -D" + overrideProperty(path) + "=true");
    }

    public static void record(LegacyRenderPath path) {
        try {
            PlumeRenderSystem.rhi().stats().legacyPath(path);
        } catch (Throwable ignored) {
            // Guard must be safe during bootstrap/static initialization.
        }
    }

    private static String overrideProperty(LegacyRenderPath path) {
        return switch (path) {
            case IMMEDIATE_MESH_UPLOAD -> "plume.rhi.allowImmediateFallback";
            case LEGACY_FULLSCREEN_MESH -> "plume.render.allowLegacyFullscreenMesh";
            case LEGACY_MESH_RENDERER -> "plume.render.allowLegacyMeshRenderer";
            default -> "plume.render.allowLegacyPaths";
        };
    }
}
