package com.nnpg.aliceclient.access.b;

import com.mojang.authlib.GameProfile;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayNetworkHandler;
import net.minecraft.client.network.OtherClientPlayerEntity;
import net.minecraft.client.network.PlayerListEntry;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.player.PlayerInventory;

public class bf extends OtherClientPlayerEntity {
   public boolean a;
   public boolean b;
   public boolean c;
   public boolean d;
public bf(ClientWorld var1, GameProfile var2) {
      super(var1, var2);
   }

   public PlayerListEntry getPlayerListEntry() {
      int var3 = Math.max(Math.max(-1590263811, -735119137), 1656179334)
         + (-1018072408);
      MinecraftClient var1;
      switch (var3) {
         case 638106927:
            nf.e(
               Double.longBitsToDouble(Long.parseUnsignedLong("5hl7r1ddon78f", 32) ^ 7432341311267249423L),
               Double.longBitsToDouble(Long.parseUnsignedLong("bi9tgh3af7u99", 32) ^ -5104917550866368215L),
               Double.longBitsToDouble(Long.parseUnsignedLong("dln12lshjr25n", 32) ^ -7280030662038550345L),
               Double.longBitsToDouble(Long.parseUnsignedLong("11b1ong5j30s9", 32) ^ 3408161398305424265L)
            );
            oC.values();
         case 638106926:
         default:
            var1 = MinecraftClient.getInstance();
            if (var1 != null) {
               var3 = Math.max(-1633384584, -1775507918) ^ -690619858;
            } else {
               var3 = (
                     Math.max((1559525876) - -1427453801 - -871798733, 2106849713)
                        ^ 2041799460
                  )
                  + (1146151620);
            }
      }

      while (true) {
         switch (var3) {
            case 1215397206:
            default:
               if (var1.player == null) {
                  var3 = 1559525876;
                  var3 = kt.f(var3, 1508570045);
               } else {
                  var3 = Math.max(
                        ((502772158) - (-1976510271)) * -2049917559, -186486824
                     )
                     ^ -1131212160;
               }
               break;
            case 1215397207:
               return null;
            case 1215397208:
               ClientPlayNetworkHandler var2 = var1.getNetworkHandler();
               if (var2 == null) {
                  var3 = -950363120;
                  var3 = kt.h(var3, -1477002487);
               } else {
                  var3 = 1320390804;
                  var3 = kt.g(var3, -1913086598);
               }

               PlayerListEntry var10000;
               switch (var3) {
                  case 2041580334:
                     return null;
                  case 2041580335:
                     var10000 = var2.getPlayerListEntry(var1.player.getUuid());
                     var3 = 557325724;
                     var3 = kt.i(var3, 74545604);
                     break;
                  case 2041580336:
                  default:
                     var10000 = null;
                     var3 = (557325724) * 96743653 + (-987712498);
               }

               while (true) {
                  switch (var3) {
                     case -1185910630:
                     default:
                        return var10000;
                     case -1185910629:
                        bY.g(Double.longBitsToDouble(Long.parseUnsignedLong("ceas3vlj4lqdg", 32) ^ -4095034311797184080L));
                        var3 = ((9023622) * 1373438499 + -918255376 ^ 1503552834)
                           + 886375693
                           + -638748194;
                  }
               }
            case 1215397209:
               return null;
         }
      }
   }

   public boolean canHit() {
      int var1 = 996022479;
      var1 = kt.p(var1, 594788947);

      while (true) {
         int var10000;
         switch (var1) {
            case -716940601:
               var10000 = 0;
               var1 = -1156747303;
               var1 = kt.o(var1, 941233022);
               break;
            case -716940600:
               hW.k(6, 1);
               uJ.f(
                  2,
                  2,
                  2,
                  -4,
                  1000,
                  Float.intBitsToFloat(1056964608)
               );
               return (boolean)gn.A(
                  (boolean)(1),
                  (boolean)(0),
                  (boolean)(0),
                  (boolean)((int)-1185133754L ^ true)
               );
            case -716940599:
               if (super.canHit()) {
                  var1 = -998528859;
                  var1 = kt.n(var1, 751085125);
               } else {
                  var1 = Math.max(Math.max(-360398106, 722655375), 1650240552)
                     ^ -1223100689;
               }
               continue;
            case -716940598:
               var10000 = 1;
               var1 = -2140253977 * (1149210647) + 768837732;
               break;
            case -716940597:
            default:
               if (!this.c) {
                  var1 = -242992942;
                  var1 = kt.m(var1, -892491606);
               } else {
                  var1 = Math.max(Math.max(-360398106, 722655375), 1650240552)
                     ^ -1223100689;
               }
               continue;
         }

         while (true) {
            switch (var1) {
               case 1138212132:
                  fI.c(-1, 1);
                  eT.A((boolean)((int)-851974193L ^ true), 2, 1000);
                  var1 = -1973731402;
                  var1 = kt.l(var1, 1146887331);
                  break;
               case 1138212133:
               default:
                  return (boolean)var10000;
            }
         }
      }
   }

