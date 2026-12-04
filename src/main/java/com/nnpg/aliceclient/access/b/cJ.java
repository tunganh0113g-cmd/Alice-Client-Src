package com.nnpg.aliceclient.access.b;

public enum cJ {
   a,
   b;

   private static String[] d = new String[2];

   static {
      ToRV9nD1ujuQzncl();
   }

   private static String _bWETWY43DPdP86G/* $VF was: 7bWETWY43DPdP86G */(char[] var0, long var1, int var3) {
      int var4 = 1778234873 ^ var3;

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

   private static void ToRV9nD1ujuQzncl() {
      d[0] = _bWETWY43DPdP86G/* $VF was: 7bWETWY43DPdP86G */(new char[]{'⪺', '뇠', 'ꞁ', '箐', '纹', '葡'}, 79576L, -1447877723);
      d[1] = _bWETWY43DPdP86G/* $VF was: 7bWETWY43DPdP86G */(new char[]{'ፖ', '袾', '졷', '\udcbb'}, 71634L, 1847959605);
   }
}
