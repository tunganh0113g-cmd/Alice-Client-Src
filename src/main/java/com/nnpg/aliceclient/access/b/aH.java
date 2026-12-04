package com.nnpg.aliceclient.access.b;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Map.Entry;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class aH {
   public static final aH a = new aH();
   public static final long b = 200L;
   private static final Logger c = LoggerFactory.getLogger("ALICE AutoBuild perf");
   private final Map<String, long[]> d = new LinkedHashMap<>();
   private long e;
public void a(String var1, long var2) {
      int var7 = 1772485987 * (-1077214939) * -1228342851
         - 1364529192;
      long var4;
      long[] var6;

      var7 = switch (var7) {
         default -> {
            var4 = System.nanoTime() - var2;
            var6 = this.d.computeIfAbsent(var1, var0 -> new long[3]);
            var6[0] = var6[0] + var4;
            var6[1] = var6[1] + (Long.parseUnsignedLong("ji69iekcacdl", 32) ^ 705034977712353716L);
            if (var4 > var6[2]) {
               yield (Math.max(-131244139, -518232397) ^ -1489119631)
                  + (-1393826255)
                  + (582685355);
            } else {
               var7 = -1158920884;
               yield be.a(var7, 1763900636);
            }
         }
         case 1093630764 -> throw null;
      };

      while (true) {
         switch (var7) {
            case 783778495:
               return;
            case 783778496:
            default:
               var6[2] = var4;
               var7 = -1158920884;
               var7 = be.b(var7, 154242);
               break;
            case 783778497:
               eJ.i(Float.intBitsToFloat(1073741824), (boolean)(1), (boolean)((int)-1105274311L ^ true));
               var7 = ((1693660494) * (1244962797) - (-91529620)) / 9
                  ^ -887763030;
         }
      }
   }

   public void b() {
      int var1 = -1969534333;
      var1 = be.g(var1, 1251112690);

      while (true) {
         switch (var1) {
            case 1825983924:
               throw null;
            case 1825983925:
            default:
               if ((this.e = this.e + (Long.parseUnsignedLong("6qchsfj4urh0p", 32) ^ 7868418005631091736L)) < (Long.parseUnsignedLong("9vpqopkgcqfh1", 32) ^ -6924468264016986391L)
                  )
                {
                  var1 = (1257900207) * (1752412353) + (29389255);
               } else {
                  var1 = -994380282;
                  var1 = be.c(var1, -446506747);
               }
               break;
            case 1825983926:
               return;
            case 1825983927:
               this.d.clear();
               this.e = Long.parseUnsignedLong("84t2bpjcnpm6r", 32) ^ -9046522408286234405L;
               return;
            case 1825983928:
               c.info(this.c());
               var1 = 1565538413;
               var1 = be.f(var1, -1392562230);
               break;
            case 1825983929:
               if (!this.d.isEmpty()) {
                  var1 = 1017948788;
                  var1 = be.e(var1, 1489462526);
               } else {
                  var1 = 1565538413;
                  var1 = be.d(var1, 11768146);
               }
         }
      }
   }

   public String c() {
      int var5 = (
            Math.max(-1356101551 + (-24923944), 1017561612)
               ^ -2131975239
         )
         - -917671821;
      switch (var5) {
         case -218304189:
            tr.b();
         case -218304190:
         default:
            StringBuilder var1 = new StringBuilder("perf ").append(this.e).append(" ticks:");
            Iterator var2 = this.d.entrySet().iterator();
            var5 = 1112352481 - (-437034915) - (1821834631);

            while (true) {
               switch (var5) {
                  case -272447238:
                     return var1.toString();
                  case -272447237:
                     Entry var3 = (Entry)var2.next();
                     long[] var4 = (long[])var3.getValue();
                     StringBuilder var10000 = var1.append((char)(32))
                        .append((String)var3.getKey())
                        .append("[n=")
                        .append(var4[1])
                        .append(" avg=");
                     Locale var10001 = Locale.ROOT;
                     String var10002 = "%.2f";
                     Object[] var10003 = new Object[1];
                     int var10005 = 0;
                     if (var4[1] == (Long.parseUnsignedLong("ambcdvsg9pem1", 32) ^ -6112072992368575807L)) {
                        var5 = 150537583;
                        var5 = be.i(var5, -1448527377);
                     } else {
                        var5 = 291496856;
                        var5 = be.h(var5, -1297116051);
                     }

                     double var10006;
                     switch (var5) {
                        case -198103095:
                           fH.n(
                              1,
                              -6,
                              1,
                              13,
                              16
                           );
                           return iu.E(Double.longBitsToDouble(Long.parseUnsignedLong("8b5r9c7hr3p5i", 32) ^ 4208448245953848498L));
                        case -198103094:
                        default:
                           var10006 = Double.longBitsToDouble(Long.parseUnsignedLong("96rjq1olo9pca", 32) ^ -7823181301417712246L);
                           var5 = -1911407988;
                           var5 = be.j(var5, 908538050);
                           break;
                        case -198103093:
                           var10006 = var4[0]
                              / Double.longBitsToDouble(Long.parseUnsignedLong("55rlo1o0qfav7", 32) ^ 1423204062859865063L)
                              / var4[1];
                           var5 = -1911407988;
                           var5 = be.k(var5, 139575376);
                     }

                     switch (var5) {
                        case -1998931299:
                        default:
                           var10003[var10005] = var10006;
                           var10000 = var10000.append(String.format(var10001, var10002, var10003)).append("ms max=");
                           var10001 = Locale.ROOT;
                           var10002 = "%.2f";
                           var10003 = new Object[1];
                           var10003[0] = var4[2]
                              / Double.longBitsToDouble(Long.parseUnsignedLong("70vba86tkc2rm", 32) ^ 3554447046763481974L);
                           var10000.append(String.format(var10001, var10002, var10003)).append("ms]");
                           var5 = 1556931740;
                           var5 = be.l(var5, -1040297280);
                           continue;
                        case -1998931298:
                           vl.k(
                              Float.intBitsToFloat(-1063256064),
                              Float.intBitsToFloat(-1082130432),
                              Float.intBitsToFloat(1073741824),
                              Float.intBitsToFloat(1065353216)
                           );
                           return "";
                     }
                  case -272447236:
                     throw null;
                  case -272447235:
                  default:
                     if (var2.hasNext()) {
                        var5 = Math.max(-509178099 / (12), 1583120085)
                           + -1218664721
                           - 998546649
                           + (361644048);
                     } else {
                        var5 = (1279816756 / (11) ^ -862162723)
                              * 853022765
                           ^ 1479322102;
                     }
               }
            }
      }
   }

   public void d() {
      this.d.clear();
      this.e = Long.parseUnsignedLong("3o4t44195md15", 32) ^ 4328984125560796197L;
   }

}
