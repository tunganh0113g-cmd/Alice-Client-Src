package com.nnpg.aliceclient.utils;

import com.nnpg.aliceclient.access.b.rj;
import com.nnpg.aliceclient.access.b.wk;
import java.util.function.BiFunction;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.client.MinecraftClient;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.AttributeModifiersComponent;
import net.minecraft.enchantment.Enchantments;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.attribute.EntityAttributeInstance;
import net.minecraft.entity.attribute.EntityAttributeModifier;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.MaceItem;
import net.minecraft.registry.tag.DamageTypeTags;
import net.minecraft.registry.tag.EntityTypeTags;
import net.minecraft.registry.tag.FluidTags;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.world.BlockView;
import net.minecraft.world.RaycastContext;
import net.minecraft.world.World;
import net.minecraft.world.Heightmap.Type;
import net.minecraft.world.RaycastContext.FluidHandling;
import net.minecraft.world.RaycastContext.ShapeType;
public final class DamageUtils {
   public static final float ADDON_SOLID_BLAST_RESISTANCE = 600.0F;
   private static volatile DamageUtils.Model model = DamageUtils.Model.VANILLA;
   public static final DamageUtils.RaycastFactory HIT_FACTORY = (var0, var1) -> {
      World var2 = world();
      return var2 == null ? null : hit(var2.getBlockState(var1), var2, var1, var0, true);
   };

   private DamageUtils() {
   }

   public static DamageUtils.Model model() {
      return model;
   }

   public static void setModel(DamageUtils.Model var0) {
      model = var0 == null ? DamageUtils.Model.VANILLA : var0;
   }

   public static DamageUtils.RaycastFactory getOverridingHitFactory(BlockPos var0, BlockState var1) {
      return (var2, var3) -> {
         World var4 = world();
         if (var4 == null) {
            return null;
         } else {
            return var3.equals(var0) ? hit(var1, var4, var3, var2, false) : hit(var4.getBlockState(var3), var4, var3, var2, true);
         }
      };
   }

   private static BlockHitResult hit(BlockState var0, BlockView var1, BlockPos var2, DamageUtils.ExposureRaycastContext var3, boolean var4) {
      if (var4 && model == DamageUtils.Model.ADDON && var0.getBlock().getBlastResistance() < 600.0F) {
         return null;
      }

      VoxelShape var5 = var0.getCollisionShape(var1, var2);
      return var5.isEmpty() ? null : var5.raycast(var3.start(), var3.end(), var2);
   }

   public static float crystalDamage(LivingEntity var0, Vec3d var1, Box var2, Vec3d var3, DamageUtils.RaycastFactory var4) {
      return explosionDamage(var0, var1, var2, var3, 6.0F, var4);
   }

   public static float bedDamage(LivingEntity var0, Vec3d var1, Box var2, Vec3d var3, DamageUtils.RaycastFactory var4) {
      return explosionDamage(var0, var1, var2, var3, 5.0F, var4);
   }

   public static float anchorDamage(LivingEntity var0, Vec3d var1, Box var2, Vec3d var3, DamageUtils.RaycastFactory var4) {
      return explosionDamage(var0, var1, var2, var3, 5.0F, var4);
   }

   public static float crystalDamage(LivingEntity var0, Vec3d var1) {
      return explosionDamage(var0, var1, 6.0F, false, HIT_FACTORY);
   }

   public static float crystalDamage(LivingEntity var0, Vec3d var1, boolean var2, BlockPos var3) {
      DamageUtils.RaycastFactory var4 = var3 == null ? HIT_FACTORY : getOverridingHitFactory(var3, Blocks.OBSIDIAN.getDefaultState());
      return explosionDamage(var0, var1, 6.0F, var2, var4);
   }

   public static float bedDamage(LivingEntity var0, Vec3d var1) {
      return explosionDamage(var0, var1, 5.0F, false, HIT_FACTORY);
   }

   public static float anchorDamage(LivingEntity var0, Vec3d var1) {
      return explosionDamage(var0, var1, 5.0F, false, getOverridingHitFactory(BlockPos.ofFloored(var1), Blocks.AIR.getDefaultState()));
   }

