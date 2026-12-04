package com.nnpg.aliceclient.bridge;

import com.nnpg.aliceclient.core.module.AttachmentScope;
import com.nnpg.aliceclient.core.module.Module;
import com.nnpg.aliceclient.utils.ReportOnce;
public final class BaseDiggerBridge {
   private static volatile AttachmentScope.Reference<Module> activeOwner;
private BaseDiggerBridge() {
   }

   public static void install(AttachmentScope.Reference<Module> var0) {
      if (var0 != null) {
         activeOwner = var0;
      }
   }

   public static void clear(AttachmentScope.Reference<Module> var0) {
      if (var0 != null && activeOwner == var0) {
         activeOwner = null;
      }
   }

   public static boolean blocksHeldMining() {
      AttachmentScope.Reference var0 = activeOwner;
      if ((var0 == null ? null : (Module)var0.get()) instanceof BaseDiggerBridge.Owner var2) {
         try {
            return var2.blocksHeldMining();
         } catch (RuntimeException | LinkageError var4) {
            ReportOnce.report("BaseDigger bridge blocksHeldMining", var4);
            return false;
         }
      } else {
         return false;
      }
   }

public interface Owner {
      boolean blocksHeldMining();
   }
}
