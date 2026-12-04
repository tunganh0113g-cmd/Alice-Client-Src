package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.bridge.VelocityBridge;
import com.nnpg.aliceclient.bridge.builtin.SafeWalkBridge;
import com.nnpg.aliceclient.core.account.AccountType;
import com.nnpg.aliceclient.core.event.EventBus;
import com.nnpg.aliceclient.modules.autobuild.FluidWork;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.AbstractBlock.AbstractBlockState;
import net.minecraft.client.MinecraftClient;
import net.minecraft.util.BlockMirror;
import net.minecraft.util.BlockRotation;
import net.minecraft.util.math.BlockPos;

public final class qu {
   private final Method a;
   private final Method b;
   private final Method c;
   private final Object d;
   private final Object e;
   private final Method f;
   private final Method g;
   private final Method h;
   private final Method i;
   private final Method j;
   private final Method k;
   private final Method l;
   private final Method m;
   private final Method n;
   private final Method o;
   private final Method p;
   private final Method q;
   private final Method r;
   private final Method s;
   private final Method t;
   private final Method u;
   private final Method v;
   private final Method w;
   private final List<Object> x;
   private final Object y;
public qu() throws ReflectiveOperationException {
      Class var1 = Class.forName("fi.dy.masa.litematica.data.DataManager");
      this.a = var1.getMethod("getSchematicPlacementManager");
      this.b = this.a.getReturnType().getMethod("getAllSchematicsPlacements");
      Class var2 = Class.forName("fi.dy.masa.litematica.schematic.placement.SchematicPlacement");
      this.c = c(var2, "getSubRegionBoxes");
      this.d = Enum.valueOf(this.c.getParameterTypes()[0], "RENDERING_ENABLED");
      this.e = Enum.valueOf(this.c.getParameterTypes()[0], "PLACEMENT_ENABLED");
      this.f = var2.getMethod("getSchematic");
      this.g = this.f.getReturnType().getMethod("getMetadata");
      this.h = this.g.getReturnType().getMethod("getTimeModified");
      this.i = this.g.getReturnType().getMethod("getTotalBlocks");
      this.j = var2.getMethod("getEnabledRelativeSubRegionPlacements");
      Class var10001 = this.f.getReturnTypString var10002 = "getSubRegionContainer";
      Class[] var10003 = new Class[1];
      var10003[0] = String.class;
      this.k = var10001.getMethod(var10002, var10003);
      var10001 = this.f.getReturnTypvar10002 = "getAreaSize";
      var10003 = new Class[1];
      var10003[0] = String.class;
      this.l = var10001.getMethod(var10002, var10003);
      var10001 = this.k.getReturnTypvar10002 = "get";
      var10003 = new Class[3];
      var10003[0] = int.class;
      var10003[1] = int.class;
      var10003[2] = int.class;
      this.m = var10001.getMethod(var10002, var10003);
      Class var3 = Class.forName("fi.dy.masa.litematica.schematic.placement.SubRegionPlacement");
      this.o = var2.getMethod("getRotation");
      this.p = var2.getMethod("getMirror");
      this.q = var3.getMethod("getRotation");
      this.r = var3.getMethod("getMirror");
      var10001 = Class.forName("fi.dy.masa.litematica.util.PositionUtils");
      var10002 = "getTransformedPlacementPosition";
      var10003 = new Class[3];
      var10003[0] = BlockPos.class;
      var10003[1] = var2;
      var10003[2] = var3;
      this.n = var10001.getMethod(var10002, var10003);
      var10002 = "getRegionsTouchingChunk";
      var10003 = new Class[2];
      var10003[0] = int.class;
      var10003[1] = int.class;
      this.s = var2.getMethod(var10002, var10003);
      this.t = var1.getMethod("getRenderLayerRange");
      Class var4 = this.t.getReturnTypthis.u = var4.getMethod("getAxis");
      this.v = var4.getMethod("getLayerMin");
      this.w = var4.getMethod("getLayerMax");
      Class var5 = Class.forName("fi.dy.masa.litematica.config.Configs$Visuals");
      this.x = List.of(var5.getField("ENABLE_SCHEMATIC_RENDERING").get(null), var5.getField("ENABLE_SCHEMATIC_BLOCKS").get(null));
      this.y = Class.forName("fi.dy.masa.litematica.config.Configs$Generic").getField("PLACEMENT_REPLACE_BEHAVIOR").get(null);
   }

