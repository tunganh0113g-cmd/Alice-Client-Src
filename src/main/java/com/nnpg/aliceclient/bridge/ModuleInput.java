package com.nnpg.aliceclient.bridge;

import com.nnpg.aliceclient.core.module.AttachmentScope;
import com.nnpg.aliceclient.core.module.Module;
import com.nnpg.aliceclient.modules.DelegatingInput;
import net.minecraft.client.input.Input;
import net.minecraft.util.PlayerInput;
import net.minecraft.util.math.Vec2f;

public final class ModuleInput extends DelegatingInput {
   private final AttachmentScope.Reference<Module> reference;

   public ModuleInput(Input var1, AttachmentScope.Reference<Module> var2) {
      super(var1);
      this.reference = var2;
   }

   @Override
   public void onActiveTick() {
      Module var1 = this.reference.get();
      if (var1 instanceof ModuleInput.Owner var2) {
         var2.onModuleInputTick(this);
      }
   }

   public void publishState(PlayerInput var1, Vec2f var2) {
      this.setState(var1, var2);
   }

   public interface Owner {
      void onModuleInputTick(ModuleInput var1);
   }
}
