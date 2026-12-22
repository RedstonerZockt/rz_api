package de.redstoner_zockt.rz_api;

import de.redstoner_zockt.rz_api.common.CommonClass;
import de.redstoner_zockt.rz_api.common.Constants;
import de.redstoner_zockt.rz_api.common.mod_context.IClientModContext;
import de.redstoner_zockt.rz_api.common.mod_context.IModContext;
import de.redstoner_zockt.rz_api.fabric.mod_context.FabricClientModContext;
import de.redstoner_zockt.rz_api.fabric.mod_context.FabricModContext;
import net.fabricmc.api.ModInitializer;

public class RZApi implements ModInitializer {
    public static final String MOD_ID = Constants.MOD_ID;

    @Override
    public void onInitialize() {
        IModContext modContext = new FabricModContext(MOD_ID);
        IClientModContext clientModContext = new FabricClientModContext(MOD_ID);
        CommonClass.init(modContext, clientModContext);
    }
}
