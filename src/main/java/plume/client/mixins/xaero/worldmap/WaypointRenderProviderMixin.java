/*
 * This file is part of the Plume Client distribution.
 * Copyright (c) 2026 pivosos2007.
 *
 * Licensed under the GNU General Public License v3.0.
 */

package plume.client.mixins.xaero.worldmap;

import org.spongepowered.asm.mixin.*;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import plume.client.compat.xaero.TriangulatorXaeroWorldMapCompat;
import xaero.map.element.render.ElementRenderLocation;
import xaero.map.mods.SupportXaeroMinimap;
import xaero.map.mods.gui.Waypoint;
import xaero.map.mods.gui.WaypointRenderContext;
import xaero.map.mods.gui.WaypointRenderProvider;

import java.util.ArrayDeque;
import java.util.Queue;

@Pseudo
@Mixin(WaypointRenderProvider.class)
public final class WaypointRenderProviderMixin {

    @Shadow
    @Final
    private SupportXaeroMinimap minimap;

    @Unique
    private Queue<Waypoint> plume$pendingWaypoints;

    @Unique
    private boolean plume$originalHadNext;

    @Inject(method = "begin*", at = @At("HEAD"))
    private void plume$begin(ElementRenderLocation location,
                                 WaypointRenderContext context,
                                 CallbackInfo ci) {
        plume$pendingWaypoints = new ArrayDeque<>();
        Waypoint triangulatorWaypoint = TriangulatorXaeroWorldMapCompat.getWaypoint(minimap);
        if (triangulatorWaypoint != null) {
            plume$pendingWaypoints.add(triangulatorWaypoint);
        }
        plume$originalHadNext = false;
    }

    @Inject(method = "hasNext*", at = @At("RETURN"), cancellable = true)
    private void plume$hasNext(ElementRenderLocation location,
                                   WaypointRenderContext context,
                                   CallbackInfoReturnable<Boolean> cir) {
        plume$originalHadNext = cir.getReturnValue();
        cir.setReturnValue(plume$originalHadNext
                || (plume$pendingWaypoints != null && !plume$pendingWaypoints.isEmpty()));
    }

    @Inject(method = "getNext*", at = @At("HEAD"), cancellable = true)
    private void plume$getNext(ElementRenderLocation location,
                                   WaypointRenderContext context,
                                   CallbackInfoReturnable<Waypoint> cir) {
        if (plume$originalHadNext) {
            plume$originalHadNext = false;
            return;
        }
        if (plume$pendingWaypoints != null && !plume$pendingWaypoints.isEmpty()) {
            cir.setReturnValue(plume$pendingWaypoints.poll());
        }
    }

    @Inject(method = "end*", at = @At("HEAD"))
    private void plume$end(ElementRenderLocation location,
                               WaypointRenderContext context,
                               CallbackInfo ci) {
        plume$pendingWaypoints = null;
        plume$originalHadNext = false;
    }
}
