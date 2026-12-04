package com.nnpg.aliceclient.mixins;

import com.nnpg.aliceclient.bridge.BetterChatBridge;
import net.minecraft.util.StringHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

@Mixin(StringHelper.class)
public abstract class BetterChatStringHelperMixin {
   @ModifyArg(
      method = "truncateChat(Ljava/lang/String;)Ljava/lang/String;",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/util/StringHelper;truncate(Ljava/lang/String;IZ)Ljava/lang/String;"),
      index = 1
   )
   private static int aliceclient$chatLength(int length) {
      return BetterChatBridge.chatInputLimit(length);
   }
}
