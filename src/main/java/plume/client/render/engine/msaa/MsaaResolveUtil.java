/*
 * This file is part of the Plume Client distribution.
 * Copyright (c) 2026 pivosos2007.
 *
 * Licensed under the GNU General Public License v3.0.
 */

package plume.client.render.engine.msaa;

import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.blaze3d.systems.RenderSystem;
import plume.client.render.engine.core.PlumeRenderSystem;

@Deprecated
public enum MsaaResolveUtil {
    ;

    public static boolean resolve(RenderTarget src, RenderTarget dst, boolean color, boolean depth) {
        RenderSystem.assertOnRenderThread();
        return PlumeRenderSystem.rhi().msaa().resolve(src, dst, color, depth);
    }
}
