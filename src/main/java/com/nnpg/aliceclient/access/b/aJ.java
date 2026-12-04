package com.nnpg.aliceclient.access.b;

import java.lang.reflect.Method;

public final class aJ {
   private static final Method a;
   private static final Method b;
   private static final Object c;
private aJ() {
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   public static boolean a() {
      int var1 = -666638772 + (1562475450);

      while (true) {
         switch (var1) {
            case 895836678:
            default:
               if (a != null) {
                  var1 = -735321282;
                  var1 = fs.b(var1, 125671111);
               } else {
                  var1 = 1267229358;
                  var1 = fs.a(var1, 368490982);
               }
               break;
            case 895836679:
               label85: {
                  Object var0;
                  label84: {
                     label83: {
                        try {
                           var0 = a.invoke(null);
                           if (var0 == null) {
                              break label83;
                           }
                        } catch (ReflectiveOperationException | LinkageError var5) {
                           var1 = -1042499290;
                           var1 = fs.h(var1, -424513887);
                           switch (var1) {
                              case -2002219914:
                                 break label85;
                              case -2002219913:
                              default:
                                 return (boolean)((int)-160263533L ^ true);
                           }
                        }

                        var1 = 1763858429;
                        var1 = fs.e(var1, -369509796);
                        break label84;
                     }

                     var1 = Math.max(1785407051, 1849392658)
                           + (607437631)
                           - 1949743642
                           - (-1215776800)
                        ^ 1336659863;
                  }

                  label77:
                  while (true) {
                     int var23;
                     switch (var1) {
                        case 689635520:
                           try {
                              var23 = 1;
                           } catch (ReflectiveOperationException | LinkageError var3) {
                              var1 = -1042499290;
                              var1 = fs.h(var1, -424513887);
                              switch (var1) {
                                 case -2002219914:
                                    break label77;
                                 case -2002219913:
                                 default:
                                    return (boolean)((int)-160263533L ^ true);
                              }
                           }

                           var1 = -566530998;
                           var1 = fs.f(var1, -895457565);
                           break;
                        case 689635521:
                           try {
                              var23 = 0;
                           } catch (ReflectiveOperationException | LinkageError var2) {
                              var1 = -1042499290;
                              var1 = fs.h(var1, -424513887);
                              switch (var1) {
                                 case -2002219914:
                                    break label77;
                                 case -2002219913:
                                 default:
                                    return (boolean)((int)-160263533L ^ true);
                              }
                           }

                           var1 = -566530998;
                           var1 = fs.g(var1, -711479452);
                           break;
                        case 689635522:
                        default:
                           label73: {
                              try {
                                 Boolean var10000 = Boolean.TRUE;
                                 Method var10001 = b;
                                 Object[] var10003 = new Object[1];
                                 var10003[0] = c;
                                 if (var10000.equals(var10001.invoke(var0, var10003))) {
                                    break label73;
                                 }
                              } catch (ReflectiveOperationException | LinkageError var4) {
                                 var1 = -1042499290;
                                 var1 = fs.h(var1, -424513887);
                                 switch (var1) {
                                    case -2002219914:
                                       break label77;
                                    case -2002219913:
                                    default:
                                       return (boolean)((int)-160263533L ^ true);
                                 }
                              }

                              var1 = Math.max(1785407051, 1849392658)
                                    + (607437631)
                                    - (1949743642)
                                    - (-1215776800)
                                 ^ 1336659863;
                              continue;
                           }

                           var1 = (
                                    Math.max(Math.max(730560494, -1463708070), -180022381)
                                       ^ -590408892
                                 )
                                 - 1594125546
                              ^ -1322977535;
                           continue;
                        case 689635523:
                           nV.k(
                              (boolean)((int)-577086474L ^ true),
                              (boolean)(0),
                              (boolean)((int)-508003704L ^ true),
                              (boolean)(1),
                              (boolean)(0)
                           );
                           as.j(
                              (boolean)(1),
                              10,
                              2,
                              (boolean)(1),
                              (boolean)((int)829730630L ^ true),
                              (boolean)((int)367925461L ^ true),
                              (boolean)(1),
                              -6339,
                              (boolean)(0),
                              -1,
                              (boolean)(1),
                              (boolean)(0),
                              (boolean)(0),
                              (boolean)((int)444774660L ^ true),
                              (boolean)(1),
                              (boolean)(1)
                           );
                           return (boolean)((int)-495069625L ^ true);
                     }

                     switch (var1) {
                        case 1303277139:
                           throw null;
                        case 1303277140:
                        default:
                           return (boolean)var23;
                     }
                  }
               }

               uz.h(100, -1);
               return oY.p(16, 1);
            case 895836680:
               if (b != null) {
                  var1 = -678492761;
                  var1 = fs.d(var1, 388061422);
               } else {
                  var1 = 1267229358;
                  var1 = fs.c(var1, -470501412);
               }
               break;
            case 895836681:
               ur.d(1, -8688);
               return (boolean)((int)-2021683034L ^ true);
            case 895836682:
               return (boolean)((int)356095966L ^ true);
            case 895836683:
               if (c == null) {
                  var1 = 1267229358 ^ -1564740859 ^ 1564682120 ^ -2129275863;
               } else {
                  var1 = (
                           (1175179610) / (13) * (119891199)
                              + 1406172669
                        )
                        / (13)
                     + (789899742);
               }
         }
      }
   }

   static {
Method var0 = null;
      Method var1 = null;
      Object var2 = null;

      try {
         Class var3 = Class.forName("com.viaversion.viaversion.api.protocol.version.ProtocolVersion");
         var0 = Class.forName("com.viaversion.viafabricplus.protocoltranslator.ProtocolTranslator").getMethod("getTargetVersion");
         String var10001 = "olderThan";
         Class[] var10002 = new Class[1];
         var10002[0] = var3;
         var1 = var3.getMethod(var10001, var10002);
         var2 = var3.getField("v1_21_2").get(null);
      } catch (ReflectiveOperationException | LinkageError var4) {
      }

      a = var0;
      b = var1;
      c = var2;
   }

}
