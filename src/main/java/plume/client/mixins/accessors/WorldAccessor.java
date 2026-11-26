/*
 * This file is part of the Plume Client distribution.
 * Copyright (c) 2026 pivosos2007.
 *
 * Licensed under the GNU General Public License v3.0.
 */

package plume.client.mixins.accessors;

import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(Level.class)
public interface WorldAccessor {

    @Accessor("isClientSide")
    boolean plume$isClient();

    @Accessor("rainLevel")
    float plume$getRainGradientRaw();

    @Accessor("oRainLevel")
    float plume$getLastRainGradientRaw();

    @Accessor("thunderLevel")
    float plume$getThunderGradientRaw();

    @Accessor("oThunderLevel")
    float plume$getLastThunderGradientRaw();
}


