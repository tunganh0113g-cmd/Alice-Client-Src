package com.nnpg.aliceclient.core.setting;

import java.util.Locale;
import java.util.function.Predicate;
import net.minecraft.item.Item;
import net.minecraft.nbt.NbtElement;
import net.minecraft.nbt.NbtString;
import net.minecraft.registry.Registries;
import net.minecraft.util.Identifier;

public class ItemSetting extends Setting<Item> {
   private final Predicate<Item> filter;

   private ItemSetting(ItemSetting.Builder var1) {
      super(var1.name, var1.description, var1.defaultValue, var1.onChanged, var1.visible);
      this.filter = var1.filter;
      this.checkDefault();
   }

   public boolean accepts(Item var1) {
      return var1 != null && (this.filter == null || this.filter.test(var1));
   }

   public boolean isValueValid(Item var1) {
      return var1 != null && (this.filter == null || this.filter.test(var1));
   }

   public Item parseValue(String var1) {
      Identifier var2 = Identifier.tryParse(var1.toLowerCase(Locale.ROOT));
      return var2 != null && Registries.ITEM.containsId(var2) ? (Item)Registries.ITEM.get(var2) : null;
   }

   public NbtElement save(Item var1) {
      return NbtString.of(idOf(var1));
   }

   public Item load(NbtElement var1) {
      return !(var1 instanceof NbtString) ? null : this.parseValue(var1.asString().orElse(""));
   }

   public String valueToString(Item var1) {
      return idOf(var1);
   }

   private static String idOf(Item var0) {
      return Registries.ITEM.getId(var0).toString();
   }

   public static class Builder extends Setting.SettingBuilder<ItemSetting.Builder, Item, ItemSetting> {
      private Predicate<Item> filter;

      public Builder() {
         super(null);
      }

      public ItemSetting.Builder filter(Predicate<Item> var1) {
         this.filter = var1;
         return this;
      }

      public ItemSetting build() {
         return new ItemSetting(this);
      }
   }
}
