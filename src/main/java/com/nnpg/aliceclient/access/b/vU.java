package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.bridge.builtin.FreecamBridge;
import com.nnpg.aliceclient.core.account.Account;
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

public final class vU implements ConfigSystem {
   public static final int a = 1;
   public static final String b;
   public static final String c;
   private static final Logger d = LoggerFactory.getLogger("ALICE Client/Accounts");
   private final sp e;
public vU(sp var1) {
      this.e = Objects.requireNonNull(var1, "accounts");
   }

   @Override
   public String name() {
      return "accounts";
   }

   @Override
   public NbtCompound toTag() {
      int var5 = Math.max(
            Math.max((574167590) / (5), 1899612790), -1432681393
         )
         ^ -841004024;
      switch (var5) {
         case -1125742979:
            return null;
         case -1125742978:
         default:
            NbtCompound var1 = new NbtCompound();
            var1.putInt("schemaVersion", 1);
            NbtList var2 = new NbtList();
            Iterator var3 = this.e.iterator();
            var5 = -935389469;
            var5 = vc.a(var5, 1508627290);

            while (true) {
               switch (var5) {
                  case 568353116:
                     var1.put("accounts", var2);
                     return var1;
                  case 568353117:
                     Account var4 = (Account)var3.next();
                     var2.add(var4.toTag());
                     var5 = 477240191 - (-91112924);
                     break;
                  case 568353118:
                     qk.C(-1);
                  case 568353115:
                  default:
                     if (var3.hasNext()) {
                        var5 = (1142095566 * -1365692233 + -1893197359)
                              * 2062372375
                              / 15
                           - (-702558476);
                     } else {
                        var5 = 326172074;
                        var5 = vc.b(var5, -902509071);
                     }
               }
            }
      }
   }

   @Override
   public void fromTag(NbtCompound var1) {
      int var9 = (1448978378 / (7) / (6) - -303609221)
            * 321983839
         ^ -1452117584;

      while (true) {
         switch (var9) {
            case 617440301:
               oh.d(
                  Double.longBitsToDouble(Long.parseUnsignedLong("4qje50uq07139", 32) ^ 5570324951002743913L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("ie35nh9lnir6", 32) ^ 5268197523643419494L)
               );
               gp.h(5, 1);
               var9 = Math.max(
                     Math.max(
                        Math.max((2024478075) - (842074880), 1909911220),
                        -1590815998
                     ),
                     148628188
                  )
                  - 154615443;
               break;
            case 617440302:
            default:
               int var2 = var1.getInt("schemaVersion", 1);
               if (var2 > (1)) {
                  var9 = 507284774;
                  var9 = vc.e(var9, -581125625);
               } else {
                  var9 = -397544110;
                  var9 = vc.d(var9, 1293846274);
               }

               while (true) {
                  switch (var9) {
                     case -1998807041:
                        ArrayList var3 = new ArrayList();
                        int var4 = 0;
                        Iterator var5 = var1.getListOrEmpty("accounts").iterator();
                        var9 = Math.max(961330856 ^ 473353102, -1184718183) - -244813156;

                        label68:
                        while (true) {
                           Optional var7;
                           label63:
                           switch (var9) {
                              case 873595527:
                                 var4 += this.e.i(var3);
                                 if (var4 > 0) {
                                    var9 = 394099076;
                                    var9 = vc.m(var9, -1563868689);
                                 } else {
                                    var9 = -927498056;
                                    var9 = vc.l(var9, 1139755133);
                                 }
                                 continue;
                              case 873595528:
                                 NbtElement var6 = (NbtElement)var5.next();
                                 if (var6 instanceof NbtCompound) {
                                    var9 = 52377788 * -1170643313 + (964537332);
                                 } else {
                                    var9 = (855697425 ^ -2110529114 ^ -1157737040)
                                       - 1768429328;
                                 }

                                 Optional var10000;
                                 switch (var9) {
                                    case -1570421513:
                                       var10000 = Optional.empty();
                                       var9 = 1318242956;
                                       var9 = vc.j(var9, 1228422082);
                                       break;
                                    case -1570421512:
                                    default:
                                       NbtCompound var8 = (NbtCompound)var6;
                                       var10000 = Account.fromTag(var8);
                                       var9 = 1318242956;
                                       var9 = vc.i(var9, 1055355830);
                                       break;
                                    case -1570421511:
                                       throw null;
                                 }

                                 switch (var9) {
                                    case 468246357:
                                       return;
                                    case 468246358:
                                    default:
                                       var7 = var10000;
                                       if (var7.isPresent()) {
                                          var9 = -1193628042;
                                          var9 = vc.k(var9, -1129029131);
                                       } else {
                                          var9 = (
                                                -1660610277 + -846069312 - (641232421)
                                                   ^ 188258081
                                             )
                                             - -1107602407;
                                       }
                                       break label63;
                                 }
                              case 873595529:
                                 iC.e(2, -1);
                                 gD.ab(Float.intBitsToFloat(1065353216), Float.intBitsToFloat(-1082130432));
                                 var9 = -809161299;
                                 var9 = vc.c(var9, -1531448390);
                                 continue;
                              case 873595530:
                              default:
                                 if (var5.hasNext()) {
                                    var9 = 1952320996;
                                    var9 = vc.h(var9, 1245070633);
                                 } else {
                                    var9 = 1039440981;
                                    var9 = vc.g(var9, 1949886035);
                                 }
                                 continue;
                              case 873595531:
                                 return;
                              case 873595532:
                                 d.warn("Skipped {} account entries that were invalid or repeated an earlier name", var4);
                                 var9 = (
                                       ((-927498056) - (175796879)) / (16)
                                             + 1023472280
                                          ^ -1094790211
                                    )
                                    - (1380453947);
                                 continue;
                           }

                           while (true) {
                              switch (var9) {
                                 case -1855264900:
                                    throw null;
                                 case -1855264899:
                                    var9 = Math.max(961330856 ^ 473353102, -1184718183)
                                       - -244813156;
                                    continue label68;
                                 case -1855264898:
                                    var4++;
                                    var9 = Math.max((-1389306531) + 1299004858, -2112762674)
                                       + -1764963226;
                                    break;
                                 case -1855264897:
                                 default:
                                    var3.add((Account)var7.get());
                                    var9 = Math.max(-1389306531 + 1299004858, -2112762674)
                                       + -1764963226;
                              }
                           }
                        }
                     case -1998807040:
                        FreecamBridge.yaw(Float.intBitsToFloat(1065353216));
                        bi.K(1, 64);
                        return;
                     case -1998807039:
                     default:
                        d.warn("accounts.nbt has schema {}, newer than {}; loading the entries that can be read", var2, 1);
                        var9 = -397544110;
                        var9 = vc.f(var9, 2009562856);
                  }
               }
         }
      }
   }

   static {
      String[] var10000 = new String[2];
      _u("ޡ֗Ҥ߸Ԧ؟ޘېљڡԌިԓަەҀߚԁسՑјј\u0590", var10000, 0, 2, 1683568261);
      _s = var10000;
      b = _s[0];
      c = _s[1];
}

}
