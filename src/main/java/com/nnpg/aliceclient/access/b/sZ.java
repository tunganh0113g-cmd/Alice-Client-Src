package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.core.module.Modules;
import com.nnpg.aliceclient.modules.GrimCombatCoordinator;
import java.util.List;
import java.util.function.BooleanSupplier;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.network.packet.c2s.play.PlayerActionC2SPacket;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;

public final class sZ {
   public static final double a = 0.05;
public static float[] a(float var0, float var1, boolean var2) {
      return hP.h(var0, var1, var2);
   }

   private sZ() {
   }

   public static Vec3d b(float var0, float var1) {
      return hP.a(var0, var1);
   }

   public static boolean c(Vec3d var0, float var1, float var2, Box var3, double var4) {
      return hP.b(var0, var1, var2, var3, var4);
   }

   public static boolean d(Vec3d var0, float var1, float var2, double var3, Box... var5) {
      return hP.c(var0, var1, var2, var3, var5);
   }

   public static float e(Vec3d var0, float var1, Box var2, double var3) {
      return hP.d(var0, var1, var2, var3);
   }

   public static float f(Vec3d var0, float var1, double var2, float var4, float var5, Box... var6) {
      return hP.e(var0, var1, var2, var4, var5, var6);
   }

   public static boolean g(Vec3d var0, float var1, Box var2) {
      return hP.f(var0, var1, var2);
   }

   public static float h(Vec3d var0, Vec3d var1) {
      return hP.g(var0, var1);
   }

   public static Vec3d i(BlockPos var0, Direction var1) {
      return hP.j(var0, var1);
   }

   public static Vec3d j(BlockPos var0, Direction var1) {
      return hP.k(var0, var1);
   }

   public static boolean k(Vec3d var0, BlockPos var1, Direction var2) {
      return hP.l(var0, var1, var2);
   }

   public static boolean l(Vec3d var0, BlockPos var1, double var2) {
      return hP.m(var0, var1, var2);
   }

   public static boolean m(BlockPos var0) {
      return new fF().p(var0);
   }

   public static boolean n(BlockPos var0) {
      return new fF().q(var0);
   }

   public static boolean o(ItemStack var0) {
      return new fF().o(var0);
   }

   public static boolean p(Vec3d var0, BlockPos var1, Direction var2) {
      int var4 = 13813166;
      var4 = nT.x(var4, -167032623);
      ClientPlayerEntity var3;

      var4 = switch (var4) {
         case 471123137 -> throw null;
         default -> {
            var3 = MinecraftClient.getInstance().player;
            if (var3 == null) {
               var4 = -986636386;
               yield nT.t(var4, 761817526);
            } else {
               yield (((-174459467) - 824454450 ^ 213647832) - (70318065))
                     / 2
                  - (779246081);
            }
         }
      };

      int var10000;
      label43:
      while (true) {
         switch (var4) {
            case -1277555020:
               if (n(var1)) {
                  var4 = 859241047 / 16 - 1331257582;
               } else {
                  var4 = -1813239115;
                  var4 = nT.u(var4, -413329093);
               }
               break;
            case -1277555019:
               throw null;
            case -1277555018:
            default:
               return (boolean)((int)-502864576L ^ true);
            case -1277555017:
               if (k(var0, var1, var2)) {
                  var4 = Math.max(628367318 * (818132781), -755093501)
                     ^ 1274518564;
               } else {
                  var4 = -123918231 + -1153636785;
               }
               break;
            case -1277555016:
               var10000 = 0;
               var4 = 60379442;
               var4 = nT.w(var4, 1593951105);
               break label43;
            case -1277555015:
               var10000 = 1;
               var4 = 60379442;
               var4 = nT.v(var4, -385480576);
               break label43;
            case -1277555014:
               if (l(var0, var1, var3.getBlockInteractionRange())) {
                  var4 = 1602014904 / 13 + (-154767825)
                     ^ 1304740451;
               } else {
                  var4 = -123918231 + (-1153636785);
               }
         }
      }

      switch (var4) {
         case 1388243648:
            gn.m(1, (boolean)(0));
            kf.values();
            return hu.b();
         case 1388243649:
         default:
            return (boolean)var10000;
      }
   }

