package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.core.module.AttachmentScope;
import com.nnpg.aliceclient.core.module.Module;
import com.nnpg.aliceclient.modules.DelegatingInput;
import com.nnpg.aliceclient.modules.GrimCombatCoordinator;
import net.minecraft.client.input.Input;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.util.PlayerInput;
import net.minecraft.util.math.Vec2f;

public final class ac extends DelegatingInput {
   private final AttachmentScope.Reference<Module> a;
   public final ClientPlayerEntity b;
   public final float c;
   public final float d;
   public final boolean e;
   public boolean f;
   public float g;
   public float h;

   public ac(Input var1, ClientPlayerEntity var2, float var3, float var4, boolean var5, AttachmentScope.Reference<Module> var6) {
      super(var1);
      this.b = var2;
      this.c = var3;
      this.d = var4;
      this.e = var5;
      this.a = var6;
   }

   @Override
   public void onActiveTick() {
      int var3 = 301213386;
      var3 = oP.b(var3, -164512770);

      while (true) {
         switch (var3) {
            case 1857837633:
               rW.a();
               my.d(
                  100,
                  0,
                  -1,
                  0,
                  13,
                  2,
                  4
               );
               var3 = ((654175883 * (1582925417) ^ -502836585) - (984298973))
                     / 15
                  ^ -367933636;
               break;
            case 1857837634:
            default:
               Module var1 = this.a.get();
               if (var1 instanceof rN) {
                  var3 = (
                        Math.max((-1626723608) * 924667379, 784346481)
                           ^ -2101334146
                     )
                     - (-1458830186);
               } else {
                  var3 = 1424407051 * (268149933) ^ 1041250324;
               }

               while (true) {
                  switch (var3) {
                     case 49544569:
                     default:
                        rN var2 = (rN)var1;
                        var2.onMinecartInputTick(this);
                        var3 = 1424407051;
                        var3 = oP.a(var3, -914069927);
                        break;
                     case 49544570:
                        throw null;
                     case 49544571:
                        return;
                  }
               }
         }
      }
   }

   public void a(PlayerInput var1, Vec2f var2) {
      this.setState(var1, var2);
   }

   public static PlayerInput b(PlayerInput var0, Vec2f var1, float var2, float var3) {
      return fX.a(var0, var1, var2, var3);
   }

   public static sU c(ba var0, Item var1, int var2) {
      return var0.e(var1, var2);
   }

   public static void d() {
      GrimCombatCoordinator.pp$2ef9c39d$reserveExternalEpoch();
   }

   public static boolean e(float var0, float var1, float var2, float var3) {
      return GrimCombatCoordinator.sameLook(var0, var1, var2, var3);
   }
}
