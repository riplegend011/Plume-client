/*
 * This file is part of the Plume Client distribution.
 * Copyright (c) 2026 pivosos2007.
 *
 * Licensed under the GNU General Public License v3.0.
 */

package plume.client.events.impl;

import lombok.Getter;
import net.minecraft.core.BlockPos;
import plume.client.events.Event;

@Getter
public class EventBreakBlock extends Event {
    private final BlockPos pos;

    public EventBreakBlock(BlockPos pos) {
        this.pos = pos;
    }

}
