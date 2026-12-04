package com.nnpg.aliceclient.access.b;

import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderPipeline.Snippet;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.vertex.VertexFormat.DrawMode;
import com.nnpg.aliceclient.bridge.PathManagerFactory;
import com.nnpg.aliceclient.mixins.RenderLayerAccessor;
import com.nnpg.aliceclient.mixins.RenderPipelinesAccessor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.RenderSetup;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.util.Identifier;

public final class tN {
   public static final RenderPipeline a = a("see_through_quads", DrawMode.QUADS, DepthTestFunction.NO_DEPTH_TEST);
   public static final RenderPipeline b = a("see_through_lines", DrawMode.DEBUG_LINES, DepthTestFunction.NO_DEPTH_TEST);
   public static final RenderPipeline c = a("depth_quads", DrawMode.QUADS, DepthTestFunction.LEQUAL_DEPTH_TEST);
   public static final RenderPipeline d = a("depth_lines", DrawMode.DEBUG_LINES, DepthTestFunction.LEQUAL_DEPTH_TEST);
   public static final RenderLayer e = b("see_through_quads", a);
   public static final RenderLayer f = b("see_through_lines", b);
   public static final RenderLayer g = b("depth_quads", c);
   public static final RenderLayer h = b("depth_lines", d);
private tN() {
   }

   private static RenderPipeline a(String var0, DrawMode var1, DepthTestFunction var2) {
      Snippet[] var10000 = new Snippet[1];
      var10000[0] = c();
      RenderPipeline var3 = RenderPipeline.builder(var10000)
         .withLocation(Identifier.of("aliceclient", "pipeline/" + var0))
         .withVertexFormat(VertexFormats.POSITION_COLOR, var1)
         .withDepthTestFunction(var2)
         .withDepthWrite((boolean)(0))
         .withBlend(BlendFunction.TRANSLUCENT)
         .withCull((boolean)(0))
         .build();
      return d(var3);
   }

   private static RenderLayer b(String var0, RenderPipeline var1) {
      RenderSetup var2 = RenderSetup.builder(var1).translucent().expectedBufferSize(1536).build();
      return e("aliceclient_" + var0, var2);
   }

