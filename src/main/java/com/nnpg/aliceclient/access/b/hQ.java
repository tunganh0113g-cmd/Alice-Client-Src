package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.AliceClient;
import com.nnpg.aliceclient.bridge.VelocityBridge;
import com.nnpg.aliceclient.bridge.VelocityPlusPlusBridge;
import com.nnpg.aliceclient.bridge.builtin.SkyBridge;
import com.nnpg.aliceclient.bridge.builtin.XrayBridge;
import com.nnpg.aliceclient.core.event.AliceHandler;
import com.nnpg.aliceclient.core.event.events.KeyEvent;
import com.nnpg.aliceclient.core.event.events.MouseClickEvent;
import com.nnpg.aliceclient.core.event.events.OpenScreenEvent;
import com.nnpg.aliceclient.core.keybind.KeyAction;
import com.nnpg.aliceclient.core.keybind.Keybind;
import com.nnpg.aliceclient.core.module.Module;
import com.nnpg.aliceclient.core.module.Modules;
import com.nnpg.aliceclient.core.setting.KeybindSetting;
import com.nnpg.aliceclient.core.setting.Setting;
import com.nnpg.aliceclient.core.setting.SettingGroup;
import com.nnpg.aliceclient.gui.AliceOwnedScreen;
import com.nnpg.aliceclient.modules.GrimCombatCoordinator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Objects;
import java.util.Set;
import java.util.function.BooleanSupplier;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.ChatScreen;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.ingame.AbstractSignEditScreen;
import net.minecraft.client.gui.screen.ingame.AnvilScreen;
import net.minecraft.client.gui.screen.ingame.BookEditScreen;
import net.minecraft.client.gui.widget.EditBoxWidget;
import net.minecraft.client.gui.widget.TextFieldWidget;
import net.minecraft.client.util.InputUtil;

public final class hQ {
   private static hQ a;
   private final Modules b;
   private final BooleanSupplier c;
   private final BooleanSupplier d;
   private Module e;
   private Keybind f;
   private Runnable g;
   private final Set<Integer> h = new HashSet<>();
public hQ(Modules var1, BooleanSupplier var2) {
      this(var1, var2, var2);
   }

   public hQ(Modules var1, BooleanSupplier var2, BooleanSupplier var3) {
      this.b = Objects.requireNonNull(var1, "modules");
      this.c = Objects.requireNonNull(var2, "inputBlocked");
      this.d = Objects.requireNonNull(var3, "settingActionsBlocked");
   }

   public static synchronized hQ a() {
      int var0 = 1548701736;
      var0 = fr.c(var0, 1808379137);

      while (true) {
         switch (var0) {
            case 1700113287:
               ua.r(
                  Double.longBitsToDouble(Long.parseUnsignedLong("7rnkba2ol3t7q", 32) ^ 4464909259273008378L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("4j8rfm652bj6o", 32) ^ 694521575862815960L)
               );
               SkyBridge.observeSky(1);
            case 1700113286:
            default:
               if (a == null) {
                  var0 = -1915801590;
                  var0 = fr.b(var0, 762054077);
               } else {
                  var0 = -895169103;
                  var0 = fr.a(var0, 205564909);
               }
               break;
            case 1700113288:
               return a;
            case 1700113289:
               a = new hQ(Modules.get(), hQ::b, hQ::c);
               AliceClient.EVENT_BUS.subscribe(a);
               var0 = (-895169103) / 2 ^ -2146972335;
         }
      }
   }

   public static boolean b() {
      int var1 = 1167212343;
      var1 = fr.aN(var1, -306940646);
      MinecraftClient var0;

      var1 = switch (var1) {
         default -> {
            var0 = MinecraftClient.getInstance();
            if (var0 != null) {
               yield (1394214516) * 1357336743 + (1290590043) - 18376593;
            } else {
               var1 = -1809463130;
               yield fr.aJ(var1, -1287796878);
            }
         }
         case -416916589 -> throw null;
      };

      while (true) {
         int var10000;
         switch (var1) {
            case -1233197708:
               var10000 = 1;
               var1 = 2073091795;
               var1 = fr.aL(var1, 972037231);
               break;
            case -1233197707:
               return (boolean)((int)-1031742420L ^ true);
            case -1233197706:
            default:
               if (var0.currentScreen != null) {
                  var1 = 26315109 / 16 ^ -1234698781;
               } else {
                  var1 = 1360662841 * -1631506669 + (1201318611) + 1993505898;
               }
               continue;
            case -1233197705:
               throw null;
            case -1233197704:
               if (var0.getWindow() != null) {
                  var1 = 135356861 * 1211236323 ^ -493942547;
               } else {
                  var1 = (-1393396779) / 9 + -1078375839;
               }
               continue;
            case -1233197703:
               var10000 = 0;
               var1 = 2073091795;
               var1 = fr.aM(var1, 1855090692);
               break;
            case -1233197702:
               if (InputUtil.isKeyPressed(var0.getWindow(), 292)) {
                  var1 = 582100515 / (14) - 1274776316;
               } else {
                  var1 = -1393396779;
                  var1 = fr.aK(var1, 169410887);
               }
               continue;
         }

         switch (var1) {
            case -144788203:
               GrimCombatCoordinator.sentActionCount();
               XrayBridge.running();
               return (boolean)((int)1107084624L ^ true);
            case -144788202:
            default:
               return (boolean)var10000;
         }
      }
   }

