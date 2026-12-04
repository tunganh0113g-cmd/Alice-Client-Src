package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.bridge.VelocityPlusPlusBridge;
import com.nnpg.aliceclient.bridge.port18.KillAuraPlusPlusContract;
import com.nnpg.aliceclient.bridge.port18.KillAuraSharedMath;
import com.nnpg.aliceclient.core.module.AttachmentScope;
import com.nnpg.aliceclient.core.module.Module;
import com.nnpg.aliceclient.core.module.Modules;
import com.nnpg.aliceclient.render.Projection;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.network.packet.c2s.play.PlayerInteractEntityC2SPacket;
import net.minecraft.util.PlayerInput;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;

public final class hm {
private hm() {
   }

   public static AttachmentScope.Reference<Module> a(pD var0) {
      int var1 = ((-403122024) + (-1004141713)) * -1310533633 / 8
         ^ 1512609415;

      while (true) {
         AttachmentScope.Reference var10000;
         switch (var1) {
            case 1417558005:
               var10000 = var0.attachmentReference();
               var1 = -317129892;
               var1 = hl.i(var1, 378202438);
               break;
            case 1417558006:
               ct.u(
                  1,
                  1,
                  5,
                  -1,
                  -1,
                  16
               );
               bY.i(Double.longBitsToDouble(Long.parseUnsignedLong("cf8kj2o1b0k1a", 32) ^ -553218081469476822L), 2);
               return null;
            case 1417558007:
               var10000 = null;
               var1 = -317129892 + -1471269495 + 1014785604;
               break;
            case 1417558008:
            default:
               if (var0 == null) {
                  var1 = ((1524584176) + 644017307) * 1415563207 * 371031295
                     ^ 442316036;
               } else {
                  var1 = 1930857866;
                  var1 = hl.h(var1, -25961311);
               }
               continue;
         }

         switch (var1) {
            case -773613782:
               wa.b(Double.longBitsToDouble(Long.parseUnsignedLong("aikvj4hnnshcs", 32) ^ 1631414827853170076L));
               Projection.clipToScreen(
                  Float.intBitsToFloat(-1082130432),
                  Float.intBitsToFloat(1065353216),
                  Float.intBitsToFloat(1120403456),
                  Double.longBitsToDouble(Long.parseUnsignedLong("9ct00kflbpa7i", 32) ^ 2991516756498753778L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("5v711vsr7icqn", 32) ^ 2277732891556918103L),
                  (boolean)(1)
               );
            case -773613783:
            default:
               return var10000;
         }
      }
   }

   public static pD b(AttachmentScope.Reference<Module> var0) {
      int var3 = 186708613;
      var3 = hl.g(var3, 683649475);

      Module var10000;
      label43:
      while (true) {
         switch (var3) {
            case -790352378:
               var10000 = null;
               var3 = -147188504 / (2)
                  - 180601329
                  + 259052387
                  + -1662714551;
               break label43;
            case -790352377:
            default:
               if (var0 == null) {
                  var3 = (-2065106621) / 7 - (550367387) + (55030240);
               } else {
                  var3 = (-136168327 + (-1497128659) ^ 234119352)
                     - (-1033007339);
               }
               break;
            case -790352376:
               aq.j(2, (boolean)(0));
            case -790352375:
               var10000 = (Module)var0.get();
               var3 = -147188504 / 2
                  - 180601329
                  + 259052387
                  + (-1662714551);
               break label43;
         }
      }

      Module var1;
      switch (var3) {
         case -1657857746:
            oX.o(
               (boolean)(1),
               Double.longBitsToDouble(Long.parseUnsignedLong("23q90nhjgf8o4", 32) ^ -7054571347744677116L),
               Double.longBitsToDouble(Long.parseUnsignedLong("b89omkhoomdqh", 32) ^ 8360113178818590545L),
               -1
            );
            uY.e(2, -1);
            return null;
         case -1657857745:
         default:
            var1 = var10000;
            if (var1 instanceof pD) {
               var3 = 556771422;
               var3 = hl.d(var3, 542321770);
            } else {
               var3 = -1605767677;
               var3 = hl.c(var3, 1169639006);
            }
      }

      label38:
      while (true) {
         switch (var3) {
            case 1811946268:
            default:
               pD var2 = (pD)var1;
               var12 = var2;
               var3 = 1902887505;
               var3 = hl.e(var3, -1348269741);
               break label38;
            case 1811946269:
               VelocityPlusPlusBridge.shouldCancelExplosionVelocity();
               tr.a();
               var3 = (-1231565528) + 1761544785 - (155780912);
               break;
            case 1811946270:
               var12 = null;
               var3 = 1902887505;
               var3 = hl.f(var3, 1555075331);
               break label38;
         }
      }

      while (true) {
         switch (var3) {
            case -682526127:
            default:
               return var12;
            case -682526126:
               qk.z(
                  Double.longBitsToDouble(Long.parseUnsignedLong("7otu9pm2n8vc3", 32) ^ -4357292229913182845L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("4db9htgpe4vi0", 32) ^ -482674694523027904L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("4f3rp5ddflfec", 32) ^ 548165006772583884L)
               );
               bR.i(3, 2, Double.longBitsToDouble(Long.parseUnsignedLong("4hksa0hqooatf", 32) ^ -638514970399855697L));
               var3 = Math.max(
                        Math.max(Math.max(1405605000, 1821601674), -1948565268),
                        -632958987
                     )
                     / (14)
                  - (1888603786);
         }
      }
   }

