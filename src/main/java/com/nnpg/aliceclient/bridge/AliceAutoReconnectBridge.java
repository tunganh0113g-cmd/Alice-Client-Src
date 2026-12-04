package com.nnpg.aliceclient.bridge;

import com.nnpg.aliceclient.core.module.Modules;

public final class AliceAutoReconnectBridge {
   private AliceAutoReconnectBridge() {
   }

   public static AliceAutoReconnectBridge.Flow current() {
      return Modules.get().contract(AliceAutoReconnectBridge.Flow.class);
   }

   public interface Flow {
      boolean isActive();

      void toggle();

      boolean isInLoginFlow();

      boolean isIdle();

      boolean hasLoginPassword();

      String getStateLabel();

      String getInfoString();
   }
}
