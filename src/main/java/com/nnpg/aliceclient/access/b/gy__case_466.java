package com.nnpg.aliceclient.access.b;

import java.util.Arrays;

public final class gy {
   public float[] a = new float[32];
   public int b;

   private gy() {
   }

   public void a(float var1, float var2) {
      int var3 = 407718850;
      var3 = V.c(var3, -243264298);

      while (true) {
         switch (var3) {
            case -2020893999:
               throw null;
            case -2020893998:
               float[] var10000 = this.a;
               int var10001 = this.b;
               this.b += 1;
               var10000[var10001] = var1;
               var10000 = this.a;
               var10001 = this.b;
               this.b += 1;
               var10000[var10001] = var2;
               return;
            case -2020893997:
            default:
               if (this.b + 2 > this.a.length) {
                  var3 = -1447928258;
                  var3 = V.a(var3, -1368327526);
               } else {
                  var3 = -1752979374 - -1673830833 + -1941745457;
               }
               break;
            case -2020893996:
               this.a = Arrays.copyOf(this.a, this.a.length * 2);
               var3 = -1752979374;
               var3 = V.b(var3, -1256270789);
         }
      }
   }

   public float[] b() {
      return Arrays.copyOf(this.a, this.b);
   }
}