   public static boolean c() {
      int var2 = -1320646595;
      var2 = fr.M(var2, -1553678711);
      Screen var1;
      switch (var2) {
         case 1307840595:
            bB.m(
               -1,
               15,
               (boolean)(1),
               (boolean)(0),
               (boolean)((int)-598090195L ^ true),
               (boolean)(1)
            );
            VelocityBridge.shouldCancelPushOutOfBlockcase 1307840596:
         default:
            MinecraftClient var0 = MinecraftClient.getInstance();
            if (var0 == null) {
               var2 = -1571839509;
               var2 = fr.B(var2, -176793144);
            } else {
               var2 = -849994978;
               var2 = fr.A(var2, -794970280);
            }

            switch (var2) {
               case 1949672563:
                  bi.p(
                     10,
                     6,
                     (boolean)(1),
                     (boolean)((int)-1556176918L ^ true),
                     (boolean)((int)-1019428832L ^ true),
                     (boolean)(1),
                     (boolean)((int)-506926493L ^ true),
                     14
                  );
                  ci.c(
                     Double.longBitsToDouble(Long.parseUnsignedLong("8i023al7vt5j1", 32) ^ -3963093638392670623L),
                     Double.longBitsToDouble(Long.parseUnsignedLong("83noutuphoen7", 32) ^ -4742537867746854169L),
                     0.0,
                     Float.intBitsToFloat(-1090519040),
                     Float.intBitsToFloat(1120403456),
                     Double.longBitsToDouble(Long.parseUnsignedLong("ias2o2g8ln25", 32) ^ 5272451552606084165L)
                  );
               case 1949672565:
                  var1 = var0.currentScreen;
                  if (var1 == null) {
                     var2 = Math.max(1839585592 + (-767756483), 733655266)
                           / 12
                        + (-1768713647)
                        + (-515349922);
                  } else {
                     var2 = -62180119;
                     var2 = fr.C(var2, 380657344);
                  }
                  break;
               case 1949672564:
               default:
                  return (boolean)((int)1026858330L ^ true);
            }
      }

      while (true) {
         switch (var2) {
            case 2100222809:
               if (!(var1 instanceof ChatScreen)) {
                  var2 = (1785094848) + (810449171) + (-436364961) - 58956245;
               } else {
                  var2 = -1368398808 / (16) + -2109219561;
               }
               break;
            case 2100222810:
               return (boolean)(1);
            case 2100222811:
               if (var1 instanceof AnvilScreen) {
                  var2 = -1368398808;
                  var2 = fr.I(var2, -1858862162);
               } else {
                  var2 = -1496369574;
                  var2 = fr.H(var2, -1227414671);
               }
               break;
            case 2100222812:
               return (boolean)(1);
            case 2100222813:
               if (!(var1 instanceof AbstractSignEditScreen)) {
                  var2 = -1617878308;
                  var2 = fr.E(var2, 1971008636);
               } else {
                  var2 = -1368398808;
                  var2 = fr.D(var2, -393343966);
               }
               break;
            case 2100222814:
               sk.t(
                  Float.intBitsToFloat(1065353216),
                  Float.intBitsToFloat(1065353216),
                  Float.intBitsToFloat(1073741824),
                  Float.intBitsToFloat(1120403456)
               );
               return (boolean)(1);
            case 2100222815:
               if (var1.getFocused() instanceof EditBoxWidget) {
                  var2 = -1251955718;
                  var2 = fr.L(var2, 627456323);
               } else {
                  var2 = (556421485) * (936645093) / 7 + 1900028350;
               }
               break;
            case 2100222816:
               if (!(var1.getFocused() instanceof TextFieldWidget)) {
                  var2 = -803057283;
                  var2 = fr.K(var2, -1843989086);
               } else {
                  var2 = -1251955718;
                  var2 = fr.J(var2, 544916002);
               }
               break;
            case 2100222817:
               if (!(var1 instanceof BookEditScreen)) {
                  var2 = 1281954955;
                  var2 = fr.G(var2, 1803150924);
               } else {
                  var2 = -1368398808;
                  var2 = fr.F(var2, -1005400320);
               }
               break;
            case 2100222818:
               return var1 instanceof AliceOwnedScreen;
            case 2100222819:
            default:
               return (boolean)((int)-702764193L ^ true);
         }
      }
   }

