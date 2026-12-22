package de.redstoner_zockt.rz_api.common.event;

import java.util.ArrayList;
import java.util.List;

public class Event<T> {
    protected final InvokerFactory<T> invokerFactory;
    protected List<T> listeners;

    private Event(InvokerFactory<T> invokerFactory) {
        this.invokerFactory = invokerFactory;
        this.listeners = new ArrayList<>();
    }

    public T invoker() {
        return invokerFactory.fromListeners(listeners);
    }

    public void register(T listener) {
        listeners.add(listener);
    }

    protected static class EventBuilder {
        public static <T> Event<T> build(InvokerFactory<T> invokerFactory) {
            return new Event<>(invokerFactory);
        }
    }
}
