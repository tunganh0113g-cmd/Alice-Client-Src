package com.nnpg.aliceclient.render;

import com.mojang.blaze3d.vertex.VertexFormat;
import com.mojang.blaze3d.vertex.VertexFormatElement;
import com.mojang.blaze3d.vertex.VertexFormat.Builder;
import com.mojang.blaze3d.vertex.VertexFormatElement.Type;
import com.mojang.blaze3d.vertex.VertexFormatElement.Usage;
public final class AliceVertexFormats {
   public static final VertexFormatElement POSITION_2D = pp$81b56591$ensureElement(Type.FLOAT, Usage.POSITION, 2);
   public static final AliceVertexFormats.Layout POS2 = new AliceVertexFormats.Layout("pos2", false, false);
   public static final AliceVertexFormats.Layout POS2_COLOR = new AliceVertexFormats.Layout("pos2_color", false, true);
   public static final AliceVertexFormats.Layout POS2_UV_COLOR = new AliceVertexFormats.Layout("pos2_uv_color", true, true);
private AliceVertexFormats() {
   }

   public static VertexFormatElement pp$81b56591$ensureElement(Type var0, Usage var1, int var2) {
      int var3 = -1;

      for (int var4 = 31; var4 >= 0; var4--) {
         VertexFormatElement var5 = VertexFormatElement.byId(var4);
         if (var5 == null) {
            if (var3 < 0 && var4 < 31) {
               var3 = var4;
            }
         } else if (var5.index() == 0 && var5.type() == var0 && var5.usage() == var1 && var5.count() == var2) {
            return var5;
         }
      }

      if (var3 < 0) {
         throw new IllegalStateException("No free vertex element id for " + var2 + " " + var0);
      } else {
         return VertexFormatElement.register(var3, 0, var0, var1, var2);
      }
   }

public static final class Layout {
      private final String name;
      private final VertexFormat format;
      private final boolean hasUv;
      private final boolean hasColor;
      private final int uvOffset;
      private final int colorOffset;
private Layout(String var1, boolean var2, boolean var3) {
         this.name = var1;
         this.hasUv = var2;
         this.hasColor = var3;
         Builder var4 = VertexFormat.builder().add("Position", AliceVertexFormats.POSITION_2D);
         if (var2) {
            var4.add("UV0", VertexFormatElement.UV0);
         }

         if (var3) {
            var4.add("Color", VertexFormatElement.COLOR);
         }

         this.format = var4.build();
         this.uvOffset = var2 ? this.format.getOffset(VertexFormatElement.UV0) : -1;
         this.colorOffset = var3 ? this.format.getOffset(VertexFormatElement.COLOR) : -1;
      }

      public VertexFormat format() {
         return this.format;
      }

      public int stride() {
         return this.format.getVertexSize();
      }

      public boolean hasUv() {
         return this.hasUv;
      }

      public boolean hasColor() {
         return this.hasColor;
      }

      public int positionOffset() {
         return 0;
      }

      public int uvOffset() {
         return this.uvOffset;
      }

      public int colorOffset() {
         return this.colorOffset;
      }

      @Override
      public String toString() {
         return this.name;
      }

}
}
