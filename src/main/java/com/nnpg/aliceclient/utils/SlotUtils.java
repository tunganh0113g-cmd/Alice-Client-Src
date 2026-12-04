package com.nnpg.aliceclient.utils;

import com.nnpg.aliceclient.access.b.G;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.ingame.CreativeInventoryScreen;
import net.minecraft.client.gui.screen.ingame.CreativeInventoryScreen.CreativeScreenHandler;
import net.minecraft.screen.AnvilScreenHandler;
import net.minecraft.screen.BeaconScreenHandler;
import net.minecraft.screen.BlastFurnaceScreenHandler;
import net.minecraft.screen.BrewingStandScreenHandler;
import net.minecraft.screen.CartographyTableScreenHandler;
import net.minecraft.screen.CrafterScreenHandler;
import net.minecraft.screen.CraftingScreenHandler;
import net.minecraft.screen.EnchantmentScreenHandler;
import net.minecraft.screen.FurnaceScreenHandler;
import net.minecraft.screen.Generic3x3ContainerScreenHandler;
import net.minecraft.screen.GenericContainerScreenHandler;
import net.minecraft.screen.GrindstoneScreenHandler;
import net.minecraft.screen.HopperScreenHandler;
import net.minecraft.screen.LoomScreenHandler;
import net.minecraft.screen.MerchantScreenHandler;
import net.minecraft.screen.PlayerScreenHandler;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.screen.ShulkerBoxScreenHandler;
import net.minecraft.screen.SmithingScreenHandler;
import net.minecraft.screen.SmokerScreenHandler;
import net.minecraft.screen.StonecutterScreenHandler;

public final class SlotUtils {
   public static final int HOTBAR_START = 0;
   public static final int HOTBAR_END = 8;
   public static final int MAIN_START = 9;
   public static final int MAIN_END = 35;
   public static final int ARMOR_START = 36;
   public static final int ARMOR_END = 39;
   public static final int OFFHAND = 40;
   private static final int PLAYER_SCREEN_SLOTS = 9;
   private static final int MAIN_BLOCK_SIZE = 27;
   private static final int OFFHAND_SCREEN_ID = 45;
   private static final int HEAD_SCREEN_ID = 5;

   private SlotUtils() {
   }

   public static int indexToId(int var0) {
      MinecraftClient var1 = MinecraftClient.getInstance();
      if (var1 != null && var1.player != null) {
         ScreenHandler var2 = var1.player.currentScreenHandler;
         if (var2 instanceof PlayerScreenHandler) {
            Integer var8 = G.j(0, 0, false, var0);
            return var8 != null ? var8 : survivalIdJava(var0);
         }

         if (!(var2 instanceof CreativeScreenHandler)) {
            int var7 = containerKindOf(var2);
            int var10 = var7 == 2 ? ((GenericContainerScreenHandler)var2).getRows() : 0;
            Integer var11 = G.j(var7, var10, false, var0);
            if (var11 != null) {
               return var11;
            }

            int var6 = ownSlotsOfJava(var7, var10);
            return var6 < 0 ? -1 : containerIdJava(var6, var0);
         } else {
            boolean var3 = var1.currentScreen instanceof CreativeInventoryScreen var4 && var4.isInventoryTabSelected();
            Integer var9 = G.j(1, 0, var3, var0);
            if (var9 != null) {
               return var9;
            } else {
               return var3 ? survivalIdJava(var0) : -1;
            }
         }
      } else {
         return -1;
      }
   }

   public static int[] indicesToIdsBatch(int[] var0) {
      if (!G.c(var0)) {
         return null;
      }

      MinecraftClient var1 = MinecraftClient.getInstance();
      if (var1 != null && var1.player != null) {
         ScreenHandler var10 = var1.player.currentScreenHandler;
         int var4 = 0;
         boolean var5 = false;
         int var11;
         if (var10 instanceof PlayerScreenHandler) {
            var11 = 0;
         } else if (var10 instanceof CreativeScreenHandler) {
            var11 = 1;
            var5 = var1.currentScreen instanceof CreativeInventoryScreen var6 && var6.isInventoryTabSelected();
         } else {
            var11 = containerKindOf(var10);
            if (var11 == 2) {
               var4 = ((GenericContainerScreenHandler)var10).getRows();
            }
         }

         int[] var12 = G.k(var11, var4, var5, var0);
         if (var12 != null) {
            return var12;
         }

         int[] var13 = new int[var0.length];
         if (var11 != 0) {
            if (var11 == 1) {
               for (int var15 = 0; var15 < var0.length; var15++) {
                  var13[var15] = var5 ? survivalIdJava(var0[var15]) : -1;
               }

               return var13;
            } else {
               int var14 = ownSlotsOfJava(var11, var4);

               for (int var9 = 0; var9 < var0.length; var9++) {
                  var13[var9] = var14 < 0 ? -1 : containerIdJava(var14, var0[var9]);
               }

               return var13;
            }
         } else {
            for (int var8 = 0; var8 < var0.length; var8++) {
               var13[var8] = survivalIdJava(var0[var8]);
            }

            return var13;
         }
      } else {
         int[] var2 = new int[var0.length];

         for (int var3 = 0; var3 < var2.length; var3++) {
            var2[var3] = -1;
         }

         return var2;
      }
   }

