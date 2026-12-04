package com.nnpg.aliceclient.mixins;

import com.nnpg.aliceclient.bridge.NoRenderBridge;
import net.minecraft.client.render.Frustum;
import net.minecraft.client.render.entity.EntityRenderer;
import net.minecraft.client.render.entity.state.EntityRenderState;
import net.minecraft.entity.Entity;
import net.minecraft.text.Text;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(EntityRenderer.class)
public abstract class NoRenderEntityRendererMixin {
   @Inject(method = "shouldRender(Lnet/minecraft/entity/Entity;Lnet/minecraft/client/render/Frustum;DDD)Z", at = @At("HEAD"), cancellable = true)
   private void aliceclient$hideEntity(Entity entity, Frustum frustum, double x, double y, double z, CallbackInfoReturnable<Boolean> cir) {
      NoRenderBridge.Owner module = NoRenderBridge.module();
      if (module != null && (module.noEntity(entity) || module.hidesFallingBlock(entity))) {
         cir.setReturnValue(false);
         cir.cancel();
      }
   }

   @Inject(method = "getDisplayName(Lnet/minecraft/entity/Entity;)Lnet/minecraft/text/Text;", at = @At("HEAD"), cancellable = true)
   private void aliceclient$noNametags(Entity entity, CallbackInfoReturnable<Text> cir) {
      if (NoRenderBridge.is(NoRenderBridge.Owner::noNametags)) {
         cir.setReturnValue(null);
         cir.cancel();
      }
   }

   @Inject(method = "updateShadow(Lnet/minecraft/entity/Entity;Lnet/minecraft/client/render/entity/state/EntityRenderState;)V", at = @At("HEAD"), cancellable = true)
   private void aliceclient$noDeadShadow(Entity entity, EntityRenderState state, CallbackInfo ci) {
      NoRenderBridge.Owner module = NoRenderBridge.module();
      if (module != null && module.hidesDeadShadow(entity, state)) {
         ci.cancel();
      }
   }
}
