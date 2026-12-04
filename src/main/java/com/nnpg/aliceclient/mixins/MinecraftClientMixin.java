package com.nnpg.aliceclient.mixins;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.nnpg.aliceclient.AliceClient;
import com.nnpg.aliceclient.core.event.events.DoAttackEvent;
import com.nnpg.aliceclient.core.event.events.DoItemUseEvent;
import com.nnpg.aliceclient.core.event.events.OpenScreenEvent;
import com.nnpg.aliceclient.core.event.events.ResourcePacksReloadedEvent;
import com.nnpg.aliceclient.core.event.events.TickEvent;
import java.util.concurrent.CompletableFuture;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.util.profiler.Profiler;
import net.minecraft.util.profiler.Profilers;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(MinecraftClient.class)
public abstract class MinecraftClientMixin {
   @Inject(method = "tick", at = @At("HEAD"))
   private void aliceclient$preTick(CallbackInfo ci) {
      Profiler profiler = Profilers.get();
      profiler.push("aliceclient_pre_tick");
      AliceClient.EVENT_BUS.post(TickEvent.Pre.get());
      profiler.pop();
   }

   @Inject(method = "tick", at = @At("TAIL"))
   private void aliceclient$postTick(CallbackInfo ci) {
      Profiler profiler = Profilers.get();
      profiler.push("aliceclient_post_tick");
      AliceClient.EVENT_BUS.post(TickEvent.Post.get());
      profiler.pop();
   }

   @Inject(method = "disconnect(Lnet/minecraft/client/gui/screen/Screen;ZZ)V", at = @At("HEAD"))
   private void aliceclient$disconnect(Screen screen, boolean transferring, boolean stopSound, CallbackInfo ci) {
      AliceClient.GAME_SESSION.left();
   }

   @Inject(method = "enterReconfiguration", at = @At("HEAD"))
   private void aliceclient$enterReconfiguration(Screen screen, CallbackInfo ci) {
      AliceClient.GAME_SESSION.left();
   }

   @Inject(method = "doAttack", at = @At("HEAD"), cancellable = true)
   private void aliceclient$onDoAttack(CallbackInfoReturnable<Boolean> cir) {
      if (AliceClient.EVENT_BUS.post(DoAttackEvent.get()).isCancelled()) {
         cir.setReturnValue(false);
      }
   }

   @Inject(method = "doItemUse", at = @At(value = "INVOKE", target = "Lnet/minecraft/util/Hand;values()[Lnet/minecraft/util/Hand;"), cancellable = true)
   private void aliceclient$onDoItemUse(CallbackInfo ci) {
      if (AliceClient.EVENT_BUS.post(DoItemUseEvent.get()).isCancelled()) {
         ci.cancel();
      }
   }

   @ModifyReturnValue(method = "reloadResources(ZLnet/minecraft/client/MinecraftClient$LoadingContext;)Ljava/util/concurrent/CompletableFuture;", at = @At("RETURN"))
   private CompletableFuture<Void> aliceclient$onReloadResources(CompletableFuture<Void> original) {
      return original.thenRun(() -> AliceClient.EVENT_BUS.post(ResourcePacksReloadedEvent.get()));
   }

   @Inject(method = "setScreen", at = @At("HEAD"), cancellable = true)
   private void aliceclient$onSetScreen(Screen screen, CallbackInfo ci) {
      if (AliceClient.EVENT_BUS.post(OpenScreenEvent.get(screen)).isCancelled()) {
         ci.cancel();
      }
   }
}
