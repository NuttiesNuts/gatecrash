package uk.sigma_co.neoforge.client;

import net.minecraft.client.renderer.entity.EntityRenderers;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import team.lodestar.lodestone.modules.rendering.postprocess.PostProcessHandler;
import uk.sigma_co.Gatecrash;
import uk.sigma_co.neoforge.client.entity.BlindsideProjectileRenderer;
import uk.sigma_co.neoforge.client.entity.CloneDispatcherRenderer;
import uk.sigma_co.neoforge.client.entity.CloneModel;
import uk.sigma_co.neoforge.client.entity.CloneRenderer;
import uk.sigma_co.neoforge.entity.GatecrashEntities;
import uk.sigma_co.neoforge.rendering.FragmentPostProcessor;
import uk.sigma_co.neoforge.rendering.TintPostProcessor;

import java.awt.*;

@EventBusSubscriber(modid = Gatecrash.MOD_ID, value = Dist.CLIENT)
public class ClientGatecrashEvents {
    @SubscribeEvent
    public static void onClientSetup(FMLClientSetupEvent event) {
        PostProcessHandler.addInstance(TintPostProcessor.INSTANCE);
        PostProcessHandler.addInstance(FragmentPostProcessor.INSTANCE);

        EntityRenderers.register(GatecrashEntities.BLINDSIDE.get(), context -> new BlindsideProjectileRenderer(context, new Color(103,108,230), new Color(84,88,182)));
        EntityRenderers.register(GatecrashEntities.CLONE.get(), CloneDispatcherRenderer::new);
    }
}
