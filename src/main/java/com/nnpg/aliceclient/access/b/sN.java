package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.AliceClient;
import com.nnpg.aliceclient.bridge.builtin.FullbrightBridge;
import com.nnpg.aliceclient.core.event.IListener;
import com.nnpg.aliceclient.core.event.events.GameLeftEvent;
import com.nnpg.aliceclient.core.event.events.PacketEvent;
import com.nnpg.aliceclient.core.event.events.SendMovementPacketsEvent;
import com.nnpg.aliceclient.modules.GrimCombatCoordinator;
import net.minecraft.client.MinecraftClient;
import net.minecraft.network.ClientConnection;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.c2s.play.ClientTickEndC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerInputC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket;
import net.minecraft.network.packet.c2s.play.VehicleMoveC2SPacket;
import net.minecraft.util.PlayerInput;

public final class sN {
   private final MinecraftClient a = MinecraftClient.getInstance();
   private final IListener[] b;
   private boolean c;
   private boolean d;
   private boolean e;
   private boolean f;
   private boolean g;
   private boolean h;
   private boolean i;
   private ClientConnection j;
   private PlayerInput k;
   private PlayerInputC2SPacket l;
   private boolean m;
public sN() {
      IListener[] var10001 = new IListener[4];
      var10001[0] = new iV(this, PacketEvent.Send.class);
      var10001[1] = new iV(this, PacketEvent.Sent.class);
      var10001[2] = new iV(this, GameLeftEvent.class);
      var10001[3] = new iV(this, SendMovementPacketsEvent.Pre.class);
      this.b = var10001;
   }

   public void a() {
      int var5 = -475417159;
      var5 = lg.U(var5, 1188830867);

      while (true) {
         switch (var5) {
            case -1956119317:
               this.d = (boolean)(1);
               IListener[] var1 = this.b;
               int var2 = var1.length;
               int var3 = 0;
               var5 = -542246802 - (-1073511551) ^ -1570548585;

               while (true) {
                  switch (var5) {
                     case -1110892422:
                     default:
                        if (var3 < var2) {
                           var5 = -2128358974;
                           var5 = lg.T(var5, -503984131);
                        } else {
                           var5 = 631872946;
                           var5 = lg.S(var5, 517417325);
                        }
                        break;
                     case -1110892421:
                        pa.c(
                           Double.longBitsToDouble(Long.parseUnsignedLong("859208qg88jp9", 32) ^ 4414724206814842665L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("fpr97vgqd8ts5", 32) ^ 4836065539037362053L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("cokt64s50fdtt", 32) ^ -8355683472030320707L)
                        );
                        var5 = 1501139830;
                        var5 = lg.Q(var5, 1263299679);
                        break;
                     case -1110892420:
                        return;
                     case -1110892419:
                        IListener var4 = var1[var3];
                        AliceClient.EVENT_BUS.subscribe(var4);
                        var3++;
                        var5 = (-542246802) - (-1073511551) ^ -1570548585;
                  }
               }
            case -1956119316:
               return;
            case -1956119315:
               throw null;
            case -1956119314:
            default:
               this.c = (boolean)(1);
               if (this.d) {
                  var5 = 404492272;
                  var5 = lg.R(var5, 606655194);
               } else {
                  var5 = -171103811 * (614201523) ^ -214582324;
               }
         }
      }
   }

   public void b() {
      this.c = (boolean)(0);
      this.m();
   }

   public boolean c() {
      this.k();
      return this.h;
   }

