package de.redstoner_zockt.rz_api.test.entity;

import de.redstoner_zockt.rz_api.common.mod_context.IModContext;
import de.redstoner_zockt.rz_api.common.register.EntityRegisterContext;
import de.redstoner_zockt.rz_api.common.register.Register;
import de.redstoner_zockt.rz_api.common.register.RegisteredEntity;
import de.redstoner_zockt.rz_api.test.TestMod;
import net.minecraft.client.renderer.entity.CowRenderer;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.entity.animal.Cow;

public class ModEntities {
    public static final Register.Entities ENTITIES = Register.createEntities(TestMod.MOD_ID);

    public static final RegisteredEntity<Cow> NO_FIRE_COW = ENTITIES.register("no_fire_cow", Cow::new, MobCategory.MISC, EntityType.Builder::fireImmune,
            EntityRegisterContext.builder(Cow.class).rendererAndAttributes(CowRenderer::new, Cow.createAttributes()).build());

    public static void register(IModContext modContext) {
        ENTITIES.register(modContext);
    }
}
