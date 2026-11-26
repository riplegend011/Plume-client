/*
 * This file is part of the Plume Client distribution.
 * Plume modifications copyright (c) 2026 pivosos2007.
 *
 * Portions of this file are based on, adapted from, or implemented
 * with reference to Meteor Client
 * (https://github.com/MeteorDevelopment/meteor-client).
 * Copyright (c) Meteor Development.
 *
 * Licensed under the GNU General Public License v3.0.
 * See THIRD_PARTY_NOTICES.md for details.
 */

package plume.client.render.engine.vertex;

import com.mojang.blaze3d.vertex.VertexFormat;

public enum PlumeVertexFormats {
    ;
    public static final VertexFormat POS2 = VertexFormat.builder(0)
            .addAttribute("Position", PlumeVertexFormatElements.POS2)
            .build();

    public static final VertexFormat POS3_TEXTURE_COLOR_PARAMS2 = VertexFormat.builder(0)
            .addAttribute("Position", PlumeVertexFormatElements.POS3)
            .addAttribute("UV0", PlumeVertexFormatElements.TEXTURE)
            .addAttribute("Color", PlumeVertexFormatElements.COLOR)
            .addAttribute("Params", PlumeVertexFormatElements.PARAMS)
            .addAttribute("Params2", PlumeVertexFormatElements.PARAMS2)
            .build();

    public static final VertexFormat POS2_COLOR = VertexFormat.builder(0)
            .addAttribute("Position", PlumeVertexFormatElements.POS2)
            .addAttribute("Color", PlumeVertexFormatElements.COLOR)
            .build();

    /**
     * World-space wide line vertex.
     * Position is the current endpoint, Color is endpoint color, Line packs the opposite endpoint in xyz
     * and signed screen-space line width in w. The vertex shader expands the endpoint in clip space.
     */
    public static final VertexFormat POS3_COLOR_LINE = VertexFormat.builder(0)
            .addAttribute("Position", PlumeVertexFormatElements.POS3)
            .addAttribute("Color", PlumeVertexFormatElements.COLOR)
            .addAttribute("Line", PlumeVertexFormatElements.PARAMS)
            .build();

    public static final VertexFormat POS2_TEXTURE_COLOR = VertexFormat.builder(0)
            .addAttribute("Position", PlumeVertexFormatElements.POS2)
            .addAttribute("UV0", PlumeVertexFormatElements.TEXTURE)
            .addAttribute("Color", PlumeVertexFormatElements.COLOR)
            .build();

    public static final VertexFormat POS2_COLOR_RECT_PARAMS = VertexFormat.builder(0)
            .addAttribute("Position", PlumeVertexFormatElements.POS2)
            .addAttribute("Color", PlumeVertexFormatElements.COLOR)
            .addAttribute("Rect", PlumeVertexFormatElements.RECT)
            .addAttribute("Params", PlumeVertexFormatElements.PARAMS)
            .build();

    public static final VertexFormat POS2_COLOR_RECT_PARAMS2 = VertexFormat.builder(0)
            .addAttribute("Position", PlumeVertexFormatElements.POS2)
            .addAttribute("Color", PlumeVertexFormatElements.COLOR)
            .addAttribute("Rect", PlumeVertexFormatElements.RECT)
            .addAttribute("Params", PlumeVertexFormatElements.PARAMS)
            .addAttribute("Params2", PlumeVertexFormatElements.PARAMS2)
            .build();

    public static final VertexFormat POS2_LOCAL_COLOR_RECT_PARAMS = VertexFormat.builder(0)
            .addAttribute("Position", PlumeVertexFormatElements.POS2)
            .addAttribute("Local", PlumeVertexFormatElements.LOCAL)
            .addAttribute("Color", PlumeVertexFormatElements.COLOR)
            .addAttribute("Rect", PlumeVertexFormatElements.RECT)
            .addAttribute("Params", PlumeVertexFormatElements.PARAMS)
            .build();

