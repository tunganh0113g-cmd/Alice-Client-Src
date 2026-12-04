package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.core.command.Command;
import com.nnpg.aliceclient.core.module.AttachmentScope;
import com.nnpg.aliceclient.core.module.Module;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public final class mT {
   private final AttachmentScope.Reference<Module> a;
   private final Command b;
public mT(Module var1, Command var2) {
      if ((var1 == null ? 1 : 0)
         == (var2 == null ? 1 : 0)) {
         throw new IllegalArgumentException("A palette item is either a module or a command");
      }

      this.a = var1 == null ? null : var1.attachmentReference();
      this.b = var2;
   }

   public static mT a(Module var0) {
      return new mT(Objects.requireNonNull(var0, "module"), null);
   }

   public static mT b(Command var0) {
      return new mT(null, Objects.requireNonNull(var0, "command"));
   }

   public Module c() {
      int var1 = -1083603451;
      var1 = bS.j(var1, -332555406);

      Module var10000;
      label20:
      while (true) {
         switch (var1) {
            case -1107014558:
            default:
               if (this.a == null) {
                  var1 = -307649302;
                  var1 = bS.h(var1, 533962240);
               } else {
                  var1 = 261015495;
                  var1 = bS.g(var1, 394429250);
               }
               break;
            case -1107014557:
               var10000 = this.a.get();
               var1 = (1965880014) + -971107912 ^ 1450995296;
               break label20;
            case -1107014556:
               var10000 = null;
               var1 = 1965880014;
               var1 = bS.i(var1, 542825631);
               break label20;
            case -1107014555:
               wa.f(Long.parseUnsignedLong("fj26ie9j9pa6g", 32) ^ -465891172643198767L);
               he.b();
               var1 = (1543918129 ^ -651213186 ^ -1194633671) + 845394499;
         }
      }

      switch (var1) {
         case 1832348389:
            throw null;
         case 1832348390:
         default:
            return var10000;
      }
   }

   public Command d() {
      return this.b;
   }

   public boolean e() {
      int var1 = -20259673;
      var1 = bS.f(var1, 976330785);

      while (true) {
         int var10000;
         switch (var1) {
            case 1386241619:
               var10000 = 0;
               var1 = (-565487958 + -1394644098 ^ -608219616) / 15
                  + (1035963152)
                  + 882094115;
               break;
            case 1386241620:
               var10000 = 1;
               var1 = -565487958;
               var1 = bS.e(var1, -1122870844);
               break;
            case 1386241621:
               throw null;
            case 1386241622:
            default:
               if (this.a != null) {
                  var1 = Math.max(
                        Math.max(1087554463, -262524883) - (498493953),
                        -1226636800
                     )
                     + 797181110;
               } else {
                  var1 = (-1359216333) * (-1637448805) + 1226109009 + (772250401);
               }
               continue;
         }

         while (true) {
            switch (var1) {
               case 2008189133:
               default:
                  return (boolean)var10000;
               case 2008189134:
                  iu.Q(Double.longBitsToDouble(Long.parseUnsignedLong("c3qpam4f15edk", 32) ^ 143880653301266868L));
                  var1 = -487786976 + (-1445736161);
            }
         }
      }
   }

   public List<String> f() {
      int var3 = -488057592;
      var3 = bS.b(var3, 78661724);

      while (true) {
         switch (var3) {
            case 1707825479:
            default:
               if (this.e()) {
                  var3 = 306589629 + (-1144528532) + -1749202911;
               } else {
                  var3 = 1372167640;
                  var3 = bS.a(var3, -2069629147);
               }
               break;
            case 1707825480:
               ArrayList var4 = new ArrayList();
               var4.add(this.b.getName());
               var4.addAll(this.b.getAliases());
               return List.copyOf(var4);
            case 1707825481:
               kF.d(2, (boolean)((int)-155933650L ^ true), (boolean)((int)571387020L ^ true));
               my.d(
                  4,
                  1,
                  0,
                  0,
                  0,
                  -1,
                  1000
               );
               return null;
            case 1707825482:
               Module var1 = this.c();
               if (var1 == null) {
                  var3 = (
                        Math.max(168799731, -714358068) / 9
                              + (146767360)
                           ^ -1108888267
                     )
                     + -1911991724;
               } else {
                  var3 = (Math.max(1068902742, -1171666796) ^ -215827596)
                     - (-1035893881)
                     - (1112044355)
                     + 2050543598;
               }

               while (true) {
                  switch (var3) {
                     case 1111714628:
                     default:
                        return List.of();
                     case 1111714629:
                        my.D(-1, Long.parseUnsignedLong("8ncjbl9ltp7m5", 32) ^ -8380517576884838751L);
                        ol.j(
                           Double.longBitsToDouble(Long.parseUnsignedLong("3qrci49f80k0u", 32) ^ 9027907604352880670L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("d0h6qpnd7ko5u", 32) ^ -8043188356815101762L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("5nrv5825te494", 32) ^ 2002946524683112740L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("7bi8mip0c2oa4", 32) ^ 3885786888077926724L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("a6fbcl3tq0g7p", 32) ^ -2072380780488670983L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("5qt3b02t31kid", 32) ^ 2122438975266280013L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("7i77uub4kjd3d", 32) ^ 4115444478222382189L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("296gflvpip790", 32) ^ -7243459802298540768L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("3299lnv1tukbe", 32) ^ 1068819584311578990L)
                        );
                        var3 = (-83907191 * (1743819127) ^ -1128889894)
                           + -1527034188;
                        break;
                     case 1111714630:
                        ArrayList var2 = new ArrayList();
                        var2.add(var1.name);
                        var2.add(var1.title);
                        return List.copyOf(var2);
                  }
               }
         }
      }
   }

   @Override
   public boolean equals(Object var1) {
      int var3 = 1358151337 + -917464301 - (2070644573);

      while (true) {
         switch (var3) {
            case -1629957537:
            default:
               if (this == var1) {
                  var3 = ((923523369) - (1402677802) - -933806195) * (606338325)
                     - (32963575);
               } else {
                  var3 = -1985970431 + (-1403368020)
                     ^ -617916274
                     ^ 1108944916
                     ^ 839937621;
               }
               break;
            case -1629957536:
               return (boolean)((int)61009102L ^ true);
            case -1629957535:
               mT var2 = (mT)var1;
               var3 = 35221550 + 1414635528 + (1554619290) + (322533820);

               int var10000;
               label49:
               while (true) {
                  switch (var3) {
                     case -967957112:
                        var10000 = 1;
                        var3 = -305140397;
                        var3 = bS.d(var3, -1244634672);
                        break label49;
                     case -967957111:
                        if (Objects.equals(this.b, var2.b)) {
                           var3 = -1837903033;
                           var3 = bS.c(var3, -989509921);
                        } else {
                           var3 = Math.max(
                                 Math.max(1826321953, 277618100) + (1097509576),
                                 -1793373251
                              )
                              ^ 1745356130;
                        }
                        break;
                     case -967957110:
                        throw null;
                     case -967957109:
                        var10000 = 0;
                        var3 = -305140397 ^ 1395290822 ^ 1370939010;
                        break label49;
                     case -967957108:
                     default:
                        if (Objects.equals(this.a, var2.a)) {
                           var3 = 408334512 / (14)
                              - 997123861;
                        } else {
                           var3 = Math.max(
                                 Math.max(1826321953, 277618100) + (1097509576),
                                 -1793373251
                              )
                              ^ 1745356130;
                        }
                  }
               }

               switch (var3) {
                  case -279756522:
                     ci.p(
                        Double.longBitsToDouble(Long.parseUnsignedLong("fs11jrhsn77fs", 32) ^ -142932266145571332L),
                        Double.longBitsToDouble(Long.parseUnsignedLong("banha5sc4i3up", 32) ^ -5377814523274522663L),
                        Double.longBitsToDouble(Long.parseUnsignedLong("eaotgvoc7f4qa", 32) ^ -2696617146486123702L),
                        Float.intBitsToFloat(1092616192),
                        Float.intBitsToFloat(-1059061760),
                        Double.longBitsToDouble(Long.parseUnsignedLong("6sklvhikig5j2", 32) ^ 5882474674153592418L)
                     );
                     x.f(
                        Double.longBitsToDouble(Long.parseUnsignedLong("539a0eqcs7fde", 32) ^ 5883179366359481774L),
                        -1,
                        Double.longBitsToDouble(Long.parseUnsignedLong("emr0370hugpgq", 32) ^ -3126620501646481894L)
                     );
                  case -279756521:
                  default:
                     return (boolean)var10000;
               }
            case -1629957534:
               if (var1 instanceof mT) {
                  var3 = -2025444205 - (-1731801764) + -1336315094;
               } else {
                  var3 = (-96621741) / 5 ^ 1610739748;
               }
               break;
            case -1629957533:
               return (boolean)(1);
            case -1629957532:
               throw null;
         }
      }
   }

   @Override
   public int hashCode() {
      return 31 * Objects.hashCode(this.a) + Objects.hashCode(this.b);
   }

   @Override
   public String toString() {
      return "CommandPaletteItem[moduleReference=" + this.a + ", command=" + this.b + "]";
   }

}
