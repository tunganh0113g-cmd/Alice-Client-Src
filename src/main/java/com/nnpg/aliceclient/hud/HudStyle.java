package com.nnpg.aliceclient.hud;

import com.nnpg.aliceclient.core.setting.BoolSetting;
import com.nnpg.aliceclient.core.setting.DoubleSetting;
import com.nnpg.aliceclient.core.setting.IntSetting;
import com.nnpg.aliceclient.core.setting.Setting;
import com.nnpg.aliceclient.core.setting.SettingGroup;
import net.minecraft.client.gui.DrawContext;
public class HudStyle {
   public static final int DEFAULT_CORNER_RADIUS = 5;
   public final Setting<Double> scale;
   public final Setting<Integer> backgroundAlpha;
   public final Setting<Integer> cornerRadius;
   public final Setting<Boolean> border;
   public final Setting<Boolean> shadow;
public HudStyle(SettingGroup var1, int var2, boolean var3) {
      this(var1, var2, var3, true, true, true);
   }

   public HudStyle(SettingGroup var1, int var2, boolean var3, boolean var4, boolean var5, boolean var6) {
      this(var1, var2, var3, 5, var4, var5, var6);
   }

   public HudStyle(SettingGroup var1, int var2, boolean var3, int var4, boolean var5, boolean var6, boolean var7) {
      this.scale = var1.add(
         new DoubleSetting.Builder()
            .name("scale")
            .description("How large the element is drawn.")
            .defaultValue(1.0)
            .min(0.5)
            .sliderRange(0.5, 2.5)
            .decimalPlaces(2)
            .build()
      );
      this.backgroundAlpha = var1.add(
         new IntSetting.Builder().name("background-alpha").description("Background opacity (0-255).").defaultValue(var2).range(0, 255).sliderRange(0, 255).build()
      );
      this.cornerRadius = var1.add(
         new IntSetting.Builder()
            .name("corner-radius")
            .description("Corner rounding (0 = square).")
            .defaultValue(var4)
            .range(0, 14)
            .sliderRange(0, 14)
            .visible(() -> var5)
            .build()
      );
      this.border = var1.add(
         new BoolSetting.Builder().name("border").description("An outline around the frame.").defaultValue(var3).visible(() -> var6).build()
      );
      this.shadow = var1.add(
         new BoolSetting.Builder().name("shadow").description("A soft shadow under the frame.").defaultValue(true).visible(() -> var7).build()
      );
   }

   public float scale() {
      return this.scale.get().floatValue();
   }

   public void panel(DrawContext var1, int var2, int var3, int var4) {
      HudDraw.panel(var1, var2, var3, this.cornerRadius.get(), this.backgroundAlpha.get(), this.border.get(), this.shadow.get(), var4);
   }

}
