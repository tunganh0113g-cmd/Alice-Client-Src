package com.nnpg.aliceclient.core.setting;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.function.Predicate;
import java.util.stream.Collectors;
import net.minecraft.block.Block;
import net.minecraft.nbt.NbtElement;
import net.minecraft.nbt.NbtList;
import net.minecraft.nbt.NbtString;
import net.minecraft.registry.Registries;
import net.minecraft.util.Identifier;
public class BlockListSetting extends Setting<List<Block>> {
   private final Predicate<Block> filter;
private BlockListSetting(BlockListSetting.Builder var1) {
      super(var1.name, var1.description, List.copyOf(var1.defaultValue), var1.onChanged, var1.visible);
      this.filter = var1.filter;
      this.checkDefault();
   }

   public boolean accepts(Block var1) {
      return var1 != null && (this.filter == null || this.filter.test(var1));
   }

   public boolean isValueValid(List<Block> var1) {
      for (Block var3 : var1) {
         if (var3 == null || this.filter != null && !this.filter.test(var3)) {
            return false;
         }
      }

      return true;
   }

   public List<Block> parseValue(String var1) {
      ArrayList var2 = new ArrayList();

      for (String var6 : var1.split(",")) {
         String var7 = var6.trim().toLowerCase(Locale.ROOT);
         if (!var7.isEmpty()) {
            Identifier var8 = Identifier.tryParse(var7);
            if (var8 == null || !Registries.BLOCK.containsId(var8)) {
               return null;
            }

            var2.add((Block)Registries.BLOCK.get(var8));
         }
      }

      return var2;
   }

   public NbtElement save(List<Block> var1) {
      NbtList var2 = new NbtList();

      for (Block var4 : var1) {
         var2.add(NbtString.of(idOf(var4)));
      }

      return var2;
   }

   public List<Block> load(NbtElement var1) {
      if (var1 instanceof NbtList var2) {
         ArrayList var3 = new ArrayList();

         for (NbtElement var5 : var2) {
            if (!(var5 instanceof NbtString)) {
               return null;
            }

            Identifier var6 = Identifier.tryParse(var5.asString().orElse(""));
            if (var6 != null && Registries.BLOCK.containsId(var6)) {
               var3.add((Block)Registries.BLOCK.get(var6));
            }
         }

         return var3;
      } else {
         return null;
      }
   }

   public List<Block> copy(List<Block> var1) {
      return new ArrayList<>(var1);
   }

   public String valueToString(List<Block> var1) {
      return var1.stream().map(BlockListSetting::idOf).collect(Collectors.joining(", "));
   }

   private static String idOf(Block var0) {
      return Registries.BLOCK.getId(var0).toString();
   }

public static class Builder extends Setting.SettingBuilder<BlockListSetting.Builder, List<Block>, BlockListSetting> {
      private Predicate<Block> filter;

      public Builder() {
         super(List.of());
      }

      public BlockListSetting.Builder defaultValue(Block... var1) {
         return this.defaultValue(List.of(var1));
      }

      public BlockListSetting.Builder filter(Predicate<Block> var1) {
         this.filter = var1;
         return this;
      }

      public BlockListSetting build() {
         return new BlockListSetting(this);
      }
   }
}
