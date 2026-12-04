package com.nnpg.aliceclient.access.b;

import java.util.function.LongSupplier;

public final class nZ {
   private final float a;
   private final LongSupplier b;
   private float c;
   private long d;
   private boolean e;

   public nZ(float var1) {
      this(var1, System::nanoTime);
   }

   public nZ(float var1, LongSupplier var2) {
      this.a = var1;
      this.b = var2;
   }

   public float a(float var1) {
      int var5 = -1117411991;
      var5 = pL.b(var5, 1477246940);
      switch (var5) {
         case 320153180:
         default:
            long var2 = this.b.getAsLong();
            if (!this.e) {
               var5 = Math.max(
                     Math.max(-2102665193, 1745088592) - (851807487), -373112518
                  )
                  ^ -1366014232;
            } else {
               var5 = 306713561;
               var5 = pL.a(var5, -41203986);
            }

            switch (var5) {
               case -1683348041:
                  throw null;
               case -1683348040:
                  float var4 = Math.min(
                     Float.intBitsToFloat(1036831949), (float)(var2 - this.d) / Float.intBitsToFloat(1315859240)
                  );
                  this.d = var2;
                  this.c = nv.a(this.c, var1, this.a, var4);
                  return this.c;
               case -1683348039:
               default:
                  this.e = (boolean)(1);
                  this.d = var2;
                  this.c = var1;
                  return this.c;
            }
         case 320153181:
            throw null;
      }
   }

   public void b(float var1) {
      this.c = var1;
      this.d = this.b.getAsLong();
      this.e = (boolean)(1);
   }

   public float c() {
      return this.c;
   }
}
