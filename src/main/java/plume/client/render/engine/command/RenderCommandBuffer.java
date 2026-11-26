/*
 * This file is part of the Plume Client distribution.
 * Copyright (c) 2026 pivosos2007.
 *
 * Licensed under the GNU General Public License v3.0.
 */

package plume.client.render.engine.command;

import plume.client.render.engine.core.RenderFrameContext;

public interface RenderCommandBuffer {
    void clear();

    int size();

    void submit(RenderFrameContext context);
}
