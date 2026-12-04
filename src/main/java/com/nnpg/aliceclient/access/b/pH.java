package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.bridge.NoPushBridge;
import com.nnpg.aliceclient.core.module.AttachmentScope;
import com.nnpg.aliceclient.core.module.Module;
import java.util.Iterator;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldExtractionContext;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderEvents;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.render.entity.state.EntityRenderState;
import net.minecraft.client.render.entity.state.PlayerEntityRenderState;
import net.minecraft.client.world.ClientWorld;

public final class pH {
   private final uW a = new uW();
   private ClientPlayerEntity b;
   private ClientWorld c;
   private AttachmentScope.Reference<Module> d;
public void a(AttachmentScope var1, AttachmentScope.Reference<Module> var2) {
      int var4 = 1556594080;
      var4 = cZ.N(var4, -1694227185);

      while (true) {
         switch (var4) {
            case 1082308643:
               AttachmentScope.Reference var3 = var1.retain(this);
               WorldRenderEvents.END_EXTRACTION.register(new uc(var3));
               this.d = var2;
               return;
            case 1082308644:
            default:
               if (this.d != var2) {
                  var4 = 1301630256;
                  var4 = cZ.K(var4, -2084140522);
               } else {
                  var4 = 942868134 * (-322162203) - (498073688);
               }
               break;
            case 1082308645:
               if (!var1.isClosed()) {
                  var4 = (1032183637 - 849948612 - (-1828082061))
                        / (10)
                     - (-881276940);
               } else {
                  var4 = -360501341;
                  var4 = cZ.L(var4, -975860799);
               }
               break;
            case 1082308646:
               return;
            case 1082308647:
               oX.c(Double.longBitsToDouble(Long.parseUnsignedLong("5sqe8a8ru91eu", 32) ^ 7032872548566336990L));
               ci.r(
                  Double.longBitsToDouble(Long.parseUnsignedLong("eh71kbdau1o2t", 32) ^ -6297100612083326883L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("bml02lmb5hdit", 32) ^ -336641127570950563L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("ferj6d3bg33ak", 32) ^ -5224625917233361580L),
                  Float.intBitsToFloat(1065353216),
                  Float.intBitsToFloat(1073741824),
                  Double.longBitsToDouble(Long.parseUnsignedLong("8s63rrmsrorme", 32) ^ -3595988110221218098L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("8217r096vi3eg", 32) ^ 4536526711985606096L)
               );
               return;
            case 1082308648:
               if (var2.get() == null) {
                  var4 = 942868134 * -322162203 - (498073688);
               } else {
                  var4 = 2137557888;
                  var4 = cZ.M(var4, 1504543079);
               }
         }
      }
   }

   public void b(ClientPlayerEntity var1, ClientWorld var2, long var3, float var5, float var6) {
      int var7 = Math.max(Math.max(-1154862791, -375496025), -251316644)
            / (8)
            / (2)
         - -1346862459;

      while (true) {
         switch (var7) {
            case 1331155162:
               this.c();
               var7 = -982096077;
               var7 = cZ.i(var7, 1558798400);
               break;
            case 1331155163:
               jV.y(
                  (boolean)(1),
                  (boolean)(0),
                  -1,
                  -1,
                  -1,
                  (boolean)(1),
                  10,
                  0,
                  31
               );
               tm.h(0);
               var7 = 475784360;
               var7 = cZ.a(var7, -1470002500);
               break;
            case 1331155164:
               if (Float.isFinite(var5)) {
                  var7 = -492222812;
                  var7 = cZ.f(var7, -157029369);
               } else {
                  var7 = -2006171294;
                  var7 = cZ.e(var7, -583281720);
               }
               break;
            case 1331155165:
               if (!Float.isFinite(var6)) {
                  var7 = (
                           Math.max(-2006171294 ^ 847190854, -1632122185)
                              + -528350695
                        )
                        * (-7036677)
                     + 1325154576;
               } else {
                  var7 = (-1935763707 ^ 1454328743 ^ -277146840) + (437059924);
               }
               break;
            case 1331155166:
               if (this.b == var1) {
                  var7 = Math.max(
                        Math.max(-1884888308 + (-1590749832), 180612148),
                        -283222967
                     )
                     + 511826014;
               } else {
                  var7 = -1584893509;
                  var7 = cZ.g(var7, -1966866214);
               }
               break;
            case 1331155167:
               this.c();
               return;
            case 1331155168:
               this.b = var1;
               this.c = var2;
               this.a.a(var3, var5, var6);
               return;
            case 1331155169:
            default:
               if (var1 != null) {
                  var7 = 1747662295;
                  var7 = cZ.c(var7, 789457132);
               } else {
                  var7 = -2006171294;
                  var7 = cZ.b(var7, 512418806);
               }
               break;
            case 1331155170:
               if (this.c != var2) {
                  var7 = -1584893509;
                  var7 = cZ.h(var7, 389896056);
               } else {
                  var7 = (
                        Math.max(Math.max(-982096077, -2063395678), -474112661)
                              * (-87121137)
                           ^ 1608158683
                     )
                     + (-324273854);
               }
               break;
            case 1331155171:
               if (var2 != null) {
                  var7 = -2098089953;
                  var7 = cZ.d(var7, -1811948844);
               } else {
                  var7 = (
                           Math.max(-2006171294 ^ 847190854, -1632122185)
                              + -528350695
                        )
                        * (-7036677)
                     + (1325154576);
               }
         }
      }
   }

