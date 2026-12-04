package com.nnpg.aliceclient.render;

import com.nnpg.aliceclient.bridge.builtin.ZoomBridge;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import org.joml.Matrix3x2fStack;
import org.joml.Vector3d;

public final class NametagUtils {
   public static double scale = 1.0;
   private static DrawContext pushedOn;

   private NametagUtils() {
   }

   public static boolean to2D(Vector3d var0, double var1) {
      return to2D(var0, var1, true, false);
   }

   public static boolean to2D(Vector3d var0, double var1, boolean var3) {
      return to2D(var0, var1, var3, false);
   }

   public static boolean to2D(Vector3d var0, double var1, boolean var3, boolean var4) {
      MinecraftClient var5 = MinecraftClient.getInstance();
      if (RenderUtils.captured && var5 != null && var5.getWindow() != null) {
         double var6 = var0.x - RenderUtils.camera.x;
         double var8 = var0.y - RenderUtils.camera.y;
         double var10 = var0.z - RenderUtils.camera.z;
         double[] var12 = Projection.toScreen(
            RenderUtils.projection, RenderUtils.view, var6, var8, var10, var5.getWindow().getScaledWidth(), var5.getWindow().getScaledHeight(), var4
         );
         if (var12 == null) {
            return false;
         }

         double var13 = Math.sqrt(var6 * var6 + var8 * var8 + var10 * var10);
         scale = var1 * (var3 ? Projection.distanceScale(var13) : 1.0) * ZoomBridge.scaling();
         var0.set(var12[0], var12[1], var12[2]);
         return true;
      } else {
         return false;
      }
   }

   public static void begin(Vector3d var0) {
      begin(var0, Render2DContext.current());
   }

   public static void begin(Vector3d var0, DrawContext var1) {
      if (var1 != null) {
         Matrix3x2fStack var2 = var1.getMatrices();
         var2.pushMatrix();
         var2.translate((float)var0.x, (float)var0.y);
         var2.scale((float)scale, (float)scale);
         pushedOn = var1;
      }
   }

   public static void end() {
      if (pushedOn != null) {
         pushedOn.getMatrices().popMatrix();
         pushedOn = null;
      }
   }

   public static void end(DrawContext var0) {
      end();
   }
}
