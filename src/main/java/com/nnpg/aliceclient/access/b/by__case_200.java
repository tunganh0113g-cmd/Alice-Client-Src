package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.bridge.builtin.ZoomBridge;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.function.Function;
import java.util.function.Predicate;
import net.minecraft.client.MinecraftClient;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;

public final class by {
   private final BlockPos a;
   private final BlockPos b;
   private final double c;
   private final double d;
   private final boolean e;
   private final Vec3d f;
   private final List<bE> g = new ArrayList<>();
   private int h;
public by(BlockPos var1, BlockPos var2, double var3, boolean var5, Vec3d var6, double var7) {
      this.a = var1.toImmutable();
      this.b = var2 == null ? null : var2.toImmutable();
      this.c = var3;
      this.e = var5;
      this.f = var6;
      this.d = var7;
   }

   public BlockPos a() {
      return this.a;
   }

   public boolean b() {
      int var1 = Math.max(810132632, 1152228905) - (482578585);

      while (true) {
         int var10000;
         switch (var1) {
            case 669650320:
            default:
               if (this.h >= 169) {
                  var1 = -1551232710 - -1395931949 ^ -783007242;
               } else {
                  var1 = -825607708;
                  var1 = vD.a(var1, -2008375732);
               }
               continue;
            case 669650321:
               var10000 = 1;
               var1 = -1688914932 + (1698262926) - -1679337738 + 557124758;
               break;
            case 669650322:
               var10000 = 0;
               var1 = -1688914932;
               var1 = vD.b(var1, 882772815);
               break;
            case 669650323:
               throw null;
         }

         switch (var1) {
            case -2049156806:
            default:
               return (boolean)var10000;
            case -2049156805:
               vl.f(
                  Float.intBitsToFloat(1065353216),
                  Float.intBitsToFloat(-1082130432),
                  Float.intBitsToFloat(-1082130432),
                  Float.intBitsToFloat(-1063256064)
               );
               return (boolean)bp.f(Double.longBitsToDouble(Long.parseUnsignedLong("1b4qil16h80fa", 32) ^ 1554677179174093290L), -1);
         }
      }
   }

   public void c(MinecraftClient var1, Predicate<BlockPos> var2, Predicate<bE> var3, long var4) {
      this.d(new lp(var1), var2, var3, var1x -> R.af(var1.world, var1x), var4);
   }

   public void d(cC var1, Predicate<BlockPos> var2, Predicate<bE> var3, Function<dL, BlockPos> var4, long var5) {
      int var9 = 704421525 / (3) - -238660079 ^ -746502445;

      label57:
      while (true) {
         switch (var9) {
            case -809906270:
               return;
            case -809906269:
               BlockPos var10001 = this.a;
               BlockPos var10002 = this.b;
               double var10003 = this.c;
               boolean var10005 = this.e;
               Vec3d var10006 = this.f;
               Double var10008 = this.d;
               int var10009 = this.h;
               this.h += 1;
               Iterator var7 = kq.k(var1, var10001, var10002, var10003, var2, var10005, var10006, var4, var10008, var10009, 1)
                  .iterator();
               var9 = 722710280 ^ 106883368 ^ -969311312;

               label54:
               while (true) {
                  bE var8;
                  switch (var9) {
                     case -344703602:
                        var8 = (bE)var7.next();
                        if (var3.test(var8)) {
                           var9 = -1718935862;
                           var9 = vD.f(var9, 838450313);
                        } else {
                           var9 = -1582529909;
                           var9 = vD.e(var9, -1013492484);
                        }
                        break;
                     case -344703601:
                        return;
                     case -344703600:
                     default:
                        if (var7.hasNext()) {
                           var9 = 1933865435
                              - 1570842490
                              - (-2000840174)
                              - (-1586400575);
                        } else {
                           var9 = Math.max(1545735473, 1534906441) + (-1890439070);
                        }
                        continue;
                     case -344703599:
                        ey.h(0, 64);
                        kF.k(0, 256, 2);
                        var9 = -426850094;
                        var9 = vD.c(var9, 1195625721);
                        continue;
                     case -344703598:
                        if (System.nanoTime() < var5) {
                           var9 = 704421525 / (3) - -238660079
                              ^ -746502445;
                           continue label57;
                        }

                        var9 = 914899940;
                        var9 = vD.j(var9, 965705411);
                        continue;
                     case -344703597:
                        if (!this.b()) {
                           var9 = -1734508187;
                           var9 = vD.i(var9, -1087019966);
                        } else {
                           var9 = 914899940;
                           var9 = vD.h(var9, -1595564788);
                        }
                        continue;
                  }

                  while (true) {
                     switch (var9) {
                        case 1944123638:
                        default:
                           this.g.add(var8);
                           var9 = ((-1582529909) - (-1811314615))
                                 * (1063015841)
                                 / 13
                              ^ -1903659208;
                           break;
                        case 1944123639:
                           var9 = 722710280;
                           var9 = vD.g(var9, 1732569099);
                           continue label54;
                        case 1944123640:
                           iC.e(100, 1);
                           var9 = -1506889748;
                           var9 = vD.d(var9, -1841132774);
                     }
                  }
               }
            case -809906268:
               return;
            case -809906267:
            default:
               if (this.b()) {
                  var9 = Math.max((-1647198986) * -1746030539, 976449121) / 13
                     + (-885017740);
               } else {
                  var9 = Math.max(-764883733, -527252792)
                        / 2
                        * -902375665
                     ^ -409567361;
               }
         }
      }
   }

