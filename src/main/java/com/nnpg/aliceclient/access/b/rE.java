package com.nnpg.aliceclient.access.b;

import java.util.List;
import java.util.function.BooleanSupplier;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;

public final class rE {
   private final fF a = new fF();

   public boolean a(BlockPos var1, Vec3d var2) {
      return this.a.b(var1, var2);
   }

   public boolean b(BlockPos var1) {
      return this.a.p(var1);
   }

   public int c() {
      return this.a.n();
   }

   public Float d(Vec3d var1, Box var2, Vec3d var3, int var4, float var5, double var6, double var8) {
      return this.a.d(var1, var2, var3, var4, var5, var6, var8);
   }

   public eg e(Vec3d var1, Box var2, Vec3d var3, int var4, float var5, double var6, double var8) {
      int var11 = 2099516326;
      var11 = cI.b(var11, -1249569934);
      switch (var11) {
         case 930032128:
            break;
         case 930032129:
         default:
            label27: {
               mA var10 = this.a.e(var1, var2, var3, var4, var5, var6, var8);
               if (var10 == null) {
                  var11 = -1564390706;
                  var11 = cI.a(var11, 659362099);
               } else {
                  var11 = -547996267 - (-1171234619);
               }

               eg var10000;
               switch (var11) {
                  case 623238351:
                     break label27;
                  case 623238352:
                     var10000 = new eg(var10.a(), var10.b(), var10.c(), var10.d(), var10.e(), var10.f());
                     var11 = Math.max(1322866652 - (806035443), 1909959009)
                        + 2026247994;
                     break;
                  case 623238353:
                  default:
                     var10000 = null;
                     var11 = Math.max((1322866652) - 806035443, 1909959009)
                        + 2026247994;
               }

               switch (var11) {
                  case -358760294:
                     throw null;
                  case -358760293:
                  default:
                     return var10000;
               }
            }
      }

      kM.k();
      return null;
   }

   public boolean f(eg var1) {
      return this.a.f(var1.a());
   }

   public boolean g(eg var1) {
      return this.a.l(var1.a());
   }

   public List<BlockPos> h(eg var1, List<BlockPos> var2, int var3, BooleanSupplier var4) {
      return this.a.g(var1.a(), var2, var3, var4);
   }
}
