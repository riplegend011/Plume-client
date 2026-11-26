/*
 * This file is part of the Plume Client distribution.
 * Copyright (c) 2026 pivosos2007.
 *
 * Licensed under the GNU General Public License v3.0.
 */

package plume.client.api.v0.addon;

import plume.client.events.UsedImplicitly;
import plume.client.features.command.ClientCommand;
import plume.client.api.v0.clickgui.PlumeClickGuiSection;
import plume.client.features.gui.hud.AbstractHudElement;
import plume.client.features.gui.hud.draggable.DraggableHudElement;
import plume.client.features.module.Module;
import plume.client.api.v0.module.PlumeModuleExtension;
import plume.client.api.v0.render.PlumePostProcessCallback;
import plume.client.api.v0.render.PlumeRenderCallback;
import plume.client.api.v0.render.PlumeRenderStage;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import plume.client.render.engine.postprocess.PostProcessPass;
import net.fabricmc.loader.api.ModContainer;

import java.nio.file.Path;

public interface PlumeAddonContext extends PlumeAddonRuntimeContext {
    @UsedImplicitly
    ModContainer modContainer();
    @UsedImplicitly
    Path gameDir();

    Path configDir();
    @UsedImplicitly
    Path addonConfigDir();
    @UsedImplicitly
    void registerModule(Module module);
    @UsedImplicitly
    void registerDraggableHudElement(DraggableHudElement element);
    @UsedImplicitly
    void registerStaticHudElement(AbstractHudElement element);
    @UsedImplicitly
    void registerCommand(ClientCommand command);
    @UsedImplicitly
    void registerClickGuiSection(String sectionId, String label, PlumeClickGuiSection section);
    @UsedImplicitly
    void registerModuleExtension(String moduleId, PlumeModuleExtension extension);
    @UsedImplicitly
    void registerIrisShaderPatchManifest(String manifestResourcePath);
    @UsedImplicitly
    void registerRenderCallback(String callbackId, PlumeRenderStage stage, PlumeRenderCallback callback);
    @UsedImplicitly
    void registerPostProcessPass(String passId, PostProcessPass.Phase phase, int priority, PlumePostProcessCallback callback);
    @UsedImplicitly
    RenderPipeline registerRenderPipeline(RenderPipeline pipeline);
}