   public List<bE> e() {
      int var1 = -257933933;
      var1 = vD.t(var1, 683514237);

      while (true) {
         switch (var1) {
            case -1637558981:
               this.g.sort(Comparator.comparingDouble(var1x -> var1x.b().squaredDistanceTo(this.f)));
               return List.copyOf(this.g);
            case -1637558980:
               return bp.k(
                  Double.longBitsToDouble(Long.parseUnsignedLong("9l6rd744i5l6f", 32) ^ -2684306761155685169L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("7cvqc9j715sqm", 32) ^ 5300539179196937046L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("5qoqb715q661t", 32) ^ 6729304973380884541L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("ee8b9uja6psgd", 32) ^ 2812895942526431757L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("f37e6ugrtifsl", 32) ^ 5651391859631144853L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("ahncjv5blnahu", 32) ^ -1667013587935450562L)
               );
            case -1637558979:
               throw new IllegalStateException("Approach search is unfinished");
            case -1637558978:
         }

         if (!this.b()) {
            var1 = (Math.max(-1591351826, 591312558) ^ -1013416538 ^ -953067448)
               - 2079215978
               + (-222588057);
         } else {
            var1 = (-141936718 * (722508303) ^ -710645919) + -867785428;
         }
      }
   }

   public void f(BlockPos var1) {
      int var3 = (383378869) / 10 / (14) + 1478907007;

      while (true) {
         switch (var3) {
            case 1481645425:
               Boolean var2 = tM.f(var1.getX(), var1.getY(), var1.getZ(), this.a.getX(), this.a.getZ(), this.d, this.c);
               if (var2 != null) {
                  var3 = -2126793921;
                  var3 = vD.n(var3, 1142718933);
               } else {
                  var3 = -1667353111;
                  var3 = vD.m(var3, -1877803298);
               }

               while (true) {
                  switch (var3) {
                     case 913696918:
                        return;
                     case 913696919:
                        return;
                     case 913696920:
                     default:
                        if (!var2) {
                           var3 = 1729717095;
                           var3 = vD.o(var3, 305097039);
                        } else {
                           var3 = (
                                 (1579911990) / (10) + (2129980661)
                                    ^ -1978362793
                              )
                              + 875212378;
                        }
                        break;
                     case 913696921:
                        if (Math.abs(var1.getY() - this.d) > this.c + Double.longBitsToDouble(Long.parseUnsignedLong("3hj6an9ugmhmu", 32) ^ 8702303282297259742L)) {
                           var3 = Math.max(-1589805757 - -484875264, -27181857)
                              + (940878776);
                        } else {
                           var3 = 1579911990;
                           var3 = vD.s(var3, -897692194);
                        }
                        break;
                     case 913696922:
                        if (Math.abs((long)var1.getZ() - this.a.getZ()) <= (Long.parseUnsignedLong("e56hd3nenam3a", 32) ^ -2118331068431640478L)) {
                           var3 = 1952239779;
                           var3 = vD.r(var3, 624449559);
                        } else {
                           var3 = -1589805757;
                           var3 = vD.q(var3, 1099890109);
                        }
                        break;
                     case 913696923:
                        if (Math.abs((long)var1.getX() - this.a.getX()) <= (Long.parseUnsignedLong("8b3qp5b8b758u", 32) ^ -8822735104570583786L)) {
                           var3 = Math.max(-2015367769 - (-566284286), -1079597746)
                              + 1993294668;
                        } else {
                           var3 = -1589805757;
                           var3 = vD.p(var3, -366431016);
                        }
                        break;
                     case 913696924:
                        ZoomBridge.fov(Float.intBitsToFloat(1095761920));
                        dP.d(31);
                        return;
                     case 913696925:
                        this.h = 0;
                        this.g.clear();
                        return;
                  }
               }
            case 1481645426:
               throw null;
            case 1481645427:
            default:
               if (var1 == null) {
                  var3 = 925048541;
                  var3 = vD.l(var3, -432749895);
               } else {
                  var3 = -2059685846;
                  var3 = vD.k(var3, -1890930293);
               }
               break;
            case 1481645428:
               return;
         }
      }
   }

}
