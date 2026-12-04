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

public final class oq implements ConfigSystem {
   public static final int a = 1;
   public static final String b;
   public static final String c;
   private static final Logger d = LoggerFactory.getLogger("ALICE Client/Macros");
   private final rK e;
public oq(rK var1) {
      this.e = Objects.requireNonNull(var1, "macros");
   }

   @Override
   public String name() {
      return "macros";
   }

   @Override
   public NbtCompound toTag() {
      int var5 = 1109039679 / (2) + (-696341426) ^ 2034433453;
      switch (var5) {
         case -1899428673:
            nq.d(2);
         case -1899428672:
         default:
            NbtCompound var1 = new NbtCompound();
            var1.putInt("schemaVersion", 1);
            NbtList var2 = new NbtList();
            Iterator var3 = this.e.c().iterator();
            var5 = ((-1410108320 - -990091566) * -365801177 + -179313465)
                  / 13
               + -1232031954;

            while (true) {
               switch (var5) {
                  case -1312082222:
                     return null;
                  case -1312082221:
                     cN var4 = (cN)var3.next();
                     var2.add(var4.g());
                     var5 = ((-1410108320 - (-990091566)) * -365801177 + -179313465)
                           / (13)
                        + -1232031954;
                     break;
                  case -1312082220:
                  default:
                     if (var3.hasNext()) {
                        var5 = Math.max(
                              -289609637
                                 / 6
                                 / (4),
                              1643302436
                           )
                           ^ -801507081;
                     } else {
                        var5 = (1507373043) * (362772615) - -1552339459
                           ^ 922334717;
                     }
                     break;
                  case -1312082219:
                     var1.put("macros", var2);
                     return var1;
               }
            }
      }
   }

   @Override
   public void fromTag(NbtCompound var1) {
      int var9 = (
            (-2053636012 - -313084110 ^ 56241072) / 15
               ^ -1609866282
         )
         + (-2063592263);
      int var2;
      switch (var9) {
         case -565343958:
            throw null;
         case -565343957:
         default:
            var2 = var1.getInt("schemaVersion", 1);
            if (var2 > 1) {
               var9 = -193484496;
               var9 = nN.b(var9, -1004177271);
            } else {
               var9 = 2062397322;
               var9 = nN.a(var9, 1560658503);
            }
      }

      while (true) {
         switch (var9) {
            case 1064499059:
               throw null;
            case 1064499060:
               ArrayList var3 = new ArrayList();
               int var4 = 0;
               Iterator var5 = var1.getListOrEmpty("macros").iterator();
               var9 = Math.max(
                     1804711014 * (121141345) - (489258680), -1844625691
                  )
                  - -17829271;

               label78:
               while (true) {
                  Optional var7;
                  label73:
                  switch (var9) {
                     case 855357829:
                     default:
                        if (var5.hasNext()) {
                           var9 = 690519754 / 9
                              + 778633413;
                        } else {
                           var9 = -586434807;
                           var9 = nN.c(var9, -786027365);
                        }
                        continue;
                     case 855357830:
                        NbtElement var6 = (NbtElement)var5.next();
                        if (var6 instanceof NbtCompound) {
                           var9 = Math.max(-1913744160, -1440499057) * (-1080522269)
                                 + (762160852)
                                 - (644023181)
                              ^ 555378194;
                        } else {
                           var9 = -338073303;
                           var9 = nN.d(var9, -1302481203);
                        }

                        Optional var10000;
                        switch (var9) {
                           case 1483600132:
                              return;
                           case 1483600133:
                              var10000 = Optional.empty();
                              var9 = 1956719554;
                              var9 = nN.e(var9, 1999130112);
                              break;
                           case 1483600134:
                           default:
                              NbtCompound var8 = (NbtCompound)var6;
                              var10000 = cN.h(var8);
                              var9 = ((1956719554) - -2120030111 ^ -1795812227)
                                 + -1093803513
                                 - -1341397886;
                        }

                        switch (var9) {
                           case 1959416994:
                              ue.a();
                              eb.c((char)(65));
                           case 1959416993:
                           default:
                              var7 = var10000;
                              if (var7.isPresent()) {
                                 var9 = -856375697;
                                 var9 = nN.f(var9, -385361615);
                              } else {
                                 var9 = (-1382812630) + -401480170 - -1096219752
                                    ^ -1217211419;
                              }
                              break label73;
                        }
                     case 855357831:
                        int var11 = this.e.g(var3);
                        var4 += var11;
                        if (var4 > 0) {
                           var9 = -1637726834;
                           var9 = nN.g(var9, -1282159119);
                        } else {
                           var9 = (934372513) + -561864762 - -730339596;
                        }

                        while (true) {
                           switch (var9) {
                              case 1102847345:
                                 throw null;
                              case 1102847346:
                              default:
                                 d.warn("Skipped {} macro entries that were invalid or repeated an earlier name", var4);
                                 var9 = 934372513 + (-561864762) - -730339596;
                                 break;
                              case 1102847347:
                                 return;
                           }
                        }
                     case 855357832:
                        return;
                  }

                  while (true) {
                     switch (var9) {
                        case 1636697420:
                           var9 = Math.max(
                                 1804711014 * 121141345 - (489258680),
                                 -1844625691
                              )
                              - -17829271;
                           continue label78;
                        case 1636697421:
                           var4++;
                           var9 = (
                                 ((55388029) - 1989876601) / (8)
                                    ^ -851238338
                              )
                              - 97377485
                              - (-713457242);
                           break;
                        case 1636697422:
                           kF.e(
                              Float.intBitsToFloat(-1082130432),
                              Float.intBitsToFloat(1120403456),
                              1
                           );
                           return;
                        case 1636697423:
                        default:
                           var3.add((cN)var7.get());
                           var9 = (
                                 ((55388029) - 1989876601) / 8
                                    ^ -851238338
                              )
                              - (97377485)
                              - (-713457242);
                     }
                  }
               }
            case 1064499061:
            default:
               d.warn("macros.nbt has schema {}, newer than {}; loading the entries that can be read", var2, 1);
               var9 = 2062397322 / 2 ^ 33824945;
         }
      }
   }

   static {
      String[] var10000 = new String[2];
      _u("ۀާݓհٛ\u05faҔծЉݰӇ\u074cҔܐظܢժҝѐսձ", var10000, 0, 2, -1592326033);
      _s = var10000;
      b = _s[0];
      c = _s[1];
}

}
