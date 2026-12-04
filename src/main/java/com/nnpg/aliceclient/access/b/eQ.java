package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.core.module.AttachmentScope;
import com.nnpg.aliceclient.core.module.Module;
import com.nnpg.aliceclient.modules.DelegatingInput;
import net.minecraft.client.input.Input;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.util.PlayerInput;
import net.minecraft.util.math.Vec2f;

public final class eQ extends DelegatingInput {
   public final ClientPlayerEntity a;
   private final AttachmentScope.Reference<Module> b;

   public eQ(Input var1, ClientPlayerEntity var2, AttachmentScope.Reference<Module> var3) {
      super(var1);
      this.a = var2;
      this.b = var3;
   }

   @Override
   public void onActiveTick() {
      int var3 = 1910853193;
      var3 = lE.c(var3, -1219186724);

      while (true) {
         switch (var3) {
            case 990745239:
               bt.i(9, Float.intBitsToFloat(1056964608));
               gn.i(2);
               var3 = (((830267719) - 602740103) * -803998713 ^ -399382400)
                  + (514989831);
               break;
            case 990745240:
            default:
               Module var1 = this.b.get();
               if (var1 instanceof pV) {
                  var3 = -1714875984;
                  var3 = lE.a(var3, -881747422);
               } else {
                  var3 = 1867230796 - -260356480 ^ -1262154251;
               }

               while (true) {
                  switch (var3) {
                     case -904566217:
                        throw null;
                     case -904566216:
                     default:
                        pV var2 = (pV)var1;
                        var2.onBhopInputTick(this);
                        var3 = 1867230796;
                        var3 = lE.b(var3, 441989392);
                        break;
                     case -904566215:
                        return;
                  }
               }
         }
      }
   }

   public void a(PlayerInput var1, Vec2f var2) {
      this.setState(var1, var2);
   }
}
