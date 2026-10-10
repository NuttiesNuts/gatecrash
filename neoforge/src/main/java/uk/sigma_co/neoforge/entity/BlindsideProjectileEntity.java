package uk.sigma_co.neoforge.entity;

import net.minecraft.core.Vec3i;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.targeting.TargetingConditions;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.ThrowableItemProjectile;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.ClipBlockStateContext;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.network.PacketDistributor;
import team.lodestar.lodestone.systems.rendering.trail.TrailPointBuilder;
import uk.sigma_co.Util;
import uk.sigma_co.neoforge.item.GatecrashItems;
import uk.sigma_co.neoforge.networking.BlindData;
import uk.sigma_co.neoforge.rendering.FragmentPostProcessor;

public class BlindsideProjectileEntity extends ThrowableItemProjectile {
    public TrailPointBuilder trailPointBuilder = TrailPointBuilder.create(8);

    private boolean hasCollided = false;
    private int timer = 20;
    private int fallbackTimer = 35;

    private int FADE_IN_TICKS = 5;

    public BlindsideProjectileEntity(EntityType<? extends ThrowableItemProjectile> entityType, Level level) {
        super(entityType, level);
    }

    public BlindsideProjectileEntity(Level level, double x, double y, double z) {
        super(GatecrashEntities.BLINDSIDE.get(), x, y, z, level);
    }

    public BlindsideProjectileEntity(LivingEntity shooter, Level level) {
        super(GatecrashEntities.BLINDSIDE.get(), shooter, level);
    }

    @Override
    protected Item getDefaultItem() {
        return GatecrashItems.BLINDSIDE.get();
    }

    @Override
    protected void onHitBlock(BlockHitResult result) {
        Vec3i normali = result.getDirection().getNormal();
        Vec3 normal = new Vec3(normali.getX(), normali.getY(), normali.getZ());
        setDeltaMovement(Util.reflect(getDeltaMovement(), normal).scale(0.2));
        this.setNoGravity(true);

        if (!this.hasCollided) {
            this.hasCollided = true;
        }
    }

    @Override
    protected void onHit(HitResult result) {
        super.onHit(result);
        if (!this.level().isClientSide) {
            this.level().broadcastEntityEvent(this, (byte)3);
        }
    }

    public void blind(Level level, float time){
        if (level.hasNearbyAlivePlayer(this.getX(), this.getY(), this.getZ(), 50)){
            var players = level.getNearbyPlayers(TargetingConditions.forNonCombat(), null, new AABB(this.getX()-25, this.getY()-25, this.getZ()-25, this.getX()+25, this.getY()+25, this.getZ()+25));
            players.forEach(player -> {
                var lookVector = player.getLookAngle();
                var blindOriginVector = new Vec3(this.getX(), this.getY(), this.getZ());
                var playerLookPosition = player.getEyePosition();
                var vector = blindOriginVector.subtract(playerLookPosition).normalize();

                var dot = vector.dot(lookVector.normalize());

                var clipContext = new ClipBlockStateContext(playerLookPosition, blindOriginVector, BlockBehaviour.BlockStateBase::isSolid);

                if (level.isBlockInLine(clipContext).getType() == HitResult.Type.MISS){
                    if (dot > 0 && player instanceof ServerPlayer serverPlayer) {
                        // Send Blind payload to every mf looking
                        PacketDistributor.sendToPlayer(serverPlayer, new BlindData(time));
                    }
                }
            });
        }
    }

    @Override
    public void tick() {
        super.tick();
        if (this.fallbackTimer > 0) {
            this.fallbackTimer--;
        } else {
            blind(this.level(), 1.5f);
            this.discard();
            this.fallbackTimer = 50;
        }
        if (this.hasCollided) {
            if (this.timer > 0){
                this.timer--;
                this.fallbackTimer = 35;
            } else  {
                blind(this.level(), 1.5f);
                this.discard();
                this.timer = 20;
            }
        }

        if (level().isClientSide) {
            for (int i = 0; i < 2; i++) {
                float progress = (i + 1) * 0.5f;
                Vec3 position = getPosition(progress);
                trailPointBuilder.addTrailPoint(position);
            }
            trailPointBuilder.tickTrailPoints();
        }
    }

    public float getVisualEffectScalar() {
        float effectScalar = Math.clamp((float) this.tickCount / this.FADE_IN_TICKS, 0, 1);

        return effectScalar;
    }
}
