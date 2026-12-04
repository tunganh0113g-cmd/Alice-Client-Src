package com.nnpg.aliceclient.core.event.events;

import com.nnpg.aliceclient.render.Renderer3D;
import net.minecraft.client.util.math.MatrixStack;

public final class Render3DEvent {
   private static final Render3DEvent INSTANCE = new Render3DEvent();
   public MatrixStack matrices;
   public Renderer3D renderer;
   public Renderer3D depthRenderer;
   public double frameTime;
   public float tickDelta;
   public double offsetX;
   public double offsetY;
   public double offsetZ;

   private Render3DEvent() {
   }

   public static Render3DEvent get(MatrixStack var0, Renderer3D var1, Renderer3D var2, double var3, float var5, double var6, double var8, double var10) {
      INSTANCE.matrices = var0;
      INSTANCE.renderer = var1;
      INSTANCE.depthRenderer = var2;
      INSTANCE.frameTime = var3;
      INSTANCE.tickDelta = var5;
      INSTANCE.offsetX = var6;
      INSTANCE.offsetY = var8;
      INSTANCE.offsetZ = var10;
      return INSTANCE;
   }
}
