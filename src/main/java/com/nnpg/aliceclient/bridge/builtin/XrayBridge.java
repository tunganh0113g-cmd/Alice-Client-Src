package com.nnpg.aliceclient.bridge.builtin;

import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.GpuTexture;
import com.nnpg.aliceclient.access.b.rp;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.BlockRenderLayer;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.block.entity.state.BlockEntityRenderState;
import net.minecraft.fluid.FluidState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ColorHelper;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.BlockPos.Mutable;
import net.minecraft.util.shape.VoxelShapes;
import net.minecraft.world.BlockView;

public final class XrayBridge {
   public static final int KEEP = -1;
   private static final int WHITE = -1;
   private static volatile XrayBridge.Owner owner;
   private static volatile XrayBridge.WallHackLink wallHack;
   private static volatile boolean shaderPack;
   private static final ThreadLocal<int[]> ALPHA = ThreadLocal.withInitial(() -> new int[]{-1});
   private static final ThreadLocal<Mutable> DRAWN_POS = ThreadLocal.withInitial(Mutable::new);
   private static final ThreadLocal<Mutable> NEIGHBOUR_POS = ThreadLocal.withInitial(Mutable::new);

   private XrayBridge() {
   }

   public static void install(XrayBridge.Owner var0) {
      if (var0 != null) {
         owner = var0;
      }
   }

   public static void uninstall(XrayBridge.Owner var0) {
      if (owner == var0) {
         owner = null;
      }
   }

   public static void setWallHack(XrayBridge.WallHackLink var0) {
      wallHack = var0;
   }

   public static void setShaderPack(boolean var0) {
      shaderPack = var0;
   }

   public static boolean running() {
      return owner != null;
   }

   private static boolean anyActive() {
      if (owner != null) {
         return true;
      }

      XrayBridge.WallHackLink var0 = wallHack;
      return var0 != null && var0.active();
   }

   public static int alpha(BlockState var0, BlockView var1, BlockPos var2) {
      XrayBridge.Owner var3 = owner;
      XrayBridge.WallHackLink var4 = wallHack;
      boolean var5 = var4 != null && var4.active();
      if (var3 == null && !var5) {
         return -1;
      }

      boolean var6 = var5 && var4.listed(var0.getBlock());
      boolean var7 = var3 != null && !var5 && var3.isBlocked(var0, var1, var2);
      return computeAlpha(var3 != null, var5, var6, var5 ? var4.opacity() : 0, var3 != null ? var3.opacity() : 0, shaderPack, var7);
   }

   private static int computeAlpha(boolean var0, boolean var1, boolean var2, int var3, int var4, boolean var5, boolean var6) {
      if (rp.a()) {
         return rp.c(var0, var1, var2, var3, var4, var5, var6);
      }

      if (var1 && var2) {
         if (var5) {
            return 0;
         } else {
            return var0 ? var4 : var3;
         }
      } else if (var0 && !var1 && var6) {
         return var5 ? 0 : var4;
      } else {
         return -1;
      }
   }

   private static boolean isTranslucent(int var0) {
      return rp.a() ? rp.f(var0) : var0 > 0 && var0 < 255;
   }

   public static int withAlpha(int var0, int var1) {
      return rp.a() ? rp.g(var0, var1) : var0 & 16777215 | Math.clamp(var1, 0, 255) << 24;
   }

   public static boolean beginBlock(BlockView var0, BlockState var1, BlockPos var2) {
      if (!anyActive()) {
         return false;
      }

      int var3 = alpha(var1, var0, var2);
      ALPHA.get()[0] = var3;
      return var3 == 0;
   }

   public static int blockAlpha() {
      return anyActive() ? ALPHA.get()[0] : -1;
   }

   public static float quadAlpha(float var0) {
      int var1 = blockAlpha();
      return var1 == -1 ? var0 : var1 / 255.0F;
   }

   public static boolean beginFluid(BlockView var0, FluidState var1, BlockPos var2) {
      return beginBlock(var0, var1.getBlockState(), var2);
   }

