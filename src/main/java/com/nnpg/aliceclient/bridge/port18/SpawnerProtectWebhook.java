package com.nnpg.aliceclient.bridge.port18;

import com.nnpg.aliceclient.core.module.AttachmentScope;
import com.nnpg.aliceclient.utils.ReportOnce;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpRequest.BodyPublishers;
import java.net.http.HttpResponse.BodyHandlers;
public final class SpawnerProtectWebhook implements Runnable {
   private static final SpawnerProtectWebhook.Transport HTTP = (var0, var1) -> {
      HttpClient var2 = HttpClient.newHttpClient();
      HttpRequest var3 = HttpRequest.newBuilder()
         .uri(URI.create(var0))
         .header("Content-Type", "application/json")
         .POST(BodyPublishers.ofString(var1))
         .build();
      return var2.send(var3, BodyHandlers.ofString()).statusCode();
   };
   private final String url;
   private final String body;
   private final AttachmentScope scope;
   private final AttachmentScope.Reference<SpawnerProtectContract.WebhookCallback> callback;
   private final SpawnerProtectWebhook.Transport transport;
public SpawnerProtectWebhook(
      String var1,
      String var2,
      AttachmentScope var3,
      AttachmentScope.Reference<SpawnerProtectContract.WebhookCallback> var4,
      SpawnerProtectWebhook.Transport var5
   ) {
      this.url = var1;
      this.body = var2;
      this.scope = var3;
      this.callback = var4;
      this.transport = var5;
   }

   public static void start(String var0, String var1, AttachmentScope var2, AttachmentScope.Reference<SpawnerProtectContract.WebhookCallback> var3) {
      pp$97a6c48a$start(var0, var1, var2, var3, HTTP);
   }

   public static Thread pp$97a6c48a$start(
      String var0,
      String var1,
      AttachmentScope var2,
      AttachmentScope.Reference<SpawnerProtectContract.WebhookCallback> var3,
      SpawnerProtectWebhook.Transport var4
   ) {
      Thread var5 = pp$97a6c48a$unstarted(var0, var1, var2, var3, var4);
      var5.start();
      return var5;
   }

   public static Thread pp$97a6c48a$unstarted(
      String var0,
      String var1,
      AttachmentScope var2,
      AttachmentScope.Reference<SpawnerProtectContract.WebhookCallback> var3,
      SpawnerProtectWebhook.Transport var4
   ) {
      Thread var5 = Thread.ofPlatform()
         .inheritInheritableThreadLocals(false)
         .daemon(Thread.currentThread().isDaemon())
         .priority(Thread.currentThread().getPriority())
         .unstarted(new SpawnerProtectWebhook(var0, var1, var2, var3, var4));
      var5.setContextClassLoader(SpawnerProtectWebhook.class.getClassLoader());
      return var5;
   }

   @Override
   public void run() {
      try {
         int var9 = this.transport.send(this.url, this.body);
         synchronized (this.scope) {
            SpawnerProtectContract.WebhookCallback var11 = this.callback.get();
            if (var11 != null) {
               var11.webhookResult(var9, null);
            }
         }
      } catch (Exception var8) {
         Exception var1 = var8;
         ReportOnce.report("SpawnerProtect webhook", var8);
         synchronized (this.scope) {
            SpawnerProtectContract.WebhookCallback var3 = this.callback.get();
            if (var3 != null) {
               var3.webhookResult(0, var1);
            }
         }
      }
   }

   static {
      _xVaPpFgZJI1PbWl/* $VF was: 0xVaPpFgZJI1PbWl */();
   }

@GeneratedMethod
   private static void _xVaPpFgZJI1PbWl/* $VF was: 0xVaPpFgZJI1PbWl */() {
      "application/json" = rGSj5E7CrOoEMq4l(
         new char[]{'Ʃ', '\ue37d', '\ueae6', '᠋', '僅', '꾆', '鳟', 'Ὃ', '畀', '驖', '௴', '㸐', 'ᦖ', '瑾', '☡', 'ᨡ'}, 43742L, -1699630498
      );
      "Content-Type" = rGSj5E7CrOoEMq4l(new char[]{'ѓ', '뵾', '蘽', '㾃', 'ᐑ', '\ue209', '遫', '륊', '㴈', '進', '䲚', '롪'}, 11241L, -410527152);
      "SpawnerProtect webhook" = rGSj5E7CrOoEMq4l(
         new char[]{'쫱', '\uf86d', '透', '东', '핪', '噀', '疬', 'ở', 'Ἥ', '혐', '큮', '⽾', '䪟', 'ᘫ', 'ⶮ', 'ᔈ', '\uf875', '鯳', '쬲', '侘', '칻', '\uf4b4'},
         33664L,
         545779867
      );
   }

   public interface Transport {
      int send(String var1, String var2) throws Exception;
   }
}
