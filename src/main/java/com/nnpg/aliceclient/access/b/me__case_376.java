package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.gui.GuiDraw;
import java.net.URI;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Base64;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

public final class me {
   private final URI a;
   private final List<String> b;
   private final String c;
   private final List<byte[]> d;
   private final Duration e;
   private final Duration f;
   private final Duration g;
private me(URI var1, List<String> var2, String var3, List<byte[]> var4, Duration var5, Duration var6, Duration var7) {
      this.a = var1;
      this.b = var2;
      this.c = var3;
      this.d = var4;
      this.e = var5;
      this.f = var6;
      this.g = var7;
   }

   public static me a() {
      int var3 = 1695147615;
      var3 = ia.d(var3, 1922414071);
      switch (var3) {
         case -2057605310:
            ev.a();
            as.l((boolean)(0), (boolean)((int)486860497L ^ true), (boolean)((int)-1885834555L ^ true));
            return null;
         case -2057605309:
         default:
            ArrayList var0 = new ArrayList();
            Iterator var1 = vO.e.iterator();
            var3 = 882306181;
            var3 = ia.a(var3, -42095015);

            while (true) {
               switch (var3) {
                  case -923947427:
                     return b(URI.create("https://auth.aliceclient.xyz"), vO.b, "1.21.11-alice-client.0", var0, vO.k, vO.l, vO.m);
                  case -923947426:
                  default:
                     if (var1.hasNext()) {
                        var3 = (
                              Math.max(
                                    Math.max(-184863982, -766791102) * 406191517,
                                    1533048052
                                 )
                                 ^ 2095290505
                           )
                           + (-1586904605);
                     } else {
                        var3 = -1397620610;
                        var3 = ia.b(var3, 1513279446);
                     }
                     break;
                  case -923947425:
                     ey.y(1, -5, 8, 0);
                     uL.t(
                        10,
                        0,
                        13,
                        0,
                        13,
                        Float.intBitsToFloat(1092616192),
                        Float.intBitsToFloat(0),
                        Float.intBitsToFloat(1065353216)
                     );
                  case -923947424:
                     String var2 = (String)var1.next();
                     var0.add(Base64.getDecoder().decode(var2));
                     var3 = 882306181;
                     var3 = ia.c(var3, -1604338960);
               }
            }
      }
   }

   public static me b(URI var0, List<String> var1, String var2, List<byte[]> var3, Duration var4, Duration var5, Duration var6) {
      int var10 = Math.max(-1795215536 / 3, 1856350831) + (-546542260);
      switch (var10) {
         case 1309808570:
            return null;
         case 1309808571:
         default:
            ArrayList var7 = new ArrayList();
            Iterator var8 = Objects.requireNonNull(var3, "jwsPublicKeys").iterator();
            var10 = -2034312440;
            var10 = ia.n(var10, 2091714661);

            while (true) {
               switch (var10) {
                  case 894641241:
                  default:
                     if (var8.hasNext()) {
                        var10 = (Math.max(275502199, 1782876203) - (1801874994))
                              * (836820081)
                           ^ -194488651;
                     } else {
                        var10 = Math.max(
                              -1864237972
                                 + (-612325575)
                                 + (1900307233)
                                 + -1407906342,
                              -1541614781
                           )
                           - (1858711273);
                     }
                     break;
                  case 894641242:
                     return new me(
                        Objects.requireNonNull(var0, "apiBase"),
                        List.copyOf(Objects.requireNonNull(var1, "tlsPins")),
                        Objects.requireNonNull(var2, "loaderVersion"),
                        List.copyOf(var7),
                        Objects.requireNonNull(var4, "httpTimeout"),
                        Objects.requireNonNull(var5, "pollInterval"),
                        Objects.requireNonNull(var6, "heartbeatInterval")
                     );
                  case 894641243:
                     iC.h(
                        -1,
                        -1,
                        12,
                        0,
                        14,
                        0
                     );
                     gM.i(Float.intBitsToFloat(1092616192));
                     return null;
                  case 894641244:
                     byte[] var9 = (byte[])var8.next();
                     var7.add((byte[])var9.clone());
                     var10 = Math.max((-2034312440) / 6, 1198662748)
                           * (-1026213735)
                        - 1852094115;
               }
            }
      }
   }

