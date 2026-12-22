package de.redstoner_zockt.rz_api.common.register;

import net.minecraft.resources.ResourceLocation;

import java.util.function.Supplier;

public interface IdentifiableSupplier<T> extends Supplier<T> {
    ResourceLocation id();
}
