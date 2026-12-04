package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.core.event.events.PacketEvent;
import com.nnpg.aliceclient.core.module.AttachmentScope;
import com.nnpg.aliceclient.core.module.Module;
import com.nnpg.aliceclient.modules.DelegatingInput;
import com.nnpg.aliceclient.modules.GrimCombatCoordinator;
import com.nnpg.aliceclient.modules.autobuild.FluidWork;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.function.UnaryOperator;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.input.Input;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket;
import net.minecraft.util.PlayerInput;
import net.minecraft.util.math.MathHelper;

public final class dN {
   private final MinecraftClient a = MinecraftClient.getInstance();
   private final GrimCombatCoordinator.Participant b;
   private final UnaryOperator<PlayerInput> c;
   private final AttachmentScope.Reference<Module> d;
   private static final List<eC> e = new ArrayList<>();
   private static final List<eC> f = new ArrayList<>();
   private float g;
   private float h;
   private boolean i;
   private ux j;
   private ClientPlayerEntity k;
   private ClientPlayerEntity l;
   private Float m;
   private boolean n;
   private boolean o;
   private float p;
   private float q;
private static void a(List<eC> var0, ClientPlayerEntity var1, dN var2) {
      h(var0, var1, null);
      var0.add(new eC(new WeakReference<>(var1), new WeakReference<>(var2)));
   }

   public dN(GrimCombatCoordinator.Participant var1, UnaryOperator<PlayerInput> var2) {
      this.b = var1;
      this.c = var2;
      this.d = null;
   }