   public static boolean q(eg var0) {
      int var1 = (459318672) * (526752357) * (1730924837) / 16
         + (-1560272113);

      while (true) {
         int var10000;
         switch (var1) {
            case -1633366212:
               var10000 = 1;
               var1 = -1308922765;
               var1 = nT.o(var1, 631231504);
               break;
            case -1633366211:
               if (new fF().f(var0.a())) {
                  var1 = Math.max(
                        -1806223801 - 1512165194, 1944750522
                     )
                     - -716850562;
               } else {
                  var1 = 902434893;
                  var1 = nT.n(var1, 1619004017);
               }
               continue;
            case -1633366210:
               var10000 = 0;
               var1 = Math.max(-1308922765, 165691163) - (1292518590);
               break;
            case -1633366209:
               ua.w(
                  Double.longBitsToDouble(Long.parseUnsignedLong("82reuoo6fas8g", 32) ^ -4518835808887279344L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("3ktorjql1bgu7", 32) ^ 402821059945284551L),
                  (boolean)((int)-1247058699L ^ true)
               );
               aq.g(2);
               return (boolean)(0);
            case -1633366208:
            default:
               if (var0 != null) {
                  var1 = -726323989;
                  var1 = nT.m(var1, 874109422);
               } else {
                  var1 = 902434893;
                  var1 = nT.l(var1, 1710697213);
               }
               continue;
         }

         switch (var1) {
            case -1126827428:
               return (boolean)((int)1740839402L ^ true);
            case -1126827427:
            default:
               return (boolean)var10000;
         }
      }
   }

   public static boolean r(eg var0, BooleanSupplier var1) {
      int var2 = 1105386554;
      var2 = nT.s(var2, 193560125);

      while (true) {
         switch (var2) {
            case 529914071:
               fF var10000 = new fF();
               mA var10001 = var0.a();
               if (var1 == null) {
                  var2 = ((1409094859 + 1285678238) / 15 - -2021920691)
                        * -568440107
                     - 1111907122;
               } else {
                  var2 = ((807463070) - 616468419 ^ -1710126810)
                        + (2064374320)
                        + -2077213027
                     ^ -353573321;
               }

               BooleanSupplier var10002;
               switch (var2) {
                  case 2051214587:
                     return tM.n(
                        9,
                        11,
                        2,
                        0,
                        13524,
                        Double.longBitsToDouble(Long.parseUnsignedLong("bi9k2tgsfn4ih", 32) ^ 492725160323551825L),
                        Double.longBitsToDouble(Long.parseUnsignedLong("ejl6eh2c6jf5f", 32) ^ 6207313272491326639L)
                     );
                  case 2051214588:
                  default:
                     var10002 = () -> (boolean)((int)1157715855L ^ true);
                     var2 = 2042767577;
                     var2 = nT.q(var2, 2133593812);
                     break;
                  case 2051214589:
                     var10002 = var1;
                     var2 = 2042767577;
                     var2 = nT.r(var2, -1071864900);
               }

               switch (var2) {
                  case -243787749:
                     oX.q(
                        1,
                        1,
                        15,
                        -1,
                        -1,
                        -1
                     );
                     bi.x(2);
                     return (boolean)(0);
                  case -243787748:
                  default:
                     return var10000.m(var10001, var10002);
               }
            case 529914072:
               eo.a();
               nu.n(
                  -1,
                  0,
                  2,
                  1,
                  0,
                  3,
                  7
               );
            case 529914070:
               return (boolean)(0);
            case 529914073:
         }

         if (var0 == null) {
            var2 = (Math.max(767455632, 139229765) ^ 539923565) + (302314201);
         } else {
            var2 = 685025918;
            var2 = nT.p(var2, -585468200);
         }
      }
   }

