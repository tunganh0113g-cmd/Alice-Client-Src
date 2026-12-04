package com.nnpg.aliceclient.core.keybind;

public enum KeyAction {
   Press,
   Repeat,
   Release;

public static KeyAction get(int var0) {
      return switch (var0) {
         case 0 -> Release;
         case 2 -> Repeat;
         default -> Press;
      };
   }

}
