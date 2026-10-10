package uk.sigma_co.neoforge.event;

import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.neoforge.event.entity.living.MobEffectEvent;
import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;
import net.neoforged.neoforge.network.registration.PayloadRegistrar;
import uk.sigma_co.Gatecrash;
import uk.sigma_co.neoforge.client.entity.BlindsideProjectileModel;
import uk.sigma_co.neoforge.mob_effect.DimensionalDriftEffect;
import uk.sigma_co.neoforge.networking.BlindData;
import uk.sigma_co.neoforge.networking.ClientPayloadHandler;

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
    public static void register(RegisterPayloadHandlersEvent event) {
        final PayloadRegistrar registrar = event.registrar("1");
        registrar.playToClient(
                BlindData.TYPE,
                BlindData.STREAM_CODEC,
                ClientPayloadHandler::handleDataOnMain
        );
    }
}
