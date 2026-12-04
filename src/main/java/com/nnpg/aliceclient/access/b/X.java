package com.nnpg.aliceclient.access.b;

import net.minecraft.client.gui.DrawContext;

public interface X {
   boolean isActive();

   void toggle();

   void renderPanel(DrawContext var1, int var2, int var3, boolean var4);

   int[] lastBounds();

   int[] itemBounds(boolean var1);

   double hudScale();

   void setTopLeft(int var1, int var2, int var3, int var4);

   void setItemTopLeft(boolean var1, int var2, int var3);

   uu editorScope();
}
