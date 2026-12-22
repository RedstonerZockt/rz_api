package de.redstoner_zockt.rz_api.neo_forge.mod_context;

import de.redstoner_zockt.rz_api.common.mod_context.IClientModContext;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;

import java.util.function.Supplier;

public class NeoForgeClientModContext implements IClientModContext {
    private final String modId;
    private final IEventBus modBus;

    public NeoForgeClientModContext(String modId, IEventBus modBus) {
        this.modId = modId;
        this.modBus = modBus;
    }

    @Override
    public String modId() {
        return modId;
    }

    @Override
    public <T extends Entity> void registerEntityRenderer(Supplier<EntityType<T>> type, EntityRendererProvider<T> renderer) {
        modBus.addListener((EntityRenderersEvent.RegisterRenderers event) ->
                event.registerEntityRenderer(type.get(), renderer));
    }
}
