package com.nnpg.aliceclient.mixins;

import com.nnpg.aliceclient.AliceClient;
import com.nnpg.aliceclient.core.event.events.Render2DEvent;
import com.nnpg.aliceclient.render.Render2DContext;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.hud.InGameHud;
import net.minecraft.client.render.RenderTickCounter;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(InGameHud.class)
public abstract class InGameHudMixin {
   @Inject(method = "render", at = @At("TAIL"))
   private void aliceclient$render(DrawContext context, RenderTickCounter tickCounter, CallbackInfo ci) {
      Render2DContext.set(context);

      try {
         AliceClient.EVENT_BUS
            .post(
               Render2DEvent.get(
                  context,
                  context.getScaledWindowWidth(),
                  context.getScaledWindowHeight(),
                  tickCounter.getDynamicDeltaTicks() / 20.0,
                  tickCounter.getTickProgress(true)
               )
            );
      } finally {
         Render2DContext.set(null);
      }
   }
}
