package de.redstoner_zockt.rz_api;

import de.redstoner_zockt.rz_api.common.CommonClass;
import de.redstoner_zockt.rz_api.common.Constants;
import de.redstoner_zockt.rz_api.common.mod_context.IClientModContext;
import de.redstoner_zockt.rz_api.common.mod_context.IModContext;
import de.redstoner_zockt.rz_api.neo_forge.mod_context.NeoForgeClientModContext;
import de.redstoner_zockt.rz_api.neo_forge.mod_context.NeoForgeModContext;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;

@Mod(RZApi.MOD_ID)
public class RZApi {
    public static final String MOD_ID = Constants.MOD_ID;

    public RZApi(IEventBus bus) {
        IModContext modContext = new NeoForgeModContext(MOD_ID, bus);
        IClientModContext clientModContext = new NeoForgeClientModContext(MOD_ID, bus);
        CommonClass.init(modContext, clientModContext);
    }
}
