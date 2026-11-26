/*
 * This file is part of the Plume Client distribution.
 * Copyright (c) 2026 pivosos2007.
 *
 * Licensed under the GNU General Public License v3.0.
 */

package plume.client.render.engine.postprocess.graph;

import plume.client.render.engine.core.RenderFrameContext;
import plume.client.render.engine.postprocess.PostProcessPass;
import plume.client.render.engine.rhi.PlumeRhi;

import java.util.Set;

public interface PostProcessGraphPass {
    String id();

    default String getId() {
        return id();
    }

    int priority();

    PostProcessPass.Phase phase();

    Set<PostProcessResource> reads();

    Set<PostProcessResource> writes();

    PostProcessResolution resolution();

    boolean enabled(RenderFrameContext context);

    /**
     * Returns true when the pass wrote its destination and the graph should advance ping-pong state.
     */
    boolean execute(RenderFrameContext context, PlumeRhi rhi, PostProcessGraphResources resources);
}
