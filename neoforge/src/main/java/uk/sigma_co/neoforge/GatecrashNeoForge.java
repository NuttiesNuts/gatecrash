package uk.sigma_co.neoforge;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;

import uk.sigma_co.Gatecrash;
import uk.sigma_co.neoforge.entity.GatecrashEntities;
import uk.sigma_co.neoforge.item.GatecrashItems;
import uk.sigma_co.neoforge.mob_effect.GatecrashEffects;

@Mod(Gatecrash.MOD_ID)
public final class GatecrashNeoForge {
    public GatecrashNeoForge(IEventBus eventBus, ModContainer modContainer) {
        Gatecrash.init();

        GatecrashItems.register(eventBus);
        GatecrashEntities.register(eventBus);
        GatecrashEffects.register(eventBus);
    }
}
