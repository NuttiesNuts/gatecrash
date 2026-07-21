package uk.sigma_co.neoforge.event;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.neoforge.event.entity.living.LivingEvent;
import net.neoforged.neoforge.event.entity.living.MobEffectEvent;
import uk.sigma_co.Gatecrash;
import uk.sigma_co.neoforge.client.entity.BlindsideProjectileModel;
import uk.sigma_co.neoforge.mob_effect.DimensionalDriftEffect;
import uk.sigma_co.neoforge.rendering.FragmentPostProcessor;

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
    public static void onJump(LivingEvent.LivingJumpEvent event){
        LivingEntity entity = event.getEntity();
        Level level = entity.level();
        if (entity instanceof Player player){
            //FragmentPostProcessor.INSTANCE.trigger(1.5F);
        }
    }

    @SubscribeEvent
    public static void registerLayers(EntityRenderersEvent.RegisterLayerDefinitions event) {
        event.registerLayerDefinition(BlindsideProjectileModel.LAYER_LOCATION, BlindsideProjectileModel::createBodyLayer);
    }
}
