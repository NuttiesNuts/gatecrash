package uk.sigma_co.neoforge.entity;

import net.minecraft.core.Vec3i;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.ThrowableItemProjectile;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;
import team.lodestar.lodestone.systems.rendering.trail.TrailPointBuilder;
import uk.sigma_co.Util;
import uk.sigma_co.neoforge.item.GatecrashItems;
import uk.sigma_co.neoforge.util.BlindUtil;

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
        this.setOwner(shooter);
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

    @Override
    public void tick() {
        super.tick();
        if (this.fallbackTimer > 0) {
            this.fallbackTimer--;
        } else {
            BlindUtil.blindAll(this, this.level(), 1.5f);
            this.discard();
            this.fallbackTimer = 50;
        }
        if (this.hasCollided) {
            if (this.timer > 0){
                this.timer--;
                this.fallbackTimer = 35;
            } else  {
                BlindUtil.blindAll(this, this.level(), 1.5f);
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
