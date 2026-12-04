package com.nnpg.aliceclient.utils;

import com.nnpg.aliceclient.core.event.AliceHandler;
import com.nnpg.aliceclient.core.event.events.SendMovementPacketsEvent;
import com.nnpg.aliceclient.core.event.events.TickEvent;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayNetworkHandler;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.Entity;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket.LookAndOnGround;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
public final class Rotations {
   public static int holdTicks = 4;
   public static float serverYaw;
   public static float serverPitch;
   public static int rotationTimer;
   public static boolean rotating;
   public static final Rotations INSTANCE = new Rotations();
   private final Rotations.Queue queue = new Rotations.Queue(new Rotations.PlayerLook());

   private Rotations() {
   }

   public static void rotate(double var0, double var2, int var4, boolean var5, Runnable var6) {
      INSTANCE.queue.pp$5e1649ef$add(var0, var2, var4, var5, var6);
   }

   public static void rotate(double var0, double var2, int var4, Runnable var5) {
      rotate(var0, var2, var4, false, var5);
   }

   public static void rotate(double var0, double var2, Runnable var4) {
      rotate(var0, var2, 0, var4);
   }

   public static void rotate(double var0, double var2, int var4) {
      rotate(var0, var2, var4, null);
   }

   public static void rotate(double var0, double var2) {
      rotate(var0, var2, 0, null);
   }

   public static boolean claimsNextLook() {
      return INSTANCE.queue.pp$5e1649ef$claims();
   }

   public static void setCamRotation(double var0, double var2) {
      serverYaw = (float)var0;
      serverPitch = (float)var2;
      rotationTimer = 0;
   }

   @AliceHandler(order = 0)
   private void onTick(TickEvent.Pre var1) {
      rotationTimer++;
   }

   @AliceHandler(order = 1)
   private void onPre(SendMovementPacketsEvent.Pre var1) {
      if (MinecraftClient.getInstance().player != null) {
         this.queue.pp$5e1649ef$pre();
      }
   }

   @AliceHandler(order = 2)
   private void onPost(SendMovementPacketsEvent.Post var1) {
      if (MinecraftClient.getInstance().player != null) {
         this.queue.pp$5e1649ef$post();
      }
   }

   public static double getYaw(Entity var0) {
      return yawTowards(var0.getX(), var0.getZ());
   }

   public static double getYaw(Vec3d var0) {
      return yawTowards(var0.x, var0.z);
   }

   public static double getYaw(BlockPos var0) {
      return yawTowards(var0.getX() + 0.5, var0.getZ() + 0.5);
   }

   public static double getPitch(Vec3d var0) {
      return pitchTowards(var0.x, var0.y, var0.z);
   }

   public static double getPitch(BlockPos var0) {
      return pitchTowards(var0.getX() + 0.5, var0.getY() + 0.5, var0.getZ() + 0.5);
   }

   public static double getPitch(Entity var0) {
      return getPitch(var0, Rotations.Target.Body);
   }

   public static double getPitch(Entity var0, Rotations.Target var1) {
      double var2 = switch (var1) {
         case Head -> var0.getEyeY();
         case Body -> var0.getY() + var0.getHeight() / 2.0F;
         case Feet -> var0.getY();
      };
      return pitchTowards(var0.getX(), var2, var0.getZ());
   }

   private static double yawTowards(double var0, double var2) {
      ClientPlayerEntity var4 = MinecraftClient.getInstance().player;
      float var5 = (float)Math.toDegrees(Math.atan2(var2 - var4.getZ(), var0 - var4.getX())) - 90.0F;
      return var4.getYaw() + MathHelper.wrapDegrees(var5 - var4.getYaw());
   }

   private static double pitchTowards(double var0, double var2, double var4) {
      ClientPlayerEntity var6 = MinecraftClient.getInstance().player;
      double var7 = var0 - var6.getX();
      double var9 = var2 - (var6.getY() + var6.getEyeHeight(var6.getPose()));
      double var11 = var4 - var6.getZ();
      float var13 = (float)(-Math.toDegrees(Math.atan2(var9, Math.sqrt(var7 * var7 + var11 * var11))));
      return var6.getPitch() + MathHelper.wrapDegrees(var13 - var6.getPitch());
   }

   public interface Look {
      boolean cameraIsPlayer();

      float yaw();

      float pitch();

      void set(float var1, float var2);

      void send(float var1, float var2);
   }

   private static final class PlayerLook implements Rotations.Look {
      @Override
      public boolean cameraIsPlayer() {
         MinecraftClient var1 = MinecraftClient.getInstance();
         return var1.getCameraEntity() == var1.player;
      }

