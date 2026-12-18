package uk.sigma_co.neoforge.client.entity;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.client.multiplayer.PlayerInfo;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.culling.Frustum;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.phys.Vec3;
import net.minecraft.client.resources.PlayerSkin;
import uk.sigma_co.neoforge.entity.CloneEntity;

import java.util.Optional;
import java.util.UUID;

public class CloneDispatcherRenderer extends EntityRenderer<CloneEntity> {
    private final CloneRenderer wide;
    private final CloneRenderer slim;

    public CloneDispatcherRenderer(EntityRendererProvider.Context context) {
        super(context);
        this.wide = new CloneRenderer(context, false);
        this.slim = new CloneRenderer(context, true);
    }

    private CloneRenderer pick(CloneEntity entity) {
        Optional<UUID> ownerId = entity.getEntityData().get(CloneEntity.OWNER_DATA);
        if (ownerId.isEmpty()) return wide;

        ClientPacketListener connection = Minecraft.getInstance().getConnection();
        if (connection == null) return wide;

        PlayerInfo info = connection.getPlayerInfo(ownerId.get());
        if (info == null) return wide;

        return info.getSkin().model() == PlayerSkin.Model.SLIM ? slim : wide;
    }

    @Override
    public ResourceLocation getTextureLocation(CloneEntity entity) {
        return pick(entity).getTextureLocation(entity);
    }

    @Override
    public void render(CloneEntity entity, float yaw, float partialTicks, PoseStack poseStack, MultiBufferSource buffer, int light) {
        pick(entity).render(entity, yaw, partialTicks, poseStack, buffer, light);
    }

    @Override
    public boolean shouldRender(CloneEntity entity, Frustum frustum, double camX, double camY, double camZ) {
        return pick(entity).shouldRender(entity, frustum, camX, camY, camZ);
    }

    @Override
    public Vec3 getRenderOffset(CloneEntity entity, float partialTicks) {
        return pick(entity).getRenderOffset(entity, partialTicks);
    }
}