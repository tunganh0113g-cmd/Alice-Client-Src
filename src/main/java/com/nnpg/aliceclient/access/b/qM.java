package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.modules.autobuild.FluidWork;
import com.nnpg.aliceclient.utils.InvUtils;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.security.GeneralSecurityException;
import java.security.KeyPair;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.Signature;
import java.util.Base64;
import java.util.Objects;

public final class qM {
   private static final byte[] a = "alice-installation-key-match".getBytes(StandardCharsets.US_ASCII);
   private final PrivateKey b;
   private final PublicKey c;
private qM(PrivateKey var1, PublicKey var2) {
      this.b = Objects.requireNonNull(var1, "privateKey");
      this.c = Objects.requireNonNull(var2, "publicKey");
   }

   public static qM a() throws GeneralSecurityException {
      KeyPair var0 = nA.a();
      return new qM(var0.getPrivate(), var0.getPublic());
   }

   public static qM b(String var0, String var1) throws GeneralSecurityException {
      int var7 = -1835967863;
      var7 = qe.l(var7, 566906026);

      while (true) {
         switch (var7) {
            case -966390176:
            default:
               if (var0 != null) {
                  var7 = 2055959110;
                  var7 = qe.f(var7, 1134130166);
               } else {
                  var7 = 2129647208;
                  var7 = qe.e(var7, -1625575479);
               }
               break;
            case -966390174:
               throw new GeneralSecurityException("Incomplete installation key");
            case -966390173:
               jn.w(Long.parseUnsignedLong("23kh9vp6d47s4", 32) ^ 2437056520548130692L, Long.parseUnsignedLong("bvdgk4bovlspn", 32) ^ -4632493026382777547L);
            case -966390175:
               PrivateKey var2;
               PublicKey var3;
               try {
                  var2 = nA.d(var0);
                  var3 = nA.e(var1);
               } catch (IllegalArgumentException var8) {
                  var7 = 1320636096;
                  var7 = qe.k(var7, 203863984);
                  switch (var7) {
                     case -849941425:
                     default:
                        throw new GeneralSecurityException("Malformed installation key", var8);
                     case -849941424:
                        cb.a(Double.longBitsToDouble(Long.parseUnsignedLong("6st22c6lnnvtb", 32) ^ 5873892801254260651L));
                        return null;
                  }
               }

               var7 = 1442315852;
               var7 = qe.h(var7, 1235366764);

               while (true) {
                  switch (var7) {
                     case 843368931:
                     default:
                        var7 = 1328519603;
                        var7 = qe.i(var7, -2072381183);
                        break;
                     case 843368932:
                        qM var4 = new qM(var2, var3);
                        String var5 = nA.j(var2, new String(a, StandardCharsets.US_ASCII));
                        byte[] var6 = Base64.getUrlDecoder().decode(var5);
                        if (!nA.i(var3, a, var6)) {
                           var7 = -97230901;
                           var7 = qe.j(var7, -691513928);
                        } else {
                           var7 = Math.max(
                                 -1719321875 / 5 + -777253057,
                                 278894298
                              )
                              + 256880523
                              + 814691962;
                        }

                        switch (var7) {
                           case 1350466781:
                           default:
                              throw new GeneralSecurityException("Installation key halves do not match");
                           case 1350466782:
                              hu.b();
                              eT.c(1000, -1);
                              return a();
                           case 1350466783:
                              return var4;
                        }
                     case 843368933:
                        FluidWork.setSupplyShortage((boolean)(1), (boolean)(0));
                        fH.m(0, 7, 10);
                        return a();
                  }
               }
            case -966390172:
               if (var1 == null) {
                  var7 = 2129647208;
                  var7 = qe.g(var7, -695950968);
               } else {
                  var7 = Math.max(
                           Math.max(1248428302, 596810227) + -1082145163,
                           960330260
                        )
                        * (1846130303)
                     - 915913099;
               }
         }
      }
   }

   public static qM c(od var0) throws IOException, GeneralSecurityException {
      Objects.requireNonNull(var0, "store");
      qM[] var1 = new qM[1];
      var0.c(var1x -> {
         if (var1x != null) {
            try {
               var1[0] = b(var1x.a, var1x.b);
               return null;
            } catch (GeneralSecurityException var4) {
            }
         }

         qM var2 = a();
         gE var3 = new gE();
         var3.a = var2.e();
         var3.b = var2.d();
         if (var1x != null) {
            var3.k = var1x.k;
         }

         var1[0] = var2;
         return var3;
      });
      return var1[0];
   }

   public String d() {
      return nA.o(this.c.getEncoded());
   }

   public String e() {
      return nA.o(this.b.getEncoded());
   }

   public String f() throws GeneralSecurityException {
      return nA.m(this.c.getEncoded());
   }

   public String g(byte[] var1) throws GeneralSecurityException {
      int var3 = -219870049;
      var3 = qe.d(var3, -1094979140);

      while (true) {
         switch (var3) {
            case 108894247:
            default:
               Objects.requireNonNull(var1, "canonical");
               if (var1.length != 0) {
                  var3 = -1256587022;
                  var3 = qe.b(var3, 816596911);
               } else {
                  var3 = 820799772;
                  var3 = qe.a(var3, -49776509);
               }
               break;
            case 108894248:
               InvUtils.dropOne();
            case 108894249:
               if (var1.length > (65536)) {
                  var3 = (820799772) / (10) + 1473686332 - (1446872058);
               } else {
                  var3 = 394964656;
                  var3 = qe.c(var3, -787207233);
               }
               break;
            case 108894250:
               Signature var2 = Signature.getInstance("Ed25519");
               var2.initSign(this.b);
               var2.update(var1);
               return Base64.getUrlEncoder().withoutPadding().encodeToString(var2.sign());
            case 108894251:
               throw new GeneralSecurityException("Invalid canonical size");
         }
      }
   }

   public String h(String var1) throws GeneralSecurityException {
      Objects.requireNonNull(var1, "canonical");
      return nA.j(this.b, var1);
   }

}