   private static float explosionDamage(LivingEntity var0, Vec3d var1, float var2, boolean var3, DamageUtils.RaycastFactory var4) {
      if (var0 == null) {
         return 0.0F;
      } else if (var0 instanceof PlayerEntity var5 && var5.isCreative()) {
         return 0.0F;
      } else {
         Vec3d var6 = var3 ? var0.getVelocity() : Vec3d.ZERO;
         return explosionDamage(var0, var0.getEntityPos().add(var6), var0.getBoundingBox().offset(var6), var1, var2, var4);
      }
   }

   public static float explosionDamage(LivingEntity var0, Vec3d var1, Box var2, Vec3d var3, float var4, DamageUtils.RaycastFactory var5) {
      World var6 = world();
      if (var6 != null && var0 != null) {
         double var7 = var1.distanceTo(var3);
         if (var7 > var4 * 2.0) {
            return 0.0F;
         }

         double var9 = getExposure(var3, var2, var5);
         float var11 = model == DamageUtils.Model.ADDON ? wk.b(var4, var7, var9) : wk.a(var4, var7, var9);
         return calculateReductions(var11, var0, var6.getDamageSources().explosion(null, null));
      } else {
         return 0.0F;
      }
   }

   public static double getExposure(Vec3d var0, Box var1, DamageUtils.RaycastFactory var2) {
      double var3 = 1.0 / ((var1.maxX - var1.minX) * 2.0 + 1.0);
      double var5 = 1.0 / ((var1.maxY - var1.minY) * 2.0 + 1.0);
      double var7 = 1.0 / ((var1.maxZ - var1.minZ) * 2.0 + 1.0);
      if (!(var3 < 0.0) && !(var5 < 0.0) && !(var7 < 0.0)) {
         double var9 = (1.0 - Math.floor(1.0 / var3) * var3) / 2.0;
         double var11 = (1.0 - Math.floor(1.0 / var7) * var7) / 2.0;
         int var13 = 0;
         int var14 = 0;

         for (double var15 = 0.0; var15 <= 1.0; var15 += var3) {
            for (double var17 = 0.0; var17 <= 1.0; var17 += var5) {
               for (double var19 = 0.0; var19 <= 1.0; var19 += var7) {
                  Vec3d var21 = new Vec3d(
                     MathHelper.lerp(var15, var1.minX, var1.maxX) + var9,
                     MathHelper.lerp(var17, var1.minY, var1.maxY),
                     MathHelper.lerp(var19, var1.minZ, var1.maxZ) + var11
                  );
                  DamageUtils.ExposureRaycastContext var22 = new DamageUtils.ExposureRaycastContext(var21, var0);
                  BlockHitResult var23 = (BlockHitResult)BlockView.raycast(var21, var0, var22, var2, var0x -> null);
                  if (var23 == null) {
                     var13++;
                  }

                  var14++;
               }
            }
         }

         return var14 == 0 ? 0.0 : (double)var13 / var14;
      } else {
         return 0.0;
      }
   }

   public static float calculateReductions(float var0, Entity var1, DamageSource var2) {
      World var3 = var1.getEntityWorld();
      boolean var4 = model == DamageUtils.Model.VANILLA;
      if (var2.isScaledWithDifficulty() && (!var4 || var1 instanceof PlayerEntity)) {
         var0 = var4 ? wk.c(var0, var3.getDifficulty()) : addonDifficulty(var0, var3);
      }

      if (!(var1 instanceof LivingEntity var5)) {
         return Math.max(var0, 0.0F);
      } else {
         if (!var4 || !var2.isIn(DamageTypeTags.BYPASSES_ARMOR)) {
            var0 = wk.d(var0, var5.getArmor(), (float)var5.getAttributeValue(EntityAttributes.ARMOR_TOUGHNESS));
         }

         if (var4 && var2.isIn(DamageTypeTags.BYPASSES_EFFECTS)) {
            return Math.max(var0, 0.0F);
         }

         StatusEffectInstance var6 = var5.getStatusEffect(StatusEffects.RESISTANCE);
         if (var6 != null && (!var4 || !var2.isIn(DamageTypeTags.BYPASSES_RESISTANCE))) {
            var0 = var4 ? wk.e(var0, var6.getAmplifier()) : Math.max(var0 * (1.0F - (var6.getAmplifier() + 1) * 0.2F), 0.0F);
         }

         if (!var4 || !(var0 <= 0.0F) && !var2.isIn(DamageTypeTags.BYPASSES_ENCHANTMENTS)) {
            return !var4 && var2.isIn(DamageTypeTags.BYPASSES_INVULNERABILITY)
               ? Math.max(var0, 0.0F)
               : Math.max(wk.f(var0, protectionPoints(var5, var2, var4)), 0.0F);
         } else {
            return Math.max(var0, 0.0F);
         }
      }
   }

