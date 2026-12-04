package com.nnpg.aliceclient.utils;

import com.nnpg.aliceclient.access.b.mu;
import com.nnpg.aliceclient.core.event.AliceHandler;
import com.nnpg.aliceclient.core.event.events.GameJoinedEvent;
import com.nnpg.aliceclient.core.event.events.PacketEvent;
import java.util.Arrays;
import java.util.function.BooleanSupplier;
import java.util.function.LongSupplier;
import net.minecraft.client.MinecraftClient;
import net.minecraft.network.packet.s2c.play.WorldTimeUpdateS2CPacket;

public final class TickRate {
   public static final TickRate INSTANCE = new TickRate(System::currentTimeMillis, TickRate::inWorld);
   private static final long WARMUP_MS = 4000L;
   private final LongSupplier clock;
   private final BooleanSupplier inWorld;
   private final float[] samples = new float[20];
   private int next;
   private long lastUpdate = -1L;
   private long joined;

   public TickRate(LongSupplier var1, BooleanSupplier var2) {
      this.clock = var1;
      this.inWorld = var2;
   }

   @AliceHandler(order = 0)
   private void onReceive(PacketEvent.Receive var1) {
      if (var1.packet instanceof WorldTimeUpdateS2CPacket) {
         this.pp$5e1649ef$timeUpdate();
      }
   }

   @AliceHandler(order = 1)
   private void onJoined(GameJoinedEvent var1) {
      this.pp$5e1649ef$joined();
   }

   public synchronized void pp$5e1649ef$timeUpdate() {
      long var1 = this.clock.getAsLong();
      Float var3 = mu.b(var1, this.lastUpdate);
      this.samples[this.next] = var3 != null ? var3 : sampleFromUpdateJava(var1, this.lastUpdate);
      this.next = (this.next + 1) % this.samples.length;
      this.lastUpdate = var1;
   }

   public synchronized void pp$5e1649ef$joined() {
      Arrays.fill(this.samples, 0.0F);
      this.next = 0;
      this.joined = this.lastUpdate = this.clock.getAsLong();
   }

   public synchronized float getTickRate() {
      if (!this.inWorld.getAsBoolean()) {
         return 0.0F;
      }

      long var1 = this.clock.getAsLong();
      Float var3 = mu.c(var1, this.joined, this.samples);
      return var3 != null ? var3 : estimateTickRateJava(var1, this.joined, this.samples);
   }

   public synchronized float getTimeSinceLastTick() {
      long var1 = this.clock.getAsLong();
      Float var3 = mu.d(var1, this.joined, this.lastUpdate);
      return var3 != null ? var3 : timeSinceLastTickJava(var1, this.joined, this.lastUpdate);
   }

   private static float sampleFromUpdateJava(long var0, long var2) {
      float var4 = (float)(var0 - var2) / 1000.0F;
      return Math.max(0.0F, Math.min(20.0F, 20.0F / var4));
   }

   private static float estimateTickRateJava(long var0, long var2, float[] var4) {
      if (var0 - var2 < 4000L) {
         return 20.0F;
      }

      float var5 = 0.0F;
      int var6 = 0;

      for (float var10 : var4) {
         if (var10 > 0.0F) {
            var5 += var10;
            var6++;
         }
      }

      return var6 == 0 ? 20.0F : var5 / var6;
   }

   private static float timeSinceLastTickJava(long var0, long var2, long var4) {
      return var0 - var2 < 4000L ? 0.0F : (float)(var0 - var4) / 1000.0F;
   }

   private static boolean inWorld() {
      MinecraftClient var0 = MinecraftClient.getInstance();
      return var0 != null && var0.world != null && var0.player != null;
   }
}
