package de.redstoner_zockt.rz_api.common.register;

import net.minecraft.resources.ResourceLocation;

import java.util.function.Supplier;

public final class Entry<T> implements IdentifiableSupplier<T> {
    private final ResourceLocation id;
    private final Supplier<? extends T> factory;
    private T value;

    public Entry(ResourceLocation id, Supplier<? extends T> factory) {
        this.id = id;
        this.factory = factory;
    }

    public static <T> Entry<T> create(ResourceLocation id, Supplier<? extends T> factory) {
        return new Entry<>(id, factory);
    }

    public static <T> Entry<T> create(String namespace, String path, Supplier<? extends T> factory) {
        return new Entry<>(ResourceLocation.fromNamespaceAndPath(namespace, path), factory);
    }

    public T create() {
        return factory.get();
    }

    public void bind(T value) {
        this.value = value;
    }

    @Override
    public T get() {
        if (value == null) throw new IllegalStateException(id + " is not registered yet");
        return value;
    }

    @Override
    public ResourceLocation id() {
        return id;
    }
}