   public aU a(MinecraftClient var1) throws ReflectiveOperationException {
      int var42 = (474082581 - -303881986) * 165810293
         - -1438177060;
      switch (var42) {
         case 1864076710:
            throw null;
         case 1864076711:
         default:
            ArrayList var2 = new ArrayList();
            ArrayList var3 = new ArrayList();
            ArrayList var4 = new ArrayList();
            ArrayList var5 = new ArrayList();
            Iterator var6 = this.x.iterator();
            var42 = 1469905327
                  - 337836083
                  + (1085724763)
                  + -1386069169
               ^ 1350440073;

            while (true) {
               switch (var42) {
                  case 1642924463:
                  default:
                     if (var6.hasNext()) {
                        var42 = Math.max(1676122053 ^ 1476264941, -220559351)
                              / (3)
                           ^ 1890637244;
                     } else {
                        var42 = -597242575;
                        var42 = iU.w(var42, 1429018578);
                     }
                     break;
                  case 1642924464:
                     mK.a();
                     var42 = -1208023779;
                     var42 = iU.u(var42, -201629421);
                     break;
                  case 1642924465:
                     Object var44 = var6.next();
                     if (!Boolean.TRUE.equals(var44.getClass().getMethod("getBooleanValue").invoke(var44))) {
                        var42 = Math.max(
                              Math.max(
                                 Math.max(-741890985, 1429273114) - (-1734127068),
                                 311402655
                              ),
                              -1958703475
                           )
                           - -1680097218;
                     } else {
                        var42 = (1106171265) / 16
                           + (1779513067)
                           - (-142851101);
                     }

                     switch (var42) {
                        case 1991499872:
                           var42 = 1341161237;
                           var42 = iU.x(var42, -949199316);
                           continue;
                        case 1991499873:
                        default:
                           return new aU(List.of(), List.of(), List.of(), List.of());
                        case 1991499874:
                           return null;
                     }
                  case 1642924466:
                     Object var43 = fy.e(this.t);
                     String var7 = ((Enum)this.u.invoke(var43)).namint var8 = (Integer)this.v.invoke(var43);
                     int var9 = (Integer)this.w.invoke(var43);
                     String var10 = ((Enum)this.y.getClass().getMethod("getOptionListValue").invoke(this.y)).namif (!var10.equals("ALL")) {
                        var42 = -1713680928;
                        var42 = iU.z(var42, 413303172);
                     } else {
                        var42 = 136125136;
                        var42 = iU.y(var42, 702691194);
                     }

                     while (true) {
                        switch (var42) {
                           case 2114493784:
                              throw null;
                           case 2114493785:
                              var2.add(var10);
                              Object var11 = this.b.invoke(this.a.invoke(null));
                              if (var11 instanceof Iterable) {
                                 var42 = -1211237955;
                                 var42 = iU.E(var42, -1330406415);
                              } else {
                                 var42 = -1782187800;
                                 var42 = iU.D(var42, 1148040690);
                              }

                              switch (var42) {
                                 case 1940417892:
                                 default:
                                    Iterable var12 = (Iterable)var11;
                                    var42 = 1058950391;
                                    var42 = iU.F(var42, 1224188885);

                                    while (true) {
                                       switch (var42) {
                                          case 398028656:
                                          default:
                                             ArrayList var13 = new ArrayList();
                                             ArrayList var14 = new ArrayList();
                                             HashMap var15 = new HashMap();
                                             Iterator var16 = var12.iterator();
                                             var42 = (-1546741433) * 1033767689 / 16
                                                + 1318881384
                                                - (-96175548);

                                             label255:
                                             while (true) {
                                                switch (var42) {
                                                   case 1456653611:
                                                   default:
                                                      if (var16.hasNext()) {
                                                         var42 = -858412567;
                                                         var42 = iU.G(var42, 912292916);
                                                      } else {
                                                         var42 = (
                                                                  1081059941
                                                                     + -403151244
                                                                     + 21121490
                                                               )
                                                               * -2134398081
                                                               * (2145915127)
                                                            ^ -123365459;
                                                      }
                                                      break;
                                                   case 1456653612:
                                                      Object var46 = var16.next();
                                                      Method var110 = this.c;
                                                      Object[] var10002 = new Object[1];
                                                      var10002[0] = this.d;
                                                      Object var47 = var110.invoke(var46, var10002);
                                                      if (var47 instanceof Map) {
                                                         var42 = -1821729754;
                                                         var42 = iU.H(var42, 727614676);
                                                      } else {
                                                         var42 = 1195475113
                                                            - -1370004188;
                                                      }

                                                      switch (var42) {
                                                         case -1729487997:
                                                            throw null;
                                                         case -1729487996:
                                                         default:
                                                            Map var48 = (Map)var47;
                                                            var42 = (
                                                                     (415100905)
                                                                           / (10)
                                                                           * (898815927)
                                                                        ^ 1329832189
                                                                  )
                                                                  + (-2019582508)
                                                               ^ 1271401997;
                                                            switch (var42) {
                                                               case -1723154846:
                                                               default:
                                                                  var110 = this.c;
                                                                  var10002 = new Object[1];
                                                                  var10002[0] = this.e;
                                                                  Object var49 = var110.invoke(var46, var10002);
                                                                  if (var49 instanceof Map) {
                                                                     var42 = (
                                                                           1120095251 * -344937679
                                                                              ^ 1929547290
                                                                        )
                                                                        + (1173713632)
                                                                        + (775787608);
                                                                  } else {
                                                                     var42 = -1122342955
                                                                        + (922721064)
                                                                        - 695881666
                                                                        + 823403192;
                                                                  }

                                                                  switch (var42) {
                                                                     case -72100366:
                                                                        kF.h(1, 8);
                                                                     case -72100367:
                                                                     default:
                                                                        Map var50 = (Map)var49;
                                                                        var42 = (-452551821)
                                                                           - 1879792526
                                                                           - (488401201);

                                                                        while (true) {
                                                                           switch (var42) {
                                                                              case 1474221747:
                                                                                 Object var22 = this.f.invoke(var46);
                                                                                 md var23 = new md(var22);
                                                                                 if (!var15.containsKey(var23)) {
                                                                                    var42 = -937447042;
                                                                                    var42 = iU.J(var42, 1629309674);
                                                                                 } else {
                                                                                    var42 = 64974686;
                                                                                    var42 = iU.I(var42, 799634488);
                                                                                 }

                                                                                 while (true) {
                                                                                    switch (var42) {
                                                                                       case -230927422:
                                                                                          Object var51 = this.j.invoke(var46);
                                                                                          if (var51 instanceof Map) {
                                                                                             var42 = -143787029;
                                                                                             var42 = iU.L(var42, 885909492);
                                                                                          } else {
                                                                                             var42 = -357787750;
                                                                                             var42 = iU.K(var42, 1939675638);
                                                                                          }

                                                                                          switch (var42) {
                                                                                             case 2126072143:
                                                                                             default:
                                                                                                Map var52 = (Map)var51;
                                                                                                var42 = -932432488;
                                                                                                var42 = iU.M(var42, -1409218748);
                                                                                                Iterator var26;
                                                                                                switch (var42) {
                                                                                                   case -394243765:
                                                                                                      throw null;
                                                                                                   case -394243764:
                                                                                                   default:
                                                                                                      var26 = var50.entrySet().iterator();
                                                                                                      var42 = 1517897401;
                                                                                                      var42 = iU.N(var42, 1077463841);
                                                                                                }

                                                                                                label238:
                                                                                                while (true) {
                                                                                                   String var28;
                                                                                                   BlockPos var30;
                                                                                                   BlockPos var31;
                                                                                                   rT var32;
                                                                                                   switch (var42) {
                                                                                                      case -1421583083:
                                                                                                         bY.g(
                                                                                                            Double.longBitsToDouble(
                                                                                                               Long.parseUnsignedLong("bu65cbom00i1l", 32)
                                                                                                                  ^ -9153376722165413835L
                                                                                                            )
                                                                                                         );
                                                                                                      case -1421583081:
                                                                                                      default:
                                                                                                         if (var26.hasNext()) {
                                                                                                            var42 = 777968566
                                                                                                                  / (13)
                                                                                                               - (1284603827)
                                                                                                               - 196822988;
                                                                                                         } else {
                                                                                                            var42 = -258839968;
                                                                                                            var42 = iU.O(var42, 343132908);
                                                                                                         }
                                                                                                         continue;
                                                                                                      case -1421583082:
                                                                                                         var42 = -1546741433
                                                                                                               * 1033767689
                                                                                                               / (16)
                                                                                                            + (1318881384)
                                                                                                            - (-96175548);
                                                                                                         continue label255;
                                                                                                      case -1421583080:
                                                                                                         Entry var27 = (Entry)var26.next();
                                                                                                         var28 = (String)var27.getKey();
                                                                                                         Object var29 = var27.getValuvar30 = (BlockPos)var29.getClass()
                                                                                                            .getMethod("getPos1")
                                                                                                            .invoke(var29);
                                                                                                         var31 = (BlockPos)var29.getClass()
                                                                                                            .getMethod("getPos2")
                                                                                                            .invoke(var29);
                                                                                                         var32 = sC.aj(
                                                                                                            var30,
                                                                                                            var31,
                                                                                                            "Y",
                                                                                                            -2147483648,
                                                                                                            Integer.MAX_VALUE,
                                                                                                            var1.world.getBottomY(),
                                                                                                            var1.world.getBottomY()
                                                                                                               + var1.world.getHeight()
                                                                                                               - (1)
                                                                                                         );
                                                                                                         if (var32.a()) {
                                                                                                            var42 = (
                                                                                                                  (1881911979) / 8
                                                                                                                        + -66543732
                                                                                                                     ^ 131688535
                                                                                                               )
                                                                                                               - 1393978288;
                                                                                                         } else {
                                                                                                            var42 = -1753222551;
                                                                                                            var42 = iU.P(var42, -1269148359);
                                                                                                         }
                                                                                                   }

                                                                                                   while (true) {
                                                                                                      switch (var42) {
                                                                                                         case -1161752058:
                                                                                                         default:
                                                                                                            var42 = (1517897401)
                                                                                                                  / 16
                                                                                                                  * (-460231003)
                                                                                                                  / 9
                                                                                                               - (1279572534)
                                                                                                               + (-148328483);
                                                                                                            continue label238;
                                                                                                         case -1161752057:
                                                                                                            as.g(1);
                                                                                                            var42 = 634905463
                                                                                                                  / 9
                                                                                                                  * (165535515)
                                                                                                               ^ 639339887;
                                                                                                            break;
                                                                                                         case -1161752056:
                                                                                                            Object var33 = var52.get(var28);
                                                                                                            var110 = this.k;
                                                                                                            var10002 = new Object[1];
                                                                                                            var10002[0] = var28;
                                                                                                            Object var34 = var110.invoke(var22, var10002);
                                                                                                            var110 = this.l;
                                                                                                            var10002 = new Object[1];
                                                                                                            var10002[0] = var28;
                                                                                                            BlockPos var35 = (BlockPos)var110.invoke(
                                                                                                               var22, var10002
                                                                                                            );
                                                                                                            if (var33 != null) {
                                                                                                               var42 = 1995551627;
                                                                                                               var42 = iU.R(
                                                                                                                  var42, 187317210
                                                                                                               );
                                                                                                            } else {
                                                                                                               var42 = 1362970992;
                                                                                                               var42 = iU.Q(
                                                                                                                  var42, -1724378309
                                                                                                               );
                                                                                                            }

                                                                                                            while (true) {
                                                                                                               switch (var42) {
                                                                                                                  case 730024178:
                                                                                                                     throw new ReflectiveOperationException(
                                                                                                                        "raw region"
                                                                                                                     );
                                                                                                                  case 730024179:
                                                                                                                     FluidWork.iceUnobtainablmK.i(
                                                                                                                        Double.longBitsToDouble(
                                                                                                                           Long.parseUnsignedLong("1lg9cu5467jvi", 32)
                                                                                                                              ^ 6539557548731912178L
                                                                                                                        )
                                                                                                                     );
                                                                                                                     return null;
                                                                                                                  case 730024180:
                                                                                                                     vY var36 = sC.ah(
                                                                                                                        var30,
                                                                                                                        var35,
                                                                                                                        var3x -> {
                                                                                                                           Method var10000x = this.n;
                                                                                                                           Object[] var10002x = new Object[3];
                                                                                                                           var10002x[0] = var3x;
                                                                                                                           var10002x[1] = var46;
                                                                                                                           var10002x[2] = var33;
                                                                                                                           return (BlockPos)var10000x.invoke(
                                                                                                                              null, var10002x
                                                                                                                           );
                                                                                                                        }
                                                                                                                     );
                                                                                                                     ie var37 = ie.a(
                                                                                                                        (BlockRotation)this.o.invoke(var46),
                                                                                                                        (BlockMirror)this.p.invoke(var46),
                                                                                                                        (BlockRotation)this.q.invoke(var33),
                                                                                                                        (BlockMirror)this.r.invoke(var33)
                                                                                                                     );
                                                                                                                     HashMap var38 = new HashMap();
                                                                                                                     md var39 = new md(var46);
                                                                                                                     var2.add(
                                                                                                                        new kZ(
                                                                                                                           var39,
                                                                                                                           new md(var34),
                                                                                                                           var28,
                                                                                                                           var32,
                                                                                                                           var36,
                                                                                                                           var37
                                                                                                                        )
                                                                                                                     );
                                                                                                                     var4.add(var32);
                                                                                                                     kW var40 = new kW(
                                                                                                                        var39,
                                                                                                                        var28,
                                                                                                                        var34,
                                                                                                                        var32,
                                                                                                                        var36,
                                                                                                                        (var4x, var5x, var6x) -> {
                                                                                                                           Method var10001 = this.m;
                                                                                                                           Object[] var10003 = new Object[3];
                                                                                                                           var10003[0] = var4x;
                                                                                                                           var10003[1] = var5x;
                                                                                                                           var10003[2] = var6x;
                                                                                                                           return var38.computeIfAbsent(
                                                                                                                              (BlockState)var10001.invoke(
                                                                                                                                 var34, var10003
                                                                                                                              ),
                                                                                                                              var37::b
                                                                                                                           );
                                                                                                                        }
                                                                                                                     );
                                                                                                                     var13.add(var40);
                                                                                                                     if (var48.containsKey(var28)) {
                                                                                                                        var42 = Math.max(
                                                                                                                              1050396356,
                                                                                                                              -126559378
                                                                                                                           )
                                                                                                                           ^ 620449912;
                                                                                                                     } else {
                                                                                                                        var42 = 1159678852;
                                                                                                                        var42 = iU.U(
                                                                                                                           var42,
                                                                                                                           -566981542
                                                                                                                        );
                                                                                                                     }

                                                                                                                     while (true) {
                                                                                                                        switch (var42) {
                                                                                                                           case 442537658:
                                                                                                                              tV.j(
                                                                                                                                 Double.longBitsToDouble(
                                                                                                                                    Long.parseUnsignedLong(
                                                                                                                                          "2njt8sa5lasoi", 32
                                                                                                                                       )
                                                                                                                                       ^ 7776494872539001618L
                                                                                                                                 )
                                                                                                                              );
                                                                                                                              var42 = Math.max(
                                                                                                                                       -1813389102,
                                                                                                                                       -1604041442
                                                                                                                                    )
                                                                                                                                    * -2131126057
                                                                                                                                 ^ 879652671;
                                                                                                                              break;
                                                                                                                           case 442537659:
                                                                                                                              var42 = 1517897401
                                                                                                                                    / (
                                                                                                                                       16
                                                                                                                                    )
                                                                                                                                    * (
                                                                                                                                       -460231003
                                                                                                                                    )
                                                                                                                                    / 9
                                                                                                                                 - (
                                                                                                                                    1279572534
                                                                                                                                 )
                                                                                                                                 + (
                                                                                                                                    -148328483
                                                                                                                                 );
                                                                                                                              continue label238;
                                                                                                                           case 442537660:
                                                                                                                           default:
                                                                                                                              rT var41 = sC.aj(
                                                                                                                                 var30,
                                                                                                                                 var31,
                                                                                                                                 var7,
                                                                                                                                 var8,
                                                                                                                                 var9,
                                                                                                                                 var1.world.getBottomY(),
                                                                                                                                 var1.world.getBottomY()
                                                                                                                                    + var1.world.getHeight()
                                                                                                                                    - (
                                                                                                                                       1
                                                                                                                                    )
                                                                                                                              );
                                                                                                                              if (!var41.a()) {
                                                                                                                                 var42 = -2131754713;
                                                                                                                                 var42 = iU.W(
                                                                                                                                    var42,
                                                                                                                                    1760197854
                                                                                                                                 );
                                                                                                                                 switch (var42) {
                                                                                                                                    case 2126229220:
                                                                                                                                       ai.i(
                                                                                                                                          -2,
                                                                                                                                          8,
                                                                                                                                          0,
                                                                                                                                          4099,
                                                                                                                                          (boolean)((int)-1322474444L
                                                                                                                                             ^ true),
                                                                                                                                          -1,
                                                                                                                                          (boolean)(1),
                                                                                                                                          -1,
                                                                                                                                          -1,
                                                                                                                                          (boolean)(1),
                                                                                                                                          0
                                                                                                                                       );
                                                                                                                                       return null;
                                                                                                                                    case 2126229221:
                                                                                                                                    default:
                                                                                                                                       var3.add(var41);
                                                                                                                                       var14.add(
                                                                                                                                          new vv(var40, var41)
                                                                                                                                       );
                                                                                                                                       var42 = 1159678852;
                                                                                                                                       var42 = iU.X(
                                                                                                                                          var42, -202683420
                                                                                                                                       );
                                                                                                                                 }
                                                                                                                              } else {
                                                                                                                                 var42 = 1159678852;
                                                                                                                                 var42 = iU.V(var42, 1249924365);
                                                                                                                              }
                                                                                                                        }
                                                                                                                     }
                                                                                                                  case 730024181:
                                                                                                                     if (var35 == null) {
                                                                                                                        var42 = 1362970992;
                                                                                                                        var42 = iU.T(
                                                                                                                           var42,
                                                                                                                           -162062351
                                                                                                                        );
                                                                                                                     } else {
                                                                                                                        var42 = Math.max(
                                                                                                                                 -1026026060,
                                                                                                                                 -2136922355
                                                                                                                              )
                                                                                                                              * 505908935
                                                                                                                           - -1547280177
                                                                                                                           - -383447767;
                                                                                                                     }
                                                                                                                     break;
                                                                                                                  case 730024182:
                                                                                                                  default:
                                                                                                                     if (var34 != null) {
                                                                                                                        var42 = -2049435551;
                                                                                                                        var42 = iU.S(
                                                                                                                           var42,
                                                                                                                           392389340
                                                                                                                        );
                                                                                                                     } else {
                                                                                                                        var42 = Math.max(
                                                                                                                                 Math.max(
                                                                                                                                    1362970992
                                                                                                                                       ^ -275971576,
                                                                                                                                    -1478691658
                                                                                                                                 ),
                                                                                                                                 -1891854923
                                                                                                                              )
                                                                                                                              * -545825681
                                                                                                                           + (-2060750870);
                                                                                                                     }
                                                                                                               }
                                                                                                            }
                                                                                                      }
                                                                                                   }
                                                                                                }
                                                                                             case 2126072144:
                                                                                                throw new ReflectiveOperationException("subregions");
                                                                                             case 2126072145:
                                                                                                break label255;
                                                                                          }
                                                                                       case -230927421:
                                                                                          throw null;
                                                                                       case -230927420:
                                                                                       default:
                                                                                          Object var24 = this.g.invoke(var22);
                                                                                          hK var25 = new hK(
                                                                                             var23, (Long)this.h.invoke(var24), (Integer)this.i.invoke(var24)
                                                                                          );
                                                                                          var15.put(var23, var25);
                                                                                          var2.add(var25);
                                                                                          var42 = 50554540
                                                                                             + -281481962;
                                                                                    }
                                                                                 }
                                                                              case 1474221748:
                                                                              default:
                                                                                 if (var50.isEmpty()) {
                                                                                    var42 = Math.max(1182876591, 968438921)
                                                                                          * (-482524277)
                                                                                       + -314226255;
                                                                                 } else {
                                                                                    var42 = Math.max(
                                                                                          Math.max(
                                                                                                2110031973 ^ 1665919938,
                                                                                                1836096324
                                                                                             )
                                                                                             - -1718147506,
                                                                                          1845497744
                                                                                       )
                                                                                       + -371275997;
                                                                                 }
                                                                                 break;
                                                                              case 1474221749:
                                                                                 return null;
                                                                              case 1474221750:
                                                                                 var42 = (-1546741433)
                                                                                       * (1033767689)
                                                                                       / 16
                                                                                    + 1318881384
                                                                                    - -96175548;
                                                                                 continue label255;
                                                                           }
                                                                        }
                                                                     case -72100365:
                                                                        throw new ReflectiveOperationException("enabled region boxes");
                                                                  }
                                                               case -1723154845:
                                                                  return null;
                                                            }
                                                         case -1729487995:
                                                            throw new ReflectiveOperationException("region boxes");
                                                      }
                                                   case 1456653613:
                                                      break label255;
                                                   case 1456653614:
                                                      HashMap var45 = new HashMap();
                                                      Iterator var17 = var14.iterator();
                                                      var42 = 1463327637;
                                                      var42 = iU.Y(var42, 115657847);

                                                      label210:
                                                      while (true) {
                                                         vv var18;
                                                         kW var19;
                                                         cP var10000;
                                                         label205:
                                                         switch (var42) {
                                                            case -1110111763:
                                                               return new aU(List.copyOf(var2), List.copyOf(var3), List.copyOf(var5), List.copyOf(var4));
                                                            case -1110111762:
                                                               var18 = (vv)var17.next();
                                                               var19 = var18.a();
                                                               List var20 = var13.stream().filter(var1x -> var1x.e().c(var18.b())).toList();
                                                               if (var20.size() == (1)) {
                                                                  var42 = -246062236;
                                                                  var42 = iU.ab(var42, -1525314866);
                                                               } else {
                                                                  var42 = 361465767;
                                                                  var42 = iU.aa(var42, 2005564636);
                                                               }

                                                               switch (var42) {
                                                                  case -1095624715:
                                                                     EventBus.pp$a4d8f9a5$isPowerOfTen(Long.parseUnsignedLong("753gksa1ms3ke", 32) ^ 8254558130116890252L);
                                                                  case -1095624714:
                                                                     var10000 = (var5x, var6x, var7x) -> this.b(
                                                                        var19.f().a(var5x, var6x, var7x), var20, var10, var45
                                                                     );
                                                                     var42 = -2014210459;
                                                                     var42 = iU.ad(var42, -577262629);
                                                                     break label205;
                                                                  case -1095624713:
                                                                  default:
                                                                     var10000 = var19.g();
                                                                     var42 = -2014210459;
                                                                     var42 = iU.ac(var42, 1347896663);
                                                                     break label205;
                                                               }
                                                            case -1110111761:
                                                            default:
                                                               if (var17.hasNext()) {
                                                                  var42 = -1845070244;
                                                                  var42 = iU.Z(var42, -1594187657);
                                                               } else {
                                                                  var42 = Math.max(
                                                                           Math.max(
                                                                              Math.max(1177735924, -352773787),
                                                                              1198142670
                                                                           ),
                                                                           -1674857487
                                                                        )
                                                                        / 10
                                                                     ^ -1158598250;
                                                               }
                                                               continue;
                                                            case -1110111760:
                                                               com.nnpg.aliceclient.access.b.t.m(
                                                                  Float.intBitsToFloat(0),
                                                                  Float.intBitsToFloat(1073741824),
                                                                  Float.intBitsToFloat(0),
                                                                  Double.longBitsToDouble(Long.parseUnsignedLong("6keabobakp22f", 32) ^ 6181555263717017679L),
                                                                  (boolean)((int)-343575197L ^ true),
                                                                  Double.longBitsToDouble(Long.parseUnsignedLong("o9kq55sql0n1", 32) ^ 875556680495694561L),
                                                                  Double.longBitsToDouble(Long.parseUnsignedLong("84tk6k9nsufaq", 32) ^ -4434208750880998054L),
                                                                  Double.longBitsToDouble(Long.parseUnsignedLong("70a8lu0r52mon", 32) ^ 3470329109313313559L),
                                                                  (boolean)(1),
                                                                  (boolean)((int)2010248429L ^ true)
                                                               );
                                                               SafeWalkBridge.beginMovreturn null;
                                                         }

                                                         while (true) {
                                                            switch (var42) {
                                                               case 1023619653:
                                                                  pq.z(
                                                                     Double.longBitsToDouble(Long.parseUnsignedLong(z[34], 32) ^ 2343195647953816907L),
                                                                     (boolean)((int)1687350275L ^ true),
                                                                     Double.longBitsToDouble(Long.parseUnsignedLong("8ct7tlgmfjihd", 32) ^ 4149220072645839405L)
                                                                  );
                                                                  var42 = 2026484041;
                                                                  var42 = iU.v(var42, 698248378);
                                                                  break;
                                                               case 1023619654:
                                                               default:
                                                                  cP var21 = var10000;
                                                                  var5.add(new ax(var18.b(), var19.f(), var21));
                                                                  var42 = (
                                                                           (1463327637)
                                                                                 / 6
                                                                                 / 14
                                                                              - 1309011838
                                                                        )
                                                                        / 8
                                                                     - 948662853;
                                                                  continue label210;
                                                            }
                                                         }
                                                      }
                                                }
                                             }

                                             bp.j(
                                                0,
                                                3,
                                                Double.longBitsToDouble(Long.parseUnsignedLong("9r9rrm7ntfe4m", 32) ^ 6751876270521825430L)
                                             );
                                             return null;
                                          case 398028657:
                                             vS.k(2, (boolean)(1));
                                             py.G(2, 0);
                                             var42 = (Math.max(82300498, 1062022645) ^ -761535962)
                                                - -443117066;
                                       }
                                    }
                                 case 1940417893:
                                    throw null;
                                 case 1940417894:
                                    throw new ReflectiveOperationException("placement list");
                              }
                           case 2114493786:
                              throw new ReflectiveOperationException("unknown schematic replace behavior");
                           case 2114493787:
                           default:
                              if (!var10.equals("NONE")) {
                                 var42 = 1881113445;
                                 var42 = iU.B(var42, 1455159240);
                              } else {
                                 var42 = 136125136;
                                 var42 = iU.A(var42, 1606966722);
                              }
                              break;
                           case 2114493788:
                              if (!var10.equals("WITH_NON_AIR")) {
                                 var42 = -1427705851 / (5)
                                    ^ -1863163500;
                              } else {
                                 var42 = 136125136;
                                 var42 = iU.C(var42, -279438438);
                              }
                        }
                     }
               }
            }
      }
   }

