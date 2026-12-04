package com.nnpg.aliceclient.access.b;

import net.minecraft.client.gui.DrawContext;

public interface tb {
   void renderPanel(DrawContext var1, int var2, int var3, boolean var4);

   int[] lastBounds();

   void setTopLeft(int var1, int var2, int var3, int var4);

   jO editorScope();
}
