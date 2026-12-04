package com.nnpg.aliceclient.bridge.port18;

import com.nnpg.aliceclient.core.module.AttachmentScope;
import com.nnpg.aliceclient.core.module.Module;

public final class AutoTotemContract {
   private static volatile AttachmentScope.Reference<AutoTotemContract.Provider> current;

   private AutoTotemContract() {
   }

   public static synchronized void install(AttachmentScope.Reference<AutoTotemContract.Provider> var0) {
      current = var0;
   }

   public static synchronized void clear(AttachmentScope.Reference<AutoTotemContract.Provider> var0) {
      if (current == var0) {
         current = null;
      }
   }

   private static AutoTotemContract.Provider provider() {
      AttachmentScope.Reference var0 = current;
      return var0 == null ? null : (AutoTotemContract.Provider)var0.get();
   }

   public static boolean ownsPriority() {
      AutoTotemContract.Provider var0 = provider();
      return var0 != null && var0.ownsPriority();
   }

   public static boolean needsOffhandRefill() {
      AutoTotemContract.Provider var0 = provider();
      return var0 != null && var0.needsOffhandRefill();
   }

   public static boolean wantsReserveRefill() {
      AutoTotemContract.Provider var0 = provider();
      return var0 != null && var0.wantsReserveRefill();
   }

   public static Module module() {
      AutoTotemContract.Provider var0 = provider();
      return var0 == null ? null : var0.module();
   }

   public interface Provider {
      boolean ownsPriority();

      boolean needsOffhandRefill();

      boolean wantsReserveRefill();

      Module module();
   }
}