   public dN(AttachmentScope.Reference<Module> var1) {
      this.b = null;
      this.c = null;
      this.d = Objects.requireNonNull(var1, "attachment");
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void b() {
      int var2 = 815075166;
      var2 = tG.aD(var2, 188944855);

      while (true) {
         switch (var2) {
            case -552925209:
               try {
                  this.k();
               } catch (Throwable var4) {
                  var2 = Math.max(
                        (1736428465) / 14 / (9), 435157210
                     )
                     ^ -1944078722
                     ^ -770775320;
                  switch (var2) {
                     case 1207871563:
                        GrimCombatCoordinator.serverSlot();
                        oV.a();
                     case 1207871564:
                  }

                  this.i = (boolean)(1);
                  this.c();
                  this.m();
                  throw var4;
               }

               var2 = 451605997;
               var2 = tG.aB(var2, 1082670439);
               break;
            case -552925208:
               sC.aa((boolean)((int)1030858401L ^ true), 0, 10477);
            case -552925206:
            default:
               if (this.i) {
                  var2 = 362427680;
                  var2 = tG.aA(var2, 544881337);
               } else {
                  var2 = Math.max(231162620, 1373071857) + (-1925997066);
               }
               break;
            case -552925207:
               return;
            case -552925205:
               return;
            case -552925204:
               this.i = (boolean)(1);
               this.c();
               this.m();
               var2 = 1781862675;
               var2 = tG.aC(var2, -211836586);
         }
      }
   }

   private void c() {
      h(e, this.k, this);
      h(f, this.l, this);
      this.n = (boolean)(0);
      this.o = (boolean)(0);
      this.k = null;
      this.l = null;
      this.m = null;
   }

   private Module d() {
      int var1 = 754467106 * (-366610641) + -1263499315 - (-1501202894);

      Module var10000;
      label29:
      while (true) {
         switch (var1) {
            case 1417729240:
               var10000 = this.d.get();
               var1 = 2012406092;
               var1 = tG.f(var1, -140758682);
               break label29;
            case 1417729241:
            default:
               if (this.d != null) {
                  var1 = -398752624;
                  var1 = tG.b(var1, -1815017814);
               } else {
                  var1 = (-1816363469 - (-1979761001) ^ 1472390052)
                     - (167708509);
               }
               break;
            case 1417729242:
               if (this.i) {
                  var1 = 2022511690;
                  var1 = tG.d(var1, -714082484);
               } else {
                  var1 = 1151457330;
                  var1 = tG.c(var1, -1712977784);
               }
               break;
            case 1417729243:
               var10000 = null;
               var1 = 2012406092;
               var1 = tG.e(var1, 1100311618);
               break label29;
            case 1417729244:
               cR.n(1000, 0, 1);
               var1 = 2051168527;
               var1 = tG.a(var1, 2050421774);
         }
      }

      while (true) {
         switch (var1) {
            case -169040180:
            default:
               return var10000;
            case -169040179:
               uC.d();
               fI.c(1379, -1);
               var1 = (Math.max(72972420, -860817677) ^ -1412547110) - -735098756;
         }
      }
   }

   public void e(Float var1) {
      int var4 = Math.max(-1371338460, 498513996) - (105759575);

      while (true) {
         switch (var4) {
            case 392754416:
               return;
            case 392754417:
               if (this.d != null) {
                  var4 = -1008362633;
                  var4 = tG.aM(var4, -1022520806);
               } else {
                  var4 = 2039986009 + (1808758154) - (-838977551);
               }
               break;
            case 392754418:
               ClientPlayerEntity var2 = this.a.player;
               if (var2 == null) {
                  var4 = 749485269;
                  var4 = tG.aQ(var4, 868257235);
               } else {
                  var4 = 621982036;
                  var4 = tG.aP(var4, 1545253346);
               }

               while (true) {
                  float var10000;
                  switch (var4) {
                     case -288357723:
                     default:
                        this.m();
                        return;
                     case -288357722:
                        throw null;
                     case -288357721:
                        this.m();
                        return;
                     case -288357720:
                        if (var1 == null) {
                           var4 = 1483671364 / (7) - (500310764);
                        } else {
                           var4 = Math.max(
                                 Math.max(-1195552142 - (-837417475), -670885669),
                                 -620665186
                              )
                              ^ 74927834;
                        }
                        continue;
                     case -288357719:
                        var10000 = var2.getYaw();
                        var4 = Math.max(
                              -797943976 * (-1624446571) ^ 189369672 ^ -1762839582,
                              -1338956412
                           )
                           ^ 196072680;
                        break;
                     case -288357718:
                        if (this.c == null) {
                           var4 = Math.max(
                                    Math.max(1083854906 - 1195421701, 1990257870),
                                    -1499971033
                                 )
                                 * -1140201371
                              + -1350965914;
                        } else {
                           var4 = Math.max(430411290, -1302201782) + -718769007;
                        }
                        continue;
                     case -288357717:
                        this.n(var2);
                        return;
                     case -288357716:
                        if (this.d == null) {
                           var4 = (
                                 -385102771 / 12 + 767981744 ^ -1456688137
                              )
                              - -663477945
                              + (1146333614);
                        } else {
                           var4 = Math.max(430411290, -1302201782) + (-718769007);
                        }
                        continue;
                     case -288357715:
                        var10000 = GrimCombatCoordinator.serverYaw();
                        var4 = -797943976;
                        var4 = tG.aT(var4, 1062108016);
                        break;
                     case -288357714:
                        if (this.m == null) {
                           var4 = Math.max(
                                 Math.max(-308384277, -172491517) + (784992645)
                                    ^ -606783709,
                                 -275012137
                              )
                              - (277294849);
                        } else {
                           var4 = 430411290;
                           var4 = tG.aU(var4, 794590808);
                        }
                        continue;
                     case -288357713:
                        if (GrimCombatCoordinator.serverLookKnown()) {
                           var4 = -531783902
                              + (-883380853)
                              + (-2128987161)
                              - 1039173095;
                        } else {
                           var4 = -100725590;
                           var4 = tG.aS(var4, -143263406);
                        }
                        continue;
                     case -288357712:
                        this.m = null;
                        var4 = 2137703831;
                        var4 = tG.aR(var4, 1142801315);
                        continue;
                  }

                  switch (var4) {
                     case -1147211412:
                     default:
                        float var3 = var10000;
                        this.m = var3 + MathHelper.wrapDegrees(var1 - var3);
                        var4 = 2137703831
                              / (9)
                              / (8)
                              / (10)
                           + 1480568359
                           + (-1771895106);
                        break;
                     case -1147211411:
                        throw null;
                  }
               }
            case 392754420:
               af.j();
               ma.d(Long.parseUnsignedLong("3fripb8lus2nj", 32) ^ 4030256960362121969L, 0);
            case 392754419:
               if (this.d() == null) {
                  var4 = -600060104;
                  var4 = tG.aO(var4, 2013929825);
               } else {
                  var4 = 2039986009;
                  var4 = tG.aN(var4, -934609515);
               }
               break;
            case 392754421:
            default:
               if (!this.i) {
                  var4 = ((-2047583289) - -104875357 ^ -955400192) + -869297203;
               } else {
                  var4 = -600060104;
                  var4 = tG.aL(var4, 603806110);
               }
         }
      }
   }

   public void f(float var1) {
      int var4 = Math.max(-111854566 * -1199974463, -184165403) + -1574387432
         ^ -11264627;

      while (true) {
         switch (var4) {
            case 1752858992:
            default:
               if (!this.i) {
                  var4 = -1504432476;
                  var4 = tG.Z(var4, 524811214);
               } else {
                  var4 = 697881811;
                  var4 = tG.Y(var4, -1663247991);
               }
               break;
            case 1752858993:
               if (this.d() == null) {
                  var4 = 697881811;
                  var4 = tG.ab(var4, 1569332719);
               } else {
                  var4 = Math.max(
                           Math.max(-1563288495 + -1187783877, -1690601486),
                           1162546746
                        )
                        / (15)
                     + (1649932667);
               }
               break;
            case 1752858994:
               return;
            case 1752858995:
               ClientPlayerEntity var2 = this.a.player;
               if (var2 == null) {
                  var4 = Math.max(
                        -1404411705 * (537518797) - 189086519 - 594659690,
                        1559325962
                     )
                     + 1915745791;
               } else {
                  var4 = 446644204;
                  var4 = tG.ac(var4, 1409157240);
               }

               label115:
               while (true) {
                  dN var3;
                  switch (var4) {
                     case -819895548:
                        return;
                     case -819895547:
                        if (this.d == null) {
                           var4 = (-2107928766 - (-2074995325))
                                 * 412995295
                                 * -938822377
                                 * -390552007
                              + (959674955);
                        } else {
                           var4 = 1388568380;
                           var4 = tG.ad(var4, -106312834);
                        }
                        continue;
                     case -819895546:
                        this.o = (boolean)(1);
                        this.h = MathHelper.clamp(var1, Float.intBitsToFloat(-1028390912), Float.intBitsToFloat(1119092736));
                        var2.setPitch(this.h);
                        return;
                     case -819895545:
                        var3 = g(f, var2);
                        if (var3 == this) {
                           var4 = 69668852;
                           var4 = tG.ah(var4, -287125513);
                        } else {
                           var4 = -2131238099;
                           var4 = tG.ag(var4, 969621832);
                        }
                        break;
                     case -819895544:
                        this.q = var2.getPitch();
                        var4 = -1486591005;
                        var4 = tG.af(var4, -841812731);
                        continue;
                     case -819895543:
                     default:
                        return;
                     case -819895542:
                        h(f, var2, null);
                        if (!this.o) {
                           var4 = (
                                 (-527840719) * (742346893) * 2015411975
                                    ^ 1555581438
                              )
                              + 2039979401
                              - -728666474;
                        } else {
                           var4 = -1486591005;
                           var4 = tG.ae(var4, 1751431178);
                        }
                        continue;
                  }

                  label113:
                  while (true) {
                     switch (var4) {
                        case -2100612251:
                           if (this.l == var2) {
                              var4 = ((2022779161) - -617864985) * (-163278069)
                                 + (-626567837)
                                 + -1479553569;
                           } else {
                              var4 = -2131238099;
                              var4 = tG.ai(var4, -1944946220);
                           }
                           continue;
                        case -2100612250:
                           if (this.l != var2) {
                              var4 = -2009366476;
                              var4 = tG.as(var4, 500522626);
                           } else {
                              var4 = 622919488;
                              var4 = tG.ar(var4, -1074956344);
                           }
                           continue;
                        case -2100612249:
                        default:
                           if (this.o) {
                              var4 = (-1610705623) * (111535451) / (11)
                                 ^ 2077515313;
                           } else {
                              var4 = Math.max(
                                    (-2131238099) * 979023335 + 1298097733,
                                    1311105441
                                 )
                                 - -883249608;
                           }
                           continue;
                        case -2100612248:
                           if (!i(var2.getPitch(), this.h)) {
                              var4 = Math.max(
                                    (-2131238099) * 979023335 + 1298097733,
                                    1311105441
                                 )
                                 - -883249608;
                           } else {
                              var4 = 2029123056;
                              var4 = tG.aj(var4, -898281864);
                           }
                           continue;
                        case -2100612247:
                           if (var3 != null) {
                              var4 = -475404384;
                              var4 = tG.ak(var4, -1570876984);
                           } else {
                              var4 = -2011469334 * 1864732611 ^ 1459902310;
                           }
                           break;
                        case -2100612246:
                           this.l = var2;
                           a(f, var2, this);
                           var4 = -1486591005 + 948679088 + -281983629;
                           continue label115;
                        case -2100612245:
                           uz.m(0, 0);
                           var4 = 1909508547;
                           var4 = tG.X(var4, 1033776632);
                           continue;
                        case -2100612244:
                           h(f, this.l, this);
                           var4 = (
                                    (622919488 - 2059593607) / (11)
                                       ^ 311423021
                                 )
                                 / (11)
                              - 2068159482;
                           continue;
                     }

                     while (true) {
                        float var10001;
                        switch (var4) {
                           case -1764150184:
                              var10001 = var2.getPitch();
                              var4 = 608621889;
                              var4 = tG.ap(var4, 126646819);
                              break;
                           case -1764150183:
                              if (var3.l == var2) {
                                 var4 = 1782983506;
                                 var4 = tG.am(var4, -423072176);
                              } else {
                                 var4 = (-2011469334) * 1864732611 ^ 1459902310;
                              }
                              continue;
                           case -1764150182:
                           default:
                              if (var3.o) {
                                 var4 = -1399072582;
                                 var4 = tG.al(var4, -481123792);
                              } else {
                                 var4 = -2011469334 * (1864732611) ^ 1459902310;
                              }
                              continue;
                           case -1764150181:
                              var10001 = var3.q;
                              var4 = (608621889) * -513447831 / (2)
                                 - -586148105;
                              break;
                           case -1764150180:
                              if (i(var2.getPitch(), var3.h)) {
                                 var4 = 1849031682;
                                 var4 = tG.ao(var4, 402473794);
                              } else {
                                 var4 = -2011469334;
                                 var4 = tG.an(var4, 460897901);
                              }
                              continue;
                           case -1764150179:
                              throw null;
                        }

                        switch (var4) {
                           case 412768478:
                           default:
                              this.q = var10001;
                              var4 = 2029123056;
                              var4 = tG.aq(var4, -927718085);
                              continue label113;
                           case 412768479:
                              throw null;
                        }
                     }
                  }
               }
            case 1752858996:
               as.y((boolean)(1), (boolean)((int)182985867L ^ true), -1, 1);
               nu.s(
                  -5,
                  -1,
                  0,
                  0,
                  -6,
                  -1,
                  14872
               );
               return;
            case 1752858997:
               if (this.d != null) {
                  var4 = (386244528) - -429813858 - (-936800607);
               } else {
                  var4 = -1563288495;
                  var4 = tG.aa(var4, 14291331);
               }
         }
      }
   }

   private static dN g(List<eC> var0, ClientPlayerEntity var1) {
      label61: {
         int var7 = 1927583272;
         var7 = tG.Q(var7, -367435041);
         dN var2;
         Iterator var3;
         switch (var7) {
            case -1440411452:
               break label61;
            case -1440411451:
            default:
               var2 = null;
               var3 = var0.iterator();
               var7 = -1946944180 + (-1845588617) + 980925003;
         }

         label60:
         while (true) {
            switch (var7) {
               case 1483359501:
                  return var2;
               case 1483359502:
               default:
                  if (var3.hasNext()) {
                     var7 = -1641106332;
                     var7 = tG.L(var7, -956072080);
                  } else {
                     var7 = 1973271698;
                     var7 = tG.K(var7, -1010918453);
                  }
                  break;
               case 1483359503:
                  eC var4 = (eC)var3.next();
                  ClientPlayerEntity var5 = var4.a().get();
                  dN var6 = var4.b().get();
                  if (var5 != null) {
                     var7 = Math.max(-100078768, -2099165249)
                           / 3
                           * (-579589481)
                        - 1358987789;
                  } else {
                     var7 = 452294903;
                     var7 = tG.M(var7, -1999207479);
                  }

                  while (true) {
                     switch (var7) {
                        case 786094811:
                           var3.remove();
                           var7 = -1667105720;
                           var7 = tG.O(var7, 1882143353);
                           break;
                        case 786094812:
                           if (var5 == var1) {
                              var7 = -1537818514;
                              var7 = tG.P(var7, 1194881686);
                           } else {
                              var7 = Math.max(-1667105720 ^ -883691797, -1688773302)
                                    + (1008207715)
                                 ^ -1198338697
                                 ^ 37883310;
                           }
                           break;
                        case 786094813:
                           sL.g(
                              (boolean)((int)-1541895139L ^ true),
                              false,
                              (boolean)((int)306670535L ^ true),
                              (boolean)(1),
                              (boolean)((int)-1627057712L ^ true),
                              (boolean)(1),
                              (boolean)((int)1015760453L ^ true)
                           );
                           var7 = Math.max((-1328340996) - (906343262), 969244966)
                              - -346939889;
                           break;
                        case 786094814:
                           var2 = var6;
                           var7 = Math.max(-1667105720 ^ -883691797, -1688773302)
                                 + 1008207715
                              ^ -1198338697
                              ^ 37883310;
                           break;
                        case 786094815:
                           var7 = (-1946944180) + -1845588617 + 980925003;
                           continue label60;
                        case 786094816:
                        default:
                           if (var6 == null) {
                              var7 = 452294903;
                              var7 = tG.N(var7, -1360978996);
                           } else {
                              var7 = Math.max(
                                    -2049782226
                                       + -2122823559
                                       + (440969742),
                                    940916525
                                 )
                                 - (154821713);
                           }
                     }
                  }
               case 1483359504:
                  break label60;
            }
         }
      }

      iu.R(Double.longBitsToDouble(Long.parseUnsignedLong("driq0n6oqo160", 32) ^ -2149553230845311808L));
      as.x((boolean)(0), (boolean)(1), (boolean)((int)2139760308L ^ true));
      return null;
   }

   private static void h(List<eC> var0, ClientPlayerEntity var1, dN var2) {
      int var7 = -2106136190 + (1689031343);
      switch (var7) {
         case -417104847:
         default:
            Iterator var3 = var0.iterator();
            var7 = -1310369181 ^ 1207200530 ^ -851711096;

            label56:
            while (true) {
               ClientPlayerEntity var5;
               dN var6;
               switch (var7) {
                  case 992664310:
                     eC var4 = (eC)var3.next();
                     var5 = var4.a().get();
                     var6 = var4.b().get();
                     if (var5 != null) {
                        var7 = -1458528296;
                        var7 = tG.av(var7, -1421446397);
                     } else {
                        var7 = (
                                 Math.max(82360716 - (1611721687), -1490871984)
                                    ^ -289930443
                              )
                              + (-2010853653)
                           ^ 1134430742;
                     }
                     break;
                  case 992664311:
                     my.a();
                     gt.j(
                        Double.longBitsToDouble(Long.parseUnsignedLong("29r4jdabjc18l", 32) ^ -7269773612470106859L),
                        Float.intBitsToFloat(-1082130432),
                        Float.intBitsToFloat(1120403456),
                        Float.intBitsToFloat(1056964608)
                     );
                     var7 = 2065518502;
                     var7 = tG.at(var7, -691063996);
                     continue;
                  case 992664312:
                     return;
                  case 992664313:
                  default:
                     if (var3.hasNext()) {
                        var7 = 668553753 - 1084582744 ^ -602325961;
                     } else {
                        var7 = -432962748;
                        var7 = tG.au(var7, -2005957972);
                     }
                     continue;
               }

               while (true) {
                  switch (var7) {
                     case -1843272889:
                     default:
                        if (var6 != null) {
                           var7 = (667384547 + 729832375) / 4
                              + (-190857427)
                              - (496203099)
                              + -1505516592;
                        } else {
                           var7 = 82360716;
                           var7 = tG.aw(var7, 745524538);
                        }
                        break;
                     case -1843272888:
                        if (var5 == var1) {
                           var7 = -2011657948;
                           var7 = tG.ax(var7, -9173096);
                        } else {
                           var7 = (685773369) + (-1289469317) - 1239576939;
                        }
                        break;
                     case -1843272887:
                        var7 = -1310369181 ^ 1207200530 ^ -851711096;
                        continue label56;
                     case -1843272886:
                        if (var2 != null) {
                           var7 = 150637227 / 4 ^ -1876999706;
                        } else {
                           var7 = (
                                    Math.max((82360716) - (1611721687), -1490871984)
                                       ^ -289930443
                                 )
                                 + -2010853653
                              ^ 1134430742;
                        }
                        break;
                     case -1843272885:
                        O.d(
                           Double.longBitsToDouble(Long.parseUnsignedLong("fmc95fpjggluo", 32) ^ -4961518189654026280L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("b8a3fqc2glbp4", 32) ^ 853555081500077860L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("bqjostc928nt4", 32) ^ -186023163658477660L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("72js47qlijs26", 32) ^ 8164890054140489798L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("7k6o54v8krk5", 32) ^ 4886643267351506565L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("kqsopuevlsob", 32) ^ 3858345523249083147L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("4o6ni1tl3a5as", 32) ^ 8352754606932301148L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("2vqjbc6vi58sb", 32) ^ 1155854321936671627L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("6rfomoeuo8ef4", 32) ^ -3287884173003179548L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("2q0gfg3qflsmu", 32) ^ -7858201353267776802L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("26sldrh7r87h4", 32) ^ -2058516817920123356L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("701tf1ngsq70h", 32) ^ 3460927312815266833L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("ascnriqv94i3", 32) ^ 4996066335838736963L)
                        );
                        FluidWork.demandChoice(
                           (boolean)(0),
                           (boolean)((int)-163045463L ^ true),
                           (boolean)((int)-760064284L ^ true),
                           (boolean)((int)-1494996112L ^ true)
                        );
                     case -1843272890:
                        var3.remove();
                        var7 = (685773369) + -1289469317 - (1239576939);
                        break;
                     case -1843272884:
                        if (var2 == var6) {
                           var7 = (
                                    Math.max(82360716 - 1611721687, -1490871984)
                                       ^ -289930443
                                 )
                                 + -2010853653
                              ^ 1134430742;
                        } else {
                           var7 = (685773369) + (-1289469317) - 1239576939;
                        }
                  }
               }
            }
         case -417104846:
            ly.I(1000, 0, Double.longBitsToDouble(Long.parseUnsignedLong("bko4gpdlala3b", 32) ^ 396475970550933611L));
            jI.t((boolean)((int)-13010446L ^ true), (boolean)((int)515085587L ^ true), 12);
      }
   }

   private static boolean i(float var0, float var1) {
      int var2 = 1517789278;
      var2 = tG.aK(var2, 745163024);

      int var10000;
      label20:
      while (true) {
         switch (var2) {
            case -2143909774:
            default:
               if (Float.floatToIntBits(var0) == Float.floatToIntBits(var1)) {
                  var2 = -2105180608;
                  var2 = tG.aI(var2, 1832350277);
               } else {
                  var2 = 625906698;
                  var2 = tG.aH(var2, -1251142078);
               }
               break;
            case -2143909773:
               var10000 = 0;
               var2 = 270479063;
               var2 = tG.aJ(var2, -820786919);
               break label20;
            case -2143909772:
               nX.g(-7, -4);
               aB.c(
                  2,
                  2,
                  13,
                  -2,
                  0,
                  1
               );
            case -2143909771:
               var10000 = 1;
               var2 = (270479063) / (16) - 139912014;
               break label20;
         }
      }

      switch (var2) {
         case -123007072:
            dk.g(Long.parseUnsignedLong("f3teo75b3ulhb", 32) ^ -1011664800503081430L, Long.parseUnsignedLong("4tl4n0k1dir13", 32) ^ -5680331077799472164L);
         case -123007073:
         default:
            return (boolean)var10000;
      }
   }

   public boolean j() {
      int var1 = -151458100 * (1664855717) - (-358135030)
         ^ 533512353
         ^ -48156727;

      int var10000;
      label25:
      while (true) {
         switch (var1) {
            case -2114934502:
            default:
               if (!this.n) {
                  var1 = -406010660;
                  var1 = tG.S(var1, 839467085);
               } else {
                  var1 = -1008658949;
                  var1 = tG.R(var1, -2064178430);
               }
               break;
            case -2114934501:
               var10000 = 1;
               var1 = -1964499964;
               var1 = tG.V(var1, -1671565964);
               break label25;
            case -2114934500:
               if (this.o) {
                  var1 = -1008658949;
                  var1 = tG.U(var1, -2005638894);
               } else {
                  var1 = 1741574723;
                  var1 = tG.T(var1, -1707174527);
               }
               break;
            case -2114934499:
               eJ.i(Float.intBitsToFloat(-1082130432), (boolean)((int)-497390771L ^ true), (boolean)(0));
               var1 = ((-1768975350 ^ 1464901866 ^ -1268735863) + (557505434))
                     * -1003936999
                  + (-1448120650);
               break;
            case -2114934498:
               var10000 = 0;
               var1 = -1964499964;
               var1 = tG.W(var1, 616066354);
               break label25;
         }
      }

      switch (var1) {
         case 922249238:
         default:
            return (boolean)var10000;
         case 922249239:
            throw null;
      }
   }

   public void k() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.IndexOutOfBoundsException: Index -1 out of bounds for length 0
      //   at java.base/jdk.internal.util.Preconditions.outOfBounds(Preconditions.java:100)
      //   at java.base/jdk.internal.util.Preconditions.outOfBoundsCheckIndex(Preconditions.java:106)
      //   at java.base/jdk.internal.util.Preconditions.checkIndex(Preconditions.java:302)
      //   at java.base/java.util.Objects.checkIndex(Objects.java:385)
      //   at java.base/java.util.ArrayList.remove(ArrayList.java:551)
      //   at org.jetbrains.java.decompiler.util.collections.ListStack.pop(ListStack.java:31)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.processBlock(ExprProcessor.java:312)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.processStatement(ExprProcessor.java:141)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:227)
      //
      // Bytecode:
      // 000: ldc_w -1078693570
      // 003: i2l
      // 004: ldc_w -1592396079
      // 007: i2l
      // 008: lxor
      // 009: l2i
      // 00a: ldc_w 2083784999
      // 00d: i2l
      // 00e: ldc_w 1649375162
      // 011: i2l
      // 012: lxor
      // 013: l2i
      // 014: invokestatic java/lang/Math.max (II)I
      // 017: ldc_w -1969875351
      // 01a: i2l
      // 01b: ldc_w -1354248508
      // 01e: i2l
      // 01f: lxor
      // 020: l2i
      // 021: invokestatic java/lang/Math.max (II)I
      // 024: ldc_w 1064066730
      // 027: i2l
      // 028: ldc_w 226832662
      // 02b: i2l
      // 02c: lxor
      // 02d: l2i
      // 02e: invokestatic java/lang/Math.max (II)I
      // 031: ldc2_w -1743414027
      // 034: l2i
      // 035: ldc_w 648984337
      // 038: ixor
      // 039: isub
      // 03a: istore 3
      // 03b: goto 1ed
      // 03e: aload 0
      // 03f: getfield com/nnpg/aliceclient/access/b/dN.i Z
      // 042: ifeq 2be
      // 045: goto 2e0
      // 048: return
      // 049: aload 0
      // 04a: aconst_null
      // 04b: putfield com/nnpg/aliceclient/access/b/dN.m Ljava/lang/Float;
      // 04e: aload 0
      // 04f: getfield com/nnpg/aliceclient/access/b/dN.a Lnet/minecraft/client/MinecraftClient;
      // 052: getfield net/minecraft/client/MinecraftClient.player Lnet/minecraft/client/network/ClientPlayerEntity;
      // 055: astore 1
      // 056: aload 0
      // 057: getfield com/nnpg/aliceclient/access/b/dN.d Lcom/nnpg/aliceclient/core/module/AttachmentScope$Reference;
      // 05a: ifnonnull 30d
      // 05d: goto 33a
      // 060: aload 1
      // 061: ifnonnull 365
      // 064: goto 382
      // 067: aload 0
      // 068: ldc2_w 1637714207
      // 06b: l2i
      // 06c: ldc_w 1637714207
      // 06f: ixor
      // 070: putfield com/nnpg/aliceclient/access/b/dN.n Z
      // 073: aload 0
      // 074: ldc_w -865728162
      // 077: i2l
      // 078: ldc_w -865728162
      // 07b: i2l
      // 07c: lxor
      // 07d: l2i
      // 07e: putfield com/nnpg/aliceclient/access/b/dN.o Z
      // 081: return
      // 082: aload 0
      // 083: getfield com/nnpg/aliceclient/access/b/dN.o Z
      // 086: ifeq 3a1
      // 089: goto 3e4
      // 08c: getstatic com/nnpg/aliceclient/access/b/dN.f Ljava/util/List;
      // 08f: aload 1
      // 090: aconst_null
      // 091: invokestatic com/nnpg/aliceclient/access/b/dN.h (Ljava/util/List;Lnet/minecraft/client/network/ClientPlayerEntity;Lcom/nnpg/aliceclient/access/b/dN;)V
      // 094: aload 1
      // 095: aload 0
      // 096: getfield com/nnpg/aliceclient/access/b/dN.q F
      // 099: invokevirtual net/minecraft/client/network/ClientPlayerEntity.setPitch (F)V
      // 09c: aload 0
      // 09d: ldc_w -688965652
      // 0a0: i2l
      // 0a1: ldc_w -688965652
      // 0a4: i2l
      // 0a5: lxor
      // 0a6: l2i
      // 0a7: putfield com/nnpg/aliceclient/access/b/dN.o Z
      // 0aa: goto 3ff
      // 0ad: aload 0
      // 0ae: getfield com/nnpg/aliceclient/access/b/dN.n Z
      // 0b1: ifeq 418
      // 0b4: goto 431
      // 0b7: getstatic com/nnpg/aliceclient/access/b/dN.e Ljava/util/List;
      // 0ba: aload 1
      // 0bb: aconst_null
      // 0bc: invokestatic com/nnpg/aliceclient/access/b/dN.h (Ljava/util/List;Lnet/minecraft/client/network/ClientPlayerEntity;Lcom/nnpg/aliceclient/access/b/dN;)V
      // 0bf: aload 1
      // 0c0: aload 0
      // 0c1: getfield com/nnpg/aliceclient/access/b/dN.p F
      // 0c4: invokevirtual net/minecraft/client/network/ClientPlayerEntity.setYaw (F)V
      // 0c7: aload 1
      // 0c8: aload 1
      // 0c9: getfield net/minecraft/client/network/ClientPlayerEntity.lastRenderYaw F
      // 0cc: aload 0
      // 0cd: getfield com/nnpg/aliceclient/access/b/dN.p F
      // 0d0: aload 1
      // 0d1: getfield net/minecraft/client/network/ClientPlayerEntity.lastRenderYaw F
      // 0d4: fsub
      // 0d5: ldc_w 1905980301
      // 0d8: i2l
      // 0d9: ldc_w 1318777741
      // 0dc: i2l
      // 0dd: lxor
      // 0de: l2i
      // 0df: invokestatic java/lang/Float.intBitsToFloat (I)F
      // 0e2: fmul
      // 0e3: fadd
      // 0e4: putfield net/minecraft/client/network/ClientPlayerEntity.renderYaw F
      // 0e7: aload 0
      // 0e8: ldc2_w 1943554543
      // 0eb: l2i
      // 0ec: ldc_w 1943554543
      // 0ef: ixor
      // 0f0: putfield com/nnpg/aliceclient/access/b/dN.n Z
      // 0f3: goto 44f
      // 0f6: return
      // 0f7: aload 0
      // 0f8: getfield com/nnpg/aliceclient/access/b/dN.o Z
      // 0fb: ifeq 487
      // 0fe: goto 4a2
      // 101: aload 1
      // 102: ifnull 4bd
      // 105: goto 4fe
      // 108: aload 1
      // 109: aload 0
      // 10a: getfield com/nnpg/aliceclient/access/b/dN.l Lnet/minecraft/client/network/ClientPlayerEntity;
      // 10d: if_acmpne 519
      // 110: goto 556
      // 113: getstatic com/nnpg/aliceclient/access/b/dN.f Ljava/util/List;
      // 116: aload 1
      // 117: invokestatic com/nnpg/aliceclient/access/b/dN.g (Ljava/util/List;Lnet/minecraft/client/network/ClientPlayerEntity;)Lcom/nnpg/aliceclient/access/b/dN;
      // 11a: aload 0
      // 11b: if_acmpne 574
      // 11e: goto 5b5
      // 121: aload 1
      // 122: invokevirtual net/minecraft/client/network/ClientPlayerEntity.getPitch ()F
      // 125: aload 0
      // 126: getfield com/nnpg/aliceclient/access/b/dN.h F
      // 129: invokestatic com/nnpg/aliceclient/access/b/dN.i (FF)Z
      // 12c: ifeq 5d2
      // 12f: goto 5ed
      // 132: aload 1
      // 133: aload 0
      // 134: getfield com/nnpg/aliceclient/access/b/dN.q F
      // 137: invokevirtual net/minecraft/client/network/ClientPlayerEntity.setPitch (F)V
      // 13a: goto 608
      // 13d: aload 0
      // 13e: getfield com/nnpg/aliceclient/access/b/dN.n Z
      // 141: ifeq 643
      // 144: goto 65c
      // 147: aload 1
      // 148: ifnull 672
      // 14b: goto 69b
      // 14e: aload 1
      // 14f: aload 0
      // 150: getfield com/nnpg/aliceclient/access/b/dN.k Lnet/minecraft/client/network/ClientPlayerEntity;
      // 153: if_acmpne 6d1
      // 156: goto 6fc
      // 159: getstatic com/nnpg/aliceclient/access/b/dN.e Ljava/util/List;
      // 15c: aload 1
      // 15d: invokestatic com/nnpg/aliceclient/access/b/dN.g (Ljava/util/List;Lnet/minecraft/client/network/ClientPlayerEntity;)Lcom/nnpg/aliceclient/access/b/dN;
      // 160: aload 0
      // 161: if_acmpne 717
      // 164: goto 740
      // 167: aload 1
      // 168: invokevirtual net/minecraft/client/network/ClientPlayerEntity.getYaw ()F
      // 16b: aload 0
      // 16c: getfield com/nnpg/aliceclient/access/b/dN.g F
      // 16f: invokestatic com/nnpg/aliceclient/access/b/dN.i (FF)Z
      // 172: ifeq 772
      // 175: goto 78d
      // 178: aload 1
      // 179: aload 0
      // 17a: getfield com/nnpg/aliceclient/access/b/dN.p F
      // 17d: invokevirtual net/minecraft/client/network/ClientPlayerEntity.setYaw (F)V
      // 180: aload 1
      // 181: aload 1
      // 182: getfield net/minecraft/client/network/ClientPlayerEntity.lastRenderYaw F
      // 185: aload 0
      // 186: getfield com/nnpg/aliceclient/access/b/dN.p F
      // 189: aload 1
      // 18a: getfield net/minecraft/client/network/ClientPlayerEntity.lastRenderYaw F
      // 18d: fsub
      // 18e: ldc_w -2053308660
      // 191: i2l
      // 192: ldc_w -1164116212
      // 195: i2l
      // 196: lxor
      // 197: l2i
      // 198: invokestatic java/lang/Float.intBitsToFloat (I)F
      // 19b: fmul
      // 19c: fadd
      // 19d: putfield net/minecraft/client/network/ClientPlayerEntity.renderYaw F
      // 1a0: goto 7aa
      // 1a3: aload 0
      // 1a4: invokevirtual com/nnpg/aliceclient/access/b/dN.c ()V
      // 1a7: goto 7cb
      // 1aa: nop
      // 1ab: invokestatic com/nnpg/aliceclient/bridge/builtin/ZoomBridge.scaling ()D
      // 1ae: pop2
      // 1af: ldc_w 996852259
      // 1b2: i2l
      // 1b3: ldc_w 996852259
      // 1b6: i2l
      // 1b7: lxor
      // 1b8: l2i
      // 1b9: ldc_w -1146239882
      // 1bc: i2l
      // 1bd: ldc_w -1146239874
      // 1c0: i2l
      // 1c1: lxor
      // 1c2: l2i
      // 1c3: ldc_w 284938943
      // 1c6: i2l
      // 1c7: ldc_w 284938943
      // 1ca: i2l
      // 1cb: lxor
      // 1cc: l2i
      // 1cd: ldc_w 797300994
      // 1d0: i2l
      // 1d1: ldc_w -797300996
      // 1d4: i2l
      // 1d5: lxor
      // 1d6: l2i
      // 1d7: ldc_w 1959908469
      // 1da: i2l
      // 1db: ldc_w 1959908469
      // 1de: i2l
      // 1df: lxor
      // 1e0: l2i
      // 1e1: invokestatic com/nnpg/aliceclient/access/b/iQ.h (ZIZII)I
      // 1e4: pop
      // 1e5: astore 2
      // 1e6: aload 0
      // 1e7: invokevirtual com/nnpg/aliceclient/access/b/dN.c ()V
      // 1ea: aload 2
      // 1eb: athrow
      // 1ec: return
      // 1ed: iload 3
      // 1ee: tableswitch -432 1949189078 1949189081 -422 -421 -432 158
      // 20c: iload 3
      // 20d: tableswitch -429 -1659154101 -1659154080 -106 -198 -395 -191 -422 -33 -261 -279 -236 -342 -250 -385 -278 -219 -352 -208 -166 -268 -180 130 -429 -149
      // 274: iload 3
      // 275: tableswitch -144 231610694 231610695 -203 -144
      // 28c: nop
      // 28d: aconst_null
      // 28e: athrow
      // 28f: ldc_w -401449205
      // 292: i2l
      // 293: ldc_w -401449205
      // 296: i2l
      // 297: lxor
      // 298: l2i
      // 299: ldc_w -1227046416
      // 29c: i2l
      // 29d: ldc_w -1227046376
      // 2a0: i2l
      // 2a1: lxor
      // 2a2: l2i
      // 2a3: ldc2_w 508097790
      // 2a6: l2i
      // 2a7: ldc_w 508097791
      // 2aa: ixor
      // 2ab: invokestatic com/nnpg/aliceclient/access/b/bB.q (IIZ)Z
      // 2ae: pop
      // 2af: ldc_w -726517943
      // 2b2: i2l
      // 2b3: ldc_w -726518623
      // 2b6: i2l
      // 2b7: lxor
      // 2b8: l2i
      // 2b9: invokestatic com/nnpg/aliceclient/access/b/gT.m (I)I
      // 2bc: pop
      // 2bd: return
      // 2be: ldc_w 1532794965
      // 2c1: i2l
      // 2c2: ldc_w 917702262
      // 2c5: i2l
      // 2c6: lxor
      // 2c7: l2i
      // 2c8: ldc_w -647203383
      // 2cb: i2l
      // 2cc: ldc_w -1902985261
      // 2cf: i2l
      // 2d0: lxor
      // 2d1: l2i
      // 2d2: isub
      // 2d3: ldc2_w 972500348
      // 2d6: l2i
      // 2d7: ldc_w 1479129762
      // 2da: ixor
      // 2db: ixor
      // 2dc: istore 3
      // 2dd: goto 1ed
      // 2e0: ldc2_w -2105821921
      // 2e3: l2i
      // 2e4: ldc_w -861925575
      // 2e7: ixor
      // 2e8: ldc_w 1299886612
      // 2eb: i2l
      // 2ec: ldc_w 216042831
      // 2ef: i2l
      // 2f0: lxor
      // 2f1: l2i
      // 2f2: invokestatic java/lang/Math.max (II)I
      // 2f5: ldc_w 1596677131
      // 2f8: i2l
      // 2f9: ldc_w -2057349710
      // 2fc: i2l
      // 2fd: lxor
      // 2fe: l2i
      // 2ff: ixor
      // 300: ldc2_w -1829295982
      // 303: l2i
      // 304: ldc_w 1300871333
      // 307: ixor
      // 308: iadd
      // 309: istore 3
      // 30a: goto 1ed
      // 30d: ldc_w 910551623
      // 310: i2l
      // 311: ldc_w 137463912
      // 314: i2l
      // 315: lxor
      // 316: l2i
      // 317: ldc_w -1940940059
      // 31a: i2l
      // 31b: ldc_w -92104274
      // 31e: i2l
      // 31f: lxor
      // 320: l2i
      // 321: imul
      // 322: ldc2_w -851417537
      // 325: l2i
      // 326: ldc_w -1464801193
      // 329: ixor
      // 32a: invokestatic java/lang/Math.max (II)I
      // 32d: ldc2_w 2146842110
      // 330: l2i
      // 331: ldc_w 1222440721
      // 334: ixor
      // 335: iadd
      // 336: istore 3
      // 337: goto 20c
      // 33a: ldc_w 1970268235
      // 33d: i2l
      // 33e: ldc_w -1010266897
      // 341: i2l
      // 342: lxor
      // 343: l2i
      // 344: ldc_w 1421294891
      // 347: i2l
      // 348: ldc_w 817289114
      // 34b: i2l
      // 34c: lxor
      // 34d: l2i
      // 34e: isub
      // 34f: ldc2_w -1457346085
      // 352: l2i
      // 353: ldc_w 998018262
      // 356: ixor
      // 357: imul
      // 358: ldc2_w 1646831033
      // 35b: l2i
      // 35c: ldc_w 1089643697
      // 35f: ixor
      // 360: iadd
      // 361: istore 3
      // 362: goto 20c
      // 365: ldc_w -148273462
      // 368: i2l
      // 369: ldc_w -1238206906
      // 36c: i2l
      // 36d: lxor
      // 36e: l2i
      // 36f: istore 3
      // 370: iload 3
      // 371: ldc_w -1730510263
      // 374: i2l
      // 375: ldc_w 563418922
      // 378: i2l
      // 379: lxor
      // 37a: l2i
      // 37b: invokestatic com/nnpg/aliceclient/access/b/tG.u (II)I
      // 37e: istore 3
      // 37f: goto 20c
      // 382: ldc_w 1997176428
      // 385: ldc_w 1702303990
      // 388: iadd
      // 389: ldc2_w -1800806865
      // 38c: l2i
      // 38d: ldc_w 658555324
      // 390: ixor
      // 391: ixor
      // 392: ldc_w 1980636369
      // 395: i2l
      // 396: ldc_w -1539101837
      // 399: i2l
      // 39a: lxor
      // 39b: l2i
      // 39c: isub
      // 39d: istore 3
      // 39e: goto 20c
      // 3a1: ldc_w 1790488313
      // 3a4: i2l
      // 3a5: ldc_w -1875377000
      // 3a8: i2l
      // 3a9: lxor
      // 3aa: l2i
      // 3ab: ldc2_w -909215179
      // 3ae: l2i
      // 3af: ldc_w 344974946
      // 3b2: ixor
      // 3b3: imul
      // 3b4: ldc2_w -1774512406
      // 3b7: l2i
      // 3b8: ldc_w -930999254
      // 3bb: ixor
      // 3bc: invokestatic java/lang/Math.max (II)I
      // 3bf: ldc2_w -1876930885
      // 3c2: l2i
      // 3c3: ldc_w -1741745179
      // 3c6: ixor
      // 3c7: invokestatic java/lang/Math.max (II)I
      // 3ca: ldc_w -1838879774
      // 3cd: i2l
      // 3ce: ldc_w 1648894483
      // 3d1: i2l
      // 3d2: lxor
      // 3d3: l2i
      // 3d4: ixor
      // 3d5: ldc_w -485161482
      // 3d8: i2l
      // 3d9: ldc_w 227574750
      // 3dc: i2l
      // 3dd: lxor
      // 3de: l2i
      // 3df: iadd
      // 3e0: istore 3
      // 3e1: goto 20c
      // 3e4: ldc2_w 704997453
      // 3e7: l2i
      // 3e8: ldc_w 2144200854
      // 3eb: ixor
      // 3ec: istore 3
      // 3ed: iload 3
      // 3ee: ldc_w 124954017
      // 3f1: i2l
      // 3f2: ldc_w -485346743
      // 3f5: i2l
      // 3f6: lxor
      // 3f7: l2i
      // 3f8: invokestatic com/nnpg/aliceclient/access/b/tG.v (II)I
      // 3fb: istore 3
      // 3fc: goto 20c
      // 3ff: ldc2_w 680844018
      // 402: l2i
      // 403: ldc_w -770412397
      // 406: ixor
      // 407: istore 3
      // 408: iload 3
      // 409: ldc2_w -900836977
      // 40c: l2i
      // 40d: ldc_w 313031842
      // 410: ixor
      // 411: invokestatic com/nnpg/aliceclient/access/b/tG.w (II)I
      // 414: istore 3
      // 415: goto 20c
      // 418: ldc2_w -28933783
      // 41b: l2i
      // 41c: ldc_w 73610773
      // 41f: ixor
      // 420: istore 3
      // 421: iload 3
      // 422: ldc2_w -375456134
      // 425: l2i
      // 426: ldc_w 1084796335
      // 429: ixor
      // 42a: invokestatic com/nnpg/aliceclient/access/b/tG.x (II)I
      // 42d: istore 3
      // 42e: goto 20c
      // 431: ldc2_w 1021715230
      // 434: l2i
      // 435: ldc_w -2037301266
      // 438: ixor
      // 439: ldc2_w 1949116869
      // 43c: l2i
      // 43d: ldc_w 1356533275
      // 440: ixor
      // 441: isub
      // 442: ldc2_w -1696427682
      // 445: l2i
      // 446: ldc_w -1837550312
      // 449: ixor
      // 44a: ixor
      // 44b: istore 3
      // 44c: goto 20c
      // 44f: ldc2_w 1947104698
      // 452: l2i
      // 453: ldc_w -1909734714
      // 456: ixor
      // 457: ldc_w -1650040443
      // 45a: i2l
      // 45b: ldc_w -1554516917
      // 45e: i2l
      // 45f: lxor
      // 460: l2i
      // 461: ixor
      // 462: ldc_w 179379866
      // 465: i2l
      // 466: ldc_w 1349578200
      // 469: i2l
      // 46a: lxor
      // 46b: l2i
      // 46c: iadd
      // 46d: ldc_w -538412592
      // 470: i2l
      // 471: ldc_w -829861964
      // 474: i2l
      // 475: lxor
      // 476: l2i
      // 477: iadd
      // 478: ldc_w 1521208009
      // 47b: i2l
      // 47c: ldc_w 915394099
      // 47f: i2l
      // 480: lxor
      // 481: l2i
      // 482: iadd
      // 483: istore 3
      // 484: goto 20c
      // 487: ldc_w -134203308
      // 48a: i2l
      // 48b: ldc_w 1203243391
      // 48e: i2l
      // 48f: lxor
      // 490: l2i
      // 491: istore 3
      // 492: iload 3
      // 493: ldc2_w 1401298129
      // 496: l2i
      // 497: ldc_w 509621550
      // 49a: ixor
      // 49b: invokestatic com/nnpg/aliceclient/access/b/tG.y (II)I
      // 49e: istore 3
      // 49f: goto 20c
      // 4a2: ldc_w 853421226
      // 4a5: i2l
      // 4a6: ldc_w 1105862196
      // 4a9: i2l
      // 4aa: lxor
      // 4ab: l2i
      // 4ac: istore 3
      // 4ad: iload 3
      // 4ae: ldc2_w 67596096
      // 4b1: l2i
      // 4b2: ldc_w -1150062115
      // 4b5: ixor
      // 4b6: invokestatic com/nnpg/aliceclient/access/b/tG.z (II)I
      // 4b9: istore 3
      // 4ba: goto 20c
      // 4bd: ldc2_w -2085103656
      // 4c0: l2i
      // 4c1: ldc_w 1007675123
      // 4c4: ixor
      // 4c5: ldc_w 1903527900
      // 4c8: i2l
      // 4c9: ldc_w 169940019
      // 4cc: i2l
      // 4cd: lxor
      // 4ce: l2i
      // 4cf: isub
      // 4d0: ldc_w -957981983
      // 4d3: i2l
      // 4d4: ldc_w 149235078
      // 4d7: i2l
      // 4d8: lxor
      // 4d9: l2i
      // 4da: isub
      // 4db: ldc_w 1835853210
      // 4de: i2l
      // 4df: ldc_w -395681877
      // 4e2: i2l
      // 4e3: lxor
      // 4e4: l2i
      // 4e5: imul
      // 4e6: ldc2_w 1954774193
      // 4e9: l2i
      // 4ea: ldc_w -452016236
      // 4ed: ixor
      // 4ee: imul
      // 4ef: ldc_w -589468924
      // 4f2: i2l
      // 4f3: ldc_w 1503202343
      // 4f6: i2l
      // 4f7: lxor
      // 4f8: l2i
      // 4f9: ixor
      // 4fa: istore 3
      // 4fb: goto 20c
      // 4fe: ldc_w -1001710669
      // 501: i2l
      // 502: ldc_w -1175364118
      // 505: i2l
      // 506: lxor
      // 507: l2i
      // 508: istore 3
      // 509: iload 3
      // 50a: ldc2_w 537344795
      // 50d: l2i
      // 50e: ldc_w -2090713106
      // 511: ixor
      // 512: invokestatic com/nnpg/aliceclient/access/b/tG.A (II)I
      // 515: istore 3
      // 516: goto 20c
      // 519: ldc_w 20236810
      // 51c: i2l
      // 51d: ldc_w -1098056927
      // 520: i2l
      // 521: lxor
      // 522: l2i
      // 523: ldc2_w -1759720154
      // 526: l2i
      // 527: ldc_w -330801463
      // 52a: ixor
      // 52b: isub
      // 52c: ldc_w 633722894
      // 52f: i2l
      // 530: ldc_w -339302551
      // 533: i2l
      // 534: lxor
      // 535: l2i
      // 536: isub
      // 537: ldc2_w -1896755062
      // 53a: l2i
      // 53b: ldc_w 200764091
      // 53e: ixor
      // 53f: imul
      // 540: ldc2_w -1988396697
      // 543: l2i
      // 544: ldc_w 418824770
      // 547: ixor
      // 548: imul
      // 549: ldc2_w -986961770
      // 54c: l2i
      // 54d: ldc_w 1080577973
      // 550: ixor
      // 551: ixor
      // 552: istore 3
      // 553: goto 20c
      // 556: ldc2_w -1087917951
      // 559: l2i
      // 55a: ldc_w 380393154
      // 55d: ixor
      // 55e: ldc2_w 671464958
      // 561: l2i
      // 562: ldc_w 941830800
      // 565: ixor
      // 566: ixor
      // 567: ldc2_w -1474844577
      // 56a: l2i
      // 56b: ldc_w -1935568857
      // 56e: ixor
      // 56f: ixor
      // 570: istore 3
      // 571: goto 20c
      // 574: ldc2_w 1871158282
      // 577: l2i
      // 578: ldc_w -801133279
      // 57b: ixor
      // 57c: ldc_w -467545340
      // 57f: i2l
      // 580: ldc_w -1619705621
      // 583: i2l
      // 584: lxor
      // 585: l2i
      // 586: isub
      // 587: ldc_w -1408773494
      // 58a: i2l
      // 58b: ldc_w 1644473837
      // 58e: i2l
      // 58f: lxor
      // 590: l2i
      // 591: isub
      // 592: ldc_w -1864126458
      // 595: i2l
      // 596: ldc_w 367331895
      // 599: i2l
      // 59a: lxor
      // 59b: l2i
      // 59c: imul
      // 59d: ldc2_w 1217463180
      // 5a0: l2i
      // 5a1: ldc_w -652429143
      // 5a4: ixor
      // 5a5: imul
      // 5a6: ldc_w -1046412265
      // 5a9: i2l
      // 5aa: ldc_w 1155883828
      // 5ad: i2l
      // 5ae: lxor
      // 5af: l2i
      // 5b0: ixor
      // 5b1: istore 3
      // 5b2: goto 20c
      // 5b5: ldc_w 476109919
      // 5b8: i2l
      // 5b9: ldc_w -1690889416
      // 5bc: i2l
      // 5bd: lxor
      // 5be: l2i
      // 5bf: istore 3
      // 5c0: iload 3
      // 5c1: ldc_w 1535677266
      // 5c4: i2l
      // 5c5: ldc_w 2119477825
      // 5c8: i2l
      // 5c9: lxor
      // 5ca: l2i
      // 5cb: invokestatic com/nnpg/aliceclient/access/b/tG.B (II)I
      // 5ce: istore 3
      // 5cf: goto 20c
      // 5d2: ldc2_w -720662466
      // 5d5: l2i
      // 5d6: ldc_w 1790157077
      // 5d9: ixor
      // 5da: istore 3
      // 5db: iload 3
      // 5dc: ldc_w 224568478
      // 5df: i2l
      // 5e0: ldc_w -878399395
      // 5e3: i2l
      // 5e4: lxor
      // 5e5: l2i
      // 5e6: invokestatic com/nnpg/aliceclient/access/b/tG.C (II)I
      // 5e9: istore 3
      // 5ea: goto 20c
      // 5ed: ldc_w 1385980722
      // 5f0: i2l
      // 5f1: ldc_w -1504556705
      // 5f4: i2l
      // 5f5: lxor
      // 5f6: l2i
      // 5f7: istore 3
      // 5f8: iload 3
      // 5f9: ldc2_w 1919487298
      // 5fc: l2i
      // 5fd: ldc_w -2065342975
      // 600: ixor
      // 601: invokestatic com/nnpg/aliceclient/access/b/tG.D (II)I
      // 604: istore 3
      // 605: goto 20c
      // 608: ldc2_w -128786315
      // 60b: l2i
      // 60c: ldc_w 1206571358
      // 60f: ixor
      // 610: ldc_w -955901094
      // 613: i2l
      // 614: ldc_w -1135441739
      // 617: i2l
      // 618: lxor
      // 619: l2i
      // 61a: isub
      // 61b: ldc2_w -84355948
      // 61e: l2i
      // 61f: ldc_w 888908787
      // 622: ixor
      // 623: isub
      // 624: ldc2_w 924650337
      // 627: l2i
      // 628: ldc_w -1306807984
      // 62b: ixor
      // 62c: imul
      // 62d: ldc2_w -1192756785
      // 630: l2i
      // 631: ldc_w 694829802
      // 634: ixor
      // 635: imul
      // 636: ldc2_w -444091317
      // 639: l2i
      // 63a: ldc_w 1623446376
      // 63d: ixor
      // 63e: ixor
      // 63f: istore 3
      // 640: goto 20c
      // 643: ldc2_w -1196512555
      // 646: l2i
      // 647: ldc_w 1752054179
      // 64a: ixor
      // 64b: istore 3
      // 64c: iload 3
      // 64d: ldc2_w 1677092720
      // 650: l2i
      // 651: ldc_w 631705935
      // 654: ixor
      // 655: invokestatic com/nnpg/aliceclient/access/b/tG.E (II)I
      // 658: istore 3
      // 659: goto 20c
      // 65c: ldc_w -747400933
      // 65f: i2l
      // 660: ldc_w 664724314
      // 663: i2l
      // 664: lxor
      // 665: l2i
      // 666: istore 3
      // 667: iload 3
      // 668: ldc_w -485651466
      // 66b: invokestatic com/nnpg/aliceclient/access/b/tG.F (II)I
      // 66e: istore 3
      // 66f: goto 20c
      // 672: ldc_w 886280612
      // 675: i2l
      // 676: ldc_w -468516142
      // 679: i2l
      // 67a: lxor
      // 67b: l2i
      // 67c: ldc2_w -777942695
      // 67f: l2i
      // 680: ldc_w 807176508
      // 683: ixor
      // 684: ixor
      // 685: ldc2_w 1538153447
      // 688: l2i
      // 689: ldc_w 2023328020
      // 68c: ixor
      // 68d: iadd
      // 68e: ldc2_w 1865057927
      // 691: l2i
      // 692: ldc_w 659516866
      // 695: ixor
      // 696: iadd
      // 697: istore 3
      // 698: goto 20c
      // 69b: ldc_w -2077481904
      // 69e: i2l
      // 69f: ldc_w -2085166003
      // 6a2: i2l
      // 6a3: lxor
      // 6a4: l2i
      // 6a5: ldc_w -2028377314
      // 6a8: i2l
      // 6a9: ldc_w 2036548033
      // 6ac: i2l
      // 6ad: lxor
      // 6ae: l2i
      // 6af: iadd
      // 6b0: ldc_w -352805656
      // 6b3: i2l
      // 6b4: ldc_w 1613245580
      // 6b7: i2l
      // 6b8: lxor
      // 6b9: l2i
      // 6ba: ixor
      // 6bb: ldc2_w -1274018422
      // 6be: l2i
      // 6bf: ldc_w 3316664
      // 6c2: ixor
      // 6c3: iadd
      // 6c4: ldc2_w -2025849824
      // 6c7: l2i
      // 6c8: ldc_w -619993948
      // 6cb: ixor
      // 6cc: iadd
      // 6cd: istore 3
      // 6ce: goto 20c
      // 6d1: ldc_w 798387738
      // 6d4: i2l
      // 6d5: ldc_w -11076244
      // 6d8: i2l
      // 6d9: lxor
      // 6da: l2i
      // 6db: ldc_w 829343111
      // 6de: i2l
      // 6df: ldc_w -791427614
      // 6e2: i2l
      // 6e3: lxor
      // 6e4: l2i
      // 6e5: ixor
      // 6e6: ldc2_w -1141616836
      // 6e9: l2i
      // 6ea: ldc_w -1732010545
      // 6ed: ixor
      // 6ee: iadd
      // 6ef: ldc2_w -437220437
      // 6f2: l2i
      // 6f3: ldc_w -1382719250
      // 6f6: ixor
      // 6f7: iadd
      // 6f8: istore 3
      // 6f9: goto 20c
      // 6fc: ldc2_w -1099182163
      // 6ff: l2i
      // 700: ldc_w 564526909
      // 703: ixor
      // 704: istore 3
      // 705: iload 3
      // 706: ldc_w -199244716
      // 709: i2l
      // 70a: ldc_w -998298943
      // 70d: i2l
      // 70e: lxor
      // 70f: l2i
      // 710: invokestatic com/nnpg/aliceclient/access/b/tG.G (II)I
      // 713: istore 3
      // 714: goto 20c
      // 717: ldc2_w -2067246778
      // 71a: l2i
      // 71b: ldc_w 1409860144
      // 71e: ixor
      // 71f: ldc2_w -1684505429
      // 722: l2i
      // 723: ldc_w 2049277134
      // 726: ixor
      // 727: ixor
      // 728: ldc2_w -1322848646
      // 72b: l2i
      // 72c: ldc_w -1844364151
      // 72f: ixor
      // 730: iadd
      // 731: ldc_w 1124307758
      // 734: i2l
      // 735: ldc_w 191264875
      // 738: i2l
      // 739: lxor
      // 73a: l2i
      // 73b: iadd
      // 73c: istore 3
      // 73d: goto 20c
      // 740: ldc2_w 946480536
      // 743: l2i
      // 744: ldc_w 1535476128
      // 747: ixor
      // 748: ldc2_w 613863027
      // 74b: l2i
      // 74c: ldc_w -491882446
      // 74f: ixor
      // 750: ixor
      // 751: ldc2_w 594105835
      // 754: l2i
      // 755: ldc_w 594105825
      // 758: ixor
      // 759: idiv
      // 75a: ldc_w -38227757
      // 75d: i2l
      // 75e: ldc_w -670837130
      // 761: i2l
      // 762: lxor
      // 763: l2i
      // 764: ixor
      // 765: ldc2_w -742441113
      // 768: l2i
      // 769: ldc_w 442891537
      // 76c: ixor
      // 76d: iadd
      // 76e: istore 3
      // 76f: goto 20c
      // 772: ldc_w -984904048
      // 775: i2l
      // 776: ldc_w 361438694
      // 779: i2l
      // 77a: lxor
      // 77b: l2i
      // 77c: istore 3
      // 77d: iload 3
      // 77e: ldc2_w -2072162592
      // 781: l2i
      // 782: ldc_w -799557937
      // 785: ixor
      // 786: invokestatic com/nnpg/aliceclient/access/b/tG.H (II)I
      // 789: istore 3
      // 78a: goto 20c
      // 78d: ldc_w 49166507
      // 790: i2l
      // 791: ldc_w 337526441
      // 794: i2l
      // 795: lxor
      // 796: l2i
      // 797: istore 3
      // 798: iload 3
      // 799: ldc_w 1708354512
      // 79c: i2l
      // 79d: ldc_w 796824138
      // 7a0: i2l
      // 7a1: lxor
      // 7a2: l2i
      // 7a3: invokestatic com/nnpg/aliceclient/access/b/tG.I (II)I
      // 7a6: istore 3
      // 7a7: goto 20c
      // 7aa: ldc_w -1570505822
      // 7ad: i2l
      // 7ae: ldc_w 1923311828
      // 7b1: i2l
      // 7b2: lxor
      // 7b3: l2i
      // 7b4: ldc_w -35644321
      // 7b7: i2l
      // 7b8: ldc_w 475864122
      // 7bb: i2l
      // 7bc: lxor
      // 7bd: l2i
      // 7be: ixor
      // 7bf: ldc_w 590861043
      // 7c2: iadd
      // 7c3: ldc_w 1214638917
      // 7c6: iadd
      // 7c7: istore 3
      // 7c8: goto 20c
      // 7cb: ldc2_w -909249998
      // 7ce: l2i
      // 7cf: ldc_w 2010744110
      // 7d2: ixor
      // 7d3: ldc2_w 1695945431
      // 7d6: l2i
      // 7d7: ldc_w -2022424789
      // 7da: ixor
      // 7db: iadd
      // 7dc: ldc2_w -197769378
      // 7df: l2i
      // 7e0: ldc_w -1802265047
      // 7e3: ixor
      // 7e4: imul
      // 7e5: ldc_w 1724596877
      // 7e8: i2l
      // 7e9: ldc_w -1659229010
      // 7ec: i2l
      // 7ed: lxor
      // 7ee: l2i
      // 7ef: isub
      // 7f0: ldc2_w 1728297678
      // 7f3: l2i
      // 7f4: ldc_w 1534752417
      // 7f7: ixor
      // 7f8: invokestatic java/lang/Math.max (II)I
      // 7fb: ldc_w 1621198049
      // 7fe: iadd
      // 7ff: istore 3
      // 800: goto 20c
      // 803: ldc_w -113024600
      // 806: i2l
      // 807: ldc_w 748637813
      // 80a: i2l
      // 80b: lxor
      // 80c: l2i
      // 80d: istore 3
      // 80e: iload 3
      // 80f: ldc2_w -1948385317
      // 812: l2i
      // 813: ldc_w -2118600493
      // 816: ixor
      // 817: invokestatic com/nnpg/aliceclient/access/b/tG.J (II)I
      // 81a: istore 3
      // 81b: goto 274
      // try (127 -> 205): 1048 null
   }

