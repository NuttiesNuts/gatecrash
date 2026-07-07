#version 150

uniform sampler2D DiffuseSampler;
uniform float time;
uniform float aspectRatio;
uniform float Intensity;

in vec2 texCoord;
out vec4 fragColor;

float hash(float n) {
    return fract(sin(n) * 43758.5453123);
}

void main() {
    vec4 original = texture(DiffuseSampler, texCoord);

    vec3 blue = vec3(0.05, 0.15, 0.6);
    vec3 background = mix(original.rgb, blue, Intensity);

    vec2 toPixel = texCoord - vec2(0.5, 0.5);
    toPixel.x *= aspectRatio;

    float dist = length(toPixel);
    float angle = atan(toPixel.y, toPixel.x);
    float a = angle + time * 0.2;

    float edgeSoftness = 0.002 + dist * dist * 0.2;

    float rays = 0.0;
    const int RAY_COUNT = 18;

    for (int i = 0; i < RAY_COUNT; i++) {
        float seed = float(i);
        float rayAngle = (seed / float(RAY_COUNT)) * 6.28318
        + (hash(seed) - 0.5) * 0.18;

        float diff = a - rayAngle;
        diff = mod(diff + 3.14159, 6.28318) - 3.14159;
        float distFromCenterline = abs(diff);

        float baseWidth = mix(0.005, 0.15, hash(seed * 3.7));
        float centerFlare = 0.12 * exp(-dist * 40.0);
        float width = baseWidth + centerFlare;

        float ray = 1.0 - smoothstep(width, width + edgeSoftness, distFromCenterline);

        float reach = mix(0.5, 2.0, hash(seed * 11.3));
        float lengthFade = 1.0 - smoothstep(reach * 0.5, reach, dist);

        float rayBrightness = mix(0.35, 1.0, hash(seed * 5.3));
        rays += ray * rayBrightness * lengthFade;
    }

    const int THIN_COUNT = 14;
    for (int i = 0; i < THIN_COUNT; i++) {
        float seed = float(i) + 100.0;
        float rayAngle = (float(i) / float(THIN_COUNT)) * 6.28318
        + (hash(seed) - 0.5) * 0.25;

        float diff = a - rayAngle;
        diff = mod(diff + 3.14159, 6.28318) - 3.14159;
        float distFromCenterline = abs(diff);

        float baseWidth = mix(0.001, 0.012, hash(seed * 3.7));
        float centerFlare = 0.06 * exp(-dist * 40.0);
        float width = baseWidth + centerFlare;

        float ray = 1.0 - smoothstep(width, width + edgeSoftness, distFromCenterline);

        float reach = mix(5, 7, hash(seed * 11.3));
        float lengthFade = 1.0 - smoothstep(reach * 0.5, reach, dist);

        float rayBrightness = mix(0.5, 1.5, hash(seed * 5.3));
        rays += ray * rayBrightness * lengthFade;
    }

    float brightness = exp(-dist * 5.5);
    vec3 rayColor = vec3(0.15, 0.40, 1.0) * rays * brightness * 4.0;

    vec3 glowColor = vec3(1.0, 1.0, 1.0) * exp(-dist * 40.0) * 5.0
    + vec3(0.30, 0.55, 1.0) * exp(-dist * 10.0) * 2.5;

    vec3 burst = (rayColor + glowColor) * Intensity;

    fragColor = vec4(background + burst, original.a);
}