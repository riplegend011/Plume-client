/*
 * This file is part of the Plume Client distribution.
 * Plume modifications copyright (c) 2026 pivosos2007.
 *
 * Portions of this file are based on, adapted from, or implemented
 * with reference to Meteor Client
 * (https://github.com/MeteorDevelopment/meteor-client).
 * Copyright (c) Meteor Development.
 *
 * Licensed under the GNU General Public License v3.0.
 * See THIRD_PARTY_NOTICES.md for details.
 */

package plume.client.events.impl;

import lombok.Getter;
import lombok.Setter;
import net.minecraft.world.entity.MoverType;
import net.minecraft.world.phys.Vec3;
import plume.client.events.Event;

@Getter
public class PlayerMoveEvent extends Event {
    private final MoverType type;
    @Setter
    private Vec3 movement;

    public PlayerMoveEvent(MoverType type, Vec3 movement) {
        this.type = type;
        this.movement = movement;
    }

}
