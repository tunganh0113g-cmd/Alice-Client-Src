package com.nnpg.aliceclient.mixins;

import com.nnpg.aliceclient.bridge.NoRenderBridge;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.hud.InGameHud;
import net.minecraft.client.render.RenderTickCounter;
import net.minecraft.entity.Entity;
import net.minecraft.scoreboard.ScoreboardObjective;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(InGameHud.class)
public abstract class NoRenderInGameHudMixin {
   @Inject(method = "renderVignetteOverlay(Lnet/minecraft/client/gui/DrawContext;Lnet/minecraft/entity/Entity;)V", at = @At("HEAD"), cancellable = true)
   private void aliceclient$noVignette(DrawContext context, Entity entity, CallbackInfo ci) {
      if (NoRenderBridge.is(NoRenderBridge.Owner::noVignette)) {
         ci.cancel();
      }
   }

   @Inject(method = "renderSpyglassOverlay(Lnet/minecraft/client/gui/DrawContext;F)V", at = @At("HEAD"), cancellable = true)
   private void aliceclient$noSpyglassOverlay(DrawContext context, float scale, CallbackInfo ci) {
      if (NoRenderBridge.is(NoRenderBridge.Owner::noSpyglassOverlay)) {
         ci.cancel();
      }
   }

   @Inject(method = "renderPortalOverlay(Lnet/minecraft/client/gui/DrawContext;F)V", at = @At("HEAD"), cancellable = true)
   private void aliceclient$noPortalOverlay(DrawContext context, float strength, CallbackInfo ci) {
      if (NoRenderBridge.is(NoRenderBridge.Owner::noPortalOverlay)) {
         ci.cancel();
      }
   }

   @Inject(method = "renderNauseaOverlay(Lnet/minecraft/client/gui/DrawContext;F)V", at = @At("HEAD"), cancellable = true)
   private void aliceclient$noNauseaOverlay(DrawContext context, float strength, CallbackInfo ci) {
      if (NoRenderBridge.is(NoRenderBridge.Owner::noNausea)) {
         ci.cancel();
      }
   }

   @ModifyArg(
      method = "renderMiscOverlays(Lnet/minecraft/client/gui/DrawContext;Lnet/minecraft/client/render/RenderTickCounter;)V",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/hud/InGameHud;renderOverlay(Lnet/minecraft/client/gui/DrawContext;Lnet/minecraft/util/Identifier;F)V", ordinal = 0),
      index = 2
   )
   private float aliceclient$noPumpkinOverlay(float opacity) {
      return NoRenderBridge.is(NoRenderBridge.Owner::noPumpkinOverlay) ? 0.0F : opacity;
   }

   @ModifyArg(
      method = "renderMiscOverlays(Lnet/minecraft/client/gui/DrawContext;Lnet/minecraft/client/render/RenderTickCounter;)V",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/hud/InGameHud;renderOverlay(Lnet/minecraft/client/gui/DrawContext;Lnet/minecraft/util/Identifier;F)V", ordinal = 1),
      index = 2
   )
   private float aliceclient$noPowderedSnowOverlay(float opacity) {
      return NoRenderBridge.is(NoRenderBridge.Owner::noPowderedSnowOverlay) ? 0.0F : opacity;
   }

   @Inject(method = "renderTitleAndSubtitle(Lnet/minecraft/client/gui/DrawContext;Lnet/minecraft/client/render/RenderTickCounter;)V", at = @At("HEAD"), cancellable = true)
   private void aliceclient$noTitle(DrawContext context, RenderTickCounter tickCounter, CallbackInfo ci) {
      if (NoRenderBridge.is(NoRenderBridge.Owner::noTitle)) {
         ci.cancel();
      }
   }

   @Inject(method = "renderScoreboardSidebar(Lnet/minecraft/client/gui/DrawContext;Lnet/minecraft/client/render/RenderTickCounter;)V", at = @At("HEAD"), cancellable = true)
   private void aliceclient$noScoreboardTicked(DrawContext context, RenderTickCounter tickCounter, CallbackInfo ci) {
      if (NoRenderBridge.is(NoRenderBridge.Owner::noScoreboard)) {
         ci.cancel();
      }
   }

   @Inject(method = "renderScoreboardSidebar(Lnet/minecraft/client/gui/DrawContext;Lnet/minecraft/scoreboard/ScoreboardObjective;)V", at = @At("HEAD"), cancellable = true)
   private void aliceclient$noScoreboardObjective(DrawContext context, ScoreboardObjective objective, CallbackInfo ci) {
      if (NoRenderBridge.is(NoRenderBridge.Owner::noScoreboard)) {
         ci.cancel();
      }
   }

   @Inject(method = "renderCrosshair(Lnet/minecraft/client/gui/DrawContext;Lnet/minecraft/client/render/RenderTickCounter;)V", at = @At("HEAD"), cancellable = true)
   private void aliceclient$noCrosshair(DrawContext context, RenderTickCounter tickCounter, CallbackInfo ci) {
      if (NoRenderBridge.is(NoRenderBridge.Owner::noCrosshair)) {
         ci.cancel();
      }
   }

   @Inject(method = "renderHeldItemTooltip(Lnet/minecraft/client/gui/DrawContext;)V", at = @At("HEAD"), cancellable = true)
   private void aliceclient$noHeldItemName(DrawContext context, CallbackInfo ci) {
      if (NoRenderBridge.is(NoRenderBridge.Owner::noHeldItemName)) {
         ci.cancel();
      }
   }

   @Inject(method = "renderStatusEffectOverlay(Lnet/minecraft/client/gui/DrawContext;Lnet/minecraft/client/render/RenderTickCounter;)V", at = @At("HEAD"), cancellable = true)
   private void aliceclient$noPotionIcons(DrawContext context, RenderTickCounter tickCounter, CallbackInfo ci) {
      if (NoRenderBridge.is(NoRenderBridge.Owner::noPotionIcons)) {
         ci.cancel();
      }
   }
}