   public void d(Module var1) {
      this.h();
      this.e = var1;
   }

   public void e(Keybind var1, Runnable var2) {
      this.h();
      this.f = Objects.requireNonNull(var1, "target");
      this.g = var2;
   }

   public boolean f() {
      int var1 = Math.max(504660841, 711292187) ^ -1285517501;

      while (true) {
         int var10000;
         switch (var1) {
            case -1727661484:
               if (this.f != null) {
                  var1 = 1412861535;
                  var1 = fr.P(var1, -1233163300);
               } else {
                  var1 = -723529776;
                  var1 = fr.O(var1, 627206427);
               }
               continue;
            case -1727661483:
               var10000 = 0;
               var1 = 283260464;
               var1 = fr.R(var1, -270128558);
               break;
            case -1727661482:
               throw null;
            case -1727661481:
               var10000 = 1;
               var1 = 283260464;
               var1 = fr.Q(var1, 546055547);
               break;
            case -1727661480:
            default:
               if (this.e == null) {
                  var1 = ((-1545246815) + 2037849906) / 5
                     + -1826182102;
               } else {
                  var1 = 1412861535;
                  var1 = fr.N(var1, 2131718030);
               }
               continue;
         }

         switch (var1) {
            case 813717497:
               bp.e(8, -1);
            case 813717498:
            default:
               return (boolean)var10000;
         }
      }
   }

   public boolean g(Keybind var1) {
      int var2 = -840843971;
      var2 = fr.aI(var2, -1485495604);

      while (true) {
         int var10000;
         switch (var2) {
            case -1591887703:
               var10000 = 0;
               var2 = (
                     Math.max(
                           Math.max(Math.max(-1413554795, 1284937793), -1985561822),
                           -1951027521
                        )
                        ^ 2081286241
                  )
                  + (282154905);
               break;
            case -1591887702:
               if (this.e.keybind == var1) {
                  var2 = 1035931398;
                  var2 = fr.aH(var2, -1679065608);
               } else {
                  var2 = 1706243784;
                  var2 = fr.aG(var2, -459606535);
               }
               continue;
            case -1591887701:
               throw null;
            case -1591887700:
               var10000 = 1;
               var2 = (
                     Math.max(
                           Math.max(Math.max(-1413554795, 1284937793), -1985561822),
                           -1951027521
                        )
                        ^ 2081286241
                  )
                  + (282154905);
               break;
            case -1591887699:
               if (this.e != null) {
                  var2 = -472684283;
                  var2 = fr.aF(var2, -168894985);
               } else {
                  var2 = Math.max(1706243784, -1643053623) / 3
                     + 2134331665;
               }
               continue;
            case -1591887698:
               if (var1 != this.f) {
                  var2 = 56550498 - 1648438197;
               } else {
                  var2 = (1035931398 - (-138082312)) * (-328606803)
                        - 174324970
                     ^ 1958354550
                     ^ 637429590;
               }
               continue;
            case -1591887697:
            default:
               if (var1 == null) {
                  var2 = 776731401;
                  var2 = fr.aE(var2, 753858152);
               } else {
                  var2 = (1866094763) - 778276466 ^ -506760553;
               }
               continue;
            case -1591887696:
               return (boolean)(0);
         }

         switch (var2) {
            case 1097648056:
               bB.n(0, 0);
               as.n(
                  false,
                  16,
                  (boolean)(1),
                  Float.intBitsToFloat(1073741824),
                  (boolean)((int)-643308968L ^ true)
               );
               return (boolean)(1);
            case 1097648057:
            default:
               return (boolean)var10000;
         }
      }
   }

   public void h() {
      this.e = null;
      this.f = null;
      this.g = null;
      this.h.clear();
   }

   @AliceHandler(priority = 200, order = 0)
   private void i(KeyEvent var1) {
      int var2 = (-2062994729) / (16) - 1257991219;

      while (true) {
         switch (var2) {
            case -1386928392:
               var1.cancel();
               var2 = -633090289;
               var2 = fr.j(var2, 1504448211);
               break;
            case -1386928391:
               return;
            case -1386928390:
               uJ.n(
                  1,
                  3,
                  2,
                  0,
                  1,
                  Float.intBitsToFloat(1120403456)
               );
               var2 = (-1808263049) + -624190487 - (1141552268) ^ -552332788;
               break;
            case -1386928389:
            default:
               if (this.o((boolean)(1), var1.key(), var1.modifiers(), var1.action)) {
                  var2 = 257938731;
                  var2 = fr.i(var2, -609846448);
               } else {
                  var2 = ((-633090289) * (403945865) ^ 1074851803) + -667099875;
               }
         }
      }
   }

