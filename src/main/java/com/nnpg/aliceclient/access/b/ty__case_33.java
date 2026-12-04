package com.nnpg.aliceclient.access.b;

import java.io.ByteArrayOutputStream;
import java.net.http.HttpResponse.BodySubscriber;
import java.nio.ByteBuffer;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionStage;
import java.util.concurrent.Flow.Subscription;

public final class ty implements BodySubscriber<byte[]> {
   private final CompletableFuture<byte[]> a = new CompletableFuture<>();
   private final ByteArrayOutputStream b = new ByteArrayOutputStream();
   private final int c;
   private final gi d;
   private Subscription e;
   private boolean f;
public ty(int var1, gi var2) {
      this.c = var1;
      this.d = var2;
   }

   @Override
   public CompletionStage<byte[]> getBody() {
      return this.a;
   }

   @Override
   public void onSubscribe(Subscription var1) {
      this.e = var1;
      var1.request(Long.parseUnsignedLong("20mmtt1djqscd", 32) ^ 6891952289704218226L);
   }

   public void a(List<ByteBuffer> var1) {
      int var9 = 654550201;
      var9 = cl.f(var9, -979623655);

      while (true) {
         switch (var9) {
            case -920501028:
               eM.d(
                  Double.longBitsToDouble(Long.parseUnsignedLong("ri8edtfgbi95", 32) ^ 993341064310278437L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("34a1d2afq8dv0", 32) ^ -8230278761008580640L)
               );
               ua.o(
                  Double.longBitsToDouble(Long.parseUnsignedLong("5ug51qqfirhjb", 32) ^ 2251977756850898539L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("cvl93k6s3m4f3", 32) ^ 8080904283873808867L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("b2jqk2fq2l380", 32) ^ -1058534942731236096L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("c64eru95cou30", 32) ^ -220153073080960928L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("favr8qtrrrgui", 32) ^ -3846240282114931758L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("ccms070i3p8d0", 32) ^ -456129958633496160L)
               );
               return;
            case -920501027:
            default:
               if (this.f) {
                  var9 = -1851058072;
                  var9 = cl.c(var9, 497563036);
               } else {
                  var9 = (-195855489) / 6 / 3 / 7
                     - 918946617;
               }
               break;
            case -920501026:
               return;
            case -920501025:
               int var2 = this.c + 1;
               Iterator var3 = var1.iterator();
               var9 = 440537910 / (9) - (244304882);

               label46:
               while (true) {
                  ByteBuffer var4;
                  int var5;
                  switch (var9) {
                     case -195356229:
                        return;
                     case -195356228:
                        kF.e(
                           Float.intBitsToFloat(1065353216), Float.intBitsToFloat(-1082130432), -7681
                        );
                        eH.L(0);
                        var9 = Math.max(
                              (-224544412 + (1116069115) ^ -1179055042)
                                 - (-429771540),
                              704586929
                           )
                           ^ 1546859317;
                        continue;
                     case -195356227:
                        var4 = (ByteBuffer)var3.next();
                        var5 = Math.min(var4.remaining(), var2 - this.b.size());
                        if (var5 > 0) {
                           var9 = (-752243959) - (-899217117) + -1236339779 + -1542295367;
                        } else {
                           var9 = Math.max(-650834548, 268232919)
                                 - -867866230
                                 + 1528109764
                              ^ -35087281;
                        }
                        break;
                     case -195356226:
                     default:
                        if (var3.hasNext()) {
                           var9 = (778643627) * (-1810744769) - (46311000);
                        } else {
                           var9 = 2129996838
                              - (-1685890534)
                              - -283723695;
                        }
                        continue;
                  }

                  while (true) {
                     switch (var9) {
                        case 1663305308:
                        default:
                           byte[] var6 = new byte[var5];
                           var4.get(var6);
                           this.b.write(var6, 0, var5);
                           long var7 = this.b.size();
                           rD.b(() -> this.d.onBytes(var7));
                           var9 = Math.max(-650834548, 268232919)
                                 - (-867866230)
                                 + 1528109764
                              ^ -35087281;
                           break;
                        case 1663305309:
                           this.f = (boolean)(1);
                           this.e.cancel();
                           this.a.complete(this.b.toByteArray());
                           return;
                        case 1663305310:
                           if (this.b.size() >= var2) {
                              var9 = -290393331;
                              var9 = cl.e(var9, -951320770);
                           } else {
                              var9 = -2036593400;
                              var9 = cl.d(var9, 2064862611);
                           }
                           break;
                        case 1663305311:
                           return;
                        case 1663305312:
                           var9 = 440537910 / 9
                              - 244304882;
                           continue label46;
                     }
                  }
               }
         }
      }
   }

   @Override
   public void onError(Throwable var1) {
      this.f = (boolean)(1);
      this.a.completeExceptionally(var1);
   }

   @Override
   public void onComplete() {
      int var1 = 446624949;
      var1 = cl.b(var1, -1009031222);

      while (true) {
         switch (var1) {
            case -535172468:
            default:
               if (this.f) {
                  var1 = -562152911 + -1654392539 - (208154278) ^ -1889276353;
               } else {
                  var1 = 992697909;
                  var1 = cl.a(var1, 1456799732);
               }
               break;
            case -535172467:
               py.r(
                  (boolean)((int)1145799220L ^ true),
                  (boolean)(1),
                  Long.parseUnsignedLong("4rs3cdnven1tj", 32) ^ 5616107955015092147L,
                  Long.parseUnsignedLong("ui6n5t3tpp92", 32) ^ -1101366706961179938L,
                  14,
                  5131
               );
               var1 = (-1816287846)
                  - (-1861665475)
                  + (-113217054)
                  - (382496904)
                  - (-374039971);
               break;
            case -535172466:
               this.f = (boolean)(1);
               this.a.complete(this.b.toByteArray());
               return;
            case -535172465:
               return;
         }
      }
   }

}
