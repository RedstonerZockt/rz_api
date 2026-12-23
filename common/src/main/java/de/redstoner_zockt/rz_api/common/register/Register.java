package de.redstoner_zockt.rz_api.common.register;

import com.mojang.serialization.Codec;
import de.redstoner_zockt.rz_api.common.mod_context.IModContext;
import de.redstoner_zockt.rz_api.common.util.SupplierUtils;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.core.Registry;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.function.Supplier;
import java.util.function.UnaryOperator;

public class Register<T> {
    protected final ResourceKey<? extends Registry<T>> registry;
    protected String modId;
    protected List<Entry<? extends T>> entries;

    protected void add(Entry<? extends T> entry) {
        entries.add(entry);
    }

    private Register(String modId, ResourceKey<? extends Registry<T>> registry) {
        this.registry = registry;
        this.modId = modId;
        this.entries = new ArrayList<>();
    }

    public <I extends T> IdentifiableSupplier<I> register(String id, Supplier<I> factory) {
        Entry<I> entry = Entry.create(modId, id, factory);
        add(entry);
        return entry;
    }

    @SuppressWarnings("unchecked")
    public void register(IModContext modContext) {
        List<Entry<T>> newEntries = entries.stream().map(entry -> (Entry<T>) entry).toList();
        modContext.register(newEntries, registry);
    }

    public static <T> Register<T> create(String modId, ResourceKey<? extends Registry<T>> registry) {
        return new Register<>(modId, registry);
    }

    public static Items createItems(String modId) {
        return new Items(modId);
    }

    public static Blocks createBlocks(String modId) {
        return new Blocks(modId);
    }

    public static DataComponentTypes createDataComponentTypes(String modId) {
        return new DataComponentTypes(modId);
    }

    public static CreativeModeTabs createCreativeModeTabs(String modId) {
        return new CreativeModeTabs(modId);
    }

    public static Entities createEntities(String modId) {
        return new Entities(modId);
    }

    public static SoundEvents createSoundEvents(String modId) {
        return new SoundEvents(modId);
    }

    public static class Items extends Register<Item> {
        private Items(String modId) {
            super(modId, Registries.ITEM);
        }

        public <T extends Item> RegisteredItem<T> register(String id, Supplier<T> factory) {
            Entry<T> entry = Entry.create(modId, id, factory);
            add(entry);
            return new RegisteredItem<>(entry);
        }

        public <T extends Item> RegisteredItem<T> register(String id, Function<Item.Properties, T> factory) {
            return register(id, SupplierUtils.fromFunction(factory, Item.Properties::new));
        }
    }

    public static class DataComponentTypes extends Register<DataComponentType<?>> {
        public DataComponentTypes(String modId) {
            super(modId, Registries.DATA_COMPONENT_TYPE);
        }

        public <T> IdentifiableSupplier<DataComponentType<T>> register(String id, UnaryOperator<DataComponentType.Builder<T>> builderOperator) {
            Entry<DataComponentType<T>> entry = Entry.create(modId, id, () -> builderOperator.apply(DataComponentType.builder()).build());
            add(entry);
            return entry;
        }

        public <T> IdentifiableSupplier<DataComponentType<T>> register(String id, Codec<T> codec) {
            return register(id, builder -> builder.persistent(codec));
        }
    }

    public static class Blocks extends Register<Block> {
        private final Items items;

        private Blocks(String modId) {
            super(modId, Registries.BLOCK);
            this.items = new Items(modId);
        }

        public <T extends Block> RegisteredBlock<T> register(String id, Supplier<T> block, Item.Properties itemProperties) {
            Entry<T> entry = Entry.create(modId, id, block);
            add(entry);
            Item.Properties itemPropertiesNonNull = itemProperties == null ? new Item.Properties() : itemProperties;
            Supplier<BlockItem> itemEntry =  items.register(id, () -> new BlockItem(entry.get(), itemPropertiesNonNull));
            return new RegisteredBlock<>(entry, itemEntry);
        }

