package com.nnpg.aliceclient.bridge.port18;

import com.nnpg.aliceclient.core.module.AttachmentScope;
import com.nnpg.aliceclient.core.module.Module;
import com.nnpg.aliceclient.modules.AuraLookInput;
import com.nnpg.aliceclient.modules.DelegatingInput;
import net.minecraft.client.input.Input;
import net.minecraft.util.PlayerInput;
import net.minecraft.util.math.Vec2f;

public final class KillAuraScopedInput extends DelegatingInput implements AuraLookInput {
   private final AttachmentScope.Reference<Module> owner;

   public KillAuraScopedInput(Input var1, AttachmentScope.Reference<Module> var2) {
      super(var1);
      this.owner = var2;
   }

   public void publish(PlayerInput var1, Vec2f var2) {
      this.setState(var1, var2);
   }

   @Override
   public void onActiveTick() {
      Module var1 = this.owner.get();
      if (var1 instanceof KillAuraScopedInput.Owner var2) {
         var2.tickAuraInput(this);
      }
   }

   @Override
   public boolean auraLookApplied() {
      Module var1 = this.owner.get();
      return !this.isDead() && var1 instanceof KillAuraScopedInput.Owner var2 && var2.auraInputApplied(this);
   }

   public interface Owner {
      void tickAuraInput(KillAuraScopedInput var1);

      boolean auraInputApplied(KillAuraScopedInput var1);
   }
}
