package com.nnpg.aliceclient.bridge.port18;

import com.nnpg.aliceclient.core.module.AttachmentScope;
import com.nnpg.aliceclient.modules.DelegatingInput;
import net.minecraft.client.input.Input;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.util.PlayerInput;
import net.minecraft.util.math.Vec2f;

public final class TargetStrafeInput extends DelegatingInput implements TargetStrafeContract.InputOwner {
   private final ClientPlayerEntity player;
   private final AttachmentScope.Reference<TargetStrafeInput.Owner> owner;

   public TargetStrafeInput(Input var1, ClientPlayerEntity var2, AttachmentScope.Reference<TargetStrafeInput.Owner> var3) {
      super(var1);
      this.player = var2;
      this.owner = var3;
   }

   @Override
   public boolean wrapsAuraInput(ClientPlayerEntity var1, Input var2) {
      return !this.isDead() && this.player == var1 && this.delegate() == var2;
   }

   @Override
   public boolean claimsMovement(ClientPlayerEntity var1) {
      return !this.isDead();
   }

   @Override
   public void onActiveTick() {
      TargetStrafeInput.Owner var1 = this.owner.get();
      if (var1 != null) {
         var1.onTargetStrafeInputTick(this);
      }
   }

   public void publishState(PlayerInput var1, Vec2f var2) {
      this.setState(var1, var2);
   }

   public interface Owner {
      void onTargetStrafeInputTick(TargetStrafeInput var1);
   }
}
