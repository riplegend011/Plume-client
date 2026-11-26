/*
 * This file is part of the Plume Client distribution.
 * Copyright (c) 2026 pivosos2007.
 *
 * Licensed under the GNU General Public License v3.0.
 */

package plume.client.events.impl;

import plume.client.events.Event;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public final class PlayerStepEvent extends Event {
    private float height;

    public PlayerStepEvent(float height) {
        this.height = height;
    }

}
