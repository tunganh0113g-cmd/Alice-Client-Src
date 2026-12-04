package com.nnpg.aliceclient.access.b;

@FunctionalInterface
public interface sr {
   String[] a = new String[4];

   boolean allowed(int var1, int var2, int var3);

   default double penalty(int var1, int var2, int var3) {
      int var4 = 1237291815;
      var4 = bD.c(var4, -691871570);

      while (true) {
         double var10000;
         switch (var4) {
            case -212481173:
               wa.c(Long.parseUnsignedLong(a[2], 32) ^ -1680630631537239971L);
               mJ.i(
                  -2,
                  255,
                  5,
                  5,
                  64,
                  -6,
                  -1,
                  -3,
                  2
               );
               return Double.longBitsToDouble(Long.parseUnsignedLong(a[3], 32) ^ 7362529418149136611L);
            case -212481172:
            default:
               if (this.allowed(var1, var2, var3)) {
                  var4 = Math.max(
                        (53107745 - (1428291109) ^ 1174229740) / (3),
                        -422278963
                     )
                     - 100394051;
               } else {
                  var4 = -1315706802;
                  var4 = bD.a(var4, -1395037527);
               }
               continue;
            case -212481171:
               var10000 = Double.longBitsToDouble(Long.parseUnsignedLong(a[0], 32) ^ 8137642390229508534L);
               var4 = (Math.max(-628682708, 301474175) ^ 101692014) + (-447612732);
               break;
            case -212481170:
               var10000 = Double.longBitsToDouble(Long.parseUnsignedLong(a[1], 32) ^ 6955361950864083073L);
               var4 = -628682708;
               var4 = bD.b(var4, 519517194);
         }

         switch (var4) {
            case -45511723:
            default:
               return var10000;
            case -45511722:
               throw null;
         }
      }
   }

   default boolean launchAllowed(int var1, int var2, int var3) {
      return (boolean)(1);
   }

   static {
      _t2KYmLSv5dJaNeq/* $VF was: 6t2KYmLSv5dJaNeq */();
   }

   static String IdDq6g82V5sAregR(char[] var0, long var1, int var3) {
      int var4 = 1271284988 ^ var3;

      for (int var5 = 0; var5 < var0.length; var5++) {
         int var7 = var4 ^ (int)var1 ^ ~var5;
         int var8 = var7 ^ var3 - var5 * var0.length;
         var4 = -var8 * var3 | var5;
         var0[var5] = (char)(var0[var5] ^ var4);
         int var6 = var5 & 0xFF;
         var3 = var3 << var6 | var3 >>> -var6;
         var1 ^= var6;
      }

      return new String(var0);
   }

   static void _t2KYmLSv5dJaNeq/* $VF was: 6t2KYmLSv5dJaNeq */() {
      a[0] = IdDq6g82V5sAregR(new char[]{'츝', '酞', '埬', '앯', '핲', '\uf3d6', '䑃', '⧂', '鏸', '\ufdd0', '\udd11', '罛', '搁'}, 50692L, 925163514);
      a[1] = IdDq6g82V5sAregR(new char[]{'ﮨ', '\ueda0', '痎', '㖩', '㻔', 'Ⴖ', '绐', '홒', '埗', '\ufb3f', 'Ո', '嶟', '⏝'}, 82990L, 281728388);
      a[2] = IdDq6g82V5sAregR(new char[]{'陪', '响', '\uedc4', '遪', '潎', 'ｅ', '臏', '\udd0f', '㹡', '쳜', '됌', '쎩', '춃'}, 11510L, -1061627763);
      a[3] = IdDq6g82V5sAregR(new char[]{'䍰', 'ᄧ', '\ue064', '\ueac8', 'ꠁ', '鬋', '㤒', '⋄', '솁', '嬦', '醸', '턨', '\ufdce'}, 33154L, 1997262572);
   }
}
