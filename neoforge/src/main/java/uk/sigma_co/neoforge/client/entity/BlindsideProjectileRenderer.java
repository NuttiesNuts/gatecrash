package uk.sigma_co.neoforge.client.entity;

import net.minecraft.client.renderer.entity.EntityRenderer;
import uk.sigma_co.Gatecrash;
import uk.sigma_co.neoforge.entity.BlindsideProjectileEntity;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.ItemRenderer;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;

public class BlindsideProjectileRenderer extends EntityRenderer<BlindsideProjectileEntity> {
    private BlindsideProjectileModel model;

    public BlindsideProjectileRenderer(EntityRendererProvider.Context context) {
        super(context);
        this.model = new BlindsideProjectileModel(context.bakeLayer(BlindsideProjectileModel.LAYER_LOCATION));
    }

    @Override
    public void render(BlindsideProjectileEntity pEntity, float entityYaw, float partialTicks, PoseStack poseStack, MultiBufferSource buffer, int packedLight) {
        poseStack.pushPose();

        VertexConsumer vertexconsumer = ItemRenderer.getFoilBufferDirect(
                buffer, this.model.renderType(this.getTextureLocation(pEntity)),false, false);
        this.model.renderToBuffer(poseStack, vertexconsumer, packedLight, OverlayTexture.NO_OVERLAY);
        poseStack.popPose();
        super.render(pEntity, entityYaw, partialTicks, poseStack, buffer, packedLight);
    }

    @Override
    public ResourceLocation getTextureLocation(BlindsideProjectileEntity entity) {
        return ResourceLocation.fromNamespaceAndPath(Gatecrash.MOD_ID, "textures/item/blindside.png");
    }
}
