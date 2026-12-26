package net.supermctea.herbaldelight.block;

import net.minecraft.world.level.block.StairBlock;
import net.minecraft.world.level.block.state.BlockState;

import java.util.function.Supplier;

public class ModStairBlock extends StairBlock {

    protected ModStairBlock(Supplier<BlockState> baseState, Properties properties) {
        super(baseState.get(), properties);
    }
}
