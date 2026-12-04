package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.gui.AliceOwnedScreen;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.Text;
import org.lwjgl.glfw.GLFW;

public final class pM extends Screen implements AliceOwnedScreen {
   private final jO a;
   private final Screen b;
   private boolean c;
   private boolean d;
   private double e;
   private double f;
public pM(jO var1, Screen var2) {
      super(Text.literal("Combat Stats HUD Editor"));
      this.a = var1;
      this.b = var2;
   }

   public void render(DrawContext context, int mouseX, int mouseY, float deltaTicks) {
      int var8 = -304211624;
      var8 = bn.m(var8, 1504826893);

      while (true) {
         switch (var8) {
            case -1278322392:
               jI.g(
                  31,
                  1,
                  -2,
                  0,
                  1,
                  100
               );
               ow.r(
                  Double.longBitsToDouble(Long.parseUnsignedLong("84jogrgibd0uq", 32) ^ -4437434470148701222L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("b1rta1tjg8tp2", 32) ^ 1089776617976526626L)
               );
               var8 = Math.max(1127421885, -404334473) ^ -1659215434;
               break;
            case -1278322391:
            default:
               tb var5 = this.a.a();
               if (var5 == null) {
                  var8 = 1285620294;
                  var8 = bn.b(var8, -1017571969);
               } else {
                  var8 = (-504853737 ^ 35529874 ^ 1949771887) - (-2143033524);
               }

               int[] var6;
               switch (var8) {
                  case 394109084:
                  default:
                     return;
                  case 394109085:
                     throw null;
                  case 394109086:
                     super.render(context, mouseX, mouseY, deltaTicks);
                     var5.renderPanel(context, this.width, this.height, (boolean)(1));
                     var6 = var5.lastBounds();
                     if (this.client != null) {
                        var8 = -1053005523;
                        var8 = bn.d(var8, 174440862);
                     } else {
                        var8 = 1451038691;
                        var8 = bn.c(var8, -362974843);
                     }
               }

               int var10000;
               label81:
               while (true) {
                  switch (var8) {
                     case 2117024709:
                        py.v(0, 1, 11);
                        td.e(
                           Float.intBitsToFloat(1073741824),
                           Float.intBitsToFloat(-1090519040),
                           Float.intBitsToFloat(1090519040),
                           Float.intBitsToFloat(-1048576000),
                           Double.longBitsToDouble(Long.parseUnsignedLong("fh8t38sieroc2", 32) ^ 5135127526090072450L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("1v0qrq25gdsoa", 32) ^ 2333809983151862538L),
                           Float.intBitsToFloat(-1082130432),
                           Float.intBitsToFloat(0),
                           -2470,
                           2
                        );
                        var8 = (1227705478) / 13 + (-822848809);
                        break;
                     case 2117024710:
                        var10000 = 0;
                        var8 = ((-540633475) / 16 - (-1257516917))
                              * (1931716731)
                              / 3
                           - (-571118273);
                        break label81;
                     case 2117024711:
                        var10000 = 1;
                        var8 = (-540633475 / 16 - (-1257516917))
                              * (1931716731)
                              / 3
                           - (-571118273);
                        break label81;
                     case 2117024712:
                     default:
                        if (GLFW.glfwGetMouseButton(this.client.getWindow().getHandle(), 0) == (1)) {
                           var8 = Math.max(-1155159643 / (7), -565020206)
                              + (-1706551760)
                              - 306368019;
                        } else {
                           var8 = (1451038691) * (-1326544277) + (-1543773723);
                        }
                  }
               }

               while (true) {
                  switch (var8) {
                     case 734029349:
                        oh.m(
                           Double.longBitsToDouble(Long.parseUnsignedLong("84frda2rek0bq", 32) ^ -4449717713385160326L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("7ohcteha4um23", 32) ^ 4874475294654683203L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("3gtjgscj5cepb", 32) ^ -8676623511179609301L)
                        );
                        var8 = 1791226178;
                        var8 = bn.a(var8, 1259398832);
                        break;
                     case 734029350:
                     default:
                        int var7 = var10000;
                        if (var7 != 0) {
                           var8 = (
                                 (-70545023) / (11) / (11)
                                    ^ -1054167944
                              )
                              - (344786473)
                              - (-1017976370);
                        } else {
                           var8 = (-1033775454 + (1579222698)) * (1591605389)
                                 + (-1783925133)
                                 + (-185241411)
                              ^ 1297067238;
                        }

                        while (true) {
                           switch (var8) {
                              case 1727907555:
                                 aq.a();
                              case 1727907557:
                                 if (this.c) {
                                    var8 = (
                                          20179040 / 15
                                             ^ -104655917
                                       )
                                       + (1831219650);
                                 } else {
                                    var8 = 1288369271;
                                    var8 = bn.k(var8, -257472063);
                                 }
                                 break;
                              case 1727907556:
                                 this.d = (boolean)var7;
                                 uT.a(context, this.width, this.height, var6, this.c, "COMBAT STATS", "Drag to arrange  /  Esc to save");
                                 return;
                              case 1727907558:
                                 if (a(mouseX, mouseY, var6)) {
                                    var8 = 928558174;
                                    var8 = bn.g(var8, -1232251379);
                                 } else {
                                    var8 = (-1033775454 + 1579222698) * 1591605389
                                          + (-1783925133)
                                          + (-185241411)
                                       ^ 1297067238;
                                 }
                                 break;
                              case 1727907559:
                                 this.c = (boolean)(0);
                                 var8 = 1201188916;
                                 var8 = bn.j(var8, 269595837);
                                 break;
                              case 1727907560:
                                 var5.setTopLeft((int)Math.round(mouseX - this.e), (int)Math.round(mouseY - this.f), this.width, this.height);
                                 var8 = 1288369271;
                                 var8 = bn.l(var8, -1570545745);
                                 break;
                              case 1727907561:
                              default:
                                 if (!this.d) {
                                    var8 = 1654557127;
                                    var8 = bn.f(var8, 1895199452);
                                 } else {
                                    var8 = -1033775454;
                                    var8 = bn.e(var8, -2059205553);
                                 }
                                 break;
                              case 1727907562:
                                 if (var7 == 0) {
                                    var8 = -12337476;
                                    var8 = bn.i(var8, -292522652);
                                 } else {
                                    var8 = (
                                             741833191 / 4
                                                ^ 1856952258
                                          )
                                          * (721223059)
                                       ^ -642931836;
                                 }
                                 break;
                              case 1727907563:
                                 this.c = (boolean)(1);
                                 this.e = mouseX - var6[0];
                                 this.f = mouseY - var6[1];
                                 var8 = -1033775454;
                                 var8 = bn.h(var8, -1303522292);
                           }
                        }
                  }
               }
         }
      }
   }

