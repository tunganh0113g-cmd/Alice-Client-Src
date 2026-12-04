package com.nnpg.aliceclient.render;

public class SettingColor extends Color {
   public SettingColor() {
   }

   public SettingColor(int var1, int var2, int var3) {
      super(var1, var2, var3);
   }

   public SettingColor(int var1, int var2, int var3, int var4) {
      super(var1, var2, var3, var4);
   }

   public SettingColor(Color var1) {
      super(var1);
   }

   public SettingColor copy() {
      return new SettingColor(this);
   }
}
