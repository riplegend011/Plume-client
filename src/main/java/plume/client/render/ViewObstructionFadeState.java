/*
 * This file is part of the Plume Client distribution.
 * Copyright (c) 2026 pivosos2007.
 *
 * Licensed under the GNU General Public License v3.0.
 */

package plume.client.render;

public interface ViewObstructionFadeState {
    boolean plume$isViewObstructionFadeActive();

    float plume$getViewObstructionFadeAlpha();

    void plume$setViewObstructionFadeActive(boolean active);

    void plume$setViewObstructionFadeAlpha(float alpha);

    boolean plume$isSeeInvisibleFadeActive();

    void plume$setSeeInvisibleFadeActive(boolean active);
}
