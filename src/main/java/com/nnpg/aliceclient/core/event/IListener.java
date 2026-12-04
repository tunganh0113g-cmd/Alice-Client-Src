package com.nnpg.aliceclient.core.event;

import com.nnpg.aliceclient.access.b.iy;
public interface IListener {
   @GeneratedField
   String[] R61p1cI7Gr8DJala = new String[3];

   Class<?> getTarget();

   int getPriority();

   void call(Object var1);

   default String getName() {
      return this.getClass().getName() + R61p1cI7Gr8DJala[0] + iy.e(this.getTarget()) + R61p1cI7Gr8DJala[1] + this.getPriority() + R61p1cI7Gr8DJala[2];
   }

   static {
      LYDP2O9e46FOQ9j3();
   }

   @GeneratedMethod
   static String xGwtSUzUCirmF6Bh(char[] var0, long var1, int var3) {
      int var4 = 115694356 ^ var3;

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
   static void LYDP2O9e46FOQ9j3() {
      R61p1cI7Gr8DJala[0] = xGwtSUzUCirmF6Bh(new char[]{'\udf27'}, 77552L, -699569716);
      R61p1cI7Gr8DJala[1] = xGwtSUzUCirmF6Bh(new char[]{'\uef50'}, 75236L, 251133968);
      R61p1cI7Gr8DJala[2] = xGwtSUzUCirmF6Bh(new char[]{'ᬦ'}, 62150L, 1310185145);
   }
}
