package com.nnpg.aliceclient.mixins;

import com.nnpg.aliceclient.bridge.ThudamBridge;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.model.ModelPart;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.render.entity.model.PlayerEntityModel;
import net.minecraft.client.render.entity.state.PlayerEntityRenderState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(PlayerEntityModel.class)
public abstract class ThudamPlayerModelMixin {
   @Inject(method = "setAngles(Lnet/minecraft/client/render/entity/state/PlayerEntityRenderState;)V", at = @At("TAIL"))
   private void aliceclient$thudamPose(PlayerEntityRenderState state, CallbackInfo ci) {
      if (state != null && ThudamBridge.isActive()) {
         MinecraftClient client = MinecraftClient.getInstance();
         ClientPlayerEntity player = client.player;
         if (player != null && player.getId() == state.id) {
            float[] pose = ThudamBridge.pose(state.id);
            if (pose != null && pose.length >= 34) {
               PlayerEntityModel model = (PlayerEntityModel)this;
               apply(model.rightArm, pose, 0, 18);
               apply(model.leftArm, pose, 3, 21);
               apply(model.rightLeg, pose, 6, 24);
               apply(model.leftLeg, pose, 9, 27);
               apply(model.body, pose, 12, -1);
               apply(model.head, pose, 15, -1);
               model.hat.setTransform(model.head.getTransform());
               model.jacket.setTransform(model.body.getTransform());
               model.rightSleeve.setTransform(model.rightArm.getTransform());
               model.leftSleeve.setTransform(model.leftArm.getTransform());
               model.rightPants.setTransform(model.rightLeg.getTransform());
               model.leftPants.setTransform(model.leftLeg.getTransform());
            }
         }
      }
   }

   private static void apply(ModelPart part, float[] pose, int angle, int origin) {
      part.setAngles(pose[angle], pose[angle + 1], pose[angle + 2]);
      if (origin >= 0) {
         part.originX = part.originX + pose[origin];
         part.originY = part.originY + pose[origin + 1];
         part.originZ = part.originZ + pose[origin + 2];
      }
   }
}
