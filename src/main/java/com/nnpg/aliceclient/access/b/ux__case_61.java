package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.core.module.Module;
import com.nnpg.aliceclient.modules.DelegatingInput;
import net.minecraft.client.input.Input;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.util.PlayerInput;
import net.minecraft.util.math.Vec2f;

public final class ux extends DelegatingInput {
   private final ClientPlayerEntity a;
private ux(dN var1, Input var2, ClientPlayerEntity var3) {
      super(var2);
      this.b = var1;
      this.a = var3;
   }

   @Override
   public void onActiveTick() {
      int var7 = Math.max(
            Math.max((-1455097998) * (29014745), -2050895901), 1749707268
         )
         ^ 1087823622;
      Module var1;
      switch (var7) {
         case 681358593:
            return;
         case 681358594:
         default:
            var1 = this.b.d();
            if (!this.b.i) {
               var7 = -358058947;
               var7 = qT.b(var7, -2129681096);
            } else {
               var7 = ((-1900356347) - (-1519134086) ^ 1217002526) + -424020344;
            }
      }

      while (true) {
         PlayerInput var10000;
         switch (var7) {
            case -2004290280:
               if (var1 != null) {
                  var7 = 1332977544;
                  var7 = qT.d(var7, -147923523);
               } else {
                  var7 = -1900356347;
                  var7 = qT.c(var7, 1801269509);
               }
               continue;
            case -2004290279:
               if (this.b.a.player != this.a) {
                  var7 = -1900356347;
                  var7 = qT.e(var7, -875083399);
               } else {
                  var7 = -1656051098
                     + 791134481
                     + (993098520)
                     - 64654395
                     + (1280503013)
                     - (-946646498);
               }
               continue;
            case -2004290278:
               var10000 = PlayerInput.DEFAULT;
               var7 = (490846310) * (-1779804077) / (6) - -340721993
                  ^ -1918665555;
               break;
            case -2004290277:
               if (this.delegate().playerInput == null) {
                  var7 = (966857104) / (11) - (2092186378);
               } else {
                  var7 = (902816572) + -1895439143 - (1262393722) - (-250726019);
               }
               continue;
            case -2004290276:
               uS.values();
               var7 = -2047713538 - (-327457022) + (-2021432282) + -1351517971
                  ^ -2004230559;
               continue;
            case -2004290275:
               return;
            case -2004290274:
               var10000 = this.delegate().playerInput;
               var7 = (490846310) * -1779804077 / (6) - -340721993
                  ^ -1918665555;
               break;
            case -2004290273:
            default:
               if (this.b.d != null) {
                  var7 = (
                        617652835 + 1069401903 - -57918707 + -182761219
                           ^ 63198040
                     )
                     - (-699387966);
               } else {
                  var7 = (1332977544) * (-1919454231) + (1181395537);
               }
               continue;
         }

         PlayerInput var2;
         Vec2f var3;

         var7 = switch (var7) {
            case -1719522162 -> throw null;
            default -> {
               var2 = var10000;
               var3 = this.delegate().getMovementInput();
               if (this.b.d == null) {
                  yield 881998828 / 2 - (-1936660866) ^ 246895649;
               } else {
                  yield Math.max(
                           Math.max(131913948, 989676512) / (5),
                           -285865992
                        )
                        * (10831719)
                     + 1582066098;
               }
            }
         };

         label175:
         while (true) {
            switch (var7) {
               case -2096143529:
                  var10000 = this.b.c.apply(var2);
                  var7 = 1286271776;
                  var7 = qT.h(var7, 256488919);
                  break label175;
               case -2096143528:
                  var10000 = var2;
                  var7 = 1286271776;
                  var7 = qT.g(var7, -1084540653);
                  break label175;
               case -2096143527:
               default:
                  if (this.b.c == null) {
                     var7 = -127436783;
                     var7 = qT.f(var7, 1743539730);
                  } else {
                     var7 = -1794220618 + (-1466444922) ^ -1096199573;
                  }
                  break;
               case -2096143526:
                  qY.ab(1);
               case -2096143530:
                  eS var5 = (eS)var1;
                  var10000 = var5.modifyLookInput(var2);
                  var7 = 1286271776;
                  var7 = qT.j(var7, -560504284);
                  break label175;
               case -2096143525:
                  var10000 = var2;
                  var7 = (1286271776 * -1560037695 ^ 448942933)
                     - (594423603)
                     + -2086338851;
                  break label175;
               case -2096143524:
                  if (var1 instanceof eS) {
                     var7 = Math.max(
                           -503444477
                              / (11)
                              / (2)
                              * 1980667337,
                           1962263165
                        )
                        + (236560601);
                  } else {
                     var7 = -1986693312;
                     var7 = qT.i(var7, 896898452);
                  }
            }
         }

         PlayerInput var4;
         Float var8;
         switch (var7) {
            case -166778848:
               U.m(
                  Double.longBitsToDouble(Long.parseUnsignedLong("9tuo2gadqqqq0", 32) ^ -2379305218154337472L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("7rjqardeashhr", 32) ^ 9065546880933316155L),
                  11,
                  7,
                  2,
                  4,
                  100,
                  1,
                  0
               );
               gn.A(
                  (boolean)(0),
                  (boolean)(1),
                  (boolean)((int)1764547163L ^ true),
                  (boolean)((int)410075094L ^ true)
               );
            case -166778849:
            default:
               var4 = var10000;
               var8 = this.b.m;
               if (var8 == null) {
                  var7 = 999097920;
                  var7 = qT.l(var7, 1818298296);
               } else {
                  var7 = -1433291523;
                  var7 = qT.k(var7, 1510557649);
               }
         }

         label171:
         while (true) {
            dN var6;
            switch (var7) {
               case -2046875451:
                  this.b.p = this.a.getYaw();
                  var7 = (-889604470) / (11) - 172885927
                     ^ 1869245069
                     ^ -828956258
                     ^ -723676553;
                  continue;
               case -2046875450:
                  var6 = dN.g(dN.e, this.a);
                  if (var6 == this.b) {
                     var7 = -528126684 + -1117605655 ^ -553794170;
                  } else {
                     var7 = 1955450361;
                     var7 = qT.p(var7, 846193545);
                  }
                  break;
               case -2046875449:
                  dN.h(dN.e, this.a, null);
                  if (!this.b.n) {
                     var7 = -1044787613;
                     var7 = qT.o(var7, -1346731811);
                  } else {
                     var7 = -889604470;
                     var7 = qT.n(var7, 2134481278);
                  }
                  continue;
               case -2046875448:
                  var4 = hP.o(var4, var3, this.b.p, var8);
                  this.setState(var4, hP.p(var4));
                  if (this.b.d != null) {
                     var7 = -2051177203;
                     var7 = qT.B(var7, 1225580644);
                  } else {
                     var7 = (619382225) * 1764225417 - (404206864);
                  }
                  continue;
               case -2046875447:
                  this.b.g = var8;
                  this.a.setYaw(var8);
                  this.b.n = (boolean)(1);
                  return;
               case -2046875446:
                  if (this.b.k != this.a) {
                     var7 = -1945646556 + (679811417) ^ 829672371;
                  } else {
                     var7 = -91828013;
                     var7 = qT.C(var7, -12495672);
                  }
                  continue;
               case -2046875445:
                  throw null;
               case -2046875444:
                  if (this.b.d == null) {
                     var7 = -1560193520;
                     var7 = qT.m(var7, -1330048530);
                  } else {
                     var7 = 1971757220 ^ -1630285373 ^ 1856657825;
                  }
                  continue;
               case -2046875443:
               default:
                  this.setState(var4, var3);
                  return;
               case -2046875442:
                  dN.h(dN.e, this.b.k, this.b);
                  var7 = ((-91828013) + -1173242536 ^ -705780681)
                     - -1174398168
                     + -561440293;
                  continue;
               case -2046875441:
                  this.b.k = this.a;
                  dN.a(dN.e, this.a, this.b);
                  var7 = (619382225) * 1764225417 - 404206864;
                  continue;
            }

            while (true) {
               switch (var7) {
                  case 1125505929:
                     if (dN.i(this.a.getYaw(), this.b.g)) {
                        var7 = -889604470;
                        var7 = qT.s(var7, -276623276);
                        continue label171;
                     }

                     var7 = 1955450361;
                     var7 = qT.t(var7, -1120846548);
                     break;
                  case 1125505930:
                     dN var47 = this.b;
                     if (var6 != null) {
                        var7 = -146431480 - -406877006 ^ -1194908646;
                     } else {
                        var7 = (1838501033) + 1836377847 - (1293832489)
                           ^ 228145617
                           ^ 926149357;
                     }

                     while (true) {
                        float var10001;
                        switch (var7) {
                           case -1220464310:
                              throw null;
                           case -1220464309:
                              var10001 = this.a.getYaw();
                              var7 = (1336847408)
                                    - (-1945166776)
                                    + (659841323)
                                    + 1377165150
                                 ^ 1148042994
                                 ^ 1281507062;
                              break;
                           case -1220464308:
                           default:
                              if (var6.n) {
                                 var7 = -498841278;
                                 var7 = qT.u(var7, 1820212594);
                              } else {
                                 var7 = (1838501033) + 1836377847 - (1293832489)
                                    ^ 228145617
                                    ^ 926149357;
                              }
                              continue;
                           case -1220464307:
                              if (var6.k == this.a) {
                                 var7 = 731282450;
                                 var7 = qT.w(var7, 1634154727);
                              } else {
                                 var7 = 1838501033;
                                 var7 = qT.v(var7, 1420723599);
                              }
                              continue;
                           case -1220464306:
                              if (dN.i(this.a.getYaw(), var6.g)) {
                                 var7 = 571467915;
                                 var7 = qT.y(var7, 1070977350);
                              } else {
                                 var7 = 1838501033;
                                 var7 = qT.x(var7, 1467614410);
                              }
                              continue;
                           case -1220464305:
                              var10001 = var6.p;
                              var7 = 1336847408;
                              var7 = qT.z(var7, -852853550);
                        }

                        switch (var7) {
                           case 889606260:
                              return;
                           case 889606261:
                           default:
                              var47.p = var10001;
                              var7 = -889604470;
                              var7 = qT.A(var7, -173778566);
                              continue label171;
                        }
                     }
                  case 1125505931:
                  default:
                     if (this.b.n) {
                        var7 = 1907613627;
                        var7 = qT.q(var7, -1693671215);
                     } else {
                        var7 = 1955450361 / (6) - -799597537;
                     }
                     break;
                  case 1125505932:
                     gv.values();
                     gP.q(Long.parseUnsignedLong("7c6bv3ocus0jt", 32) ^ 8509972738154037881L, Long.parseUnsignedLong("nddg4edncp7s", 32) ^ -843774172180407549L);
                     var7 = 2136885051;
                     var7 = qT.a(var7, -2015881892);
                     break;
                  case 1125505933:
                     if (this.b.k == this.a) {
                        var7 = 1418207190;
                        var7 = qT.r(var7, 1019636913);
                     } else {
                        var7 = 1955450361 / (6) - (-799597537);
                     }
               }
            }
         }
      }
   }

}
