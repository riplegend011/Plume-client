/*
 * This file is part of the Plume Client distribution.
 * Copyright (c) 2026 pivosos2007.
 *
 * Licensed under the GNU General Public License v3.0.
 */

package plume.client.features.gui.clickgui.layout.screen.modules;

import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

/**
 * Per-module icons for the modules menu rows. Returns null when a module has no
 * dedicated glyph so the caller can fall back to the category icon.
 */
enum ModuleIcons {
    ;

    private static final Map<String, String> BY_MODULE_ID = new HashMap<>();

    static {
        // Combat
        BY_MODULE_ID.put("attributeswap", "toggle-left");
        BY_MODULE_ID.put("autoanchor", "save");
        BY_MODULE_ID.put("autobed", "folder-open");
        BY_MODULE_ID.put("autobow", "vanilla/u1f3f9");
        BY_MODULE_ID.put("autocrystal", "vanilla/u1f9ea");
        BY_MODULE_ID.put("backtrack", "repeat-1");
        BY_MODULE_ID.put("criticals", "heart-pulse");
        BY_MODULE_ID.put("elytratarget", "arrow-up-from-line");
        BY_MODULE_ID.put("hitbox", "diff");
        BY_MODULE_ID.put("killaura", "swords");
        BY_MODULE_ID.put("ktleave", "external-link");
        BY_MODULE_ID.put("macekill", "user-minus");
        BY_MODULE_ID.put("projectilepuncher", "vanilla/u1f3a3");
        BY_MODULE_ID.put("pvpcooldowns", "repeat-off");
        BY_MODULE_ID.put("reach", "toggle-right");
        BY_MODULE_ID.put("rubberhand", "paintbrush");
        BY_MODULE_ID.put("spearassist", "vanilla/u1f531");
        BY_MODULE_ID.put("tpssync", "repeat");
        BY_MODULE_ID.put("triggerbot", "cross");
        BY_MODULE_ID.put("velocity", "toggle-track");
        // Movement
        BY_MODULE_ID.put("airjump", "arrow-up-from-line");
        BY_MODULE_ID.put("autododge", "repeat-1");
        BY_MODULE_ID.put("elytrafly", "arrow-up-from-line");
        BY_MODULE_ID.put("elytrahelper", "ellipsis");
        BY_MODULE_ID.put("flight", "toggle-left");
        BY_MODULE_ID.put("freeze", "minus");
        BY_MODULE_ID.put("inventorymove", "clipboard");
        BY_MODULE_ID.put("nofall", "check");
        BY_MODULE_ID.put("nopush", "package");
        BY_MODULE_ID.put("parkour", "arrow-up-from-line");
        BY_MODULE_ID.put("phase", "folder-open");
        BY_MODULE_ID.put("reversestep", "repeat");
        BY_MODULE_ID.put("safewalk", "check");
        BY_MODULE_ID.put("speed", "toggle-right");
        BY_MODULE_ID.put("sprint", "user-check");
        BY_MODULE_ID.put("step", "arrow-up-from-line");
        BY_MODULE_ID.put("strafe", "repeat");
        BY_MODULE_ID.put("superfirework", "external-link");
        BY_MODULE_ID.put("targetstrafe", "repeat-1");
        BY_MODULE_ID.put("timer", "toggle-track");
        BY_MODULE_ID.put("windjump", "arrow-up-from-line");
        // Player
        BY_MODULE_ID.put("airplace", "folder-plus");
        BY_MODULE_ID.put("autoarmor", "shield-user");
        BY_MODULE_ID.put("autoeat", "vanilla/u1f356");
        BY_MODULE_ID.put("autotool", "brush");
        BY_MODULE_ID.put("autototem", "heart-plus");
        BY_MODULE_ID.put("clickpearl", "package");
        BY_MODULE_ID.put("fakelag", "toggle-track");
        BY_MODULE_ID.put("nodelay", "repeat-off");
        BY_MODULE_ID.put("nointeract", "minus");
        BY_MODULE_ID.put("scaffold", "folder-tree");
        BY_MODULE_ID.put("shitdropper", "trash-2");
        BY_MODULE_ID.put("xcarry", "folder-archive");
        // Visuals
        BY_MODULE_ID.put("aspectratio", "columns-3-cog");
        BY_MODULE_ID.put("bedwarsesp", "tree-palm");
        BY_MODULE_ID.put("blockesp", "folder-check");
        BY_MODULE_ID.put("blockhighlight", "toggle-thumb");
        BY_MODULE_ID.put("cameraclip", "external-link");
        BY_MODULE_ID.put("chams", "palette");
        BY_MODULE_ID.put("crosshair", "cross");
        BY_MODULE_ID.put("damagetint", "heart-pulse");
        BY_MODULE_ID.put("dropesp", "package");
        BY_MODULE_ID.put("esp", "user");
        BY_MODULE_ID.put("fovcontrol", "toggle-left");
        BY_MODULE_ID.put("freecam", "external-link");
        BY_MODULE_ID.put("fullbright", "toggle-right");
        BY_MODULE_ID.put("hiteffect", "swords");
        BY_MODULE_ID.put("holeesp", "folder-open");
        BY_MODULE_ID.put("jumpcircles", "repeat");
        BY_MODULE_ID.put("killeffect", "user-minus");
        BY_MODULE_ID.put("motionblur", "paintbrush");
        BY_MODULE_ID.put("nametags", "clipboard");
        BY_MODULE_ID.put("norender", "x");
        BY_MODULE_ID.put("postfx", "palette");
        BY_MODULE_ID.put("predictions", "brain-cog");
        BY_MODULE_ID.put("reimaginedvisual", "paintbrush");
        BY_MODULE_ID.put("seeinvisibles", "user-check");
        BY_MODULE_ID.put("soundesp", "vanilla/u1f514");
        BY_MODULE_ID.put("targetesp", "user-cog");
        BY_MODULE_ID.put("tazikhat", "user-pen");
        BY_MODULE_ID.put("totemfx", "heart-plus");
        BY_MODULE_ID.put("tracers", "diff");
        BY_MODULE_ID.put("trails", "repeat");
        BY_MODULE_ID.put("viewmodel", "user");
        BY_MODULE_ID.put("worldparticles", "trees");
        BY_MODULE_ID.put("worldtweaks", "brain-cog");
        BY_MODULE_ID.put("zoom", "toggle-thumb");
        // Misc
        BY_MODULE_ID.put("betterminecraft", "package");
        BY_MODULE_ID.put("clickgui", "columns-3-cog");
        BY_MODULE_ID.put("definetarget", "user-check");
        BY_MODULE_ID.put("fakeplayer", "user");
        BY_MODULE_ID.put("hitsounds", "vanilla/u1f514");
        BY_MODULE_ID.put("message_filter", "clipboard");
        BY_MODULE_ID.put("nosound", "minus");
        BY_MODULE_ID.put("panic", "shield-user");
    }

    static String iconFor(String moduleId) {
        if (moduleId == null) return null;
        return BY_MODULE_ID.get(moduleId.toLowerCase(Locale.ROOT));
    }
}
