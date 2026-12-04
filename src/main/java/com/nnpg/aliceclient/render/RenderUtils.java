package com.nnpg.aliceclient.render;

import net.minecraft.util.math.Vec3d;
import org.joml.Matrix4f;
import org.joml.Quaternionf;

public final class RenderUtils {
   public static final Matrix4f projection = new Matrix4f();
   public static final Matrix4f view = new Matrix4f();
   public static Vec3d camera = Vec3d.ZERO;
   public static boolean captured;

   private RenderUtils() {
   }

   public static void pp$81b56591$capture(Matrix4f var0, Quaternionf var1, Vec3d var2) {
      projection.set(var0);
      view.rotation(new Quaternionf(var1).conjugate());
      camera = var2;
      captured = true;
   }
}
