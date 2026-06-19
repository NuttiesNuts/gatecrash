#version 150

uniform sampler2D DiffuseSampler;

in vec2 texCoord;
out vec4 fragColor;

void main() {
    vec4 original = texture(DiffuseSampler, texCoord);

    // Saturation
    float grey = dot(original.rgb, vec3(0.3, 0.6, 0.1));
    vec3 desaturated = mix(original.rgb, vec3(grey), 0.5);

    // Blue tint
    vec3 tint = vec3(0.45, 0.35, 1.0);
    vec3 tinted = desaturated * tint;

    // Vignette
    vec2 center = texCoord - 0.5;
    float vignette = 1.0 - dot(center, center) * 1.5;
    vignette = clamp(vignette, 0.0, 1.0);

    fragColor = vec4(tinted * vignette, original.a);
}