   public static boolean isHotbar(int var0) {
      Boolean var1 = G.d(var0);
      return var1 != null ? var1 : isHotbarJava(var0);
   }

   public static boolean isMain(int var0) {
      Boolean var1 = G.e(var0);
      return var1 != null ? var1 : isMainJava(var0);
   }

   public static boolean isArmor(int var0) {
      Boolean var1 = G.f(var0);
      return var1 != null ? var1 : isArmorJava(var0);
   }

   public static int pp$5e1649ef$survivalId(int var0) {
      Integer var1 = G.g(var0);
      return var1 != null ? var1 : survivalIdJava(var0);
   }

   public static int pp$5e1649ef$containerId(int var0, int var1) {
      Integer var2 = G.h(var0, var1);
      return var2 != null ? var2 : containerIdJava(var0, var1);
   }

   private static int ownSlotsOf(ScreenHandler var0) {
      int var1 = containerKindOf(var0);
      int var2 = var1 == 2 ? ((GenericContainerScreenHandler)var0).getRows() : 0;
      Integer var3 = G.i(var1, var2);
      return var3 != null ? var3 : ownSlotsOfJava(var1, var2);
   }

   private static int containerKindOf(ScreenHandler var0) {
      if (var0 instanceof GenericContainerScreenHandler) {
         return 2;
      } else if (var0 instanceof ShulkerBoxScreenHandler) {
         return 3;
      } else if (var0 instanceof CraftingScreenHandler) {
         return 4;
      } else if (var0 instanceof FurnaceScreenHandler) {
         return 5;
      } else if (var0 instanceof BlastFurnaceScreenHandler) {
         return 6;
      } else if (var0 instanceof SmokerScreenHandler) {
         return 7;
      } else if (var0 instanceof Generic3x3ContainerScreenHandler) {
         return 8;
      } else if (var0 instanceof CrafterScreenHandler) {
         return 9;
      } else if (var0 instanceof EnchantmentScreenHandler) {
         return 10;
      } else if (var0 instanceof StonecutterScreenHandler) {
         return 11;
      } else if (var0 instanceof BrewingStandScreenHandler) {
         return 12;
      } else if (var0 instanceof HopperScreenHandler) {
         return 13;
      } else if (var0 instanceof MerchantScreenHandler) {
         return 14;
      } else if (var0 instanceof AnvilScreenHandler) {
         return 15;
      } else if (var0 instanceof CartographyTableScreenHandler) {
         return 16;
      } else if (var0 instanceof GrindstoneScreenHandler) {
         return 17;
      } else if (var0 instanceof LoomScreenHandler) {
         return 18;
      } else if (var0 instanceof SmithingScreenHandler) {
         return 19;
      } else {
         return var0 instanceof BeaconScreenHandler ? 20 : -1;
      }
   }

   private static boolean isHotbarJava(int var0) {
      return var0 >= 0 && var0 <= 8;
   }

   private static boolean isMainJava(int var0) {
      return var0 >= 9 && var0 <= 35;
   }

   private static boolean isArmorJava(int var0) {
      return var0 >= 36 && var0 <= 39;
   }

   private static int survivalIdJava(int var0) {
      if (isArmorJava(var0)) {
         return 5 + (39 - var0);
      } else {
         return var0 == 40 ? 45 : containerIdJava(9, var0);
      }
   }

   private static int containerIdJava(int var0, int var1) {
      if (isHotbarJava(var1)) {
         return var0 + 27 + var1;
      } else {
         return isMainJava(var1) ? var0 + (var1 - 9) : -1;
      }
   }

   private static int ownSlotsOfJava(int var0, int var1) {
      return switch (var0) {
         case 2 -> var1 * 9;
         case 3 -> 27;
         case 4 -> 10;
         case 5, 6, 7 -> 3;
         case 8, 9 -> 9;
         case 10, 11 -> 2;
         case 12, 13 -> 5;
         case 14, 15, 16, 17 -> 3;
         case 18, 19 -> 4;
         case 20 -> 1;
         default -> -1;
      };
   }
}
