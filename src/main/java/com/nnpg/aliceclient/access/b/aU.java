package com.nnpg.aliceclient.access.b;

import java.util.List;
import net.minecraft.block.BlockState;

public record aU(List<Object> keys, List<Object> scope, List<ax<BlockState>> regions, List<rT> cellBounds) {
   private final List<Object> a;
   private final List<Object> b;
   private final List<ax<BlockState>> c;
   private final List<rT> d;
public aU(List<Object> keys, List<Object> scope, List<ax<BlockState>> regions, List<rT> cellBounds) {
      this.a = keys;
      this.b = scope;
      this.c = regions;
      this.d = cellBounds;
   }

   public boolean a(aU var1) {
      int var2 = -276760004;
      var2 = nr.c(var2, -2038475738);

      int var10000;
      label29:
      while (true) {
         switch (var2) {
            case 1742654142:
               if (this.b.equals(var1.b)) {
                  var2 = (1862669892 - (1815317700) - 1198566883 ^ 2092921936)
                     - -1144675341
                     + 1539686117;
               } else {
                  var2 = -136458387;
                  var2 = nr.b(var2, 471038969);
               }
               break;
            case 1742654143:
               var10000 = 1;
               var2 = (-447088959 + -1584956973) / 9 - 2081247763;
               break label29;
            case 1742654144:
               var10000 = 0;
               var2 = (-447088959 + -1584956973) / (9) - (2081247763);
               break label29;
            case 1742654146:
               bR.r(
                  Double.longBitsToDouble(Long.parseUnsignedLong("dopm6dihmu4ta", 32) ^ -7187808310359288918L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("c96f2cq26mnrm", 32) ^ -8880849535238447242L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("6pbg59a6c7k4k", 32) ^ 7831202619791233172L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("2r6o3400ch3ea", 32) ^ 7897909807511277002L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("etidq36cnamob", 32) ^ -5851941621679695093L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("f2ol0c323g0ac", 32) ^ 3566464292393320780L)
               );
            case 1742654145:
            default:
               if (this.a.equals(var1.a)) {
                  var2 = (1058065148) / 15 + (-1852326986) ^ -233650372;
               } else {
                  var2 = -136458387;
                  var2 = nr.a(var2, 1943288286);
               }
         }
      }

      while (true) {
         switch (var2) {
            case 1987936652:
            default:
               return (boolean)var10000;
            case 1987936653:
               ua.s(Long.parseUnsignedLong("dqfhoe0reldla", 32) ^ -2504502288162572632L, Long.parseUnsignedLong("e6anht7nsi0vp", 32) ^ -2077582291025460232L);
               jV.d(
                  Double.longBitsToDouble(Long.parseUnsignedLong("1of39df9o2g8r", 32) ^ 6636169962761306395L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("e77ljvd2vube", 32) ^ 512554524522576238L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("1ajj8482mmp43", 32) ^ 6146965036736406659L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("a1gigek8seov2", 32) ^ 2247947627750974434L),
                  (boolean)(1)
               );
               var2 = (Math.max(1302783078, 837971271) ^ 948557461) * (953321275)
                  + (1122396860);
         }
      }
   }

   public List<Object> b() {
      return this.a;
   }

   public List<Object> c() {
      return this.b;
   }

   public List<ax<BlockState>> d() {
      return this.c;
   }

   public List<rT> e() {
      return this.d;
   }

}
