package com.nnpg.aliceclient.bridge;

import com.nnpg.aliceclient.core.module.AttachmentScope;
import com.nnpg.aliceclient.core.module.Module;
import java.util.Objects;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderContext;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderEvents;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderEvents.AfterEntities;
public final class SpawnerRenderBridge {
private SpawnerRenderBridge() {
   }

   public static void register(AttachmentScope.Reference<Module> var0) {
      Objects.requireNonNull(var0, "reference");
      WorldRenderEvents.AFTER_ENTITIES.register((AfterEntities)var1 -> {
         Module var2 = (Module)var0.get();
         if (var2 instanceof SpawnerRenderBridge.Owner var3) {
            var3.renderSpawner(var1);
         }
      });
   }

public interface Owner {
      void renderSpawner(WorldRenderContext var1);
   }
}
