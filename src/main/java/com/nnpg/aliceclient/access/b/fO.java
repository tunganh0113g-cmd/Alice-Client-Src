package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.bridge.builtin.FreecamBridge;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.item.Item;
import net.minecraft.util.math.BlockPos;

public record fO(
   boolean ready,
   Map<Integer, Map<Item, Integer>> needed,
   Map<Integer, Map<Item, Integer>> done,
   Map<Integer, BlockPos> unknown,
   Map<Integer, Map<Item, Integer>> fluid
) {
   private final boolean a;
   private final Map<Integer, Map<Item, Integer>> b;
   private final Map<Integer, Map<Item, Integer>> c;
   private final Map<Integer, BlockPos> d;
   private final Map<Integer, Map<Item, Integer>> e;
public fO(boolean var1, Map<Integer, Map<Item, Integer>> var2, Map<Integer, Map<Item, Integer>> var3, Map<Integer, BlockPos> var4) {
      this(var1, var2, var3, var4, Map.of());
   }

   public fO(
      boolean ready,
      Map<Integer, Map<Item, Integer>> needed,
      Map<Integer, Map<Item, Integer>> done,
      Map<Integer, BlockPos> unknown,
      Map<Integer, Map<Item, Integer>> fluid
   ) {
      this.a = ready;
      this.b = needed;
      this.c = done;
      this.d = unknown;
      this.e = fluid;
   }

   public static fO a() {
      return new fO((boolean)((int)2132992033L ^ true), Map.of(), Map.of(), Map.of(), Map.of());
   }

   public Map<Item, Integer> b(int var1) {
      HashMap var2 = new HashMap<>(this.b.getOrDefault(var1, Map.of()));
      var2.keySet().removeAll(sC.x);
      return Map.copyOf(var2);
   }

   public Map<Item, Integer> c(int var1) {
      int var4 = (
            (Math.max(-1275500219, -382043625) - (1128693630)) / (5)
               ^ -1026904642
         )
         - -1954565291;
      switch (var4) {
         case -1548254746:
         default:
            Map var2 = this.e.get(var1);
            if (var2 != null) {
               var4 = -1662409964;
               var4 = iP.e(var4, -995010804);
            } else {
               var4 = ((1835564786) + 1392270998) * -2004835239 + 139311643;
            }

            while (true) {
               switch (var4) {
                  case -1924538783:
                  default:
                     if (var2.isEmpty()) {
                        var4 = 1835564786;
                        var4 = iP.g(var4, 1126821457);
                     } else {
                        var4 = 1286625796;
                        var4 = iP.f(var4, -1774664258);
                     }
                     break;
                  case -1924538782:
                     bR.g(Double.longBitsToDouble(Long.parseUnsignedLong("ahbdn674fsej6", 32) ^ -7539668776694957466L), 127);
                  case -1924538781:
                     return Map.of();
                  case -1924538780:
                     HashMap var3 = new HashMap(var2);
                     var3.keySet().removeAll(sC.x);
                     return Map.copyOf(var3);
               }
            }
         case -1548254745:
            throw null;
      }
   }

   public int d(int var1, Item var2) {
      int var4 = -1895913758;
      var4 = iP.d(var4, -39678022);
      Map var3;
      switch (var4) {
         case 1622469063:
            mu.h(
               Long.parseUnsignedLong("cecnob215og2k", 32) ^ -4092936052298465187L,
               Long.parseUnsignedLong("eqmrjnsg0pqlc", 32) ^ -1343352799126296252L,
               Long.parseUnsignedLong("8b7uuoa4h9s2s", 32) ^ 8818084618263269287L
            );
            kf.values();
         case 1622469062:
         default:
            var3 = this.e.get(var1);
            if (var3 != null) {
               var4 = -1615611931;
               var4 = iP.b(var4, 926562230);
            } else {
               var4 = -691017952;
               var4 = iP.a(var4, 849057258);
            }
      }

      while (true) {
         int var10000;
         switch (var4) {
            case -1400548939:
            default:
               if (var2 == null) {
                  var4 = 861922457 - (-2032495901);
               } else {
                  var4 = Math.max(
                        -279911872 / (10) + -1991216267,
                        -1500976784
                     )
                     + (100427848);
               }
               continue;
            case -1400548938:
               var10000 = 0;
               var4 = 1050029519 + 601938965 - -1086936668;
               break;
            case -1400548937:
               nu.g(
                  3,
                  -1,
                  1,
                  0,
                  1,
                  2,
                  -1
               );
               tm.a();
               return 1000;
            case -1400548936:
               var10000 = var3.getOrDefault(var2, 0);
               var4 = 1050029519;
               var4 = iP.c(var4, 1272399513);
         }

         switch (var4) {
            case -1556062145:
               return FreecamBridge.isRunning();
            case -1556062144:
            default:
               return var10000;
         }
      }
   }

   public Map<Item, Integer> e() {
      HashMap var1 = new HashMap();
      this.c.values().forEach(var1x -> var1x.forEach((var1xx, var2) -> var1.merge(var1xx, var2, Integer::sum)));
      return Map.copyOf(var1);
   }

   public boolean f() {
      return this.a;
   }

   public Map<Integer, Map<Item, Integer>> g() {
      return this.b;
   }

   public Map<Integer, Map<Item, Integer>> h() {
      return this.c;
   }

   public Map<Integer, BlockPos> i() {
      return this.d;
   }

   public Map<Integer, Map<Item, Integer>> j() {
      return this.e;
   }

}
