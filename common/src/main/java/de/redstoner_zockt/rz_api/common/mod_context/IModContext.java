package de.redstoner_zockt.rz_api.common.mod_context;

import de.redstoner_zockt.rz_api.common.register.Entry;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.core.Registry;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;

import java.util.List;
import java.util.function.Supplier;

public interface IModContext {
    String modId();
    <T> void register(List<Entry<T>> entries, ResourceKey<? extends Registry<T>> registryKey);
    <T extends LivingEntity> void registerAttributes(Supplier<? extends EntityType<T>> type, Supplier<AttributeSupplier.Builder> attributes);
    <T extends Entity> void registerEntityRenderer(Supplier<? extends EntityType<T>> type, EntityRendererProvider<T> renderer);
}