   private static float addonDifficulty(float var0, World var1) {
      return switch (var1.getDifficulty()) {
         case EASY -> Math.min(var0 / 2.0F + 1.0F, var0);
         case HARD -> var0 * 1.5F;
         default -> var0;
      };
   }

   private static float protectionPoints(LivingEntity var0, DamageSource var1, boolean var2) {
      boolean var3 = !var2 || !var1.isIn(DamageTypeTags.BYPASSES_INVULNERABILITY);
      boolean var4 = var1.isIn(DamageTypeTags.IS_EXPLOSION);
      boolean var5 = var1.isIn(DamageTypeTags.IS_FIRE);
      boolean var6 = var1.isIn(DamageTypeTags.IS_PROJECTILE);
      boolean var7 = var1.isIn(DamageTypeTags.IS_FALL);
      int[] var8 = new int[20];
      byte var9 = 0;

      for (EquipmentSlot var13 : new EquipmentSlot[]{EquipmentSlot.HEAD, EquipmentSlot.CHEST, EquipmentSlot.LEGS, EquipmentSlot.FEET}) {
         ItemStack var14 = var0.getEquippedStack(var13);
         if (!var14.isEmpty()) {
            var8[var9] = var3 ? Utils.getEnchantmentLevel(var14, Enchantments.PROTECTION) : 0;
            var8[var9 + 1] = var4 ? Utils.getEnchantmentLevel(var14, Enchantments.BLAST_PROTECTION) : 0;
            var8[var9 + 2] = var5 ? Utils.getEnchantmentLevel(var14, Enchantments.FIRE_PROTECTION) : 0;
            var8[var9 + 3] = var6 ? Utils.getEnchantmentLevel(var14, Enchantments.PROJECTILE_PROTECTION) : 0;
            var8[var9 + 4] = var7 ? Utils.getEnchantmentLevel(var14, Enchantments.FEATHER_FALLING) : 0;
         }

         var9 += 5;
      }

      Float var15 = rj.f(var8, var3, var4, var5, var6, var7);
      if (var15 != null) {
         return var15;
      }

      float var16 = 0.0F;

      for (byte var17 = 0; var17 < var8.length; var17 += 5) {
         if (var3) {
            var16 += var8[var17];
         }

         if (var4) {
            var16 += 2 * var8[var17 + 1];
         }

         if (var5) {
            var16 += 2 * var8[var17 + 2];
         }

         if (var6) {
            var16 += 2 * var8[var17 + 3];
         }

         if (var7) {
            var16 += 3 * var8[var17 + 4];
         }
      }

      return var16;
   }

   public static float getAttackDamage(LivingEntity var0, Entity var1) {
      return attackDamage(var0, var1, var0.getWeaponStack(), (float)var0.getAttributeValue(EntityAttributes.ATTACK_DAMAGE), Float.NaN);
   }

   public static float getAttackDamage(LivingEntity var0, Entity var1, ItemStack var2) {
      return attackDamage(var0, var1, var2, weaponAttackDamage(var0, var2), Float.NaN);
   }

   public static float getAttackDamage(LivingEntity var0, Entity var1, ItemStack var2, float var3) {
      return attackDamage(var0, var1, var2, weaponAttackDamage(var0, var2), var3);
   }

