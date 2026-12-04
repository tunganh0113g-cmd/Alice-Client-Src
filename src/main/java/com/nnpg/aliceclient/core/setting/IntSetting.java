package com.nnpg.aliceclient.core.setting;

import net.minecraft.nbt.NbtElement;
import net.minecraft.nbt.NbtInt;

public class IntSetting extends Setting<Integer> {
   public final int min;
   public final int max;
   public final int sliderMin;
   public final int sliderMax;
   public final boolean noSlider;

   private IntSetting(IntSetting.Builder var1) {
      super(var1.name, var1.description, var1.defaultValue, var1.onChanged, var1.visible);
      this.min = var1.min;
      this.max = var1.max;
      int var2 = Math.max(var1.sliderMin, this.min);
      int var3 = Math.max(Math.min(var1.sliderMax, this.max), var2);
      int var4 = var1.defaultValue == null ? var2 : var1.defaultValue;
      if (var4 >= this.min && var4 <= this.max) {
         var2 = Math.min(var2, var4);
         var3 = Math.max(var3, var4);
      }

      this.sliderMin = var2;
      this.sliderMax = var3;
      this.noSlider = var1.noSlider;
      this.checkDefault();
   }

   public boolean isValueValid(Integer var1) {
      return var1 >= this.min && var1 <= this.max;
   }

   public Integer parseValue(String var1) {
      return Integer.parseInt(var1);
   }

   public NbtElement save(Integer var1) {
      return NbtInt.of(var1);
   }

   public Integer load(NbtElement var1) {
      return var1 instanceof NbtInt ? (Integer)var1.asInt().orElse(null) : null;
   }

   public static class Builder extends Setting.SettingBuilder<IntSetting.Builder, Integer, IntSetting> {
      private int min = Integer.MIN_VALUE;
      private int max = Integer.MAX_VALUE;
      private int sliderMin = 0;
      private int sliderMax = 10;
      private boolean noSlider;

      public Builder() {
         super(0);
      }

      public IntSetting.Builder min(int var1) {
         this.min = var1;
         return this;
      }

      public IntSetting.Builder max(int var1) {
         this.max = var1;
         return this;
      }

      public IntSetting.Builder range(int var1, int var2) {
         this.min = Math.min(var1, var2);
         this.max = Math.max(var1, var2);
         return this;
      }

      public IntSetting.Builder sliderMin(int var1) {
         this.sliderMin = var1;
         return this;
      }

      public IntSetting.Builder sliderMax(int var1) {
         this.sliderMax = var1;
         return this;
      }

      public IntSetting.Builder sliderRange(int var1, int var2) {
         this.sliderMin = Math.min(var1, var2);
         this.sliderMax = Math.max(var1, var2);
         return this;
      }

      public IntSetting.Builder noSlider() {
         this.noSlider = true;
         return this;
      }

      public IntSetting build() {
         return new IntSetting(this);
      }
   }
}
