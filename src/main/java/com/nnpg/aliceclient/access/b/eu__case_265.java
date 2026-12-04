package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.modules.autobuild.SchematicWork;
import net.minecraft.block.BlockState;
import net.minecraft.util.math.BlockPos;

@FunctionalInterface
public interface eu {
   SchematicWork apply(BlockState var1, BlockState var2, BlockPos var3, SchematicWork var4, boolean var5, boolean var6);
}
