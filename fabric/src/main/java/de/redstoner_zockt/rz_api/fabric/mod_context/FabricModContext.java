package de.redstoner_zockt.rz_api.fabric.mod_context;

import de.redstoner_zockt.rz_api.common.mod_context.IModContext;
import de.redstoner_zockt.rz_api.common.register.Entry;
import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;

import java.util.List;
import java.util.function.Supplier;

public class FabricModContext implements IModContext {
    private final String modId;

    public FabricModContext(String modId) {
        this.modId = modId;
    }

    @Override
    public String modId() {
        return modId;
    }

    @Override
    public <T> void register(List<Entry<T>> entries, ResourceKey<? extends Registry<T>> registryKey) {
        Registry<T> registry = (Registry<T>) BuiltInRegistries.REGISTRY.get(registryKey.location());
        if (registry == null) {
            throw new IllegalArgumentException("can not find passed in registry make sure the registry exists in BuiltInRegistries");
        }
        for (Entry<T> entry : entries) {
            T val = Registry.register(registry, entry.id(), entry.create());
            entry.bind(val);
        }
    }

    @Override
    public <T extends LivingEntity> void registerAttributes(Supplier<? extends EntityType<T>> type, Supplier<AttributeSupplier.Builder> attributes) {
        FabricDefaultAttributeRegistry.register(type.get(), attributes.get());
    }

    @Override
    public <T extends Entity> void registerEntityRenderer(Supplier<? extends EntityType<T>> type, EntityRendererProvider<T> renderer) {
        EntityRendererRegistry.register(type.get(), renderer);
    }
}
