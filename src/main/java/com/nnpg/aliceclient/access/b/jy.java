package com.nnpg.aliceclient.access.b;

public interface jy {
   void onLeaseRenewed(aj var1);

   void onSessionLost(String var1);

   void onLicenseTerminated(String var1);

   default void onHeartbeatDegraded(String var1) {
   }
}
