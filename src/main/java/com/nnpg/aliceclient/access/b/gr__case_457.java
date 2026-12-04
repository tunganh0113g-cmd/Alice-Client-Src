package com.nnpg.aliceclient.access.b;

public record gr(long stamp, long until) {
   private final long a;
   private final long b;
private gr(long stamp, long until) {
      this.a = stamp;
      this.b = until;
   }

   public boolean a(long var1, long var3) {
      int var6 = (-1657151039 / 15 / (10) ^ 1359146611)
            - 1548550804
         ^ -1356255870;
      Boolean var5;

      var6 = switch (var6) {
         default -> {
            var5 = jn.v(this.a, this.b, var1, var3);
            if (var5 != null) {
               yield (-131255399) - (-1861155673) + (-686520083);
            } else {
               var6 = -799624678;
               yield vm.d(var6, 1625231461);
            }
         }
         case -48124573 -> throw null;
      };

      while (true) {
         int var10000;
         switch (var6) {
            case 1043380188:
               if (this.a == var1) {
                  var6 = 993947802 + -927239703 - (1615807507) + -1702487699;
               } else {
                  var6 = -2007592891;
                  var6 = vm.e(var6, 1825739558);
               }
               continue;
            case 1043380189:
               if (var3 < this.b) {
                  var6 = -947401120;
                  var6 = vm.f(var6, -1105512806);
               } else {
                  var6 = (-2007592891) / 7 + 1330179174;
               }
               continue;
            case 1043380190:
               var10000 = 0;
               var6 = (-1639068280) / (16) - 253056115;
               break;
            case 1043380191:
            default:
               return var5;
            case 1043380192:
               hW.v(7, 1);
               fV.f(
                  (boolean)(0),
                  (boolean)(0),
                  Double.longBitsToDouble(Long.parseUnsignedLong("3k20e7r5c0hun", 32) ^ 425605827638872023L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("77vlf6p94sjg", 32) ^ 4359472867353719408L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("bkc1ov1n666sp", 32) ^ 8799533361583561625L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("1c4ejuqtvrri", 32) ^ -4665572397353537678L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("c1kimu61acvsj", 32) ^ 9165483786931437459L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("e5tsunb346i0l", 32) ^ 6708004695019046933L),
                  2,
                  1,
                  12879
               );
               return (boolean)((int)-789126532L ^ true);
            case 1043380193:
               var10000 = 1;
               var6 = -1639068280;
               var6 = vm.g(var6, -45128239);
         }

         switch (var6) {
            case -355497882:
            default:
               return (boolean)var10000;
            case -355497881:
               gZ.M(2, -1, 14);
               fl.h(
                  Float.intBitsToFloat(1065353216),
                  Float.intBitsToFloat(1065353216),
                  Float.intBitsToFloat(-1090519040),
                  Float.intBitsToFloat(1065353216)
               );
               return (boolean)(0);
         }
      }
   }

   public gr b(long var1) {
      int var4 = (Math.max(-1513734109, 1991148475) + 1290230226) / 12
         + -1461020143;
      Long var3;
      switch (var4) {
         case -1545485860:
            fl.a();
         case -1545485859:
         default:
            var3 = jn.w(this.b, var1);
            if (var3 != null) {
               var4 = -616111691;
               var4 = vm.b(var4, 989397841);
            } else {
               var4 = 574933036;
               var4 = vm.a(var4, 1721698432);
            }
      }

      while (true) {
         gr var10000;
         switch (var4) {
            case 271306445:
               var10000 = this;
               var4 = Math.max(-1605222276 / 6 - 1981240178, 544568439)
                  ^ -1072619955;
               break;
            case 271306446:
               var10000 = new gr(this.a, var1);
               var4 = Math.max(-857973147, 938160421) - (2114171247);
               break;
            case 271306447:
               throw null;
            case 271306448:
               if (this.b > var1) {
                  var4 = -717989870;
                  var4 = vm.c(var4, 603357510);
               } else {
                  var4 = (275963443) / 16 / 12 ^ 272507052;
               }
               continue;
            case 271306449:
               var10000 = this;
               var4 = Math.max(-857973147, 938160421) - (2114171247);
               break;
            case 271306450:
               var10000 = new gr(this.a, var3);
               var4 = Math.max(-1605222276 / 6 - (1981240178), 544568439)
                  ^ -1072619955;
               break;
            case 271306451:
            default:
               if (var3 == this.b) {
                  var4 = 625587881 + 681944483 - (1036225919);
               } else {
                  var4 = Math.max(
                           -112633315 + 1040513391, -1821689811
                        )
                        / 12
                     + (193983111);
               }
               continue;
         }

         switch (var4) {
            case -1176010828:
               throw null;
            case -1176010827:
            default:
               return var10000;
            case -1176010826:
               return var10000;
         }
      }
   }

   public long c() {
      return this.a;
   }

   public long d() {
      return this.b;
   }

}
