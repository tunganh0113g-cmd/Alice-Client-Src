package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.core.config.ConfigSystem;
import com.nnpg.aliceclient.core.friend.Friend;
import com.nnpg.aliceclient.core.friend.Friends;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Objects;
import java.util.Optional;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.nbt.NbtElement;
import net.minecraft.nbt.NbtList;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class le implements ConfigSystem {
   public static final int a = 1;
   public static final String b;
   public static final String c;
   private static final Logger d = LoggerFactory.getLogger("ALICE Client/Friends");
   private final Friends e;
public le(Friends var1) {
      this.e = Objects.requireNonNull(var1, "friends");
   }

   @Override
   public String name() {
      return "friends";
   }

   @Override
   public NbtCompound toTag() {
      int var5 = -835217241;
      var5 = vf.c(var5, -460453999);
      switch (var5) {
         case -1830387:
            return null;
         case -1830386:
         default:
            NbtCompound var1 = new NbtCompound();
            var1.putInt("schemaVersion", 1);
            NbtList var2 = new NbtList();
            Iterator var3 = this.e.getAll().iterator();
            var5 = -363824432 - 2063258441 + (-2121437635);

            label22:
            while (true) {
               switch (var5) {
                  case -253553214:
                     qN.g(
                        4,
                        255,
                        Double.longBitsToDouble(Long.parseUnsignedLong("1pb9on1dnaoc9", 32) ^ 6698040910266327433L),
                        Double.longBitsToDouble(Long.parseUnsignedLong("dulv6kpqm4e94", 32) ^ -6964844696096851676L),
                        Double.longBitsToDouble(Long.parseUnsignedLong("cbbg7deuqn0u7", 32) ^ -410382356719107129L),
                        Double.longBitsToDouble(Long.parseUnsignedLong("ettvjotfabg8", 32) ^ 538109366808948232L),
                        Double.longBitsToDouble(Long.parseUnsignedLong("30297acull397", 32) ^ 1150994418234985767L),
                        Double.longBitsToDouble(Long.parseUnsignedLong("co341ngs2qc1k", 32) ^ -8355160563282792396L),
                        Double.longBitsToDouble(Long.parseUnsignedLong("93iclnoqk13al", 32) ^ -3346009878966530731L),
                        Double.longBitsToDouble(Long.parseUnsignedLong("d378dibr0le6l", 32) ^ -3342500423594755883L),
                        Double.longBitsToDouble(Long.parseUnsignedLong("d3bs5l7ushcn9", 32) ^ -7959120951293463831L),
                        Double.longBitsToDouble(Long.parseUnsignedLong("3db5trnjs2gpu", 32) ^ 8541285454081770302L),
                        Double.longBitsToDouble(Long.parseUnsignedLong("3htt6p84hnsce", 32) ^ 8716618990465315214L),
                        Double.longBitsToDouble(Long.parseUnsignedLong("15htma8o6812j", 32) ^ 3258273319541277779L),
                        Double.longBitsToDouble(Long.parseUnsignedLong("2glog4oqpsl9m", 32) ^ 2906809840785315126L)
                     );
                     ci.c(
                        Double.longBitsToDouble(Long.parseUnsignedLong("1r5if07lok0q", 32) ^ -4675666084393889766L),
                        Double.longBitsToDouble(Long.parseUnsignedLong("8e7gdk611rt4n", 32) ^ 4102231297904997527L),
                        Double.longBitsToDouble(Long.parseUnsignedLong("ad5bu40a6t06j", 32) ^ 1830007499842814163L),
                        Float.intBitsToFloat(1065353216),
                        Float.intBitsToFloat(1065353216),
                        Double.longBitsToDouble(Long.parseUnsignedLong("2pqbqc3ofuipo", 32) ^ 1376265717917109048L)
                     );
                     break label22;
                  case -253553213:
                     Friend var4 = (Friend)var3.next();
                     var2.add(var4.toTag());
                     var5 = -363824432;
                     var5 = vf.b(var5, -14664277);
                     break;
                  case -253553212:
                  default:
                     if (var3.hasNext()) {
                        var5 = 144735793;
                        var5 = vf.a(var5, 514146005);
                     } else {
                        var5 = (1101512233) * -804043119 + 1976969868;
                     }
                     break;
                  case -253553211:
                     break label22;
               }
            }

            var1.put("friends", var2);
            return var1;
      }
   }

   @Override
   public void fromTag(NbtCompound var1) {
      int var9 = -1044937116 - -618539687;
      int var2;

      var9 = switch (var9) {
         default -> {
            var2 = var1.getInt("schemaVersion", 1);
            if (var2 > 1) {
               yield -1917491882 + (-1113140417);
            } else {
               var9 = 1289674928;
               yield vf.e(var9, 1926819017);
            }
         }
         case -426397428 -> throw null;
      };

      while (true) {
         switch (var9) {
            case 1264334995:
               eT.G(
                  0,
                  10,
                  -1,
                  100,
                  0,
                  100,
                  8,
                  -1,
                  2,
                  2
               );
            case 1264334997:
            default:
               d.warn("friends.nbt has schema {}, newer than {}; loading the entries that can be read", var2, 1);
               var9 = 1289674928;
               var9 = vf.f(var9, -1100948520);
               break;
            case 1264334996:
               ArrayList var3 = new ArrayList();
               int var4 = 0;
               Iterator var5 = var1.getListOrEmpty("friends").iterator();
               var9 = 1975093948;
               var9 = vf.g(var9, 648570846);

               label77:
               while (true) {
                  Optional var7;
                  label72:
                  switch (var9) {
                     case -762984674:
                     default:
                        if (var5.hasNext()) {
                           var9 = (1268726676)
                                 / (4)
                                 * (1971404671)
                                 / 5
                                 * 245952831
                              + -62389173;
                        } else {
                           var9 = -1923313493;
                           var9 = vf.h(var9, -234482465);
                        }
                        continue;
                     case -762984673:
                        kF.o(0, 10);
                        rO.e(
                           (boolean)(0),
                           Double.longBitsToDouble(Long.parseUnsignedLong("7r917jiqcb25p", 32) ^ 4447348186029590713L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("flbu1apcu6h3s", 32) ^ -4994560885111176068L),
                           2
                        );
                        var9 = (335466007 + 432860252 + -1023100862) * 714413921
                           - 673762633;
                        continue;
                     case -762984672:
                        NbtElement var6 = (NbtElement)var5.next();
                        if (var6 instanceof NbtCompound) {
                           var9 = -1779736942;
                           var9 = vf.j(var9, -1533153795);
                        } else {
                           var9 = 675500078;
                           var9 = vf.i(var9, -1429970114);
                        }

                        Optional var10000;
                        switch (var9) {
                           case 894996067:
                              ny.q(
                                 Double.longBitsToDouble(Long.parseUnsignedLong("4a0li5gm0ag49", 32) ^ -364032717076742007L),
                                 0.0,
                                 Double.longBitsToDouble(Long.parseUnsignedLong("9m0nfdgspbmi8", 32) ^ -2655171682186700216L),
                                 Double.longBitsToDouble(Long.parseUnsignedLong("1oegtg1e2susi", 32) ^ -6644465863092175982L)
                              );
                           case 894996066:
                              var10000 = Optional.empty();
                              var9 = -426837569;
                              var9 = vf.l(var9, -1501502267);
                              break;
                           case 894996068:
                           default:
                              NbtCompound var8 = (NbtCompound)var6;
                              var10000 = Friend.fromTag(var8);
                              var9 = -426837569;
                              var9 = vf.k(var9, 1161467184);
                        }

                        switch (var9) {
                           case -2077377750:
                              throw null;
                           case -2077377749:
                           default:
                              var7 = var10000;
                              if (var7.isPresent()) {
                                 var9 = 220201930;
                                 var9 = vf.n(var9, 151262777);
                              } else {
                                 var9 = -805529416;
                                 var9 = vf.m(var9, -2113173709);
                              }
                              break label72;
                        }
                     case -762984671:
                        int var11 = this.e.replaceAll(var3);
                        var4 += var11;
                        if (var4 > 0) {
                           var9 = -1652518541;
                           var9 = vf.p(var9, 205079919);
                        } else {
                           var9 = Math.max(1423538951, 1848760600) + 1913663121 + (-1514119402);
                        }

                        while (true) {
                           switch (var9) {
                              case -2046662977:
                                 return;
                              case -2046662976:
                                 nk.s(
                                    Double.longBitsToDouble(Long.parseUnsignedLong("6smj78jvnovr8", 32) ^ 5884629409154760552L),
                                    Double.longBitsToDouble(Long.parseUnsignedLong("90fpto67pt83g", 32) ^ -8052649707167637392L),
                                    Double.longBitsToDouble(Long.parseUnsignedLong("29d127r5vlcb", 32) ^ 4698838884750972299L)
                                 );
                                 var9 = 696662331;
                                 var9 = vf.d(var9, 82848220);
                                 break;
                              case -2046662975:
                              default:
                                 d.warn("Skipped {} friend entries that were invalid or repeated an earlier friend", var4);
                                 var9 = 1423538951;
                                 var9 = vf.q(var9, 539683593);
                           }
                        }
                  }

                  while (true) {
                     switch (var9) {
                        case -1545807941:
                           return;
                        case -1545807940:
                           var9 = 1975093948 * -1867310707 - -241737929 - (-2111636412)
                              ^ -1846366961;
                           continue label77;
                        case -1545807939:
                        default:
                           var3.add((Friend)var7.get());
                           var9 = (-583970963 - -1858121446)
                                 * 266624429
                              ^ 956682923;
                           break;
                        case -1545807938:
                           var4++;
                           var9 = -1395179991;
                           var9 = vf.o(var9, -2147078214);
                     }
                  }
               }
         }
      }
   }

   static {
      String[] var10000 = new String[2];
      _u("۠ڌֵֿڀބԿ߶ՠޱ٨ٟՇҠڞٔӗ٩ٵڥګ\u05cb", var10000, 0, 2, 1836200990);
      _s = var10000;
      b = _s[0];
      c = _s[1];
}

}
