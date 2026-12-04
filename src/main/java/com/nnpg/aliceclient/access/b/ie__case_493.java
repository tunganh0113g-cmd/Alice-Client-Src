package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.gui.GuiDraw;
import net.minecraft.block.BlockState;
import net.minecraft.util.BlockMirror;
import net.minecraft.util.BlockRotation;

public record ie(BlockMirror mainMirror, BlockMirror subMirror, BlockRotation rotation) {
   private final BlockMirror a;
   private final BlockMirror b;
   private final BlockRotation c;

   public ie(BlockMirror mainMirror, BlockMirror subMirror, BlockRotation rotation) {
      this.a = mainMirror;
      this.b = subMirror;
      this.c = rotation;
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static ie a(BlockRotation var0, BlockMirror var1, BlockRotation var2, BlockMirror var3) {
      int var4 = 2076556893;
      var4 = l.h(var4, -1598774207);

      while (true) {
         BlockMirror var10000;
         switch (var4) {
            case 1351390862:
               var10000 = BlockMirror.LEFT_RIGHT;
               var4 = -1675716151;
               var4 = l.f(var4, 2102772241);
               break;
            case 1351390863:
               throw null;
            case 1351390864:
               var10000 = BlockMirror.FRONT_BACK;
               var4 = -1675716151;
               var4 = l.e(var4, 547951930);
               break;
            case 1351390865:
               throw new MatchException(null, null);
            case 1351390866:
               return new ie(var1, var3, var0.rotate(var2));
            case 1351390867:
               if (var0 == BlockRotation.COUNTERCLOCKWISE_90) {
                  var4 = (((-1314836921) - 1185466784) * (-436357361) + -570382305)
                        * 967334665
                     - 999573394;
               } else {
                  var4 = Math.max(
                        Math.max(372349613 ^ 1171061686, -1365501019), -1525473706
                     )
                     ^ 57800585;
               }
               continue;
            case 1351390868:
               var10000 = BlockMirror.NONE;
               var4 = -1675716151;
               var4 = l.g(var4, 1943181868);
               break;
            case 1351390869:
            default:
               if (var0 != BlockRotation.CLOCKWISE_90) {
                  var4 = -1831155044;
                  var4 = l.a(var4, 190458298);
               } else {
                  var4 = ((-1314836921 - (1185466784)) * (-436357361) + (-570382305))
                        * (967334665)
                     - (999573394);
               }
               continue;
            case 1351390870:
               switch (<unrepresentable>.b[var3.ordinal()]) {
                  case 1:
                     var4 = Math.max(Math.max(-1336762733, -697577039), 1840743357) - (489352493);
                     continue;
                  case 2:
                     var4 = -831202135;
                     var4 = l.b(var4, -1300127659);
                     continue;
                  case 3:
                     var4 = -1280927309;
                     var4 = l.c(var4, 915586508);
                     continue;
                  default:
                     var4 = 804225018;
                     var4 = l.d(var4, -2012097831);
                     continue;
               }
         }

         switch (var4) {
            case 604183823:
               return null;
            case 604183824:
            default:
               var3 = var10000;
               var4 = Math.max(
                     Math.max(372349613 ^ 1171061686, -1365501019), -1525473706
                  )
                  ^ 57800585;
         }
      }
   }

   public BlockState b(BlockState var1) {
      int var2 = 853165448;
      var2 = l.o(var2, 979646284);

      while (true) {
         BlockState var10000;
         switch (var2) {
            case 1669052090:
               var1 = var1.mirror(this.b);
               var2 = (1593433385) * 2036900723 ^ -1731411287;
               continue;
            case 1669052091:
            default:
               if (var1 == null) {
                  var2 = 897578648;
                  var2 = l.i(var2, -1931429011);
               } else {
                  var2 = -1054035997 ^ 1187305717 ^ -460078678;
               }
               continue;
            case 1669052092:
               if (this.a != BlockMirror.NONE) {
                  var2 = 1390696510;
                  var2 = l.j(var2, 1449064562);
               } else {
                  var2 = Math.max(846798280 ^ 1854869222, 1148814302)
                        - 1436800248
                     ^ 1680443528;
               }
               continue;
            case 1669052093:
               var10000 = var1.rotate(this.c);
               var2 = -1934599886;
               var2 = l.n(var2, -708475927);
               break;
            case 1669052094:
               if (this.b != BlockMirror.NONE) {
                  var2 = Math.max((1893292733) - 331402859, -2116711266)
                     + (107162216);
               } else {
                  var2 = 1593433385;
                  var2 = l.k(var2, 2112781607);
               }
               continue;
            case 1669052095:
               var1 = var1.mirror(this.a);
               var2 = Math.max(846798280 ^ 1854869222, 1148814302) - 1436800248
                  ^ 1680443528;
               continue;
            case 1669052096:
               return null;
            case 1669052097:
               GuiDraw.sketch();
               bX.s(2, (boolean)(0));
               return null;
            case 1669052098:
               if (this.c == BlockRotation.NONE) {
                  var2 = Math.max(Math.max(621020922, -261440148), 868012336)
                        * (128902115)
                     - -1970704537
                     + (561649818);
               } else {
                  var2 = 2026937884;
                  var2 = l.l(var2, 1341316740);
               }
               continue;
            case 1669052099:
               var10000 = var1;
               var2 = -1934599886;
               var2 = l.m(var2, 942525368);
         }

         switch (var2) {
            case 1259288640:
            default:
               return var10000;
            case 1259288641:
               return null;
         }
      }
   }

   public BlockMirror c() {
      return this.a;
   }

   public BlockMirror d() {
      return this.b;
   }

   public BlockRotation e() {
      return this.c;
   }
}
