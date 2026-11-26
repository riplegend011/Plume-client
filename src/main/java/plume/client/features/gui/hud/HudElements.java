/*
 * This file is part of the Plume Client distribution.
 * Copyright (c) 2026 pivosos2007.
 *
 * Licensed under the GNU General Public License v3.0.
 */

package plume.client.features.gui.hud;

/**
 * HUD widget bootstrapper.
 */
public enum HudElements {
    ;

    private static boolean initialized = false;

    public static void init() {
        if (initialized) return;
        initialized = true;

        HudGlobalConfig.get();

        HudElementAutoLoader.loadDraggable("plume.client.features.gui.hud.draggable.impl");
    }
}
