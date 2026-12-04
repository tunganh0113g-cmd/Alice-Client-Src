package com.nnpg.aliceclient.render;

import net.minecraft.util.math.Direction;

public final class Dir {
   public static final int UP = 1;
   public static final int DOWN = 2;
   public static final int NORTH = 4;
   public static final int SOUTH = 8;
   public static final int WEST = 16;
   public static final int EAST = 32;

   private Dir() {
   }

   public static int get(Direction var0) {
      return switch (var0) {
         case UP -> 1;
         case DOWN -> 2;
         case NORTH -> 4;
         case SOUTH -> 8;
         case WEST -> 16;
         case EAST -> 32;
         default -> throw new MatchException(null, null);
      };
   }

   public static boolean is(int var0, int var1) {
      return (var0 & var1) != 0;
   }

   public static boolean isNot(int var0, int var1) {
      return (var0 & var1) == 0;
   }
}
