package uk.sigma_co.neoforge.rendering;

import net.minecraft.resources.ResourceLocation;
import org.joml.Matrix4f;
import team.lodestar.lodestone.modules.rendering.postprocess.PostProcessor;
import uk.sigma_co.Gatecrash;

public class FragmentPostProcessor extends PostProcessor {

    public static final FragmentPostProcessor INSTANCE = new FragmentPostProcessor();

    private float intensity = 0f;
    private float holdDuration = 0f;
    private boolean fadingIn = false;
    private boolean fadingOut = false;

    private static final float FADE_IN_SPEED = 0.1f;
    private static final float FADE_OUT_SPEED = 0.04f;

    static {
        INSTANCE.setActive(false);
    }

    @Override
    public ResourceLocation getPostChainLocation() {
        return ResourceLocation.fromNamespaceAndPath(Gatecrash.MOD_ID, "fragment_post");
    }

    @Override
    public void beforeProcess(Matrix4f viewModelMatrix) {
        if (!fadingIn && !fadingOut && this.time >= holdDuration) {
            fadeOut();
        }

        if (fadingIn) {
            intensity = Math.min(1.0f, intensity + FADE_IN_SPEED);
            if (intensity >= 1.0f) fadingIn = false;
        }

        if (fadingOut) {
            intensity = Math.max(0.0f, intensity - FADE_OUT_SPEED);
            if (intensity <= 0.0f) {
                fadingOut = false;
                setActive(false);
            }
        }

        effects[0].safeGetUniform("Intensity").set(intensity);
    }

    @Override
    public void afterProcess() {
    }

    public void trigger(float seconds) {
        holdDuration = seconds;
        intensity = 0f;
        fadingIn = true;
        fadingOut = false;
        setActive(true);
    }

    public void fadeOut() {
        fadingIn = false;
        fadingOut = true;
    }
}

