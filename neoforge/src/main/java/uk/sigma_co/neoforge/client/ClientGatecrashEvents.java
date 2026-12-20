package uk.sigma_co.neoforge.client;

import com.mojang.blaze3d.platform.InputConstants;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.entity.EntityRenderers;
import net.minecraft.world.entity.player.Player;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.neoforge.client.event.ClientTickEvent;
import net.neoforged.neoforge.client.event.RegisterKeyMappingsEvent;
import net.neoforged.neoforge.client.event.RenderPlayerEvent;
import net.neoforged.neoforge.client.settings.KeyConflictContext;
import net.neoforged.neoforge.common.util.Lazy;
import net.neoforged.neoforge.network.PacketDistributor;
import org.lwjgl.glfw.GLFW;
import team.lodestar.lodestone.modules.rendering.postprocess.PostProcessHandler;
import top.theillusivec4.curios.api.client.CuriosRendererRegistry;
import uk.sigma_co.Gatecrash;
import uk.sigma_co.neoforge.client.entity.BlindsideProjectileRenderer;
import uk.sigma_co.neoforge.client.entity.CloneDispatcherRenderer;
import uk.sigma_co.neoforge.entity.GatecrashEntities;
import uk.sigma_co.neoforge.item.GatecrashItems;
import uk.sigma_co.neoforge.mob_effect.GatecrashEffects;
import uk.sigma_co.neoforge.networking.KeybindPressData;
import uk.sigma_co.neoforge.rendering.CuriosRenderer;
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

        CuriosRendererRegistry.register(GatecrashItems.MASK.asItem(), CuriosRenderer::new);
    }

    static final String id = Gatecrash.MOD_ID;

    /// Keybinds
    public static final Lazy<KeyMapping> CLONE_MAPPING = Lazy.of(() -> new KeyMapping(
            "key." + id + ".clone",
            KeyConflictContext.IN_GAME,
            InputConstants.Type.KEYSYM, // Default mapping is on the keyboard
            GLFW.GLFW_KEY_X, // Default key
            "key.categories." + id + ".abilities" // Mapping will be in the custom category
    ));

    public static final Lazy<KeyMapping> DRIFT_MAPPING = Lazy.of(() -> new KeyMapping(
            "key." + id + ".drift",
            KeyConflictContext.IN_GAME,
            InputConstants.Type.KEYSYM, // Default mapping is on the keyboard
            GLFW.GLFW_KEY_R, // Default key
            "key.categories." + id + ".abilities" // Mapping will be in the custom category
    ));

    @SubscribeEvent
    public static void registerBindings(RegisterKeyMappingsEvent event) {
        event.register(CLONE_MAPPING.get());
        event.register(DRIFT_MAPPING.get());
    }

    @SubscribeEvent
    public static void onClientTick(ClientTickEvent.Post event) {
        while (CLONE_MAPPING.get().consumeClick()) {
            PacketDistributor.sendToServer(new KeybindPressData("clone"));
        }
        while (DRIFT_MAPPING.get().consumeClick()) {
            PacketDistributor.sendToServer(new KeybindPressData("rift"));
        }

        Player player = Minecraft.getInstance().player;
        boolean drifting = player != null && player.hasEffect(GatecrashEffects.DIMENSIONAL_DRIFT);
        // we drifting
        if (TintPostProcessor.INSTANCE.isActive() != drifting) {
            TintPostProcessor.INSTANCE.setActive(drifting);
        }
    }

    /*@SubscribeEvent
    public static void onRenderPlayer(RenderPlayerEvent.Pre event) {
        Player player = event.getEntity();
        if (player.hasEffect(GatecrashEffects.DIMENSIONAL_DRIFT)) {
            event.setCanceled(true);
        }
    }*/
}
