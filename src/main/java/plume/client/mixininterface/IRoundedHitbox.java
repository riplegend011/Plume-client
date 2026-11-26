/*
 * This file is part of the Plume Client distribution.
 * Copyright (c) 2026 pivosos2007.
 *
 * Licensed under the GNU General Public License v3.0.
 */

package plume.client.mixininterface;

public interface IRoundedHitbox {
    void plume$setRoundedHitbox(float radius);

    void plume$clearRoundedHitbox();

    float plume$getRoundedHitbox();

    boolean plume$useRoundedHitbox();
}
