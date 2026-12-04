package com.nnpg.aliceclient.access.b;

import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.builder.RequiredArgumentBuilder;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.nnpg.aliceclient.bridge.SmpPlayerBridge;
import com.nnpg.aliceclient.bridge.builtin.CameraTweaksBridge;
import com.nnpg.aliceclient.bridge.builtin.SafeWalkBridge;
import com.nnpg.aliceclient.core.command.Command;
import com.nnpg.aliceclient.utils.InvUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Map.Entry;
import java.util.function.Supplier;
import java.util.stream.Collectors;
import net.minecraft.nbt.NbtCompound;

public final class dB extends Command {
   private static final String a;
   private static final String b;
   private final Supplier<an> c;
public dB(Supplier<an> var1) {
      super("profiles", "Lists, saves, loads and deletes profiles, and sets the servers that load one on join.");
      this.c = Objects.requireNonNull(var1, "profiles");
   }

   @Override
   public void build(LiteralArgumentBuilder<gV> var1) {
      ((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)var1.executes(
                        var1x -> this.b()
                     ))
                     .then(
                        ((LiteralArgumentBuilder)literal("list").executes(var1x -> this.b()))
                           .then(this.a().executes(var1x -> this.c((String)var1x.getArgument("name", String.class))))
                     ))
                  .then(literal("save").then(this.a().executes(var1x -> this.d((String)var1x.getArgument("name", String.class))))))
               .then(literal("load").then(this.a().executes(var1x -> this.e((String)var1x.getArgument("name", String.class))))))
            .then(literal("delete").then(this.a().executes(var1x -> this.f((String)var1x.getArgument("name", String.class))))))
         .then(
            ((LiteralArgumentBuilder)literal("server")
                  .then(
                     literal("add")
                        .then(
                           this.a()
                              .then(
                                 argument("address", StringArgumentType.word())
                                    .executes(var1x -> this.g((String)var1x.getArgument("name", String.class), (String)var1x.getArgument("address", String.class)))
                              )
                        )
                  ))
               .then(
                  literal("remove")
                     .then(
                        this.a()
                           .then(
                              argument("address", StringArgumentType.word())
                                 .executes(var1x -> this.h((String)var1x.getArgument("name", String.class), (String)var1x.getArgument("address", String.class)))
                           )
                     )
               )
         );
   }

   private RequiredArgumentBuilder<gV, String> a() {
      return argument("name", StringArgumentType.word()).suggests((var1, var2) -> {
         for (aR var4 : this.c.get().b()) {
            var2.suggest(var4.a());
         }

         return var2.buildFuture();
      });
   }

   private int b() {
      int var5 = -240811670;
      var5 = ne.z(var5, -826899087);
      switch (var5) {
         case 2115915710:
         default:
            List var1 = this.c.get().b();
            String var10001 = "--- Profiles (%d) ---";
            Object[] var10002 = new Object[1];
            var10002[0] = var1.size();
            this.info(var10001, var10002);
            Iterator var2 = var1.iterator();
            var5 = 362203923;
            var5 = ne.t(var5, 816381289);

            while (true) {
               switch (var5) {
                  case -1733455905:
                     return 1;
                  case -1733455904:
                  default:
                     if (var2.hasNext()) {
                        var5 = -385541011;
                        var5 = ne.u(var5, -1962360185);
                     } else {
                        var5 = -1515735061
                           - (1826430993)
                           - -559871400
                           - (-1048838749);
                     }
                     break;
                  case -1733455903:
                     aR var3 = (aR)var2.next();
                     List var4 = var3.b();
                     var10001 = "%s: %d modules, servers: %s";
                     var10002 = new Object[3];
                     var10002[0] = var3.a();
                     var10002[1] = var3.f().size();
                     int var10004 = 2;
                     if (var4.isEmpty()) {
                        var5 = 1045997159 * -55242153
                           ^ -762635562;
                     } else {
                        var5 = 387295355;
                        var5 = ne.v(var5, 1817471603);
                     }

                     String var10005;
                     switch (var5) {
                        case -1540501033:
                        default:
                           var10005 = "none";
                           var5 = -1778522436;
                           var5 = ne.w(var5, 611271443);
                           break;
                        case -1540501032:
                           var10005 = String.join(", ", var4);
                           var5 = -1778522436;
                           var5 = ne.x(var5, -153305584);
                           break;
                        case -1540501031:
                           throw null;
                     }

                     switch (var5) {
                        case -1606288872:
                           ci.c(
                              Double.longBitsToDouble(Long.parseUnsignedLong("dff8pqpkkok2m", 32) ^ -1707680275023245226L),
                              Double.longBitsToDouble(Long.parseUnsignedLong("d8s93decbpt13", 32) ^ -3138688520269532125L),
                              Double.longBitsToDouble(Long.parseUnsignedLong("ep56o62me5bca", 32) ^ 6009165506389650826L),
                              Float.intBitsToFloat(1065353216),
                              Float.intBitsToFloat(-1082130432),
                              Double.longBitsToDouble(Long.parseUnsignedLong("d278m7knn43gi", 32) ^ 1242736474222366226L)
                           );
                           return 1;
                        case -1606288871:
                        default:
                           var10002[var10004] = var10005;
                           this.info(var10001, var10002);
                           var5 = 362203923;
                           var5 = ne.y(var5, -1109723920);
                           continue;
                     }
                  case -1733455902:
                     return -7;
               }
            }
         case 2115915711:
            throw null;
      }
   }

   private int c(String var1) throws CommandSyntaxException {
      int var7 = (-717266848 * -1732769267 * (-263873859) + -1713757161) / 15
         ^ -760165643;
      aR var2;
      String var23;
      Object[] var25;
      int var10004;
      String var10005;
      switch (var7) {
         case 743564888:
            CameraTweaksBridge.onPerspectiveChanged();
            InvUtils.drop();
         case 743564887:
         default:
            var2 = this.i(var1);
            List var3 = var2.b();
            var23 = "--- Profile %s ---";
            var25 = new Object[1];
            var25[0] = var2.a();
            this.info(var23, var25);
            var23 = "Servers: %s";
            var25 = new Object[1];
            var10004 = 0;
            if (var3.isEmpty()) {
               var7 = (760631748 - -707050536) * -342959175 + (827234725);
            } else {
               var7 = -1353856356;
               var7 = ne.l(var7, -495514909);
            }

            switch (var7) {
               case 185371951:
                  throw null;
               case 185371952:
                  var10005 = String.join(", ", var3);
                  var7 = 1676675057;
                  var7 = ne.m(var7, -1240380604);
                  break;
               case 185371953:
               default:
                  var10005 = "none";
                  var7 = Math.max(
                        1676675057 * -1309957043 - (-902685770), 1219658245
                     )
                     ^ 204344703
                     ^ -1036713495;
            }
      }

      while (true) {
         switch (var7) {
            case -2035708270:
               jI.s(
                  (boolean)((int)-1919319501L ^ true),
                  (boolean)(0),
                  (boolean)(1),
                  (boolean)(0),
                  (boolean)(1),
                  (boolean)(0),
                  (boolean)((int)-1103079695L ^ true),
                  Long.parseUnsignedLong("61pqjr8hu6sr3", 32) ^ -6982641943631328100L,
                  Long.parseUnsignedLong("61e6gpmn30vgl", 32) ^ 6969550005165129237L,
                  1,
                  256,
                  15
               );
               rj.c(
                  Float.intBitsToFloat(1092616192),
                  Double.longBitsToDouble(Long.parseUnsignedLong("88nuspae2c70r", 32) ^ -4321524029654164453L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("9t5902jq1s7rd", 32) ^ -7019669169820000403L),
                  (boolean)((int)1134687940L ^ true),
                  -1,
                  2,
                  (boolean)((int)-1173841042L ^ true),
                  Float.intBitsToFloat(1065353216),
                  Float.intBitsToFloat(-1055916032),
                  (boolean)(1),
                  16,
                  -5,
                  (boolean)(0),
                  Float.intBitsToFloat(-1082130432)
               );
               var7 = ((1983169275) + 1210133984 + 1312567409) / (9)
                  ^ 1509002512;
               break;
            case -2035708269:
            default:
               var25[var10004] = var10005;
               this.info(var23, var25);
               ArrayList var4 = new ArrayList();
               Iterator var5 = var2.f().entrySet().iterator();
               var7 = -93657565 + -637971794 - -1297798763 - (-177111838);

               label66:
               while (true) {
                  Entry var6;
                  switch (var7) {
                     case 743281239:
                        var6 = (Entry)var5.next();
                        if (((NbtCompound)var6.getValue()).getBoolean("active", (boolean)(0))) {
                           var7 = -531127727;
                           var7 = ne.p(var7, -1015714873);
                        } else {
                           var7 = 1120861216 - (1802500474) + 1301847521;
                        }
                        break;
                     case 743281240:
                        py.O(
                           -1,
                           0,
                           2,
                           Double.longBitsToDouble(Long.parseUnsignedLong("5ctdadft2e90q", 32) ^ -1619701110234733542L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("75akk51pndt31", 32) ^ -3649441646573587359L),
                           8,
                           -1,
                           1,
                           -1
                        );
                        hD.e(
                           (boolean)(1),
                           (boolean)((int)-1611658534L ^ true),
                           (boolean)((int)-72929187L ^ true),
                           (boolean)(1)
                        );
                        var7 = -154971379;
                        var7 = ne.k(var7, -1204237587);
                        continue;
                     case 743281241:
                        var23 = "Active modules: %s";
                        var25 = new Object[1];
                        var10004 = 0;
                        if (var4.isEmpty()) {
                           var7 = ((1089564780) - -681202203) * 559659107
                                 + (936841198)
                              ^ 1887476743;
                        } else {
                           var7 = -1112770325;
                           var7 = ne.r(var7, -94798288);
                        }

                        switch (var7) {
                           case 2033307173:
                              oh.f(
                                 Double.longBitsToDouble(Long.parseUnsignedLong("aiv64pu88ndk0", 32) ^ -7598482075518519680L),
                                 Double.longBitsToDouble(Long.parseUnsignedLong("lsvmpeop765i", 32) ^ 5380384059565512882L),
                                 Double.longBitsToDouble(Long.parseUnsignedLong("3av2pkbt23vcl", 32) ^ 8441251633091968405L),
                                 Double.longBitsToDouble(Long.parseUnsignedLong("btshnle40niji", 32) ^ -9150690283002017166L)
                              );
                              gn.f(1);
                           case 2033307172:
                           default:
                              var10005 = "none";
                              var7 = 1966703694;
                              var7 = ne.s(var7, -1866575574);
                              break;
                           case 2033307174:
                              var10005 = String.join(", ", var4);
                              var7 = Math.max(
                                    (1966703694) + (1158339490)
                                       ^ -1659521215
                                       ^ 1067644691,
                                    903620963
                                 )
                                 ^ 1967943950;
                        }

                        switch (var7) {
                           case 1083201646:
                              SafeWalkBridge.endMove();
                              ki.a();
                           case 1083201645:
                           default:
                              var25[var10004] = var10005;
                              this.info(var23, var25);
                              return 1;
                        }
                     case 743281242:
                     default:
                        if (var5.hasNext()) {
                           var7 = -401087161;
                           var7 = ne.o(var7, -1034520774);
                        } else {
                           var7 = -212894404;
                           var7 = ne.n(var7, -1763897022);
                        }
                        continue;
                  }

                  while (true) {
                     switch (var7) {
                        case 620208261:
                           py.B(255, -1);
                        case 620208263:
                           var7 = -93657565;
                           var7 = ne.q(var7, -2101240768);
                           continue label66;
                        case 620208262:
                        default:
                           var4.add(((NbtCompound)var6.getValue()).getString("name", (String)var6.getKey()));
                           var7 = 1120861216 - (1802500474) + 1301847521;
                     }
                  }
               }
         }
      }
   }

   private int d(String var1) throws CommandSyntaxException {
      int var4 = -1194969087;
      var4 = ne.j(var4, 1474219066);

      while (true) {
         switch (var4) {
            case -250816319:
            default:
               if (!aR.j(var1)) {
                  var4 = -631277214;
                  var4 = ne.i(var4, -679173654);
               } else {
                  var4 = 2064362603 + (-1161805183) ^ -993577425;
               }
               break;
            case -250816317:
               an var2 = this.c.get();
               aR var3 = var2.f(var1);
               String var10001 = "Saved profile %s with %d active modules.";
               Object[] var10002 = new Object[2];
               var10002[0] = var3.a();
               var10002[1] = var2.i().size();
               this.info(var10001, var10002);
               return 1;
            case -250816316:
               mJ.d(
                  8,
                  0,
                  -7,
                  1,
                  -1,
                  10,
                  0,
                  2
               );
               vE.n(1, -1, 100);
            case -250816318:
               throw er.a(j());
         }
      }
   }

   private int e(String var1) throws CommandSyntaxException {
      int var5 = -1453769980;
      var5 = ne.D(var5, -452620445);

      while (true) {
         switch (var5) {
            case 1861168778:
            default:
               aR var2 = this.i(var1);
               an var3 = this.c.get();
               var3.g(var2.a());
               List var4 = var3.i();
               String var10001 = "Loaded profile %s. Active: %s.";
               Object[] var10002 = new Object[2];
               var10002[0] = var2.a();
               int var10004 = 1;
               if (var4.isEmpty()) {
                  var5 = Math.max(
                           (159396510) * (-2129198939) * -616710173, -410520751
                        )
                        * (-1775352281)
                     ^ -77017259;
               } else {
                  var5 = 1438472699;
                  var5 = ne.B(var5, -2086458425);
               }

               Object var10005;
               switch (var5) {
                  case 1537538048:
                     var10005 = var4.stream().map(var0 -> var0.title).collect(Collectors.joining(", "));
                     var5 = -1779107553;
                     var5 = ne.C(var5, 528460988);
                     break;
                  case 1537538049:
                     SmpPlayerBridge.ownSkin();
                     pH.e(
                        Float.intBitsToFloat(1073741824),
                        Float.intBitsToFloat(1073741824),
                        Float.intBitsToFloat(-1082130432),
                        Float.intBitsToFloat(-1090519040),
                        Float.intBitsToFloat(-1082130432)
                     );
                  case 1537538050:
                  default:
                     var10005 = "none";
                     var5 = (-1779107553 ^ -345189366 ^ 148878741)
                           * -2045124483
                           * (-131639167)
                        + (-1652367894);
               }

               switch (var5) {
                  case 1231000682:
                  default:
                     var10002[var10004] = var10005;
                     this.info(var10001, var10002);
                     return 1;
                  case 1231000683:
                     ey.i(2, -4);
                     return 15;
               }
            case 1861168779:
               kl.c(Double.longBitsToDouble(Long.parseUnsignedLong("4fdvdoqn017hf", 32) ^ -551710991751012817L), 2);
               mK.i(Double.longBitsToDouble(Long.parseUnsignedLong("2r7a0tc61ub3q", 32) ^ 3286854681315191930L));
               var5 = -2043872753 / (14) - 2068955535;
         }
      }
   }

   private int f(String var1) throws CommandSyntaxException {
      aR var2 = this.i(var1);
      this.c.get().h(var2.a());
      String var10001 = "Deleted profile %s.";
      Object[] var10002 = new Object[1];
      var10002[0] = var2.a();
      this.info(var10001, var10002);
      return 1;
   }

   private int g(String var1, String var2) throws CommandSyntaxException {
      int var6 = -1039098638 ^ -1114347387 ^ -2142755180;

      while (true) {
         switch (var6) {
            case -3353885:
            default:
               aR var3 = this.i(var1);
               if (!aR.k(var2)) {
                  var6 = 1629100539;
                  var6 = ne.d(var6, -369903960);
               } else {
                  var6 = 1599085573;
                  var6 = ne.c(var6, 490267258);
               }

               switch (var6) {
                  case 1979681330:
                     Iterator var4 = this.c.get().e(var2).iterator();
                     var6 = (
                           (-1951952542 + (359559201)) / (11) ^ 97299586
                        )
                        + (21506803);

                     while (true) {
                        switch (var6) {
                           case -203692325:
                              rb.m(
                                 0,
                                 0,
                                 1,
                                 Float.intBitsToFloat(1073741824),
                                 10
                              );
                              ar.i(
                                 Double.longBitsToDouble(Long.parseUnsignedLong("2nr0fntpkutq", 32) ^ -4701933391743124550L),
                                 Double.longBitsToDouble(Long.parseUnsignedLong("a4t74kgjh13et", 32) ^ 2127076317706882525L),
                                 Double.longBitsToDouble(Long.parseUnsignedLong("f9l5q010hsnr4", 32) ^ -5416499941564588188L),
                                 Double.longBitsToDouble(Long.parseUnsignedLong("5hgqn1f42gho9", 32) ^ 1772825111438051081L),
                                 Double.longBitsToDouble(Long.parseUnsignedLong("7g4p3obh92887", 32) ^ 8652298629040644359L),
                                 Double.longBitsToDouble(Long.parseUnsignedLong("1k3vkmop5j9o3", 32) ^ 6489674651430135555L),
                                 Double.longBitsToDouble(Long.parseUnsignedLong("r017cpenpo9u", 32) ^ 3634448219896602942L),
                                 Double.longBitsToDouble(Long.parseUnsignedLong("4jh8d06fhd49o", 32) ^ 703983217368535352L),
                                 Double.longBitsToDouble(Long.parseUnsignedLong("738jb2pm28s6l", 32) ^ 3568657498785476821L)
                              );
                              var6 = -1519196693;
                              var6 = ne.b(var6, 896319294);
                              break;
                           case -203692324:
                              if (!var3.d(var2)) {
                                 var6 = Math.max(-24667888 - (-1182747294), -689509315)
                                    - 1361771727;
                              } else {
                                 var6 = -772320046;
                                 var6 = ne.h(var6, -2068292828);
                              }
                              break;
                           case -203692323:
                              aR var5 = (aR)var4.next();
                              if (var5 != var3) {
                                 var6 = (259841957)
                                       / (8)
                                       / 15
                                       * (-512893075)
                                    ^ 148755734;
                              } else {
                                 var6 = -213921067;
                                 var6 = ne.f(var6, 525796099);
                              }

                              switch (var6) {
                                 case 16629013:
                                    var6 = -1951952542;
                                    var6 = ne.g(var6, -1350466131);
                                    continue;
                                 case 16629014:
                                    return 1;
                                 case 16629015:
                                 default:
                                    throw er.a(var2 + " already loads " + var5.a() + ".");
                              }
                           case -203692322:
                           default:
                              if (var4.hasNext()) {
                                 var6 = -1620714257;
                                 var6 = ne.e(var6, 1671641502);
                              } else {
                                 var6 = ((-884526044) * 886561 ^ -1035001100)
                                    + (1326207116);
                              }
                              break;
                           case -203692321:
                              throw er.a(var3.a() + " already loads on " + var2 + ".");
                           case -203692320:
                              String var10001 = "%s will load when you join %s.";
                              Object[] var10002 = new Object[2];
                              var10002[0] = var3.a();
                              var10002[1] = var2;
                              this.info(var10001, var10002);
                              return 1;
                        }
                     }
                  case 1979681331:
                  default:
                     throw er.a("A server address is one word, for example play.example.net.");
                  case 1979681332:
                     return 1;
               }
            case -3353884:
               gt.f(
                  (boolean)(1),
                  (boolean)((int)-2009512363L ^ true),
                  (boolean)((int)1806743302L ^ true),
                  (boolean)((int)136619855L ^ true),
                  (boolean)((int)-641217862L ^ true),
                  (boolean)(1)
               );
               var6 = (-1217331628) * (-1079954395) ^ -1943128511;
         }
      }
   }

   private int h(String var1, String var2) throws CommandSyntaxException {
      int var4 = Math.max(-2069993039 + (-1159805973), 755293429) + (-1274595676);
      switch (var4) {
         case -209427393:
            ey.B(
               5,
               10,
               2,
               -6,
               0,
               Float.intBitsToFloat(0)
            );
            return -1;
         case -209427392:
         default:
            aR var3 = this.i(var1);
            if (!var3.e(var2)) {
               var4 = (-775969421) * (-1449045657) - (164108746);
            } else {
               var4 = -711945183;
               var4 = ne.a(var4, -197383264);
            }

            switch (var4) {
               case -167781766:
                  String var10001 = "%s no longer loads on %s.";
                  Object[] var10002 = new Object[2];
                  var10002[0] = var3.a();
                  var10002[1] = var2;
                  this.info(var10001, var10002);
                  return 1;
               case -167781764:
                  af.s(0);
               case -167781765:
               default:
                  throw er.a(var3.a() + " does not load on " + var2 + ".");
            }
      }
   }

   private aR i(String var1) throws CommandSyntaxException {
      int var3 = 198533357;
      var3 = ne.A(var3, 720083047);
      switch (var3) {
         case -644328185:
         default:
            aR var2 = this.c.get().d(var1);
            if (var2 == null) {
               var3 = Math.max(-1805534966, 1621224796) / 6 + (563541508);
            } else {
               var3 = Math.max(-496181849, 1261069740) / 2 + (203210769);
            }

            switch (var3) {
               case 833745638:
                  bt.e(3785, Float.intBitsToFloat(1120403456));
                  nq.m(
                     Long.parseUnsignedLong("99njhnfqr56r2", 32) ^ -7719607659171505309L,
                     Long.parseUnsignedLong("57t4nqjomld0o", 32) ^ 6049627140304581657L,
                     6
                  );
                  return null;
               case 833745639:
                  return var2;
               case 833745640:
               default:
                  throw er.a("No profile named " + var1 + ".");
            }
         case -644328184:
            throw null;
      }
   }

   private static String j() {
      return "A profile name is one word of up to 32 characters.";
   }

   static {
      String[] var10000 = new String[2];
      _u("ߍ\u05f5۔۬Ѫևܔп\u05ecܣӳߢܚ", var10000, 0, 2, 2087953994);
      _s = var10000;
      a = _s[0];
      b = _s[1];
}

}
