package com.nnpg.aliceclient.access.b;

import java.util.List;
import net.minecraft.util.math.BlockPos;

public record co(List<sv> moves, double cost, boolean complete, int expanded, cW stop, boolean healthLimited, boolean touchedOutside) {
   private final List<sv> a;
   private final double b;
   private final boolean c;
   private final int d;
   private final cW e;
   private final boolean f;
   private final boolean g;
public co(List<sv> var1, double var2, boolean var4, int var5, cW var6, boolean var7) {
      this(var1, var2, var4, var5, var6, var7, (boolean)((int)-69958744L ^ true));
   }

   public co(List<sv> var1, double var2, boolean var4, int var5, cW var6) {
      this(var1, var2, var4, var5, var6, (boolean)(0));
   }

   public co(List<sv> var1, double var2, boolean var4, int var5) {
      this(var1, var2, var4, var5, var1.isEmpty() ? cW.b : cW.a);
   }

   public co(List<sv> moves, double cost, boolean complete, int expanded, cW stop, boolean healthLimited, boolean touchedOutside) {
      this.a = moves;
      this.b = cost;
      this.c = complete;
      this.d = expanded;
      this.e = stop;
      this.f = healthLimited;
      this.g = touchedOutside;
   }

   public boolean a() {
      int var1 = 1312998058;
      var1 = fp.c(var1, 520557076);

      int var10000;
      label20:
      while (true) {
         switch (var1) {
            case -71643601:
               mu.h(
                  Long.parseUnsignedLong("3ht2gh1c00dq7", 32) ^ 4103993706963547975L,
                  Long.parseUnsignedLong("72pld1jdp9dqo", 32) ^ 8171408844645513050L,
                  Long.parseUnsignedLong("c09vggkei38a5", 32) ^ -4600444039825612476L
               );
               ol.s(
                  Double.longBitsToDouble(Long.parseUnsignedLong("bosqp3bpvs5sq", 32) ^ -4867448799959836774L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("c1ktkoll4lp9o", 32) ^ -62007209868204744L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("62ev0shetp521", 32) ^ -2392571505585384383L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("38dkvnvco9am7", 32) ^ 853044825770207943L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("c5juir94ubhd8", 32) ^ 203738243146302888L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("aj0v1thb33mfk", 32) ^ -1620203035748607500L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("e4sqbu85akscv", 32) ^ -2485059066445270625L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("ahjlpd9ae0u6q", 32) ^ -7548392059084703526L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("f99a57ivh1r12", 32) ^ 5428321053070912546L),
                  -1
               );
               var1 = 900423305 + (-510333829);
               break;
            case -71643600:
               var10000 = 1;
               var1 = -853162197 - 1303659627 + 225332766;
               break label20;
            case -71643599:
            default:
               if (!this.a.isEmpty()) {
                  var1 = -899368961;
                  var1 = fp.b(var1, 380727538);
               } else {
                  var1 = 586381827;
                  var1 = fp.a(var1, -569300494);
               }
               break;
            case -71643598:
               var10000 = 0;
               var1 = (-853162197) - 1303659627 + 225332766;
               break label20;
         }
      }

      switch (var1) {
         case -1931489059:
            throw null;
         case -1931489058:
         default:
            return (boolean)var10000;
      }
   }

   public boolean b() {
      int var1 = (37005800) - 1940623975 + 1481088463 - 9091829;

      while (true) {
         int var10000;
         switch (var1) {
            case -431621542:
               if (this.e == cW.f) {
                  var1 = -422727107
                     - 1836457898
                     + (-1165337604)
                     + -1302066225;
               } else {
                  var1 = -1949669654;
                  var1 = fp.g(var1, -1291052233);
               }
               continue;
            case -431621541:
            default:
               if (!this.f) {
                  var1 = 1787882804;
                  var1 = fp.d(var1, 104846715);
               } else {
                  var1 = (-1949669654) + (-207880655) - -1725928769;
               }
               continue;
            case -431621540:
               var10000 = 0;
               var1 = 537511519;
               var1 = fp.h(var1, -1049712865);
               break;
            case -431621539:
               return (boolean)((int)280710968L ^ true);
            case -431621538:
               var10000 = 1;
               var1 = (537511519) + 398713850 ^ 2141897046;
               break;
            case -431621537:
               if (this.e != cW.b) {
                  var1 = 1328116775;
                  var1 = fp.f(var1, -1622261090);
               } else {
                  var1 = -1200009509;
                  var1 = fp.e(var1, 1584846565);
               }
               continue;
         }

         switch (var1) {
            case 1214737166:
               throw null;
            case 1214737167:
            default:
               return (boolean)var10000;
         }
      }
   }

   public BlockPos c() {
      int var1 = 1270083995;
      var1 = fp.l(var1, -1193460872);

      while (true) {
         BlockPos var10000;
         switch (var1) {
            case 1806834586:
               var10000 = null;
               var1 = -617970766;
               var1 = fp.k(var1, 480510418);
               break;
            case 1806834587:
            default:
               if (this.a.isEmpty()) {
                  var1 = -8533237;
                  var1 = fp.j(var1, -651738564);
               } else {
                  var1 = -572987678;
                  var1 = fp.i(var1, -1070067876);
               }
               continue;
            case 1806834588:
               var10000 = this.a.getLast().b();
               var1 = Math.max(-617970766, -1895945115)
                  + (706712196)
                  - -1523846039;
               break;
            case 1806834589:
               throw null;
         }

         switch (var1) {
            case 1612587469:
            default:
               return var10000;
            case 1612587470:
               ol.h(
                  Double.longBitsToDouble(Long.parseUnsignedLong("bie2ereruuh58", 32) ^ -8734644771694361432L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("tneetbqmvcme", 32) ^ 5690807112694739662L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("9h925e8mjomhu", 32) ^ -2846198607810635202L),
                  -5,
                  0,
                  5
               );
               return pa.m(
                  Double.longBitsToDouble(Long.parseUnsignedLong("50pvko1b10nfc", 32) ^ -1186710869874024980L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("5m6umv6hee2jv", 32) ^ 7276645990615419519L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("mtgr2r69omc8", 32) ^ 3784742321587509640L)
               );
         }
      }
   }

   public List<sv> d() {
      return this.a;
   }

   public double e() {
      return this.b;
   }

   public boolean f() {
      return this.c;
   }

   public int g() {
      return this.d;
   }

   public cW h() {
      return this.e;
   }

   public boolean i() {
      return this.f;
   }

   public boolean j() {
      return this.g;
   }

}
