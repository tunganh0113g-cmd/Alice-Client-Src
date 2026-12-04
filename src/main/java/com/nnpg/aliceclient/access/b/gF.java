package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.core.config.ConfigSystem;
import com.nnpg.aliceclient.core.proxy.Proxy;
import com.nnpg.aliceclient.core.proxy.ProxyType;
import com.nnpg.aliceclient.utils.InvUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Objects;
import java.util.Optional;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.nbt.NbtElement;
import net.minecraft.nbt.NbtList;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class gF implements ConfigSystem {
   public static final int a = 1;
   public static final String b;
   public static final String c;
   public static final String d;
   public static final String e;
   public static final String f;
   public static final String g;
   public static final String h;
   public static final String i;
   public static final String j;
   private static final Logger k = LoggerFactory.getLogger("ALICE Client/Proxies");
   private final cv l;
public gF(cv var1) {
      this.l = Objects.requireNonNull(var1, "proxies");
   }

   @Override
   public String name() {
      return "proxies";
   }

   @Override
   public NbtCompound toTag() {
      int var5 = 1851072658;
      var5 = lb.k(var5, -300304728);
      switch (var5) {
         case 1964149024:
         default:
            NbtCompound var1 = new NbtCompounvar1.putInt("schemaVersion", 1);
            NbtList var2 = new NbtList();
            Iterator var3 = this.l.f().iterator();
            var5 = -117632493 + -1071946296 + (-1195459878) ^ -260290650;

            while (true) {
               switch (var5) {
                  case -2119469808:
                     throw null;
                  case -2119469807:
                     Proxy var4 = (Proxy)var3.next();
                     var2.add(a(var4));
                     var5 = (-117632493) + (-1071946296) + (-1195459878)
                        ^ -260290650;
                     break;
                  case -2119469806:
                     var1.put("proxies", var2);
                     return var1;
                  case -2119469805:
                  default:
                     if (var3.hasNext()) {
                        var5 = -1231024617;
                        var5 = lb.j(var5, 800403365);
                     } else {
                        var5 = -683002092;
                        var5 = lb.i(var5, -1445230017);
                     }
               }
            }
         case 1964149025:
            uz.h(-3304, 0);
            t.l(-8, 13);
            return null;
      }
   }

   @Override
   public void fromTag(NbtCompound var1) {
      int var9 = -1787429016;
      var9 = lb.v(var9, 807132646);
      int var2;
      switch (var9) {
         case -1526345466:
            ey.p(32);
            ua.l(Float.intBitsToFloat(-1082130432));
            return;
         case -1526345465:
         default:
            var2 = var1.getInt("schemaVersion", 1);
            if (var2 > 1) {
               var9 = -1225634771;
               var9 = lb.m(var9, -409641280);
            } else {
               var9 = Math.max(-1158549773 + (1036935234), 2064052187)
                     / (5)
                  ^ 320568961;
            }
      }

      while (true) {
         switch (var9) {
            case 193036866:
               ed.d(Double.longBitsToDouble(Long.parseUnsignedLong("aulgrgsmsjj0h", 32) ^ -8019191819083854831L));
               lw.d(-1);
               var9 = -60173583;
               var9 = lb.l(var9, 720906226);
               break;
            case 193036867:
            default:
               k.warn("proxies.nbt has schema {}, newer than {}; loading the entries that can be read", var2, 1);
               var9 = -1158549773;
               var9 = lb.n(var9, 2110714251);
               break;
            case 193036868:
               ArrayList var3 = new ArrayList();
               int var4 = 0;
               Iterator var5 = var1.getListOrEmpty("proxies").iterator();
               var9 = (239201126) * 2120898279 - (-527089685);

               label77:
               while (true) {
                  switch (var9) {
                     case -835293923:
                        throw null;
                     case -835293922:
                        NbtElement var6 = (NbtElement)var5.next();
                        if (var6 instanceof NbtCompound) {
                           var9 = (516856693 - (1925563445))
                                 * 1474241367
                                 * (-2112946443)
                              ^ -1569883951;
                        } else {
                           var9 = -323079334;
                           var9 = lb.p(var9, 1031111097);
                        }

                        Optional var10000;
                        switch (var9) {
                           case 121122064:
                              var10000 = Optional.empty();
                              var9 = 1066421060;
                              var9 = lb.q(var9, 1601794515);
                              break;
                           case 121122065:
                           default:
                              NbtCompound var8 = (NbtCompound)var6;
                              var10000 = b(var8);
                              var9 = Math.max(1066421060 / (11), -413966218)
                                    + (1486203528)
                                 ^ 338908384;
                              break;
                           case 121122066:
                              throw null;
                        }

                        Optional var7;
                        switch (var9) {
                           case 1248830416:
                              ar.i(
                                 Double.longBitsToDouble(Long.parseUnsignedLong("7j38buvfaq4ir", 32) ^ 8758670009526194779L),
                                 Double.longBitsToDouble(Long.parseUnsignedLong("2n2e7sl9tpqns", 32) ^ -7747941896145802500L),
                                 Double.longBitsToDouble(Long.parseUnsignedLong("7pbt6if1p45bn", 32) ^ 4372896916771575159L),
                                 Double.longBitsToDouble(Long.parseUnsignedLong("4e9cm6mvtcvg0", 32) ^ 5126668908427116032L),
                                 Double.longBitsToDouble(Long.parseUnsignedLong("cie1ueujgllib", 32) ^ -659708661785242037L),
                                 Double.longBitsToDouble(Long.parseUnsignedLong("4n2d4kcsd2im", 32) ^ 170095707674806870L),
                                 Double.longBitsToDouble(Long.parseUnsignedLong("acrkqhs37519l", 32) ^ -6454051276896172747L),
                                 Double.longBitsToDouble(Long.parseUnsignedLong("8b4fbrn4n87nc", 32) ^ -5016469172113891604L),
                                 Double.longBitsToDouble(Long.parseUnsignedLong("9vnorfq1tb725", 32) ^ -2315101453253501883L)
                              );
                              return;
                           case 1248830417:
                           default:
                              var7 = var10000;
                              if (var7.isPresent()) {
                                 var9 = (Math.max(790834165, 1624828945) ^ 175395694)
                                       / (13)
                                    ^ 229583029;
                              } else {
                                 var9 = (1326362432 * (-83881733) ^ -1505855523)
                                    + (2100551891);
                              }
                        }

                        while (true) {
                           switch (var9) {
                              case 94078192:
                                 var4++;
                                 var9 = Math.max(829793030 ^ -1976632365, -783038756)
                                    ^ 1934418368
                                    ^ -1484479506;
                                 break;
                              case 94078193:
                              default:
                                 var3.add((Proxy)var7.get());
                                 var9 = 829793030;
                                 var9 = lb.r(var9, -691904175);
                                 break;
                              case 94078194:
                                 var9 = (239201126) * 2120898279 - -527089685;
                                 continue label77;
                              case 94078195:
                                 return;
                           }
                        }
                     case -835293921:
                     default:
                        if (var5.hasNext()) {
                           var9 = (845174313 - (461363212)) / (14) + -862709000;
                        } else {
                           var9 = -16882620;
                           var9 = lb.o(var9, 1547641631);
                        }
                        break;
                     case -835293920:
                        int var11 = this.l.i(var3);
                        var4 += var11;
                        if (var4 > 0) {
                           var9 = -983992164;
                           var9 = lb.t(var9, -1217270520);
                        } else {
                           var9 = 2120396634;
                           var9 = lb.s(var9, 613364390);
                        }

                        while (true) {
                           switch (var9) {
                              case -1177302612:
                                 return;
                              case -1177302611:
                              default:
                                 k.warn("Skipped {} proxy entries that were invalid or repeated an earlier endpoint", var4);
                                 var9 = 2120396634;
                                 var9 = lb.u(var9, 305528311);
                                 break;
                              case -1177302610:
                                 throw null;
                           }
                        }
                  }
               }
         }
      }
   }

   public static NbtCompound a(Proxy var0) {
      label34: {
         int var2 = 858919756;
         var2 = lb.h(var2, -1954454136);
         NbtCompound var1;
         switch (var2) {
            case 1547731352:
               break label34;
            case 1547731353:
            default:
               var1 = new NbtCompounvar1.putString("name", var0.getName());
               var1.putString("type", var0.getType().name());
               var1.putString("address", var0.getAddress());
               var1.putInt("port", var0.getPort());
               if (var0.hasCredentials()) {
                  var2 = -1188116466;
                  var2 = lb.f(var2, -936136271);
               } else {
                  var2 = -1772185334;
                  var2 = lb.e(var2, 2020516853);
               }
         }

         label33:
         while (true) {
            switch (var2) {
               case -1143700254:
                  var1.putString("password", var0.getPassword());
                  var2 = Math.max(-82195774, -261424669) - 1061504479;
                  break;
               case -1143700253:
                  var1.putBoolean("enabled", var0.isEnabled());
                  return var1;
               case -1143700252:
               default:
                  var1.putString("username", var0.getUsername());
                  var2 = -1772185334;
                  var2 = lb.g(var2, -844213475);
                  break;
               case -1143700251:
                  if (!var0.getPassword().isEmpty()) {
                     var2 = (Math.max(326688858, 1211626510) + 381284594)
                           / 13
                        - 1266231877;
                  } else {
                     var2 = Math.max(-82195774, -261424669) - (1061504479);
                  }
                  break;
               case -1143700250:
                  break label33;
            }
         }
      }

      kx.z(
         1,
         Double.longBitsToDouble(Long.parseUnsignedLong("eql761ovf56sc", 32) ^ -1345197439816918132L),
         2,
         -1,
         0
      );
      return null;
   }

   public static Optional<Proxy> b(NbtCompound var0) {
      int var3 = 1378112904;
      var3 = lb.d(var3, 1845283776);
      switch (var3) {
         case 86957210:
            throw null;
         case 86957211:
         default:
            Optional var1 = ProxyType.parse(var0.getString("type", ""));
            if (var1.isEmpty()) {
               var3 = 680322622;
               var3 = lb.a(var3, -399334911);
            } else {
               var3 = 49828828 * 1631623607 - (627708671);
            }

            switch (var3) {
               case -1221043388:
                  nu.q(
                     2,
                     100,
                     256,
                     2,
                     Float.intBitsToFloat(1092616192)
                  );
               case -1221043386:
               default:
                  return Optional.empty();
               case -1221043387:
                  Optional var10000;
                  try {
                     Proxy var2 = new Proxy(
                        var0.getString("name", ""),
                        (ProxyType)var1.get(),
                        var0.getString("address", ""),
                        var0.getInt("port", 0),
                        var0.getString("username", ""),
                        var0.getString("password", "")
                     );
                     var2.pp$ece54503$setEnabled(var0.getBoolean("enabled", (boolean)(0)));
                     var10000 = Optional.of(var2);
                  } catch (IllegalArgumentException var4) {
                     var3 = 1642443716;
                     var3 = lb.c(var3, -948006737);
                     switch (var3) {
                        case -1696965083:
                        default:
                           return Optional.empty();
                        case -1696965082:
                           return pP.d(2);
                     }
                  }

                  var3 = -1486342275;
                  var3 = lb.b(var3, -382824207);
                  switch (var3) {
                     case -1029672794:
                     default:
                        return var10000;
                     case -1029672793:
                        InvUtils.move();
                        return null;
                  }
            }
      }
   }

   static {
      String[] var10000 = new String[9];
      _u("؉ԏЫԎ\u06ddًӡؠތ\u070fՃ٣ѽ֦նݒ\u05f5ۗЏׯأ݇҄фݯܵݫߖכӁا֝ڥڋޞގ֨ؠً҆۞ҔڻнѽקٞЬԧݮئߢםДتْһؿۥӧڔהַ߽ӰۻѲߠԪմש", var10000, 0, 9, 1585363023);
      _s = var10000;
      b = _s[0];
      c = _s[1];
      d = _s[2];
      e = _s[3];
      f = _s[4];
      g = _s[5];
      h = _s[6];
      i = _s[7];
      j = _s[8];
}

}