   private BlockState b(BlockPos var1, List<kW> var2, String var3, Map<kp, List<String>> var4) throws ReflectiveOperationException {
      int var16 = (Math.max(1829477158, 902262416) + -617758052) / 5
         + (-1199939059);
      switch (var16) {
         case -957595237:
            nf.e(
               Double.longBitsToDouble(Long.parseUnsignedLong("ck9isomvnfeda", 32) ^ 8491076151844256170L),
               Double.longBitsToDouble(Long.parseUnsignedLong("8d9q4mgilvl26", 32) ^ -4132258592577301434L),
               Double.longBitsToDouble(Long.parseUnsignedLong("eoin1jdgv7uj6", 32) ^ -3189989328559015322L),
               Double.longBitsToDouble(Long.parseUnsignedLong("dolhm8u2t8dh", 32) ^ -5110827248040107599L)
            );
            VelocityBridge.shouldCancelFishingRod();
         case -957595238:
         default:
            LinkedHashMap var5 = new LinkedHashMap();
            Iterator var6 = var2.iterator();
            var16 = 296890608;
            var16 = iU.b(var16, -402716464);

            label138:
            while (true) {
               kW var18;
               switch (var16) {
                  case -1803876274:
                     nd.i(
                        (boolean)(1),
                        Long.parseUnsignedLong("8v6i91n6kmvml", 32) ^ -8099080656244736363L,
                        Long.parseUnsignedLong("6nv5q17hsr6uc", 32) ^ 7781298807828749262L,
                        Long.parseUnsignedLong("d04apdv19mmc0", 32) ^ -3453881102675256959L
                     );
                     iC.j(32, 0, 16, -13816);
                  case -1803876271:
                     var18 = (kW)var6.next();
                     if (var18.e().b(var1)) {
                        var16 = -1585749192;
                        var16 = iU.d(var16, 2050478075);
                     } else {
                        var16 = (-886481561 + -287116969)
                              / (10)
                           - (151589610);
                     }
                     break;
                  case -1803876273:
                     BlockState var17 = null;
                     Iterator var7 = var5.entrySet().iterator();
                     var16 = 48716394;
                     var16 = iU.f(var16, -1257109232);

                     label130:
                     while (true) {
                        Entry var8;
                        kp var9;
                        List var10;
                        switch (var16) {
                           case 455221604:
                              return var17;
                           case 455221606:
                              pI.c(
                                 -8,
                                 2,
                                 (boolean)(0),
                                 (boolean)((int)1687491183L ^ true),
                                 2
                              );
                              sp.a();
                           case 455221605:
                              var8 = (Entry)var7.next();
                              var9 = new kp((md)var8.getKey(), sC.ac(var1));
                              var10 = (List)var4.get(var9);
                              if (var10 == null) {
                                 var16 = Math.max(
                                       Math.max((1001845930) - (-391125142), -1624956759),
                                       -1842919427
                                    )
                                    + (-2067789155);
                              } else {
                                 var16 = 139076128;
                                 var16 = iU.h(var16, 935938797);
                              }
                              break;
                           case 455221607:
                           default:
                              if (var7.hasNext()) {
                                 var16 = 89468483;
                                 var16 = iU.g(var16, 2047710087);
                              } else {
                                 var16 = -1277624566 * -1301579773 + (-1159957434);
                              }
                              continue;
                        }

                        label126:
                        while (true) {
                           switch (var16) {
                              case -674818084:
                                 Iterator var19 = var10.iterator();
                                 var16 = -804590783;
                                 var16 = iU.m(var16, 1475258950);

                                 label124:
                                 while (true) {
                                    BlockState var22;
                                    label119:
                                    switch (var16) {
                                       case 1860547314:
                                          String var20 = (String)var19.next();
                                          kW var21 = (kW)((Map)var8.getValue()).get(var20);
                                          if (var21 == null) {
                                             var16 = 48340507;
                                             var16 = iU.p(var16, -187674316);
                                          } else {
                                             var16 = -842499545;
                                             var16 = iU.o(var16, -1524860795);
                                          }

                                          switch (var16) {
                                             case 861366249:
                                                var22 = var21.a(var1);
                                                if (sC.ai(var3, var17, var22, AbstractBlockState::isAir, var0 -> var0.isOf(Blocks.STRUCTURE_VOID))) {
                                                   var16 = -858163917;
                                                   var16 = iU.r(var16, 310234755);
                                                } else {
                                                   var16 = (-241044365 + 1831396387 ^ 555346586)
                                                            * (1639434509)
                                                         - (11743699)
                                                      ^ 1227420792;
                                                }
                                                break label119;
                                             case 861366250:
                                                break label126;
                                             case 861366251:
                                             default:
                                                var16 = -804590783;
                                                var16 = iU.q(var16, -376237323);
                                                continue;
                                          }
                                       case 1860547315:
                                       default:
                                          if (var19.hasNext()) {
                                             var16 = Math.max(
                                                   -1513834877 / 3 / (14)
                                                      ^ 1745219193,
                                                   1019573684
                                                )
                                                - -840973630;
                                          } else {
                                             var16 = 77191677;
                                             var16 = iU.n(var16, -1612519921);
                                          }
                                          continue;
                                       case 1860547316:
                                          nA.b();
                                          AccountType.values();
                                          var16 = -1146847457;
                                          var16 = iU.a(var16, -2037356151);
                                          continue;
                                       case 1860547317:
                                          var16 = (48716394)
                                             - (33579097)
                                             + (-1519512322)
                                             - (2042026358)
                                             - (870647671)
                                             - -577303365;
                                          continue label130;
                                    }

                                    while (true) {
                                       switch (var16) {
                                          case -389205840:
                                             throw null;
                                          case -389205839:
                                             var16 = -804590783;
                                             var16 = iU.t(var16, -1760996011);
                                             continue label124;
                                          case -389205838:
                                          default:
                                             var17 = var22;
                                             var16 = -241044365;
                                             var16 = iU.s(var16, -361775039);
                                       }
                                    }
                                 }
                              case -674818083:
                              default:
                                 Method var10000 = this.s;
                                 Object var10001 = ((md)var8.getKey()).a();
                                 Object[] var10002 = new Object[2];
                                 var10002[0] = var1.getX() >> 4;
                                 var10002[1] = var1.getZ() >> (4);
                                 Object var11 = var10000.invoke(var10001, var10002);
                                 if (var11 instanceof Iterable) {
                                    var16 = -638756545;
                                    var16 = iU.j(var16, 1104634360);
                                 } else {
                                    var16 = 1510439057;
                                    var16 = iU.i(var16, 539168282);
                                 }

                                 switch (var16) {
                                    case 419023872:
                                       break label126;
                                    case 419023873:
                                       throw new ReflectiveOperationException("chunk region order");
                                    case 419023874:
                                    default:
                                       Iterable var12 = (Iterable)var11;
                                       var16 = Math.max(
                                             833504402 / 7
                                                ^ -536105962
                                                ^ 409062142,
                                             1112259262
                                          )
                                          - (2023267850);
                                       ArrayList var13;
                                       Iterator var14;
                                       switch (var16) {
                                          case -911008589:
                                             throw null;
                                          case -911008588:
                                          default:
                                             var13 = new ArrayList();
                                             var14 = var12.iterator();
                                             var16 = -42373122
                                                   / (4)
                                                   * -996972989
                                                + (1774705223);
                                       }

                                       while (true) {
                                          switch (var16) {
                                             case -1407062460:
                                                Object var15 = var14.next();
                                                var13.add((String)var15);
                                                var16 = -1323653924;
                                                var16 = iU.l(var16, -910712053);
                                                break;
                                             case -1407062459:
                                                qa.d(
                                                   Double.longBitsToDouble(Long.parseUnsignedLong("ekdcun1np70b7", 32) ^ -1570174380085640857L),
                                                   4,
                                                   false
                                                );
                                                var16 = -1267967712
                                                   + (-1653188935)
                                                   + (-118108048)
                                                   + -470264493;
                                                break;
                                             case -1407062458:
                                                var10 = List.copyOf(var13);
                                                var4.put(var9, var10);
                                                var16 = Math.max(139076128 - -2053405309, 212441130)
                                                   ^ -613511178;
                                                continue label126;
                                             case -1407062457:
                                             default:
                                                if (var14.hasNext()) {
                                                   var16 = -2080960786;
                                                   var16 = iU.k(var16, 721061370);
                                                } else {
                                                   var16 = Math.max(-2099613971, 406595208)
                                                         / (11)
                                                         * 88586593
                                                      ^ 1218264518;
                                                }
                                          }
                                       }
                                 }
                              case -674818082:
                                 AccountType.values();
                                 return null;
                           }
                        }

                        mK.h(
                           2.0,
                           Double.longBitsToDouble(Long.parseUnsignedLong("6v5pdiikgbep1", 32) ^ 5798153161776937761L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("566o7965s9a4j", 32) ^ 7848374788082149523L)
                        );
                        return null;
                     }
                  case -1803876272:
                  default:
                     if (var6.hasNext()) {
                        var16 = 1919191553 / (14)
                           - -1949226629
                           - 1117632889
                           - (-1522412175);
                     } else {
                        var16 = 1649984623;
                        var16 = iU.c(var16, -2129560257);
                     }
                     continue;
               }

               while (true) {
                  switch (var16) {
                     case -268949464:
                        throw null;
                     case -268949463:
                        var16 = Math.max(296890608, -23088525) + (1846704464)
                           ^ -339762672;
                        continue label138;
                     case -268949462:
                     default:
                        var5.computeIfAbsent(var18.b(), var0 -> new HashMap<>()).put(var18.c(), var18);
                        var16 = -1925663080;
                        var16 = iU.e(var16, -1876113606);
                  }
               }
            }
      }
   }

