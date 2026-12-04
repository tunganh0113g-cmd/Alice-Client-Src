package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.core.setting.Setting;
import com.nnpg.aliceclient.gui.AliceOwnedScreen;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.text.MutableText;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;

public final class lD extends Screen implements AliceOwnedScreen {
   private static final Identifier a = Identifier.ofVanilla("textures/gui/container/generic_54.png");
   private final ItemStack[] b;
   private int c;
   private int d;
   private final Setting<Integer> e;
public lD(Setting<Integer> var1) {
      super(Text.literal("Skeleton Spawners"));
      ItemStack[] var10001 = new ItemStack[3];
      var10001[0] = new ItemStack(Items.GOLD_INGOT);
      var10001[1] = new ItemStack(Items.SKELETON_SKULL);
      var10001[2] = new ItemStack(Items.DROPPER);
      this.b = var10001;
      this.e = var1;
   }

   public void init() {
      this.c = (this.width - 176) / 2;
      this.d = (this.height - 221) / (2);
   }

   public void render(DrawContext context, int mouseX, int mouseY, float deltaTicks) {
      int var9 = Math.max(
               Math.max(Math.max(930695840, 102366757), 519927363),
               539863615
            )
            - (-234423035)
         ^ -242336118;
      switch (var9) {
         case -1258523888:
            bY.a();
            nV.d(
               (boolean)(1),
               (boolean)(0),
               (boolean)(0),
               (boolean)((int)-850245455L ^ true),
               (boolean)(0)
            );
            return;
         case -1258523887:
         default:
            this.renderBackground(context, mouseX, mouseY, deltaTicks);
            context.drawTexture(
               RenderPipelines.GUI_TEXTURED,
               a,
               this.c,
               this.d,
               Float.intBitsToFloat(0),
               Float.intBitsToFloat(0),
               176,
               125,
               256,
               256
            );
            context.drawTexture(
               RenderPipelines.GUI_TEXTURED,
               a,
               this.c,
               this.d + (125),
               Float.intBitsToFloat(0),
               Float.intBitsToFloat(1123811328),
               176,
               96,
               256,
               256
            );
            int var5 = this.e.get();
            StringBuilder var10000 = new StringBuilder().append(var5);
            if (var5 == 1) {
               var9 = 218054903;
               var9 = aS.a(var9, -717730012);
            } else {
               var9 = -1454950112 - -1839636777;
            }

            String var10001;
            switch (var9) {
               case 384686665:
                  var10001 = " Skeleton Spawners";
                  var9 = -624511264;
                  var9 = aS.c(var9, -1708395173);
                  break;
               case 384686666:
                  R.b(
                     Double.longBitsToDouble(Long.parseUnsignedLong("6lbgbdnksemd9", 32) ^ 7687094180669512105L),
                     Double.longBitsToDouble(Long.parseUnsignedLong("876mv4ohrk4mr", 32) ^ 4878769651250238171L)
                  );
                  return;
               case 384686667:
               default:
                  var10001 = " Skeleton Spawner";
                  var9 = -624511264;
                  var9 = aS.b(var9, -1259727032);
            }

            switch (var9) {
               case -699863957:
               default:
                  MutableText var6 = Text.literal(var10000.append(var10001).toString());
                  context.drawText(
                     this.textRenderer,
                     var6,
                     this.c + 8,
                     this.d + 6,
                     -12566464,
                     (boolean)((int)-1080976120L ^ true)
                  );
                  int var7 = (9 - this.b.length) / 2;
                  int var8 = 0;
                  var9 = 1642452333 - 514266099;

                  label39:
                  while (true) {
                     switch (var9) {
                        case 1128186233:
                           nq.d(0);
                           break label39;
                        case 1128186234:
                        default:
                           if (var8 < this.b.length) {
                              var9 = Math.max(-949034142, -1258816988)
                                    * 387629715
                                    / (14)
                                 + 990444389;
                           } else {
                              var9 = (2120827612 ^ -1135007293 ^ 322990146)
                                    * (2023258063)
                                 ^ 245930568;
                           }
                           break;
                        case 1128186235:
                           break label39;
                        case 1128186236:
                           context.drawItem(
                              this.b[var8],
                              this.c + (8) + (var7 + var8) * (18),
                              this.d + (18) + 90
                           );
                           var8++;
                           var9 = 1147004129;
                           var9 = aS.d(var9, 1063842533);
                     }
                  }

                  super.render(context, mouseX, mouseY, deltaTicks);
                  return;
               case -699863956:
            }
      }
   }

   public boolean shouldPause() {
      return (boolean)(0);
   }

}
