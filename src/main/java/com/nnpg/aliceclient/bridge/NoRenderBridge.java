package com.nnpg.aliceclient.bridge;

import java.util.List;
import java.util.Set;
import java.util.function.Predicate;
import net.minecraft.block.Block;
import net.minecraft.client.render.block.entity.model.BannerBlockModel;
import net.minecraft.client.render.block.entity.state.BannerBlockEntityRenderState;
import net.minecraft.client.render.block.entity.state.BlockEntityRenderState;
import net.minecraft.client.render.command.OrderedRenderCommandQueue;
import net.minecraft.client.render.entity.state.EntityRenderState;
import net.minecraft.client.render.entity.state.LivingEntityRenderState;
import net.minecraft.client.texture.SpriteHolder;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.item.ItemStack;
import net.minecraft.particle.ParticleEffect;
import net.minecraft.particle.ParticleType;
import net.minecraft.registry.entry.RegistryEntry;
public final class NoRenderBridge {
   private static volatile NoRenderBridge.Owner running;

   private NoRenderBridge() {
   }

   public static synchronized void install(NoRenderBridge.Owner var0) {
      if (var0 != null) {
         running = var0;
      }
   }

   public static synchronized void uninstall(NoRenderBridge.Owner var0) {
      if (running == var0) {
         running = null;
      }
   }

   public static NoRenderBridge.Owner module() {
      return running;
   }

   public static boolean is(Predicate<NoRenderBridge.Owner> var0) {
      NoRenderBridge.Owner var1 = running;
      return var1 != null && var0.test(var1);
   }

   public enum BannerRenderMode {
      Everything,
      Pillar,
      None;

}

   public interface Owner {
      boolean noPortalOverlay();

      boolean noSpyglassOverlay();

      boolean noNausea();

      boolean noPumpkinOverlay();

      boolean noPowderedSnowOverlay();

      boolean noFireOverlay();

      boolean noLiquidOverlay();

      boolean noInWallOverlay();

      boolean noVignette();

      boolean noGuiBackground();

      boolean noTotemAnimation();

      boolean noEatParticles();

      boolean noEnchantGlint();

      boolean noBossBar();

      boolean noScoreboard();

      boolean noCrosshair();

      boolean noTitle();

      boolean noHeldItemName();

      boolean noObfuscation();

      boolean noPotionIcons();

      boolean noMessageSignatureIndicator();

      boolean noWeather();

      boolean noWorldBorder();

      boolean noBlindness();

      boolean noDarkness();

      boolean noFog();

      boolean noEnchTableBook();

      boolean noSignText();

      boolean noBlockBreakParticles();

      boolean noBlockBreakOverlay();

      boolean noBeaconBeams();

      boolean noFallingBlocks();

      boolean noCaveCulling();

      boolean noMapMarkers();

      boolean noMapContents();

      NoRenderBridge.BannerRenderMode getBannerRenderMode();

      boolean noFireworkExplosions();

      Set<ParticleType<?>> particleTypes();

      boolean noBarrierInvis();

      boolean noTextureRotations();

      List<Block> blockEntities();

      Set<EntityType<?>> entities();

      boolean noEntity(Entity var1);

      boolean noEntity(EntityType<?> var1);

      boolean getDropSpawnPacket();

      boolean noArmor();

      boolean noInvisibility();

      boolean noGlowing();

      boolean noMobInSpawner();

      boolean noDeadEntities();

      boolean noNametags();

      boolean dropsSpawnPacket(EntityType<?> var1);

      boolean hidesFallingBlock(Entity var1);

      boolean hidesDeadShadow(Entity var1, EntityRenderState var2);

      boolean hidesDeadBody(LivingEntityRenderState var1);

      boolean hidesEatParticles(ItemStack var1);

      boolean hidesTotemAnimation(ItemStack var1);

      boolean hidesBlockEntity(BlockEntityRenderState var1);

      boolean blocksParticle(ParticleEffect var1);

      boolean skyHidden(boolean var1, Entity var2);

      boolean fogApplies(boolean var1, RegistryEntry<StatusEffect> var2);

      boolean revealInvisible(boolean var1);

      boolean hidesInGameBackground();

      Block barrierBlock(Block var1);

      void drawBannerPillar(SpriteHolder var1, MatrixStack var2, OrderedRenderCommandQueue var3, BannerBlockEntityRenderState var4, BannerBlockModel var5);
   }
}
