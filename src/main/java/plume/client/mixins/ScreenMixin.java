/*
 * This file is part of the Plume Client distribution.
 * Copyright (c) 2026 pivosos2007.
 *
 * Licensed under the GNU General Public License v3.0.
 */

package plume.client.mixins;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.TitleScreen;
import net.minecraft.network.chat.ClickEvent;
import net.minecraft.resources.Identifier;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import plume.client.config.MainConfig;
import plume.client.features.command.CommandManager;
import plume.client.features.gui.hud.nondraggable.impl.BetterButtons;
import plume.client.features.module.Modules;
import plume.client.features.module.modules.visuals.NoRender;
import plume.client.render.engine.core.PlumeRenderSystem;
import plume.client.render.engine.core.RenderPhase;
import plume.client.render.engine.core.RenderPhaseScope;
import plume.client.render.engine.postprocess.MenuBackgroundRenderer;
import plume.client.runtime.RuntimeGate;
import plume.client.util.NarratorBlocker;

@Mixin(Screen.class)
public abstract class ScreenMixin {
    @Unique
    private RenderPhaseScope plume$screenPhaseScope;

    @Inject(method = "defaultHandleGameClickEvent", at = @At("HEAD"), cancellable = true)
    private static void plume$runClientChatCommand(ClickEvent event,
                                                       Minecraft client,
                                                       Screen screen,
                                                       CallbackInfo ci) {
        if (!(event instanceof ClickEvent.RunCommand run)) return;
        String command = run.command();
        if (command == null || !command.startsWith("@")) return;
        if (CommandManager.handle(command)) {
            ci.cancel();
        }
    }

    @Inject(method = "extractMenuBackgroundTexture", at = @At("HEAD"), cancellable = true)
    private static void plume$replaceMenuBackground(GuiGraphicsExtractor context,
                                                        Identifier texture,
                                                        int x,
                                                        int y,
                                                        float u,
                                                        float v,
                                                        int width,
                                                        int height,
                                                        CallbackInfo ci) {
        if (texture == null || context == null) return;
        if (RuntimeGate.isPanic()) return;
        if (!Screen.MENU_BACKGROUND.equals(texture)) return;
        if (x != 0 || y != 0) return;

        Minecraft mc = Minecraft.getInstance();
        if (mc == null) return;
        if (width != context.guiWidth() || height != context.guiHeight()) return;

        MainConfig cfg = MainConfig.get();
        if (cfg == null) return;
        String mode = cfg.getMenuBackgroundMode();
        if (mode == null || mode.equalsIgnoreCase("off")) return;

        boolean aurora = mode.equalsIgnoreCase("aurora");
        MenuBackgroundRenderer.render(mc, aurora);
        ci.cancel();
    }

    @Inject(method = "shouldRunNarration", at = @At("HEAD"), cancellable = true)
    private void plume$disableNarratorUi(CallbackInfoReturnable<Boolean> cir) {
        if (!NarratorBlocker.isBlocked()) return;
        cir.setReturnValue(false);
    }

    @Inject(method = "extractBackground(Lnet/minecraft/client/gui/GuiGraphicsExtractor;IIF)V", at = @At("HEAD"), cancellable = true)
    private void plume$replaceScreenBackground(GuiGraphicsExtractor context, int mouseX, int mouseY, float delta, CallbackInfo ci) {
        if (RuntimeGate.isPanic()) return;
        Minecraft mc = Minecraft.getInstance();
        if (mc == null || mc.level != null) return;
        MainConfig cfg = MainConfig.get();
        String mode = (cfg != null) ? cfg.getMenuBackgroundMode() : "off";
        if (mode == null || mode.equalsIgnoreCase("off")) return;

        boolean aurora = mode.equalsIgnoreCase("aurora");
        MenuBackgroundRenderer.render(mc, aurora);
        ci.cancel();
    }

    @Inject(method = "extractBackground(Lnet/minecraft/client/gui/GuiGraphicsExtractor;IIF)V", at = @At("HEAD"), cancellable = true)
    private void plume$noRender$cancelDarkening(GuiGraphicsExtractor context, int mouseX, int mouseY, float delta, CallbackInfo ci) {
        NoRender module = Modules.get(NoRender.class);
        Minecraft mc = Minecraft.getInstance();
        if (module != null && mc != null && mc.level != null && module.screenDarkeningDisabled()) {
            ci.cancel();
        }
    }

    @Inject(method = "extractTransparentBackground(Lnet/minecraft/client/gui/GuiGraphicsExtractor;)V", at = @At("HEAD"), cancellable = true)
    private void plume$noRender$cancelInGameBackground(GuiGraphicsExtractor context, CallbackInfo ci) {
        NoRender module = Modules.get(NoRender.class);
        Minecraft mc = Minecraft.getInstance();
        if (module != null && mc != null && mc.level != null && module.screenDarkeningDisabled()) {
            ci.cancel();
        }
    }

    @Inject(method = "extractPanorama", at = @At("HEAD"), cancellable = true, require = 0)
    private void plume$replaceTitlePanorama(GuiGraphicsExtractor context, float delta, CallbackInfo ci) {
        if (RuntimeGate.isPanic()) return;
        Screen self = (Screen) (Object) this;
        if (!(self instanceof TitleScreen)) return;

        MainConfig cfg = MainConfig.get();
        String mode = (cfg != null) ? cfg.getMenuBackgroundMode() : "off";
        if (mode == null || mode.equalsIgnoreCase("off")) return;

        Minecraft mc = Minecraft.getInstance();
        if (mc == null) return;

        boolean aurora = mode.equalsIgnoreCase("aurora");
        MenuBackgroundRenderer.render(mc, aurora);
        ci.cancel();
    }

    @Inject(method = "extractRenderStateWithTooltipAndSubtitles(Lnet/minecraft/client/gui/GuiGraphicsExtractor;IIF)V", at = @At("HEAD"))
    private void plume$beginButtonQueue(GuiGraphicsExtractor ctx, int mouseX, int mouseY, float delta, CallbackInfo ci) {
        BetterButtons.beginFrame(ctx);
    }

    @Inject(method = "extractRenderStateWithTooltipAndSubtitles(Lnet/minecraft/client/gui/GuiGraphicsExtractor;IIF)V", at = @At("HEAD"))
    private void plume$phaseScreenHead(GuiGraphicsExtractor ctx, int mouseX, int mouseY, float delta, CallbackInfo ci) {
        Screen self = (Screen) (Object) this;
        String label = "2d:screen:" + self.getClass().getSimpleName();
        PlumeRenderSystem.ensureFrameContext();
        plume$screenPhaseScope = PlumeRenderSystem.phase(RenderPhase.SCREEN, label);
    }

    @Inject(method = "extractRenderStateWithTooltipAndSubtitles(Lnet/minecraft/client/gui/GuiGraphicsExtractor;IIF)V", at = @At("RETURN"))
    private void plume$phaseScreenTail(GuiGraphicsExtractor ctx, int mouseX, int mouseY, float delta, CallbackInfo ci) {
        Screen self = (Screen) (Object) this;
        String label = "2d:screen:" + self.getClass().getSimpleName();
        if (plume$screenPhaseScope != null) {
            plume$screenPhaseScope.close();
            plume$screenPhaseScope = null;
        }
    }
}

