package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.bridge.PathManagerFactory;
import com.nnpg.aliceclient.hud.HudDraw;
import net.minecraft.util.math.BlockPos;

public record rT(int minX, int minY, int minZ, int maxX, int maxY, int maxZ) {
   private final int a;
   private final int b;
   private final int c;
   private final int d;
   private final int e;
   private final int f;
public rT(int minX, int minY, int minZ, int maxX, int maxY, int maxZ) {
      this.a = minX;
      this.b = minY;
      this.c = minZ;
      this.d = maxX;
      this.e = maxY;
      this.f = maxZ;
   }

   public boolean a() {
      int var1 = 135845581;
      var1 = vw.r(var1, 752832144);

      while (true) {
         int var10000;
         switch (var1) {
            case -162475929:
               if (this.c > this.f) {
                  var1 = 964675195;
                  var1 = vw.p(var1, 1955105509);
               } else {
                  var1 = (1372747933 - 595529606) * -1184390719 * -1647070871
                     + (-756290371);
               }
               continue;
            case -162475928:
            default:
               if (this.a <= this.d) {
                  var1 = -2023975871;
                  var1 = vw.m(var1, 2049938298);
               } else {
                  var1 = -213370712 + (50894786);
               }
               continue;
            case -162475927:
               return (boolean)(1);
            case -162475926:
               var10000 = 1;
               var1 = -1409933305;
               var1 = vw.q(var1, 807423462);
               break;
            case -162475925:
               if (this.b <= this.e) {
                  var1 = 1846465223;
                  var1 = vw.o(var1, 1522890345);
               } else {
                  var1 = 964675195;
                  var1 = vw.n(var1, 97590752);
               }
               continue;
            case -162475924:
               var10000 = 0;
               var1 = Math.max(
                     Math.max(-1409933305 - 1421028141, 1739261940) + (117942467),
                     1444369075
                  )
                  ^ 1423575856;
         }

         switch (var1) {
            case 979942279:
            default:
               return (boolean)var10000;
            case 979942280:
               sk.l(
                  (boolean)((int)1512612671L ^ true),
                  (boolean)(1),
                  Float.intBitsToFloat(-1090519040),
                  Double.longBitsToDouble(Long.parseUnsignedLong("3mptk4b3f9hkk", 32) ^ 8880733576681014932L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("3c1embn5j4f28", 32) ^ -8505656622889943992L)
               );
               return (boolean)HudDraw.insetJava(0, 1, -8);
         }
      }
   }

   public boolean b(BlockPos var1) {
      int var2 = -2182206 * 1442665109 ^ 2142459075;

      while (true) {
         int var10000;
         switch (var2) {
            case 761239337:
            default:
               if (var1.getX() >= this.a) {
                  var2 = 38186358;
                  var2 = vw.a(var2, -101661119);
               } else {
                  var2 = ((-1309601364) * (1936873325) + 1531020883 + (992900429))
                        * (-1494008025)
                     ^ -578154578;
               }
               continue;
            case 761239338:
               var10000 = 0;
               var2 = 578126223;
               var2 = vw.e(var2, 299867964);
               break;
            case 761239339:
               var10000 = 1;
               var2 = -1177491745 * 1256221577 ^ -1449612871;
               break;
            case 761239340:
               return PathManagerFactory.hasGoalNavigator();
            case 761239341:
               if (var1.getY() >= this.b) {
                  var2 = -594989974
                     - (1423546564)
                     + -1704991938
                     - -189800525;
               } else {
                  var2 = -1309601364;
                  var2 = vw.c(var2, -1248956487);
               }
               continue;
            case 761239342:
               if (var1.getX() <= this.d) {
                  var2 = 1246084058;
                  var2 = vw.b(var2, 984114545);
               } else {
                  var2 = (
                           (-1309601364) * (1936873325)
                              + (1531020883)
                              + 992900429
                        )
                        * -1494008025
                     ^ -578154578;
               }
               continue;
            case 761239343:
               if (var1.getZ() <= this.f) {
                  var2 = (339694652) / (12) - 1814308543 - (1747727301);
               } else {
                  var2 = ((-1309601364) * (1936873325) + (1531020883) + 992900429)
                        * (-1494008025)
                     ^ -578154578;
               }
               continue;
            case 761239344:
               if (var1.getZ() >= this.c) {
                  var2 = Math.max(
                        ((1287949982) - 162541293) / 9, -1327300355
                     )
                     + 636193934;
               } else {
                  var2 = -1309601364;
                  var2 = vw.d(var2, -1363760141);
               }
               continue;
            case 761239345:
               if (var1.getY() <= this.e) {
                  var2 = ((-1477300911) - 1720099148)
                        * -525907851
                        * -556942735
                     + -1194236169;
               } else {
                  var2 = ((-1309601364) * (1936873325) + 1531020883 + 992900429)
                        * -1494008025
                     ^ -578154578;
               }
               continue;
         }

         switch (var2) {
            case -1812829203:
               throw null;
            case -1812829202:
            default:
               return (boolean)var10000;
         }
      }
   }

