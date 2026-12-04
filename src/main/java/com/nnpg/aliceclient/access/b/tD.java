package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.core.event.events.RenderAfterWorldEvent;
import java.net.Socket;
import java.security.GeneralSecurityException;
import java.security.KeyStore;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.util.Iterator;
import java.util.Set;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLEngine;
import javax.net.ssl.TrustManager;
import javax.net.ssl.TrustManagerFactory;
import javax.net.ssl.X509ExtendedTrustManager;

public final class tD extends X509ExtendedTrustManager {
   private static final String a;
   private final X509ExtendedTrustManager b;
   private final Set<vr> c;
private tD(X509ExtendedTrustManager var1, Set<vr> var2) {
      this.b = var1;
      this.c = var2;
   }

   public static SSLContext a(String... var0) throws GeneralSecurityException {
      return b(null, var0);
   }

   public static SSLContext b(KeyStore var0, String... var1) throws GeneralSecurityException {
      SSLContext var2 = SSLContext.getInstance("TLS");
      TrustManager[] var10002 = new TrustManager[1];
      var10002[0] = c(var0, var1);
      var2.init(null, var10002, null);
      return var2;
   }

   public static tD c(KeyStore var0, String... var1) throws GeneralSecurityException {
      int var10 = -1596318275;
      var10 = qK.n(var10, -92620680);

      while (true) {
         switch (var10) {
            case -233252229:
            default:
               Set var2 = vr.b(var1);
               TrustManagerFactory var3 = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
               var3.init(var0);
               X509ExtendedTrustManager var4 = null;
               TrustManager[] var5 = var3.getTrustManagers();
               int var6 = var5.length;
               int var7 = 0;
               var10 = 1643728343;
               var10 = qK.j(var10, 40959566);

               label55:
               while (true) {
                  label50: {
                     TrustManager var8;
                     switch (var10) {
                        case 1550087820:
                        default:
                           if (var7 < var6) {
                              var10 = (439241070) - (815795524) + (1926642276);
                              continue;
                           }

                           var10 = (
                                    Math.max(1035823709 / 7, 1130336369)
                                       - (19175701)
                                 )
                                 / (3)
                              + -1017852759;
                           break label50;
                        case 1550087821:
                           throw null;
                        case 1550087822:
                           var8 = var5[var7];
                           if (var8 instanceof X509ExtendedTrustManager) {
                              var10 = 1469755052;
                              var10 = qK.k(var10, 1815221850);
                           } else {
                              var10 = 98252132
                                    / 15
                                    / (15)
                                 - (-571676473);
                           }
                     }

                     label49:
                     while (true) {
                        switch (var10) {
                           case 572113148:
                           default:
                              X509ExtendedTrustManager var9 = (X509ExtendedTrustManager)var8;
                              var4 = var9;
                              var10 = (
                                       Math.max((1035823709) / (7), 1130336369)
                                          - 19175701
                                    )
                                    / (3)
                                 + -1017852759;
                              break label49;
                           case 572113149:
                              var7++;
                              var10 = (1643728343) / (4) + 1139155735;
                              continue label55;
                           case 572113150:
                              lw.d(2);
                              var10 = Math.max(
                                    Math.max(-1010833194, -257943221) - (233812602),
                                    -1289486760
                                 )
                                 ^ 1618146033
                                 ^ -1351241556;
                        }
                     }
                  }

                  while (true) {
                     switch (var10) {
                        case -647465873:
                           RenderAfterWorldEvent.get();
                           var10 = -513256074;
                           var10 = qK.i(var10, -988815608);
                           break;
                        case -647465872:
                           return new tD(var4, var2);
                        case -647465871:
                           throw new GeneralSecurityException("No X509 trust manager is available");
                        case -647465870:
                        default:
                           if (var4 == null) {
                              var10 = 1866644530;
                              var10 = qK.m(var10, 996514377);
                           } else {
                              var10 = -34923066;
                              var10 = qK.l(var10, 1825339036);
                           }
                     }
                  }
               }
            case -233252228:
               sC.k();
               var10 = ((-1895653277) / 9 ^ 1056696445)
                  + (-2024738608)
                  + (-719599040);
         }
      }
   }

   @Override
   public void checkClientTrusted(X509Certificate[] var1, String var2) throws CertificateException {
      this.b.checkClientTrusted(var1, var2);
   }

   @Override
   public void checkClientTrusted(X509Certificate[] var1, String var2, Socket var3) throws CertificateException {
      this.b.checkClientTrusted(var1, var2, var3);
   }

   @Override
   public void checkClientTrusted(X509Certificate[] var1, String var2, SSLEngine var3) throws CertificateException {
      this.b.checkClientTrusted(var1, var2, var3);
   }

   @Override
   public void checkServerTrusted(X509Certificate[] var1, String var2) throws CertificateException {
      X509Certificate var3 = d(var1);
      this.b.checkServerTrusted(var1, var2);
      this.e(var3);
   }

   @Override
   public void checkServerTrusted(X509Certificate[] var1, String var2, Socket var3) throws CertificateException {
      X509Certificate var4 = d(var1);
      this.b.checkServerTrusted(var1, var2, var3);
      this.e(var4);
   }

   @Override
   public void checkServerTrusted(X509Certificate[] var1, String var2, SSLEngine var3) throws CertificateException {
      X509Certificate var4 = d(var1);
      this.b.checkServerTrusted(var1, var2, var3);
      this.e(var4);
   }

   @Override
   public X509Certificate[] getAcceptedIssuers() {
      return this.b.getAcceptedIssuers();
   }