   private static Snippet c() {
      int var6 = 1954887739;
      var6 = ve.r(var6, 1233247568);
      switch (var6) {
         case 1394942866:
         default:
            Snippet var24;
            try {
               var24 = RenderPipelinesAccessor.aliceclient$getPositionColorSnippet();
            } catch (LinkageError var8) {
               var6 = Math.max(1027206193, 76979273) ^ 709144876;
               switch (var6) {
                  case 394091805:
                  default:
                     break;
                  case 394091806:
                     uL.n(Float.intBitsToFloat(1065353216), Float.intBitsToFloat(-1082130432));
                     kN.f(15);
               }

               Field[] var1 = RenderPipelines.class.getDeclaredFields();
               int var2 = var1.length;
               int var3 = 0;
               var6 = Math.max((1292561465) + -2134110620, -1541078684)
                  ^ 1133153659;

               label75:
               while (true) {
                  Field var4;
                  switch (var6) {
                     case -1906542619:
                        throw new IllegalStateException("RenderPipelines.POSITION_COLOR_SNIPPET not found");
                     case -1906542618:
                     default:
                        if (var3 < var2) {
                           var6 = 2144618343;
                           var6 = ve.k(var6, 2079795768);
                        } else {
                           var6 = 589623074;
                           var6 = ve.j(var6, 316715784);
                        }
                        continue;
                     case -1906542617:
                        oX.c(Double.longBitsToDouble(Long.parseUnsignedLong("dgqucphk6omoj", 32) ^ 7465785985594055443L));
                        fZ.a();
                        var6 = Math.max(1251814280, 913920460) / 2 + 172804146;
                        continue;
                     case -1906542616:
                        var4 = var1[var3];
                        if (Modifier.isStatic(var4.getModifiers())) {
                           var6 = Math.max(-1880369135, 32374352) * -1912137177
                              - 1409071524;
                        } else {
                           var6 = -90744327;
                           var6 = ve.l(var6, -1851384089);
                        }
                  }

                  while (true) {
                     switch (var6) {
                        case 2001282186:
                           try {
                              var4.setAccessible((boolean)(1));
                              var24 = (Snippet)var4.get(null);
                           } catch (ReflectiveOperationException var7) {
                              var6 = Math.max(1059832777 / (10), 1640366556)
                                 + -669667581
                                 + (1844554179)
                                 - (-481772032);
                              switch (var6) {
                                 case -997942110:
                                 default:
                                    break;
                                 case -997942109:
                                    mK.k(
                                       Double.longBitsToDouble(Long.parseUnsignedLong("89ln8knuhhbp7", 32) ^ -4262964197646094553L),
                                       Double.longBitsToDouble(Long.parseUnsignedLong("289v2plcvagok", 32) ^ -7217050506232511724L),
                                       (boolean)((int)762139456L ^ true),
                                       127
                                    );
                              }

                              throw new RuntimeException(var7);
                           }

                           var6 = 1850633557;
                           var6 = ve.q(var6, -502550074);
                           switch (var6) {
                              case 277905701:
                                 kq.e(
                                    Double.longBitsToDouble(Long.parseUnsignedLong("es8ipjb8mnohb", 32) ^ -5899054040428584405L),
                                    1000,
                                    Double.longBitsToDouble(Long.parseUnsignedLong("1qvd0beirpecl", 32) ^ 2125030914671819157L)
                                 );
                                 I.values();
                                 return null;
                              case 277905702:
                              default:
                                 return var24;
                           }
                        case 2001282187:
                           if (!var4.getName().equals("field_56860")) {
                              var6 = 1740170234;
                              var6 = ve.p(var6, 1911654403);
                           } else {
                              var6 = 2104586196;
                              var6 = ve.o(var6, 1119525038);
                           }
                           break;
                        case 2001282188:
                        default:
                           if (var4.getType() == Snippet.class) {
                              var6 = 256521880;
                              var6 = ve.n(var6, 757696509);
                           } else {
                              var6 = -90744327;
                              var6 = ve.m(var6, 267321347);
                           }
                           break;
                        case 2001282189:
                           if (var4.getName().equals("POSITION_COLOR_SNIPPET")) {
                              var6 = (2104586196 + -938061872 ^ 1725746665)
                                    * (196682667)
                                 ^ 1880343781;
                           } else {
                              var6 = (-90744327 + -719244610 ^ 1455128174) + (-565890634);
                           }
                           break;
                        case 2001282190:
                           throw null;
                        case 2001282191:
                           var3++;
                           var6 = Math.max((1292561465) + -2134110620, -1541078684)
                              ^ 1133153659;
                           continue label75;
                     }
                  }
               }
            }

            var6 = (-516894262 * (910096465) + (-189537169)) / 16
               - (1474461037);
            switch (var6) {
               case -1496161816:
                  return null;
               case -1496161815:
               default:
                  return var24;
            }
         case 1394942867:
            mj.g(
               -1,
               Double.longBitsToDouble(Long.parseUnsignedLong("31t3m8e1p82pc", 32) ^ 3527574440480344876L),
               Double.longBitsToDouble(Long.parseUnsignedLong("dadf3ni8a08bs", 32) ^ 1520496748234023292L),
               Double.longBitsToDouble(Long.parseUnsignedLong("27bre3hujqpb7", 32) ^ 2571394980891157863L),
               Double.longBitsToDouble(Long.parseUnsignedLong("514ps9jpmme2e", 32) ^ -1197046774751348658L),
               Double.longBitsToDouble(Long.parseUnsignedLong("fu85k3j89cs1j", 32) ^ -62852358931582925L),
               Double.longBitsToDouble(Long.parseUnsignedLong("d8g9480poj82q", 32) ^ 1463991212033286234L),
               Double.longBitsToDouble(Long.parseUnsignedLong("8s66o1ismgt61", 32) ^ -8207572771720891199L),
               Double.longBitsToDouble(Long.parseUnsignedLong("25rigsrgos4f3", 32) ^ 7128724212730958307L)
            );
            return null;
      }
   }

