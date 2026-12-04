package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.core.account.Account;
import com.nnpg.aliceclient.utils.ChatUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import net.minecraft.client.MinecraftClient;

public final class sp implements Iterable<Account> {
   private final List<Account> a = new ArrayList<>();
   private Account b;
public static sp a() {
      return uB.INSTANCE;
   }

   public boolean b(Account var1) {
      int var2 = -2133846995;
      var2 = nW.h(var2, -444839538);

      while (true) {
         switch (var2) {
            case 1075512980:
            default:
               Objects.requireNonNull(var1, "account");
               if (this.d(var1.getName()) != null) {
                  var2 = -1368277186;
                  var2 = nW.g(var2, 389801896);
               } else {
                  var2 = 1073962839;
                  var2 = nW.f(var2, 318088678);
               }
               break;
            case 1075512981:
               throw null;
            case 1075512982:
               return (boolean)((int)1965552614L ^ true);
            case 1075512983:
               this.a.add(var1);
               return (boolean)(1);
         }
      }
   }

   public boolean c(Account var1) {
      int var2 = (
            Math.max(-957060647 / (8), 2052085525)
               ^ -1929046138
         )
         + (1771217060);

      while (true) {
         int var10000;
         switch (var2) {
            case 1625809205:
               var10000 = 1;
               var2 = ((1901385316) - 330395929) * (469997845)
                  + -1943083091
                  + (464965955);
               break;
            case 1625809206:
               if (this.a.remove(var1)) {
                  var2 = 89062775;
                  var2 = nW.e(var2, 1680874247);
               } else {
                  var2 = (
                        (484835567 ^ 1236070361 ^ 452776456) * (-1902134073)
                           ^ 1485203640
                     )
                     + (-12282449);
               }
               continue;
            case 1625809207:
            default:
               if (var1 != null) {
                  var2 = (-341262365 - 1644287848) * -1574253891 + 319762535;
               } else {
                  var2 = 484835567;
                  var2 = nW.d(var2, -931584398);
               }
               continue;
            case 1625809208:
               return (boolean)((int)-456153659L ^ true);
            case 1625809209:
               var10000 = 0;
               var2 = (1901385316 - (330395929)) * (469997845)
                  + (-1943083091)
                  + (464965955);
         }

         switch (var2) {
            case 1639439128:
               tj.a();
            case 1639439127:
            default:
               return (boolean)var10000;
         }
      }
   }

   public Account d(String var1) {
      int var4 = ((-1473482608) * 499842525 ^ -1267934918) + -108879109;

      while (true) {
         switch (var4) {
            case -1998960540:
               throw null;
            case -1998960539:
            default:
               if (var1 == null) {
                  var4 = (1638613849 - 895031847) / 4 ^ -2083601877;
               } else {
                  var4 = Math.max(-966127083, -404328358) + (1263656334)
                     ^ -1142815346;
               }
               break;
            case -1998960538:
               Iterator var2 = this.a.iterator();
               var4 = Math.max((-1950662827) / 10, -493353611) / 7
                  - -8601982;

               label39:
               while (true) {
                  Account var3;
                  switch (var4) {
                     case -19264632:
                        return null;
                     case -19264631:
                        var3 = (Account)var2.next();
                        if (var3.getName().equalsIgnoreCase(var1)) {
                           var4 = 1121852544;
                           var4 = nW.k(var4, 2113153042);
                        } else {
                           var4 = ((-1950437684) + (-1477898097) ^ -140267688)
                              - (-522701945)
                              - 1187847576;
                        }
                        break;
                     case -19264630:
                        return null;
                     case -19264629:
                     default:
                        if (var2.hasNext()) {
                           var4 = Math.max(-1167445912, 1253320231)
                              + -53399914
                              - 1219184948;
                        } else {
                           var4 = -2019858313;
                           var4 = nW.j(var4, -1315901266);
                        }
                        continue;
                  }

                  while (true) {
                     switch (var4) {
                        case -1671512348:
                           var4 = Math.max((-1950662827) / 10, -493353611) / 7
                              - (-8601982);
                           continue label39;
                        case -1671512347:
                        default:
                           return var3;
                        case -1671512346:
                           gC.d(
                              2,
                              (boolean)(1),
                              -1,
                              -8
                           );
                           as.E(
                              -1679,
                              (boolean)((int)2054875618L ^ true),
                              (boolean)(1),
                              (boolean)((int)-556469395L ^ true),
                              (boolean)(1),
                              0
                           );
                           var4 = -1629240104;
                           var4 = nW.i(var4, -1821521290);
                     }
                  }
               }
            case -1998960537:
               return null;
         }
      }
   }

   public Account e() {
      return this.b;
   }

