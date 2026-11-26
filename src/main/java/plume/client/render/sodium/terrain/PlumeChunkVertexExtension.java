/*
 * This file is part of the Plume Client distribution.
 * Copyright (c) 2026 pivosos2007.
 *
 * Licensed under the GNU General Public License v3.0.
 */

package plume.client.render.sodium.terrain;

public interface PlumeChunkVertexExtension {
    void plume$setSurfaceFlags(int surfaceFlags);

    int plume$getSurfaceFlags();

    void plume$copyData(PlumeChunkVertexExtension dest);
}
