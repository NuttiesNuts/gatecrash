package uk.sigma_co.neoforge.event;

import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.living.MobEffectEvent;
import uk.sigma_co.Gatecrash;
import uk.sigma_co.neoforge.mob_effect.DimensionalDriftEffect;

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
}