        public <T extends Block> RegisteredBlock<T> register(String id, Supplier<T> block) {
            return register(id, block, null);
        }

        public <T extends Block> RegisteredBlock<T> register(String id, Function<BlockBehaviour.Properties, T> block, Item.Properties itemProperties) {
            return register(id, SupplierUtils.fromFunction(block, BlockBehaviour.Properties::of), itemProperties);
        }

        public <T extends Block> RegisteredBlock<T> register(String id, Function<BlockBehaviour.Properties, T> block) {
            return register(id, block, null);
        }

        @Override
        public void register(IModContext modContext) {
            super.register(modContext);
            items.register(modContext);
        }
    }

    public static class CreativeModeTabs extends Register<CreativeModeTab> {
        private CreativeModeTabs(String modId) {
            super(modId, Registries.CREATIVE_MODE_TAB);
        }

        public IdentifiableSupplier<CreativeModeTab> register(String id, UnaryOperator<CreativeModeTab.Builder> tabBuilder) {
            Supplier<CreativeModeTab> tab = tabBuilder.apply(CreativeModeTab.builder(CreativeModeTab.Row.TOP, 0))::build;
            return register(id, tab);
        }
    }

    public static class Entities extends Register<EntityType<?>> {
        private Map<ResourceLocation, EntityRegisterContext<? extends Entity>> contextMap;

        private Entities(String modId) {
            super(modId, Registries.ENTITY_TYPE);
        }

        public <T extends Entity> IdentifiableSupplier<EntityType<T>> register(String id, EntityType.EntityFactory<T> factory, MobCategory category,
                                                                               UnaryOperator<EntityType.Builder<T>> builder, EntityRegisterContext<T> context) {
            Supplier<EntityType<T>> entityType = () -> builder.apply(EntityType.Builder.of(factory, category)).build(id);
            contextMap.put(ResourceLocation.fromNamespaceAndPath(modId, id), context);
            return register(id, entityType);
        }

        public <T extends Entity> IdentifiableSupplier<EntityType<T>> register(String id, EntityType.EntityFactory<T> factory, MobCategory category, EntityRegisterContext<T> context) {
            return register(id, factory, category, UnaryOperator.identity(), context);
        }

        public <T extends LivingEntity> void registerAttributes(IModContext modContext, Supplier<? extends EntityType<T>> type, Supplier<AttributeSupplier.Builder> attributes) {
            modContext.registerAttributes(type, attributes);
        }

        public <T extends LivingEntity> void registerEntityRenderer(IModContext clientModContext, Supplier<? extends EntityType<T>> type, EntityRendererProvider<T> renderer) {
            clientModContext.registerEntityRenderer(type, renderer);
        }

        @Override
        public void register(IModContext modContext) {
            super.register(modContext);
            for (Entry<? extends EntityType<?>> entry : entries) {
                ResourceLocation id = entry.id();
                EntityRegisterContext<? extends Entity> context = contextMap.get(id);
                registerWithContextAbstract(modContext, entry, context);
            }
        }

        @SuppressWarnings("unchecked")
        private <T extends LivingEntity> void registerWithContextAbstract(IModContext modContext, Entry<? extends EntityType<?>> entry, EntityRegisterContext<? extends Entity> context) {
            registerWithContext(modContext, (Entry<EntityType<T>>) entry, (EntityRegisterContext<T>) context);
        }

        private <T extends LivingEntity> void registerWithContext(IModContext modContext, Entry<EntityType<T>> entry, EntityRegisterContext<T> context) {
            if (context.getAttributeSupplierBuilder() != null) {
                registerAttributes(modContext, entry, context::getAttributeSupplierBuilder);
            }
            if (context.getRendererProvider() != null) {
                registerEntityRenderer(modContext, entry, context.getRendererProvider());
            }
        }
    }

    public static class SoundEvents extends Register<SoundEvent> {
        private SoundEvents(String modId) {
            super(modId, Registries.SOUND_EVENT);
        }
    }
}
