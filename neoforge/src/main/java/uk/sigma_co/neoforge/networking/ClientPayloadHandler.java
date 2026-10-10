package uk.sigma_co.neoforge.networking;

import net.neoforged.neoforge.network.handling.IPayloadContext;
import uk.sigma_co.neoforge.rendering.FragmentPostProcessor;

public class ClientPayloadHandler {

    public static void handleDataOnMain(final BlindData data, final IPayloadContext context) {
        // Blind these mfs
        FragmentPostProcessor.INSTANCE.trigger(data.time());
    }
}
