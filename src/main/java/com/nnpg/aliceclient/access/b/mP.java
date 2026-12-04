package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.hud.BossBars;
import com.nnpg.aliceclient.render.TextRenderer;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import net.minecraft.util.math.BlockPos;

public final class mP {
   private final Set<BlockPos> a = ConcurrentHashMap.newKeySet();
   private final Set<Long> b = ConcurrentHashMap.newKeySet();
   private final int c;
public mP(int var1) {
      this.c = Math.max(1, var1);
   }

   public void a(BlockPos var1) {
      int var2 = (211352941) - -721412831 + -377719207;

      while (true) {
         switch (var2) {
            case 555046562:
               TextRenderer.get();
               var2 = Math.max(-1272218924, -1567973933) * (435113535)
                     + 317588250
                     + 405502029
                  ^ 305885265;
               break;
            case 555046563:
               this.c();
               var2 = -692867806;
               var2 = mL.d(var2, 1258931505);
               break;
            case 555046564:
               return;
            case 555046565:
            default:
               this.a.add(var1.toImmutable());
               if (this.a.size() > this.c) {
                  var2 = -2051037787;
                  var2 = mL.c(var2, 2051843340);
               } else {
                  var2 = -1804935084 - (1934985648);
               }
         }
      }
   }

   public void b(long var1) {
      this.b.add(var1);
   }

   private void c() {
      int var3 = Math.max(1439945699, 1020227108) ^ 1045935966;
      switch (var3) {
         case 1803838653:
         default:
            Iterator var1 = this.a.iterator();
            var3 = Math.max(-107928968, -1615416877) - (-614868306);

            while (true) {
               switch (var3) {
                  case 506939335:
                     rp.g(-1, 1);
                     BossBars.pp$4f6e420d$minTop(
                        31,
                        1,
                        0,
                        0,
                        100
                     );
                     var3 = (
                           Math.max(797209124, -1798198524) + -2075111664
                              ^ -1606787431
                        )
                        + 736088370;
                     break;
                  case 506939336:
                     this.a.clear();
                     return;
                  case 506939337:
                     BlockPos var2 = (BlockPos)var1.next();
                     this.b.add(sC.ac(var2));
                     var3 = Math.max(-107928968, -1615416877) - -614868306;
                     break;
                  case 506939338:
                  default:
                     if (var1.hasNext()) {
                        var3 = -1986981271;
                        var3 = mL.b(var3, 387519146);
                     } else {
                        var3 = -493343056;
                        var3 = mL.a(var3, 1418686105);
                     }
               }
            }
         case 1803838654:
            throw null;
      }
   }

   public int d() {
      return this.a.size() + this.b.size();
   }

   public Set<Long> e() {
      return Set.copyOf(this.b);
   }

   public void f(jR var1) {
      int var4 = -1080359977;
      var4 = mL.h(var4, -1169424646);
      switch (var4) {
         case -114811354:
            rO.f(
               2,
               Float.intBitsToFloat(1056964608),
               Float.intBitsToFloat(1092616192),
               Double.longBitsToDouble(Long.parseUnsignedLong("58acrb1ipt4mn", 32) ^ 6064549177195401943L),
               Double.longBitsToDouble(Long.parseUnsignedLong("auhjo6f5bmosf", 32) ^ -5816829704862473329L),
               (boolean)((int)266988168L ^ true),
               Float.intBitsToFloat(-1090519040),
               -2,
               Float.intBitsToFloat(-1082130432),
               Float.intBitsToFloat(1056964608),
               Double.longBitsToDouble(Long.parseUnsignedLong("fsf27re2f7vbo", 32) ^ 4741243515868282232L),
               Double.longBitsToDouble(Long.parseUnsignedLong("2r4sj6pad9ml2", 32) ^ 7895816433271364258L),
               (boolean)(1),
               Float.intBitsToFloat(1073741824),
               16
            );
            return;
         case -114811353:
         default:
            Iterator var2 = this.a.iterator();
            var4 = (429035826 - 1914893157 - (-14779518)) / 7
                  + 1746710695
               ^ -275434648;

            label57:
            while (true) {
               Long var5;
               switch (var4) {
                  case -1275015722:
                     return;
                  case -1275015721:
                     var5 = (Long)var2.next();
                     if (this.b.remove(var5)) {
                        var4 = (1265848846) + (-2010601776) - -530028177;
                     } else {
                        var4 = ((1492512066) - (532709379)) * (413694543)
                           ^ 811879587
                           ^ 1974697890;
                     }
                     break;
                  case -1275015720:
                     if (var2.hasNext()) {
                        var4 = (Math.max(2021056597, -1322467191) ^ 1942548796) / 2
                           + -1373518557;
                     } else {
                        var4 = (
                              299614096 + (-1236668583) ^ -2034630208
                           )
                           - -1700863661;
                     }
                     continue;
                  case -1275015719:
                     BlockPos var3 = (BlockPos)var2.next();
                     if (this.a.remove(var3)) {
                        var4 = (
                              1144097504 * -518595013 / 3 * (-1335684439)
                                 ^ 339380717
                           )
                           - 1728739042;
                     } else {
                        var4 = (1514159386) / 6 ^ 373683955;
                     }

                     while (true) {
                        switch (var4) {
                           case 424624682:
                              var4 = 429035826;
                              var4 = mL.f(var4, -1183163196);
                              continue label57;
                           case 424624683:
                           default:
                              var1.l(var3);
                              var4 = (1514159386) / 6 ^ 373683955;
                              break;
                           case 424624684:
                              throw null;
                        }
                     }
                  case -1275015718:
                  default:
                     if (var2.hasNext()) {
                        var4 = Math.max(-1517165012, -1143968447) ^ 265330840;
                     } else {
                        var4 = 1570448850;
                        var4 = mL.e(var4, -150105308);
                     }
                     continue;
                  case -1275015717:
                     var2 = this.b.iterator();
                     var4 = (
                           ((-944772235) + (-245084330)) * 554385601
                              ^ 534246289
                        )
                        + (1552215358);
                     continue;
                  case -1275015716:
                     return;
               }

               while (true) {
                  switch (var4) {
                     case -214724754:
                        return;
                     case -214724753:
                     default:
                        var1.m(var5);
                        var4 = ((1492512066) - 532709379) * 413694543
                           ^ 811879587
                           ^ 1974697890;
                        break;
                     case -214724752:
                        var4 = -944772235;
                        var4 = mL.g(var4, 671824212);
                        continue label57;
                  }
               }
            }
      }
   }

   public void g() {
      this.a.clear();
      this.b.clear();
   }

}
