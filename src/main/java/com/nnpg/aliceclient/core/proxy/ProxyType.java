package com.nnpg.aliceclient.core.proxy;

import java.util.Locale;
import java.util.Optional;
public enum ProxyType {
   SOCKS4,
   SOCKS5;

   @GeneratedField
   private static String[] elyWJJpjeWnHxIMl = new String[2];

   public static Optional<ProxyType> parse(String var0) {
      if (var0 == null) {
         return Optional.empty();
      }

      String var1 = var0.strip().toUpperCase(Locale.ROOT);

      for (ProxyType var5 : values()) {
         if (var5.name().equals(var1)) {
            return Optional.of(var5);
         }
      }

      return Optional.empty();
   }

   static {
      VKI9oGljq4doGuE4();
   }

   @GeneratedMethod
   private static String _gL53h0jDBOiJg6v/* $VF was: 2gL53h0jDBOiJg6v */(char[] var0, long var1, int var3) {
      int var4 = 946568102 ^ var3;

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

   @GeneratedMethod
   private static void VKI9oGljq4doGuE4() {
      elyWJJpjeWnHxIMl[0] = _gL53h0jDBOiJg6v/* $VF was: 2gL53h0jDBOiJg6v */(new char[]{'腻', '胲', 'ᢐ', '糤', '\ud837', '㾉'}, 67019L, -775354868);
      elyWJJpjeWnHxIMl[1] = _gL53h0jDBOiJg6v/* $VF was: 2gL53h0jDBOiJg6v */(new char[]{'॑', '廪', '鸹', '᩼', '䩷', 'ర'}, 91406L, -1050727374);
   }
}
