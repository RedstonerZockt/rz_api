package de.redstoner_zockt.rz_api.common.event.custom;

import de.redstoner_zockt.rz_api.common.event.Event;
import de.redstoner_zockt.rz_api.common.event.EventFactory;
import net.minecraft.client.Minecraft;

public class ClientRuntimeEvents {
    public static final Event<ClientRuntimeListener> ON_SART = EventFactory.create(listeners -> client -> {
        for (ClientRuntimeListener listener : listeners) {
            listener.onEvent(client);
        }
    });

    public static final Event<ClientRuntimeListener> ON_CLOSE = EventFactory.create(listeners -> client -> {
        for (ClientRuntimeListener listener : listeners) {
            listener.onEvent(client);
        }
    });

    public interface ClientRuntimeListener {
        void onEvent(Minecraft client);
    }
}