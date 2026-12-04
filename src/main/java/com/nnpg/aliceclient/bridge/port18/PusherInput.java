package com.nnpg.aliceclient.bridge.port18;

import com.nnpg.aliceclient.access.b.fX;
import com.nnpg.aliceclient.modules.DelegatingInput;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.input.Input;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.util.PlayerInput;
import net.minecraft.util.math.Vec2f;

public final class PusherInput extends DelegatingInput {
   private final MinecraftClient client;
   private final ClientPlayerEntity player;
   private final float yaw;
   private final float pitch;
   private final boolean keepCamera;
   private boolean applied;
   private float restoreYaw;
   private float restorePitch;

   public PusherInput(MinecraftClient var1, Input var2, ClientPlayerEntity var3, float var4, float var5, boolean var6) {
      super(var2);
      this.client = var1;
      this.player = var3;
      this.yaw = var4;
      this.pitch = var5;
      this.keepCamera = var6;
   }

   @Override
   public void onActiveTick() {
      if (this.client.player == this.player && this.player.input == this) {
         PlayerInput var1 = this.delegate().playerInput == null ? PlayerInput.DEFAULT : this.delegate().playerInput;
         Vec2f var2 = this.delegate().getMovementInput();
         this.restoreYaw = this.player.getYaw();
         this.restorePitch = this.player.getPitch();
         PlayerInput var3 = fX.a(var1, var2, this.restoreYaw, this.yaw);
         this.setState(var3, movementFor(var3));
         this.player.setYaw(this.yaw);
         this.player.setPitch(this.pitch);
         this.applied = true;
      }
   }

   private static Vec2f movementFor(PlayerInput var0) {
      float var1 = (var0.left() ? 1.0F : 0.0F) - (var0.right() ? 1.0F : 0.0F);
      float var2 = (var0.forward() ? 1.0F : 0.0F) - (var0.backward() ? 1.0F : 0.0F);
      return new Vec2f(var1, var2).normalize();
   }

   public void release(boolean var1) {
      try {
         if (this.applied && this.client.player == this.player && (var1 || !this.keepCamera)) {
            this.player.setYaw(this.restoreYaw);
            this.player.setPitch(this.restorePitch);
         }
      } finally {
         this.applied = false;
         DelegatingInput.spliceOut(this.player, this);
      }
   }
}