   private static RenderPipeline d(RenderPipeline var0) {
      int var7 = 631167934;
      var7 = ve.i(var7, -1713308699);
      switch (var7) {
         case -767665800:
            eK.b(
               (boolean)((int)-2034557957L ^ true),
               Double.longBitsToDouble(Long.parseUnsignedLong("ajsd4uvals3r", 32) ^ 382679695191896187L),
               Double.longBitsToDouble(Long.parseUnsignedLong("1bsc94qe8286", 32) ^ 4650965286238030086L)
            );
            bi.r(1, 2);
         case -767665799:
         default:
            RenderPipeline var25;
            try {
               var25 = RenderPipelinesAccessor.aliceclient$register(var0);
            } catch (LinkageError var9) {
               var7 = (157872478) / 16 + (-947414133);

               while (true) {
                  switch (var7) {
                     case -937547104:
                     default:
                        Method[] var2 = RenderPipelines.class.getDeclaredMethods();
                        int var3 = var2.length;
                        int var4 = 0;
                        var7 = 1553618730;
                        var7 = ve.c(var7, -1658673527);

                        label77:
                        while (true) {
                           Method var5;
                           switch (var7) {
                              case 95261871:
                                 aJ.a();
                                 iB.e(
                                    Double.longBitsToDouble(Long.parseUnsignedLong("1fq2p19p9or7i", 32) ^ -6334214974489203470L),
                                    Double.longBitsToDouble(Long.parseUnsignedLong("firo6tfd5vu7o", 32) ^ -5089341443854567176L),
                                    Double.longBitsToDouble(Long.parseUnsignedLong("701valtefjc2f", 32) ^ 3485481200531386447L)
                                 );
                                 var7 = -1721810133 + (385563232);
                                 continue;
                              case 95261872:
                                 throw new IllegalStateException("RenderPipelines.register not found");
                              case 95261873:
                              default:
                                 if (var4 < var3) {
                                    var7 = (400630708 ^ 2027336156 ^ -1842155259)
                                          / (14)
                                       ^ -94104663;
                                 } else {
                                    var7 = 1520457200;
                                    var7 = ve.d(var7, -245765199);
                                 }
                                 continue;
                              case 95261874:
                                 var5 = var2[var4];
                                 if (Modifier.isStatic(var5.getModifiers())) {
                                    var7 = (543182149) * (554903433) - 302545729;
                                 } else {
                                    var7 = Math.max(537857805, -1181548751)
                                       + 1910788559
                                       - (-334615089)
                                       + (-394252642);
                                 }
                           }

                           while (true) {
                              switch (var7) {
                                 case -1905958486:
                                    PathManagerFactory.isPathindA.z(-6, 255, 1);
                                 case -1905958487:
                                    try {
                                       var5.setAccessible((boolean)(1));
                                       Object[] var10002 = new Object[1];
                                       var10002[0] = var0;
                                       var25 = (RenderPipeline)var5.invoke(null, var10002);
                                    } catch (ReflectiveOperationException var8) {
                                       var7 = (Math.max(475000131, 1091835393) ^ 1725904646)
                                          + (2041727358)
                                          - 2065857877;

                                       while (true) {
                                          switch (var7) {
                                             case 643493167:
                                                oY.a();
                                                ab.f(
                                                   Double.longBitsToDouble(Long.parseUnsignedLong("4rgguesk5i7dg", 32) ^ 8228672966286187952L),
                                                   -7
                                                );
                                                var7 = Math.max(-1591029290 ^ 2092763769, 244656810)
                                                      * (599315913)
                                                   ^ 1670320766;
                                                break;
                                             case 643493168:
                                             default:
                                                throw new RuntimeException(var8);
                                          }
                                       }
                                    }

                                    var7 = 200853408;
                                    var7 = ve.g(var7, -898402364);
                                    switch (var7) {
                                       case 1383826414:
                                          kM.k();
                                          ua.e(
                                             Double.longBitsToDouble(Long.parseUnsignedLong("57adfl4ktobc1", 32) ^ -1415907466744681087L),
                                             Double.longBitsToDouble(Long.parseUnsignedLong("eauk282ji1hp7", 32) ^ -1911071877671893209L),
                                             Double.longBitsToDouble(Long.parseUnsignedLong("60n0r37rmud9i", 32) ^ -2329457108917996238L),
                                             Double.longBitsToDouble(Long.parseUnsignedLong("1labhbg95alq4", 32) ^ 2691306892589094724L),
                                             Double.longBitsToDouble(Long.parseUnsignedLong("e8lg2lplpiso8", 32) ^ -2619403185116581112L),
                                             Double.longBitsToDouble(Long.parseUnsignedLong("a3o2kelpf9k1e", 32) ^ -6782328175403413458L)
                                          );
                                       case 1383826415:
                                       default:
                                          return var25;
                                    }
                                 case -1905958485:
                                    var4++;
                                    var7 = 1553618730;
                                    var7 = ve.h(var7, -741392840);
                                    continue label77;
                                 case -1905958484:
                                 default:
                                    if (var5.getReturnType() == RenderPipeline.class) {
                                       var7 = -1211560415;
                                       var7 = ve.e(var7, -1239918236);
                                    } else {
                                       var7 = Math.max(537857805, -1181548751)
                                          + 1910788559
                                          - (-334615089)
                                          + (-394252642);
                                    }
                                    break;
                                 case -1905958483:
                                    if (var5.getParameterCount() == (1)) {
                                       var7 = Math.max(
                                             (-1087229206) * 1080199795 / (12)
                                                - -196486995,
                                             -1272472277
                                          )
                                          ^ -2079820817;
                                    } else {
                                       var7 = Math.max(537857805, -1181548751)
                                          + 1910788559
                                          - -334615089
                                          + -394252642;
                                    }
                                    break;
                                 case -1905958482:
                                    if (var5.getParameterTypes()[0] == RenderPipeline.class) {
                                       var7 = 59359290;
                                       var7 = ve.f(var7, 1845928334);
                                    } else {
                                       var7 = Math.max(537857805, -1181548751)
                                          + (1910788559)
                                          - (-334615089)
                                          + (-394252642);
                                    }
                              }
                           }
                        }
                     case -937547103:
                        qk.r(10, 16);
                        var7 = -1567561702;
                        var7 = ve.a(var7, 1681248321);
                  }
               }
            }

            var7 = 1460397703;
            var7 = ve.b(var7, 2124772587);
            switch (var7) {
               case -576513523:
                  gQ.e();
               case -576513522:
               default:
                  return var25;
            }
      }
   }

