package com.nnpg.aliceclient.core.setting;

import java.util.function.Consumer;
import java.util.function.Supplier;

public class ProvidedStringSetting extends StringSetting {
   public final Supplier<String[]> supplier;

   private ProvidedStringSetting(String var1, String var2, String var3, Consumer<String> var4, IVisible var5, Supplier<String[]> var6) {
      super(var1, var2, var3, var4, var5);
      this.supplier = var6;
   }

   public String[] getSuggestions() {
      String[] var1 = this.supplier == null ? null : this.supplier.get();
      return var1 == null ? new String[0] : var1;
   }

   public static class Builder extends Setting.SettingBuilder<ProvidedStringSetting.Builder, String, ProvidedStringSetting> {
      private Supplier<String[]> supplier;

      public Builder() {
         super("");
      }

      public ProvidedStringSetting.Builder supplier(Supplier<String[]> var1) {
         this.supplier = var1;
         return this;
      }

      public ProvidedStringSetting build() {
         return new ProvidedStringSetting(this.name, this.description, this.defaultValue, this.onChanged, this.visible, this.supplier);
      }
   }
}