   private static X509Certificate d(X509Certificate[] var0) throws CertificateException {
      int var1 = -797395162;
      var1 = qK.d(var1, 962748709);

      while (true) {
         switch (var1) {
            case -45473925:
               return var0[0];
            case -45473924:
               throw null;
            case -45473923:
            default:
               if (var0 != null) {
                  var1 = (-949036530 + 865913874 + -1782665696) * -957261237
                     + 1693783881
                     + (992991606);
               } else {
                  var1 = 2023099065;
                  var1 = qK.a(var1, -1391411738);
               }
               break;
            case -45473922:
               if (var0[0] == null) {
                  var1 = 2023099065;
                  var1 = qK.c(var1, -834113526);
               } else {
                  var1 = -979802008 - (754337833) + 1688665916;
               }
               break;
            case -45473921:
               if (var0.length != 0) {
                  var1 = (1251790992) / 4 - (358421670);
               } else {
                  var1 = 2023099065;
                  var1 = qK.b(var1, -253985995);
               }
               break;
            case -45473920:
               throw new CertificateException("Server certificate does not match any pinned TLS key");
         }
      }
   }

   private void e(X509Certificate var1) throws CertificateException {
      int var5 = 1258239303;
      var5 = qK.h(var5, 367766046);
      switch (var5) {
         case 444237763:
         default:
            byte[] var2;
            try {
               var2 = MessageDigest.getInstance("SHA-256").digest(var1.getPublicKey().getEncoded());
            } catch (NoSuchAlgorithmException var6) {
               var5 = Math.max(
                        (-1085353785) + -1440247671 - (-1105951392), 244975778
                     )
                     * (-2016574617)
                  - 860703905;

               while (true) {
                  switch (var5) {
                     case -690941299:
                     default:
                        throw new CertificateException("Server certificate does not match any pinned TLS key", var6);
                     case -690941298:
                        pq.f(
                           0,
                           2,
                           0,
                           1,
                           1,
                           2,
                           Float.intBitsToFloat(1056964608)
                        );
                        ei.d(
                           Double.longBitsToDouble(Long.parseUnsignedLong("c2etb13alehq2", 32) ^ -86787713376237758L),
                           Float.intBitsToFloat(-1082130432),
                           Float.intBitsToFloat(-1082130432),
                           Double.longBitsToDouble(Long.parseUnsignedLong("c4qcca40tqtku", 32) ^ -4437861678245382498L)
                        );
                        var5 = Math.max(
                              Math.max(
                                 Math.max(Math.max(-997949298, -774178386), 1104841882),
                                 -1468798073
                              ),
                              -986056447
                           )
                           + 1857957503;
                  }
               }
            }

            var5 = -1540455305 * 1285280031 + -1264175075;

            label66:
            while (true) {
               switch (var5) {
                  case 410675588:
                     ct.x(10, 6, 0);
                     ey.n(
                        2,
                        0,
                        -1,
                        -1,
                        Float.intBitsToFloat(1073741824),
                        1,
                        64,
                        2
                     );
                  case 410675589:
                     break label66;
                  case 410675590:
                  default:
                     var5 = Math.max(
                              822531149 * 2134669061 * 1410894911,
                              -1453756917
                           )
                           / (6)
                        + 499490703;
               }
            }

            Iterator var3 = this.c.iterator();
            var5 = (
                  2049701596 - -533898308
                     ^ -436593314
                     ^ 2137950276
                     ^ -1907085080
               )
               - (145108156);

            label61:
            while (true) {
               switch (var5) {
                  case -2070408681:
                     gQ.l();
                  case -2070408682:
                  default:
                     if (var3.hasNext()) {
                        var5 = ((1486442872) * 1827806799 + (-1467144971))
                              / 9
                              / 2
                           + (-1976129127);
                     } else {
                        var5 = -1695534999;
                        var5 = qK.e(var5, -1430158476);
                     }
                     continue;
                  case -2070408680:
                     throw new CertificateException("Server certificate does not match any pinned TLS key");
                  case -2070408679:
               }

               vr var4 = (vr)var3.next();
               if (var4.c(var2)) {
                  var5 = 693522827;
                  var5 = qK.g(var5, -512907703);
               } else {
                  var5 = 1200312687;
                  var5 = qK.f(var5, -1517816362);
               }

               switch (var5) {
                  case 1107715912:
                     break label61;
                  case 1107715913:
                     var5 = (
                           (2049701596) - (-533898308)
                              ^ -436593314
                              ^ 2137950276
                              ^ -1907085080
                        )
                        - 145108156;
                     break;
                  case 1107715914:
                  default:
                     return;
               }
            }
         case 444237764:
      }

      vl.d(
         Float.intBitsToFloat(-1090519040),
         Float.intBitsToFloat(1092616192),
         Float.intBitsToFloat(1073741824),
         Float.intBitsToFloat(1120403456)
      );
      nd.f(Long.parseUnsignedLong("cmutss89cbaud", 32) ^ -3784223382711194673L);
   }

   static {
      String[] var10000 = new String[1];
      _u("؆Ӥӟݽޯۑٷ֓߇\u0604܂ݺٿ֣հӽٜݜѱߐԸՓЦؖ߄߮ԉ݆މڏ\u070eߓܰیعדݺ\u05fbޙӓ۳ݼܻіСՌ֠֍\u05c9ܬݞ\u07b9ҁ", var10000, 0, 1, 271352821);
      _s = var10000;
      a = _s[0];
}

}
