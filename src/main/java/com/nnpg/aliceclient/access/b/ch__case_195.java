package com.nnpg.aliceclient.access.b;

public record ch(int y, int remaining, int placed, int ready, int fetch, int missing, boolean unknown) {
   private final int a;
   private final int b;
   private final int c;
   private final int d;
   private final int e;
   private final int f;
   private final boolean g;
public ch(int y, int remaining, int placed, int ready, int fetch, int missing, boolean unknown) {
      this.a = y;
      this.b = remaining;
      this.c = placed;
      this.d = ready;
      this.e = fetch;
      this.f = missing;
      this.g = unknown;
   }

   public boolean a() {
      int var1 = (-443348957 * 1270465777 ^ -1571291719) + -1562022315;

      while (true) {
         int var10000;
         switch (var1) {
            case 344782747:
               if (!this.g) {
                  var1 = -973872996;
                  var1 = mW.b(var1, -2064639910);
               } else {
                  var1 = 44794083;
                  var1 = mW.a(var1, -909801347);
               }
               continue;
            case 344782748:
               var10000 = 0;
               var1 = -28108134;
               var1 = mW.d(var1, -268586057);
               break;
            case 344782749:
               var10000 = 1;
               var1 = -28108134;
               var1 = mW.c(var1, -467016498);
               break;
            case 344782750:
               throw null;
            case 344782751:
            default:
               if (this.b == 0) {
                  var1 = 474820342 - 762113673 ^ -93538314;
               } else {
                  var1 = ((44794083) - -393104756 ^ 1456673261) / 5
                     ^ 467087812;
               }
               continue;
         }

         switch (var1) {
            case 1037738276:
               dz.t(
                  Double.longBitsToDouble(Long.parseUnsignedLong("70e0kbsved0c5", 32) ^ 3466668212478181765L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("24v5a7t79ho6b", 32) ^ 2485048283279974603L),
                  0
               );
            case 1037738275:
            default:
               return (boolean)var10000;
         }
      }
   }

   public double b() {
      return kM.A(this.c, this.b);
   }

   public int c() {
      return this.a;
   }

   public int d() {
      return this.b;
   }

   public int e() {
      return this.c;
   }

   public int f() {
      return this.d;
   }

   public int g() {
      return this.e;
   }

   public int h() {
      return this.f;
   }

   public boolean i() {
      return this.g;
   }

}
