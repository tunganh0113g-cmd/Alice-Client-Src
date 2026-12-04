package com.nnpg.aliceclient.hud;

import com.nnpg.aliceclient.core.event.AliceHandler;
import com.nnpg.aliceclient.core.event.events.RenderBossBarEvent;
import java.util.Iterator;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.hud.ClientBossBar;

public final class BossBars {
   public static final BossBars INSTANCE = new BossBars();
   public static final int BAR_HALF_WIDTH = 91;
   public static final int FIRST_BAR_Y = 12;
   public static final int BAR_SPACING = 19;
   private static final long STALE_NANOS = 100000000L;
   private final BossBars.Counter counter = new BossBars.Counter();

   private BossBars() {
   }

   @AliceHandler(priority = -200, order = 0)
   private void onBossBars(RenderBossBarEvent.BossIterator var1) {
      var1.iterator = this.counter.pp$4f6e420d$wrap(var1.iterator);
   }

   public int count() {
      return System.nanoTime() - this.counter.at < 100000000L ? this.counter.count : 0;
   }

   public int halfWidth() {
      return Math.max(91, this.counter.halfWidth);
   }

   public int minTop(int var1, int var2, int var3) {
      return pp$4f6e420d$minTop(this.count(), this.halfWidth(), var1, var2, var3);
   }

   public static int pp$4f6e420d$minTop(int var0, int var1, int var2, int var3, int var4) {
      if (var0 <= 0) {
         return 0;
      }

      int var5 = var2 / 2;
      return var3 < var5 + var1 && var3 + var4 > var5 - var1 ? 12 + 19 * (var0 - 1) + 5 + 3 : 0;
   }

   private static final class Counter implements Iterator<ClientBossBar> {
      private Iterator<ClientBossBar> delegate;
      private int count;
      private int halfWidth;
      private long at;

      public Iterator<ClientBossBar> pp$4f6e420d$wrap(Iterator<ClientBossBar> var1) {
         this.delegate = var1;
         this.count = 0;
         this.halfWidth = 0;
         this.at = System.nanoTime();
         return this;
      }

      @Override
      public boolean hasNext() {
         return this.delegate != null && this.delegate.hasNext();
      }

      public ClientBossBar next() {
         ClientBossBar var1 = this.delegate.next();
         this.count++;
         MinecraftClient var2 = MinecraftClient.getInstance();
         if (var2 != null && var2.textRenderer != null) {
            this.halfWidth = Math.max(this.halfWidth, var2.textRenderer.getWidth(var1.getName()) / 2);
         }

         return var1;
      }
   }
}
