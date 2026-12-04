package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.AliceClient;
import com.nnpg.aliceclient.core.event.events.Render3DEvent;
import com.nnpg.aliceclient.mixins.GameRendererAccessor;
import com.nnpg.aliceclient.render.RenderUtils;
import com.nnpg.aliceclient.render.Renderer3D;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderContext;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderEvents;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.RenderTickCounter;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.VertexConsumerProvider.Immediate;
import net.minecraft.client.util.BufferAllocator;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.math.Vec3d;
import org.joml.Matrix4f;

public final class it {
   private static boolean a;
   private final Renderer3D b = new Renderer3D(tN.f, tN.e);
   private final Renderer3D c = new Renderer3D(tN.h, tN.g);
   private final Immediate d = VertexConsumerProvider.immediate(new BufferAllocator(65536));
   private long e;
private it() {
   }

   public static synchronized void a() {
      int var1 = 1802794530;
      var1 = ht.d(var1, 880218785);

      while (true) {
         switch (var1) {
            case 2022991527:
               br.s(-7, Double.longBitsToDouble(Long.parseUnsignedLong("bj9aoudcnnrlv", 32) ^ -8767003297405210945L));
            case 2022991528:
               a = (boolean)(1);
               it var0 = new it();
               WorldRenderEvents.END_MAIN.register(var0::b);
               return;
            case 2022991529:
               return;
            case 2022991530:
         }

         if (a) {
            var1 = -816226589;
            var1 = ht.c(var1, -1537822691);
         } else {
            var1 = 533670694 / (4) ^ 2137500769;
         }
      }
   }

   private void b(WorldRenderContext var1) {
      int var9 = 1219533747;
      var9 = ht.k(var9, -1104832876);

      while (true) {
         switch (var9) {
            case -209791191:
            default:
               MinecraftClient var2 = MinecraftClient.getInstancVec3d var3 = var1.worldState().cameraRenderState.pos;
               RenderTickCounter var4 = var2.getRenderTickCounter();
               float var5 = var4.getTickProgress((boolean)(1));
               GameRendererAccessor var6 = (GameRendererAccessor)var2.gameRenderer;
               float var7 = var6.aliceclient$getFov(var2.gameRenderer.getCamera(), var5, (boolean)((int)-912923651L ^ true));
               RenderUtils.pp$81b56591$capture(c(var2, var6, var7), var1.worldState().cameraRenderState.orientation, var3);
               this.b.begin();
               this.c.begin();
               AliceClient.EVENT_BUS
                  .post(
                     Render3DEvent.get(
                        var1.matrices(),
                        this.b,
                        this.c,
                        var4.getDynamicDeltaTicks() / Double.longBitsToDouble(Long.parseUnsignedLong("poi0crp85uoh", 32) ^ 5536683602798115601L),
                        var5,
                        var3.x,
                        var3.y,
                        var3.z
                     )
                  );
               var9 = 2041102329;
               var9 = ht.f(var9, -16111497);

               label43:
               while (true) {
                  switch (var9) {
                     case -1830201434:
                        var9 = 1913093042;
                        var9 = ht.h(var9, 507066096);
                        break;
                     case -1830201433:
                     default:
                        try {
                           this.b.render(var1.matrices(), var3.x, var3.y, var3.z, this.d);
                           this.c.render(var1.matrices(), var3.x, var3.y, var3.z, this.d);
                        } catch (RuntimeException var10) {
                           var9 = -866159421 + (-1999514461) ^ -593617113;
                           switch (var9) {
                              case -1984997823:
                              default:
                                 break;
                              case -1984997822:
                                 pv.a();
                                 lo.C(2);
                           }

                           long var10000 = this.e;
                           this.e = this.e + (Long.parseUnsignedLong("do19dlt0mm2iq", 32) ^ -2592615779741791653L);
                           if (var10000 % (Long.parseUnsignedLong("1io9aat3igqkj", 32) ^ 1828789478033484155L)
                              != (Long.parseUnsignedLong("f212cgl1a1jao", 32) ^ -1079653875429880488L)) {
                              var9 = 1913093042;
                              var9 = ht.i(var9, 744779128);
                              break;
                           }

                           var9 = 1797849681 * (1007213487)
                              - -1293378108
                              + 2029199751;

                           while (true) {
                              switch (var9) {
                                 case 714499105:
                                    uz.a();
                                    var9 = -328827504;
                                    var9 = ht.e(var9, -1367785913);
                                    break;
                                 case 714499106:
                                 default:
                                    AliceClient.LOG.error("World overlay rendering failed", var10);
                                    var9 = 1913093042;
                                    var9 = ht.j(var9, -1614744880);
                                    continue label43;
                              }
                           }
                        }

                        var9 = -160175169;
                        var9 = ht.g(var9, -1143945055);
                        break;
                     case -1830201432:
                        return;
                     case -1830201431:
                        fh.g();
                        eM.l(2);
                        return;
                  }
               }
            case -209791190:
               aq.g(2);
               mC.h(2);
               var9 = Math.max(
                     1538286948 * 1303431701 * (-171775657), 153664475
                  )
                  - -336388982
                  - (480179764);
         }
      }
   }

   private static Matrix4f c(MinecraftClient var0, GameRendererAccessor var1, float var2) {
      int var6 = Math.max(
            137384606 - -965124745 - -1095442579 + -719575770,
            2081148972
         )
         ^ -399655794;
      Matrix4f var3;
      float var4;
      MatrixStack var5;
      switch (var6) {
         case -1809421150:
         default:
            var3 = var0.gameRenderer.getBasicProjectionMatrix(var2);
            var4 = var0.gameRenderer.getCamera().getLastTickProgress();
            var5 = new MatrixStack();
            var1.aliceclient$tiltViewWhenHurt(var5, var4);
            if ((Boolean)var0.options.getBobView().getValue()) {
               var6 = (((587302656) + (-1245983879)) / (4) ^ 1647488614)
                     * -899395039
                  + (194296489);
            } else {
               var6 = -1913234174;
               var6 = ht.a(var6, 314598896);
            }
            break;
         case -1809421149:
            return null;
      }

      while (true) {
         switch (var6) {
            case 1092212418:
            default:
               var1.aliceclient$bobView(var5, var4);
               var6 = -1913234174;
               var6 = ht.b(var6, 21403569);
               break;
            case 1092212419:
               return var3.mul(var5.peek().getPositionMatrix());
            case 1092212420:
               return null;
         }
      }
   }

}
