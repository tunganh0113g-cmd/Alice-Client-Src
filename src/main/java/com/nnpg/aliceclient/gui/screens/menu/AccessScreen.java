package com.nnpg.aliceclient.gui.screens.menu;

import com.nnpg.aliceclient.access.b.aQ;
import com.nnpg.aliceclient.access.b.eG;
import com.nnpg.aliceclient.access.b.rg;
import com.nnpg.aliceclient.access.b.tr;
import com.nnpg.aliceclient.access.b.ub;
import com.nnpg.aliceclient.access.b.vI;
import com.nnpg.aliceclient.gui.AliceGuiScreen;
import com.nnpg.aliceclient.gui.AliceOwnedScreen;
import java.net.URI;
import java.util.ArrayList;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.OrderedText;
import net.minecraft.text.Text;
import net.minecraft.util.Util;
public final class AccessScreen extends Screen implements AliceOwnedScreen, AliceGuiScreen {
   private final Screen parent;
   private ButtonWidget open;
   private ButtonWidget copy;
   private ButtonWidget retry;
   private double scroll;
   private int maxScroll;
   private String feedback = "";
public AccessScreen(Screen var1) {
      super(Text.literal("ALICE Access"));
      this.parent = var1;
   }

   public void init() {
      int var1 = Math.max(8, (this.width - 420) / 2);
      int var2 = Math.max(1, Math.min(420, this.width - 16));
      int var3 = Math.max(1, (var2 - 4) / 2);
      int var4 = this.height - 48;
      this.open = (ButtonWidget)this.addDrawableChild(ButtonWidget.builder(Text.literal("Open activation page"), var1x -> {
         URI var2x = activationUrl();
         if (var2x != null) {
            try {
               Util.getOperatingSystem().open(var2x);
               this.feedback = "Activation page opened in your browser.";
            } catch (RuntimeException var4x) {
               this.feedback = "Could not open the browser. Copy the link instead.";
            }
         }
      }).dimensions(var1, var4, var3, 20).build());
      this.copy = (ButtonWidget)this.addDrawableChild(ButtonWidget.builder(Text.literal("Copy link"), var1x -> {
         URI var2x = activationUrl();
         if (var2x != null && this.client != null) {
            this.client.keyboard.setClipboard(var2x.toString());
            this.feedback = "Activation link copied. Keep this device-specific link private.";
         }
      }).dimensions(var1 + var3 + 4, var4, var3, 20).build());
      this.retry = (ButtonWidget)this.addDrawableChild(ButtonWidget.builder(Text.literal("Retry access"), var1x -> {
         eG var2x = tr.d();
         if (var2x != null && canRetry(var2x)) {
            var2x.h();
            this.feedback = "Retry requested; activation status will update automatically.";
         }
      }).dimensions(var1, var4 + 24, var3, 20).build());
      this.addDrawableChild(
         ButtonWidget.builder(Text.literal("Back"), var1x -> this.close()).dimensions(var1 + var3 + 4, var4 + 24, var3, 20).build()
      );
      this.tick();
   }

   private static boolean canRetry(eG var0) {
      if (tr.b() != vI.e) {
         return false;
      }

      return switch (var0.d()) {
         case c, j, l -> true;
         default -> false;
      };
   }

   private static URI activationUrl() {
      eG var0 = tr.d();
      if (tr.b() == vI.e && var0 != null && var0.d() == ub.e) {
         String var1 = var0.f();
         if (var1 == null) {
            return null;
         }

         try {
            URI var2 = URI.create(var1);
            return "https".equalsIgnoreCase(var2.getScheme()) && var2.getHost() != null && var2.getUserInfo() == null ? var2 : null;
         } catch (IllegalArgumentException var3) {
            return null;
         }
      } else {
         return null;
      }
   }

   public void tick() {
      if (this.open != null) {
         boolean var1 = activationUrl() != null;
         this.open.active = var1;
         this.copy.active = var1;
         eG var2 = tr.d();
         this.retry.active = var2 != null && canRetry(var2);
      }
   }

   public void render(DrawContext context, int mouseX, int mouseY, float deltaTicks) {
      context.fill(0, 0, this.width, this.height, -317384672);
      int var5 = Math.max(8, (this.width - 420) / 2);
      int var6 = Math.max(1, Math.min(420, this.width - 16));
      context.drawTextWithShadow(this.textRenderer, this.getTitle(), var5, 12, -1);
      ArrayList var7 = new ArrayList();

      for (aQ var9 : rg.g(rg.a())) {
         int var10 = switch (var9.a()) {
            case a -> -2038548;
            case b -> -10880;
            case c -> -26986;
         };

         for (OrderedText var12 : this.textRenderer.wrapLines(Text.literal(var9.b()), var6)) {
            var7.add(new AccessScreen.Row(var12, var10));
         }

         var7.add(new AccessScreen.Row(Text.empty().asOrderedText(), var10));
      }

      if (!this.feedback.isEmpty()) {
         for (OrderedText var19 : this.textRenderer.wrapLines(Text.literal(this.feedback), var6)) {
            var7.add(new AccessScreen.Row(var19, -4864547));
         }
      }

      byte var18 = 30;
      int var20 = Math.max(var18, this.height - 56);
      int var21 = 9 + 3;
      this.maxScroll = Math.max(0, var7.size() * var21 - (var20 - var18));
      this.scroll = Math.max(0.0, Math.min(this.scroll, this.maxScroll));
      context.enableScissor(var5, var18, var5 + var6, var20);

      try {
         int var22 = var18 - (int)this.scroll;

         for (AccessScreen.Row var13 : var7) {
            context.drawTextWithShadow(this.textRenderer, var13.text(), var5, var22, var13.color());
            var22 += var21;
         }
      } finally {
         context.disableScissor();
      }

      super.render(context, mouseX, mouseY, deltaTicks);
   }

   public boolean mouseScrolled(double mouseX, double mouseY, double horizontalAmount, double verticalAmount) {
      if (Double.isFinite(verticalAmount)) {
         this.scroll = Math.max(0.0, Math.min(this.maxScroll, this.scroll - verticalAmount * 24.0));
      }

      return true;
   }

   public boolean shouldPause() {
      return false;
   }

   public void close() {
      if (this.client != null) {
         this.client.setScreen(this.parent);
      }
   }

private record Row(OrderedText text, int color) {
   }
}
