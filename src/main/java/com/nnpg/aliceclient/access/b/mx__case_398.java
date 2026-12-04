package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.core.setting.Setting;
import com.nnpg.aliceclient.gui.GuiSettings;
import com.nnpg.aliceclient.gui.theme.GuiTheme;
import com.nnpg.aliceclient.render.SettingColor;
import java.util.Objects;

public final class mx implements GuiTheme {
   private final GuiSettings a;
public mx() {
      this(GuiSettings.get());
   }

   public mx(GuiSettings var1) {
      this.a = Objects.requireNonNull(var1, "colors");
   }

   private static int a(Setting<SettingColor> var0) {
      return ((SettingColor)var0.get()).getPacked();
   }

   @Override
   public String name() {
      return "Sidebar";
   }

   @Override
   public int windowBackground() {
      return a(this.a.windowBackground);
   }

   @Override
   public int titleBar() {
      return a(this.a.titleBar);
   }

   @Override
   public int sidebar() {
      return a(this.a.sidebar);
   }

   @Override
   public int sidebarSelected() {
      return a(this.a.sidebarSelected);
   }

   @Override
   public int panel() {
      return a(this.a.panel);
   }

   @Override
   public int rowHover() {
      return a(this.a.rowHover);
   }

   @Override
   public int accent() {
      return a(this.a.accent);
   }

   @Override
   public int text() {
      return a(this.a.text);
   }

   @Override
   public int textMuted() {
      return a(this.a.textMuted);
   }

   @Override
   public int border() {
      return a(this.a.border);
   }

   @Override
   public int moduleOn() {
      return a(this.a.moduleOn);
   }

   @Override
   public int moduleOff() {
      return a(this.a.moduleOff);
   }

   @Override
   public int surface() {
      return a(this.a.surface);
   }

   @Override
   public int radius() {
      return 8;
   }

   @Override
   public int controlRadius() {
      return 4;
   }

   @Override
   public int padding() {
      return 8;
   }

   @Override
   public int rowHeight() {
      return 20;
   }

}
