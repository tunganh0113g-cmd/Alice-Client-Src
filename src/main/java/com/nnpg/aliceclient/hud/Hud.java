package com.nnpg.aliceclient.hud;

import com.nnpg.aliceclient.core.event.AliceHandler;
import com.nnpg.aliceclient.core.event.events.Render2DEvent;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArrayList;
import net.minecraft.client.MinecraftClient;
public final class Hud {
   public static final Hud INSTANCE = new Hud();
   private final List<HudElement> elements = new CopyOnWriteArrayList<>();
private Hud() {
   }

   public void register(HudElement var1) {
      Objects.requireNonNull(var1, "element");
      if (!this.elements.contains(var1)) {
         this.elements.add(var1);
      }
   }

   public void unregister(HudElement var1) {
      this.elements.remove(var1);
   }

   public List<HudElement> getAll() {
      return List.copyOf(this.elements);
   }

   public List<HudElement> shown() {
      ArrayList var1 = new ArrayList();

      for (HudElement var3 : this.elements) {
         if (var3.isShown()) {
            var1.add(var3);
         }
      }

      return var1;
   }

   @AliceHandler(order = 0)
   private void onRender2d(Render2DEvent var1) {
      MinecraftClient var2 = MinecraftClient.getInstance();
      if (var2.player != null && var2.world != null && !var2.options.hudHidden) {
         HudEditorScreen var3 = var2.currentScreen instanceof HudEditorScreen var4 ? var4 : null;

         for (HudElement var7 : this.elements) {
            if (var7.isShown() && (var3 == null || !var3.isEditing(var7))) {
               var7.render(var1.drawContext, var1.screenWidth, var1.screenHeight, false);
            }
         }
      }
   }

}
