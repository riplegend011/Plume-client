/*
 * This file is part of the Plume Client distribution.
 * Copyright (c) 2026 pivosos2007.
 *
 * Licensed under the GNU General Public License v3.0.
 */

package plume.client.render.engine.renderer.ui;

import plume.client.render.engine.core.RenderFrameContext;
import plume.client.render.engine.rhi.PlumeRhi;

/**
 * Executes compiled UI passes. Renderer2D ordered batches remain the production executor;
 * the normalized command stream is the source that future specialized passes lower from.
 */
public final class UiPassExecutor {
    private UiBatchPlan lastPlan = UiBatchPlan.EMPTY;

    public void execute(UiBatchPlan plan, RenderFrameContext context, PlumeRhi rhi) {
        lastPlan = plan != null ? plan : UiBatchPlan.EMPTY;
    }

    public UiBatchPlan lastPlan() {
        return lastPlan;
    }
}