   public void c() {
      this.b = null;
      this.c = null;
      this.a.c();
   }

   private void d(WorldExtractionContext var1) {
      int var7 = 1091278447 ^ -1062394945 ^ -1247817760;

      while (true) {
         MinecraftClient var2;
         switch (var7) {
            case 876182064:
            default:
               if (this.b != null) {
                  var7 = (1283757948) * (-885089485) - -1210418476 + 1642705746;
               } else {
                  var7 = 630385414 / (4) * (575219115) ^ -1938368040;
               }
               continue;
            case 876182065:
               return;
            case 876182066:
               if (this.c == null) {
                  var7 = 630385414;
                  var7 = cZ.k(var7, -347979111);
               } else {
                  var7 = 78982967;
                  var7 = cZ.j(var7, -208759306);
               }
               continue;
            case 876182067:
               return;
            case 876182068:
               var2 = MinecraftClient.getInstance();
               if (var2.player == this.b) {
                  var7 = 23590700;
                  var7 = cZ.m(var7, 616698886);
               } else {
                  var7 = -224894357;
                  var7 = cZ.l(var7, 2052335559);
               }
         }

         while (true) {
            switch (var7) {
               case -1463884756:
                  return;
               case -1463884755:
                  vx var3 = this.a.b(var1.tickCounter().getTickProgress((boolean)(0)));
                  if (var3 == null) {
                     var7 = 616273110;
                     var7 = cZ.p(var7, 1002346308);
                  } else {
                     var7 = -1463608405;
                     var7 = cZ.o(var7, 47853958);
                  }

                  switch (var7) {
                     case -1213247156:
                     default:
                        return;
                     case -1213247155:
                        throw null;
                     case -1213247154:
                        Iterator var4 = var1.worldState().entityRenderStates.iterator();
                        var7 = ((-20430812) + (-555205855)) / 9 - (-984536246)
                           ^ 1128176317;

                        label95:
                        while (true) {
                           switch (var7) {
                              case 1977645265:
                                 return;
                              case 1977645266:
                                 return;
                              case 1977645267:
                                 EntityRenderState var5 = (EntityRenderState)var4.next();
                                 if (var5 instanceof PlayerEntityRenderState) {
                                    var7 = -539677786;
                                    var7 = cZ.r(var7, 900137312);
                                 } else {
                                    var7 = Math.max(
                                          704503882 + 1220951204 - -110697887,
                                          1354781398
                                       )
                                       - (1706728767);
                                 }

                                 while (true) {
                                    switch (var7) {
                                       case 329424206:
                                          var7 = -20430812;
                                          var7 = cZ.t(var7, -745977427);
                                          continue label95;
                                       case 329424207:
                                          throw null;
                                       case 329424208:
                                       default:
                                          PlayerEntityRenderState var6 = (PlayerEntityRenderState)var5;
                                          if (var6.id == this.b.getId()) {
                                             var7 = Math.max(168329186, -1470894923) - (-2056261231);
                                             switch (var7) {
                                                case -2070376879:
                                                default:
                                                   var6.bodyYaw = var3.a();
                                                   var6.relativeHeadYaw = Float.intBitsToFloat(0);
                                                   var6.pitch = var3.b();
                                                   var7 = (-21931054) * (-2023791223) ^ 1659995568;
                                                   continue label95;
                                                case -2070376878:
                                                   return;
                                             }
                                          }

                                          var7 = 704503882;
                                          var7 = cZ.s(var7, -773049768);
                                    }
                                 }
                              case 1977645268:
                              default:
                                 if (var4.hasNext()) {
                                    var7 = 1809412843;
                                    var7 = cZ.q(var7, 2104355554);
                                 } else {
                                    var7 = (-21931054) * (-2023791223) ^ 1659995568;
                                 }
                           }
                        }
                  }
               case -1463884754:
               default:
                  if (var2.world == this.c) {
                     var7 = -791428926;
                     var7 = cZ.n(var7, -1180333541);
                  } else {
                     var7 = Math.max(Math.max(-224894357, -1486957257), -2057668385)
                        ^ 1512474203;
                  }
                  break;
               case -1463884753:
                  if (var1.world() != this.c) {
                     var7 = Math.max(Math.max(-224894357, -1486957257), -2057668385)
                        ^ 1512474203;
                  } else {
                     var7 = -431477892 ^ 1544730089 ^ -1676457315 ^ -1896402907;
                  }
                  break;
               case -1463884752:
                  this.c();
                  return;
            }
         }
      }
   }

