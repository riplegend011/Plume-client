/*
 * This file is part of the Plume Client distribution.
 * Copyright (c) 2026 pivosos2007.
 *
 * Licensed under the GNU General Public License v3.0.
 */

package plume.client.mixins.accessors;

import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(LocalPlayer.class)
public interface LocalPlayerAccessor {

    @Accessor("minecraft")
    Minecraft getClient();

    @Accessor("portalEffectIntensity")
    float plume$getNauseaIntensity();

    @Accessor("portalEffectIntensity")
    void plume$setNauseaIntensity(float value);

    @Accessor("oPortalEffectIntensity")
    float plume$getLastNauseaIntensity();

    @Accessor("oPortalEffectIntensity")
    void plume$setLastNauseaIntensity(float value);

    @Accessor("positionReminder")
    void plume$setTicksSinceLastPositionPacketSent(int ticks);

    @Accessor("wasSprinting")
    void plume$setLastSprinting(boolean sprinting);

    @Invoker("canStartSprinting")
    boolean plume$canStartSprinting();

    @Invoker("shouldStopRunSprinting")
    boolean plume$shouldStopSprinting();

    @Invoker("shouldStopSwimSprinting")
    boolean plume$shouldStopSwimSprinting();
}


