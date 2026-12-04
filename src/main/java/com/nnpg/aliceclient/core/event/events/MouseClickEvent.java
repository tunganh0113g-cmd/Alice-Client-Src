package com.nnpg.aliceclient.core.event.events;

import com.nnpg.aliceclient.core.event.Cancellable;
import com.nnpg.aliceclient.core.keybind.KeyAction;
import net.minecraft.client.gui.Click;
import net.minecraft.client.input.MouseInput;

public final class MouseClickEvent extends Cancellable {
   private static final MouseClickEvent INSTANCE = new MouseClickEvent();
   public Click click;
   public MouseInput input;
   public KeyAction action;

   private MouseClickEvent() {
   }

   public static MouseClickEvent get(Click var0, KeyAction var1) {
      INSTANCE.click = var0;
      INSTANCE.input = var0.buttonInfo();
      INSTANCE.action = var1;
      return INSTANCE;
   }

   public int button() {
      return this.input.button();
   }
}
