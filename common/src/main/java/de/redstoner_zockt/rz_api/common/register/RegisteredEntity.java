package de.redstoner_zockt.rz_api.common.register;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;

import java.util.function.Supplier;

public class RegisteredEntity<T extends Entity> implements IdentifiableSupplier<EntityType<T>> {
    ResourceLocation id;
    Supplier<EntityType<T>> entity;

    public RegisteredEntity(IdentifiableSupplier<EntityType<T>> entity) {
        this.entity = entity;
        this.id = entity.id();
    }

    @Override
    public ResourceLocation id() {
        return id;
    }

    @Override
    public EntityType<T> get() {
        return entity.get();
    }
}
