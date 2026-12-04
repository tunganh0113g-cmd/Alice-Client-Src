package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.core.module.AttachmentScope;
import com.nnpg.aliceclient.core.module.Module;
import com.nnpg.aliceclient.modules.DelegatingInput;
import com.nnpg.aliceclient.modules.GrimCombatCoordinator;
import net.minecraft.client.input.Input;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.util.PlayerInput;
import net.minecraft.util.math.Vec2f;

public final class mn extends DelegatingInput {
   public final ClientPlayerEntity a;
   public final float b;
   public final float c;
   public final boolean d;
   public boolean e;
   public float f;
   public float g;
   private final AttachmentScope.Reference<Module> h;

   public mn(Input var1, ClientPlayerEntity var2, float var3, float var4, boolean var5, AttachmentScope.Reference<Module> var6) {
      super(var1);
      this.a = var2;
      this.b = var3;
      this.c = var4;
      this.d = var5;
      this.h = var6;
   }

   @Override
   public void onActiveTick() {
      int var3 = -1859844401;
      var3 = pd.c(var3, -612338978);
      Module var1;
      switch (var3) {
         case -1680778716:
         default:
            var1 = this.h.get();
            if (var1 instanceof nn) {
               var3 = 1958099091;
               var3 = pd.a(var3, 329091695);
            } else {
               var3 = ((-186395685) + 2141812111 ^ 1765575439) * 60391721
                  - (-1276848897);
            }
            break;
         case -1680778715:
            kN.g(-5, 1, -1, 64);
            return;
      }

      while (true) {
         switch (var3) {
            case -35311058:
               return;
            case -35311057:
               uL.k(-1, Float.intBitsToFloat(1092616192));
            case -35311059:
            default:
               nn var2 = (nn)var1;
               var2.onAntiPhaseInputTick(this);
               var3 = -186395685;
               var3 = pd.b(var3, -1495719593);
         }
      }
   }

   public void a(PlayerInput var1, Vec2f var2) {
      this.setState(var1, var2);
   }

   public static boolean b(float var0, float var1, float var2, float var3) {
      return GrimCombatCoordinator.sameLook(var0, var1, var2, var3);
   }

   public static PlayerInput c(PlayerInput var0, Vec2f var1, float var2, float var3) {
      return fX.a(var0, var1, var2, var3);
   }
}
