package com.nnpg.aliceclient.mixins;

import com.nnpg.aliceclient.bridge.VisualBridge;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.hud.InGameHud;
import net.minecraft.client.render.RenderTickCounter;
import net.minecraft.scoreboard.ScoreboardObjective;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(InGameHud.class)
public abstract class VisualHudMixin {
   @Inject(method = "renderHotbar", at = @At("HEAD"), cancellable = true)
   private void aliceclient$visualHotbar(DrawContext context, RenderTickCounter tickCounter, CallbackInfo ci) {
      if (VisualBridge.renderHotbar(context, tickCounter)) {
         ci.cancel();
      }
   }

   @Inject(method = "renderScoreboardSidebar(Lnet/minecraft/client/gui/DrawContext;Lnet/minecraft/scoreboard/ScoreboardObjective;)V", at = @At("HEAD"), cancellable = true)
   private void aliceclient$visualSidebar(DrawContext context, ScoreboardObjective objective, CallbackInfo ci) {
      if (VisualBridge.renderSidebar(context, objective)) {
         ci.cancel();
      }
   }
}
