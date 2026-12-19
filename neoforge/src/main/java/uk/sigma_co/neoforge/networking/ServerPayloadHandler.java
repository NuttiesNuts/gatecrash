package uk.sigma_co.neoforge.networking;

import net.neoforged.neoforge.network.handling.IPayloadContext;
import top.theillusivec4.curios.api.CuriosApi;
import uk.sigma_co.neoforge.item.GatecrashItems;

public class ServerPayloadHandler {
    public static void handleDataOnMain(final KeybindPressData data, final IPayloadContext context) {
        context.enqueueWork(() -> {
            var player = context.player();

            CuriosApi.getCuriosInventory(player).ifPresent(curiosInventory -> {
                curiosInventory.findFirstCurio(GatecrashItems.MASK.asItem()).ifPresent(item -> {
                    if (data.ability().equals("clone")){
                        //spawn clone
                        System.out.println("spawn clone");
                    }
                    else if (data.ability().equals("gatecrash")) {
                        //spawn teleport thingamajig
                    }
                    else if (data.ability().equals("rift")) {
                        //give rift effect
                        System.out.println("rift");
                    }
                });
            });
        });
    }
}
