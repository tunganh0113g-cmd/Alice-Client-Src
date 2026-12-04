package com.nnpg.aliceclient.mixins;

import com.nnpg.aliceclient.bridge.AutoReconnectBridge;
import net.minecraft.client.gui.screen.DisconnectedScreen;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.client.gui.widget.DirectionalLayoutWidget;
import net.minecraft.text.Text;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(DisconnectedScreen.class)
public abstract class AutoReconnectDisconnectedScreenMixin extends Screen {
   @Shadow
   @Final
   private DirectionalLayoutWidget grid;

   protected AutoReconnectDisconnectedScreenMixin(Text title) {
      super(title);
   }

   @Inject(method = "init", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/widget/DirectionalLayoutWidget;refreshPositions()V"))
   private void aliceclient$addAutoReconnectButtons(CallbackInfo ci) {
      ButtonWidget reconnect = ButtonWidget.builder(Text.literal("Reconnect"), button -> AutoReconnectBridge.reconnect()).width(200).build();
      ButtonWidget toggle = ButtonWidget.builder(Text.literal("Toggle Auto Reconnect"), button -> AutoReconnectBridge.toggle()).width(200).build();
      AutoReconnectBridge.screenShown(this, label -> reconnect.setMessage(Text.literal(label)));
      if (AutoReconnectBridge.showButtons()) {
         this.grid.add(reconnect);
         this.grid.add(toggle);
      }
   }
}
