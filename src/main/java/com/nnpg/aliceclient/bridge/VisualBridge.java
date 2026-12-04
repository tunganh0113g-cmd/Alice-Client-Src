package com.nnpg.aliceclient.bridge;

import java.util.concurrent.atomic.AtomicInteger;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.hud.ChatHud;
import net.minecraft.client.render.RenderTickCounter;
import net.minecraft.scoreboard.ScoreboardObjective;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class VisualBridge {
   private static final Logger LOG = LoggerFactory.getLogger(VisualBridge.3dI2w28HQTZqD1yw[3]);
   private static final AtomicInteger FAILURES = new AtomicInteger();
   private static volatile Object owner;
   private static volatile float aspectRatio;
   private static volatile Object hotbarOwner;
   private static volatile VisualBridge.HotbarRenderer hotbar;
   private static volatile Object sidebarOwner;
   private static volatile VisualBridge.SidebarRenderer sidebar;
   private static volatile Object chatOwner;
   private static volatile VisualBridge.ChatBackground chat;
   @GeneratedField
   private static String[] 3dI2w28HQTZqD1yw = new String[5];

   private VisualBridge() {
   }

   public static void setAspectRatio(Object var0, float var1) {
      if (var0 != null) {
         owner = var0;
         aspectRatio = Float.isFinite(var1) && var1 > 0.1F && var1 < 10.0F ? var1 : 0.0F;
      }
   }

   public static void clear(Object var0) {
      if (owner == var0) {
         aspectRatio = 0.0F;
         owner = null;
      }
   }

   public static float aspectRatio() {
      float var0 = aspectRatio;
      return var0 <= 0.0F ? 0.0F : var0;
   }

   public static void setHotbar(Object var0, VisualBridge.HotbarRenderer var1) {
      if (var0 != null && var1 != null) {
         hotbarOwner = var0;
         hotbar = var1;
      }
   }

   public static void clearHotbar(Object var0) {
      if (hotbarOwner == var0) {
         hotbar = null;
         hotbarOwner = null;
      }
   }

   public static boolean renderHotbar(DrawContext var0, RenderTickCounter var1) {
      VisualBridge.HotbarRenderer var2 = hotbar;
      if (var2 == null) {
         return false;
      }

      try {
         return var2.render(var0, var1);
      } catch (RuntimeException | LinkageError var4) {
         report(3dI2w28HQTZqD1yw[2], var4);
         return false;
      }
   }

   public static void setSidebar(Object var0, VisualBridge.SidebarRenderer var1) {
      if (var0 != null && var1 != null) {
         sidebarOwner = var0;
         sidebar = var1;
      }
   }

   public static void clearSidebar(Object var0) {
      if (sidebarOwner == var0) {
         sidebar = null;
         sidebarOwner = null;
      }
   }

   public static boolean renderSidebar(DrawContext var0, ScoreboardObjective var1) {
      VisualBridge.SidebarRenderer var2 = sidebar;
      if (var2 == null) {
         return false;
      }

      try {
         return var2.render(var0, var1);
      } catch (RuntimeException | LinkageError var4) {
         report(3dI2w28HQTZqD1yw[1], var4);
         return false;
      }
   }

   public static void setChat(Object var0, VisualBridge.ChatBackground var1) {
      if (var0 != null && var1 != null) {
         chatOwner = var0;
         chat = var1;
      }
   }

   public static void clearChat(Object var0) {
      if (chatOwner == var0) {
         chat = null;
         chatOwner = null;
      }
   }

   public static boolean chatRestyled() {
      return chat != null;
   }

   public static void renderChatBackground(ChatHud var0, DrawContext var1, int var2, boolean var3) {
      VisualBridge.ChatBackground var4 = chat;
      if (var4 != null) {
         try {
            var4.render(var0, var1, var2, var3);
         } catch (RuntimeException | LinkageError var6) {
            report(3dI2w28HQTZqD1yw[0], var6);
         }
      }
   }

   private static void report(String var0, Throwable var1) {
      if (FAILURES.getAndIncrement() == 0) {
         LOG.error(3dI2w28HQTZqD1yw[4], var0, var1);
      }
   }

   public static int failureCount() {
      return FAILURES.get();
   }

   static {
      FFwN7ZHOFtiv5C9g();
   }

   @GeneratedMethod
   private static String _toOHcqniqTDUw81/* $VF was: 8toOHcqniqTDUw81 */(char[] var0, long var1, int var3) {
      int var4 = 2044444757 ^ var3;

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
   private static void FFwN7ZHOFtiv5C9g() {
      3dI2w28HQTZqD1yw[0] = _toOHcqniqTDUw81/* $VF was: 8toOHcqniqTDUw81 */(
         new char[]{'Ꭵ', 'ॡ', '룫', '⥇', '춤', 'ﬥ', '穧', '한', '쵐', '蓪', 'ꃜ', '⟐', '旙', '賈', '䭊'}, 97524L, -1583901709
      );
      3dI2w28HQTZqD1yw[1] = _toOHcqniqTDUw81/* $VF was: 8toOHcqniqTDUw81 */(new char[]{'缤', '섈', '帚', '뢖', '퀾', '狤', '뎴'}, 50219L, 856733993);
      3dI2w28HQTZqD1yw[2] = _toOHcqniqTDUw81/* $VF was: 8toOHcqniqTDUw81 */(new char[]{'\ue4a0', '墎', '좎', '㯉', '쯝', '筵'}, 45880L, -891096900);
      3dI2w28HQTZqD1yw[3] = _toOHcqniqTDUw81/* $VF was: 8toOHcqniqTDUw81 */(
         new char[]{'⨱', '\uf661', '瀣', '晰', '棘', '࣭', '픍', '賈', '射', '\uf54c', '\uf480', '\uf1fb', '\uf3b3', '\ue459', '\ue087', '발', '훀', '墜', '싶'},
         81946L,
         -2017776709
      );
      3dI2w28HQTZqD1yw[4] = _toOHcqniqTDUw81/* $VF was: 8toOHcqniqTDUw81 */(
         new char[]{
            '袦',
            '杠',
            '䯹',
            '࿊',
            '\ue90c',
            '夓',
            'ꃾ',
            '\uf31d',
            '夭',
            '䃗',
            '\ufbca',
            '᨞',
            'Ꙟ',
            '호',
            '\ue9bc',
            'ꪟ',
            '靾',
            'Ჰ',
            '\ue23f',
            '\ue15b',
            '䐰',
            '⒑',
            '夾',
            '谞',
            '쨖',
            '狽',
            '⳥',
            '궦',
            '腆',
            '\ue21d',
            '컈',
            '\ue09e',
            '䭎',
            '鰈',
            '\u0bd6',
            '堋',
            '䱅',
            '쑝',
            '鿏',
            '친',
            '踙',
            '\uf389',
            'ޜ',
            'ￎ',
            '\u139a',
            '叁',
            '\uf18e',
            'ࠆ',
            '챟',
            '洄',
            '如',
            '삚',
            '瘝',
            'ꡑ'
         },
         19918L,
         663798372
      );
   }

   @FunctionalInterface
   public interface ChatBackground {
      void render(ChatHud var1, DrawContext var2, int var3, boolean var4);
   }

   @FunctionalInterface
   public interface HotbarRenderer {
      boolean render(DrawContext var1, RenderTickCounter var2);
   }

   @FunctionalInterface
   public interface SidebarRenderer {
      boolean render(DrawContext var1, ScoreboardObjective var2);
   }
}
