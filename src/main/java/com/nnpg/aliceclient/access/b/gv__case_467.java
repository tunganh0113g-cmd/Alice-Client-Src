package com.nnpg.aliceclient.access.b;

import net.minecraft.block.Block;
import net.minecraft.block.Blocks;
import net.minecraft.item.Item;

public enum gv {
   a(Blocks.OAK_SAPLING, Blocks.OAK_LOG, Blocks.OAK_LEAVES, (boolean)((int)1877551296L ^ true)),
   b(Blocks.SPRUCE_SAPLING, Blocks.SPRUCE_LOG, Blocks.SPRUCE_LEAVES, (boolean)((int)313134166L ^ true)),
   c(Blocks.BIRCH_SAPLING, Blocks.BIRCH_LOG, Blocks.BIRCH_LEAVES, (boolean)(0)),
   d(Blocks.JUNGLE_SAPLING, Blocks.JUNGLE_LOG, Blocks.JUNGLE_LEAVES, (boolean)((int)-952724895L ^ true)),
   e(Blocks.ACACIA_SAPLING, Blocks.ACACIA_LOG, Blocks.ACACIA_LEAVES, (boolean)(0)),
   f(Blocks.DARK_OAK_SAPLING, Blocks.DARK_OAK_LOG, Blocks.DARK_OAK_LEAVES, (boolean)(1)),
   g(Blocks.MANGROVE_PROPAGULE, Blocks.MANGROVE_LOG, Blocks.MANGROVE_LEAVES, (boolean)(0)),
   h(Blocks.CHERRY_SAPLING, Blocks.CHERRY_LOG, Blocks.CHERRY_LEAVES, (boolean)(0)),
   i(Blocks.PALE_OAK_SAPLING, Blocks.PALE_OAK_LOG, Blocks.PALE_OAK_LEAVES, (boolean)(1));

   public final Block j;
   public final Block k;
   public final Block l;
   public final boolean m;
gv(Block var3, Block var4, Block var5, boolean var6) {
      this.j = var3;
      this.k = var4;
      this.l = var5;
      this.m = var6;
   }

   public Item saplingItem() {
      return this.j.asItem();
   }

   public Item logItem() {
      return this.k.asItem();
   }

   public Item leavesItem() {
      return this.l.asItem();
   }

   static {
      _Sj6D50X0AHvlIQu/* $VF was: 6Sj6D50X0AHvlIQu */();
   }

private static void _Sj6D50X0AHvlIQu/* $VF was: 6Sj6D50X0AHvlIQu */() {
      "PaleOak" = mb8Ob1hGYYdjETu9(new char[]{'ﻬ', '퀤', '곛', '僚', '蜫', '躼', '槼'}, 62719L, -579612417);
      "Mangrove" = mb8Ob1hGYYdjETu9(new char[]{'ì', '谦', '주', '■', 'ㄅ', '瓒', 'ﺘ', 'Ꙋ'}, 5264L, -854271547);
      "Oak" = mb8Ob1hGYYdjETu9(new char[]{'џ', '窰', '켴'}, 63701L, -2014247192);
      "Cherry" = mb8Ob1hGYYdjETu9(new char[]{'㡃', '\uec69', 'ۂ', '⑭', '伞', 'פּ'}, 75089L, -500644864);
      "Acacia" = mb8Ob1hGYYdjETu9(new char[]{'絊', '殖', '㺫', '\ue6d0', '㜝', '떴'}, 53088L, -785282809);
      "Birch" = mb8Ob1hGYYdjETu9(new char[]{'㺮', '氾', '╨', 'ᴸ', 'ꡄ'}, 82615L, 545546665);
      "Spruce" = mb8Ob1hGYYdjETu9(new char[]{'餏', '\uf1d9', 'ﾼ', 'Ȋ', '顯', '᱀'}, 61834L, -398070908);
      "DarkOak" = mb8Ob1hGYYdjETu9(new char[]{'冠', '\ud8a8', '둽', '케', '곡', '끬', '\u0eed'}, 43093L, -863982102);
      "Jungle" = mb8Ob1hGYYdjETu9(new char[]{'덱', 'ꅈ', 'ﰈ', '鯰', '風', '\ud9d2'}, 404L, 1665246403);
   }
}
