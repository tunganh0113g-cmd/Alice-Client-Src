package com.nnpg.aliceclient.mixins;

import net.minecraft.client.render.Camera;
import net.minecraft.client.render.GameRenderer;
import net.minecraft.client.util.math.MatrixStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(GameRenderer.class)
public interface GameRendererAccessor {
   @Invoker("getFov")
   float aliceclient$getFov(Camera var1, float var2, boolean var3);

   @Invoker("tiltViewWhenHurt")
   void aliceclient$tiltViewWhenHurt(MatrixStack var1, float var2);

   @Invoker("bobView")
   void aliceclient$bobView(MatrixStack var1, float var2);
}
