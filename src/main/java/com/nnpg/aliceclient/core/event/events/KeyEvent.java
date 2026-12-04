package com.nnpg.aliceclient.core.event.events;

import com.nnpg.aliceclient.core.event.Cancellable;
import com.nnpg.aliceclient.core.keybind.KeyAction;
import net.minecraft.client.input.KeyInput;

public final class KeyEvent extends Cancellable {
   private static final KeyEvent INSTANCE = new KeyEvent();
   public KeyInput input;
   public KeyAction action;

   private KeyEvent() {
   }

   public static KeyEvent get(KeyInput var0, KeyAction var1) {
      INSTANCE.input = var0;
      INSTANCE.action = var1;
      return INSTANCE;
   }

   public int key() {
      return this.input.key();
   }

   public int modifiers() {
      return this.input.modifiers();
   }
}
