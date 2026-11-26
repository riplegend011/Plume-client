/*
 * This file is part of the Plume Client distribution.
 * Copyright (c) 2026 pivosos2007.
 *
 * Licensed under the GNU General Public License v3.0.
 */

package plume.client.render.engine.rhi.pipeline;

public enum FogPolicy {
    NONE,
    VANILLA,
    PLUME,
    SHADERPACK;

    public boolean requiresWorldFogUniform() {
        return this == VANILLA || this == PLUME || this == SHADERPACK;
    }
}