    public static final VertexFormat POS2_LOCAL_COLOR_RECT_PARAMS2 = VertexFormat.builder(0)
            .addAttribute("Position", PlumeVertexFormatElements.POS2)
            .addAttribute("Local", PlumeVertexFormatElements.LOCAL)
            .addAttribute("Color", PlumeVertexFormatElements.COLOR)
            .addAttribute("Rect", PlumeVertexFormatElements.RECT)
            .addAttribute("Params", PlumeVertexFormatElements.PARAMS)
            .addAttribute("Params2", PlumeVertexFormatElements.PARAMS2)
            .build();

    public static final VertexFormat POS2_TEXTURE_COLOR_RECT_PARAMS = VertexFormat.builder(0)
            .addAttribute("Position", PlumeVertexFormatElements.POS2)
            .addAttribute("UV0", PlumeVertexFormatElements.TEXTURE)
            .addAttribute("Color", PlumeVertexFormatElements.COLOR)
            .addAttribute("Rect", PlumeVertexFormatElements.RECT)
            .addAttribute("Params", PlumeVertexFormatElements.PARAMS)
            .build();

    public static final VertexFormat POS2_TEXTURE_LOCAL_COLOR_RECT_PARAMS = VertexFormat.builder(0)
            .addAttribute("Position", PlumeVertexFormatElements.POS2)
            .addAttribute("UV0", PlumeVertexFormatElements.TEXTURE)
            .addAttribute("Local", PlumeVertexFormatElements.LOCAL)
            .addAttribute("Color", PlumeVertexFormatElements.COLOR)
            .addAttribute("Rect", PlumeVertexFormatElements.RECT)
            .addAttribute("Params", PlumeVertexFormatElements.PARAMS)
            .build();

    public static final VertexFormat POS2_TEXTURE_LOCAL_COLOR_RECT_PARAMS2 = VertexFormat.builder(0)
            .addAttribute("Position", PlumeVertexFormatElements.POS2)
            .addAttribute("UV0", PlumeVertexFormatElements.TEXTURE)
            .addAttribute("Local", PlumeVertexFormatElements.LOCAL)
            .addAttribute("Color", PlumeVertexFormatElements.COLOR)
            .addAttribute("Rect", PlumeVertexFormatElements.RECT)
            .addAttribute("Params", PlumeVertexFormatElements.PARAMS)
            .addAttribute("Params2", PlumeVertexFormatElements.PARAMS2)
            .build();

    public static final VertexFormat POS2_TEXTURE_COLOR_RECT_PARAMS2 = VertexFormat.builder(0)
            .addAttribute("Position", PlumeVertexFormatElements.POS2)
            .addAttribute("UV0", PlumeVertexFormatElements.TEXTURE)
            .addAttribute("Color", PlumeVertexFormatElements.COLOR)
            .addAttribute("Rect", PlumeVertexFormatElements.RECT)
            .addAttribute("Params", PlumeVertexFormatElements.PARAMS)
            .addAttribute("Params2", PlumeVertexFormatElements.PARAMS2)
            .build();

    public static final VertexFormat POS2_LOCAL_COLOR_RECT_PARAMS5 = VertexFormat.builder(0)
            .addAttribute("Position", PlumeVertexFormatElements.POS2)
            .addAttribute("Local", PlumeVertexFormatElements.LOCAL)
            .addAttribute("Color", PlumeVertexFormatElements.COLOR)
            .addAttribute("Rect", PlumeVertexFormatElements.RECT)
            .addAttribute("Params", PlumeVertexFormatElements.PARAMS)
            .addAttribute("Params2", PlumeVertexFormatElements.PARAMS2)
            .addAttribute("Params3", PlumeVertexFormatElements.PARAMS3)
            .addAttribute("Params4", PlumeVertexFormatElements.PARAMS4)
            .addAttribute("Params5", PlumeVertexFormatElements.PARAMS5)
            .build();

}