   @AliceHandler(priority = 200, order = 1)
   private void j(MouseClickEvent var1) {
      int var2 = 1610584133;
      var2 = fr.am(var2, 1546033534);

      while (true) {
         switch (var2) {
            case 64730404:
            default:
               if (this.o((boolean)(0), var1.button(), 0, var1.action)) {
                  var2 = -1623967352;
                  var2 = fr.ak(var2, 776994844);
               } else {
                  var2 = Math.max(-913781994 ^ -2111683638 ^ -1416734721, 992908614)
                     - 928178208;
               }
               break;
            case 64730405:
               var1.cancel();
               var2 = -913781994;
               var2 = fr.al(var2, 1529105862);
               break;
            case 64730406:
               return;
            case 64730407:
               jT.h(0, 2);
               dq.n(
                  1,
                  0,
                  2,
                  0,
                  1,
                  1
               );
               return;
         }
      }
   }

   @AliceHandler(priority = 100, order = 2)
   private void k(KeyEvent var1) {
      int var2 = -157652565;
      var2 = fr.l(var2, -342392186);

      while (true) {
         switch (var2) {
            case -1050328128:
               tS.k();
               ey.q(1000);
               return;
            case -1050328127:
               return;
            case -1050328126:
            default:
               if (var1.action != KeyAction.Repeat) {
                  var2 = Math.max(-1878472525, -322076330)
                     - (1415780605)
                     - -687528810;
               } else {
                  var2 = -1442325430;
                  var2 = fr.k(var2, -988066586);
               }
               break;
            case -1050328125:
               this.p((boolean)(1), var1.key(), var1.modifiers(), var1.action);
               var2 = ((-1442325430 - (-139427582)) * (-1639382869) ^ -2021532955)
                  - (1325064252);
         }
      }
   }

   @AliceHandler(priority = 100, order = 3)
   private void l(MouseClickEvent var1) {
      int var2 = ((542975959) - (-1940403415)) * (1544146491) - (34697766)
         ^ 493595483;

      while (true) {
         switch (var2) {
            case 683099821:
               return;
            case 683099822:
               this.p((boolean)((int)199916793L ^ true), var1.button(), 0, var1.action);
               var2 = Math.max(-169545714, -161028567) - 81073247 ^ -651782297;
               break;
            case 683099823:
            default:
               if (var1.action != KeyAction.Repeat) {
                  var2 = (-188459659) * 395335285 + (-1049171403);
               } else {
                  var2 = -169545714;
                  var2 = fr.aD(var2, 102017430);
               }
               break;
            case 683099824:
               throw null;
         }
      }
   }

   @AliceHandler(priority = 201, order = 4)
   private void m(OpenScreenEvent var1) {
      int var3 = (1242101492) * (-368363223) ^ 760031615;
      MinecraftClient var2;
      switch (var3) {
         case 1403701354:
            vR.b(Double.longBitsToDouble(Long.parseUnsignedLong("53svq67a70epc", 32) ^ -1295917175828104404L), 14);
            J.o(0, 2, -1);
         case 1403701355:
         default:
            var2 = MinecraftClient.getInstance();
            if (var2 != null) {
               var3 = -1037673124;
               var3 = fr.e(var3, 2043390106);
            } else {
               var3 = 1895263109 + -1004088013 + -562557112 ^ 465935186;
            }
      }

      while (true) {
         switch (var3) {
            case 139709265:
               this.n();
               return;
            case 139709266:
               return;
            case 139709267:
               uw.n(
                  Float.intBitsToFloat(1073741824),
                  Float.intBitsToFloat(1073741824),
                  Float.intBitsToFloat(-1090519040),
                  2
               );
               jT.l(1, 11, 2);
               var3 = 1633272719;
               var3 = fr.d(var3, -1453283779);
               break;
            case 139709268:
               if (var2.player == null) {
                  var3 = 1895263109 + -1004088013 + (-562557112) ^ 465935186;
               } else {
                  var3 = -1988340713;
                  var3 = fr.h(var3, -648144951);
               }
               break;
            case 139709269:
            default:
               if (var2.world != null) {
                  var3 = -489841035;
                  var3 = fr.g(var3, -276484514);
               } else {
                  var3 = 1895263109;
                  var3 = fr.f(var3, 1050734875);
               }
         }
      }
   }

