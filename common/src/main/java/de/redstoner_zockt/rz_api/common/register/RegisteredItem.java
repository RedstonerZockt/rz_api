package de.redstoner_zockt.rz_api.common.register;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.ItemLike;

import java.util.function.Supplier;

public class RegisteredItem<T extends Item> implements IdentifiableSupplier<T>, ItemLike {
    private final ResourceLocation id;
    private final Supplier<T> item;

    public RegisteredItem(IdentifiableSupplier<T> item) {
        this.id = item.id();
        this.item = item;
    }

    @Override
    public ResourceLocation id() {
        return id;
    }

    @Override
    public T get() {
        return item.get();
    }

    @Override
    public Item asItem() {
        return get();
    }
}
