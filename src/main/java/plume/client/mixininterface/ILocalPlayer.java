/*
 * This file is part of the Plume Client distribution.
 * Copyright (c) 2026 pivosos2007.
 *
 * Licensed under the GNU General Public License v3.0.
 */

package plume.client.mixininterface;

public interface ILocalPlayer {
    float plume$getLastYaw();

    float plume$getLastPitch();

    void plume$setLastYaw(float yaw);

    void plume$setLastPitch(float pitch);
}
