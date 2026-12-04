package com.nnpg.aliceclient.access.b;

import java.util.Map;
import java.util.Map.Entry;
import net.minecraft.block.Block;
import net.minecraft.block.Blocks;
import net.minecraft.item.Item;
import net.minecraft.item.Items;

public final class mY {
   private static final Map<Block, Item> a;

   private mY() {
   }

   static {
      Entry[] var10000 = new Entry[6];
      var10000[0] = Map.entry(Blocks.KELP_PLANT, Items.KELP);
      var10000[1] = Map.entry(Blocks.CAVE_VINES_PLANT, Items.GLOW_BERRIES);
      var10000[2] = Map.entry(Blocks.TWISTING_VINES_PLANT, Items.TWISTING_VINES);
      var10000[3] = Map.entry(Blocks.WEEPING_VINES_PLANT, Items.WEEPING_VINES);
      var10000[4] = Map.entry(Blocks.BAMBOO_SAPLING, Items.BAMBOO);
      var10000[5] = Map.entry(Blocks.TALL_SEAGRASS, Items.SEAGRASS);
      a = Map.ofEntries(var10000);
   }
}
