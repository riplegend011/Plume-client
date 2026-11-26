layout(std140) uniform u_Globals {
    mat4 u_ProjectionMatrix;
    mat4 u_ModelViewMatrix;

    vec4 u_FogColor;
#ifndef USE_VERTEX_COMPRESSION
    // sodium 0.9.4+ writes an extra camera-offset member here; older sodium does not.
    vec3 u_CameraOffset;
#endif
    vec2 u_EnvironmentFog;
    vec2 u_RenderFog;

    vec2 u_TexelSize;
    vec2 u_TexCoordShrink;

    float u_FadePeriodInv;
    bool u_UseRGSS;
};