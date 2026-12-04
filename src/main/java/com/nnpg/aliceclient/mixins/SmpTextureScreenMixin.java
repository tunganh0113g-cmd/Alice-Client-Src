package com.nnpg.aliceclient.mixins;

import com.nnpg.aliceclient.bridge.SmpTextureBridge;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.item.ItemStack;
import net.minecraft.text.Text;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Screen.class)
public abstract class SmpTextureScreenMixin {
   @Inject(method = "getTooltipFromItem", at = @At("RETURN"), cancellable = true)
   private static void aliceclient$smpTooltip(MinecraftClient client, ItemStack stack, CallbackInfoReturnable<List<Text>> cir) {
      List<Text> original = (List<Text>)cir.getReturnValue();
      if (SmpTextureBridge.hasRenamedTexture(stack) && original.size() >= 2) {
         List<Text> result = new ArrayList<>();
         result.add(original.getFirst());

         for (int i = 1; i < original.size(); i++) {
            String line = original.get(i).getString();
            if (line.isEmpty() || line.startsWith("When ")) {
               break;
            }

            result.add(original.get(i));
         }

         cir.setReturnValue(result);
      }
   }
}
