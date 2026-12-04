package com.nnpg.aliceclient.access.b;

import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.nnpg.aliceclient.bridge.BetterChatBridge;
import com.nnpg.aliceclient.gui.GuiSettings;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.gui.ScreenRect;
import net.minecraft.client.gui.render.state.SimpleGuiElementRenderState;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.texture.TextureSetup;
import org.joml.Matrix3x2f;

public final class wc implements SimpleGuiElementRenderState {
   private final Matrix3x2f a;
   private final float[] b;
   private final int[] c;
   private final int d;
   private final ScreenRect e;
   private final ScreenRect f;
public wc(Matrix3x2f var1, float[] var2, int[] var3, int var4, ScreenRect var5, ScreenRect var6) {
      this.a = var1;
      this.b = var2;
      this.c = var3;
      this.d = var4;
      this.e = var5;
      this.f = var6;
   }

   public void setupVertices(VertexConsumer vertices) {
      int var6 = -408495323;
      var6 = mE.c(var6, 1264973391);
      switch (var6) {
         case 877810916:
         default:
            int var2 = 0;
            var6 = -27841994 * (1967400821) - (-1078143345);

            label35:
            while (true) {
               switch (var6) {
                  case -1444958692:
                     int var3 = var2 * 8;
                     int var4 = this.c[var2];
                     int var5 = 0;
                     var6 = -1079347134;
                     var6 = mE.a(var6, 1222579456);

                     while (true) {
                        switch (var6) {
                           case 1838364485:
                           default:
                              if (var5 < 4) {
                                 var6 = -1949381542 / (16) + 1960200832;
                              } else {
                                 var6 = -1841346940 / (10) / (11)
                                    ^ -1835817973;
                              }
                              break;
                           case 1838364486:
                              vertices.vertex(
                                    this.a,
                                    this.b[var3 + 2 * var5],
                                    this.b[var3 + 2 * var5 + 1]
                                 )
                                 .color(var4);
                              var5++;
                              var6 = -1079347134 / 4 ^ -2105956012;
                              break;
                           case 1838364487:
                              BetterChatBridge.bypassing();
                              return;
                           case 1838364488:
                              var2++;
                              var6 = -27841994;
                              var6 = mE.b(var6, 1201230569);
                              continue label35;
                        }
                     }
                  case -1444958691:
                     iO.c(
                        Double.longBitsToDouble(Long.parseUnsignedLong("23sml0ik4unaa", 32) ^ -7060847049783157430L),
                        16,
                        (boolean)((int)-108929093L ^ true),
                        Double.longBitsToDouble(Long.parseUnsignedLong("8dvaj7g9esne1", 32) ^ -4133087040538518079L)
                     );
                     GuiSettings.SortMode.values();
                     return;
                  case -1444958690:
                     return;
                  case -1444958689:
                  default:
                     if (var2 < this.d) {
                        var6 = 1665498191
                           - 124018713
                           - -1308529126;
                     } else {
                        var6 = 114565700
                           - 952343680
                           - 607180710;
                     }
               }
            }
         case 877810917:
            throw null;
      }
   }

   public RenderPipeline pipeline() {
      return RenderPipelines.GUI;
   }

   public TextureSetup textureSetup() {
      return TextureSetup.empty();
   }

   public ScreenRect scissorArea() {
      return this.e;
   }

   public ScreenRect bounds() {
      return this.f;
   }

}
