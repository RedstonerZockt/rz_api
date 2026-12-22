package de.redstoner_zockt.rz_api.forge.mod_context;

import de.redstoner_zockt.rz_api.common.mod_context.IClientModContext;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;

import java.util.function.Supplier;

public class ForgeClientModContext implements IClientModContext {
    private final String modId;
    private final IEventBus modBus;

    public ForgeClientModContext(String modId, FMLJavaModLoadingContext loadingContext) {
        this.modId = modId;
        this.modBus = loadingContext.getModEventBus();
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
