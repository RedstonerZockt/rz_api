package de.redstoner_zockt.rz_api.forge.mod_context;

import de.redstoner_zockt.rz_api.common.mod_context.IModContext;
import de.redstoner_zockt.rz_api.common.register.Entry;
import de.redstoner_zockt.rz_api.common.register.Holder;
import net.minecraft.core.Registry;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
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
    public <T, I extends T> void register(List<Entry<I>> entries, ResourceKey<? extends Registry<T>> registryKey) {
        modBus.addListener((RegisterEvent event) ->
                event.register(registryKey, helper -> {
                    for (Entry<I> entry : entries) {
                        Holder<I> value = Holder.create(entry::create);
                        helper.register(entry.id(), value.get());
                        entry.bind(value.get());
                    }
                })
        );
    }

    @Override
    public <T extends LivingEntity> void registerAttributes(Supplier<EntityType<T>> type, Supplier<AttributeSupplier.Builder> attributes) {
        modBus.addListener((EntityAttributeCreationEvent event) ->
                event.put(type.get(), attributes.get().build()));
    }
}
