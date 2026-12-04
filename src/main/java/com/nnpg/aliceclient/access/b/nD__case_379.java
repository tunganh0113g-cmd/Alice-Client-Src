package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.gui.GuiSettings;
import com.nnpg.aliceclient.gui.theme.GuiTheme;
import java.util.Objects;

public final class nD implements GuiTheme {
   private static final int a = 6;
   private static final int b = 18;
   private final GuiTheme c;
public nD() {
      this(GuiSettings.get());
   }

   public nD(GuiSettings var1) {
      this.c = new mx(Objects.requireNonNull(var1, "settings"));
   }

   @Override
   public String name() {
      return "Classic";
   }

   @Override
   public int surface() {
      return this.c.surface();
   }

   @Override
   public int radius() {
      return 6;
   }

   @Override
   public int controlRadius() {
      return 3;
   }

   @Override
   public int windowBackground() {
      return this.c.windowBackground();
   }

   @Override
   public int titleBar() {
      return this.c.titleBar();
   }

   @Override
   public int sidebar() {
      return this.c.sidebar();
   }

   @Override
   public int sidebarSelected() {
      return this.c.sidebarSelected();
   }

   @Override
   public int panel() {
      return this.c.panel();
   }

   @Override
   public int rowHover() {
      return this.c.rowHover();
   }

   @Override
   public int accent() {
      return this.c.accent();
   }

   @Override
   public int text() {
      return this.c.text();
   }

   @Override
   public int textMuted() {
      return this.c.textMuted();
   }

   @Override
   public int border() {
      return this.c.border();
   }

   @Override
   public int moduleOn() {
      return this.c.moduleOn();
   }

   @Override
   public int moduleOff() {
      return this.c.moduleOff();
   }

   @Override
   public int padding() {
      return 6;
   }

   @Override
   public int rowHeight() {
      return 18;
   }

}
