package com.nnpg.aliceclient.bridge.port18;

public interface SpawnerProtectContract {
   boolean isActive();

   String getInfoString();

   interface WebhookCallback {
      void webhookResult(int var1, Exception var2);
   }
}
