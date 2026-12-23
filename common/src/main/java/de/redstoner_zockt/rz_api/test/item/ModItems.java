package de.redstoner_zockt.rz_api.test.item;

import de.redstoner_zockt.rz_api.common.mod_context.IModContext;
import de.redstoner_zockt.rz_api.common.register.Register;
import de.redstoner_zockt.rz_api.common.register.RegisteredItem;
import de.redstoner_zockt.rz_api.test.TestMod;
import net.minecraft.world.item.Item;

public class ModItems {
    public static final Register.Items ITEMS = Register.createItems(TestMod.MOD_ID);

    public static final RegisteredItem<Item> TEST_ITEM = ITEMS.register("test_item", Item::new);

    public static void register(IModContext modContext) {
        ITEMS.register(modContext);
    }
}
