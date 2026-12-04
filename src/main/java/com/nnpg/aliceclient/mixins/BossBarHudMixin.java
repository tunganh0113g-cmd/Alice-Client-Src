package com.nnpg.aliceclient.mixins;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.nnpg.aliceclient.AliceClient;
import com.nnpg.aliceclient.core.event.events.RenderBossBarEvent;
import java.util.Iterator;
import net.minecraft.client.gui.hud.BossBarHud;
import net.minecraft.client.gui.hud.ClientBossBar;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(BossBarHud.class)
public abstract class BossBarHudMixin {
   @ModifyExpressionValue(method = "render", at = @At(value = "INVOKE", target = "Ljava/util/Collection;iterator()Ljava/util/Iterator;"))
   private Iterator<ClientBossBar> aliceclient$bossBars(Iterator<ClientBossBar> original) {
      return AliceClient.EVENT_BUS.post(RenderBossBarEvent.BossIterator.get(original)).iterator;
   }
}
