/*
 * This file is part of the Plume Client distribution.
 * Copyright (c) 2026 pivosos2007.
 *
 * Licensed under the GNU General Public License v3.0.
 */

package plume.client.addon;

import plume.client.api.v0.addon.PlumeAddonRuntimeContext;
import plume.client.api.v0.client.PlumeClientApi;

final class PlumeAddonRuntimeContextImpl implements PlumeAddonRuntimeContext {
    private final String addonId;

    PlumeAddonRuntimeContextImpl(String addonId) {
        this.addonId = addonId;
    }

    @Override
    public String addonId() {
        return addonId;
    }

    @Override
    public PlumeClientApi client() {
        return PlumeClientApi.get();
    }
}
