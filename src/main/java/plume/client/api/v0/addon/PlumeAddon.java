/*
 * This file is part of the Plume Client distribution.
 * Copyright (c) 2026 pivosos2007.
 *
 * Licensed under the GNU General Public License v3.0.
 */

package plume.client.api.v0.addon;

/**
 * Fabric entrypoint contract for Plume addons.
 *
 * <p>Declare it in fabric.mod.json under the {@value #ENTRYPOINT_KEY} entrypoint.
 */
public interface PlumeAddon {
    String ENTRYPOINT_KEY = "plume:addon";
    int API_VERSION = 0;

    /**
     * Called before Plume auto-loads its built-in modules.
     *
     * <p>Use this hook only for startup module exclusions. Normal addon registration
     * still belongs in {@link #onInitialize(PlumeAddonContext)}.</p>
     */
    default void onConfigureModules(PlumeModuleLoadContext context) {
    }

    void onInitialize(PlumeAddonContext context);

    /**
     * Called after all built-in and addon module configs have been loaded and applied.
     * This is the safe startup hook for mutating settings of existing modules.
     */
    default void onClientReady(PlumeAddonRuntimeContext context) {
    }

    default void onRuntimeSuspended(PlumeAddonRuntimeContext context) {
    }

    default void onRuntimeResumed(PlumeAddonRuntimeContext context) {
    }

    default void onShutdown(PlumeAddonRuntimeContext context) {
    }
}