   public void l(PacketEvent.Sent var1) {
      int var6 = -1181427509 / 4 - (-831076163);
      Packet var3;
      switch (var6) {
         case 535719286:
         default:
            var3 = var1.packet;
            if (var3 instanceof PlayerMoveC2SPacket) {
               var6 = -1346402434;
               var6 = tG.i(var6, 205988208);
            } else {
               var6 = 2039835096 / 7 - (-583086827);
            }
            break;
         case 535719287:
            return;
      }

      while (true) {
         switch (var6) {
            case 874491840:
               return;
            case 874491841:
            default:
               PlayerMoveC2SPacket var2 = (PlayerMoveC2SPacket)var3;
               if (var2.changesLook()) {
                  var6 = (-10503414) / (14) / (12) ^ 749076101;

                  while (true) {
                     switch (var6) {
                        case -749013688:
                           return;
                        case -749013687:
                           if (this.i) {
                              var6 = -409162225
                                    / 7
                                    / (12)
                                 - -193277052
                                 - 937419759;
                           } else {
                              var6 = 492735169 / (2) / (12) + (-769544316);
                           }
                           break;
                        case -749013686:
                           eH.H(
                              64,
                              11,
                              -9323,
                              1000,
                              10,
                              4
                           );
                        case -749013683:
                        default:
                           if (!this.j()) {
                              var6 = (-827922084) / (7) - 630739105;
                           } else {
                              var6 = -647572179;
                              var6 = tG.k(var6, 46687036);
                           }
                           break;
                        case -749013685:
                           return;
                        case -749013684:
                           Module var7 = this.d();
                           if (this.d == null) {
                              var6 = (-1887275931) * (-1181468517)
                                 - (-1951801996)
                                 + -1317003308
                                 - (-952979935);
                           } else {
                              var6 = 484799438;
                              var6 = tG.l(var6, -580389038);
                           }

                           GrimCombatCoordinator.Participant var10000;
                           label76:
                           while (true) {
                              switch (var6) {
                                 case 326772069:
                                    if (var7 instanceof GrimCombatCoordinator.Participant) {
                                       var6 = -579290625 * (1926593279) + (-1603642778);
                                    } else {
                                       var6 = 200611098;
                                       var6 = tG.m(var6, -2000369749);
                                    }
                                    break;
                                 case 326772070:
                                 default:
                                    var10000 = this.b;
                                    var6 = ((-875454711) + (1290645817) - (-194634624))
                                          * -532573689
                                       ^ 1038863383;
                                    break label76;
                                 case 326772072:
                                    var10000 = null;
                                    var6 = ((-875454711) + 1290645817 - (-194634624))
                                          * -532573689
                                       ^ 1038863383;
                                    break label76;
                                 case 326772073:
                                    mK.g(
                                       Double.longBitsToDouble(Long.parseUnsignedLong("6sl8h373srofr", 32) ^ 7950279519616492027L),
                                       (boolean)((int)1775943172L ^ true),
                                       Double.longBitsToDouble(Long.parseUnsignedLong("d8lp8v9hgjb7r", 32) ^ -1461654498189923077L)
                                    );
                                 case 326772071:
                                    GrimCombatCoordinator.Participant var5 = (GrimCombatCoordinator.Participant)var7;
                                    var10000 = var5;
                                    var6 = -875454711;
                                    var6 = tG.n(var6, -1039451322);
                                    break label76;
                              }
                           }

                           while (true) {
                              switch (var6) {
                                 case -2309544:
                                    iO.s(Float.intBitsToFloat(-1082130432));
                                    var6 = (Math.max(59088263, 92830521) - (-673911462))
                                          / 5
                                       - (1862691135);
                                    break;
                                 case -2309543:
                                 default:
                                    GrimCombatCoordinator.Participant var4 = var10000;
                                    if (var4 != null) {
                                       var6 = -766043629 / 13
                                          + -1860761156
                                          - -521815058
                                          - 2141336757;
                                    } else {
                                       var6 = 1255648807;
                                       var6 = tG.o(var6, -431444851);
                                    }

                                    while (true) {
                                       switch (var6) {
                                          case 755758006:
                                             return;
                                          case 755758007:
                                             vR.h(
                                                Double.longBitsToDouble(Long.parseUnsignedLong("dvbsfu7pvnaml", 32) ^ -6951992180433245483L),
                                                -7
                                             );
                                             C.h();
                                             var6 = 246488188;
                                             var6 = tG.h(var6, -1826283105);
                                             break;
                                          case 755758008:
                                          default:
                                             GrimCombatCoordinator.observeOwnedLook(
                                                var4,
                                                var2.getYaw(Float.intBitsToFloat(0)),
                                                var2.getPitch(Float.intBitsToFloat(0))
                                             );
                                             var6 = 1255648807;
                                             var6 = tG.p(var6, -167934133);
                                       }
                                    }
                              }
                           }
                     }
                  }
               }

               var6 = 2039835096;
               var6 = tG.j(var6, 147993788);
               break;
            case 874491842:
               iC.o(
                  0,
                  10,
                  0,
                  2,
                  -1,
                  -1
               );
               hW.a(Double.longBitsToDouble(Long.parseUnsignedLong("f6kr700149u1i", 32) ^ -5524959068117731278L), 32);
               var6 = 1316141823;
               var6 = tG.g(var6, 378529869);
         }
      }
   }

