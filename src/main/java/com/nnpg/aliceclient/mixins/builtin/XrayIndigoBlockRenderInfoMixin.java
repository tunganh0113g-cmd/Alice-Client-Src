package com.nnpg.aliceclient.mixins.builtin;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.nnpg.aliceclient.bridge.builtin.XrayBridge;
import net.fabricmc.fabric.impl.client.indigo.renderer.render.BlockRenderInfo;
import net.minecraft.block.BlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Pseudo
@Mixin(targets = "net/fabricmc/fabric/impl/client/indigo/renderer/render/BlockRenderInfo", remap = false)
public abstract class XrayIndigoBlockRenderInfoMixin {
   @Inject(method = "prepareForBlock", at = @At("TAIL"), require = 0, remap = false)
   private void aliceclient$xrayPrepareBlock(BlockPos pos, BlockState state, CallbackInfo ci) {
      BlockRenderInfo info = (BlockRenderInfo)this;
      XrayBridge.beginBlock(info.blockView, state, pos);
   }

   @ModifyReturnValue(method = "shouldDrawSide", at = @At("RETURN"), require = 0, remap = false)
   private boolean aliceclient$xrayDrawSide(boolean original, Direction side) {
      if (!original && side != null && XrayBridge.running()) {
         BlockRenderInfo info = (BlockRenderInfo)this;
         return XrayBridge.drawSideFromBlock(info.blockState, info.blockView, info.blockPos, side, original);
      } else {
         return original;
      }
   }
}
