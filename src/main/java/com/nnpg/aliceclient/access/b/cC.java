package com.nnpg.aliceclient.access.b;

import java.util.List;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.shape.VoxelShape;

public interface cC {
   String[] a = new String[3];

   boolean loaded(BlockPos var1);

   boolean support(BlockPos var1);

   VoxelShape outline(BlockPos var1);

   default List<Box> outlineBoxes(BlockPos var1) {
      return this.outline(var1).getBoundingBoxes();
   }

   boolean blocksTarget(BlockPos var1, Box var2);

   bJ geometry();

   BlockHitResult raycast(Vec3d var1, Vec3d var2);

   default boolean hopper(BlockPos var1) {
      return (boolean)((int)1384385722L ^ true);
   }

   default boolean allowsSupport(BlockPos var1, BlockPos var2, BlockPos var3) {
      int var4 = Math.max(641683864, 591330893) - (460802827) ^ 1419754043;

      while (true) {
         int var10000;
         switch (var4) {
            case 1582808246:
            default:
               if (var2 != null) {
                  var4 = -836124687;
                  var4 = lt.a(var4, 224916938);
               } else {
                  var4 = Math.max(-1682790216 / (4), -96366052)
                        + (-1213738513)
                     ^ -272705357;
               }
               continue;
            case 1582808247:
               if (var2.equals(var3)) {
                  var4 = -1682790216;
                  var4 = lt.b(var4, 1763178546);
               } else {
                  var4 = (
                        Math.max(
                              (200825254) - 1321805258 + 1635514598, -1159519534
                           )
                           ^ -81438451
                     )
                     + (2026456810);
               }
               continue;
            case 1582808248:
               var10000 = 1;
               var4 = Math.max(1559737181, -153790720) - -2013737082;
               break;
            case 1582808249:
               var10000 = 0;
               var4 = Math.max(1559737181, -153790720) - -2013737082;
               break;
            case 1582808250:
               return py.l(-1);
         }

         switch (var4) {
            case -721493033:
            default:
               return (boolean)var10000;
            case -721493032:
               throw null;
         }
      }
   }

   default boolean allowsPlacementHit(BlockPos var1, Vec3d var2, Vec3d var3) {
      return (boolean)((int)1377282956L ^ true);
   }

   default boolean hasPlacementFace(BlockPos var1, Direction var2, Vec3d var3, double var4) {
      int var6 = 441925861;
      var6 = lt.e(var6, -1053153903);

      while (true) {
         int var10000;
         switch (var6) {
            case -1446965433:
               if (kq.F(
                     this,
                     var1,
                     var2,
                     var3,
                     var4,
                     var4x -> this.allowsPlacementHit(var1.offset(var2), var3, var4x.getPos()),
                     (boolean)(1)
                  )
                  != null) {
                  var6 = 1197699385 ^ -1040943913 ^ 794167973;
               } else {
                  var6 = (223494740) * (-2078451013) ^ -802491375;
               }
               continue;
            case -1446965432:
               if (var2 == null) {
                  var6 = -861588670;
                  var6 = lt.d(var6, -466686341);
               } else {
                  var6 = -1209245358 + -1509627612 ^ -198163151;
               }
               continue;
            case -1446965431:
               vK.d(
                  -9492,
                  Double.longBitsToDouble(Long.parseUnsignedLong(a[1], 32) ^ -3694105329383109322L),
                  Double.longBitsToDouble(Long.parseUnsignedLong(a[0], 32) ^ 6864845768386025448L)
               );
               dq.q(-1, 7, 0);
               return (boolean)(1);
            case -1446965430:
               return (boolean)((int)-1957742168L ^ true);
            case -1446965429:
               var10000 = 1;
               var6 = (
                     1974218018 / (5) / 13
                        ^ -1609307122
                  )
                  - 869922558;
               break;
            case -1446965428:
            default:
               if (var1 != null) {
                  var6 = -999561246;
                  var6 = lt.c(var6, 1349121379);
               } else {
                  var6 = 1203689398 * 872577667 * 296324413
                     + 1074931504;
               }
               continue;
            case -1446965427:
               var10000 = 0;
               var6 = (
                     1974218018 / 5 / 13
                        ^ -1609307122
                  )
                  - (869922558);
         }

         switch (var6) {
            case 1845667816:
            default:
               return (boolean)var10000;
            case 1845667817:
               py.r(
                  (boolean)((int)-1021795283L ^ true),
                  (boolean)(1),
                  Long.parseUnsignedLong(a[2], 32) ^ 4403156477124099490L,
                  12L,
                  2,
                  0
               );
               nA.a();
               return G.a();
         }
      }
   }

   static {
      bl0LLz12sDoRVb1n();
   }

   static String K4f77GZE99Outocp(char[] var0, long var1, int var3) {
      int var4 = -1611245282 ^ var3;

      for (int var5 = 0; var5 < var0.length; var5++) {
         int var7 = var4 ^ (int)var1 ^ ~var5;
         int var8 = var7 ^ var3 - var5 * var0.length;
         var4 = -var8 * var3 | var5;
         var0[var5] = (char)(var0[var5] ^ var4);
         int var6 = var5 & 0xFF;
         var3 = var3 << var6 | var3 >>> -var6;
         var1 ^= var6;
      }

      return new String(var0);
   }

   static void bl0LLz12sDoRVb1n() {
      a[0] = K4f77GZE99Outocp(new char[]{'\uea36', 'ᴄ', 'Ầ', '\udb19', '쓍', 'ѵ', '임', 'ϭ', '麿', '젮', '㜎', '뱝', 'ಶ'}, 66785L, -565675877);
      a[1] = K4f77GZE99Outocp(new char[]{'凶', '⃯', '钉', 'ޱ', '樛', '衘', '昶', '鬱', '쪇', '꒸', '뽹', '瑒', '㕁'}, 21562L, -1268016074);
      a[2] = K4f77GZE99Outocp(new char[]{'ו', '뫸', '傦', '跙', '喋', '쑲', '쏒', '㘦', 'ﴴ', '慻', 'ˬ', '㰂', '團'}, 25967L, 1043950003);
   }
}
