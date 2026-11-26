/*
 * This file is part of the Plume Client distribution.
 * Copyright (c) 2026 pivosos2007.
 *
 * Licensed under the GNU General Public License v3.0.
 */

package plume.client.features.gui.hud.nondraggable;

import plume.client.features.gui.hud.HudElementAutoLoader;

public enum StaticHudElementBootstrap {
    ;

    private static boolean initialized = false;

    public static void init() {
        if (initialized) return;
        initialized = true;

        HudElementAutoLoader.loadStatic("plume.client.features.gui.hud.nondraggable.impl");
    }
}
