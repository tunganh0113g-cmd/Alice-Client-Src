package com.nnpg.aliceclient.bridge;

import com.nnpg.aliceclient.core.module.AttachmentScope;
import java.util.Objects;
import java.util.function.BiConsumer;
import net.minecraft.client.network.ClientPlayNetworkHandler;
import net.minecraft.network.packet.Packet;
public final class MiningAckBridge {
   private static Object owner;
   private static BiConsumer<ClientPlayNetworkHandler, Packet<?>> listener;
   private static MiningAckBridge.ScopedRegistration scoped;
private MiningAckBridge() {
   }

   public static synchronized void install(Object var0, BiConsumer<ClientPlayNetworkHandler, Packet<?>> var1) {
      scoped = null;
      owner = var0;
      listener = var1;
   }

   public static synchronized Object installScoped(Object var0, BiConsumer<ClientPlayNetworkHandler, Packet<?>> var1, AttachmentScope var2) {
      Objects.requireNonNull(var0, "nextOwner");
      Objects.requireNonNull(var1, "nextListener");
      Objects.requireNonNull(var2, "scope");
      MiningAckBridge.ScopedRegistration var3 = new MiningAckBridge.ScopedRegistration(var2.retain(var0), var2.retain(var1));
      owner = null;
      listener = null;
      scoped = var3;
      return var3;
   }

   public static synchronized boolean releaseScoped(Object var0) {
      if (var0 != null && scoped == var0) {
         scoped = null;
         return true;
      } else {
         return false;
      }
   }

   public static synchronized void remove(Object var0) {
      if (scoped != null) {
         Object var1 = scoped.owner.get();
         if (var1 != null && var1 == var0) {
            scoped = null;
         }
      } else if (owner == var0) {
         owner = null;
         listener = null;
      }
   }

   public static void applied(ClientPlayNetworkHandler var0, Packet<?> var1) {
      BiConsumer var2;
      synchronized (MiningAckBridge.class) {
         var2 = scoped == null ? listener : scoped.listener.get();
      }

      if (var2 != null) {
         var2.accept(var0, var1);
      }
   }

private static final class ScopedRegistration {
      private final AttachmentScope.Reference<Object> owner;
      private final AttachmentScope.Reference<BiConsumer<ClientPlayNetworkHandler, Packet<?>>> listener;

      private ScopedRegistration(AttachmentScope.Reference<Object> var1, AttachmentScope.Reference<BiConsumer<ClientPlayNetworkHandler, Packet<?>>> var2) {
         this.owner = var1;
         this.listener = var2;
      }
   }
}