   public static List<BlockPos> s(eg var0, List<BlockPos> var1, int var2, BooleanSupplier var3) {
      int var4 = 1469389911;
      var4 = nT.g(var4, 285365929);

      while (true) {
         switch (var4) {
            case -1135222633:
               fF var10000 = new fF();
               mA var10001 = var0.a();
               if (var3 == null) {
                  var4 = Math.max(1038702044 / 3, 145639539)
                        * 926879127
                        / 8
                     - (621486952);
               } else {
                  var4 = 121650319;
                  var4 = nT.f(var4, -172667846);
               }

               BooleanSupplier var10004;
               label37:
               while (true) {
                  switch (var4) {
                     case -383362691:
                        var10004 = var3;
                        var4 = Math.max(
                              (65356999) * 247023979 ^ -188554698,
                              -1488675278
                           )
                           ^ -1840484708;
                        break label37;
                     case -383362690:
                     default:
                        var10004 = () -> (boolean)(1);
                        var4 = Math.max(
                              65356999 * 247023979 ^ -188554698, -1488675278
                           )
                           ^ -1840484708;
                        break label37;
                     case -383362689:
                        bi.r(-4, -1);
                        var4 = Math.max(-406288339, -2051885117)
                              - (-62822481)
                              + (269150151)
                           ^ -1951036357
                           ^ 1144935800;
                  }
               }

               while (true) {
                  switch (var4) {
                     case -239996281:
                     default:
                        return var10000.g(var10001, var1, var2, var10004);
                     case -239996280:
                        br.f(-1, (boolean)(0));
                        jT.r(31, 9, -1, 10);
                        var4 = Math.max(486340870, -133026082)
                           + (2073120566)
                           - -591216292
                           - -1086926699;
                  }
               }
            case -1135222632:
               return List.of();
            case -1135222631:
            default:
               if (var0 != null) {
                  var4 = 1870329733;
                  var4 = nT.d(var4, -457494726);
               } else {
                  var4 = Math.max(-232840013, -336707309) - 902382619;
               }
               break;
            case -1135222630:
               if (var1 == null) {
                  var4 = Math.max(-232840013, -336707309) - 902382619;
               } else {
                  var4 = -67760179;
                  var4 = nT.e(var4, 706956481);
               }
               break;
            case -1135222629:
               eU.b(
                  (boolean)(0),
                  (boolean)((int)-428939409L ^ true),
                  (boolean)(0),
                  (boolean)(1)
               );
               Modules.get();
               var4 = (-1653332038 + (64680924)) / (12) + -496909870
                  ^ -2094407143;
         }
      }
   }

   public static boolean t(ClientPlayerEntity var0) {
      return w.a(var0);
   }

   public static boolean u() {
      return w.b();
   }

   public static boolean v() {
      return GrimCombatCoordinator.claimCleanExternalInventoryEpoch();
   }

   public static boolean w() {
      return GrimCombatCoordinator.claimRotationFreeInventoryEpoch();
   }

   public static boolean x() {
      return GrimCombatCoordinator.claimLegacyInventoryEpoch(null);
   }

   public static void y() {
      GrimCombatCoordinator.releaseCleanExternalInventoryEpoch();
   }

   public static boolean z() {
      return GrimCombatCoordinator.pp$2ef9c39d$cleanInventoryWindowAvailable();
   }

   public static int A() {
      return GrimCombatCoordinator.sentClickSlotCount();
   }

   public static void B() {
      ba.c();
   }

   public static int C() {
      return GrimCombatCoordinator.observedServerSlot();
   }

   public static int D() {
      return GrimCombatCoordinator.lastSentSlotValue();
   }

   public static int E(int var0) {
      return GrimCombatCoordinator.pp$2ef9c39d$bridgeSlot(var0);
   }

