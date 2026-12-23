package de.redstoner_zockt.rz_api.test.item;

import de.redstoner_zockt.rz_api.common.mod_context.IModContext;
import de.redstoner_zockt.rz_api.common.register.Register;
import de.redstoner_zockt.rz_api.test.TestMod;
import de.redstoner_zockt.rz_api.test.block.ModBlocks;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;

import java.util.function.Supplier;

public class ModCreativeModeTabs {
    public static final Register.CreativeModeTabs CREATIVE_MODE_TABS = Register.createCreativeModeTabs(TestMod.MOD_ID);

    public static final Supplier<CreativeModeTab> TEST_TAB = CREATIVE_MODE_TABS.register("test_tab", builder ->
            builder.icon(() -> new ItemStack(ModItems.TEST_ITEM)).title(Component.literal("test tab"))
                    .noScrollBar().displayItems((parameters, output) -> {
                        output.accept(ModItems.TEST_ITEM);
                        output.accept(ModBlocks.TEST_BLOCK);
                    })
    );

    public static void register(IModContext modContext) {
        CREATIVE_MODE_TABS.register(modContext);
    }
}
