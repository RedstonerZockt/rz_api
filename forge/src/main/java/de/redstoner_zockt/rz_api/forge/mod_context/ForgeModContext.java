package de.redstoner_zockt.rz_api.forge.mod_context;

import de.redstoner_zockt.rz_api.common.mod_context.IModContext;
import de.redstoner_zockt.rz_api.common.register.Entry;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.core.Registry;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.event.entity.EntityAttributeCreationEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.registries.RegisterEvent;

import java.util.List;
import java.util.function.Supplier;

public class ForgeModContext implements IModContext {
    private final String modId;
    private final IEventBus modBus;

    public ForgeModContext(String modId, FMLJavaModLoadingContext loadingContext) {
        this.modId = modId;
        this.modBus = loadingContext.getModEventBus();
    }

    @Override
    public String modId() {
        return modId;
    }

    @Override
    public <T> void register(List<Entry<T>> entries, ResourceKey<? extends Registry<T>> registryKey) {
        modBus.addListener((RegisterEvent event) ->
                event.register(registryKey, helper -> {
                    for (Entry<T> entry : entries) {
                        T value = entry.create();
                        helper.register(entry.id(), value);
                        entry.bind(value);
                    }
                })
        );
    }

    @Override
    public <T extends LivingEntity> void registerAttributes(Supplier<? extends EntityType<T>> type, Supplier<AttributeSupplier.Builder> attributes) {
        modBus.addListener((EntityAttributeCreationEvent event) ->
                event.put(type.get(), attributes.get().build()));
    }

    @Override
    public <T extends Entity> void registerEntityRenderer(Supplier<? extends EntityType<T>> type, EntityRendererProvider<T> renderer) {
        modBus.addListener((EntityRenderersEvent.RegisterRenderers event) ->
                event.registerEntityRenderer(type.get(), renderer));
    }
}
