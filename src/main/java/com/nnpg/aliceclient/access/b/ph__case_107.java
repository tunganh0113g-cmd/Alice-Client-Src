package com.nnpg.aliceclient.access.b;

public enum ph {
   a,
   b,
   c;

   private static String[] e = new String[3];

   static {
      JtByJoUgwgCn0nrX();
   }

   private static String _F7VsQ50l27WUVl1/* $VF was: 1F7VsQ50l27WUVl1 */(char[] var0, long var1, int var3) {
      int var4 = 1836959443 ^ var3;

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

   private static void JtByJoUgwgCn0nrX() {
      e[0] = _F7VsQ50l27WUVl1/* $VF was: 1F7VsQ50l27WUVl1 */(new char[]{'ꀆ', '贖', 'Ä', '晔', '㴚', '\ue577', '幇', '瘓', '㍍'}, 26348L, 606934017);
      e[1] = _F7VsQ50l27WUVl1/* $VF was: 1F7VsQ50l27WUVl1 */(new char[]{'➪', '\ue992', '줚', '墶', '뛰', '侈'}, 51617L, 2028271529);
      e[2] = _F7VsQ50l27WUVl1/* $VF was: 1F7VsQ50l27WUVl1 */(new char[]{'ᰙ', 'п', '罢'}, 31060L, 1309159227);
   }
}
