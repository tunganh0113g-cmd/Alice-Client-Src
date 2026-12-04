package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.core.module.AttachmentScope;
import com.nnpg.aliceclient.core.module.Module;
import com.nnpg.aliceclient.core.module.Modules;

public record ek(AttachmentScope.Reference<Module> module) implements bc {
   private final AttachmentScope.Reference<Module> a;
private ek(AttachmentScope.Reference<Module> module) {
      this.a = module;
   }

   @Override
   public String name() {
      int var2 = -2009003145;
      var2 = mN.k(var2, 920484075);
      Module var1;
      switch (var2) {
         case 1807056561:
         default:
            var1 = this.a.get();
            if (var1 == null) {
               var2 = -397186362;
               var2 = mN.i(var2, 1543773045);
            } else {
               var2 = -772839785;
               var2 = mN.h(var2, -509366459);
            }
            break;
         case 1807056562:
            fg.h(
               Double.longBitsToDouble(Long.parseUnsignedLong("7r88siaf7akt7", 32) ^ 9052548142040699815L),
               Double.longBitsToDouble(Long.parseUnsignedLong("469daem15adcn", 32) ^ -228088784437824105L),
               Double.longBitsToDouble(Long.parseUnsignedLong("3hgii592j90cd", 32) ^ 4089921753109004685L),
               Double.longBitsToDouble(Long.parseUnsignedLong("9l65978bee76j", 32) ^ 6521398327389920467L),
               Double.longBitsToDouble(Long.parseUnsignedLong("atu4vbee1s1a1", 32) ^ -7995965922586262207L)
            );
            pc.l(
               Float.intBitsToFloat(1073741824),
               Float.intBitsToFloat(1073741824),
               Float.intBitsToFloat(1065353216),
               Float.intBitsToFloat(0)
            );
            return "";
      }

      String var10000;
      label23:
      while (true) {
         switch (var2) {
            case -550134398:
               var10000 = var1.title;
               var2 = 188133136;
               var2 = mN.j(var2, -1432056517);
               break label23;
            case -550134397:
               vK.h(Double.longBitsToDouble(Long.parseUnsignedLong("40h62jefrh91m", 32) ^ 4631040290499109942L));
               my.D(-1, Long.parseUnsignedLong("5lro7dp6jcvk9", 32) ^ -6552464153170574986L);
               var2 = (1075718204) / 5 * (315612065) * (-1550684847)
                  + (-1575704002);
               break;
            case -550134396:
            default:
               var10000 = "";
               var2 = 1988280408 + (1542144123);
               break label23;
         }
      }

      switch (var2) {
         case -764542765:
         default:
            return var10000;
         case -764542764:
            throw null;
      }
   }

   @Override
   public boolean active() {
      int var2 = (-1905053542) + (-1630905273) - 1458948538;

      while (true) {
         switch (var2) {
            case -699940057:
            default:
               Module var1 = this.a.get();
               if (var1 != null) {
                  var2 = 2047993823;
                  var2 = mN.a(var2, -1615597672);
               } else {
                  var2 = ((-1801917630 + (427000396)) * 595248365 ^ 2007321858)
                     + (1174725618);
               }

               while (true) {
                  int var10000;
                  switch (var2) {
                     case 2024820068:
                        var10000 = 1;
                        var2 = -368667885;
                        var2 = mN.c(var2, 1886039702);
                        break;
                     case 2024820069:
                        af.f();
                        return (boolean)((int)2130081477L ^ true);
                     case 2024820070:
                        var10000 = 0;
                        var2 = -368667885;
                        var2 = mN.d(var2, -1059849564);
                        break;
                     case 2024820071:
                     default:
                        if (var1.isActive()) {
                           var2 = (307911450 + -1902256664)
                                 / (14)
                              + (2138701869);
                        } else {
                           var2 = -1801917630;
                           var2 = mN.b(var2, 1625882751);
                        }
                        continue;
                  }

                  switch (var2) {
                     case -781196880:
                        throw null;
                     case -781196879:
                     default:
                        return (boolean)var10000;
                  }
               }
            case -699940056:
               as.d(1);
               Modules.loopCategories();
               var2 = (1755087799 + -1958215606 ^ -246327481)
                  + -521088076
                  - 1341629226;
         }
      }
   }

   @Override
   public void toggle() {
      int var2 = -829279937 / (15) - 2073582485;
      Module var1;
      switch (var2) {
         case -2128867815:
            qi.values();
            jV.o(
               (boolean)((int)-1324794064L ^ true),
               (boolean)((int)-131024173L ^ true),
               1,
               -8,
               0,
               1,
               0,
               -7322,
               64,
               16,
               Float.intBitsToFloat(1092616192)
            );
         case -2128867814:
         default:
            var1 = this.a.get();
            if (var1 != null) {
               var2 = -816829421;
               var2 = mN.f(var2, 356527441);
            } else {
               var2 = 640429725;
               var2 = mN.e(var2, -828998925);
            }
      }

      while (true) {
         switch (var2) {
            case -1173665990:
            default:
               var1.toggle();
               var2 = 640429725;
               var2 = mN.g(var2, -1486385347);
               break;
            case -1173665989:
               return;
            case -1173665988:
               iO.l(Float.intBitsToFloat(-1090519040));
               var2 = (-1390843806 ^ -1826908644 ^ 808085547 ^ 1374966237)
                     / (2)
                  - -994671357;
         }
      }
   }

}
