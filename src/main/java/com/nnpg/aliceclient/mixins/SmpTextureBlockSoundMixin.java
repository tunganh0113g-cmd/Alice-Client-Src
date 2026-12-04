package com.nnpg.aliceclient.mixins;

import com.nnpg.aliceclient.bridge.SmpTextureBridge;
import net.minecraft.block.BlockState;
import net.minecraft.block.AbstractBlock.AbstractBlockState;
import net.minecraft.sound.BlockSoundGroup;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(AbstractBlockState.class)
public abstract class SmpTextureBlockSoundMixin {
   @Inject(method = "getSoundGroup", at = @At("RETURN"), cancellable = true)
   private void aliceclient$smpSound(CallbackInfoReturnable<BlockSoundGroup> cir) {
      cir.setReturnValue(SmpTextureBridge.sound((BlockState)this, (BlockSoundGroup)cir.getReturnValue()));
   }
}