   public void n() {
      label54: {
         int var3 = 133430598;
         var3 = fr.z(var3, -1519224301);
         Iterator var1;
         switch (var3) {
            case 460920538:
               break label54;
            case 460920539:
            default:
               var1 = this.b.getAll().iterator();
               var3 = 842860598;
               var3 = fr.w(var3, 1589338804);
         }

         label49:
         while (true) {
            switch (var3) {
               case 1345955356:
                  break label49;
               case 1345955357:
                  return;
               case 1345955358:
               default:
                  if (var1.hasNext()) {
                     var3 = Math.max(-1969276846, -1030482440)
                        + (1518909712)
                        + 857528087;
                  } else {
                     var3 = 1931662964;
                     var3 = fr.x(var3, -1516895108);
                  }
                  continue;
               case 1345955359:
            }

            Module var2 = (Module)var1.next();
            if (var2.toggleOnBindRelease) {
               var3 = (-1101106927) - (-742355596) - -438382299;
            } else {
               var3 = (177942445 * (633717781) + (-1278848763))
                     * (195591983)
                     * -1473659837
                  + (-443847111);
            }

            while (true) {
               switch (var3) {
                  case 79630967:
                     var3 = 842860598;
                     var3 = fr.y(var3, -720878972);
                     continue label49;
                  case 79630968:
                  default:
                     if (var2.isActive()) {
                        var3 = Math.max(-675358307 * 597591213 * -1656766833, -1711873296)
                           ^ -795426464
                           ^ 2005441518;
                     } else {
                        var3 = ((177942445) * (633717781) + -1278848763)
                              * 195591983
                              * (-1473659837)
                           + (-443847111);
                     }
                     break;
                  case 79630969:
                     var2.toggle();
                     var3 = (177942445 * 633717781 + (-1278848763))
                           * 195591983
                           * -1473659837
                        + -443847111;
                     break;
                  case 79630970:
                     throw null;
               }
            }
         }
      }

      aX.a();
   }

