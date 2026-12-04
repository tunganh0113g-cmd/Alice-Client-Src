package com.nnpg.aliceclient.bridge.port18;

import com.nnpg.aliceclient.core.module.AttachmentScope;
import com.nnpg.aliceclient.core.module.Module;
import com.nnpg.aliceclient.modules.DelegatingInput;
import net.minecraft.client.input.Input;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.util.PlayerInput;
import net.minecraft.util.math.Vec2f;

public final class TargetFollowInput extends DelegatingInput implements TargetFollowContract {
   private final ClientPlayerEntity player;
   private final AttachmentScope.Reference<Module> owner;

   public TargetFollowInput(Input var1, ClientPlayerEntity var2, AttachmentScope.Reference<Module> var3) {
      super(var1);
      this.player = var2;
      this.owner = var3;
   }

   @Override
   public boolean wrapsAuraInput(ClientPlayerEntity var1, Input var2) {
      return !this.isDead() && this.player == var1 && this.delegate() == var2;
   }

   @Override
   public void onActiveTick() {
      Module var1 = this.owner.get();
      if (var1 instanceof TargetFollowInput.Owner var2) {
         var2.onTargetFollowInputTick(this);
      }
   }

   public void publishState(PlayerInput var1, Vec2f var2) {
      this.setState(var1, var2);
   }

   public interface Owner {
      void onTargetFollowInputTick(TargetFollowInput var1);
   }
}
