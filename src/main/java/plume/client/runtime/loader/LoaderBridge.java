/*
 * This file is part of the Plume Client distribution.
 * Copyright (c) 2026 pivosos2007.
 *
 * Licensed under the GNU General Public License v3.0.
 */

package plume.client.runtime.loader;

import java.nio.file.Path;

public interface LoaderBridge {
    boolean isStandardFabric();

    boolean supportsSafeJarReplacement();

    Path currentModJarPath();

    String describeClassSource(String className);

    String describeResourceSource(String resourcePath);
}
