package com.gregtechceu.gtceu.core;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;

public interface IExtendedAnalogSignalQueryable {

    boolean hasAnalogOutputSignal(BlockState state, Level level, BlockPos pos);
}
