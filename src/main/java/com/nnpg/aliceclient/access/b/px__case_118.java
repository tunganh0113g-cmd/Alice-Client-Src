package com.nnpg.aliceclient.access.b;

public enum px {
   a,
   b;

   private static String[] d = new String[2];

   static {
      fF7yW1czggqBAovS();
   }

   private static String _W9gFiLW2OTTZ22o/* $VF was: 0W9gFiLW2OTTZ22o */(char[] var0, long var1, int var3) {
      int var4 = 1224439548 ^ var3;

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

   private static void fF7yW1czggqBAovS() {
      d[0] = _W9gFiLW2OTTZ22o/* $VF was: 0W9gFiLW2OTTZ22o */(new char[]{'䛋', '䶐', '̰', '毚', '⌑', '㢉', '⛧'}, 66282L, -2019039381);
      d[1] = _W9gFiLW2OTTZ22o/* $VF was: 0W9gFiLW2OTTZ22o */(new char[]{'̂', '嶬', '鵷', 'ⱒ', 'ꃸ', '␁', '\uf53a', '奎', '紼', '펓'}, 71530L, -1403252905);
   }
}
