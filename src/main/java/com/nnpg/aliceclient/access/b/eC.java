package com.nnpg.aliceclient.access.b;

import java.lang.ref.WeakReference;
import net.minecraft.client.network.ClientPlayerEntity;

public record eC(WeakReference<ClientPlayerEntity> player, WeakReference<dN> owner) {
   private final WeakReference<ClientPlayerEntity> a;
   private final WeakReference<dN> b;

   private eC(WeakReference<ClientPlayerEntity> player, WeakReference<dN> owner) {
      this.a = player;
      this.b = owner;
   }
}
