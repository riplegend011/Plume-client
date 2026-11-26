/*
 * This file is part of the Plume Client distribution.
 * Copyright (c) 2026 pivosos2007.
 *
 * Licensed under the GNU General Public License v3.0.
 */

package plume.client.render.engine.command;

import plume.client.render.engine.core.PlumeRenderSystem;
import plume.client.render.engine.core.RenderFrameContext;
import plume.client.render.engine.rhi.RhiDrawCommand;

import java.util.ArrayList;
import java.util.List;

public final class WorldCommandBuffer implements RenderCommandBuffer {
    private final List<RhiDrawCommand> commands = new ArrayList<>();

    public void add(RhiDrawCommand command) {
        if (command != null) commands.add(command);
    }

    @Override
    public void clear() {
        commands.clear();
    }

    @Override
    public int size() {
        return commands.size();
    }

    @Override
    public void submit(RenderFrameContext context) {
        for (RhiDrawCommand command : commands) {
            PlumeRenderSystem.rhi().drawMesh(command);
        }
        clear();
    }
}
