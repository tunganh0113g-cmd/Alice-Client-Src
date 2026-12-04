package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.bridge.NameProtectionBridge;
import com.nnpg.aliceclient.core.config.ConfigSystem;
import com.nnpg.aliceclient.core.module.Module;
import com.nnpg.aliceclient.core.module.ModuleStore;
import com.nnpg.aliceclient.core.module.Modules;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.Map.Entry;
import net.minecraft.nbt.NbtCompound;

public final class ep implements ConfigSystem, ModuleStore {
   public static final int a = 1;
   private final Modules b;
   private final Map<String, NbtCompound> c = new LinkedHashMap<>();
public ep(Modules var1) {
      this.b = Objects.requireNonNull(var1, "modules");
   }

   @Override
   public String name() {
      return "modules";
   }

   @Override
   public NbtCompound toTag() {
      int var4 = -1969080000;
      var4 = ou.r(var4, -1288156658);
      switch (var4) {
         case -228071616:
         default:
            NbtCompound var1 = new NbtCompound();
            Iterator var2 = this.c.entrySet().iterator();
            var4 = -1056614042;
            var4 = ou.n(var4, 155424364);

            while (true) {
               switch (var4) {
                  case 609837405:
                     if (var2.hasNext()) {
                        var4 = 1375620774 * 984800521 * -788985205
                              - (35378240)
                           ^ 1757763473;
                     } else {
                        var4 = 1986705608;
                        var4 = ou.q(var4, -1862000341);
                     }
                     break;
                  case 609837406:
                     NbtCompound var5 = new NbtCompound();
                     var5.putInt("schemaVersion", 1);
                     var5.put("modules", var1);
                     return var5;
                  case 609837407:
                     Entry var6 = (Entry)var2.next();
                     var1.put((String)var6.getKey(), ((NbtCompound)var6.getValue()).copy());
                     var4 = -1056614042;
                     var4 = ou.p(var4, -36644887);
                     break;
                  case 609837408:
                     var2 = this.b.getAll().iterator();
                     var4 = (1041955210 / (15) ^ 2058136767)
                        + (-1513480418);
                     break;
                  case 609837409:
                  default:
                     if (var2.hasNext()) {
                        var4 = -1845378635;
                        var4 = ou.o(var4, 1242147260);
                     } else {
                        var4 = 962404160 / (4)
                           - -369236368;
                     }
                     break;
                  case 609837410:
                     nQ.f(
                        Double.longBitsToDouble(Long.parseUnsignedLong("fco4eqjvnhjtk", 32) ^ -5305083315572125772L),
                        -2,
                        2,
                        Double.longBitsToDouble(Long.parseUnsignedLong("eb027pcbk3175", 32) ^ 6516787598399210725L),
                        Double.longBitsToDouble(Long.parseUnsignedLong("cqqf40elvqpkp", 32) ^ -965489940672715111L)
                     );
                     return null;
                  case 609837411:
                     Module var3 = (Module)var2.next();
                     var1.put(a(var3.name), var3.toTag());
                     var4 = (1041955210 / (15) ^ 2058136767) + -1513480418;
               }
            }
         case -228071615:
            return null;
      }
   }