   public static boolean fluidVertex(
      VertexConsumer var0, float var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8, int var9
   ) {
      int var10 = blockAlpha();
      if (var10 == -1) {
         return false;
      }

      var0.vertex(var1, var2, var3)
         .color(ColorHelper.channelFromFloat(var4), ColorHelper.channelFromFloat(var5), ColorHelper.channelFromFloat(var6), var10)
         .texture(var7, var8)
         .light(var9)
         .normal(0.0F, 1.0F, 0.0F);
      return true;
   }

   public static BlockRenderLayer blockLayer(BlockState var0) {
      if (!anyActive()) {
         return null;
      } else {
         return isTranslucent(alpha(var0, null, null)) ? BlockRenderLayer.TRANSLUCENT : null;
      }
   }

   public static BlockRenderLayer fluidLayer(FluidState var0) {
      return anyActive() ? blockLayer(var0.getBlockState()) : null;
   }

   public static boolean forcesDrawSide(BlockState var0) {
      XrayBridge.Owner var1 = owner;
      return var1 != null && !var1.isBlocked(var0, null, null);
   }

   public static boolean drawSideFromNeighbour(BlockState var0, BlockView var1, BlockPos var2, Direction var3, boolean var4) {
      if (!var4 && owner != null) {
         Mutable var5 = DRAWN_POS.get().set(var2, var3.getOpposite());
         return drawSide(var0, var1, var5, var2, var3, var4);
      } else {
         return var4;
      }
   }

   public static boolean drawSideFromBlock(BlockState var0, BlockView var1, BlockPos var2, Direction var3, boolean var4) {
      if (!var4 && owner != null && var3 != null) {
         Mutable var5 = NEIGHBOUR_POS.get().set(var2, var3);
         return drawSide(var0, var1, var2, var5, var3, var4);
      } else {
         return var4;
      }
   }

   private static boolean drawSide(BlockState var0, BlockView var1, BlockPos var2, BlockPos var3, Direction var4, boolean var5) {
      XrayBridge.Owner var6 = owner;
      if (var6 != null && var1 != null) {
         boolean var7 = var6.isBlocked(var0, var1, var2);
         if (var7) {
            return var5;
         }

         BlockState var8 = var1.getBlockState(var3);
         boolean var9 = var8.getCullingFace(var4.getOpposite()) != VoxelShapes.fullCube();
         boolean var10 = var8.getBlock() != var0.getBlock();
         boolean var11 = !var8.isOpaqueFullCube();
         boolean var12 = !var9 && !var10 && !var11 && var6.isBlocked(var8, var1, var3);
         return computeDrawSide(var5, var7, var9, var10, var11, var12);
      } else {
         return var5;
      }
   }

   private static boolean computeDrawSide(boolean var0, boolean var1, boolean var2, boolean var3, boolean var4, boolean var5) {
      if (rp.a()) {
         return rp.e(var0, var1, var2, var3, var4, var5);
      } else {
         return !var0 && !var1 ? var2 || var3 || var4 || var5 : var0;
      }
   }

   public static boolean whiteLightmap(GpuTexture var0) {
      if (owner == null) {
         return false;
      }

      RenderSystem.getDevice().createCommandEncoder().clearColorTexture(var0, -1);
      return true;
   }

   public static boolean noCaveCulling() {
      return owner != null;
   }

   public static boolean fullAmbientLight() {
      return owner != null;
   }

   public static boolean hidesBlockEntity(BlockEntityRenderState var0) {
      XrayBridge.Owner var1 = owner;
      return var1 != null && var0 != null && var0.blockState != null ? var1.isBlocked(var0.blockState, MinecraftClient.getInstance().world, var0.pos) : false;
   }

   public interface Owner {
      boolean isBlocked(BlockState var1, BlockView var2, BlockPos var3);

      int opacity();
   }

   public interface WallHackLink {
      boolean active();

      boolean listed(Block var1);

      int opacity();
   }
}
