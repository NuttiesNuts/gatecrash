package uk.sigma_co.neoforge.event;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.neoforge.event.entity.EntityAttributeCreationEvent;
import net.neoforged.neoforge.event.entity.living.LivingDamageEvent;
import net.neoforged.neoforge.event.entity.living.MobEffectEvent;
import net.neoforged.neoforge.event.entity.player.PlayerEvent;
import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;
import net.neoforged.neoforge.network.registration.PayloadRegistrar;
import uk.sigma_co.Gatecrash;
import uk.sigma_co.neoforge.client.entity.BlindsideProjectileModel;
import uk.sigma_co.neoforge.client.entity.CloneDispatcherRenderer;
import uk.sigma_co.neoforge.entity.CloneEntity;
import uk.sigma_co.neoforge.entity.GatecrashEntities;
import uk.sigma_co.neoforge.mob_effect.DimensionalDriftEffect;
import uk.sigma_co.neoforge.networking.BlindData;
import uk.sigma_co.neoforge.networking.ClientPayloadHandler;
import uk.sigma_co.neoforge.networking.KeybindPressData;
import uk.sigma_co.neoforge.networking.ServerPayloadHandler;
import uk.sigma_co.neoforge.util.BlindUtil;

@EventBusSubscriber(modid = Gatecrash.MOD_ID)
public class EventHandler {

    @SubscribeEvent
    public static void onEffectRemoved(MobEffectEvent.Expired event) {
        DimensionalDriftEffect.onEffectEnd(event);
    }
    @SubscribeEvent
    public static void onEffectRemoved(MobEffectEvent.Remove event) {
        DimensionalDriftEffect.onEffectEnd(event);
    }

    @SubscribeEvent
    public static void registerLayers(EntityRenderersEvent.RegisterLayerDefinitions event) {
        event.registerLayerDefinition(BlindsideProjectileModel.LAYER_LOCATION, BlindsideProjectileModel::createBodyLayer);
    }

    @SubscribeEvent
    public static void registerRenderers(EntityRenderersEvent.RegisterRenderers event) {
        event.registerEntityRenderer(GatecrashEntities.CLONE.get(), CloneDispatcherRenderer::new);
    }

    @SubscribeEvent
    public static void onIncomingDamage(LivingDamageEvent.Pre event) {
        LivingEntity entity = event.getEntity();
        if (entity instanceof CloneEntity cloneEntity) {
            if (cloneEntity.hasOwner()){
                BlindUtil.blindEnemy(cloneEntity, cloneEntity.level(), 1.5f);}
            else {
                BlindUtil.blindAll(cloneEntity, cloneEntity.level(), 1.5f);}
        }
    }

    @SubscribeEvent
    public static void onPlayerLoggedOut(PlayerEvent.PlayerLoggedOutEvent event) {
        Player player = event.getEntity();

        player.getServer().getAllLevels().forEach(serverLevel ->
        {
            var clones = serverLevel.getEntities(GatecrashEntities.CLONE.get(), clone -> clone.getEntityData().get(CloneEntity.OWNER_DATA).isPresent());
            clones.forEach(clone -> {
                if (clone.getEntityData().get(CloneEntity.OWNER_DATA).get() == player.getUUID()){
                    clone.discard();
                }
            });
        });
    }

    @SubscribeEvent
    public static void registerAttributes(EntityAttributeCreationEvent event) {
        event.put(GatecrashEntities.CLONE.get(), CloneEntity.createAttributes().build());
    }

    @SubscribeEvent
    public static void register(RegisterPayloadHandlersEvent event) {
        final PayloadRegistrar registrar = event.registrar("1");
        registrar.playToClient(
                BlindData.TYPE,
                BlindData.STREAM_CODEC,
                ClientPayloadHandler::handleDataOnMain
        );
        registrar.playToServer(
                KeybindPressData.TYPE,
                KeybindPressData.STREAM_CODEC,
                ServerPayloadHandler::handleDataOnMain
        );
    }
}
