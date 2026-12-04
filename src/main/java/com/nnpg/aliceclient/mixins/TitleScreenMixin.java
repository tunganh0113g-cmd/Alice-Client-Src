package com.nnpg.aliceclient.mixins;

import com.nnpg.aliceclient.gui.ClickGuiKey;
import com.nnpg.aliceclient.gui.screens.menu.AccessScreen;
import com.nnpg.aliceclient.gui.screens.menu.AccountsScreen;
import com.nnpg.aliceclient.gui.screens.menu.ProxiesScreen;
import com.nnpg.aliceclient.gui.theme.GuiThemes;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.TitleScreen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(TitleScreen.class)
public abstract class TitleScreenMixin extends Screen {
   protected TitleScreenMixin(Text title) {
      super(title);
   }

   @Inject(method = "init", at = @At("TAIL"))
   private void aliceclient$addAliceButtons(CallbackInfo ci) {
      Screen self = this;
      this.addDrawableChild(ButtonWidget.builder(Text.literal("ALICE"), button -> ClickGuiKey.open()).dimensions(4, 4, 50, 20).build());
      this.addDrawableChild(
         ButtonWidget.builder(Text.literal("Accounts"), button -> MinecraftClient.getInstance().setScreen(new AccountsScreen(self, GuiThemes.current())))
            .dimensions(58, 4, 64, 20)
            .build()
      );
      this.addDrawableChild(
         ButtonWidget.builder(Text.literal("Proxies"), button -> MinecraftClient.getInstance().setScreen(new ProxiesScreen(self, GuiThemes.current())))
            .dimensions(126, 4, 60, 20)
            .build()
      );
      this.addDrawableChild(
         ButtonWidget.builder(Text.literal("Access"), button -> MinecraftClient.getInstance().setScreen(new AccessScreen(self)))
            .dimensions(4, 28, 64, 20)
            .build()
      );
   }
}
