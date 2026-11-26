/*
 * This file is part of the Plume Client distribution.
 * Copyright (c) 2026 pivosos2007.
 *
 * Licensed under the GNU General Public License v3.0.
 */

package plume.client.mixins.accessors;

import net.minecraft.client.multiplayer.MultiPlayerGameMode;
import net.minecraft.core.BlockPos;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(MultiPlayerGameMode.class)
public interface MultiPlayerGameModeAccessor {

    @Accessor("destroyBlockPos")
    BlockPos plume$getCurrentBreakingPos();

    @Accessor("destroyProgress")
    float plume$getCurrentBreakingProgress();

    @Accessor("destroyProgress")
    void plume$setCurrentBreakingProgress(float progress);

    @Accessor("destroyDelay")
    int plume$getBlockBreakingCooldown();

    @Accessor("destroyDelay")
    void plume$setBlockBreakingCooldown(int cooldown);

    @Accessor("carriedIndex")
    int plume$getLastSelectedSlot();

    @Accessor("carriedIndex")
    void plume$setLastSelectedSlot(int slot);

    @Invoker("ensureHasSentCarriedItem")
    void plume$syncSelectedSlot();
}
