/*
 * This file is part of the Plume Client distribution.
 * Copyright (c) 2026 pivosos2007.
 *
 * Licensed under the GNU General Public License v3.0.
 */

package plume.client.features.module.modules.visuals;

import net.minecraft.util.Mth;
import plume.client.config.values.NumberValue;
import plume.client.events.EventHandler;
import plume.client.events.impl.LightmapModifyEvent;
import plume.client.features.module.Module;
import plume.client.features.module.ModuleCategory;
import plume.client.features.module.ModuleInfo;

//todo Description
@ModuleInfo(
        id = "fullbright",
        displayName = "FullBright",
        category = ModuleCategory.VISUALS
)
public class FullBright extends Module {

    private static final String SETTING_MIN_LIGHT = "min_light";
    private static final String SETTING_GAMMA = "gamma";
    private final NumberValue<Integer> minLight =
            num("fullBrightMinLight", SETTING_MIN_LIGHT, 15, 1, 15);
    private final NumberValue<Float> gamma =
            num("fullBrightGamma", SETTING_GAMMA, 8.0f, 1.0f, 16.0f);

    public int getMinLight() {
        return isEnabled() ? minLight.get() : 0;
    }

    public float getMinLightStrength() {
        return isEnabled() ? Mth.clamp(minLight.get(), 1, 15) / 15.0f : 0.0f;
    }

    public float gamma() {
        return isEnabled() ? Mth.clamp(gamma.get(), 1.0f, 16.0f) : 1.0f;
    }

    @EventHandler
    private void onLightmapState(LightmapModifyEvent event) {
        if (!isEnabled()) return;
        event.raiseMinimumLight(getMinLightStrength());
    }
}
