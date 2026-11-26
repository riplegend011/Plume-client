/*
 * This file is part of the Plume Client distribution.
 * Copyright (c) 2026 pivosos2007.
 *
 * Licensed under the GNU General Public License v3.0.
 */

package plume.client.util.resources;

import plume.client.features.module.Modules;
import plume.client.features.gui.clickgui.settings.I18nDuplicateScanner;
import plume.client.features.gui.clickgui.settings.I18nPreflightManager;
import net.minecraft.server.packs.resources.ResourceManager;
import plume.client.features.module.modules.visuals.NameTags;
import plume.client.render.engine.TextureStorage;
import plume.client.render.engine.pipeline.PlumeRenderPipelines;
import plume.client.render.engine.prewarm.RenderPrewarmManager;
import plume.client.render.engine.svg.SvgRegistry;
import plume.client.render.engine.text.Fonts;
import plume.client.render.engine.visuals.PlumeVisuals;
import plume.client.render.iris.IrisRuntime;
import plume.client.util.logging.DebugLog;
import plume.client.util.media.MediaSessionService;
import plume.client.util.wav.CustomSoundEngine;

public enum ResourceReloadHooks {
    ;

    public static void onReload(ResourceManager manager) {
        if (manager == null) return;

        try {
            // Refresh resource-backed systems
            Fonts.refresh();
            TextureStorage.preload();
            SvgRegistry.reload(manager);
            CustomSoundEngine.get().reset();
            I18nDuplicateScanner.scan(manager, "resource reload");
            I18nPreflightManager.preflight("resource reload");

            // Clear cached font renderers that keep old textures
            NameTags tags = Modules.get(NameTags.class);
            if (tags != null) {
                tags.onResourceReload();
            }

            // Reset dynamic media textures (e.g. artwork) so they re-register.
            MediaSessionService.get().onResourceReload();
            PlumeVisuals.onResourceReload(manager);

            try {
                IrisRuntime.registerPlumePipelines();
                PlumeRenderPipelines.precompile(manager);
                RenderPrewarmManager.prewarm("shader reload complete");
            } catch (Throwable t) {
                DebugLog.error("[Plume] Shader precompile failed after resource reload", t);
            }
        } finally {
            RenderResourceReadiness.markReady("shader reload complete");
        }

    }
}