   public URI c() {
      return this.a;
   }

   public List<String> d() {
      return this.b;
   }

   public String e() {
      return this.c;
   }

   public List<byte[]> f() {
      int var4 = Math.max(-531198772, -1338184464) - (-99275608) - -592190220;
      switch (var4) {
         case 160267056:
         default:
            ArrayList var1 = new ArrayList();
            Iterator var2 = this.d.iterator();
            var4 = (Math.max(-1303225897, -751230814) - (-1785402222))
                  * (-1131955995)
                  * (-1372276587)
               ^ 515170568;

            while (true) {
               switch (var4) {
                  case 1539230103:
                     return var1;
                  case 1539230104:
                  default:
                     if (var2.hasNext()) {
                        var4 = (
                                 Math.max(276899444 ^ -1155944660, 1563809523)
                                    ^ 1880007882
                              )
                              / 16
                           + 1491800694;
                     } else {
                        var4 = 2032232178;
                        var4 = ia.m(var4, -529226992);
                     }
                     break;
                  case 1539230105:
                     byte[] var3 = (byte[])var2.next();
                     var1.add((byte[])var3.clone());
                     var4 = (Math.max(-1303225897, -751230814) - (-1785402222))
                           * (-1131955995)
                           * -1372276587
                        ^ 515170568;
                     break;
                  case 1539230106:
                     qY.h();
                     GuiDraw.withAlpha(2, -6283);
                     return hW.m(
                        100,
                        1,
                        2,
                        -1,
                        -1
                     );
               }
            }
         case 160267057:
            dq.e(
               -1,
               -5,
               31,
               1,
               Double.longBitsToDouble(Long.parseUnsignedLong("tkjcitmv4gr1", 32) ^ -3532954510031699103L),
               Double.longBitsToDouble(Long.parseUnsignedLong("7biqo4altgd96", 32) ^ 8487974828645037350L)
            );
            return null;
      }
   }

   public boolean g() {
      int var1 = 617759916;
      var1 = ia.l(var1, -615753095);

      int var10000;
      label25:
      while (true) {
         switch (var1) {
            case 2081508371:
            default:
               if ("https".equalsIgnoreCase(this.a.getScheme())) {
                  var1 = -1924600507;
                  var1 = ia.g(var1, -2078495600);
               } else {
                  var1 = -1410430402;
                  var1 = ia.f(var1, 1915021966);
               }
               break;
            case 2081508372:
               pK.e(0, 10);
               var1 = 1363560862;
               var1 = ia.e(var1, -896751519);
               break;
            case 2081508373:
               if (!this.b.isEmpty()) {
                  var1 = -1446277582;
                  var1 = ia.i(var1, 1231534406);
               } else {
                  var1 = -1410430402;
                  var1 = ia.h(var1, -525692734);
               }
               break;
            case 2081508374:
               var10000 = 0;
               var1 = 1439255039;
               var1 = ia.k(var1, 40548216);
               break label25;
            case 2081508375:
               var10000 = 1;
               var1 = 1439255039;
               var1 = ia.j(var1, -389471171);
               break label25;
         }
      }

      switch (var1) {
         case 273528776:
            fg.g(
               Double.longBitsToDouble(Long.parseUnsignedLong("75j4obnls93sr", 32) ^ 3644987002581192603L),
               Double.longBitsToDouble(Long.parseUnsignedLong("3a44msf6929ct", 32) ^ -8439579796558502499L),
               Double.longBitsToDouble(Long.parseUnsignedLong("bdabv1rtti71m", 32) ^ -8554166314881967050L),
               Double.longBitsToDouble(Long.parseUnsignedLong("a02402onb2mit", 32) ^ -6919639994693756323L),
               Double.longBitsToDouble(Long.parseUnsignedLong("3m8enm59bcfs2", 32) ^ 8864728598145548162L)
            );
         case 273528775:
         default:
            return (boolean)var10000;
      }
   }

   public Duration h() {
      return this.e;
   }

   public Duration i() {
      return this.f;
   }

   public Duration j() {
      return this.g;
   }

}
