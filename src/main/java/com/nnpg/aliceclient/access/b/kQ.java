package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.bridge.builtin.FreecamBridge;
import com.nnpg.aliceclient.core.config.ConfigSystem;
import java.util.Iterator;
import java.util.Map.Entry;
import net.minecraft.nbt.NbtCompound;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class kQ implements ConfigSystem {
   public static final int a = 1;
   public static final String b;
   public static final String c;
   public static final String d;
   public static final String e;
   public static final String f;
   private static final Logger g = LoggerFactory.getLogger("ALICE Client/Classic");
   private static final kQ INSTANCE = new kQ();
   private final dA h = new dA();
public static kQ a() {
      return INSTANCE;
   }

   public dA b() {
      return this.h;
   }

   @Override
   public String name() {
      return "gui-classic";
   }

   @Override
   public NbtCompound toTag() {
      int var7 = (-2032666114 * -741782833 ^ 557519878) - (247018335);
      switch (var7) {
         case 699814148:
            throw null;
         case 699814149:
         default:
            NbtCompound var1 = new NbtCompounvar1.putInt("schemaVersion", 1);
            NbtCompound var2 = new NbtCompounIterator var3 = this.h.b().entrySet().iterator();
            var7 = -1202813658;
            var7 = dK.g(var7, -2135392351);

            while (true) {
               switch (var7) {
                  case -460959665:
                     Entry var4 = (Entry)var3.next();
                     hd var5 = (hd)var4.getValue();
                     NbtCompound var6 = new NbtCompounvar6.putInt("x", var5.a());
                     var6.putInt("y", var5.b());
                     var6.putBoolean("collapsed", var5.c());
                     var2.put((String)var4.getKey(), var6);
                     var7 = -1202813658 + -688265505 - -315689037 + 1114430462;
                     break;
                  case -460959664:
                  default:
                     if (var3.hasNext()) {
                        var7 = 419832873;
                        var7 = dK.h(var7, 1925793414);
                     } else {
                        var7 = -973628923 ^ -71896463 ^ -624478171;
                     }
                     break;
                  case -460959663:
                     var1.put("panels", var2);
                     return var1;
                  case -460959662:
                     throw null;
               }
            }
      }
   }

   @Override
   public void fromTag(NbtCompound var1) {
      int var8 = (534121496) / 12 ^ 566014314;
      int var2;
      switch (var8) {
         case 589011653:
            rp.g(0, 1);
            cF.g(
               Double.longBitsToDouble(Long.parseUnsignedLong("943n4246uqdeo", 32) ^ 3309833538063119832L),
               11,
               Double.longBitsToDouble(Long.parseUnsignedLong("1uqikvu9qtfov", 32) ^ 2344780012670861087L),
               (boolean)((int)-843196853L ^ true),
               Double.longBitsToDouble(Long.parseUnsignedLong("ftois75de0fb6", 32) ^ -4692086460359099034L)
            );
         case 589011654:
         default:
            var2 = var1.getInt("schemaVersion", 1);
            if (var2 > (1)) {
               var8 = -2089916949;
               var8 = dK.a(var8, 1797284485);
            } else {
               var8 = Math.max(Math.max(995417377, -1886846974), -1419709788)
                  + -719316660
                  - -652002068;
            }
      }

      while (true) {
         label52:
         switch (var8) {
            case 928102784:
               break;
            case 928102785:
               NbtCompound var3 = var1.getCompoundOrEmpty("panels");
               this.h.i();
               int var4 = 0;
               Iterator var5 = var3.getKeys().iterator();
               var8 = 1667472242;
               var8 = dK.b(var8, -101804611);

               label63:
               while (true) {
                  String var6;
                  NbtCompound var7;
                  switch (var8) {
                     case 1790974134:
                        if (var4 > 0) {
                           var8 = -993203401;
                           var8 = dK.f(var8, 499541372);
                        } else {
                           var8 = Math.max(
                                 390230080 * (-2048852295) * -876915739
                                    + 1195442762,
                                 -1671305382
                              )
                              ^ -1052292803;
                        }
                        continue;
                     case 1790974135:
                        return;
                     case 1790974136:
                        var6 = (String)var5.next();
                        var7 = var3.getCompoundOrEmpty(var6);
                        if (var7.contains("x")) {
                           var8 = (-2070296056) + -468098055 ^ -1820124771;
                        } else {
                           var8 = -1794448119 - (538228471)
                              ^ 2714704
                              ^ -1880132133;
                        }
                        break;
                     case 1790974137:
                     default:
                        if (var5.hasNext()) {
                           var8 = -469613182;
                           var8 = dK.d(var8, 9467422);
                        } else {
                           var8 = 1702364366;
                           var8 = dK.c(var8, -787484523);
                        }
                        continue;
                     case 1790974138:
                        g.warn("Skipped {} panel positions without x and y", var4);
                        var8 = Math.max(
                              390230080 * (-2048852295) * -876915739
                                 + 1195442762,
                              -1671305382
                           )
                           ^ -1052292803;
                        continue;
                     case 1790974139:
                        FreecamBridge.pickCrosshair(Float.intBitsToFloat(-1082130432));
                        return;
                  }

                  while (true) {
                     switch (var8) {
                        case -80726119:
                           var4++;
                           var8 = (1667472242 + 614946952) * (-60615901)
                              + (-1888014453);
                           continue label63;
                        case -80726118:
                           break label52;
                        case -80726117:
                           this.h
                              .c(
                                 var6,
                                 var7.getInt("x", 0),
                                 var7.getInt("y", 0),
                                 var7.getBoolean("collapsed", (boolean)(0))
                              );
                           var8 = 1667472242;
                           var8 = dK.e(var8, -1971552460);
                           continue label63;
                        case -80726116:
                        default:
                           if (!var7.contains("y")) {
                              var8 = -1794448119 - (538228471)
                                 ^ 2714704
                                 ^ -1880132133;
                           } else {
                              var8 = Math.max(
                                    -2128161313 - -1618310006,
                                    -535728945
                                 )
                                 - -429125190;
                           }
                     }
                  }
               }
            case 928102786:
            default:
               g.warn("gui-classic.nbt has schema {}, newer than {}; loading the entries that can be read", var2, 1);
               var8 = Math.max(Math.max(995417377, -1886846974), -1419709788)
                  + -719316660
                  - -652002068;
               continue;
         }

         kM.m(2);
         return;
      }
   }

   static {
      String[] var10000 = new String[5];
      _u("ިғߧҨԒڦ֤ܒڴܟܑ݆۩Ւَ߫\u058bگޥ߄غջдח߬ӲԱԎЌغի߹ݸߟ֩", var10000, 0, 5, -517801887);
      _s = var10000;
      b = _s[0];
      c = _s[1];
      d = _s[2];
      e = _s[3];
      f = _s[4];
}

}
