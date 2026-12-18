package uk.sigma_co.neoforge.entity;

import net.minecraft.core.NonNullList;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import uk.sigma_co.neoforge.util.BlindUtil;

import java.util.Optional;
import java.util.UUID;

public class CloneEntity extends LivingEntity {
    public final AnimationState idleAnimationState = new AnimationState();
    private int idleAnimationTimeout = 0;

    private final NonNullList<ItemStack> armorItems;
    private final NonNullList<ItemStack> handItems;

    private int timer;
    private final int LIFETIME = 200;

    private LivingEntity owner;

    public LivingEntity getOwner() {
        return this.owner;
    }

    public boolean hasOwner() {
        if (this.getEntityData().get(OWNER_DATA).equals(Optional.empty())) {
            return false;
        }else return true;
    }

    public CloneEntity(EntityType<? extends LivingEntity> entityType, Level level) {
        super(entityType, level);
        this.armorItems = NonNullList.withSize(4, ItemStack.EMPTY);
        this.handItems = NonNullList.withSize(2, ItemStack.EMPTY);
        this.timer = LIFETIME;
    }

    public CloneEntity(EntityType<? extends LivingEntity> entityType, Level level, double x, double y, double z, LivingEntity owner) {
        super(entityType, level);
        this.setPos(x, y, z);
        this.armorItems = NonNullList.withSize(4, ItemStack.EMPTY);
        this.handItems = NonNullList.withSize(2, ItemStack.EMPTY);
        this.owner = owner;
        this.getEntityData().set(OWNER_DATA, Optional.of(owner.getUUID()));
        this.timer = LIFETIME;
    }

    private void setupAnimationStates() {
        if(this.idleAnimationTimeout <= 0) {
            this.idleAnimationTimeout = 80;
            this.idleAnimationState.start(this.tickCount);
        } else {
            --this.idleAnimationTimeout;
        }
    }

    @Override
    public Iterable<ItemStack> getArmorSlots() {
        return this.armorItems;
    }

    @Override
    public ItemStack getItemBySlot(EquipmentSlot slot) {
        switch (slot.getType()) {
            case HAND -> {
                return (ItemStack)this.handItems.get(slot.getIndex());
            }
            case HUMANOID_ARMOR -> {
                return (ItemStack)this.armorItems.get(slot.getIndex());
            }
            default -> {
                return ItemStack.EMPTY;
            }
        } // TODO Copy player held items
    }

    @Override
    public void setItemSlot(EquipmentSlot slot, ItemStack stack) {
        this.verifyEquippedItem(stack);
        switch (slot.getType()) {
            case HAND -> this.onEquipItem(slot, (ItemStack)this.handItems.set(slot.getIndex(), stack), stack);
            case HUMANOID_ARMOR -> this.onEquipItem(slot, (ItemStack)this.armorItems.set(slot.getIndex(), stack), stack);
        }
    }

    @Override
    public void tick() {
        super.tick();

        if(this.level().isClientSide()) {
            //this.setupAnimationStates();
        }

        if (this.timer > 0){
            this.timer--;
        } else  {
            this.discard();
            this.timer = this.LIFETIME;
        }
    }

    @Override
    public HumanoidArm getMainArm() {
        return HumanoidArm.RIGHT;
    }

    public static AttributeSupplier.Builder createAttributes() {
        return LivingEntity.createLivingAttributes()
                .add(Attributes.MAX_HEALTH, 1)
                .add(Attributes.KNOCKBACK_RESISTANCE, 99)
                .add(Attributes.FALL_DAMAGE_MULTIPLIER, 0)
                .add(Attributes.MOVEMENT_SPEED, 1);
    }

    public static final EntityDataAccessor<Optional<UUID>> OWNER_DATA =
            SynchedEntityData.defineId(
                    CloneEntity.class,
                    EntityDataSerializers.OPTIONAL_UUID
            );

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder builder) {
        super.defineSynchedData(builder);
        builder.define(OWNER_DATA, Optional.empty());
    }

    @Override
    public void addAdditionalSaveData(CompoundTag compound) {
        super.addAdditionalSaveData(compound);
        compound.putUUID("Owner", this.getEntityData().get(OWNER_DATA).get());
    }

    @Override
    public void readAdditionalSaveData(CompoundTag compound) {
        super.readAdditionalSaveData(compound);
        if (compound.hasUUID("Owner")) {
            this.getEntityData().set(OWNER_DATA, Optional.of(compound.getUUID("Owner")));
        }
    }
}
