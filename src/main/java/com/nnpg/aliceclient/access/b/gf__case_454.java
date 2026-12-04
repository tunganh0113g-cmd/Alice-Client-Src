package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.core.config.ConfigSystem;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Objects;
import java.util.Optional;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.nbt.NbtElement;
import net.minecraft.nbt.NbtList;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class gf implements ConfigSystem {
   public static final int a = 1;
   public static final String b;
   public static final String c;
   private static final Logger d = LoggerFactory.getLogger("ALICE Client/Profiles");
   private final an e;
public gf(an var1) {
      this.e = Objects.requireNonNull(var1, "profiles");
   }

   @Override
   public String name() {
      return "profiles";
   }

   @Override
   public NbtCompound toTag() {
      int var5 = Math.max((1866779161) + (35899919) ^ 325426320, -1958069231)
         - -233356607;
      switch (var5) {
         case 1878377974:
            throw null;
         case 1878377975:
         default:
            NbtCompound var1 = new NbtCompound();
            var1.putInt("schemaVersion", 1);
            NbtList var2 = new NbtList();
            Iterator var3 = this.e.b().iterator();
            var5 = 2092149870;
            var5 = kn.b(var5, 1177954393);

            while (true) {
               switch (var5) {
                  case -1928952991:
                     var1.put("profiles", var2);
                     return var1;
                  case -1928952990:
                     gn.m(10, (boolean)((int)-1396589533L ^ true));
                     gQ.e();
                     var5 = 1627703029;
                     var5 = kn.a(var5, -2081381638);
                     break;
                  case -1928952989:
                     aR var4 = (aR)var3.next();
                     var2.add(var4.h());
                     var5 = (2092149870) / 6 * (1091682317) - (1547973173);
                     break;
                  case -1928952988:
                  default:
                     if (var3.hasNext()) {
                        var5 = (
                                 Math.max(938969683 * (-1326850219), 569410688)
                                    + -700692351
                              )
                              / (4)
                           - 1939283297;
                     } else {
                        var5 = (-1402267557 - (-1540876622) ^ -1106636564)
                           - 692227556;
                     }
               }
            }
      }
   }

   @Override
   public void fromTag(NbtCompound var1) {
      int var9 = -873303248;
      var9 = kn.o(var9, 1686812669);
      int var2;
      switch (var9) {
         case 1076227571:
            hI.i(1);
         case 1076227570:
         default:
            var2 = var1.getInt("schemaVersion", 1);
            if (var2 > 1) {
               var9 = 1462458897;
               var9 = kn.d(var9, -306298664);
            } else {
               var9 = 1635634512;
               var9 = kn.c(var9, -1069583147);
            }
      }

      while (true) {
         switch (var9) {
            case 767891996:
               throw null;
            case 767891997:
            default:
               d.warn("profiles.nbt has schema {}, newer than {}; loading the entries that can be read", var2, 1);
               var9 = 1635634512 / (4) - 1808267421 + (-2127716505);
               break;
            case 767891998:
               ArrayList var3 = new ArrayList();
               int var4 = 0;
               Iterator var5 = var1.getListOrEmpty("profiles").iterator();
               var9 = -23524108;
               var9 = kn.e(var9, 1752453066);

               label75:
               while (true) {
                  Optional var7;
                  switch (var9) {
                     case 271488262:
                     default:
                        if (var5.hasNext()) {
                           var9 = Math.max(Math.max(-1620912838, -889400031), 745076110)
                              + (-473587845);
                        } else {
                           var9 = 179028175;
                           var9 = kn.f(var9, -1187268961);
                        }
                        continue;
                     case 271488263:
                        int var11 = this.e.j(var3);
                        var4 += var11;
                        if (var4 > 0) {
                           var9 = ((383291439) - (830259095) ^ -43881795)
                              + -568681955;
                        } else {
                           var9 = 1780516750;
                           var9 = kn.m(var9, 1743363274);
                        }

                        while (true) {
                           switch (var9) {
                              case -162245568:
                                 return;
                              case -162245567:
                                 return;
                              case -162245566:
                              default:
                                 d.warn("Skipped {} profile entries that were invalid or repeated an earlier name", var4);
                                 var9 = 1780516750;
                                 var9 = kn.n(var9, 1815842815);
                           }
                        }
                     case 271488264:
                        jV.e(
                           Double.longBitsToDouble(Long.parseUnsignedLong("cqa4ltba81oon", 32) ^ 8275529151113388823L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("2lfuoo4urc9vk", 32) ^ 3080418994620344308L),
                           Float.intBitsToFloat(1065353216)
                        );
                        pG.P(
                           Double.longBitsToDouble(Long.parseUnsignedLong("6o0ho102ug6a3", 32) ^ 7782844713159629123L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("b2l5907kov4ms", 32) ^ -1049152887498763556L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("5t0g1jdcu942o", 32) ^ 2198321334849933400L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("49a84c0ad8e1", 32) ^ 4455546721524949441L)
                        );
                        return;
                     case 271488265:
                        NbtElement var6 = (NbtElement)var5.next();
                        if (var6 instanceof NbtCompound) {
                           var9 = 204614333;
                           var9 = kn.h(var9, 364009151);
                        } else {
                           var9 = -1891665831;
                           var9 = kn.g(var9, 964282755);
                        }

                        Optional var10000;
                        switch (var9) {
                           case 162273676:
                              var10000 = Optional.empty();
                              var9 = 158711275;
                              var9 = kn.i(var9, 1131080003);
                              break;
                           case 162273677:
                           default:
                              NbtCompound var8 = (NbtCompound)var6;
                              var10000 = aR.i(var8);
                              var9 = Math.max(
                                    158711275
                                       / 13
                                       / (5)
                                       / (11),
                                    -855771310
                                 )
                                 ^ 1914612558;
                              break;
                           case 162273678:
                              return;
                        }

                        switch (var9) {
                           case 1914554458:
                              jA.g(
                                 Float.intBitsToFloat(1065353216),
                                 Float.intBitsToFloat(-1082130432),
                                 Float.intBitsToFloat(1092616192)
                              );
                              tm.s((boolean)(0), (boolean)((int)-1301175788L ^ true));
                           case 1914554459:
                           default:
                              var7 = var10000;
                              if (var7.isPresent()) {
                                 var9 = 992818416;
                                 var9 = kn.j(var9, -1094770395);
                              } else {
                                 var9 = Math.max(
                                          Math.max(Math.max(1012207289, 2145252946), 776288198),
                                          -412046025
                                       )
                                       / 3
                                    + (-1069116468);
                              }
                        }
                  }

                  while (true) {
                     switch (var9) {
                        case -354032153:
                           var4++;
                           var9 = -1627843949 / 7 + (-121483017);
                           break;
                        case -354032152:
                           var9 = -23524108;
                           var9 = kn.l(var9, 478298483);
                           continue label75;
                        case -354032151:
                        default:
                           var3.add((aR)var7.get());
                           var9 = -1627843949;
                           var9 = kn.k(var9, -1051266950);
                           break;
                        case -354032150:
                           throw null;
                     }
                  }
               }
         }
      }
   }

   static {
      String[] var10000 = new String[2];
      _u("ׇ؋Ԋ֓П܈սٝԉ۹צ݈ڜӆ\u061c֧ܤܙ؍߳ݻ\u074c֮", var10000, 0, 2, 1087897866);
      _s = var10000;
      b = _s[0];
      c = _s[1];
}

}
