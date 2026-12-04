package com.nnpg.aliceclient.access.b;

import com.mojang.brigadier.arguments.DoubleArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.nnpg.aliceclient.bridge.PathManagerFactory;
import com.nnpg.aliceclient.core.command.Command;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayNetworkHandler;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.Entity;
import net.minecraft.network.packet.c2s.play.VehicleMoveC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket.OnGroundOnly;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket.PositionAndOnGround;

public final class cY extends Command {
   private static final double a = 10.0;
   private static final int b = 20;
   private static final String c;
public cY() {
      super("vclip", "Moves you vertically through blocks. Negative values go down.");
   }

   @Override
   public void build(LiteralArgumentBuilder<gV> var1) {
      var1.then(argument("blocks", DoubleArgumentType.doubleArg()).executes(var1x -> {
         this.a((Double)var1x.getArgument("blocks", Double.class));
         return 1;
      }));
   }

   private void a(double var1) throws CommandSyntaxException {
      int var9 = -270645358;
      var9 = lz.f(var9, -242057555);

      while (true) {
         switch (var9) {
            case 501333654:
            default:
               if (!Double.isFinite(var1)) {
                  var9 = 765737395;
                  var9 = lz.a(var9, 2090134356);
               } else {
                  var9 = Math.max(Math.max(693839772, -887875362) + 1355626300, 2039785631)
                        / 13
                     - -343682419;
               }
               break;
            case 501333655:
               MinecraftClient var3 = requireWorlClientPlayerEntity var4 = var3.player;
               ClientPlayNetworkHandler var5 = var3.getNetworkHandler();
               int var6 = b(var1);
               if (var4.hasVehicle()) {
                  var9 = Math.max(-1084195282, -59198559) / (12)
                     + (1100182639);
               } else {
                  var9 = (-2045551247) / (11)
                     + (-1512014530)
                     + 741588340
                     - (-2051634821);
               }

               label56:
               while (true) {
                  switch (var9) {
                     case 1095249426:
                     default:
                        Entity var10 = var4.getVehicle();
                        int var8 = 1;
                        var9 = 2128665786;
                        var9 = lz.b(var9, -1012096583);

                        while (true) {
                           switch (var9) {
                              case 1261431054:
                                 var5.sendPacket(VehicleMoveC2SPacket.fromVehicle(var10));
                                 var8++;
                                 var9 = 2128665786;
                                 var9 = lz.c(var9, -2251545);
                                 break;
                              case 1261431055:
                                 iz.r(Double.longBitsToDouble(Long.parseUnsignedLong("7pq8p8cbdv0uk", 32) ^ 4834923450896188372L), 9);
                                 PathManagerFactory.backencase 1261431053:
                              default:
                                 if (var8 < var6) {
                                    var9 = (
                                             170761970 + (-1490658622) + (-413115302)
                                                ^ -1819211199
                                          )
                                          * (1243461507)
                                       - (1759366239);
                                 } else {
                                    var9 = (-33567326) * (696205561) + (1419404926);
                                 }
                                 break;
                              case 1261431056:
                                 var10.setPosition(var10.getX(), var10.getY() + var1, var10.getZ());
                                 var5.sendPacket(VehicleMoveC2SPacket.fromVehicle(var10));
                                 var9 = 1181624310 * (1942279213)
                                    - -1521844555
                                    - (-835055244);
                                 continue label56;
                           }
                        }
                     case 1095249427:
                        int var7 = 1;
                        var9 = Math.max(
                              Math.max(
                                 Math.max(-1543068826 ^ -1918399985, -657640506),
                                 -992415848
                              ),
                              622312626
                           )
                           + (-391131334);

                        while (true) {
                           switch (var9) {
                              case 307296416:
                                 var5.sendPacket(new OnGroundOnly((boolean)(1), var4.horizontalCollision));
                                 var7++;
                                 var9 = -1543068826;
                                 var9 = lz.e(var9, -1741058362);
                                 break;
                              case 307296417:
                                 cw.f(
                                    -8,
                                    1,
                                    5,
                                    2,
                                    -7,
                                    Double.longBitsToDouble(Long.parseUnsignedLong("d4lq1gucetu48", 32) ^ -7893893671208159096L),
                                    -6
                                 );
                                 bi.p(
                                    1,
                                    255,
                                    (boolean)((int)973979668L ^ true),
                                    (boolean)(1),
                                    (boolean)(0),
                                    (boolean)(1),
                                    (boolean)((int)-1170933867L ^ true),
                                    -1
                                 );
                                 var9 = Math.max(-903596374, 428947157) * -1793281397
                                    - -1624950600;
                                 break;
                              case 307296418:
                                 var5.sendPacket(
                                    new PositionAndOnGround(
                                       var4.getX(), var4.getY() + var1, var4.getZ(), (boolean)(1), var4.horizontalCollision
                                    )
                                 );
                                 var4.setPosition(var4.getX(), var4.getY() + var1, var4.getZ());
                                 var9 = (1181624310) * 1942279213
                                    - -1521844555
                                    - -835055244;
                                 continue label56;
                              case 307296419:
                              default:
                                 if (var7 < var6) {
                                    var9 = 1727666211;
                                    var9 = lz.d(var9, 1485837412);
                                 } else {
                                    var9 = (494079383) + (-565450622) - -378667657;
                                 }
                           }
                        }
                     case 1095249428:
                        vS.x((boolean)(1), (boolean)((int)-1279834549L ^ true));
                     case 1095249429:
                        break label56;
                  }
               }

               String var10001 = "Moved %.2f blocks vertically.";
               Object[] var10002 = new Object[1];
               var10002[0] = var1;
               this.info(var10001, var10002);
               return;
            case 501333656:
               throw er.a("The distance must be a finite number.");
            case 501333657:
               throw null;
         }
      }
   }

   private static int b(double var0) {
      int var3 = 665670193;
      var3 = lz.g(var3, -871028257);
      switch (var3) {
         case 724541156:
            oX.q(
               -5,
               1,
               4,
               -2,
               2,
               -7
            );
            vI.values();
            return 15;
         case 724541157:
         default:
            int var2 = (int)Math.ceil(Math.abs(var0) / Double.longBitsToDouble(Long.parseUnsignedLong("2vk22aj1it6l4", 32) ^ 8067145764346698404L));
            if (var2 > 20) {
               var3 = (789019839 / 11 ^ 108460556) * -777440831
                     - (1844495406)
                  ^ 2019027848;
            } else {
               var3 = (173029793) + 1858318506 + (-398179029) ^ 431720311;
            }

            switch (var3) {
               case 2028185602:
               default:
                  return 1;
               case 2028185603:
                  ln.c(-2234, 2, 10);
                  gn.z(
                     1,
                     6,
                     0,
                     -1,
                     10,
                     255
                  );
               case 2028185601:
                  return Math.max(1, var2);
            }
      }
   }

   static {
      String[] var10000 = new String[1];
      _u("ԍԥՅЁڕټް", var10000, 0, 1, -886681078);
      _s = var10000;
      c = _s[0];
}

}
