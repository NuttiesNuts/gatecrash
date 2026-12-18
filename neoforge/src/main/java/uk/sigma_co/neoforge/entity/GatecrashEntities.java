package uk.sigma_co.neoforge.entity;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.level.block.Blocks;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;
import uk.sigma_co.Gatecrash;

import java.util.function.Supplier;

public class GatecrashEntities {
    public static final DeferredRegister<EntityType<?>> ENTITY_TYPES =
            DeferredRegister.create(BuiltInRegistries.ENTITY_TYPE, Gatecrash.MOD_ID);

    public static final Supplier<EntityType<BlindsideProjectileEntity>> BLINDSIDE =
            ENTITY_TYPES.register("blindside", () -> EntityType.Builder.<BlindsideProjectileEntity>of(BlindsideProjectileEntity::new, MobCategory.MISC)
                    .sized(0.25f, 0.25f).clientTrackingRange(4).updateInterval(10).build("blindside"));

    public static final Supplier<EntityType<CloneEntity>> CLONE =
                ENTITY_TYPES.register("clone", () -> EntityType.Builder.<CloneEntity>of(CloneEntity::new, MobCategory.MISC)
                        .sized(0.6F, 1.8F).eyeHeight(1.62F).fireImmune().immuneTo(Blocks.SWEET_BERRY_BUSH, Blocks.WITHER_ROSE).clientTrackingRange(32).updateInterval(2).build("clone"));

    public static void register(IEventBus eventBus) {
        ENTITY_TYPES.register(eventBus);
    }
}
