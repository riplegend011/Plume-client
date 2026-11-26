/*
 * This file is part of the Plume Client distribution.
 * Copyright (c) 2026 pivosos2007.
 *
 * Licensed under the GNU General Public License v3.0.
 */

package plume.client.render.engine.renderer.ui.runtime.core;

@FunctionalInterface
public interface UiComponentFactory {
    UiNodeSpec create(UiProps props);
}
