package uk.sigma_co.neoforge.client.entity;

import net.minecraft.client.renderer.entity.EntityRenderer;
import team.lodestar.lodestone.helpers.ColorHelper;
import team.lodestar.lodestone.registry.client.LodestoneRenderTypes;
import team.lodestar.lodestone.systems.rendering.builder.VFXBuilders;
import team.lodestar.lodestone.systems.rendering.builder.WorldVFXBuilder;
import team.lodestar.lodestone.systems.rendering.rendeertype.LodestoneRenderTypeBuilder;
import team.lodestar.lodestone.systems.rendering.uniform.UniformData;
import uk.sigma_co.Gatecrash;
import uk.sigma_co.neoforge.client.GatecrashRenderTypeTokens;
import uk.sigma_co.neoforge.rendering.RenderUtils;
import uk.sigma_co.neoforge.entity.BlindsideProjectileEntity;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.ItemRenderer;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;

import java.awt.*;

public class BlindsideProjectileRenderer extends EntityRenderer<BlindsideProjectileEntity> {
    private BlindsideProjectileModel model;

    public final Color primaryColor;
    public final Color secondaryColor;

    public BlindsideProjectileRenderer(EntityRendererProvider.Context context, Color primaryColor, Color secondaryColor) {
        super(context);
        this.model = new BlindsideProjectileModel(context.bakeLayer(BlindsideProjectileModel.LAYER_LOCATION));
        this.primaryColor = primaryColor;
        this.secondaryColor = secondaryColor;
    }

    public LodestoneRenderTypeBuilder getTrailRenderType(boolean isTransparent) {
        return LodestoneRenderTypes.TRANSPARENT_TWO_SIDED_TEXTURE_TRIANGLE.apply(GatecrashRenderTypeTokens.CONCENTRATED_TRAIL).addUniformData(UniformData.LUMITRANSPARENT);
    }

    public Color getPrimaryColor(float trailIndex) {
        if (trailIndex < 0.15f) {
            return ColorHelper.darker(primaryColor, 3);
        }
        return primaryColor;
    }
    public Color getSecondaryColor(float trailIndex) {
        if (trailIndex < 0.15f) {
            return ColorHelper.darker(secondaryColor, 3);
        }
        return secondaryColor;
    }

    public float getAlphaMultiplier() {
        return 1f;
    }

    public float getScaleMultiplier() {
        return 1.4f;
    }

    @Override
    public void render(BlindsideProjectileEntity entity, float entityYaw, float partialTicks, PoseStack poseStack, MultiBufferSource buffer, int packedLight) {
        poseStack.pushPose();

        VertexConsumer vertexconsumer = ItemRenderer.getFoilBufferDirect(buffer, this.model.renderType(this.getTextureLocation(entity)),false, false);
        this.model.renderToBuffer(poseStack, vertexconsumer, packedLight, OverlayTexture.NO_OVERLAY);
        poseStack.popPose();

        float delta = entity.getVisualEffectScalar();
        float scale = delta * getScaleMultiplier();
        float alpha = Mth.clamp(delta * getAlphaMultiplier(), 0, 1);
        WorldVFXBuilder builder = VFXBuilders.createWorld().setRenderType(getTrailRenderType(true));
        RenderUtils.renderEntityTrail(poseStack, builder, entity.trailPointBuilder, entity, this::getPrimaryColor, this::getSecondaryColor, scale * 2f, alpha, partialTicks);
        builder.setRenderType(getTrailRenderType(false));

        super.render(entity, entityYaw, partialTicks, poseStack, buffer, packedLight);
    }

    @Override
    public ResourceLocation getTextureLocation(BlindsideProjectileEntity entity) {
        return ResourceLocation.fromNamespaceAndPath(Gatecrash.MOD_ID, "textures/item/blindside.png");
    }
}
