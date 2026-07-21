package uk.sigma_co.neoforge.entity;

import net.minecraft.core.Vec3i;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.ThrowableItemProjectile;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.*;
import uk.sigma_co.Util;
import uk.sigma_co.neoforge.item.GatecrashItems;

public class BlindsideProjectileEntity extends ThrowableItemProjectile {
    private boolean hasCollided = false;
    private int skibidiTick = 0;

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
        setDeltaMovement(Util.reflect(getDeltaMovement(), normal));
        this.hasCollided = true;
    }

    @Override
    protected void onHit(HitResult result) {
        super.onHit(result);
        if (!this.level().isClientSide) {
            this.level().broadcastEntityEvent(this, (byte)3);
        }
    }


    /*@Override
    public void tick() {
        if (this.hasCollided) {
            this.skibidiTick++;
        }

        if (skibidiTick >= 20){
            this.discard();
        }
    }*/
}
