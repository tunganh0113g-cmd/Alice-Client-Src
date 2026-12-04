package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.AliceClient;
import com.nnpg.aliceclient.core.event.AliceHandler;
import com.nnpg.aliceclient.core.event.events.AttackEntityEvent;
import com.nnpg.aliceclient.core.event.events.GameLeftEvent;
import com.nnpg.aliceclient.core.event.events.PacketEvent;
import com.nnpg.aliceclient.core.event.events.TickEvent;
import com.nnpg.aliceclient.mixins.PlayerInteractEntityC2SPacketAccessor;
import java.util.OptionalInt;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.c2s.play.PickItemFromEntityC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerInteractEntityC2SPacket;
import net.minecraft.network.packet.c2s.play.QueryEntityNbtC2SPacket;

public final class oi {
   private static final oi INSTANCE = new oprivate static volatile boolean a;
private oi() {
   }

   public static void a() {
      int var0 = (-335865540 - -1196379806)
            / (5)
            / (9)
         - -432145557;

      while (true) {
         switch (var0) {
            case 451268094:
               a = (boolean)(1);
               AliceClient.EVENT_BUS.subscribe(INSTANCE);
               return;
            case 451268095:
               return;
            case 451268096:
            default:
               if (a) {
                  var0 = 1825532226 + (-2068484474) + 602008179
                     ^ 1868931827
                     ^ 1625730359;
               } else {
                  var0 = ((-1692591519) + (425447454) ^ -1832545675) + -198683148;
               }
               break;
            case 451268097:
               tj.d(1, 0);
               return;
         }
      }
   }

   public static void b() {
      int var0 = 1971158183;
      var0 = vy.l(var0, -1850691868);

      while (true) {
         switch (var0) {
            case 1591746673:
            default:
               if (!a) {
                  var0 = -114617967;
                  var0 = vy.k(var0, -893929870);
               } else {
                  var0 = (-1959132593) * (400373791) / (14) * 1011152513
                     + (-271519019);
               }
               break;
            case 1591746674:
               a = (boolean)(0);
               AliceClient.EVENT_BUS.unsubscribe(INSTANCE);
               return;
            case 1591746675:
               oU.d(Double.longBitsToDouble(Long.parseUnsignedLong("4oscdts8ilb56", 32) ^ 8327593243909467302L));
               oY.q(-1, (boolean)(1), (boolean)(1));
               var0 = -69777548;
               var0 = vy.j(var0, -1037167604);
               break;
            case 1591746676:
               return;
         }
      }
   }

   public static OptionalInt c(Packet<?> var0) {
      int var2 = -295097954;
      var2 = vy.i(var2, -1018486438);

      while (true) {
         switch (var2) {
            case -121502983:
               PickItemFromEntityC2SPacket var4 = (PickItemFromEntityC2SPacket)var0;
               return OptionalInt.of(var4.id());
            case -121502982:
               return OptionalInt.empty();
            case -121502981:
               PlayerInteractEntityC2SPacket var3 = (PlayerInteractEntityC2SPacket)var0;
               return OptionalInt.of(((PlayerInteractEntityC2SPacketAccessor)var3).aliceclient$getEntityId());
            case -121502980:
               if (var0 instanceof PickItemFromEntityC2SPacket) {
                  var2 = ((1254441419 - (-992395423)) * (1400777073) ^ -323004268)
                        / (10)
                     + (47925129);
               } else {
                  var2 = Math.max(-644455863, 864300680) / 10
                     - (207933046);
               }
               break;
            case -121502979:
               af.b(11);
               TickEvent.Post.get();
               var2 = -730578567;
               var2 = vy.f(var2, 1301891683);
               break;
            case -121502978:
               if (var0 instanceof QueryEntityNbtC2SPacket) {
                  var2 = (Math.max(-2132000770, -1955460060) + (-382075402))
                        * (831842779)
                        / 8
                     ^ -26293561;
               } else {
                  var2 = (
                        Math.max(1181025258, 1227860903) - -518916361
                           ^ 98325506
                     )
                     - (1962925496);
               }
               break;
            case -121502977:
            default:
               if (var0 instanceof PlayerInteractEntityC2SPacket) {
                  var2 = -458651445;
                  var2 = vy.h(var2, 986129365);
               } else {
                  var2 = 903822127;
                  var2 = vy.g(var2, -221071204);
               }
               break;
            case -121502976:
               QueryEntityNbtC2SPacket var1 = (QueryEntityNbtC2SPacket)var0;
               return OptionalInt.of(var1.getEntityId());
         }
      }
   }

   @AliceHandler(priority = 200, order = 0)
   private void d(AttackEntityEvent var1) {
      int var2 = Math.max(-1776980115, -810211430) - 1574717065;

      while (true) {
         switch (var2) {
            case 1910038801:
            default:
               if (gQ.n(var1.entity)) {
                  var2 = 125357837;
                  var2 = vy.n(var2, -1955278719);
               } else {
                  var2 = (Math.max(-1829029501, 942939644) - (1053887853))
                        / 4
                     - -1937775856;
               }
               break;
            case 1910038802:
               var1.setCancelled((boolean)((int)-1397073991L ^ true));
               var2 = (Math.max(-1829029501, 942939644) - (1053887853)) / (4)
                  - (-1937775856);
               break;
            case 1910038803:
               gQ.f();
               var2 = 2060127714;
               var2 = vy.m(var2, 445907487);
               break;
            case 1910038804:
               return;
         }
      }
   }

   @AliceHandler(priority = 200, order = 1)
   private void e(PacketEvent.Send var1) {
      int var3 = -272059872 ^ 66818723 ^ -511355119;
      OptionalInt var2;
      switch (var3) {
         case 230061970:
         default:
            var2 = c(var1.packet);
            if (var2.isPresent()) {
               var3 = 946026279;
               var3 = vy.b(var3, 1647129941);
            } else {
               var3 = -931053441;
               var3 = vy.a(var3, 191449254);
            }
            break;
         case 230061971:
            bX.B(100, (boolean)(1));
            return;
      }

      while (true) {
         switch (var3) {
            case 1438169182:
               my.r(
                  1,
                  Long.parseUnsignedLong("2pt87s0mqvasj", 32) ^ 3239504166383496147L,
                  Long.parseUnsignedLong("8fik634tgb9hp", 32) ^ -8661963490371197383L,
                  Long.parseUnsignedLong("fpogeii25td6o", 32) ^ -224601000376355624L,
                  Long.parseUnsignedLong("6ckhmiaq995nq", 32) ^ -7373015543681685236L
               );
               my.u(
                  8,
                  10,
                  0,
                  1,
                  12,
                  -1,
                  -6
               );
               return;
            case 1438169183:
               var1.setCancelled((boolean)(1));
               var3 = -931053441;
               var3 = vy.e(var3, 1346376902);
               break;
            case 1438169184:
            default:
               if (gQ.o(var2.getAsInt())) {
                  var3 = 1802668572;
                  var3 = vy.d(var3, -1729921151);
               } else {
                  var3 = -931053441;
                  var3 = vy.c(var3, 176981299);
               }
               break;
            case 1438169185:
               return;
         }
      }
   }

   @AliceHandler(order = 2)
   private void f(GameLeftEvent var1) {
      gQ.f();
   }

   @AliceHandler(order = 3)
   private void g(TickEvent.Post var1) {
      gQ.m();
   }

}
