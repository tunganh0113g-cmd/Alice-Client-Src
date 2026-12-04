package com.nnpg.aliceclient.access.b;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.util.math.MathHelper;

public final class hu {
   private static final MinecraftClient a = MinecraftClient.getInstance();
   private static boolean b;
   private static float c;
   private static float d;
   private static ClientPlayerEntity e;
   private static float f;
   private static float g;
private hu() {
   }

   public static void a(float var0, float var1) {
      b = (boolean)(1);
      c = var0;
      d = var1;
      dt.s(var0, var1);
   }

   public static boolean b() {
      return b;
   }

   public static float c() {
      return c;
   }

   public static float d() {
      return d;
   }

   public static void e() {
      int var1 = -2112064350;
      var1 = fc.h(var1, 1208044245);

      while (true) {
         ClientPlayerEntity var0;
         switch (var1) {
            case 483508967:
               var0 = a.player;
               if (var0 != null) {
                  var1 = 1650899505;
                  var1 = fc.e(var1, 365629915);
               } else {
                  var1 = ((205590761) * -1421885879 - (-2127494862)) / 6
                     ^ 1730097605;
               }
               break;
            case 483508968:
               return;
            case 483508969:
               throw null;
            case 483508970:
            default:
if (!b) {
                  var1 = 2078858514;
                  var1 = fc.d(var1, -1672876116);
               } else {
                  var1 = (956851590 + 35547705 - -1973482513 ^ -178588450)
                     - (684422183);
               }
               continue;
         }

         while (true) {
            switch (var1) {
               case 1686056474:
                  b = (boolean)(0);
                  return;
               case 1686056475:
               default:
                  if (var0.hasVehicle()) {
                     var1 = 205590761;
                     var1 = fc.g(var1, -538773540);
                  } else {
                     var1 = 1092268195;
                     var1 = fc.f(var1, -717355489);
                  }
                  break;
               case 1686056476:
                  throw null;
               case 1686056477:
                  f = var0.getYaw();
                  g = var0.getPitce = var0;
                  var0.setYaw(i(c, f));
                  var0.setPitch(d);
                  return;
            }
         }
      }
   }

   public static void f() {
      int var0 = 1275765332;
      var0 = fc.c(var0, -1175937226);

      while (true) {
         switch (var0) {
            case 1489765800:
            default:
               if (e == null) {
                  var0 = -1429112063;
                  var0 = fc.b(var0, -874354155);
               } else {
                  var0 = 749297494;
                  var0 = fc.a(var0, -1351798262);
               }
               break;
            case 1489765801:
b = (boolean)(0);
               return;
            case 1489765802:
               return;
            case 1489765803:
               return;
         }
      }
   }

   public static void g() {
      b = (boolean)(0);
}

private static float i(float var0, float var1) {
      return var1 + MathHelper.wrapDegrees(var0 - var1);
   }

}
