package de.redstoner_zockt.rz_api.common.register;

import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;

public class EntityRegisterContext<T extends Entity> {
    private final Class<T> clazz;
    private EntityRendererProvider<T> rendererProvider;
    private AttributeSupplier.Builder attributeSupplierBuilder;

    private EntityRegisterContext(Class<T> clazz) {
        this.clazz = clazz;
    }

    public EntityRendererProvider<T> getRendererProvider() {
        return rendererProvider;
    }

    public AttributeSupplier.Builder getAttributeSupplierBuilder() {
        return attributeSupplierBuilder;
    }

    public Class<T> getEntityClass() {
        return clazz;
    }

    public static <T extends Entity> Builder<T> builder(Class<T> clazz) {
        return new Builder<>(clazz);
    }

    public static <T extends Entity> EntityRegisterContext<T> empty(Class<T> clazz) {
        return builder(clazz).build();
    }

    public static class Builder<T extends Entity> {
        private final EntityRegisterContext<T> context;

        private Builder(Class<T> clazz) {
            this.context = new EntityRegisterContext<>(clazz);
        }

        public Builder<T> renderer(EntityRendererProvider<T> rendererProvider) {
            this.context.rendererProvider = rendererProvider;
            return this;
        }

        public Builder<T> attributes(AttributeSupplier.Builder attributeSupplierBuilder) {
            this.context.attributeSupplierBuilder = attributeSupplierBuilder;
            return this;
        }

        public Builder<T> rendererAndAttributes(EntityRendererProvider<T> rendererProvider, AttributeSupplier.Builder attributeSupplierBuilder) {
            return this.renderer(rendererProvider).attributes(attributeSupplierBuilder);
        }

        public EntityRegisterContext<T> build() {
            return context;
        }
    }
}
