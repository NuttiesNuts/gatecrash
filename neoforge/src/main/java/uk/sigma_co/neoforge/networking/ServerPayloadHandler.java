package uk.sigma_co.neoforge.networking;

import net.minecraft.world.effect.MobEffectInstance;
import net.neoforged.neoforge.network.handling.IPayloadContext;
import top.theillusivec4.curios.api.CuriosApi;
import uk.sigma_co.neoforge.entity.CloneEntity;
import uk.sigma_co.neoforge.entity.GatecrashEntities;
import uk.sigma_co.neoforge.item.GatecrashItems;
import uk.sigma_co.neoforge.mob_effect.GatecrashEffects;

public class ServerPayloadHandler {
    public static void handleDataOnMain(final KeybindPressData data, final IPayloadContext context) {
        context.enqueueWork(() -> {
            var player = context.player();
            var level = context.player().level();

            CuriosApi.getCuriosInventory(player).ifPresent(curiosInventory -> {
                curiosInventory.findFirstCurio(GatecrashItems.MASK.asItem()).ifPresent(item -> {
                    if (data.ability().equals("clone")){
                        CloneEntity entity = new CloneEntity(GatecrashEntities.CLONE.get(), level, player.getX(), player.getY(), player.getZ(), player);
                        level.addFreshEntity(entity);
                    }
                    else if (data.ability().equals("gatecrash")) {
                        //spawn teleport thingamajig
                    }
                    else if (data.ability().equals("rift")) {
                        MobEffectInstance instance = new MobEffectInstance(GatecrashEffects.DIMENSIONAL_DRIFT, 500, 0, false, false, true);
                        if (!player.hasEffect(GatecrashEffects.DIMENSIONAL_DRIFT)) {
                            player.addEffect(instance);
                        }
                    }
                });
            });
        });
    }
}
