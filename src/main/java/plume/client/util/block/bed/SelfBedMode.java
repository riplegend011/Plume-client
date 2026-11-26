/*
 * This file is part of the Plume Client distribution.
 * Copyright (c) 2026 pivosos2007.
 *
 * Licensed under the GNU General Public License v3.0.
 */

package plume.client.util.block.bed;

import plume.client.config.values.EnumValue;

public enum SelfBedMode implements EnumValue.IdProvider {
    NONE("none"),
    COLOR("color"),
    SPAWN_LOCATION("spawn_location"),
    MANUAL("manual");

    private final String id;

    SelfBedMode(String id) {
        this.id = id;
    }

    @Override
    public String id() {
        return id;
    }
}