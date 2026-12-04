package com.nnpg.aliceclient.core.setting;

import net.minecraft.nbt.NbtDouble;
import net.minecraft.nbt.NbtElement;

public class DoubleSetting extends Setting<Double> {
   public final double min;
   public final double max;
   public final double sliderMin;
   public final double sliderMax;
   public final int decimalPlaces;
   public final boolean noSlider;

   private DoubleSetting(DoubleSetting.Builder var1) {
      super(var1.name, var1.description, var1.defaultValue, var1.onChanged, var1.visible);
      this.min = var1.min;
      this.max = var1.max;
      double var2 = Math.max(var1.sliderMin, this.min);
      double var4 = Math.max(Math.min(var1.sliderMax, this.max), var2);
      Double var6 = var1.defaultValue;
      if (var6 != null && var6 >= this.min && var6 <= this.max) {
         var2 = Math.min(var2, var6);
         var4 = Math.max(var4, var6);
      }

      this.sliderMin = var2;
      this.sliderMax = var4;
      this.decimalPlaces = var1.decimalPlaces;
      this.noSlider = var1.noSlider;
      this.checkDefault();
   }

   public boolean isValueValid(Double var1) {
      return !Double.isNaN(var1) && var1 >= this.min && var1 <= this.max;
   }

   public Double parseValue(String var1) {
      return Double.parseDouble(var1);
   }

   public NbtElement save(Double var1) {
      return NbtDouble.of(var1);
   }

   public Double load(NbtElement var1) {
      return var1 instanceof NbtDouble ? (Double)var1.asDouble().orElse(null) : null;
   }

   public static class Builder extends Setting.SettingBuilder<DoubleSetting.Builder, Double, DoubleSetting> {
      private double min = Double.NEGATIVE_INFINITY;
      private double max = Double.POSITIVE_INFINITY;
      private double sliderMin = 0.0;
      private double sliderMax = 10.0;
      private int decimalPlaces = 3;
      private boolean noSlider;

      public Builder() {
         super(0.0);
      }

      public DoubleSetting.Builder min(double var1) {
         this.min = var1;
         return this;
      }

      public DoubleSetting.Builder max(double var1) {
         this.max = var1;
         return this;
      }

      public DoubleSetting.Builder range(double var1, double var3) {
         this.min = Math.min(var1, var3);
         this.max = Math.max(var1, var3);
         return this;
      }

      public DoubleSetting.Builder sliderMin(double var1) {
         this.sliderMin = var1;
         return this;
      }

      public DoubleSetting.Builder sliderMax(double var1) {
         this.sliderMax = var1;
         return this;
      }

      public DoubleSetting.Builder sliderRange(double var1, double var3) {
         this.sliderMin = Math.min(var1, var3);
         this.sliderMax = Math.max(var1, var3);
         return this;
      }

      public DoubleSetting.Builder decimalPlaces(int var1) {
         this.decimalPlaces = var1;
         return this;
      }

      public DoubleSetting.Builder noSlider() {
         this.noSlider = true;
         return this;
      }

      public DoubleSetting build() {
         return new DoubleSetting(this);
      }
   }
}