   private static Method c(Class<?> var0, String var1) throws NoSuchMethodException {
      int var6 = 1282048874;
      var6 = iU.aj(var6, -683143153);

      while (true) {
         switch (var6) {
            case 1821172238:
            default:
               Method[] var2 = var0.getMethods();
               int var3 = var2.length;
               int var4 = 0;
               var6 = Math.max(-879253015, -1144314291) / (3)
                  ^ 1175681840;

               label57:
               while (true) {
                  Method var5;
                  switch (var6) {
                     case -1466656642:
                     default:
                        if (var4 < var3) {
                           var6 = 1228038623;
                           var6 = iU.ae(var6, -1368151357);
                        } else {
                           var6 = (-1152171121 + (-812683912)) * 1107829781
                                 + 1446386689
                              ^ 1501496811;
                        }
                        continue;
                     case -1466656641:
                        throw new NoSuchMethodException(var1);
                     case -1466656640:
                        throw null;
                     case -1466656639:
                        var5 = var2[var4];
                        if (var5.getName().equals(var1)) {
                           var6 = (
                                 (210110004) + (-1486278957) + (1044404684)
                                    ^ -623744219
                              )
                              + 822710543;
                        } else {
                           var6 = 794594293 / (3) - (-1245573896);
                        }
                  }

                  while (true) {
                     switch (var6) {
                        case 1510438658:
                           return var5;
                        case 1510438659:
                           if (var5.getParameterTypes()[0].isEnum()) {
                              var6 = -629294668;
                              var6 = iU.ah(var6, 829211274);
                           } else {
                              var6 = 794594293;
                              var6 = iU.ag(var6, -1975177508);
                           }
                           break;
                        case 1510438660:
                           var4++;
                           var6 = -879253015;
                           var6 = iU.ai(var6, 258613093);
                           continue label57;
                        case 1510438661:
                        default:
                           if (var5.getParameterCount() == 1) {
                              var6 = (-1813810383) + (-1422207364) ^ 1696153262;
                           } else {
                              var6 = 794594293;
                              var6 = iU.af(var6, 729308295);
                           }
                           break;
                        case 1510438662:
                           throw null;
                     }
                  }
               }
            case 1821172239:
               ny.i(
                  Double.longBitsToDouble(Long.parseUnsignedLong("3pgngcqbg4oos", 32) ^ -8992861182494612708L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("46as4uiiaml4a", 32) ^ 4840108410809308298L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("6r0fff7snrt45", 32) ^ -5936325426648583035L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("3eaqj8agublln", 32) ^ -8585176719002577225L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("demmbbemhtm3f", 32) ^ 7546567720219629679L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("6ojqjs3fk6nn7", 32) ^ -3188737785871507737L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("8povnp6gukrmv", 32) ^ -5542814270985965857L),
                  0,
                  Float.intBitsToFloat(1065353216)
               );
               bt.j(0, -1, Float.intBitsToFloat(1073741824));
               var6 = ((2068421608) / 16 + -805470404 + (689411765))
                     * -1250197943
                  - (-171137805);
         }
      }
   }

}
