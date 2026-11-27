/*
 * This file is part of the Plume Client distribution.
 * Copyright (c) 2026 pivosos2007.
 *
 * Licensed under the GNU General Public License v3.0.
 */

package plume.client.features.module.modules.misc;

import plume.client.config.values.NumberValue;
import plume.client.features.module.Module;
import plume.client.features.module.ModuleCategory;
import plume.client.features.module.ModuleInfo;

@ModuleInfo(
        id = "slow-swing",
        displayName = "Slow Swing",
        category = ModuleCategory.MISC,
        description = "Adjusts the local hand swing animation speed."
)
public final class SlowSwing extends Module {
    private final NumberValue<Float> speed =
            num("slowSwingSpeed", "speed", 0.25f, 0.1f, 2.0f);

    public int getModifiedSwingDuration(int vanillaDuration) {
        return Math.max(1, Math.round(vanillaDuration / speed.get()));
    }
}
