package com.nnpg.aliceclient.access.b;

import com.mojang.authlib.minecraft.UserApiService;
import com.nnpg.aliceclient.core.account.Account;
import com.nnpg.aliceclient.core.account.AccountType;
import com.nnpg.aliceclient.mixins.MinecraftClientAccessor;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.SocialInteractionsManager;
import net.minecraft.client.session.ProfileKeys;
import net.minecraft.client.session.Session;
import net.minecraft.client.session.report.AbuseReportContext;
import net.minecraft.client.session.report.ReporterEnvironment;
import net.minecraft.client.session.telemetry.TelemetryManager;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class rC {
   private static final Logger a = LoggerFactory.getLogger("ALICE Client/Accounts");
private rC() {
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static Session a(Account var0) {
      int var1 = 1395003036 * (-8436511) ^ -1411121006 ^ -1902910461;

      while (true) {
         switch (var1) {
            case -154164341:
               throw new MatchException(null, null);
            case -154164340:
               throw null;
            case -154164339:
            default:
               switch (<unrepresentable>.a[var0.getType().ordinal()]) {
                  case 1:
                     var1 = -1601976860;
                     var1 = iF.f(var1, 1158641219);
                     continue;
                  default:
                     var1 = 665153956;
                     var1 = iF.g(var1, 1414535068);
                     continue;
               }
            case -154164338:
               return new Session(var0.getName(), var0.getUuid(), "", Optional.empty(), Optional.empty());
         }
      }
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static UserApiService b(AccountType var0) {
      int var1 = 1194899875;
      var1 = iF.i(var1, -475531862);

      while (true) {
         switch (var1) {
            case -778387421:
               gp.a();
               aA.h(
                  1,
                  -2,
                  64,
                  0,
                  (boolean)((int)-871955800L ^ true),
                  Double.longBitsToDouble(Long.parseUnsignedLong("ejcsa7pmb63ut", 32) ^ 6215963911417696221L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("8lnlodcgksvc7", 32) ^ 5390448574268865927L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("81s8btcrnjvq5", 32) ^ -4683449032612643003L),
                  (boolean)((int)1910566761L ^ true)
               );
               var1 = 1151607425;
               var1 = iF.h(var1, 2144928077);
               break;
            case -778387420:
            default:
               switch (<unrepresentable>.a[var0.ordinal()]) {
                  case 1:
                     var1 = Math.max(
                           Math.max(-857139761, 1765895108) / 11
                              ^ 1030141232,
                           -2117147687
                        )
                        + -1666998329;
                     continue;
                  default:
                     var1 = 1374986462 + (192175179) + 1028543799
                        ^ 1261277766;
                     continue;
               }
            case -778387419:
               return UserApiService.OFFLINE;
            case -778387418:
               throw new MatchException(null, null);
         }
      }
   }

   public static boolean c(MinecraftClient var0, Account var1) {
      int var9 = -1588376006;
      var9 = iF.e(var9, 592894572);
      switch (var9) {
         case -1236716759:
            throw null;
         case -1236716758:
         default:
            Session var2 = a(var1);
            UserApiService var3 = b(var1.getType());
            var9 = -19752034;
            var9 = iF.a(var9, -586189709);
            switch (var9) {
               case -1084926249:
                  return (boolean)(1);
               case -1084926248:
               default:
                  SocialInteractionsManager var4;
                  AbuseReportContext var5;
                  TelemetryManager var6;
                  try {
                     var4 = new SocialInteractionsManager(var0, var3);
                     var5 = AbuseReportContext.create(ReporterEnvironment.ofIntegratedServer(), var3);
                     var6 = new TelemetryManager(var0, var3, var2);
                  } catch (RuntimeException var10) {
                     var9 = -384708441;
                     var9 = iF.d(var9, 314639187);
                     switch (var9) {
                        case 1717886687:
                        default:
                           break;
                        case 1717886688:
                           dq.a();
                     }

                     a.error("Could not build the session objects for {}; the session is unchanged", var1, var10);
                     return (boolean)((int)1176295616L ^ true);
                  }

                  var9 = 222513425;
                  var9 = iF.b(var9, -1458768293);

                  label54:
                  while (true) {
                     switch (var9) {
                        case -488212945:
                        default:
                           var9 = (583761152 + 612146572) / 6
                              + (-687530898);
                           break;
                        case -488212944:
                           break label54;
                        case -488212943:
                           hI.l(100);
                           break label54;
                     }
                  }

                  MinecraftClientAccessor var7 = (MinecraftClientAccessor)var0;
                  TelemetryManager var8 = var0.getTelemetryManager();
                  var7.aliceclient$setSession(var2);
                  var7.aliceclient$setUserApiService(var3);
                  var7.aliceclient$setUserPropertiesFuture(CompletableFuture.completedFuture(UserApiService.OFFLINE_PROPERTIES));
                  var7.aliceclient$setGameProfileFuture(CompletableFuture.completedFuture(null));
                  var7.aliceclient$setProfileKeys(ProfileKeys.MISSING);
                  var7.aliceclient$setSocialInteractionsManager(var4);
                  var7.aliceclient$setAbuseReportContext(var5);
                  var7.aliceclient$setTelemetryManager(var6);
                  if (var8 != null) {
                     var9 = Math.max(1763264113, -488188399) + (926878664);
                  } else {
                     var9 = Math.max(
                           (979854671) / (6) - -277282714, -1948723917
                        )
                        + -2045416346;
                  }

                  while (true) {
                     switch (var9) {
                        case -1604824521:
                           a.info("Session switched to {}", var1);
                           return (boolean)(1);
                        case -1604824520:
                           return (boolean)(1);
                        case -1604824519:
                        default:
                           var8.closvar9 = 979854671;
                           var9 = iF.c(var9, -39661908);
                     }
                  }
            }
      }
   }

}