   private boolean o(boolean var1, int var2, int var3, KeyAction var4) {
      int var9 = (610447718 + -940521498) * -27392393
         ^ 1161318538;

      while (true) {
         int var10000;
         switch (var9) {
            case -2068481314:
            default:
               if (!this.f()) {
                  var9 = -574279999;
                  var9 = fr.T(var9, 2009386002);
               } else {
                  var9 = 555040463;
                  var9 = fr.S(var9, -676710707);
               }
               continue;
            case -2068481313:
               ly.v(0, Float.intBitsToFloat(1065353216));
            case -2068481312:
               if (var1) {
                  var9 = 1291224731 + (10135073) + 925126182;
               } else {
                  var9 = (1978673122) + (-641194307) - (-889007172);
               }
               continue;
            case -2068481311:
               return false;
            case -2068481310:
               var10000 = var2;
               var9 = 1220905583
                  ^ -111649056
                  ^ 647905286
                  ^ -589839220
                  ^ -522097481
                  ^ 1700890471;
               break;
            case -2068481309:
               var10000 = -var2 - (1);
               var9 = 1220905583;
               var9 = fr.U(var9, 1259326993);
         }

         int var5;
         switch (var9) {
            case -833307692:
               throw null;
            case -833307691:
            default:
               var5 = var10000;
               if (var4 == KeyAction.Press) {
                  var9 = -2069552165;
                  var9 = fr.W(var9, 562503504);
               } else {
                  var9 = 339140402;
                  var9 = fr.V(var9, 1637765558);
               }
         }

         while (true) {
            switch (var9) {
               case -1559122899:
                  if (!this.h.remove(var5)) {
                     var9 = -1551916341;
                     var9 = fr.Z(var9, -1523418642);
                  } else {
                     var9 = 272222794;
                     var9 = fr.Y(var9, 1836636692);
                  }
                  break;
               case -1559122898:
               default:
                  this.h.add(var5);
                  return (boolean)(1);
               case -1559122897:
                  if (!var1) {
                     var9 = -265139157;
                     var9 = fr.aa(var9, -347334678);
                  } else {
                     var9 = -348490124
                        - (-973918310)
                        - (-39290151)
                        + 2071126070;
                  }
                  break;
               case -1559122895:
                  return (boolean)((int)-1429411274L ^ true);
               case -1559122894:
                  if (var2 != 0) {
                     var9 = Math.max(-1074056441, 303446945)
                           * 503723039
                           / (3)
                        ^ 1586956318;
                  } else {
                     var9 = 325131087;
                     var9 = fr.ab(var9, 148590607);
                  }
                  break;
               case -1559122893:
                  return (boolean)((int)1028976370L ^ true);
               case -1559122892:
                  if (var4 != KeyAction.Release) {
                     var9 = (-1541010069) / 8 / (5) + -1520597642;
                  } else {
                     var9 = -587609833;
                     var9 = fr.X(var9, -573949613);
                  }
                  break;
               case -1559122891:
                  if (var2 == (1)) {
                     var9 = Math.max(
                           (325131087) + -333439357 + (-859484330), 620082725
                        )
                        - -2115761676;
                  } else {
                     var9 = -480373287;
                     var9 = fr.ac(var9, 1268073656);
                  }
                  break;
               case -1559122890:
                  ai.t(
                     -1,
                     -1,
                     -4,
                     6,
                     0,
                     2,
                     1
                  );
               case -1559122896:
                  return (boolean)((int)-573051669L ^ true);
               case -1559122889:
                  Module var6 = this.e;
                  if (var6 != null) {
                     var9 = Math.max(Math.max(-1902741312, 747413614), -1873086741)
                        + (-1427276292);
                  } else {
                     var9 = Math.max(-410867412, -412721463) * -688858755
                           - -563331555
                        ^ -1736657357;
                  }

                  Keybind var33;
                  switch (var9) {
                     case -679862678:
                     default:
                        var33 = var6.keybind;
                        var9 = 1102048587 + 64978738 + (-606740487);
                        break;
                     case -679862677:
                        oU.d(Double.longBitsToDouble(Long.parseUnsignedLong("1isnf4mudqah9", 32) ^ 2775043265775086121L));
                        return (boolean)(0);
                     case -679862676:
                        var33 = this.f;
                        var9 = (1102048587) + 64978738 + (-606740487);
                  }

                  Keybind var7;
                  Runnable var8;

                  var9 = switch (var9) {
                     default -> {
                        var7 = var33;
                        var8 = this.g;
                        this.h();
                        if (var1) {
                           yield (1933973587 - -124779118 ^ 48353733)
                              + 375599718;
                        } else {
                           yield Math.max(1101424144, 1609400630)
                                 / (14)
                                 * -907032883
                              + -696345728;
                        }
                     }
                     case 560286839 -> throw null;
                  };

                  while (true) {
                     switch (var9) {
                        case -1900350106:
                           String var10001 = "Bound to %s.";
                           Object[] var10002 = new Object[1];
                           var10002[0] = var6.keybind;
                           var6.info(var10001, var10002);
                           var9 = (337836626 - -1361616766 - -1880529139 + -471147660)
                                 / (5)
                              + (-1663123619);
                           break;
                        case -1900350105:
                           var7.set(var1, var2, var3);
                           if (var6 != null) {
                              var9 = Math.max(
                                       1225308270 * -2044495309 ^ 1985528306,
                                       -1503166053
                                    )
                                    / (9)
                                 - 1918903395;
                           } else {
                              var9 = 337836626;
                              var9 = fr.ah(var9, -1058846814);
                           }
                           break;
                        case -1900350104:
                           if (var8 != null) {
                              var9 = -652668724;
                              var9 = fr.aj(var9, 1195351107);
                           } else {
                              var9 = -249023579;
                              var9 = fr.ai(var9, -1509866824);
                           }
                           break;
                        case -1900350103:
                           return (boolean)((int)1578425491L ^ true);
                        case -1900350102:
                        default:
                           if (var2 == (256)) {
                              var9 = 1423534208;
                              var9 = fr.ad(var9, 487746603);
                           } else {
                              var9 = Math.max(1101424144, 1609400630)
                                    / 14
                                    * -907032883
                                 + (-696345728);
                           }
                           break;
                        case -1900350101:
                           var6.info("Removed bind.");
                           var9 = 337836626;
                           var9 = fr.ag(var9, -1639813108);
                           break;
                        case -1900350100:
                           return (boolean)(1);
                        case -1900350099:
                           var8.run();
                           var9 = Math.max(-249023579, 177017604)
                              ^ 2066905461
                              ^ -16408803;
                           break;
                        case -1900350098:
                           var7.reset();
                           if (var6 != null) {
                              var9 = -108173839;
                              var9 = fr.af(var9, 1959757494);
                           } else {
                              var9 = 337836626;
                              var9 = fr.ae(var9, 723667534);
                           }
                     }
                  }
            }
         }
      }
   }

