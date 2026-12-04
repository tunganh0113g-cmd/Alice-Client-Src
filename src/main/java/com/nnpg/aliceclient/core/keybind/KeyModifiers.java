package com.nnpg.aliceclient.core.keybind;

public final class KeyModifiers {
   private KeyModifiers() {
   }

   public static int bitOf(int var0) {
      return switch (var0) {
         case 340, 344 -> 1;
         case 341, 345 -> 2;
         case 342, 346 -> 4;
         case 343, 347 -> 8;
         default -> 0;
      };
   }

   public static int normalize(int var0, int var1, int var2) {
      int var3 = bitOf(var0);
      if (var1 == 1) {
         return var2 | var3;
      } else {
         return var1 == 0 ? var2 & ~var3 : var2;
      }
   }
}
