/*
 * This file is part of the Plume Client distribution.
 * Copyright (c) 2026 pivosos2007.
 *
 * Licensed under the GNU General Public License v3.0.
 */

package plume.client.render.engine.framegraph;

import plume.client.render.engine.core.PlumeRenderSystem;
import plume.client.render.engine.core.RenderFrameContext;
import plume.client.render.engine.core.RenderPhase;
import plume.client.render.engine.core.RenderPhaseScope;

import java.util.function.Consumer;


public final class PlumeFrameGraph {
    private final PassScheduler scheduler = new PassScheduler();

    public void add(RenderPhase phase, Consumer<RenderFrameContext> handler) {
        add(phase, phase == null ? "unnamed" : phase.name().toLowerCase(), handler);
    }

    public void add(RenderPhase phase, String label, Consumer<RenderFrameContext> handler) {
        if (handler == null) return;
        scheduler.add(new RenderPassNode(phase, label, handler));
    }

    public void execute(RenderPhase phase, RenderFrameContext baseContext) {
        String label = "framegraph:" + (phase == null ? "none" : phase.name().toLowerCase());
        try (RenderPhaseScope ignored = PlumeRenderSystem.phase(phase, label)) {
            RenderFrameContext ctx = PlumeRenderSystem.currentContext();
            if (ctx == null && baseContext != null) ctx = baseContext.withPhase(phase);
            if (ctx == null) return;
            for (RenderPassNode node : scheduler.nodes(phase)) {
                try (RenderPhaseScope nodeScope = PlumeRenderSystem.phase(phase, "pass:" + node.label())) {
                    node.execute(PlumeRenderSystem.currentContext());
                }
            }
        }
    }

    public void clear() {
        scheduler.clear();
    }
}
