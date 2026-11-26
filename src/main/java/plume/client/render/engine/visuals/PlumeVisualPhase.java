/*
 * This file is part of the Plume Client distribution.
 * Copyright (c) 2026 pivosos2007.
 *
 * Licensed under the GNU General Public License v3.0.
 */

package plume.client.render.engine.visuals;

/**
 * Render graph ordering for the custom world visual stack.
 */
public enum PlumeVisualPhase {
    PREPARE,
    SHADOWS,
    VOLUMETRICS,
    REFLECTIONS,
    COMPOSITE
}
