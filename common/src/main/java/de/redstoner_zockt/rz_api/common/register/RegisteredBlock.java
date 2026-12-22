package de.redstoner_zockt.rz_api.common.register;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.Block;

import java.util.function.Supplier;

public class RegisteredBlock<T extends Block> implements IdentifiableSupplier<T>, ItemLike {
    private final ResourceLocation id;
    private final Supplier<T> block;
    private final Supplier<BlockItem> item;

    public RegisteredBlock(IdentifiableSupplier<T> block, Supplier<BlockItem> item) {
        this.id = block.id();
        this.block = block;
        this.item = item;
    }

    @Override
    public ResourceLocation id() {
        return id;
    }

    @Override
    public T get() {
        return block.get();
    }

    @Override
    public Item asItem() {
        return item.get();
    }
}
