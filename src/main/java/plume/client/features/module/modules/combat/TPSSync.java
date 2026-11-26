/*
 * This file is part of the Plume Client distribution.
 * Copyright (c) 2026 pivosos2007.
 *
 * Licensed under the GNU General Public License v3.0.
 */

package plume.client.features.module.modules.combat;

import net.minecraft.client.Minecraft;
import plume.client.config.values.BooleanValue;
import plume.client.config.values.NumberValue;
import plume.client.features.module.Module;
import plume.client.features.module.ModuleCategory;
import plume.client.features.module.ModuleInfo;
import plume.client.util.player.NetworkStatsUtil;

//todo Description
@ModuleInfo(
        id = "tpssync",
        displayName = "TPSSync",
        category = ModuleCategory.COMBAT
)
public class TPSSync extends Module {

    private static final String SETTING_START_TPS = "start_tps";
    private final Minecraft mc = Minecraft.getInstance();
    private final BooleanValue enabled =
            new BooleanValue("tpssync_enabled", true);
    private final NumberValue<Float> startTps =
            num("tpssync_start_tps", SETTING_START_TPS, 19.0f, 1.0f, 20.0f);

    /** сколько серверных тиков прошло за клиентский */
    public float getServerTickDelta() {
        if (!isEnabled() || !enabled.get()) return 1.0f;
        if (mc == null || mc.level == null) return 1.0f;

        float tps = NetworkStatsUtil.getTps(mc);
        if (tps >= startTps.get()) return 1.0f;

        return Math.max(0.0f, tps / 20.0f);
    }
}
