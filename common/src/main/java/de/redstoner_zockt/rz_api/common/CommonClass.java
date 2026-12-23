package de.redstoner_zockt.rz_api.common;

import de.redstoner_zockt.rz_api.common.mod_context.IModContext;
import de.redstoner_zockt.rz_api.test.TestMod;

public class CommonClass {
    public static void init(IModContext modContext) {
        if (Constants.TEST_MODE) {
            TestMod.init(modContext);
        }
    }
}
