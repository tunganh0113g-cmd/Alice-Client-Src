package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.core.module.Category;
import com.nnpg.aliceclient.core.module.Modules;
import java.util.Iterator;
import java.util.List;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;

public final class lH {
   public static final Category a = new Category("Combat", new ItemStack(Items.IRON_SWORD));
   public static final Category b = new Category("Player", new ItemStack(Items.ARMOR_STAND));
   public static final Category c = new Category("Movement", new ItemStack(Items.FEATHER));
   public static final Category d = new Category("Render", new ItemStack(Items.SPYGLASS));
   public static final Category e = new Category("World", new ItemStack(Items.GRASS_BLOCK));
   public static final Category f = new Category("Misc", new ItemStack(Items.LAVA_BUCKET));
   public static final List<Category> g = List.of(a, b, c, d, e, f);
private lH() {
   }

   public static void a(Modules var0) {
      int var3 = 655093803 * -2025538125
         - (-246628551)
         + 658663117
         - (-1916810561);
      switch (var3) {
         case 1045072357:
            throw null;
         case 1045072358:
         default:
            Iterator var1 = g.iterator();
            var3 = Math.max(1425283836 - (614442741), -3483883) ^ -547324811;

            while (true) {
               switch (var3) {
                  case -281802638:
                  default:
                     if (var1.hasNext()) {
                        var3 = (1043436554 / 6 ^ 1825100640)
                           + -2002862937;
                     } else {
                        var3 = 1027063370 + 1672467399 ^ 1339267685;
                     }
                     break;
                  case -281802637:
                     Category var2 = (Category)var1.next();
                     var0.addCategory(var2);
                     var3 = Math.max((1425283836) - 614442741, -3483883)
                        ^ -547324811;
                     break;
                  case -281802636:
                     return;
                  case -281802635:
                     return;
               }
            }
      }
   }

}
