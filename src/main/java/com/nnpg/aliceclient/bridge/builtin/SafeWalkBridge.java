package com.nnpg.aliceclient.bridge.builtin;

public final class SafeWalkBridge {
   private static boolean preMove;

   private SafeWalkBridge() {
   }

   public static void beginMove() {
      preMove = true;
   }

   public static void beginAutoJump() {
      preMove = false;
   }

   public static void endMove() {
      preMove = false;
   }

   public static boolean inPreMove() {
      return preMove;
   }
}
