/*
 * This file is part of the Plume Client distribution.
 * Copyright (c) 2026 pivosos2007.
 *
 * Licensed under the GNU General Public License v3.0.
 */

package plume.client.config;

import java.nio.file.Path;
import java.nio.file.Paths;

public enum ConfigPaths {
    ;

    // TODO: make the user config root configurable, including base directory and visible folder name.
    // config/plume is the default config root for Plume.
    public static Path root() {
        return Paths.get("config", namespaceName());
    }

    public static Path profilesRoot() {
        return root().resolve("profiles");
    }

    public static String namespaceName() {
        return new String(new char[]{'p', 'l', 'u', 'm', 'e'});
    }
}