      @Override
      public float yaw() {
         return MinecraftClient.getInstance().player.getYaw();
      }

      @Override
      public float pitch() {
         return MinecraftClient.getInstance().player.getPitch();
      }

      @Override
      public void set(float var1, float var2) {
         ClientPlayerEntity var3 = MinecraftClient.getInstance().player;
         var3.setYaw(var1);
         var3.setPitch(var2);
      }

      @Override
      public void send(float var1, float var2) {
         MinecraftClient var3 = MinecraftClient.getInstance();
         ClientPlayNetworkHandler var4 = var3.getNetworkHandler();
         ClientPlayerEntity var5 = var3.player;
         if (var4 != null && var5 != null) {
            var4.sendPacket(new LookAndOnGround(var1, var2, var5.isOnGround(), var5.horizontalCollision));
         }
      }
   }

   public static final class Queue {
      private final Rotations.Look look;
      private final List<Rotations.Request> requests = new ArrayList<>();
      private int handled;
      private Rotations.Request held;
      private int heldTicks;
      private boolean sentHeld;
      private float savedYaw;
      private float savedPitch;

      public Queue(Rotations.Look var1) {
         this.look = var1;
      }

      public void pp$5e1649ef$add(double var1, double var3, int var5, boolean var6, Runnable var7) {
         int var8 = 0;

         while (var8 < this.requests.size() && var5 <= this.requests.get(var8).priority) {
            var8++;
         }

         this.requests.add(var8, new Rotations.Request(var1, var3, var5, var6, var7));
      }

      public int pp$5e1649ef$size() {
         return this.requests.size();
      }

      public boolean pp$5e1649ef$claims() {
         return !this.requests.isEmpty() || this.held != null;
      }

      public void pp$5e1649ef$pre() {
         if (this.look.cameraIsPlayer()) {
            this.sentHeld = false;
            if (!this.requests.isEmpty()) {
               Rotations.rotating = true;
               this.held = null;
               this.heldTicks = 0;
               Rotations.Request var1 = this.requests.get(this.handled);
               this.apply(var1);
               Rotations.setCamRotation(var1.yaw, var1.pitch);
               this.handled++;
            } else if (this.held != null) {
               if (this.heldTicks >= Rotations.holdTicks) {
                  this.held = null;
                  this.heldTicks = 0;
                  Rotations.rotating = false;
               } else {
                  this.apply(this.held);
                  Rotations.setCamRotation(this.held.yaw, this.held.pitch);
                  this.sentHeld = true;
                  this.heldTicks++;
               }
            }
         }
      }

      public void pp$5e1649ef$post() {
         if (!this.requests.isEmpty()) {
            if (this.look.cameraIsPlayer() && this.handled > 0) {
               Rotations.Request var1 = this.requests.get(this.handled - 1);
               var1.pp$5e1649ef$runCallback();
               if (this.requests.size() == 1) {
                  this.held = var1;
               }

               this.restore();
            }

            for (int var3 = this.handled; var3 < this.requests.size(); var3++) {
               Rotations.Request var2 = this.requests.get(var3);
               Rotations.setCamRotation(var2.yaw, var2.pitch);
               if (var2.clientSide) {
                  this.apply(var2);
               }

               this.look.send((float)var2.yaw, (float)var2.pitch);
               var2.pp$5e1649ef$runCallback();
               if (var2.clientSide) {
                  this.restore();
               }

               if (var3 == this.requests.size() - 1) {
                  this.held = var2;
               }
            }

            this.requests.clear();
            this.handled = 0;
         } else if (this.sentHeld) {
            this.restore();
         }
      }

      private void apply(Rotations.Request var1) {
         this.savedYaw = this.look.yaw();
         this.savedPitch = this.look.pitch();
         this.look.set((float)var1.yaw, (float)var1.pitch);
      }

      private void restore() {
         this.look.set(this.savedYaw, this.savedPitch);
      }
   }

   public static final class Request {
      public final double yaw;
      public final double pitch;
      public final int priority;
      public final boolean clientSide;
      public final Runnable callback;

      public Request(double var1, double var3, int var5, boolean var6, Runnable var7) {
         this.yaw = var1;
         this.pitch = var3;
         this.priority = var5;
         this.clientSide = var6;
         this.callback = var7;
      }

      public void pp$5e1649ef$runCallback() {
         if (this.callback != null) {
            this.callback.run();
         }
      }
   }

   public enum Target {
      Head,
      Body,
      Feet;

}
}
