package com.nnpg.aliceclient.bridge.port18;

import net.minecraft.network.packet.c2s.play.PlayerInteractEntityC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerInteractEntityC2SPacket.Handler;
import net.minecraft.util.Hand;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;

public final class KillAuraSharedMath {
   private KillAuraSharedMath() {
   }

   public static boolean isAttackPacket(PlayerInteractEntityC2SPacket var0) {
      final boolean[] var1 = new boolean[]{false};
      var0.handle(new Handler() {
         public void interact(Hand hand) {
         }

         public void interactAt(Hand hand, Vec3d pos) {
         }

         public void attack() {
            var1[0] = true;
         }
      });
      return var1[0];
   }

   public static double squaredDistanceToBox(Vec3d var0, Box var1) {
      double var2 = Math.max(var1.minX - var0.x, Math.max(0.0, var0.x - var1.maxX));
      double var4 = Math.max(var1.minY - var0.y, Math.max(0.0, var0.y - var1.maxY));
      double var6 = Math.max(var1.minZ - var0.z, Math.max(0.0, var0.z - var1.maxZ));
      return var2 * var2 + var4 * var4 + var6 * var6;
   }
}