   public void m() {
      int var2 = -725263644;
      var2 = tG.az(var2, -1068908479);
      switch (var2) {
         case -1689274168:
            J.B(-1, 0, 10, 2);
            gn.z(
               1000,
               2,
               9,
               10,
               10,
               -1
            );
         case -1689274167:
         default:
            ux var1 = this.j;
            if (var1 == null) {
               var2 = -1254204470;
               var2 = tG.ay(var2, -735795496);
            } else {
               var2 = 1149486986
                     / 7
                     * -829164991
                     / (16)
                     / (4)
                  - (1373483545);
            }

            switch (var2) {
               case -1369962693:
                  pq.v(Double.longBitsToDouble(Long.parseUnsignedLong("3thkqfngajmdo", 32) ^ 4523472741171059128L));
               case -1369962691:
               default:
                  return;
               case -1369962692:
                  this.j = null;
                  DelegatingInput.spliceOut(var1.a, var1);
            }
      }
   }

   private void n(ClientPlayerEntity var1) {
      int var2 = -961782454;
      var2 = tG.t(var2, 1350131643);

      while (true) {
         switch (var2) {
            case 614342519:
               return;
            case 614342520:
               if (!this.j.isDead()) {
                  var2 = 1672695420;
                  var2 = tG.s(var2, 710097265);
               } else {
                  var2 = (-2134638146) / 14 ^ -763923798;
               }
               break;
            case 614342521:
            default:
               if (this.j != null) {
                  var2 = -796678210;
                  var2 = tG.q(var2, -1335166625);
               } else {
                  var2 = -2134638146 / 14 ^ -763923798;
               }
               break;
            case 614342522:
               if (o(var1, this.j)) {
                  var2 = (
                           Math.max((1268385187) + (-1116141310), 1227279748)
                              + 1957375794
                        )
                        / (4)
                     ^ -873832359;
               } else {
                  var2 = (-2134638146) / (14) ^ -763923798;
               }
               break;
            case 614342523:
               ny.f(Double.longBitsToDouble(Long.parseUnsignedLong("ffort01a930t4", 32) ^ -5191668505055755356L), 100);
               jn.g(
                  2,
                  -1,
                  2,
                  (boolean)((int)-1980314309L ^ true),
                  -1,
                  100
               );
            case 614342525:
               this.m();
               this.j = new ux(this, var1.input, var1);
               var1.input = this.j;
               return;
            case 614342524:
               if (this.j.a == var1) {
                  var2 = 160307394;
                  var2 = tG.r(var2, -1490349545);
               } else {
                  var2 = (-2134638146) / (14) ^ -763923798;
               }
         }
      }
   }

