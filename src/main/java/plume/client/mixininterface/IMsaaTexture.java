/*
 * This file is part of the Plume Client distribution.
 * Copyright (c) 2026 pivosos2007.
 *
 * Licensed under the GNU General Public License v3.0.
 */

package plume.client.mixininterface;

public interface IMsaaTexture {
    void plume$setSamples(int samples);

    int plume$getSamples();

    boolean plume$isMsaa();

    int plume$getGlId();
}
