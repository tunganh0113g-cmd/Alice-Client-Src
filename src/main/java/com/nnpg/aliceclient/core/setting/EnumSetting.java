package com.nnpg.aliceclient.core.setting;

import java.util.List;
import java.util.function.Consumer;
import net.minecraft.nbt.NbtElement;
import net.minecraft.nbt.NbtString;

public class EnumSetting<T extends Enum<?>> extends Setting<T> {
   private final List<T> values;

   private EnumSetting(String var1, String var2, T var3, Consumer<T> var4, IVisible var5) {
      super(var1, var2, (T)var3, var4, var5);
      this.values = List.of((T[])var3.getDeclaringClass().getEnumConstants());
   }

   public List<T> getValues() {
      return this.values;
   }

   public boolean isValueValid(T var1) {
      return this.values.contains(var1);
   }

   public T parseValue(String var1) {
      for (Enum var3 : this.values) {
         if (var3.name().equalsIgnoreCase(var1)) {
            return (T)var3;
         }
      }

      for (Enum var5 : this.values) {
         if (var5.toString().equalsIgnoreCase(var1)) {
            return (T)var5;
         }
      }

      return null;
   }

   public NbtElement save(T var1) {
      return NbtString.of(var1.name());
   }

   public T load(NbtElement var1) {
      if (!(var1 instanceof NbtString)) {
         return null;
      }

      String var2 = var1.asString().orElse("");

      for (Enum var4 : this.values) {
         if (var4.name().equals(var2)) {
            return (T)var4;
         }
      }

      return this.parseValue(var2);
   }

   public static class Builder<T extends Enum<?>> extends Setting.SettingBuilder<EnumSetting.Builder<T>, T, EnumSetting<T>> {
      public Builder() {
         super(null);
      }

      public EnumSetting<T> build() {
         return new EnumSetting<>(this.name, this.description, this.defaultValue, this.onChanged, this.visible);
      }
   }
}