   public static vx e(float var0, float var1, float var2, float var3, float var4) {
      int var9 = 1348994680 * 1648806103 - 51615923;

      while (true) {
         float var10000;
         label117: {
            double var28;
            switch (var9) {
               case 2116523528:
                  var1 = var3;
                  var9 = -57365206;
                  var9 = cZ.G(var9, 1026773309);
                  continue;
               case 2116523529:
                  var28 = Double.longBitsToDouble(Long.parseUnsignedLong("5dup2q2pumdt9", 32) ^ 7569181878493329321L);
                  var9 = -1276748446;
                  var9 = cZ.J(var9, 934616831);
                  break;
               case 2116523530:
                  var10000 = var0;
                  var9 = -584971855;
                  var9 = cZ.x(var9, 731818609);
                  break label117;
               case 2116523531:
                  var28 = Math.max(
                     Double.longBitsToDouble(Long.parseUnsignedLong("ko90usjkr43f", 32) ^ 747915259008618607L),
                     Math.min(Double.longBitsToDouble(Long.parseUnsignedLong("6ff4nidc2ieaf", 32) ^ 6362627032662751567L), var4)
                  );
                  var9 = Math.max(Math.max(-1276748446, 1756319565), -702848702)
                     + 154764143;
                  break;
               case 2116523532:
                  if (!Float.isFinite(var3)) {
                     var9 = 630937722;
                     var9 = cZ.z(var9, -1714627020);
                  } else {
                     var9 = ((-1042633178) * (-160672613) ^ 187873814 ^ 2093422116)
                        + 314659044;
                  }
                  continue;
               case 2116523533:
                  var1 = f(var1);
                  var3 = f(var3);
                  if (Float.isNaN(var4)) {
                     var9 = 748233352;
                     var9 = cZ.I(var9, 651001123);
                  } else {
                     var9 = 1006306136;
                     var9 = cZ.H(var9, -450410568);
                  }
                  continue;
               case 2116523534:
                  if (!Float.isFinite(var1)) {
                     var9 = -1904479992;
                     var9 = cZ.F(var9, 2065263515);
                  } else {
                     var9 = -57365206;
                     var9 = cZ.E(var9, -2014142388);
                  }
                  continue;
               case 2116523535:
                  tm.a();
                  return null;
               case 2116523536:
                  var0 = var2;
                  var9 = 1917855183;
                  var9 = cZ.D(var9, -1809493874);
                  continue;
               case 2116523537:
                  var10000 = Float.intBitsToFloat(0);
                  var9 = 879105404;
                  var9 = cZ.B(var9, -569227295);
                  break label117;
               case 2116523538:
                  if (Float.isFinite(var1)) {
                     var9 = Math.max(-1446824088 ^ 1294820965, 1314033154)
                        + (802490385);
                  } else {
                     var9 = Math.max(-655191731, -41265379) / (6)
                           - (904228868)
                        ^ -1214904176;
                  }
                  continue;
               case 2116523539:
                  var10000 = var1;
                  var9 = 879105404;
                  var9 = cZ.A(var9, 194589738);
                  break label117;
               case 2116523540:
                  if (!Float.isFinite(var0)) {
                     var9 = -1487611568 * 712272039 + (-44784529) - -1206955633;
                  } else {
                     var9 = 1917855183;
                     var9 = cZ.C(var9, -1844759569);
                  }
                  continue;
               case 2116523541:
               default:
                  if (!Float.isFinite(var2)) {
                     var9 = Math.max((130616506) - -534756067, 757906811)
                           * (1080687731)
                           / 16
                        - (2125036815);
                  } else {
                     var9 = (-1094559914 - (-1144238699)) / (10)
                        + (2111555654);
                  }
                  continue;
               case 2116523542:
                  if (Float.isFinite(var0)) {
                     var9 = 1438424041;
                     var9 = cZ.w(var9, 814878862);
                  } else {
                     var9 = -190851921;
                     var9 = cZ.v(var9, 1122691561);
                  }
                  continue;
               case 2116523543:
                  var10000 = Float.intBitsToFloat(0);
                  var9 = -584971855;
                  var9 = cZ.y(var9, 102976537);
                  break label117;
            }

            while (true) {
               switch (var9) {
                  case 1911083708:
                  default:
                     double var5 = var28;
                     double var7 = dS.g((double)var2 - var0);
                     return new vx((float)(var0 + var7 * var5), (float)(var1 + ((double)var3 - var1) * var5));
                  case 1911083709:
                     NoPushBridge.isEnabled();
                     dj.c();
                     var9 = -1689014110;
                     var9 = cZ.u(var9, -624915856);
               }
            }
         }

         switch (var9) {
            case 6861888:
               return e(
                  Float.intBitsToFloat(0),
                  Float.intBitsToFloat(1120403456),
                  Float.intBitsToFloat(0),
                  Float.intBitsToFloat(0),
                  Float.intBitsToFloat(1065353216)
               );
            case 6861889:
               var3 = var10000;
               var9 = ((-1042633178) * -160672613 ^ 187873814 ^ 2093422116)
                  + 314659044;
               break;
            case 6861890:
            default:
               var2 = var10000;
               var9 = ((-1094559914) - (-1144238699)) / (10) + 2111555654;
         }
      }
   }

   private static float f(float var0) {
      return Math.max(Float.intBitsToFloat(-1028390912), Math.min(Float.intBitsToFloat(1119092736), var0));
   }

}
