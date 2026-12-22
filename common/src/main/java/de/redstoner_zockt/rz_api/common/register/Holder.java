package de.redstoner_zockt.rz_api.common.register;

import java.util.function.Supplier;

public class Holder<T> implements Supplier<T> {
    T value;

    public static <T> Holder<T> create(T value) {
        return new Holder<>(value);
    }

    public static <T> Holder<T> create(Supplier<T> factory) {
        return new Holder<>(factory.get());
    }

    private Holder(T value) {
        this.value = value;
    }

    @Override
    public T get() {
        return value;
    }
}
