package de.redstoner_zockt.rz_api.test;

import de.redstoner_zockt.rz_api.common.Constants;
import de.redstoner_zockt.rz_api.common.mod_context.IModContext;
import de.redstoner_zockt.rz_api.test.block.ModBlocks;
import de.redstoner_zockt.rz_api.test.entity.ModEntities;
import de.redstoner_zockt.rz_api.test.item.ModCreativeModeTabs;
import de.redstoner_zockt.rz_api.test.item.ModItems;

public class TestMod {
    public static final String MOD_ID = Constants.MOD_ID;

    public static void init(IModContext modContext) {
        ModItems.register(modContext);
        ModBlocks.register(modContext);

        ModCreativeModeTabs.register(modContext);

        ModEntities.register(modContext);
    }
}
