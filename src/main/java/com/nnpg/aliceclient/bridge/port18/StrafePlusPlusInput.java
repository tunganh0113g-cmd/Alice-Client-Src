package com.nnpg.aliceclient.bridge.port18;

import com.nnpg.aliceclient.core.module.AttachmentScope;
import com.nnpg.aliceclient.modules.DelegatingInput;
import net.minecraft.client.input.Input;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.util.PlayerInput;
import net.minecraft.util.math.Vec2f;

public final class StrafePlusPlusInput extends DelegatingInput implements StrafePlusPlusContract {
   private ClientPlayerEntity player;
   private final AttachmentScope.Reference<StrafePlusPlusInput.Owner> owner;

   public StrafePlusPlusInput(Input var1, ClientPlayerEntity var2, AttachmentScope.Reference<StrafePlusPlusInput.Owner> var3) {
      super(var1);
      this.player = var2;
      this.owner = var3;
   }

   @Override
   public boolean wrapsAuraInput(ClientPlayerEntity var1, Input var2) {
      if (!this.isDead() && this.player == var1 && var1 != null && var1.input == this && var2 != null) {
         Input var3 = this;

         while (var3 instanceof DelegatingInput) {
            DelegatingInput var4 = (DelegatingInput)var3;
            if (var4.delegate() == var2) {
               return true;
            }

            var3 = var4.delegate();
         }

         return false;
      } else {
         return false;
      }
   }

   @Override
   public void onActiveTick() {
      StrafePlusPlusInput.Owner var1 = this.owner.get();
      if (var1 != null) {
         var1.onStrafePlusPlusInputTick(this);
      }
   }

   public void publishState(PlayerInput var1, Vec2f var2) {
      this.setState(var1, var2);
   }

   public ClientPlayerEntity player() {
      return this.player;
   }

   public void release() {
      ClientPlayerEntity var1 = this.player;

      try {
         DelegatingInput.spliceOut(var1, this);
      } finally {
         this.player = null;
      }
   }

   public interface Owner {
      void onStrafePlusPlusInputTick(StrafePlusPlusInput var1);
   }
}
