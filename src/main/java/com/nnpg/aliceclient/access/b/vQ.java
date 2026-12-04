package com.nnpg.aliceclient.access.b;

import net.minecraft.block.BlockState;
import net.minecraft.client.MinecraftClient;
import net.minecraft.item.Item;
import net.minecraft.util.math.BlockPos;

public interface vQ {
   boolean fluid(BlockState var1);

   Item item(MinecraftClient var1, BlockPos var2, BlockState var3, BlockState var4, BlockState var5);
}
