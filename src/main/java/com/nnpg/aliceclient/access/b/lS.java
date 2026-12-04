package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.modules.GrimCombatCoordinator;

public final class lS extends Exception {
   private static final long a = 1L;
   private final int b;
   private final String c;
   private final Long d;

   public lS(String var1, int var2, String var3, Long var4, Throwable var5) {
      super(var1, var5);
      this.b = var2;
      this.c = var3;
      this.d = var4;
   }

   public static lS a(String var0, Throwable var1) {
      return new lS(var0, 0, null, null, var1);
   }

   public int b() {
      return this.b;
   }

   public String c() {
      return this.c;
   }

   public Long d() {
      return this.d;
   }

   public boolean e() {
      int var1 = Math.max(
            Math.max((-1946575136) * (734230023), 2076263271) * (-2020857105),
            1280321741
         )
         - 473299243;

      while (true) {
         int var10000;
         switch (var1) {
            case 1335548413:
               GrimCombatCoordinator.pp$2ef9c39d$managedSlotSendInProgress();
               return (boolean)(0);
            case 1335548414:
            default:
               if (this.b == 0) {
                  var1 = 1709913423;
                  var1 = cQ.c(var1, -1752752351);
               } else {
                  var1 = -370816549;
                  var1 = cQ.b(var1, 1107413848);
               }
               continue;
            case 1335548415:
               var10000 = 0;
               var1 = (-1022975313)
                     + (938649542)
                     + 1341647423
                     - (-279798017)
                     + (-100076621)
                  ^ 566473739;
               break;
            case 1335548416:
               var10000 = 1;
               var1 = -1022975313;
               var1 = cQ.d(var1, 1776080619);
         }

         while (true) {
            switch (var1) {
               case 1952726370:
                  hE.a();
                  GrimCombatCoordinator.claimCleanExternalInventoryEpoch();
                  var1 = 980636270;
                  var1 = cQ.a(var1, 1335897376);
                  break;
               case 1952726371:
               default:
                  return (boolean)var10000;
            }
         }
      }
   }
}
