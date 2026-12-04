package com.nnpg.aliceclient.mixins;

import java.util.Locale;
import net.minecraft.client.gui.screen.ChatInputSuggestor;
import net.minecraft.text.MutableText;
import net.minecraft.text.OrderedText;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(ChatInputSuggestor.class)
public abstract class SmpPaymentChatSuggestorMixin {
   @Unique
   private static final String aliceclient$PAY = "/pay";

   @Inject(method = "provideRenderText", at = @At("HEAD"), cancellable = true)
   private void aliceclient$payHighlight(String original, int firstCharacterIndex, CallbackInfoReturnable<OrderedText> cir) {
      String lower = original.toLowerCase(Locale.ROOT);
      if (lower.startsWith("/pay ") || lower.equals("/pay")) {
         int nameStart = "/pay".length();

         while (nameStart < original.length() && original.charAt(nameStart) == ' ') {
            nameStart++;
         }

         int nameEnd = nameStart;

         while (nameEnd < original.length() && original.charAt(nameEnd) != ' ') {
            nameEnd++;
         }

         MutableText out = Text.empty();
         aliceclient$append(out, original, firstCharacterIndex, 0, nameStart, false);
         aliceclient$append(out, original, firstCharacterIndex, nameStart, nameEnd, true);
         aliceclient$append(out, original, firstCharacterIndex, nameEnd, original.length(), false);
         cir.setReturnValue(out.asOrderedText());
      }
   }

   @Unique
   private static void aliceclient$append(MutableText out, String s, int visibleFrom, int from, int to, boolean blue) {
      int a = Math.max(from, visibleFrom);
      int b = Math.min(to, s.length());
      if (a < b) {
         String part = s.substring(a, b);
         out.append(blue ? Text.literal(part).formatted(Formatting.AQUA) : Text.literal(part));
      }
   }
}