   private void p(boolean var1, int var2, int var3, KeyAction var4) {
      int var8 = -1993051751 - -803378002;

      label93:
      while (true) {
         int var10000;
         switch (var8) {
            case -1189673754:
               if (!this.d.getAsBoolean()) {
                  var8 = -1331789270;
                  var8 = fr.u(var8, 1627361692);
               } else {
                  var8 = ((1296803910) * (-1832305791) ^ -1642358212) * -1168589809
                     - 87528255;
               }
               continue;
            case -1189673753:
               return;
            case -1189673752:
               this.q(var1, var2, var3);
               var8 = 1296803910;
               var8 = fr.v(var8, -2109532647);
               continue;
            case -1189673750:
               if (var4 == KeyAction.Release) {
                  var8 = Math.max(
                        (Math.max(-1891070196, -1781875552) ^ 1375701128)
                           * 1666844487,
                        -1936498287
                     )
                     + (198735310);
               } else {
                  var8 = 1296803910;
                  var8 = fr.t(var8, 220889680);
               }
               continue;
            case -1189673749:
            default:
               if (!this.c.getAsBoolean()) {
                  var8 = 137857297 / 16 - 1198289829;
               } else {
                  var8 = (-128336994 - (-1690726202)) / (6)
                     + (1660609022)
                     + (-991229566)
                     + (-2119451407);
               }
               continue;
            case -1189673748:
               if (var4 == KeyAction.Press) {
                  var8 = (-542807310) - (383291189) + -263575248;
               } else {
                  var8 = -220632987;
                  var8 = fr.m(var8, 1093855846);
               }
               continue;
            case -1189673747:
               var10000 = 1;
               var8 = (1772890477) / 9 - (172068967) ^ 781020353;
               break;
            case -1189673746:
               iC.n(16, 8, 10, 2);
               uR.d(10, 16, 13);
            case -1189673751:
               var10000 = 0;
               var8 = 1772890477;
               var8 = fr.n(var8, 1092756204);
         }

         int var5;
         Iterator var6;
         switch (var8) {
            case 804345743:
               nd.n(Long.parseUnsignedLong("2lp4o4gf903jd", 32) ^ 3090762525182004847L);
            case 804345742:
            default:
               var5 = var10000;
               var6 = this.b.getAll().iterator();
               var8 = (-253751256 / 12 ^ 536414286)
                  + (-1505250060);
         }

         label91:
         while (true) {
            switch (var8) {
               case -2020863019:
                  VelocityPlusPlusBridge.shouldCancelPush();
               case -2020863020:
               default:
                  if (!var6.hasNext()) {
                     var8 = -128336994;
                     var8 = fr.o(var8, -1880494787);
                     continue label93;
                  }

                  var8 = Math.max((-912756486) + (-373871738), -1516480157)
                     - 734234794;
                  continue;
               case -2020863018:
            }

            Module var7 = (Module)var6.next();
            if (var7.keybind.matches(var1, var2, var3)) {
               var8 = -890411243;
               var8 = fr.p(var8, -1806016353);
            } else {
               var8 = -1893740288 - (-2141247027);
            }

            while (true) {
               switch (var8) {
                  case 247506735:
                  default:
                     if (var5 == 0) {
                        var8 = (-1953114138) - -23418030 + -1400515640
                           ^ 927049580;
                     } else {
                        var8 = (Math.max(-1945814435, 105012001) - (-501469290))
                              / 7
                              * (-790688951)
                           ^ 1019775689;
                     }
                     continue;
                  case 247506736:
                     if (var7.toggleOnBindRelease) {
                        var8 = 614614461;
                        var8 = fr.q(var8, 1613989389);
                     } else {
                        var8 = -1893740288 - -2141247027;
                     }
                     continue;
                  case 247506737:
                     var7.toggle();
                     var8 = -1893740288 - -2141247027;
                     continue;
                  case 247506738:
                     if (var7.isActive()) {
                        var8 = -1945814435;
                        var8 = fr.r(var8, 1067748815);
                     } else {
                        var8 = -1893740288 - -2141247027;
                     }
                     continue;
                  case 247506739:
                     var8 = 1914667201;
                     var8 = fr.s(var8, -233230425);
                     continue label91;
                  case 247506740:
               }

               dP.v(
                  0,
                  256,
                  0,
                  Double.longBitsToDouble(Long.parseUnsignedLong("70mkpth47bqt9", 32) ^ -5731224235675358295L)
               );
               J.a();
               var8 = -617847912 + -2147387369 ^ -647008481;
            }
         }
      }
   }

