package de.redstoner_zockt.rz_api;

import de.redstoner_zockt.rz_api.common.CommonClass;
import de.redstoner_zockt.rz_api.common.Constants;
import de.redstoner_zockt.rz_api.common.mod_context.IClientModContext;
import de.redstoner_zockt.rz_api.common.mod_context.IModContext;
import de.redstoner_zockt.rz_api.forge.mod_context.ForgeClientModContext;
import de.redstoner_zockt.rz_api.forge.mod_context.ForgeModContext;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;

@Mod(RZApi.MOD_ID)
public class RZApi {
    public static final String MOD_ID = Constants.MOD_ID;

    public RZApi(FMLJavaModLoadingContext context) {
        IModContext modContext = new ForgeModContext(MOD_ID, context);
        IClientModContext clientModContext = new ForgeClientModContext(MOD_ID, context);
        CommonClass.init(modContext, clientModContext);
    }
}
