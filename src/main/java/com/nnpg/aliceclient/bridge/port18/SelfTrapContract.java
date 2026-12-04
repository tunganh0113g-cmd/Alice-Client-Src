package com.nnpg.aliceclient.bridge.port18;

import com.nnpg.aliceclient.core.module.AttachmentScope;
import com.nnpg.aliceclient.core.module.Module;
import java.util.List;
import net.minecraft.util.math.BlockPos;

public final class SelfTrapContract {
   public static final int PRIORITY = 2147483644;

   public static Runnable spawnTask(AttachmentScope.Reference<Module> var0, double var1, double var3, double var5, int var7, List<BlockPos> var8) {
      return new SelfTrapContract.SpawnTask(var0, var1, var3, var5, var7, List.copyOf(var8));
   }

   private SelfTrapContract() {
   }

   public interface SpawnHandler {
      void selfTrapSpawn(double var1, double var3, double var5, int var7, List<BlockPos> var8);
   }

   private record SpawnTask(AttachmentScope.Reference<Module> owner, double x, double y, double z, int entityId, List<BlockPos> snapshot) implements Runnable {
      @Override
      public void run() {
         Module var1 = this.owner.get();
         if (var1 instanceof SelfTrapContract.SpawnHandler var2) {
            var2.selfTrapSpawn(this.x, this.y, this.z, this.entityId, this.snapshot);
         }
      }
   }
}