   public boolean d(int var1) {
      int var2 = Math.max(Math.max(-843786584, 1790053661), 140776145)
         - (-735465730)
         - (-2013061191)
         - (-2031288540);

      while (true) {
         int var10000;
         switch (var2) {
            case -2020065481:
               if (!this.f) {
                  var2 = Math.max(
                        Math.max((1556892533) + -1656121663, 901335555) ^ -625368643,
                        -1182267145
                     )
                     ^ 1754846463;
               } else {
                  var2 = 150425145;
                  var2 = lg.aa(var2, -808387395);
               }
               continue;
            case -2020065480:
               if (this.h) {
                  var2 = -486581218;
                  var2 = lg.af(var2, 1130179914);
               } else {
                  var2 = 300398994;
                  var2 = lg.ae(var2, -1184324630);
               }
               continue;
            case -2020065479:
               if (!this.g) {
                  var2 = Math.max(1364620397 * (1202412949), -1639595540)
                     - (936647994);
               } else {
                  var2 = 150425145;
                  var2 = lg.Z(var2, -499174231);
               }
               continue;
            case -2020065478:
               throw null;
            case -2020065477:
               var10000 = 1;
               var2 = Math.max(Math.max(2015662950, -1632115654), -402119370)
                  + (-1719073051);
               break;
            case -2020065476:
               if (this.i) {
                  var2 = 300398994;
                  var2 = lg.ah(var2, 1674969402);
               } else {
                  var2 = 150425145;
                  var2 = lg.ag(var2, 1233631917);
               }
               continue;
            case -2020065475:
               if (this.e) {
                  var2 = -1048840340;
                  var2 = lg.Y(var2, -1477695034);
               } else {
                  var2 = 150425145;
                  var2 = lg.X(var2, -677299111);
               }
               continue;
            case -2020065474:
               if (this.k != null) {
                  var2 = -2021274547;
                  var2 = lg.ac(var2, -31714178);
               } else {
                  var2 = Math.max((150425145) * (558659305), 1872048776)
                     ^ -401797705;
               }
               continue;
            case -2020065473:
               var10000 = 0;
               var2 = 2015662950;
               var2 = lg.ai(var2, -1747782728);
               break;
            case -2020065472:
               if (this.k.sneak()) {
                  var2 = (
                           Math.max(Math.max(1388389165, -202535096), 932214801)
                              ^ -522185620
                        )
                        / (3)
                     - 1584583475;
               } else {
                  var2 = 150425145;
                  var2 = lg.ad(var2, -228619593);
               }
               continue;
            case -2020065471:
               if (GrimCombatCoordinator.serverSlot() == var1) {
                  var2 = (-1550219663) / (9) * (348663033)
                     ^ 1208859499
                     ^ -1425821802;
               } else {
                  var2 = 150425145;
                  var2 = lg.ab(var2, 1825369998);
               }
               continue;
            case -2020065470:
            default:
               this.k();
               if (this.c) {
                  var2 = 853227694;
                  var2 = lg.W(var2, -584788809);
               } else {
                  var2 = 150425145;
                  var2 = lg.V(var2, -1316220010);
               }
               continue;
         }

         switch (var2) {
            case 296589898:
               throw null;
            case 296589899:
            default:
               return (boolean)var10000;
         }
      }
   }

   public void e(int var1) {
      int var3 = 1881647009;
      var3 = lg.k(var3, -1228399782);

      while (true) {
         switch (var3) {
            case 916425679:
               if (GrimCombatCoordinator.serverSlot() == var1) {
                  var3 = (1247814347) / 13 + 820439963;
               } else {
                  var3 = Math.max(
                        883283405 / (13), 747954411
                     )
                     + 168471274;
               }
               break;
            case 916425680:
               if (this.a.player.input != null) {
                  var3 = -1199575621;
                  var3 = lg.j(var3, -1633967472);
               } else {
                  var3 = -1537699344;
                  var3 = lg.i(var3, 316181907);
               }
               break;
            case 916425681:
            default:
               this.k();
               if (this.c) {
                  var3 = 1399530519;
                  var3 = lg.b(var3, 210721695);
               } else {
                  var3 = -1537699344;
                  var3 = lg.a(var3, 1189419598);
               }
               break;
            case 916425682:
               if (this.a.player != null) {
                  var3 = 1941209527;
                  var3 = lg.h(var3, 578938827);
               } else {
                  var3 = -1537699344;
                  var3 = lg.g(var3, 243758036);
               }
               break;
            case 916425683:
               PlayerInput var2 = this.a.player.input.playerInput;
               this.g(f(var2), (boolean)(1));
               return;
            case 916425684:
               if (!this.f) {
                  var3 = 769908083;
                  var3 = lg.d(var3, 607234494);
               } else {
                  var3 = Math.max(
                        883283405 / (13), 747954411
                     )
                     + (168471274);
               }
               break;
            case 916425685:
               return;
            case 916425686:
               if (!this.h) {
                  var3 = -1647420174;
                  var3 = lg.f(var3, 1965485022);
               } else {
                  var3 = -1537699344;
                  var3 = lg.e(var3, -808105526);
               }
               break;
            case 916425687:
               uw.u(
                  Float.intBitsToFloat(-1082130432),
                  Float.intBitsToFloat(1073741824),
                  Float.intBitsToFloat(1065353216),
                  6
               );
               ul.a();
               return;
            case 916425688:
               if (this.e) {
                  var3 = (
                        Math.max((-1306880908) / 9, -1563807423)
                           ^ 210305167
                     )
                     - -986595816;
               } else {
                  var3 = -1537699344;
                  var3 = lg.c(var3, 1859181166);
               }
               break;
            case 916425689:
               if (this.a.player.hasVehicle()) {
                  var3 = Math.max(
                        883283405 / (13), 747954411
                     )
                     + (168471274);
               } else {
                  var3 = (
                        (1833369210 - 2000934570) * (2048910851) / (6)
                           ^ 1342239834
                     )
                     - 1795886047;
               }
         }
      }
   }

