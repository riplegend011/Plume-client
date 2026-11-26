/*
 * This file is part of the Plume Client distribution.
 * Copyright (c) 2026 pivosos2007.
 *
 * Licensed under the GNU General Public License v3.0.
 */

package plume.client.render.engine;

import plume.client.render.engine.guard.RenderBoundaryAudit;
import plume.client.render.engine.renderer.Renderer2D;
import plume.client.render.engine.svg.SvgRegistry;
import plume.client.render.engine.visuals.PlumeVisuals;
import plume.client.render.iris.IrisRuntime;

public enum PlumeRenderEngineBootstrap {
    ;

    public static void init() {
        RenderBoundaryAudit.runOnce();
        // RHI backend selection must be lazy: onInitializeClient can run before RenderSystem has
        // created the final GpuDevice, which would permanently select the wrong backend on Vulkan.
        Renderer2D.init();
        IrisRuntime.registerPlumePipelines();
        SvgRegistry.init();
        PlumeVisuals.init();
    }

}
