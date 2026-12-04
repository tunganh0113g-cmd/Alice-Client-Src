package com.nnpg.aliceclient.mixins;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.llamalad7.mixinextras.sugar.Local;
import com.nnpg.aliceclient.bridge.HandViewBridge;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.render.item.HeldItemRenderer;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.util.Arm;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(HeldItemRenderer.class)
public abstract class HandViewHeldItemRendererMixin {
   @Shadow
   private MinecraftClient client;
   @Shadow
   private ItemStack mainHand;
   @Shadow
   private ItemStack offHand;
   @Shadow
   private float equipProgressMainHand;
   @Shadow
   private float equipProgressOffHand;

   @ModifyExpressionValue(
      method = "renderItem(FLnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/command/OrderedRenderCommandQueue;Lnet/minecraft/client/network/ClientPlayerEntity;I)V",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/client/network/ClientPlayerEntity;getHandSwingProgress(F)F"),
      require = 1
   )
   private float aliceclient$swingProgress(float original, @Local(argsOnly = true) ClientPlayerEntity player) {
      return HandViewBridge.swingProgress(original, player.preferredHand, this.mainHand, this.offHand);
   }

   @ModifyReturnValue(method = "shouldSkipHandAnimationOnSwap(Lnet/minecraft/item/ItemStack;Lnet/minecraft/item/ItemStack;)Z", at = @At("RETURN"), require = 1)
   private boolean aliceclient$skipSwap(boolean original) {
      return HandViewBridge.skipSwap(original);
   }

   @ModifyArg(
      method = "updateHeldItems()V",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/util/math/MathHelper;clamp(FFF)F", ordinal = 2),
      index = 0,
      require = 1
   )
   private float aliceclient$mainEquipArg(float arg) {
      return HandViewBridge.equipArg(true, arg, this.equipProgressMainHand, this.client.player);
   }

   @ModifyArg(
      method = "updateHeldItems()V",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/util/math/MathHelper;clamp(FFF)F", ordinal = 3),
      index = 0,
      require = 1
   )
   private float aliceclient$offEquipArg(float arg) {
      return HandViewBridge.equipArg(false, arg, this.equipProgressOffHand, this.client.player);
   }

   @Inject(
      method = "applyEatOrDrinkTransformation(Lnet/minecraft/client/util/math/MatrixStack;FLnet/minecraft/util/Arm;Lnet/minecraft/item/ItemStack;Lnet/minecraft/entity/player/PlayerEntity;)V",
      at = @At(value = "INVOKE", target = "Ljava/lang/Math;pow(DD)D"),
      cancellable = true,
      require = 1
   )
   private void aliceclient$skipEatTransform(MatrixStack matrices, float tickProgress, Arm arm, ItemStack stack, PlayerEntity player, CallbackInfo ci) {
      if (HandViewBridge.skipEatTransform(stack)) {
         ci.cancel();
      }
   }
}
