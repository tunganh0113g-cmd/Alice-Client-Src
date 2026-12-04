package com.nnpg.aliceclient.bridge;

import java.util.List;
import java.util.function.BiFunction;
import java.util.function.BiPredicate;
import java.util.function.Function;
import net.minecraft.block.BlockState;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.sound.BlockSoundGroup;
import net.minecraft.text.Text;
import net.minecraft.util.hit.BlockHitResult;

public final class SmpTextureBridge {
   private static volatile SmpTextureBridge.Binding texture;
   private static volatile SmpTextureBridge.Binding spawner;
   private static final ThreadLocal<Boolean> resolvingSound = ThreadLocal.withInitial(() -> false);

   private SmpTextureBridge() {
   }

   public static synchronized void installTexture(
      Object var0,
      Function<ItemStack, ItemStack> var1,
      Function<BlockState, BlockState> var2,
      Function<ItemStack, Text> var3,
      BiFunction<ItemStack, List<Text>, List<Text>> var4,
      Function<BlockState, BlockSoundGroup> var5
   ) {
      if (var0 != null) {
         texture = new SmpTextureBridge.Binding(var0, var1, var2, var3, var4, var5, null);
      }
   }

   public static synchronized void installSpawner(
      Object var0,
      Function<ItemStack, ItemStack> var1,
      Function<BlockState, BlockState> var2,
      Function<ItemStack, Text> var3,
      BiFunction<ItemStack, List<Text>, List<Text>> var4,
      BiPredicate<ClientPlayerEntity, BlockHitResult> var5
   ) {
      if (var0 != null) {
         spawner = new SmpTextureBridge.Binding(var0, var1, var2, var3, var4, null, var5);
      }
   }

   public static synchronized void uninstall(Object var0) {
      if (texture != null && texture.owner == var0) {
         texture = null;
      }

      if (spawner != null && spawner.owner == var0) {
         spawner = null;
      }
   }

   public static ItemStack item(ItemStack var0) {
      if (var0 != null && !var0.isEmpty()) {
         SmpTextureBridge.Binding var1 = spawner;
         SmpTextureBridge.Binding var2 = texture;
         ItemStack var3 = var1 == null ? null : var1.item.apply(var0);
         if (var3 == null && var2 != null) {
            var3 = var2.item.apply(var0);
         }

         return var3 == null ? var0 : var3;
      } else {
         return var0;
      }
   }

   public static BlockState block(BlockState var0) {
      SmpTextureBridge.Binding var1 = spawner;
      SmpTextureBridge.Binding var2 = texture;
      BlockState var3 = var1 == null ? null : var1.block.apply(var0);
      if (var3 == null && var2 != null) {
         var3 = var2.block.apply(var0);
      }

      return var3 == null ? var0 : var3;
   }

   public static Text name(ItemStack var0, Text var1) {
      SmpTextureBridge.Binding var2 = spawner;
      SmpTextureBridge.Binding var3 = texture;
      Text var4 = var2 == null ? null : var2.name.apply(var0);
      if (var4 == null && var3 != null) {
         var4 = var3.name.apply(var0);
      }

      return var4 == null ? var1 : var4;
   }

   public static List<Text> tooltip(ItemStack var0, List<Text> var1) {
      SmpTextureBridge.Binding var2 = spawner;
      SmpTextureBridge.Binding var3 = texture;
      List var4 = var2 == null ? null : var2.tooltip.apply(var0, var1);
      if (var4 == null && var3 != null) {
         var4 = var3.tooltip.apply(var0, var1);
      }

      return var4 == null ? var1 : var4;
   }

   public static boolean hasRenamedTexture(ItemStack var0) {
      SmpTextureBridge.Binding var1 = texture;
      return var1 != null && var0 != null && !var0.isEmpty() && var1.name.apply(var0) != null;
   }

   public static BlockSoundGroup sound(BlockState var0, BlockSoundGroup var1) {
      SmpTextureBridge.Binding var2 = texture;
      if (var2 != null && !resolvingSound.get()) {
         resolvingSound.set(true);

         try {
            BlockSoundGroup var3 = var2.sound.apply(var0);
            return var3 == null ? var1 : var3;
         } finally {
            resolvingSound.remove();
         }
      } else {
         return var1;
      }
   }

   public static boolean interact(ClientPlayerEntity var0, BlockHitResult var1) {
      SmpTextureBridge.Binding var2 = spawner;
      return var2 != null && var0 != null && var1 != null && var2.interact.test(var0, var1);
   }

   private record Binding(
      Object owner,
      Function<ItemStack, ItemStack> item,
      Function<BlockState, BlockState> block,
      Function<ItemStack, Text> name,
      BiFunction<ItemStack, List<Text>, List<Text>> tooltip,
      Function<BlockState, BlockSoundGroup> sound,
      BiPredicate<ClientPlayerEntity, BlockHitResult> interact
   ) {
   }
}