   public int f() {
      return this.a.size();
   }

   public boolean g() {
      return this.a.isEmpty();
   }

   public List<Account> h() {
      return List.copyOf(this.a);
   }

   @Override
   public Iterator<Account> iterator() {
      return List.copyOf(this.a).iterator();
   }

   public int i(Collection<Account> var1) {
      int var6 = 1288451683;
      var6 = nW.p(var6, -2132022743);
      switch (var6) {
         case -389395729:
         default:
            List var2 = List.copyOf(var1);
            this.a.clear();
            int var3 = 0;
            Iterator var4 = var2.iterator();
            var6 = 488876996;
            var6 = nW.l(var6, -2032110756);

            label40:
            while (true) {
               switch (var6) {
                  case -1482894374:
                  default:
                     if (var4.hasNext()) {
                        var6 = -766125977;
                        var6 = nW.m(var6, 1659668455);
                     } else {
                        var6 = (
                              Math.max(
                                    -690648448 + -1614205898 ^ -1344438283,
                                    1843374803
                                 )
                                 ^ 732386840
                           )
                           + (1629738768);
                     }
                     continue;
                  case -1482894373:
                     return var3;
                  case -1482894372:
                     throw null;
                  case -1482894371:
                     Account var5 = (Account)var4.next();
                     if (!this.b(var5)) {
                        var6 = -201018360;
                        var6 = nW.o(var6, 189135637);
                     } else {
                        var6 = 1098189904;
                        var6 = nW.n(var6, -1643835523);
                     }
               }

               while (true) {
                  switch (var6) {
                     case -893594393:
                     default:
                        var3++;
                        var6 = ((1098189904) + 6406964 + 648712857 ^ 1269127812)
                           + 47577800
                           - 1530748536;
                        break;
                     case -893594392:
                        break label40;
                     case -893594391:
                        var6 = (
                              488876996 + -1939316410
                                 ^ 1400878967
                                 ^ 1640374159
                                 ^ -294252846
                           )
                           + 844703930;
                        continue label40;
                  }
               }
            }
         case -389395728:
      }

      rb.d(Float.intBitsToFloat(-1090519040), Float.intBitsToFloat(1073741824));
      return 256;
   }

   public boolean j(Account var1) {
      int var3 = 1599111672;
      var3 = nW.c(var3, -1618758563);
      switch (var3) {
         case -1342292622:
            rp.c(
               (boolean)(0),
               (boolean)(1),
               (boolean)(0),
               8,
               3,
               (boolean)(0),
               (boolean)(0)
            );
            uC.e(64, 16);
         case -1342292623:
         default:
            Objects.requireNonNull(var1, "account");
            MinecraftClient var2 = MinecraftClient.getInstance();
            if (!var2.isOnThread()) {
               var3 = (
                        (-1396090151 - (1103113802)) * (2120215993)
                           - -633630106
                     )
                     / (2)
                  ^ 939380282;
            } else {
               var3 = Math.max(-1060418613, -293708792) / 12
                  - 988035048;
            }

            while (true) {
               switch (var3) {
                  case -1012510783:
                     lO.h(16, 64, 0);
                     aX.l(
                        Float.intBitsToFloat(-1082130432),
                        (boolean)((int)1598072188L ^ true),
                        (boolean)(0),
                        (boolean)(0),
                        Double.longBitsToDouble(Long.parseUnsignedLong("1i94m1gjl36dn", 32) ^ -6429849389034792521L),
                        Double.longBitsToDouble(Long.parseUnsignedLong("67mvmpvtidl2o", 32) ^ 2558878911432152152L),
                        (boolean)((int)1228949001L ^ true),
                        (boolean)(0)
                     );
                     return (boolean)((int)395345767L ^ true);
                  case -1012510782:
                     String var8 = "Could not switch to %s. The session is unchanged.";
                     Object[] var9 = new Object[1];
                     var9[0] = var1.getName();
                     ChatUtils.error(var8, var9);
                     return (boolean)(0);
                  case -1012510781:
                  default:
                     throw new IllegalStateException("Accounts.login must run on the client thread");
                  case -1012510780:
                     if (!rC.c(var2, var1)) {
                        var3 = -1688270304;
                        var3 = nW.b(var3, 612544808);
                     } else {
                        var3 = -1382478109;
                        var3 = nW.a(var3, 63930066);
                     }
                     break;
                  case -1012510779:
                     this.b = var1;
                     String var10000 = "Logged in as %s.";
                     Object[] var10001 = new Object[1];
                     var10001[0] = var1.getName();
                     ChatUtils.info(var10000, var10001);
                     return (boolean)((int)1811077482L ^ true);
               }
            }
      }
   }

}