   public static PlayerInput c(PlayerInput var0) {
      int var2 = Math.max(Math.max(470220489, -92032324), -1238652662)
            / 8
            / (15)
         ^ 1554644859;
      pD var1;
      switch (var2) {
         case 1553085907:
         default:
            var1 = Modules.get().contract(pD.class);
            if (var1 != null) {
               var2 = (672632552) / 2 - 839762234 + -721608022;
            } else {
               var2 = (1487012622 ^ 1671816611 ^ -1382640819) * -609352969
                     - -952191144
                  ^ -692131029;
            }
            break;
         case 1553085908:
            return null;
      }

      while (true) {
         PlayerInput var10000;
         switch (var2) {
            case -1225053982:
               var10000 = d(var0);
               var2 = (
                     Math.max((511866207) - 1410963992, 2071097079)
                           + -1688836722
                        ^ 793732242
                  )
                  - (807931139);
               break;
            case -1225053981:
               var10000 = var0;
               var2 = (
                     Math.max(511866207 - 1410963992, 2071097079)
                           + -1688836722
                        ^ 793732242
                  )
                  - (807931139);
               break;
            case -1225053980:
            default:
               if (var1.releasingForwardForMovement()) {
                  var2 = -1853714816 * -550616679 + (2126872162);
               } else {
                  var2 = (1487012622 ^ 1671816611 ^ -1382640819) * (-609352969)
                        - -952191144
                     ^ -692131029;
               }
               continue;
            case -1225053979:
               throw null;
         }

         switch (var2) {
            case 157262611:
               jn.f(0, 3);
            case 157262612:
            default:
               return var10000;
         }
      }
   }

   public static PlayerInput d(PlayerInput var0) {
      int var1 = 1249521938;
      var1 = hl.b(var1, 1670195547);

      while (true) {
         switch (var1) {
            case -2064056888:
               if (!var0.sprint()) {
                  var1 = Math.max(
                        (1086488950) * (137027007) + 1767972870, 546456702
                     )
                     - (-1684453707);
               } else {
                  var1 = -870046861;
                  var1 = hl.a(var1, 1216482633);
               }
               break;
            case -2064056886:
            default:
               if (!var0.forward()) {
                  var1 = Math.max((-1970650478) - (1085382692), -335156638)
                     + 991976282;
               } else {
                  var1 = -870046861 / 8 / (6) + (-2045930909);
               }
               break;
            case -2064056885:
               return new PlayerInput(
                  (boolean)((int)-965265192L ^ true),
                  var0.backward(),
                  var0.left(),
                  var0.right(),
                  var0.jump(),
                  var0.sneak(),
                  (boolean)(0)
               );
            case -2064056884:
               fy.o();
            case -2064056887:
               return var0;
         }
      }
   }

   public static boolean e(PlayerInteractEntityC2SPacket var0) {
      return KillAuraSharedMath.isAttackPacket(var0);
   }

   public static boolean f(KillAuraPlusPlusContract var0, Entity var1) {
      return var0.dispatchingAttack(var1);
   }

   public static int g(KillAuraPlusPlusContract var0) {
      return var0.ticksUntilCriticalAttack();
   }

   public static boolean h(KillAuraPlusPlusContract var0) {
      return var0.canFollow();
   }

   public static PlayerEntity i(KillAuraPlusPlusContract var0) {
      return var0.criticalsTarget();
   }

   public static double j(Vec3d var0, Box var1) {
      return KillAuraSharedMath.squaredDistanceToBox(var0, var1);
   }

}
