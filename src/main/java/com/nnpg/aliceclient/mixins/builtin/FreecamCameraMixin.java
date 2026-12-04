package com.nnpg.aliceclient.mixins.builtin;

import com.nnpg.aliceclient.bridge.builtin.FreecamBridge;
import net.minecraft.client.render.Camera;
import net.minecraft.entity.Entity;
import net.minecraft.world.World;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Camera.class)
public abstract class FreecamCameraMixin {
   @Shadow
   private boolean thirdPerson;

   @Shadow
   protected abstract void setRotation(float var1, float var2);

   @Shadow
   protected abstract void setPos(double var1, double var3, double var5);

   @Inject(method = "update(Lnet/minecraft/world/World;Lnet/minecraft/entity/Entity;ZZF)V", at = @At("TAIL"))
   private void aliceclient$freecamPose(World area, Entity focused, boolean thirdPersonView, boolean inverseView, float tickProgress, CallbackInfo ci) {
      if (FreecamBridge.overridesCamera(focused)) {
         this.setRotation(FreecamBridge.yaw(tickProgress), FreecamBridge.pitch(tickProgress));
         this.setPos(FreecamBridge.x(tickProgress), FreecamBridge.y(tickProgress), FreecamBridge.z(tickProgress));
         this.thirdPerson = true;
      }
   }
}