   public static double attackPeriodTicks(LivingEntity var0, ItemStack var1) {
      EntityAttributeInstance var2 = var0.getAttributeInstance(EntityAttributes.ATTACK_SPEED);
      if (var2 == null) {
         return 0.0;
      }

      EntityAttributeInstance var3 = new EntityAttributeInstance(EntityAttributes.ATTACK_SPEED, var0x -> {});
      var3.setBaseValue(var2.getBaseValue());

      for (EntityAttributeModifier var5 : var2.getModifiers()) {
         var3.addTemporaryModifier(var5);
      }

      var3.removeModifier(Item.BASE_ATTACK_SPEED_MODIFIER_ID);
      AttributeModifiersComponent var7 = (AttributeModifiersComponent)var1.get(DataComponentTypes.ATTRIBUTE_MODIFIERS);
      if (var7 != null) {
         var7.applyModifiers(EquipmentSlot.MAINHAND, (var1x, var2x) -> {
            if (var1x == EntityAttributes.ATTACK_SPEED) {
               var3.updateModifier(var2x);
            }
         });
      }

      double var8 = var3.getValue();
      return var8 > 0.0 ? 20.0 / var8 : 0.0;
   }

   private static float weaponAttackDamage(LivingEntity var0, ItemStack var1) {
      EntityAttributeInstance var2 = var0.getAttributeInstance(EntityAttributes.ATTACK_DAMAGE);
      if (var2 == null) {
         return 0.0F;
      }

      EntityAttributeInstance var3 = new EntityAttributeInstance(EntityAttributes.ATTACK_DAMAGE, var0x -> {});
      var3.setBaseValue(var2.getBaseValue());

      for (EntityAttributeModifier var5 : var2.getModifiers()) {
         var3.addTemporaryModifier(var5);
      }

      var3.removeModifier(Item.BASE_ATTACK_DAMAGE_MODIFIER_ID);
      AttributeModifiersComponent var6 = (AttributeModifiersComponent)var1.get(DataComponentTypes.ATTRIBUTE_MODIFIERS);
      if (var6 != null) {
         var6.applyModifiers(EquipmentSlot.MAINHAND, (var1x, var2x) -> {
            if (var1x == EntityAttributes.ATTACK_DAMAGE) {
               var3.updateModifier(var2x);
            }
         });
      }

      return (float)var3.getValue();
   }

   private static float attackDamage(LivingEntity var0, Entity var1, ItemStack var2, float var3, float var4) {
      World var5 = var0.getEntityWorld();
      boolean var6 = model == DamageUtils.Model.VANILLA;
      DamageSource var7 = var0 instanceof PlayerEntity var8 ? var5.getDamageSources().playerAttack(var8) : var5.getDamageSources().mobAttack(var0);
      float var20 = wk.h(Utils.getEnchantmentLevel(var2, Enchantments.SHARPNESS));
      float var9 = var20;
      if (var1.getType().isIn(EntityTypeTags.SENSITIVE_TO_SMITE)) {
         var9 += wk.i(Utils.getEnchantmentLevel(var2, Enchantments.SMITE));
      }

      if (var1.getType().isIn(EntityTypeTags.SENSITIVE_TO_BANE_OF_ARTHROPODS)) {
         var9 += wk.i(Utils.getEnchantmentLevel(var2, Enchantments.BANE_OF_ARTHROPODS));
      }

      if (var1.getType().isIn(EntityTypeTags.SENSITIVE_TO_IMPALING)) {
         var9 += wk.i(Utils.getEnchantmentLevel(var2, Enchantments.IMPALING));
      }

      float var10 = var3;
      if (var0 instanceof PlayerEntity var11) {
         float var12 = Float.isNaN(var4) ? var11.getAttackCooldownProgress(0.5F) : var4;
         boolean var13 = var2.getItem() instanceof MaceItem;
         float var14 = 0.0F;
         int var15 = 0;
         if (var13) {
            var14 = ((MaceItem)var2.getItem()).getBonusAttackDamage(var1, var3 * (0.2F + var12 * var12 * 0.8F), var7);
            if (var14 > 0.0F) {
               var15 = Utils.getEnchantmentLevel(var2, Enchantments.DENSITY);
            }
         }

         float var16 = (float)var0.fallDistance;
         boolean var17 = var12 > 0.9F
            && var16 > 0.0F
            && !var0.isOnGround()
            && !var0.isClimbing()
            && !var0.isTouchingWater()
            && !var0.hasStatusEffect(StatusEffects.BLINDNESS)
            && !var0.hasVehicle()
            && (!var6 || !var0.isSprinting() && var1 instanceof LivingEntity);
         int var18 = 1;
         if (var6) {
            var18 |= 2;
         }

         if (var13) {
            var18 |= 4;
         }

         if (var17) {
            var18 |= 512;
         } else {
            var18 |= 8;
         }

         Float var19 = rj.d(var3, var20, var9 - var20, var12, var14, var15, var16, var18);
         if (var19 == null) {
            var10 *= 0.2F + var12 * var12 * 0.8F;
            var9 *= var12;
            if (var13 && var14 > 0.0F) {
               if (var15 > 0) {
                  var14 += (float)((var6 ? 0.5 * var15 : 0.5) * var16);
               }

               var10 += var14;
            }

            if (var17) {
               var10 *= 1.5F;
            }

            var19 = var10 + var9;
         }

         return calculateReductions(var19, var1, var7);
      } else {
         return calculateReductions(var10 + var9, var1, var7);
      }
   }

