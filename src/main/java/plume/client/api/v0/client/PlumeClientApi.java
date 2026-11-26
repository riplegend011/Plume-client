/*
 * This file is part of the Plume Client distribution.
 * Copyright (c) 2026 pivosos2007.
 *
 * Licensed under the GNU General Public License v3.0.
 */

package plume.client.api.v0.client;

import plume.client.features.module.Module;
import plume.client.features.module.ModuleManager;

import java.util.List;

public final class PlumeClientApi {
    private static final PlumeClientApi INSTANCE = new PlumeClientApi();

    private PlumeClientApi() {
    }

    public static PlumeClientApi get() {
        return INSTANCE;
    }

    public List<Module> modules() {
        return ModuleManager.getModules();
    }

    public Module module(String id) {
        return ModuleManager.get(id);
    }

    public boolean isModuleEnabled(String id) {
        return ModuleManager.isEnabled(id);
    }

    public void setModuleEnabled(String id, boolean enabled) {
        ModuleManager.setEnabled(id, enabled);
    }
}
