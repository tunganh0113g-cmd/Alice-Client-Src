package com.nnpg.aliceclient.access.b;

public record kY(float fromYaw, float fromPitch, float yaw, float pitch) {
   private final float a;
   private final float b;
   private final float c;
   private final float d;

   public kY(float fromYaw, float fromPitch, float yaw, float pitch) {
      this.a = fromYaw;
      this.b = fromPitch;
      this.c = yaw;
      this.d = pitch;
   }

   public boolean a() {
      int var1 = -1398561705;
      var1 = gO.c(var1, 352143207);

      while (true) {
         int var10000;
         switch (var1) {
            case -94212316:
               var10000 = 0;
               var1 = Math.max((1567848216) + (575621910), 925761792)
                  + -1449747131;
               break;
            case -94212315:
            default:
               if (Float.compare(this.a, this.c) == 0) {
                  var1 = -1378112934;
                  var1 = gO.b(var1, 1179287323);
               } else {
                  var1 = 1816391090;
                  var1 = gO.a(var1, 1306240643);
               }
               continue;
            case -94212314:
               if (Float.compare(this.b, this.d) != 0) {
                  var1 = 1816391090 * (-1827793843) - 442103650;
               } else {
                  var1 = (-1156651950 ^ -1478104618 ^ 286116689) / 12
                     - (113647981);
               }
               continue;
            case -94212313:
               return (boolean)((int)1499973802L ^ true);
            case -94212312:
               var10000 = 1;
               var1 = Math.max(1567848216 + 575621910, 925761792)
                  + -1449747131;
         }

         switch (var1) {
            case 693722995:
            default:
               return (boolean)var10000;
            case 693722996:
               throw null;
         }
      }
   }

   public float b() {
      return this.a;
   }

   public float c() {
      return this.b;
   }

   public float d() {
      return this.c;
   }

   public float e() {
      return this.d;
   }
}
