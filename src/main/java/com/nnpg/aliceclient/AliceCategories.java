package com.nnpg.aliceclient;

import com.nnpg.aliceclient.core.module.Category;
import com.nnpg.aliceclient.core.module.Modules;
import java.util.List;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
public final class AliceCategories {
   public static final Category MISC_CATEGORY = new Category("Miscc", new ItemStack(Items.COMPASS));
   public static final Category SEX_CATEGORY = new Category("Sex", new ItemStack(Items.RED_BED));
   public static final Category FAKE_CATEGORY = new Category("Fake", new ItemStack(Items.PLAYER_HEAD));
   public static final Category VISUAL_CATEGORY = new Category("Visual ALC", new ItemStack(Items.AMETHYST_SHARD));
   public static final List<Category> ALL = List.of(MISC_CATEGORY, SEX_CATEGORY, VISUAL_CATEGORY);
private AliceCategories() {
   }

   public static void pp$ff2fbf99$registerAll(Modules var0) {
      for (Category var2 : ALL) {
         var0.addCategory(var2);
      }
   }

}