   private static boolean a(int var0, int var1, int[] var2) {
      int var3 = 1868512318;
      var3 = bn.u(var3, -1602922104);

      int var10000;
      label39:
      while (true) {
         switch (var3) {
            case 899659025:
            default:
               if (var0 >= var2[0]) {
                  var3 = 1091011162;
                  var3 = bn.p(var3, 1705546255);
               } else {
                  var3 = 1182211695;
                  var3 = bn.o(var3, 664182713);
               }
               break;
            case 899659026:
               if (var1 >= var2[1]) {
                  var3 = 650831156;
                  var3 = bn.r(var3, -50503460);
               } else {
                  var3 = (1182211695 - (-108709228) ^ 1956957379)
                     + (826974649)
                     - 872422331;
               }
               break;
            case 899659027:
               if (var1 < var2[1] + var2[3]) {
                  var3 = (213769341) - 1108298359 ^ -13555951;
               } else {
                  var3 = 1182211695;
                  var3 = bn.s(var3, 1810633519);
               }
               break;
            case 899659028:
               py.F(0);
            case 899659029:
               if (var0 < var2[0] + var2[2]) {
                  var3 = -123081879;
                  var3 = bn.q(var3, 1958301430);
               } else {
                  var3 = ((1182211695) - (-108709228) ^ 1956957379)
                     + (826974649)
                     - (872422331);
               }
               break;
            case 899659030:
               var10000 = 0;
               var3 = -1032314972;
               var3 = bn.t(var3, -8108489);
               break label39;
            case 899659031:
               var10000 = 1;
               var3 = Math.max(-237863404 + 1642484927, 51892594)
                     * (-2000779919)
                  - -856558378;
               break label39;
         }
      }

      while (true) {
         switch (var3) {
            case -1111180979:
            default:
               return (boolean)var10000;
            case -1111180978:
               nf.a();
               oh.d(
                  Double.longBitsToDouble(Long.parseUnsignedLong("4pnv1me9t0dlt", 32) ^ -923271237192370499L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("ed5rikr42bjg3", 32) ^ -6442554681282146813L)
               );
               var3 = -1156977616;
               var3 = bn.n(var3, -1934490274);
         }
      }
   }

   public boolean shouldPause() {
      return (boolean)(0);
   }

   public void close() {
      int var1 = 1482733918 - (-894143360) + 1372353220;

      while (true) {
         switch (var1) {
            case -545736798:
            default:
               if (this.client != null) {
                  var1 = Math.max(Math.max(-1693407826, -1801838521), -411963127)
                     + 2000484244
                     + (-2134257913);
               } else {
                  var1 = ((801543174) * (-1841037431) + (-1580992317)) * -1101265419
                     - (-2073145176);
               }
               break;
            case -545736797:
               ei.a();
               return;
            case -545736796:
               this.client.setScreen(this.b);
               var1 = ((801543174) * (-1841037431) + (-1580992317)) * (-1101265419)
                  - (-2073145176);
               break;
            case -545736795:
               return;
         }
      }
   }

}
