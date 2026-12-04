package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.modules.autobuild.SchematicWork;
import net.minecraft.block.BlockState;

@FunctionalInterface
public interface qF {
   SchematicWork classify(BlockState var1, BlockState var2, SchematicWork var3);
}