   public boolean c(rT var1) {
      int var2 = 331902888;
      var2 = vw.l(var2, 187032972);

      int var10000;
      label45:
      while (true) {
         switch (var2) {
            case 2145889407:
               if (this.e >= var1.b) {
                  var2 = Math.max(-416394114, 720338400) + 1425551012;
               } else {
                  var2 = -609702252;
                  var2 = vw.h(var2, 1333225581);
               }
               break;
            case 2145889408:
            default:
               if (this.a <= var1.d) {
                  var2 = (
                        (1474922313) + 907939238 - (1015662098) + 243503327
                           ^ 159029342
                     )
                     - (-376169636);
               } else {
                  var2 = -609702252;
                  var2 = vw.f(var2, -1352665882);
               }
               break;
            case 2145889409:
               var10000 = 0;
               var2 = -799715384;
               var2 = vw.k(var2, 1597623460);
               break label45;
            case 2145889411:
               var10000 = 1;
               var2 = (1166594988 * -525868071 ^ -1433597445)
                     - (-2071335356)
                  ^ -1315116785;
               break label45;
            case 2145889412:
               if (this.c <= var1.f) {
                  var2 = 2070495142;
                  var2 = vw.j(var2, 1524812637);
               } else {
                  var2 = -609702252;
                  var2 = vw.i(var2, -1251042128);
               }
               break;
            case 2145889413:
               if (this.b <= var1.e) {
                  var2 = 789803610;
                  var2 = vw.g(var2, 1716790565);
               } else {
                  var2 = Math.max(-609702252, 974589972)
                        * 717270753
                        / (8)
                        / (6)
                     + 2139528697;
               }
               break;
            case 2145889414:
               if (this.d >= var1.a) {
                  var2 = -421249139 - (347903328) ^ -1379924312;
               } else {
                  var2 = Math.max(-609702252, 974589972)
                        * 717270753
                        / 8
                        / (6)
                     + (2139528697);
               }
               break;
            case 2145889415:
               br.p(-1, -1);
            case 2145889410:
               if (this.f >= var1.c) {
                  var2 = 2052793636 * (-596353577) * -56025237 - 1806606300
                     ^ -236111685;
               } else {
                  var2 = Math.max(-609702252, 974589972)
                        * 717270753
                        / (8)
                        / (6)
                     + (2139528697);
               }
         }
      }

      switch (var2) {
         case 1601758204:
         default:
            return (boolean)var10000;
         case 1601758205:
            com.nnpg.aliceclient.access.b.c.f(
               Double.longBitsToDouble(Long.parseUnsignedLong("9dd58odqt4qs4", 32) ^ 2978190811047553924L),
               Double.longBitsToDouble(Long.parseUnsignedLong("954upv8vgkm5m", 32) ^ 5946961501788723382L),
               Double.longBitsToDouble(Long.parseUnsignedLong("3hci11v8hlibt", 32) ^ 527555642544277885L),
               Double.longBitsToDouble(Long.parseUnsignedLong("eoh82fpnb6qf6", 32) ^ 6027226418351663590L),
               Double.longBitsToDouble(Long.parseUnsignedLong("c7intap56f43s", 32) ^ -8939929663226539908L),
               Double.longBitsToDouble(Long.parseUnsignedLong("65e0nm9o4v2m8", 32) ^ -2501723537848431928L),
               Double.longBitsToDouble(Long.parseUnsignedLong("f9vjd5gcfjbbr", 32) ^ -5404762466633011845L)
            );
            kl.c(Double.longBitsToDouble(Long.parseUnsignedLong("8ebei96u0unpq", 32) ^ 5130112664681275194L), 1000);
            return (boolean)(0);
      }
   }

   public int d() {
      return this.a;
   }

   public int e() {
      return this.b;
   }

   public int f() {
      return this.c;
   }

   public int g() {
      return this.d;
   }

   public int h() {
      return this.e;
   }

   public int i() {
      return this.f;
   }

}
