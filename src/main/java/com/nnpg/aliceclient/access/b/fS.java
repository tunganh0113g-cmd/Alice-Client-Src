package com.nnpg.aliceclient.access.b;

public enum fS {
   a,
   b,
   c;

   private static String[] e = new String[3];

   static {
      gyoWBrFP6COB3bra();
   }

   private static String _xVnbgvcbRbHc59S/* $VF was: 0xVnbgvcbRbHc59S */(char[] var0, long var1, int var3) {
      int var4 = -611876576 ^ var3;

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

   private static void gyoWBrFP6COB3bra() {
      e[0] = _xVnbgvcbRbHc59S/* $VF was: 0xVnbgvcbRbHc59S */(new char[]{'颎', '\ud810', 'ﺇ', '\u000b', '\uf0d7', '踊', '螯'}, 42212L, -1465399820);
      e[1] = _xVnbgvcbRbHc59S/* $VF was: 0xVnbgvcbRbHc59S */(new char[]{'〈', '꺄', '䭡', '㿖', '蠚', '\ue3a2'}, 84819L, -1026118547);
      e[2] = _xVnbgvcbRbHc59S/* $VF was: 0xVnbgvcbRbHc59S */(new char[]{'鱩', '쌝', '鍅', '鱲', '茼', '\udc06'}, 42410L, 1277940088);
   }
}