   @Override
   public void fromTag(NbtCompound var1) {
      int var6 = 233325163;
      var6 = ou.i(var6, -509486646);

      while (true) {
         switch (var6) {
            case 1898482989:
               iO.d(
                  Double.longBitsToDouble(Long.parseUnsignedLong("6bpec79uds7l3", 32) ^ 6491318989499539107L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("egakkmr1su0he", 32) ^ -2897339897569410514L),
                  0,
                  (boolean)((int)1028297874L ^ true),
                  Double.longBitsToDouble(Long.parseUnsignedLong("dvv7bp8te0294", 32) ^ -2297702456062113500L)
               );
               NameProtectionBridge.textFilter();
               var6 = ((-854141744) / (16) - (-1356497659))
                     * (722065797)
                     / (15)
                  - (-364722544);
               break;
            case 1898482990:
            default:
               this.c.clear();
               NbtCompound var2 = var1.getCompoundOrEmpty("modules");
               Iterator var3 = var2.getKeys().iterator();
               var6 = -1435422409;
               var6 = ou.b(var6, -1447190743);

               label43:
               while (true) {
                  Module var4;
                  NbtCompound var5;
                  switch (var6) {
                     case -1561741644:
                        return;
                     case -1561741643:
                        ey.m(5, 14, 1, 1000);
                        hP.h(
                           Float.intBitsToFloat(-1082130432),
                           Float.intBitsToFloat(-1090519040),
                           (boolean)((int)-1474043569L ^ true)
                        );
                        return;
                     case -1561741642:
                        String var7 = (String)var3.next();
                        var2.getCompound(var7).ifPresent(var2x -> this.c.put(a(var7), var2x.copy()));
                        var6 = Math.max(-1435422409, -1646097695) - (-590807913)
                           ^ 1866564121;
                        continue;
                     case -1561741641:
                        if (var3.hasNext()) {
                           var6 = 1123122008;
                           var6 = ou.e(var6, -341661684);
                        } else {
                           var6 = Math.max(-668948843, -925493126) / (16)
                              ^ 1600896222;
                        }
                        continue;
                     case -1561741640:
                        var4 = (Module)var3.next();
                        var5 = this.c.get(a(var4.name));
                        if (var5 != null) {
                           var6 = ((1368464770 + 396529597 ^ -779743935) - 875524358)
                                 * (-1114526405)
                              ^ 1108376488;
                        } else {
                           var6 = 613441578;
                           var6 = ou.f(var6, 1497069708);
                        }
                        break;
                     case -1561741639:
                     default:
                        if (var3.hasNext()) {
                           var6 = 841653716;
                           var6 = ou.c(var6, 669182217);
                        } else {
                           var6 = Math.max(
                                 ((-2024517446) - 2123790452) * -1513840463,
                                 -1010223886
                              )
                              - -198938554
                              - -822599322;
                        }
                        continue;
                     case -1561741638:
                        var3 = this.b.getAll().iterator();
                        var6 = -2012320153;
                        var6 = ou.d(var6, 236332155);
                        continue;
                  }

                  while (true) {
                     switch (var6) {
                        case -236358912:
                        default:
                           var4.fromTag(var5);
                           var6 = 613441578;
                           var6 = ou.g(var6, -41152828);
                           break;
                        case -236358911:
                           rp.s(
                              (boolean)((int)-1433518860L ^ true),
                              (boolean)(1),
                              (boolean)((int)-2039149108L ^ true),
                              (boolean)((int)-255228370L ^ true),
                              (boolean)((int)825749004L ^ true),
                              (boolean)((int)349188906L ^ true)
                           );
                           qU.a();
                           var6 = 1167901821;
                           var6 = ou.a(var6, 412261208);
                           break;
                        case -236358910:
                           var6 = -2012320153;
                           var6 = ou.h(var6, -1506250592);
                           continue label43;
                     }
                  }
               }
         }
      }
   }

   @Override
   public Optional<NbtCompound> saved(String var1) {
      int var3 = Math.max(-2072312889, -1666732415) - (-2112567177);

      while (true) {
         switch (var3) {
            case 445834762:
            default:
               NbtCompound var2 = this.c.get(a(var1));
               if (var2 == null) {
                  var3 = -2013226580;
                  var3 = ou.l(var3, -853028344);
               } else {
                  var3 = -894907168;
                  var3 = ou.k(var3, -864319673);
               }

               Optional var10000;
               switch (var3) {
                  case 756028844:
                  default:
                     var10000 = Optional.empty();
                     var3 = -1632657021;
                     var3 = ou.m(var3, -1713022306);
                     break;
                  case 756028845:
                     as.P(
                        (boolean)((int)607139840L ^ true),
                        Long.parseUnsignedLong("3vg1mqjc4t4pr", 32) ^ -4593731907707900732L,
                        Long.parseUnsignedLong("fj7fh90lbhs4l", 32) ^ -459946294665219948L,
                        -1
                     );
                     tS.l();
                     return null;
                  case 756028846:
                     var10000 = Optional.of(var2.copy());
                     var3 = (
                              (-1632657021 + -1319466905 ^ -1019748430)
                                 - (-360033408)
                           )
                           / (16)
                        - (-809880506);
               }

               switch (var3) {
                  case 718341608:
                  default:
                     return var10000;
                  case 718341609:
                     fH.n(
                        2,
                        16,
                        -1,
                        14,
                        0
                     );
                     vE.n(214, 0, 13);
                     return pP.d(-3);
               }
            case 445834763:
               kl.d(
                  Double.longBitsToDouble(Long.parseUnsignedLong("73m2bahp5ephs", 32) ^ -3591537876760304068L), -11887, 4
               );
               iO.a();
               var3 = -1342420469;
               var3 = ou.j(var3, 30310052);
         }
      }
   }

   @Override
   public void remember(Module var1) {
      this.c.put(a(var1.name), var1.toTag());
   }

   private static String a(String var0) {
      return var0.toLowerCase(Locale.ROOT);
   }

}
