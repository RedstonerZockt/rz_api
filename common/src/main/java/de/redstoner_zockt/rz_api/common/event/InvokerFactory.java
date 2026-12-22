package de.redstoner_zockt.rz_api.common.event;

import java.util.List;

public interface InvokerFactory<T> {
    T fromListeners(List<T> listeners);
}
