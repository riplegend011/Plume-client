#version 330 core

/*
 * This file is part of the Plume Client distribution.
 * Copyright (c) 2026 pivosos2007.
 *
 * Licensed under the GNU General Public License v3.0.
 */

#moj_import <plume:sodium/globals.glsl>
#moj_import <plume:sodium/fog.glsl>
#moj_import <plume:sodium/chunk_vertex.glsl>

out vec4 v_Color;
out vec2 v_TexCoord;
out float v_ViewDistance;
flat out uint v_PlumeSurfaceFlags;

#if defined(USE_FOG) || !defined(USE_VERTEX_COMPRESSION)
out vec2 v_FragDistance;
out float fadeFactor;
#endif

uniform isamplerBuffer u_SectionTimeInfo;

#ifdef VULKAN
layout(push_constant) uniform PC {
    vec3 u_RegionOffset;
    int u_CurrentTime;
    uint u_RegionID;
};
#else
uniform vec3 u_RegionOffset;
uniform int u_CurrentTime;
uniform uint u_RegionID;
#endif

uniform sampler2D u_LightTex;

layout(location = 4) in uint a_PlumeSurfaceFlags;

const uint PLUME_SURFACE_WAVY_VEGETATION = 1u << 1u;
const uint PLUME_SURFACE_WAVY_VEGETATION_FREE = 1u << 2u;
const uint PLUME_WAVE_LOCAL_Y_SHIFT = 8u;
const uint PLUME_WAVE_LOCAL_Y_MASK = 15u;
const uint PLUME_WAVE_ROOTED_HORIZONTAL_SHIFT = 12u;
const uint PLUME_WAVE_ROOTED_VERTICAL_SHIFT = 16u;
const uint PLUME_WAVE_FREE_HORIZONTAL_SHIFT = 20u;
const uint PLUME_WAVE_FREE_VERTICAL_SHIFT = 24u;
const uint PLUME_WAVE_SPEED_SHIFT = 28u;
const uint PLUME_WAVE_SETTING_MASK = 15u;

float plume_decode_wave_setting(uint flags, uint shift) {
    return float((flags >> shift) & PLUME_WAVE_SETTING_MASK) * (3.0 / 15.0);
}

vec3 plume_apply_wavy_vegetation(vec3 position, uint flags) {
    if ((flags & PLUME_SURFACE_WAVY_VEGETATION) == 0u) {
        return position;
    }

    float speed = plume_decode_wave_setting(flags, PLUME_WAVE_SPEED_SHIFT);
    if (speed <= 0.0001) {
        return position;
    }

    float frameTimeCounter = float(u_CurrentTime) * 0.001;
    float pi2wt = 150.796447372 * speed * frameTimeCounter;
    float magnitude = abs(sin(dot(vec4(frameTimeCounter * speed, position), vec4(1.0, 0.005, 0.005, 0.005))) * 0.5 + 0.72) * 0.013;

    if ((flags & PLUME_SURFACE_WAVY_VEGETATION_FREE) != 0u) {
        float horizontal = plume_decode_wave_setting(flags, PLUME_WAVE_FREE_HORIZONTAL_SHIFT);
        float vertical = plume_decode_wave_setting(flags, PLUME_WAVE_FREE_VERTICAL_SHIFT);
        vec3 move = sin(pi2wt * vec3(0.0063, 0.0224, 0.0015) * 1.5 - position) * magnitude;
        return position + vec3(move.x * horizontal, move.y * vertical, move.z * horizontal) * 5.0;
    }

    float horizontal = plume_decode_wave_setting(flags, PLUME_WAVE_ROOTED_HORIZONTAL_SHIFT);
    float vertical = plume_decode_wave_setting(flags, PLUME_WAVE_ROOTED_VERTICAL_SHIFT);
    vec2 move2 = (sin(pi2wt * vec2(0.0063, 0.0015) * 4.0 - position.xz + position.y * 0.05) + 0.1) * magnitude;
    float move2y = -length(move2);
    vec3 offset = vec3(move2.x * horizontal, move2y * vertical, move2.y * horizontal) * 5.0;
    float base = float((flags >> PLUME_WAVE_LOCAL_Y_SHIFT) & PLUME_WAVE_LOCAL_Y_MASK) / float(PLUME_WAVE_LOCAL_Y_MASK);
    return position + offset * base;
}

uvec3 _get_relative_chunk_coord(uint pos) {
    return uvec3(pos) >> uvec3(5u, 0u, 2u) & uvec3(7u, 3u, 7u);
}

vec3 _get_draw_translation(uint pos) {
    return _get_relative_chunk_coord(pos) * vec3(16.0);
}

void main() {
    _vert_init();

    vec3 translation = u_RegionOffset + _get_draw_translation(_draw_id);
    // sodium 0.9.4+ subtracts the camera offset from chunk positions.
#ifndef USE_VERTEX_COMPRESSION
    vec3 position = (_vert_position + translation) - u_CameraOffset;
#else
    vec3 position = _vert_position + translation;
#endif
    position = plume_apply_wavy_vegetation(position, a_PlumeSurfaceFlags);
    vec4 viewPosition = u_ModelViewMatrix * vec4(position, 1.0);

#if defined(USE_FOG) || !defined(USE_VERTEX_COMPRESSION)
    v_FragDistance = getFragDistance(position);

    int chunkId = int(_draw_id);
    int chunkFade = texelFetch(u_SectionTimeInfo, int((u_RegionID * 256u) + uint(chunkId))).r;
    float fade = clamp(float(u_CurrentTime - chunkFade) * u_FadePeriodInv, 0.0, 1.0);
    fadeFactor = (chunkFade < 0) ? 1.0 : fade;
#endif

    gl_Position = u_ProjectionMatrix * viewPosition;

    v_Color = _vert_color * texture(u_LightTex, _vert_tex_light_coord);
    v_TexCoord = (_vert_tex_diffuse_coord_bias * u_TexCoordShrink) + _vert_tex_diffuse_coord;
    v_ViewDistance = length(viewPosition.xyz);
    v_PlumeSurfaceFlags = a_PlumeSurfaceFlags;
}
