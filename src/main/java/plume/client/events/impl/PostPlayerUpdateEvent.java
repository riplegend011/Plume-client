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
public class PostPlayerUpdateEvent extends Event {
    private int iterations;

}