   public static PlayerInput f(PlayerInput var0) {
      return new PlayerInput(var0.forward(), var0.backward(), var0.left(), var0.right(), var0.jump(), (boolean)(1), var0.sprint());
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private void g(PlayerInput var1, boolean var2) {
      int var4 = 452651703 * 1954354367 - (857047589);

      while (true) {
         switch (var4) {
            case 265349216:
               try {
                  this.a.player.networkHandler.sendPacket(this.l);
               } catch (Throwable var6) {
                  var4 = -1207040610;
                  var4 = lg.x(var4, -1022363204);
                  switch (var4) {
                     case 1816030314:
                     default:
                        this.l = null;
                        this.m = (boolean)(0);
                        throw var6;
                     case 1816030315:
                        rj.e(
                           Double.longBitsToDouble(Long.parseUnsignedLong("arpksuqg0hdj6", 32) ^ -5915868477443754394L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("9v26cu8b5k6q", 32) ^ 4254853158581489882L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("4p7vv3so4ug3e", 32) ^ 920703683263414382L),
                           (boolean)(0),
                           (boolean)((int)-1156761489L ^ true),
                           1000
                        );
                        kx.c(2, -3, 2);
                        return;
                  }
               }

               var4 = 2140651330;
               var4 = lg.v(var4, 2055479395);
               break;
            case 265349217:
               tS.l();
               cg.h(
                  13,
                  (boolean)((int)254715968L ^ true),
                  Double.longBitsToDouble(Long.parseUnsignedLong("amcj6t9k68gnf", 32) ^ -7727500853654568209L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("ennieo6nj0v2a", 32) ^ -6062321454619263926L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("3909jf4tu3otu", 32) ^ 824496802574230462L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("5620ekahgs91k", 32) ^ 1371362178217419828L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("bcrt49qjvvgbg", 32) ^ -8529918511483469456L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("528rvh6a7uvnv", 32) ^ 7985866793136652031L)
               );
               return;
            case 265349218:
               this.l = null;
               this.m = (boolean)(0);
               var4 = -891407944;
               var4 = lg.w(var4, 337942734);
               break;
            case 265349219:
               return;
            case 265349220:
            default:
               this.l = new PlayerInputC2SPacket(var1);
               this.m = var2;
               var4 = 1182265291;
               var4 = lg.u(var4, 836965248);
         }
      }
   }

   private void h(PacketEvent.Send var1) {
      int var2 = 1569577310;
      var2 = lg.K(var2, 27012495);

      while (true) {
         switch (var2) {
            case -454798876:
            default:
               this.k();
               if (var1.connection == this.j) {
                  var2 = -1123945751;
                  var2 = lg.z(var2, 601083416);
               } else {
                  var2 = 2125893596;
                  var2 = lg.y(var2, 1787492340);
               }
               break;
            case -454798875:
               if (var1.packet instanceof PlayerInputC2SPacket) {
                  var2 = 466021680;
                  var2 = lg.E(var2, -337129611);
               } else {
                  var2 = -819494683;
                  var2 = lg.D(var2, -1165615124);
               }
               break;
            case -454798874:
               if (this.h) {
                  var2 = Math.max(-1416315635, -791903409) / (8)
                     ^ 519946631;
               } else {
                  var2 = 2125893596;
                  var2 = lg.A(var2, -186387033);
               }
               break;
            case -454798873:
               throw null;
            case -454798872:
               return;
            case -454798871:
               var1.setCancelled((boolean)(1));
               var2 = (
                     -1303445081 / (16) - -548526159 - (413358642)
                        ^ 786481872
                  )
                  - 1223645952;
               break;
            case -454798870:
               var1.setCancelled((boolean)((int)1135744913L ^ true));
               var2 = (
                     (-1303445081) / (16) - (-548526159) - 413358642
                        ^ 786481872
                  )
                  - 1223645952;
               break;
            case -454798869:
               this.i();
               if (this.h) {
                  var2 = (-179312289) - (941109584) + 665623002;
               } else {
                  var2 = -1303445081;
                  var2 = lg.J(var2, 1807268154);
               }
               break;
            case -454798868:
               return;
            case -454798867:
               if (var1.packet == this.l) {
                  var2 = 2125893596;
                  var2 = lg.C(var2, 1290617083);
               } else {
                  var2 = 1236550097;
                  var2 = lg.B(var2, -1067837501);
               }
               break;
            case -454798866:
               if (var1.packet instanceof VehicleMoveC2SPacket) {
                  var2 = Math.max((-908183969) * -309605087, 2140992664)
                        * (197222057)
                     ^ 736172467;
               } else {
                  var2 = -1303445081;
                  var2 = lg.I(var2, -498832558);
               }
               break;
            case -454798865:
               if (!(var1.packet instanceof PlayerMoveC2SPacket)) {
                  var2 = -107759062;
                  var2 = lg.H(var2, 2031754872);
               } else {
                  var2 = -908183969;
                  var2 = lg.G(var2, -1738469760);
               }
               break;
            case -454798864:
               if (!this.i) {
                  var2 = -678008086;
                  var2 = lg.F(var2, -1883383934);
               } else {
                  var2 = (
                        381687018
                              / 5
                              / 9
                           ^ -300980599
                     )
                     - 162117653;
               }
         }
      }
   }

   private void i() {
      int var1 = 1230464548;
      var1 = lg.t(var1, 1820205866);

      while (true) {
         switch (var1) {
            case -1681517775:
               FullbrightBridge.sky(0);
            case -1681517772:
               if (!this.f) {
                  var1 = (1922902246) - 594246668 + (-1411129549) - 1599043803;
               } else {
                  var1 = Math.max(1596841651, 948352855) ^ -991179387;
               }
               break;
            case -1681517774:
               if (this.a.player != null) {
                  var1 = 1244734095 + -1983739292 ^ 1211482048;
               } else {
                  var1 = 1596841651;
                  var1 = lg.r(var1, -1206875541);
               }
               break;
            case -1681517773:
               if (this.a.player.input != null) {
                  var1 = 1880980996;
                  var1 = lg.s(var1, 1961881329);
               } else {
                  var1 = Math.max(1596841651, 948352855) ^ -991179387;
               }
               break;
            case -1681517771:
            default:
               this.k();
               if (this.h) {
                  var1 = Math.max(-1796260906, -577761766) + (-1103756002);
               } else {
                  var1 = Math.max(1596841651, 948352855) ^ -991179387;
               }
               break;
            case -1681517770:
               return;
            case -1681517769:
               this.g(this.a.player.input.playerInput, (boolean)(0));
               var1 = Math.max(1596841651, 948352855) ^ -991179387;
               break;
            case -1681517768:
               if (this.i) {
                  var1 = 39329879 + (-1720847651);
               } else {
                  var1 = 1596841651;
                  var1 = lg.q(var1, -931094906);
               }
         }
      }
   }

   private void j(PacketEvent.Sent var1) {
      int var4 = Math.max(1108001891 ^ 1157770948, 1100376412)
         - (-937351709)
         - (1502562520);

      label78:
      while (true) {
         Packet var3;
         switch (var4) {
            case 535165601:
            default:
               this.k();
               if (var1.connection != this.j) {
                  var4 = -1850548334;
                  var4 = lg.ak(var4, -1990758211);
               } else {
                  var4 = 1125823706;
                  var4 = lg.aj(var4, -1223037168);
               }
               continue;
            case 535165602:
               jA.m(
                  Float.intBitsToFloat(-1082130432),
                  0,
                  0,
                  (boolean)((int)-865301621L ^ true),
                  Float.intBitsToFloat(1065353216),
                  Float.intBitsToFloat(0),
                  (boolean)(1),
                  0,
                  1,
                  (boolean)(0),
                  Float.intBitsToFloat(0)
               );
               iO.l(Float.intBitsToFloat(-1082130432));
               return;
            case 535165603:
               return;
            case 535165604:
               if (var1.packet instanceof ClientTickEndC2SPacket) {
                  var4 = (
                        Math.max(
                              (1709327030) / 8 / 13, -619177259
                           )
                           ^ 2145008322
                     )
                     + -1597699606;
               } else {
                  var4 = (1869058337)
                     - -294347903
                     + (992909475)
                     + 65033182
                     + (1608784005);
               }
               continue;
            case 535165605:
               return;
            case 535165606:
               var3 = var1.packet;
               if (var3 instanceof PlayerInputC2SPacket) {
                  var4 = Math.max(
                        1879099769 * -1073303941, -1804532483
                     )
                     ^ 442653221;
               } else {
                  var4 = 510332174;
                  var4 = lg.am(var4, 1143373423);
               }
               break;
            case 535165607:
               this.i = (boolean)(1);
               var4 = 2037411738;
               var4 = lg.al(var4, 2000215806);
               continue;
            case 535165608:
               this.e = (boolean)(1);
               this.f = this.g = (boolean)(0);
               if (this.h) {
                  var4 = 1403267612 / (12) - (991768070)
                     ^ 567268722
                     ^ -168753916;
               } else {
                  var4 = ((2037411738) + 1981418253) / 8
                     - (1152728684)
                     + -902178534
                     + (-1670377312);
               }
               continue;
         }

         while (true) {
            switch (var4) {
               case -934981373:
                  if (!(var1.packet instanceof PlayerMoveC2SPacket)) {
                     var4 = 2037411738;
                     var4 = lg.ar(var4, 751069665);
                     continue label78;
                  }

                  var4 = -1668020843;
                  var4 = lg.as(var4, 690459596);
                  break;
               case -934981372:
                  vS.A(Double.longBitsToDouble(Long.parseUnsignedLong("56tvlstb6i4m4", 32) ^ -1402882384966643004L), -6);
               case -934981371:
                  this.g = (boolean)(1);
                  var4 = 2037411738;
                  var4 = lg.at(var4, -1188844550);
                  continue label78;
               case -934981370:
               default:
                  PlayerInputC2SPacket var2 = (PlayerInputC2SPacket)var3;
                  this.f = (boolean)(1);
                  this.k = var2.input();
                  if (var1.packet == this.l) {
                     var4 = Math.max(
                              1976311465 + (1674793817) + (1616217064),
                              1881981766
                           )
                           * (-224374825)
                        ^ -560273982;
                  } else {
                     var4 = -139737848 * -1179966251 * -1974251957 * (-1354922101)
                        ^ -573680530;
                  }

                  while (true) {
                     switch (var4) {
                        case -486507514:
                           if (!this.h) {
                              var4 = (2037411738 + (1981418253)) / (8)
                                 - 1152728684
                                 + -902178534
                                 + -1670377312;
                              continue label78;
                           }

                           var4 = 331682746;
                           var4 = lg.ap(var4, 660959329);
                           break;
                        case -486507513:
                           if (!this.i) {
                              var4 = ((2037411738) + 1981418253) / 8
                                 - 1152728684
                                 + (-902178534)
                                 + (-1670377312);
                              continue label78;
                           }

                           var4 = -1130190781;
                           var4 = lg.aq(var4, 122230012);
                           break;
                        case -486507512:
                        default:
                           if (this.m) {
                              var4 = (1519965055) + -35643123 + -1970829443;
                           } else {
                              var4 = -139737848;
                              var4 = lg.an(var4, 1357108072);
                           }
                           break;
                        case -486507511:
                           this.h = (boolean)(1);
                           this.i = (boolean)(0);
                           var4 = 2037411738;
                           var4 = lg.ao(var4, -1322752227);
                           continue label78;
                        case -486507510:
                           this.h = (boolean)(0);
                           this.m();
                           var4 = (2037411738 + 1981418253) / 8
                              - 1152728684
                              + -902178534
                              + (-1670377312);
                           continue label78;
                        case -486507509:
                           sC.q(1);
                           var4 = Math.max(
                                 (-987554490 ^ 2021423454 ^ 845179535)
                                    / (10),
                                 2047594443
                              )
                              ^ 1910015795;
                     }
                  }
            }
         }
      }
   }

   private void k() {
      int var2 = 247537619;
      var2 = lg.P(var2, 168397159);

      ClientConnection var10000;
      label32:
      while (true) {
         switch (var2) {
            case -1119136318:
               var10000 = this.a.getNetworkHandler().getConnection();
               var2 = Math.max(-2080730333, 1346378940) * (-118066287) * 728533829
                     + 1148520978
                  ^ -1321615640;
               break label32;
            case -1119136317:
               var10000 = null;
               var2 = -2080730333;
               var2 = lg.N(var2, -1709941147);
               break label32;
            case -1119136316:
               uw.a();
            case -1119136319:
            default:
               if (this.a.getNetworkHandler() == null) {
                  var2 = -1690172530;
                  var2 = lg.M(var2, 1164395392);
               } else {
                  var2 = 360392712;
                  var2 = lg.L(var2, -253832455);
               }
         }
      }

      switch (var2) {
         case -2036260970:
         default:
            ClientConnection var1 = var10000;
            if (var1 == this.j) {
               var2 = -70844797;
               var2 = lg.O(var2, 862400261);
            } else {
               var2 = (1252141660) / (14) / (14) * -1323602563
                  + (1608415045);
            }

            switch (var2) {
               case -159105587:
                  oY.q(-1, (boolean)(1), true);
                  lo.e(Double.longBitsToDouble(Long.parseUnsignedLong("fnhk86p4c4e1", 32) ^ 4052734171448480193L), 6);
               case -159105585:
               default:
                  return;
               case -159105586:
                  this.l();
                  this.j = var1;
                  this.m();
                  return;
            }
         case -2036260969:
      }
   }

   private void l() {
      this.j = null;
      this.k = null;
      this.l = null;
      this.e = this.f = this.g = this.h = this.i = (boolean)(0);
   }

   private void m() {
      int var5 = 324310967;
      var5 = lg.p(var5, -354661129);

      while (true) {
         switch (var5) {
            case 2084153536:
            default:
               if (!this.c) {
                  var5 = (-1809249423) / 8 + (-1984657582);
               } else {
                  var5 = -1424615621 - 786198134;
               }
               break;
            case 2084153537:
               if (!this.h) {
                  var5 = 637675069 * (683314537)
                     - 581543136
                     + (1501538510)
                     - -790650065;
               } else {
                  var5 = -1424615621 - 786198134;
               }
               break;
            case 2084153538:
               IListener[] var1 = this.b;
               int var2 = var1.length;
               int var3 = 0;
               var5 = (-2060507626 / (4) ^ -1454871119)
                  - 761942212
                  - (-1192331589);

               while (true) {
                  switch (var5) {
                     case 1638587574:
                        IListener var4 = var1[var3];
                        AliceClient.EVENT_BUS.unsubscribe(var4);
                        var3++;
                        var5 = 1925538211;
                        var5 = lg.o(var5, -1426532415);
                        break;
                     case 1638587575:
                        this.d = (boolean)(0);
                        this.l();
                        return;
                     case 1638587577:
                        fd.m((boolean)(1), (boolean)((int)666029666L ^ true), -1);
                     case 1638587576:
                     default:
                        if (var3 < var2) {
                           var5 = (1886992649) * -2124036137 ^ -618972871;
                        } else {
                           var5 = 1490324213;
                           var5 = lg.n(var5, 1456922212);
                        }
                  }
               }
            case 2084153539:
               uL.s(Float.intBitsToFloat(1056964608), Float.intBitsToFloat(1120403456));
               var5 = -478170329 * -1839896787 / (16) ^ 312145876;
               break;
            case 2084153540:
               if (!this.d) {
                  var5 = 2136598866;
                  var5 = lg.m(var5, -1107609942);
               } else {
                  var5 = 2029743777;
                  var5 = lg.l(var5, 1960927734);
               }
               break;
            case 2084153541:
               return;
         }
      }
   }

}