   public static float fallDamage(LivingEntity var0) {
      World var1 = var0.getEntityWorld();
      if (var0 instanceof PlayerEntity var2 && var2.getAbilities().flying) {
         return 0.0F;
      } else if (!var0.hasStatusEffect(StatusEffects.SLOW_FALLING) && !var0.hasStatusEffect(StatusEffects.LEVITATION)) {
         boolean var13 = model == DamageUtils.Model.VANILLA;
         if (var13 && var0.getType().isIn(EntityTypeTags.FALL_DAMAGE_IMMUNE)) {
            return 0.0F;
         }

         int var6 = var1.getTopY(Type.MOTION_BLOCKING, var0.getBlockX(), var0.getBlockZ());
         double var3;
         BlockPos var5;
         if (var0.getBlockY() >= var6) {
            var3 = var6;
            var5 = new BlockPos(var0.getBlockX(), var6 - 1, var0.getBlockZ());
         } else {
            BlockHitResult var7 = var1.raycast(
               new RaycastContext(var0.getEntityPos(), new Vec3d(var0.getX(), var1.getBottomY(), var0.getZ()), ShapeType.COLLIDER, FluidHandling.WATER, var0)
            );
            if (var7.getType() == net.minecraft.util.hit.HitResult.Type.MISS) {
               return 0.0F;
            }

            var3 = var13 ? var7.getPos().y : var7.getBlockPos().getY();
            var5 = var7.getBlockPos();
         }

         if (var13 && var1.getFluidState(var5).isIn(FluidTags.WATER)) {
            return 0.0F;
         }

         double var14 = var0.getY() - var3 + var0.fallDistance;
         float var9;
         if (var13) {
            var9 = wk.g(var14, var0.getAttributeValue(EntityAttributes.SAFE_FALL_DISTANCE), var0.getAttributeValue(EntityAttributes.FALL_DAMAGE_MULTIPLIER));
         } else {
            StatusEffectInstance var10 = var0.getStatusEffect(StatusEffects.JUMP_BOOST);
            Float var11 = rj.e(var14, 0.0, 1.0, false, var10 != null, var10 == null ? 0 : var10.getAmplifier());
            if (var11 != null) {
               var9 = var11;
            } else {
               int var12 = (int)(var14 - 3.0);
               if (var10 != null) {
                  var12 -= var10.getAmplifier() + 1;
               }

               var9 = var12;
            }
         }

         return calculateReductions(var9, var0, var1.getDamageSources().fall());
      } else {
         return 0.0F;
      }
   }

   private static World world() {
      MinecraftClient var0 = MinecraftClient.getInstance();
      return var0 == null ? null : var0.world;
   }

   public record ExposureRaycastContext(Vec3d start, Vec3d end) {
   }

   public enum Model {
      ADDON,
      VANILLA;

static {
         _F76OZv6lId7vTYS/* $VF was: 1F76OZv6lId7vTYS */();
      }

@GeneratedMethod
      private static void _F76OZv6lId7vTYS/* $VF was: 1F76OZv6lId7vTYS */() {
         "ADDON" = lhtIOBy69Vdr1gvW(new char[]{'灱', '䏙', '\u20fe', '\uebbc', '⾚'}, 80290L, -633065507);
         "VANILLA" = lhtIOBy69Vdr1gvW(new char[]{'帆', '毊', '훐', '吺', 'ঙ', 'ᦹ', '퇯'}, 18954L, -1885622150);
      }
   }

   public interface RaycastFactory extends BiFunction<DamageUtils.ExposureRaycastContext, BlockPos, BlockHitResult> {
   }
}
