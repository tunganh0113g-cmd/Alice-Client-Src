package com.nnpg.aliceclient.bridge;

import java.util.Objects;
import net.fabricmc.fabric.api.client.screen.v1.ScreenEvents;
import net.fabricmc.fabric.api.client.screen.v1.ScreenEvents.AfterInit;
import net.fabricmc.fabric.api.client.screen.v1.ScreenEvents.AfterRender;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
public final class ScreenCallbackScope implements AutoCloseable {
   private volatile ScreenCallbackScope.Initializer initializer;
   private volatile ScreenCallbackScope.Renderer renderer;
   private volatile boolean closed;
public ScreenCallbackScope(ScreenCallbackScope.Initializer var1, ScreenCallbackScope.Renderer var2) {
      this.initializer = Objects.requireNonNull(var1, "initializer");
      this.renderer = Objects.requireNonNull(var2, "renderer");
   }

   public void registerInitializer() {
      ScreenEvents.AFTER_INIT.register(new ScreenCallbackScope.InitListener(this));
   }

   public void registerRenderer(Screen var1, MinecraftClient var2) {
      ScreenEvents.afterRender(var1).register(new ScreenCallbackScope.RenderListener(this, var2));
   }

   public boolean isClosed() {
      return this.closed;
   }

   @Override
   public void close() {
      this.closed = true;
      this.initializer = null;
      this.renderer = null;
   }

private record InitListener(ScreenCallbackScope scope) implements AfterInit {
      public void afterInit(MinecraftClient var1, Screen var2, int var3, int var4) {
         ScreenCallbackScope.Initializer var5 = this.scope.initializer;
         if (var5 != null) {
            var5.initialize(var2, var1);
         }
      }
   }

   @FunctionalInterface
   public interface Initializer {
      void initialize(Screen var1, MinecraftClient var2);
   }

   private record RenderListener(ScreenCallbackScope scope, MinecraftClient client) implements AfterRender {
      public void afterRender(Screen var1, DrawContext var2, int var3, int var4, float var5) {
         ScreenCallbackScope.Renderer var6 = this.scope.renderer;
         if (var6 != null && this.client.currentScreen == var1) {
            var6.render(var2);
         }
      }
   }

   @FunctionalInterface
   public interface Renderer {
      void render(DrawContext var1);
   }
}
