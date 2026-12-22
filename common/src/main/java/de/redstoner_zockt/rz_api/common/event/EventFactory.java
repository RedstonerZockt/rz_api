package de.redstoner_zockt.rz_api.common.event;

public class EventFactory {
    public static <T> Event<T> create(InvokerFactory<T> invokerFactory) {
        return Event.EventBuilder.build(invokerFactory);
    }
}