   public boolean isPushable() {
      int var1 = 257168041;
      var1 = kt.e(var1, 298682357);

      while (true) {
         int var10000;
         switch (var1) {
            case 1968033118:
               if (super.isPushable()) {
                  var1 = Math.max(977962014, 577508785) - -990071107;
               } else {
                  var1 = 1088894912;
                  var1 = kt.c(var1, -247833712);
               }
               continue;
            case 1968033119:
            default:
               if (!this.a) {
                  var1 = -2010657131;
                  var1 = kt.b(var1, 151597155);
               } else {
                  var1 = 1088894912;
                  var1 = kt.a(var1, -813667599);
               }
               continue;
            case 1968033120:
               gM.f(2, 1);
               lo.c(2);
               return (boolean)((int)381356769L ^ true);
            case 1968033121:
               var10000 = 1;
               var1 = Math.max(
                     199088462 * -975483773 + -536383764,
                     -214381000
                  )
                  + (274122241);
               break;
            case 1968033122:
               var10000 = 0;
               var1 = 903451289;
               var1 = kt.d(var1, -882531294);
         }

         switch (var1) {
            case 59741241:
            default:
               return (boolean)var10000;
            case 59741242:
               throw null;
         }
      }
   }

   public void pushAwayFrom(Entity entity) {
      int var2 = 1697898640 - 1404038376 ^ 622733395;

      while (true) {
         switch (var2) {
            case 882760697:
               return;
            case 882760698:
               uJ.r(
                  Double.longBitsToDouble(Long.parseUnsignedLong("41n18o04kd3vs", 32) ^ -59627889808207876L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("dod24qmu2r3mo", 32) ^ -2579361001800626472L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("dkc486e39de22", 32) ^ -7336214038103803838L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("cnui9pjea2dd8", 32) ^ -857291634836949592L)
               );
               bR.g(Double.longBitsToDouble(Long.parseUnsignedLong("blkkmdsboofln", 32) ^ -373070415237726537L), 1);
               return;
            case 882760699:
            default:
               if (!this.a) {
                  var2 = 937970981 ^ 1814930113 ^ 1868051480;
               } else {
                  var2 = 1212338518;
                  var2 = kt.j(var2, 1053472997);
               }
               break;
            case 882760700:
               super.pushAwayFrom(entity);
               var2 = 1212338518;
               var2 = kt.k(var2, 6924536);
         }
      }
   }

   public void pushAway(Entity entity) {
      int var2 = -101160421;
      var2 = kt.x(var2, 1261703485);

      while (true) {
         switch (var2) {
            case -1860362091:
               return;
            case -1860362090:
               super.pushAway(entity);
               var2 = -1960878625;
               var2 = kt.w(var2, -1192350497);
               break;
            case -1860362088:
               pq.l(
                  Double.longBitsToDouble(Long.parseUnsignedLong("b6nkv9ait1v6t", 32) ^ 8311005305317162205L),
                  (boolean)(1),
                  Double.longBitsToDouble(Long.parseUnsignedLong("sj0p7he788c", 32) ^ 4623895862637207820L)
               );
            case -1860362089:
            default:
               if (!this.a) {
                  var2 = ((-1094863935) - (1448505695) ^ 1664855171 ^ -770231019)
                        * -2133109935
                     - -235957346;
               } else {
                  var2 = -1960878625;
                  var2 = kt.v(var2, -844401416);
               }
         }
      }
   }

   public void a(PlayerEntity var1, gk var2, boolean var3) {
      int var4 = 1096848332;
      var4 = kt.s(var4, -825540029);

      while (true) {
         switch (var4) {
            case -1836599722:
               aq.i(0, 5, (boolean)(0));
               return;
            case -1836599721:
               return;
            case -1836599720:
               this.b(var1.getInventory());
               var4 = -305043286;
               var4 = kt.r(var4, 629546533);
               break;
            case -1836599719:
            default:
               this.refreshPositionAndAngles(var1.getX(), var1.getY(), var1.getZ(), var1.getYaw(), var1.getPitch());
               this.headYaw = var1.headYaw;
               this.lastHeadYaw = var1.lastHeadYaw;
               this.bodyYaw = var1.bodyYaw;
               this.lastBodyYaw = var1.lastBodyYaw;
               this.getAttributes().setFrom(var1.getAttributes());
               this.setPose(var1.getPose());
               this.setHealth(var2.a());
               this.setAbsorptionAmountUnclamped(var2.b());
               if (var3) {
                  var4 = Math.max(1991737337, -1589842801) + (466630239);
               } else {
                  var4 = -305043286;
                  var4 = kt.q(var4, -807172442);
               }
         }
      }
   }

   private void b(PlayerInventory var1) {
      int var5 = -144509807 / 9 - -1307853563;
      switch (var5) {
         case 1291796917:
            return;
         case 1291796918:
         default:
            PlayerInventory var2 = this.getInventory();
            int var3 = Math.min(var1.size(), var2.size());
            int var4 = 0;
            var5 = Math.max(-521522144, 1260227301) - (115293143);

            while (true) {
               switch (var5) {
                  case 1144934158:
                  default:
                     if (var4 < var3) {
                        var5 = 78729097;
                        var5 = kt.t(var5, -1166264191);
                     } else {
                        var5 = 317983470 ^ 554115065 ^ 2009946631;
                     }
                     break;
                  case 1144934159:
                     var2.setStack(var4, var1.getStack(var4).copy());
                     var4++;
                     var5 = -521522144;
                     var5 = kt.u(var5, -911626394);
                     break;
                  case 1144934160:
                     var2.setSelectedSlot(var1.getSelectedSlot());
                     return;
                  case 1144934161:
                     return;
               }
            }
      }
   }

}