   public static boolean F(int var0) {
      int var2 = Math.max(
            ((-1326457963) + (366788636)) * 423537731 + 355012592,
            263226473
         )
         - -1412820105;
      int var1;

      var2 = switch (var2) {
         case 1676046577 -> throw null;
         default -> {
            var1 = GrimCombatCoordinator.observedServerSlot();
            if (var1 != (-1)) {
               yield (1351180665 / 9 ^ -1480484317) - 393454638;
            } else {
               var2 = 1452198999;
               yield nT.a(var2, 536222954);
            }
         }
      };

      int var10000;
      label28:
      while (true) {
         switch (var2) {
            case -1749047391:
               mJ.c(
                  0,
                  2,
                  0,
                  0,
                  1,
                  5,
                  10,
                  2,
                  15
               );
               var2 = Math.max(1007091503 - (2015551386), -2008142202)
                  ^ 1845670650;
               break;
            case -1749047390:
               var10000 = 0;
               var2 = Math.max((-305902893) / 10, -1454338595) + -748447378;
               break label28;
            case -1749047389:
               var10000 = 1;
               var2 = Math.max(-305902893 / 10, -1454338595)
                  + (-748447378);
               break label28;
            case -1749047388:
            default:
               if (var1 == var0) {
                  var2 = 1452198999;
                  var2 = nT.c(var2, -2126669509);
               } else {
                  var2 = 1033647611;
                  var2 = nT.b(var2, 1812548615);
               }
         }
      }

      switch (var2) {
         case -779037668:
            gn.v(1);
            ct.j(
               2,
               1,
               1000,
               -1,
               1,
               10,
               1
            );
            return (boolean)((int)-190991838L ^ true);
         case -779037667:
         default:
            return (boolean)var10000;
      }
   }

   public static boolean G() {
      return GrimCombatCoordinator.serverLookKnown();
   }

   public static float H() {
      return GrimCombatCoordinator.serverYaw();
   }

   public static float I() {
      return GrimCombatCoordinator.serverPitch();
   }

   public static boolean J(float var0, float var1, float var2, float var3) {
      return GrimCombatCoordinator.sameLook(var0, var1, var2, var3);
   }

   public static boolean K() {
      return GrimCombatCoordinator.pp$2ef9c39d$externalActionAvailable();
   }

   public static boolean L() {
      return GrimCombatCoordinator.combatOwnsCurrentEpoch();
   }

   public static boolean M(PlayerActionC2SPacket var0, Runnable var1) {
      return GrimCombatCoordinator.sendMiningPacketPassthrough(var0, var1);
   }

   public static boolean N() {
      return GrimCombatCoordinator.emergencyOffhandCorrectionPending();
   }

   public static boolean O() {
      int var0 = (364280824) + -821725688 + (1934666905);

      while (true) {
         int var10000;
         switch (var0) {
            case 1477222037:
               if (GrimCombatCoordinator.emergencyOffhandCorrectionPending()) {
                  var0 = 1963318956;
                  var0 = nT.i(var0, 1956936042);
               } else {
                  var0 = (1448573849) + (874017761) ^ -765234720;
               }
               continue;
            case 1477222038:
               if (!GrimCombatCoordinator.combatOwnsCurrentEpoch()) {
                  var0 = 527537861;
                  var0 = nT.h(var0, 170339145);
               } else {
                  var0 = (1963318956) / 12
                     + (-163404145)
                     + (1218220710)
                     - -2052229570
                     - (1793434008);
               }
               continue;
            case 1477222039:
               throw null;
            case 1477222040:
               var10000 = 1;
               var0 = -4611390;
               var0 = nT.j(var0, -1573534112);
               break;
            case 1477222041:
            default:
               if (GrimCombatCoordinator.pp$2ef9c39d$externalActionAvailable()) {
                  var0 = Math.max(901025575, 377076285) * 1218014933
                     + -62916665
                     - (-341602382)
                     - (-2086885646);
               } else {
                  var0 = 1963318956 / 12
                     + -163404145
                     + 1218220710
                     - -2052229570
                     - (1793434008);
               }
               continue;
            case 1477222042:
               var10000 = 0;
               var0 = -4611390;
               var0 = nT.k(var0, -2020814412);
         }

         switch (var0) {
            case -1892677106:
               Y.a();
               return (boolean)((int)2128460587L ^ true);
            case -1892677105:
            default:
               return (boolean)var10000;
         }
      }
   }

   public static int P() {
      return GrimCombatCoordinator.sentActionCount();
   }

}
