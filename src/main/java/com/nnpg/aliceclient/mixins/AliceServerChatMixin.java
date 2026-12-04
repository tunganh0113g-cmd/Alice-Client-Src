package com.nnpg.aliceclient.mixins;

import com.mojang.authlib.GameProfile;
import com.nnpg.aliceclient.bridge.AliceServerBridge;
import net.minecraft.client.network.message.MessageHandler;
import net.minecraft.network.message.SignedMessage;
import net.minecraft.network.message.MessageType.Parameters;
import net.minecraft.text.Text;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin(MessageHandler.class)
public abstract class AliceServerChatMixin {
   @ModifyVariable(method = "onProfilelessMessage", at = @At("HEAD"), argsOnly = true)
   private Parameters aliceclient$communityProfilelessSender(Parameters parameters) {
      Text decorated = AliceServerBridge.chat(null, parameters.name());
      return decorated == parameters.name() ? parameters : new Parameters(parameters.type(), decorated, parameters.targetName());
   }

   @ModifyVariable(method = "onChatMessage", at = @At("HEAD"), argsOnly = true)
   private Parameters aliceclient$communitySender(Parameters parameters, SignedMessage message, GameProfile sender, Parameters original) {
      Text decorated = AliceServerBridge.chat(sender.id(), parameters.name());
      return decorated == parameters.name() ? parameters : new Parameters(parameters.type(), decorated, parameters.targetName());
   }
}