   private void q(boolean var1, int var2, int var3) {
      int var13 = 377765843;
      var13 = fr.aC(var13, 584928266);
      switch (var13) {
         case -977733146:
         default:
            Iterator var4 = this.b.getActive().iterator();
            var13 = ((-1128715556) - (891427465) + -1385069233) * -409671639
               - 1776055773
               - -1907049859;

            label101:
            while (true) {
               Module var5;
               Iterator var6;
               switch (var13) {
                  case -42887530:
                     throw null;
                  case -42887529:
                     return;
                  case -42887528:
                  default:
                     if (var4.hasNext()) {
                        var13 = (-525772426 + -865582988)
                              / 7
                              * -480585283
                              / 10
                           - (238241761);
                     } else {
                        var13 = -870649691;
                        var13 = fr.an(var13, -251591389);
                     }
                     continue;
                  case -42887527:
                     var5 = (Module)var4.next();
                     var6 = var5.settings.iterator();
                     var13 = 1703271615;
                     var13 = fr.ao(var13, -2087859719);
               }

               label98:
               while (true) {
                  switch (var13) {
                     case -622614904:
                     default:
                        if (var6.hasNext()) {
                           var13 = 1949623453;
                           var13 = fr.aq(var13, -197934062);
                        } else {
                           var13 = 685221019;
                           var13 = fr.ap(var13, 416789570);
                        }
                        break;
                     case -622614903:
                        SettingGroup var7 = (SettingGroup)var6.next();
                        Iterator var8 = var7.iterator();
                        var13 = (-1995661805) + (-447005353) - -187426794;

                        label96:
                        while (true) {
                           Setting var9;
                           KeybindSetting var10;
                           label84:
                           switch (var13) {
                              case 2039726929:
                                 var13 = 1703271615;
                                 var13 = fr.ay(var13, -970249020);
                                 continue label98;
                              case 2039726930:
                                 break label98;
                              case 2039726931:
                                 var9 = (Setting)var8.next();
                                 if (!(var9 instanceof KeybindSetting)) {
                                    var13 = -1995661805;
                                    var13 = fr.at(var13, 1897804080);
                                    continue;
                                 }

                                 var13 = -1000505017;
                                 var13 = fr.au(var13, 463400740);
                                 switch (var13) {
                                    case -192160072:
                                    default:
                                       var10 = (KeybindSetting)var9;
                                       Keybind var11 = var10.get();
                                       if (!var11.matches(var1, var2, var3)) {
                                          var13 = Math.max(482496283 - (2013325864), -1133318578)
                                             - 1823990836
                                             + (-534350944);
                                       } else {
                                          var13 = 1282959521 * -663266969
                                             + (656226016)
                                             - 316984047;
                                       }
                                       break label84;
                                    case -192160071:
                                       break label98;
                                 }
                              case 2039726932:
                              default:
                                 if (var8.hasNext()) {
                                    var13 = -1825995197;
                                    var13 = fr.as(var13, 11300755);
                                 } else {
                                    var13 = -1599954311;
                                    var13 = fr.ar(var13, 598989872);
                                 }
                                 continue;
                           }

                           label94:
                           while (true) {
                              switch (var13) {
                                 case 803306934:
                                    throw null;
                                 case 803306935:
                                    var13 = (-1995661805) + -447005353 - (-187426794);
                                    continue label96;
                                 case 803306936:
                                    try {
                                       var10.runAction();
                                    } catch (VirtualMachineError var14) {
                                       var13 = -1227416766;
                                       var13 = fr.aA(var13, 1758712432);
                                       switch (var13) {
                                          case -1172182295:
                                             return;
                                          case -1172182294:
                                          default:
                                             throw var14;
                                       }
                                    } catch (Throwable var15) {
                                       var13 = -983632005;
                                       var13 = fr.aB(var13, -1546376278);

                                       while (true) {
                                          switch (var13) {
                                             case 604396794:
                                             default:
                                                this.b.pp$fcdfc3c7$reportFailure(var5, "keybind action " + var9.name, var15);
                                                var13 = 1473699677;
                                                var13 = fr.ax(var13, -146805264);
                                                continue label94;
                                             case 604396795:
                                                oV.g(14, 5);
                                                var13 = (719947222) * (2090353337) + (964585158);
                                          }
                                       }
                                    }

                                    var13 = (2043483756)
                                       - (1017005538)
                                       - (973919183)
                                       + (750747902);
                                    break;
                                 case 803306937:
                                    var13 = 1473699677;
                                    var13 = fr.aw(var13, 205259539);
                                    break;
                                 case 803306938:
                                 default:
                                    var13 = -1995661805;
                                    var13 = fr.av(var13, -128052072);
                                    continue label96;
                              }
                           }
                        }
                     case -622614902:
                        break label98;
                     case -622614901:
                        var13 = -1128715556;
                        var13 = fr.az(var13, -2031679066);
                        continue label101;
                  }
               }

               ny.j(
                  (boolean)((int)1849706343L ^ true),
                  (boolean)(1),
                  (boolean)((int)-395444092L ^ true),
                  -3,
                  1,
                  -1,
                  Double.longBitsToDouble(Long.parseUnsignedLong("4c968n6gj43gt", 32) ^ 8778862273250856477L),
                  (boolean)((int)1027449269L ^ true),
                  (boolean)(0),
                  Float.intBitsToFloat(1065353216)
               );
               nI.disabled();
               return;
            }
         case -977733145:
            throw null;
      }
   }

}