   private static RenderLayer e(String var0, RenderSetup var1) {
      int var8 = -1409594314;
      var8 = ve.A(var8, -79043541);
      switch (var8) {
         case -199492246:
            throw null;
         case -199492245:
         default:
            RenderLayer var26;
            try {
               var26 = RenderLayerAccessor.aliceclient$of(var0, var1);
            } catch (LinkageError var10) {
               var8 = -1887177309;
               var8 = ve.y(var8, 2106097376);
               switch (var8) {
                  case 1729209923:
                     throw null;
                  case 1729209924:
                  default:
                     Method[] var3 = RenderLayer.class.getDeclaredMethods();
                     int var4 = var3.length;
                     int var5 = 0;
                     var8 = Math.max(
                              ((2089714292) - (1674683968)) / 9,
                              230211918
                           )
                           - (-1966373751)
                        ^ 1102086297;

                     label77:
                     while (true) {
                        Method var6;
                        switch (var8) {
                           case -1017267108:
                           default:
                              if (var5 < var4) {
                                 var8 = ((-1834691647) + -1201982698 ^ -403045021)
                                    - (998932007)
                                    - (-1374566094);
                              } else {
                                 var8 = -858477304;
                                 var8 = ve.u(var8, -1284560060);
                              }
                              continue;
                           case -1017267107:
                              sZ.E(0);
                              ob.p(
                                 2,
                                 1,
                                 10,
                                 -1,
                                 1
                              );
                           case -1017267109:
                              var6 = var3[var5];
                              if (Modifier.isStatic(var6.getModifiers())) {
                                 var8 = 1102157005 - (-1226181490) ^ 449113792;
                              } else {
                                 var8 = -141429019;
                                 var8 = ve.v(var8, 193617698);
                              }
                              break;
                           case -1017267106:
                              throw new IllegalStateException("RenderLayer.of not found");
                        }

                        while (true) {
                           switch (var8) {
                              case -1878831365:
                                 try {
                                    var6.setAccessible((boolean)((int)-1962369617L ^ true));
                                    Object[] var10002 = new Object[2];
                                    var10002[0] = var0;
                                    var10002[1] = var1;
                                    var26 = (RenderLayer)var6.invoke(null, var10002);
                                 } catch (ReflectiveOperationException var9) {
                                    var8 = 724712209;
                                    var8 = ve.z(var8, -896433727);
                                    switch (var8) {
                                       case 447070817:
                                       default:
                                          throw new RuntimeException(var9);
                                       case 447070818:
                                          gM.d(Float.intBitsToFloat(1073741824));
                                          return null;
                                    }
                                 }

                                 var8 = (-2135128844)
                                       - -2016168738
                                       + -855916827
                                       - (-84463582)
                                       - -1166365985
                                    ^ -2120741533;
                                 switch (var8) {
                                    case -1846886758:
                                       ln.l(
                                          Double.longBitsToDouble(Long.parseUnsignedLong("br380p4qn9n8v", 32) ^ 174796824722595103L),
                                          Double.longBitsToDouble(Long.parseUnsignedLong("8psi15imkb4ir", 32) ^ -5543296531198274981L)
                                       );
                                       dY.c(
                                          Double.longBitsToDouble(Long.parseUnsignedLong("9q1br3hd0arl9", 32) ^ -2512591755396419927L),
                                          Double.longBitsToDouble(Long.parseUnsignedLong("d1f4o39cfund7", 32) ^ -3405679979269235289L),
                                          Double.longBitsToDouble(Long.parseUnsignedLong("d7isf4djt1ufk", 32) ^ -3185294929206117900L),
                                          10
                                       );
                                    case -1846886759:
                                    default:
                                       return var26;
                                 }
                              case -1878831364:
                                 if (var6.getParameterCount() == 2) {
                                    var8 = -1522117801;
                                    var8 = ve.w(var8, -1582003068);
                                 } else {
                                    var8 = ((-141429019) - (-340685507) ^ 2015687947)
                                       - (-473870942);
                                 }
                                 break;
                              case -1878831363:
                                 if (var6.getParameterTypes()[1] == RenderSetup.class) {
                                    var8 = -1164163681;
                                    var8 = ve.x(var8, -508770983);
                                 } else {
                                    var8 = (-141429019 - -340685507 ^ 2015687947)
                                       - -473870942;
                                 }
                                 break;
                              case -1878831362:
                                 return null;
                              case -1878831361:
                              default:
                                 if (var6.getReturnType() == RenderLayer.class) {
                                    var8 = Math.max(-2068743962, 320895690) * -793997817
                                       + 1716250486;
                                 } else {
                                    var8 = (-141429019 - (-340685507) ^ 2015687947)
                                       - -473870942;
                                 }
                                 break;
                              case -1878831360:
                                 if (var6.getParameterTypes()[0] == String.class) {
                                    var8 = Math.max(
                                          (-1065620374 + (872208148)) / 14,
                                          1022525059
                                       )
                                       ^ -1393479554;
                                 } else {
                                    var8 = (-141429019 - -340685507 ^ 2015687947)
                                       - (-473870942);
                                 }
                                 break;
                              case -1878831359:
                                 var5++;
                                 var8 = Math.max(
                                          (2089714292 - 1674683968) / 9,
                                          230211918
                                       )
                                       - -1966373751
                                    ^ 1102086297;
                                 continue label77;
                           }
                        }
                     }
               }
            }

            var8 = -1451578867;
            var8 = ve.t(var8, -470296985);

            while (true) {
               switch (var8) {
                  case -1882329767:
                  default:
                     return var26;
                  case -1882329766:
                     bi.c(1);
                     var8 = -1524724076;
                     var8 = ve.s(var8, -2102046224);
               }
            }
      }
   }

}
