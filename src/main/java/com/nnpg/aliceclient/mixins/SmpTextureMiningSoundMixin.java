package com.nnpg.aliceclient.mixins;

import com.nnpg.aliceclient.bridge.SmpTextureBridge;
import net.minecraft.block.AbstractBlock;
import net.minecraft.block.BlockState;
import net.minecraft.sound.BlockSoundGroup;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(AbstractBlock.class)
public abstract class SmpTextureMiningSoundMixin {
   @Inject(method = "getSoundGroup", at = @At("RETURN"), cancellable = true)
   private void aliceclient$smpMiningSound(BlockState state, CallbackInfoReturnable<BlockSoundGroup> cir) {
      cir.setReturnValue(SmpTextureBridge.sound(state, (BlockSoundGroup)cir.getReturnValue()));
   }
}
