package uk.sigma_co.neoforge;

import net.neoforged.fml.common.Mod;

import uk.sigma_co.Gatecrash;

@Mod(Gatecrash.MOD_ID)
public final class GatecrashNeoForge {
    public GatecrashNeoForge() {
        // Run our common setup.
        Gatecrash.init();
    }
}
