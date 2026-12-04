package com.nnpg.aliceclient.access.b;

public record tQ(float yaw, float pitch) {
   private final float a;
   private final float b;
public tQ(float yaw, float pitch) {
      this.a = yaw;
      this.b = pitch;
   }

   public boolean a(tQ var1) {
      int var4 = 22278071;
      var4 = mR.d(var4, 989375195);

      while (true) {
         switch (var4) {
            case -1542524061:
               double var2 = Math.IEEEremainder(this.a - var1.a, Double.longBitsToDouble(Long.parseUnsignedLong("408l5n42d1ab8", 32) ^ 23685374623656296L));
               if (Math.abs(var2) < Double.longBitsToDouble(Long.parseUnsignedLong("f6c0gm76fb4pi", 32) ^ -3719846865047110962L)) {
                  var4 = 1209697682 / 16 / 13 * -588276969
                     + 695452280
                     - 1509446221;
               } else {
                  var4 = Math.max(1235152396, -212129296) * -1393671621
                     + 1466198922;
               }

               while (true) {
                  int var10000;
                  switch (var4) {
                     case -1483972533:
                        var10000 = 1;
                        var4 = -940961809 + (667056127) - (-645104051);
                        break;
                     case -1483972532:
                        wa.b(Double.longBitsToDouble(Long.parseUnsignedLong("ep6ecbhjr5vb6", 32) ^ -3212812161903297178L));
                        ln.v(
                           Double.longBitsToDouble(Long.parseUnsignedLong("15cdtmpin18en", 32) ^ 5950871073723556311L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("6cefidago4dki", 32) ^ 2754499186903889554L)
                        );
                        return (boolean)((int)1564484145L ^ true);
                     case -1483972531:
                     default:
                        if (Math.abs(this.b - var1.b) < Double.longBitsToDouble(Long.parseUnsignedLong("dc2v5a9rcrh7q", 32) ^ -1631561870022513402L)) {
                           var4 = 897687178;
                           var4 = mR.b(var4, -1759202773);
                        } else {
                           var4 = Math.max(1235152396, -212129296) * -1393671621
                              + (1466198922);
                        }
                        continue;
                     case -1483972530:
                        var10000 = 0;
                        var4 = -940961809;
                        var4 = mR.c(var4, -289243223);
                  }

                  switch (var4) {
                     case 371198368:
                        oX.k(-8, -3);
                        return fH.a();
                     case 371198369:
                     default:
                        return (boolean)var10000;
                  }
               }
            case -1542524060:
            default:
               if (var1 == null) {
                  var4 = (-1250520344) + 1347802558 + 355843529 + -1995649801;
               } else {
                  var4 = -1649855318;
                  var4 = mR.a(var4, 1874883121);
               }
               break;
            case -1542524059:
               throw null;
            case -1542524058:
               return (boolean)(0);
         }
      }
   }

   public float b() {
      return this.a;
   }

   public float c() {
      return this.b;
   }

}
