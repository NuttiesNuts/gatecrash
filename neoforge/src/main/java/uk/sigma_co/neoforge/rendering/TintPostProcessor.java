package uk.sigma_co.neoforge.rendering;

import net.minecraft.resources.ResourceLocation;
import org.joml.Matrix4f;
import team.lodestar.lodestone.modules.rendering.postprocess.PostProcessor;
import uk.sigma_co.Gatecrash;

public class TintPostProcessor extends PostProcessor {
    public static final TintPostProcessor INSTANCE = new TintPostProcessor();

    @Override
    public ResourceLocation getPostChainLocation() {
        return ResourceLocation.fromNamespaceAndPath(Gatecrash.MOD_ID, "tint_post");
    }

    @Override
    public void beforeProcess(Matrix4f matrix4f) {

    }

    @Override
    public void afterProcess() {

    }

    static {
        INSTANCE.setActive(false);
    }
}
