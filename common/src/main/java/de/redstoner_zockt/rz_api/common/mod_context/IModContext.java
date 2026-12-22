package de.redstoner_zockt.rz_api.common.mod_context;

import de.redstoner_zockt.rz_api.common.register.Entry;
import net.minecraft.core.Registry;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;

import java.util.List;
import java.util.function.Supplier;

public interface IModContext {
    String modId();
    <T, I extends T> void register(List<Entry<I>> entries, ResourceKey<? extends Registry<T>> registryKey);
    <T extends LivingEntity> void registerAttributes(Supplier<EntityType<T>> type, Supplier<AttributeSupplier.Builder> attributes);
}