package com.nnpg.aliceclient.bridge;

import com.nnpg.aliceclient.utils.ReportOnce;
import java.util.function.BooleanSupplier;
import java.util.function.Predicate;
import net.minecraft.util.math.BlockPos;
public final class BuildRepairBridge {
   private static volatile BuildRepairBridge.Lease lease;
   private static volatile boolean clientHookInstalled;
   private static volatile boolean managerHookInstalled;
   @GeneratedField
   private static String[] n0jLrjDIWaAGWJi2 = new String[3];

   private BuildRepairBridge() {
   }

   public static boolean install(Object var0, BooleanSupplier var1, Predicate<BlockPos> var2) {
      if (var0 != null && var1 != null && var2 != null && clientHookInstalled && managerHookInstalled) {
         lease = new BuildRepairBridge.Lease(var0, var1, var2);
         return true;
      } else {
         return false;
      }
   }

   public static void clientHookInstalled() {
      clientHookInstalled = true;
   }

   public static void managerHookInstalled() {
      managerHookInstalled = true;
   }

   public static boolean isReady() {
      return clientHookInstalled && managerHookInstalled;
   }

   public static void uninstall(Object var0) {
      BuildRepairBridge.Lease var1 = lease;
      if (var1 != null && var1.owner() == var0) {
         lease = null;
      }
   }

   public static boolean suppressVanillaMining() {
      BuildRepairBridge.Lease var0 = lease;

      try {
         return var0 != null && var0.active().getAsBoolean();
      } catch (RuntimeException | LinkageError var2) {
         ReportOnce.report(n0jLrjDIWaAGWJi2[1], var2);
         return false;
      }
   }

   public static boolean ownsMining(BlockPos var0) {
      BuildRepairBridge.Lease var1 = lease;

      try {
         return var0 != null && var1 != null && var1.active().getAsBoolean() && var1.allowed().test(var0);
      } catch (RuntimeException | LinkageError var3) {
         ReportOnce.report(n0jLrjDIWaAGWJi2[2], var3);
         return false;
      }
   }

   public static boolean rejectMining(BlockPos var0) {
      BuildRepairBridge.Lease var1 = lease;

      try {
         return var1 != null && var1.active().getAsBoolean() && !var1.allowed().test(var0);
      } catch (RuntimeException | LinkageError var3) {
         ReportOnce.report(n0jLrjDIWaAGWJi2[0], var3);
         return false;
      }
   }

   static {
      _wgmSaGPE24uJVVN/* $VF was: 1wgmSaGPE24uJVVN */();
   }

   @GeneratedMethod
   private static String _0Xvi6BbIxpEgxbr/* $VF was: 80Xvi6BbIxpEgxbr */(char[] var0, long var1, int var3) {
      int var4 = -1575163060 ^ var3;

      for (int var5 = 0; var5 < var0.length; var5++) {
         int var7 = var4 ^ (int)var1 ^ ~var5;
         int var8 = var7 ^ var3 - var5 * var0.length;
         var4 = -var8 * var3 | var5;
         var0[var5] = (char)(var0[var5] ^ var4);
         int var6 = var5 & 0xFF;
         var3 = var3 << var6 | var3 >>> -var6;
         var1 ^= var6;
      }

      return new String(var0);
   }

   @GeneratedMethod
   private static void _wgmSaGPE24uJVVN/* $VF was: 1wgmSaGPE24uJVVN */() {
      n0jLrjDIWaAGWJi2[0] = _0Xvi6BbIxpEgxbr/* $VF was: 80Xvi6BbIxpEgxbr */(
         new char[]{
            '\ue50d',
            '\ude54',
            '䢞',
            '음',
            '虆',
            '⊪',
            '甗',
            '\u202b',
            '⥉',
            'ש',
            'Ŝ',
            '\ue7aa',
            '幜',
            '\udd0c',
            '\ue8c7',
            '母',
            '殐',
            '뎽',
            '음',
            '瑶',
            '孙',
            '죰',
            '\ue3d3',
            'ᡗ',
            '쀯',
            'ࣼ',
            'ደ',
            'ꅚ',
            '꿟',
            '韛',
            '땓',
            '羶',
            '溎',
            '蟈',
            'ႌ',
            '塌'
         },
         21978L,
         55622292
      );
      n0jLrjDIWaAGWJi2[1] = _0Xvi6BbIxpEgxbr/* $VF was: 80Xvi6BbIxpEgxbr */(
         new char[]{
            'ભ',
            '䟈',
            '羮',
            '쀈',
            '燞',
            '糘',
            '躶',
            '댛',
            '졺',
            '↙',
            '\uebbd',
            '肮',
            '⇼',
            '飜',
            '砖',
            '\ude7d',
            'ࠞ',
            '슻',
            '湍',
            '℞',
            'ꙸ',
            '렚',
            'ऻ',
            '픗',
            '嫋',
            '\uf4ec',
            '榪',
            '洏',
            'წ',
            'Ḹ',
            '櫍',
            '霌',
            '컴',
            '쉒',
            '兀',
            '\uea92',
            '\ue2da',
            '㙃',
            'ꗆ',
            'ꝺ',
            '裓',
            '\uead5',
            '᱃',
            '\uee95',
            '虛'
         },
         77693L,
         1694456806
      );
      n0jLrjDIWaAGWJi2[2] = _0Xvi6BbIxpEgxbr/* $VF was: 80Xvi6BbIxpEgxbr */(
         new char[]{
            '\ued47',
            '淬',
            '\ue20f',
            '㚴',
            'ᯤ',
            '㒪',
            '慏',
            '슳',
            '㔸',
            '챋',
            '潈',
            '哮',
            '孎',
            '뛬',
            '㲧',
            'ऽ',
            '㭼',
            '\uea93',
            '鵀',
            '辖',
            '臸',
            '釲',
            'ΐ',
            '㽷',
            '᱕',
            '鷨',
            '⨑',
            'ఈ',
            '熱',
            'ꁴ',
            'ヱ',
            '\ue936',
            'ꎎ',
            '箆'
         },
         73861L,
         -106945465
      );
   }

   private record Lease(Object owner, BooleanSupplier active, Predicate<BlockPos> allowed) {
   }
}
