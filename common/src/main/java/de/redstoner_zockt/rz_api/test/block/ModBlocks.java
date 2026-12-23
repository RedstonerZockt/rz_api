package de.redstoner_zockt.rz_api.test.block;

import de.redstoner_zockt.rz_api.common.mod_context.IModContext;
import de.redstoner_zockt.rz_api.common.register.Register;
import de.redstoner_zockt.rz_api.common.register.RegisteredBlock;
import de.redstoner_zockt.rz_api.test.TestMod;
import net.minecraft.world.level.block.Block;

public class ModBlocks {
    public static final Register.Blocks BLOCKS = Register.createBlocks(TestMod.MOD_ID);

    public static final RegisteredBlock<Block> TEST_BLOCK = BLOCKS.register("test_block", Block::new);

    public static void register(IModContext modContext) {
        BLOCKS.register(modContext);
    }
}
