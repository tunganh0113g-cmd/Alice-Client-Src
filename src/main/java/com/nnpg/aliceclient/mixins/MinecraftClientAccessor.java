package com.nnpg.aliceclient.mixins;

import com.mojang.authlib.minecraft.UserApiService;
import com.mojang.authlib.minecraft.UserApiService.UserProperties;
import com.mojang.authlib.yggdrasil.ProfileResult;
import java.util.concurrent.CompletableFuture;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.SocialInteractionsManager;
import net.minecraft.client.session.ProfileKeys;
import net.minecraft.client.session.Session;
import net.minecraft.client.session.report.AbuseReportContext;
import net.minecraft.client.session.telemetry.TelemetryManager;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(MinecraftClient.class)
public interface MinecraftClientAccessor {
   @Mutable
   @Accessor("session")
   void aliceclient$setSession(Session var1);

   @Mutable
   @Accessor("userApiService")
   void aliceclient$setUserApiService(UserApiService var1);

   @Mutable
   @Accessor("userPropertiesFuture")
   void aliceclient$setUserPropertiesFuture(CompletableFuture<UserProperties> var1);

   @Mutable
   @Accessor("gameProfileFuture")
   void aliceclient$setGameProfileFuture(CompletableFuture<ProfileResult> var1);

   @Mutable
   @Accessor("profileKeys")
   void aliceclient$setProfileKeys(ProfileKeys var1);

   @Mutable
   @Accessor("socialInteractionsManager")
   void aliceclient$setSocialInteractionsManager(SocialInteractionsManager var1);

   @Mutable
   @Accessor("abuseReportContext")
   void aliceclient$setAbuseReportContext(AbuseReportContext var1);

   @Mutable
   @Accessor("telemetryManager")
   void aliceclient$setTelemetryManager(TelemetryManager var1);
}
