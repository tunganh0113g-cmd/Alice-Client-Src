package com.nnpg.aliceclient.access.b;

import java.util.function.Predicate;
import net.minecraft.util.math.BlockPos;

public record cO(
   int maxDrop, int preferredY, boolean allowPillar, boolean allowBreak, int breakBudget, Predicate<BlockPos> breakable, int nodeBudget, long timeBudgetNanos
) {
   private final int a;
   private final int b;
   private final boolean c;
   private final boolean d;
   private final int e;
   private final Predicate<BlockPos> f;
   private final int g;
   private final long h;

   public cO(
      int maxDrop,
      int preferredY,
      boolean allowPillar,
      boolean allowBreak,
      int breakBudget,
      Predicate<BlockPos> breakable,
      int nodeBudget,
      long timeBudgetNanos
   ) {
      this.a = maxDrop;
      this.b = preferredY;
      this.c = allowPillar;
      this.d = allowBreak;
      this.e = breakBudget;
      this.f = breakable;
      this.g = nodeBudget;
      this.h = timeBudgetNanos;
   }
}
