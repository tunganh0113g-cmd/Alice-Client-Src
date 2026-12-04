package com.nnpg.aliceclient.mixins;

import com.nnpg.aliceclient.gui.ClickGuiKey;
import com.nnpg.aliceclient.hud.HudEditorScreen;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.GameMenuScreen;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(GameMenuScreen.class)
public abstract class GameMenuScreenMixin extends Screen {
   protected GameMenuScreenMixin(Text title) {
      super(title);
   }

   @Inject(method = "init", at = @At("TAIL"))
   private void aliceclient$addAliceButtons(CallbackInfo ci) {
      Screen self = this;
      this.addDrawableChild(ButtonWidget.builder(Text.literal("ALICE"), button -> ClickGuiKey.open()).dimensions(4, 4, 50, 20).build());
      this.addDrawableChild(
         ButtonWidget.builder(Text.literal("HUD editor"), button -> MinecraftClient.getInstance().setScreen(new HudEditorScreen(self)))
            .dimensions(58, 4, 70, 20)
            .build()
      );
   }
}
