package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.core.module.ModuleGate;

public final class gj implements ModuleGate {
   private final boolean a;
   private volatile boolean b;
   private volatile long c;
public gj() {
      this((boolean)((int)-757751790L ^ true));
   }

   public gj(boolean var1) {
      this.a = var1;
   }

   @Override
   public boolean isOpen() {
      int var1 = -1939393844;
      var1 = aE.h(var1, -1007304909);

      while (true) {
         int var10000;
         switch (var1) {
            case 190279524:
            default:
               if (this.b) {
                  var1 = -1992684221;
                  var1 = aE.b(var1, 1203023762);
               } else {
                  var1 = -1901863288;
                  var1 = aE.a(var1, -310065988);
               }
               continue;
            case 190279525:
               iu.Q(Double.longBitsToDouble(Long.parseUnsignedLong("e8tvl1g7pp84v", 32) ^ 6600013211085086879L));
               sk.f(9, 2);
               return (boolean)(1);
            case 190279526:
               return (boolean)(0);
            case 190279527:
               var10000 = 0;
               var1 = Math.max(
                     (-608503160) * -835892883 / (7), -329355982
                  )
                  - -758674338;
               break;
            case 190279528:
               if (dk.a()) {
                  var1 = Math.max(-720794177, 453470032) - (263190503);
               } else {
                  var1 = 1699437479;
                  var1 = aE.d(var1, 151462481);
               }
               continue;
            case 190279529:
               if (dk.d()) {
                  var1 = -610890927;
                  var1 = aE.f(var1, -1612894720);
               } else {
                  var1 = 1699437479;
                  var1 = aE.e(var1, -1010969320);
               }
               continue;
            case 190279530:
               if (System.nanoTime() - this.c >= (Long.parseUnsignedLong("c0hg9unt4f61o", 32) ^ -4591971817987008456L)) {
                  var1 = (-1901863288 / (2) ^ -414441578) / 6
                     + (100474009);
               } else {
                  var1 = Math.max(((-1359406690) - -1033586844) / (16), 276966715)
                        / (12)
                     + (167198972);
               }
               continue;
            case 190279531:
               if (this.a) {
                  var1 = 146452628;
                  var1 = aE.c(var1, -1940759807);
               } else {
                  var1 = (-610890927 - 1994740518 ^ 1220204742 ^ 284035670)
                     - (831421263);
               }
               continue;
            case 190279532:
               var10000 = 1;
               var1 = -608503160;
               var1 = aE.g(var1, -2104390771);
         }

         switch (var1) {
            case 974282654:
            default:
               return (boolean)var10000;
            case 974282655:
               rp.A(12);
               eT.z(-5, 11, -1);
               return jI.a();
         }
      }
   }

   public void a(long var1) {
      this.c = var1;
      this.b = (boolean)(1);
   }

   public void b() {
      this.b = (boolean)(0);
   }

}