   private static boolean o(ClientPlayerEntity var0, DelegatingInput var1) {
      int var4 = (-1829749238 - (-81856241) ^ -913577497) * 1951843323
         ^ -237304653;
      switch (var4) {
         case -1644754233:
         default:
            Input var2 = var0.input;
            var4 = (
                  2095480894 + 1802550869 - (1122009966) + -455575611
                     ^ -943617272
               )
               + 1329260422;

            label33:
            while (true) {
               DelegatingInput var3;
               switch (var4) {
                  case -1664507545:
                     var3 = (DelegatingInput)var2;
                     if (var3 == var1) {
                        var4 = Math.max((362885261) - -421243115, 1293759059)
                           - (-1781133809)
                           + -829847898;
                     } else {
                        var4 = 511148326;
                        var4 = tG.aG(var4, -1411406345);
                     }
                     break;
                  case -1664507544:
                  default:
                     if (var2 instanceof DelegatingInput) {
                        var4 = -1421330588;
                        var4 = tG.aF(var4, 1341009797);
                     } else {
                        var4 = 259802017;
                        var4 = tG.aE(var4, -1810744916);
                     }
                     continue;
                  case -1664507543:
                     bY.a();
                     ny.f(Double.longBitsToDouble(Long.parseUnsignedLong("6b5fmilvt5mcb", 32) ^ 2716223172236204427L), 1);
                  case -1664507546:
                     return (boolean)(0);
               }

               while (true) {
                  switch (var4) {
                     case -2049922327:
                        bX.D(10, 256, 1);
                        gZ.i();
                        var4 = (-1794613873 - -27988480)
                              * -1566201671
                              / (4)
                           + 228639567;
                        break;
                     case -2049922326:
                     default:
                        return (boolean)(1);
                     case -2049922325:
                        var2 = var3.delegate();
                        var4 = (
                              2095480894 + 1802550869 - 1122009966 + -455575611
                                 ^ -943617272
                           )
                           + (1329260422);
                        continue label33;
                  }
               }
            }
         case -1644754232:
            throw null;
      }
   }

}
