package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.utils.ReportOnce;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.Predicate;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.PistonHeadBlock;
import net.minecraft.block.ShapeContext;
import net.minecraft.block.ShulkerBoxBlock;
import net.minecraft.block.SlimeBlock;
import net.minecraft.block.entity.PistonBlockEntity;
import net.minecraft.block.enums.BedPart;
import net.minecraft.block.enums.DoubleBlockHalf;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.registry.tag.FluidTags;
import net.minecraft.state.property.Properties;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;

public final class R {
   public static final int a = 7;
   public static final int b = 768;
   private static final int c = 16384;
   private static final int d = 256;
   private static final int e = 256;
   private static final int f = 10;
   public static final int g = 1200;
   private static final int h = 4;
   public static final double i = 1.0E-5;
   public static final double j = 0.3;
   public static final double k = 1.8;
   public static final double l = 1.0;
   public static final double m = 1.25;
   public static final double n = 0.2;
   private static final double o = 0.16;
   private static final double p = 0.0144;
   private final Set<BlockPos> q = ConcurrentHashMap.newKeySet();
   private final Set<Long> r = ConcurrentHashMap.newKeySet();
   private final AtomicBoolean s = new AtomicBoolean();
   private final Map<BlockPos, ii> t = new HashMap<>();
   private final Map<dL, aO> u = new HashMap<>();
   private final Map<pu, Boolean> v = new HashMap<>();
   private final Map<BlockPos, kJ> w = new LinkedHashMap<>();
   private final Map<BlockPos, Long> x = new LinkedHashMap<>();
   private Predicate<BlockPos> y = var0 -> true;
   private ClientWorld z;
   private bJ A;
   private aO B;
   private BlockPos C;
   private dL D;
   private double E = Double.NaN;
   private double F = Double.NaN;
   private double G = Double.NaN;
   private double H = Double.NaN;
   private double I = 6.0;
   private boolean J = true;
   private boolean K;
   private boolean L;
   private long M;
   private long N = Long.MIN_VALUE;
   private final Set<dL> O = new HashSet<>();
   private aO P;
   public static final double Q = 0.1;
   public static final double R = 0.1;
   private String S = "";
   private String T = "";
public static boolean a(MinecraftClient var0) {
      if (var0 == null || var0.player == null) {
         return false;
      }

      if (var0.player.isOnGround()) {
         return true;
      }

      if (var0.world != null && !var0.player.hasVehicle() && !var0.player.isTouchingWater()) {
         double var1 = var0.player.getY();
         if (!b(var0.player.getVelocity().y, var1)) {
            return false;
         }

         int var3 = (int)Math.floor(var1 + 0.001) - 1;
         Box var4 = var0.player.getBoundingBox();

         for (int var5 = (int)Math.floor(var4.minX + 1.0E-4); var5 <= (int)Math.floor(var4.maxX - 1.0E-4); var5++) {
            for (int var6 = (int)Math.floor(var4.minZ + 1.0E-4); var6 <= (int)Math.floor(var4.maxZ - 1.0E-4); var6++) {
               if (var0.world.getBlockState(new BlockPos(var5, var3, var6)).getBlock() instanceof SlimeBlock) {
                  return true;
               }
            }
         }

         return false;
      } else {
         return false;
      }
   }

   public static boolean b(double var0, double var2) {
      Boolean var4 = ln.l(var0, var2);
      if (var4 != null) {
         return var4;
      } else if (Double.isFinite(var0) && Double.isFinite(var2)) {
         return Math.abs(var0) > 0.1 ? false : var2 - Math.floor(var2 + 0.001) <= 0.1;
      } else {
         return false;
      }
   }

   public static bJ c(MinecraftClient var0) {
      R var1 = new R();
      return var1.Q(var0) ? var1.A : null;
   }

   public boolean d(MinecraftClient var1, double var2, double var4, double var6) {
      return this.Q(var1) && !this.K && a(var1) ? this.A.u(var1.player.getX(), var1.player.getY(), var1.player.getZ(), var2, var4, var6, 0.0) != null : false;
   }

   public void e() {
      this.q.clear();
      this.r.clear();
      this.s.set(false);
      this.t.clear();
      this.u.clear();
      this.v.clear();
      this.w.clear();
      this.x.clear();
      this.z = null;
      this.A = null;
      this.B = null;
      this.C = null;
      this.D = null;
      this.E = this.F = this.G = this.H = Double.NaN;
      this.J = true;
      this.K = false;
      this.L = false;
      this.M = 0L;
      this.N = Long.MIN_VALUE;
      this.P = null;
      this.O.clear();
   }

   public void f(BlockPos var1) {
      if (var1 != null) {
         if (this.q.size() >= 16384) {
            this.s.set(true);
         } else {
            this.q.add(var1.toImmutable());
         }
      }
   }

   public void g(int var1, int var2) {
      if (this.r.size() >= 256) {
         this.s.set(true);
      } else {
         this.r.add(ac(var1, var2));
      }
   }

   public void h(Predicate<BlockPos> var1) {
      this.y = var1 == null ? var0 -> true : var1;
   }

   public void i(BlockPos var1, BlockState var2) {
      if (var1 != null && var2 != null) {
         this.j(var1, var2, var1);
         cs var3 = ab(var1, var2);
         if (var3 != null) {
            this.j(var3.a(), var3.b(), var1);
         }
      }
   }

   private void j(BlockPos var1, BlockState var2, BlockPos var3) {
      this.k(var1, var2, var3, this.z == null ? 0L : this.z.getTime());
   }

   public void k(BlockPos var1, BlockState var2, BlockPos var3, long var4) {
      if (this.w.size() >= 256 && !this.w.containsKey(var1)) {
         this.K = true;
         if (this.x.size() >= 256 && !this.x.containsKey(var3)) {
            this.L = true;
            this.M = var4;
         } else {
            this.x.put(var3.toImmutable(), var4);
         }

         this.B = null;
         this.J = true;
         this.f(var1);
      } else {
         this.w.put(var1.toImmutable(), new kJ(var2, var3.toImmutable(), var4));
         this.f(var1);
      }
   }

   public BlockPos l() {
      return this.C;
   }

   public void m() {
      this.C = null;
      this.D = null;
   }

   public void n() {
      if (this.D != null) {
         this.O.add(this.D);
      }

      this.m();
   }

   public void o() {
      this.m();
      this.P = null;
      this.O.clear();
   }

   public boolean p(MinecraftClient var1, BlockPos var2, BlockState var3) {
      if (this.Q(var1) && this.P != null) {
         List var4 = W(var1, var2, var3);
         if (var4 == null) {
            return false;
         } else if (var4.isEmpty()) {
            return true;
         } else {
            return this.P.a(var4) ? false : this.N(var1, var2, var3);
         }
      } else {
         return false;
      }
   }

   public boolean q(MinecraftClient var1) {
      return var1 != null
         && var1.world == this.z
         && var1.player != null
         && a(var1)
         && this.D != null
         && var1.player.getBlockX() == this.D.e()
         && var1.player.getBlockZ() == this.D.g()
         && ad(var1.player.getY(), this.D.f(), var1);
   }

   public boolean r(MinecraftClient var1) {
      if (!this.Q(var1) || this.K) {
         return false;
      }

      if (!a(var1)) {
         this.B = null;
         this.J = true;
         return false;
      }

      double var2 = var1.player.getX();
      double var4 = var1.player.getY();
      double var6 = var1.player.getZ();
      double var8 = Math.min(0.6, var1.player.getStepHeight());
      if (Double.compare(var2, this.E) != 0 || Double.compare(var4, this.F) != 0 || Double.compare(var6, this.G) != 0 || Double.compare(var8, this.H) != 0) {
         this.J = true;
      }

      if (!this.J) {
         return this.B != null;
      }

      this.J = false;
      this.E = var2;
      this.F = var4;
      this.G = var6;
      this.H = var8;
      this.B = null;
      this.B = this.A.e(var2, var4, var6, var8, this::P);
      return this.B != null;
   }

   public boolean s(MinecraftClient var1, BlockPos var2, BlockPos var3, BlockState var4) {
      return this.y(var1, var2, var3, var4, null);
   }

   public boolean t(MinecraftClient var1, BlockPos var2, BlockPos var3, BlockState var4, double var5) {
      return this.y(var1, var2, var3, var4, var5);
   }

   public boolean u(MinecraftClient var1, BlockPos var2, Vec3d var3, BlockPos var4, BlockState var5) {
      if (var2 == null || var3 == null || !Double.isFinite(var3.x) || !Double.isFinite(var3.y) || !Double.isFinite(var3.z) || !this.Q(var1) || this.K) {
         return false;
      }

      if (!lh.f(var1.world, var2)) {
         return false;
      }

      dL var6 = new dL((int)Math.floor(var3.x), var3.y, (int)Math.floor(var3.z));
      if (!af(var1.world, var6).equals(var2)) {
         return false;
      }

      if (Math.abs(var3.x - var6.a()) <= 1.0E-5 && Math.abs(var3.z - var6.b()) <= 1.0E-5) {
         return this.y(var1, var2, var4, var5, var3.y);
      }

      List var7 = W(var1, var4, var5);
      if (var7 == null) {
         return false;
      }

      pu var8 = new pu(var2.toImmutable(), var4 == null ? null : var4.toImmutable(), var5, var3.y, var3.x, var3.z);
      Boolean var9 = this.v.get(var8);
      if (var9 != null) {
         return var9;
      }

      boolean var10 = this.A.f(var3.x, var3.y, var3.z, var7, this.I);
      if (this.v.size() >= 1024) {
         this.v.clear();
      }

      this.v.put(var8, var10);
      return var10;
   }

   public bJ v(MinecraftClient var1, Predicate<BlockPos> var2) {
      return this.Q(var1) && !this.K ? this.A.a(var2) : null;
   }

   public boolean w(MinecraftClient var1, BlockPos var2) {
      return var2 != null && this.Q(var1) && !this.K && a(var1) && var1.world.isPosLoaded(var2) && !this.w.containsKey(var2)
         ? this.A.b(var2, var1.player.getX(), var1.player.getY(), var1.player.getZ(), this.I)
         : false;
   }

   public boolean x(MinecraftClient var1, double var2, double var4, double var6) {
      return this.Q(var1) && !this.K && a(var1)
         ? this.A.u(var1.player.getX(), var1.player.getY(), var1.player.getZ(), var2, var4, var6, Math.min(0.6, var1.player.getStepHeight())) != null
         : false;
   }

   private boolean y(MinecraftClient var1, BlockPos var2, BlockPos var3, BlockState var4, Double var5) {
      if (var2 == null || !this.Q(var1) || this.K) {
         return false;
      }

      if (!lh.f(var1.world, var2)) {
         return false;
      }

      List var6 = W(var1, var3, var4);
      if (var6 == null) {
         return false;
      }

      pu var7 = new pu(var2.toImmutable(), var3 == null ? null : var3.toImmutable(), var4, var5);
      Boolean var8 = this.v.get(var7);
      if (var8 != null) {
         return var8;
      }

      boolean var9 = false;

      for (dL var11 : this.A.l(var2.getX(), var2.getZ(), var2.getY() - 1.0, var2.getY() + 1.0)) {
         if ((var5 == null || ad(var11.f(), var5, var1)) && af(var1.world, var11).equals(var2)) {
            if (this.A.x(var11.a(), var11.f(), var11.b(), var6)) {
               var9 = true;
               break;
            }

            aO var12 = this.P(var11);
            if (var12 != null && (!var12.a(var6) || this.A.n(var11, var6, this.I) != null)) {
               var9 = true;
               break;
            }
         }
      }

      if (this.v.size() >= 1024) {
         this.v.clear();
      }

      this.v.put(var7, var9);
      return var9;
   }

   public boolean z(MinecraftClient var1, BlockPos var2, BlockPos var3, BlockState var4) {
      return this.B(var1, var2, var3, var4, var2 == null ? Double.NaN : var2.getY());
   }

   public boolean A(MinecraftClient var1, BlockPos var2, BlockPos var3, BlockState var4) {
      return this.C(var1, var2, var3, var4, var2 == null ? Double.NaN : var2.getY());
   }

   public boolean B(MinecraftClient var1, BlockPos var2, BlockPos var3, BlockState var4, double var5) {
      return this.K(var1, var2, var3, var4, var5, true);
   }

   public boolean C(MinecraftClient var1, BlockPos var2, BlockPos var3, BlockState var4, double var5) {
      return this.K(var1, var2, var3, var4, var5, false);
   }

   public boolean D(MinecraftClient var1, BlockPos var2, BlockPos var3, BlockState var4, double var5) {
      return this.K(var1, var2, var3, var4, var5, false);
   }

   public BlockPos E(MinecraftClient var1) {
      this.S = "";
      if (!this.Q(var1)) {
         return this.G("sync");
      }

      if (this.K) {
         return this.G("pending-overflow");
      }

      if (a(var1) && Double.isFinite(var1.player.getY())) {
         dL var2 = new dL(var1.player.getBlockX(), var1.player.getY(), var1.player.getBlockZ());
         if (this.A.y(var1.player.getX(), var2.f(), var1.player.getZ(), var2) != null) {
            return af(var1.world, var2);
         }

         dL var3 = null;
         double var4 = Double.MAX_VALUE;

         for (int var6 = -1; var6 <= 1; var6++) {
            for (int var7 = -1; var7 <= 1; var7++) {
               if (var6 != 0 || var7 != 0) {
                  dL var8 = new dL(var2.e() + var6, var2.f(), var2.g() + var7);
                  double var9 = var8.a() - var1.player.getX();
                  double var11 = var8.b() - var1.player.getZ();
                  double var13 = var9 * var9 + var11 * var11;
                  if (!(var13 >= var4) && this.A.y(var1.player.getX(), var2.f(), var1.player.getZ(), var8) != null) {
                     var3 = var8;
                     var4 = var13;
                  }
               }
            }
         }

         return var3 != null ? af(var1.world, var3) : this.G(this.H(var1) ? "pending-support" : "retreat");
      } else {
         return this.G("airborne");
      }
   }

   public String F() {
      return this.S;
   }

   private BlockPos G(String var1) {
      this.S = var1;
      return null;
   }

   private boolean H(MinecraftClient var1) {
      Box var2 = var1.player.getBoundingBox();
      int var3 = (int)Math.floor(var1.player.getY() + 0.001) - 1;

      for (int var4 = (int)Math.floor(var2.minX + 1.0E-4); var4 <= (int)Math.floor(var2.maxX - 1.0E-4); var4++) {
         for (int var5 = (int)Math.floor(var2.minZ + 1.0E-4); var5 <= (int)Math.floor(var2.maxZ - 1.0E-4); var5++) {
            if (this.w.containsKey(new BlockPos(var4, var3, var5))) {
               return true;
            }
         }
      }

      return false;
   }

   public BlockPos I(MinecraftClient var1) {
      if (this.Q(var1) && !this.K && a(var1)) {
         double var2 = var1.player.getX();
         double var4 = var1.player.getY();
         double var6 = var1.player.getZ();
         return this.A.u(var2, var4, var6, var2, var4, var6, 0.0) == null
            ? null
            : af(var1.world, new dL(var1.player.getBlockX(), var4, var1.player.getBlockZ()));
      } else {
         return null;
      }
   }

   public Vec3d J(MinecraftClient var1, BlockPos var2, double var3, double var5) {
      if (var2 != null && Double.isFinite(var3) && Double.isFinite(var5) && !(var3 > var5) && this.Q(var1) && !this.K) {
         for (dL var8 : this.A.l(var2.getX(), var2.getZ(), var3, var5)) {
            if (af(var1.world, var8).equals(var2)) {
               return new Vec3d(var8.a(), var8.f(), var8.b());
            }
         }

         return null;
      } else {
         return null;
      }
   }

   private boolean K(MinecraftClient var1, BlockPos var2, BlockPos var3, BlockState var4, double var5, boolean var7) {
      this.T = "";
      if (this.Q(var1) && !this.K && var2 != null && var3 != null) {
         int var8 = Math.abs(var2.getX() - var3.getX()) + Math.abs(var2.getZ() - var3.getZ());
         boolean var9 = var3.getY() == var2.getY() && var8 == 1;
         if (var9 || var3.getY() == var2.getY() + 1 && var8 <= 1) {
            if (!Double.isFinite(var5)) {
               return this.M("feet-y");
            }

            dL var10 = new dL(var2.getX(), var5, var2.getZ());
            if (!af(var1.world, var10).equals(var2)) {
               return this.M("source-goal " + af(var1.world, var10).toShortString());
            }

            if (!var7 || a(var1) && !(Math.abs(var1.player.getY() - var5) > 0.08)) {
               BlockPos var11 = var3.down();
               if (!var1.world.isPosLoaded(var11)) {
                  return this.M("unloaded");
               }

               BlockState var12 = var1.world.getBlockState(var11);
               if (var12.isReplaceable() && var12.getFluidState().isEmpty()) {
                  dL var13 = new dL(var3.getX(), var3.getY(), var3.getZ());
                  if (this.A.y(var7 ? var1.player.getX() : var10.a(), var7 ? var1.player.getY() : var10.f(), var7 ? var1.player.getZ() : var10.b(), var10)
                     == null) {
                     return this.M("retreat");
                  }

                  List var14 = W(var1, var11, var4);
                  return this.A.k(var10, var13, var14, this.I) ? true : this.M("destination " + this.A.g);
               } else {
                  return this.M("support-occupied");
               }
            } else {
               return this.M(String.format(Locale.ROOT, "not-settled y=%.3f", var1.player.getY()));
            }
         } else {
            return this.M("shape");
         }
      } else {
         return this.M("sync");
      }
   }

   public String L() {
      return this.T;
   }

   private boolean M(String var1) {
      this.T = var1;
      return false;
   }

   public boolean N(MinecraftClient var1, BlockPos var2, BlockState var3) {
      if (!this.Q(var1)) {
         return false;
      }

      List var4 = W(var1, var2, var3);
      if (var4 == null) {
         return false;
      }

      if (var4.isEmpty()) {
         return true;
      }

      if (this.K) {
         return false;
      }

      if (this.r(var1)) {
         aO var5 = this.A.g(this.B, var1.player.getX(), var1.player.getY(), var1.player.getZ(), Math.min(0.6, var1.player.getStepHeight()), var4, this.I);
         if (var5 == null) {
            return false;
         }

         this.B = var5;
         return true;
      } else {
         return a(var1) && this.A.x(var1.player.getX(), var1.player.getY(), var1.player.getZ(), var4);
      }
   }

   public void O(MinecraftClient var1, BlockPos var2, BlockState var3) {
      if (this.C == null && this.r(var1)) {
         List var4 = W(var1, var2, var3);
         if (var4 != null && !var4.isEmpty() && this.B.a(var4)) {
            aO var5 = this.B;
            int var6 = 0;

            while (true) {
               dL var7 = var5.e().getLast();
               boolean var8 = ai(ag(var7.a(), var7.f(), var7.b()), var4) || !lh.f(var1.world, af(var1.world, var7));
               if (!var8 && !this.O.contains(var7)) {
                  this.D = var7;
                  this.C = af(var1.world, var7);
                  this.P = var5;
                  return;
               }

               this.O.add(var7);
               if (var6 + 1 >= 4) {
                  return;
               }

               var5 = this.A
                  .e(
                     var1.player.getX(),
                     var1.player.getY(),
                     var1.player.getZ(),
                     Math.min(0.6, var1.player.getStepHeight()),
                     var1x -> this.A.o(var1x, List.of(), this.I, this.O)
                  );
               if (var5 == null) {
                  return;
               }

               var6++;
            }
         }
      }
   }

   private aO P(dL var1) {
      if (this.u.containsKey(var1)) {
         return this.u.get(var1);
      }

      aO var2 = this.A.n(var1, List.of(), this.I);
      if (this.u.size() >= 256) {
         this.u.clear();
      }

      this.u.put(var1, var2);
      return var2;
   }

   private boolean Q(MinecraftClient var1) {
      if (var1 != null && var1.world != null && var1.player != null) {
         if (this.z != var1.world) {
            this.e();
            this.z = var1.world;
            this.A = new bJ(var2x -> this.T(var1, var2x));
         }

         long var2 = cd.a(var1.world);
         if (var2 != this.N) {
            this.N = var2;
            this.O.clear();
            this.t.clear();
            this.u.clear();
            this.v.clear();
            this.A.c();
            this.J = true;
         }

         if (this.A.d(Math.min(0.6, var1.player.getStepHeight()))) {
            this.u.clear();
            this.v.clear();
            this.J = true;
         }

         double var4 = Math.max(6.0, var1.player.getBlockInteractionRange() + 1.0);
         if (Double.compare(var4, this.I) != 0) {
            this.I = var4;
            this.u.clear();
            this.v.clear();
            this.J = true;
         }

         this.R(var1.world.getTime());
         if (this.s.getAndSet(false) || this.t.size() > 16384) {
            this.P = null;
            this.t.clear();
            this.u.clear();
            this.v.clear();
            this.A.c();
            this.J = true;
         }

         boolean var6 = false;

         for (Long var8 : this.r) {
            if (this.r.remove(var8)) {
               int var9 = (int)(var8 >> 32);
               int var10 = (int)var8.longValue();
               if (this.t
                  .keySet()
                  .removeIf(
                     var2x -> var2x.getX() >> 4 >= var9 - 1
                        && var2x.getX() >> 4 <= var9 + 1
                        && var2x.getZ() >> 4 >= var10 - 1
                        && var2x.getZ() >> 4 <= var10 + 1
                  )) {
                  var6 = true;
               }

               if (this.B != null && this.B.c(var9, var10)) {
                  this.J = true;
               }

               if (this.P != null && this.P.c(var9, var10)) {
                  this.P = null;
               }
            }
         }

         for (BlockPos var14 : this.q) {
            if (this.q.remove(var14)) {
               for (int var15 = -1; var15 <= 1; var15++) {
                  for (int var16 = -1; var16 <= 1; var16++) {
                     for (int var11 = -1; var11 <= 1; var11++) {
                        BlockPos var12 = var14.add(var15, var16, var11);
                        if (this.t.containsKey(var12)) {
                           this.t.remove(var12);
                           var6 = true;
                        }
                     }
                  }
               }

               if (this.B != null && this.B.b(var14)) {
                  this.J = true;
               }

               if (this.P != null && this.P.d(var14)) {
                  this.P = null;
               }
            }
         }

         if (var6) {
            this.u.clear();
            this.v.clear();
            this.A.c();
            if (this.B == null) {
               this.J = true;
            }
         }

         return true;
      } else {
         this.e();
         return false;
      }
   }

   public void R(long var1) {
      ArrayList var3 = new ArrayList();

      for (Entry var5 : this.w.entrySet()) {
         kJ var6 = (kJ)var5.getValue();
         if (var1 - var6.c() >= 10L && !this.y.test(var6.b())) {
            var3.add((BlockPos)var5.getKey());
         }
      }

      for (BlockPos var8 : var3) {
         this.w.remove(var8);
         this.f(var8);
      }

      this.x.entrySet().removeIf(var3x -> var1 - var3x.getValue() >= 10L && !this.y.test(var3x.getKey()));
      if (this.L && this.x.isEmpty() && this.w.size() < 256 && (var1 - this.M >= 1200L || var1 < this.M)) {
         this.L = false;
      }

      if (this.K && !this.L && this.x.isEmpty() && this.w.size() < 256) {
         this.K = false;
         this.s.set(true);
      }
   }

   public boolean S() {
      return this.K;
   }

   private ii T(MinecraftClient var1, BlockPos var2) {
      if (this.t.containsKey(var2)) {
         return this.t.get(var2);
      }

      ii var3 = null;
      if (var2.getY() < var1.world.getBottomY() || var2.getY() >= var1.world.getBottomY() + var1.world.getHeight()) {
         var3 = new ii(List.of(), List.of());
      } else if (var1.world.isPosLoaded(var2)) {
         BlockState var4 = var1.world.getBlockState(var2);
         List var5 = U(var1, var2, var4);
         if (var5 != null) {
            ArrayList var6 = new ArrayList(var5);
            List var7 = var5;
            Box var8 = Y(var1, var2, var4);
            if (var8 != null) {
               var6.add(var8);
               var7 = List.of();
            }

            if (!var4.getFluidState().isEmpty() || V(var4)) {
               boolean var9 = var5.isEmpty()
                  && !V(var4)
                  && var4.getFluidState().isIn(FluidTags.WATER)
                  && var1.world.getBlockState(var2.up()).getFluidState().isEmpty();
               if (!var9) {
                  var6.add(new Box(var2));
               }

               if (V(var4) || var5.isEmpty()) {
                  var7 = List.of();
               }
            }

            if (cd.b(var1.world, var2, var4)) {
               var7 = List.of();
            }

            kJ var11 = this.w.get(var2);
            if (var11 != null) {
               var7 = List.of();
            }

            List var10 = var11 == null ? List.of() : X(var1, var2, var11.a());
            if (var10 != null) {
               var6.addAll(var10);
               var3 = new ii(var7, List.copyOf(var6));
            }
         }
      }

      this.t.put(var2.toImmutable(), var3);
      return var3;
   }

   private static List<Box> U(MinecraftClient var0, BlockPos var1, BlockState var2) {
      if (var2 != null && var1 != null) {
         try {
            ArrayList var3 = new ArrayList();

            for (Box var5 : var2.getCollisionShape(var0.world, var1, ShapeContext.of(var0.player)).getBoundingBoxes()) {
               var3.add(var5.offset(var1.getX(), var1.getY(), var1.getZ()));
            }

            return List.copyOf(var3);
         } catch (RuntimeException var6) {
            ReportOnce.report("AutoBuild collision shape", var6);
            return null;
         }
      } else {
         return List.of();
      }
   }

   private static boolean V(BlockState var0) {
      return var0.isOf(Blocks.FIRE)
         || var0.isOf(Blocks.SOUL_FIRE)
         || var0.isOf(Blocks.COBWEB)
         || var0.isOf(Blocks.CACTUS)
         || var0.isOf(Blocks.SWEET_BERRY_BUSH)
         || var0.isOf(Blocks.WITHER_ROSE)
         || var0.isOf(Blocks.POWDER_SNOW)
         || var0.isOf(Blocks.MAGMA_BLOCK)
         || var0.isOf(Blocks.POINTED_DRIPSTONE)
         || var0.isOf(Blocks.NETHER_PORTAL)
         || var0.isOf(Blocks.END_PORTAL)
         || var0.isOf(Blocks.END_GATEWAY)
         || (var0.isOf(Blocks.CAMPFIRE) || var0.isOf(Blocks.SOUL_CAMPFIRE)) && (Boolean)var0.get(Properties.LIT);
   }

   private static List<Box> W(MinecraftClient var0, BlockPos var1, BlockState var2) {
      List var3 = X(var0, var1, var2);
      if (var3 != null && var2 != null && var1 != null) {
         cs var4 = ab(var1, var2);
         if (var4 == null) {
            return var3;
         }

         List var5 = X(var0, var4.a(), var4.b());
         if (var5 == null) {
            return null;
         }

         ArrayList var6 = new ArrayList(var3);
         var6.addAll(var5);
         return List.copyOf(var6);
      } else {
         return var3;
      }
   }

   private static List<Box> X(MinecraftClient var0, BlockPos var1, BlockState var2) {
      List var3 = U(var0, var1, var2);
      if (var3 != null && var2 != null && var1 != null) {
         Box var4 = Y(var0, var1, var2);
         boolean var5 = V(var2) || !var2.getFluidState().isEmpty();
         if (!var5 && var4 == null) {
            return var3;
         }

         ArrayList var6 = new ArrayList(var3);
         if (var5) {
            var6.add(new Box(var1));
         }

         if (var4 != null) {
            var6.add(var4);
         }

         return List.copyOf(var6);
      } else {
         return var3;
      }
   }

   private static Box Y(MinecraftClient var0, BlockPos var1, BlockState var2) {
      Box var3 = new Box(var1);
      if (var2.getBlock() instanceof ShulkerBoxBlock) {
         Direction var11 = (Direction)var2.get(Properties.FACING);
         return ah(var3, var3.offset(var11.getOffsetX() * 0.5, var11.getOffsetY() * 0.5, var11.getOffsetZ() * 0.5));
      }

      if (!var2.isOf(Blocks.MOVING_PISTON)) {
         return null;
      }

      if (var0.world.getBlockEntity(var1) instanceof PistonBlockEntity var4) {
         BlockState var12 = var4.isSource()
            ? (BlockState)((BlockState)Blocks.PISTON_HEAD.getDefaultState().with(PistonHeadBlock.FACING, var4.getFacing())).with(PistonHeadBlock.SHORT, false)
            : var4.getPushedBlock();
         List var6 = U(var0, var1, var12);
         if (var6 != null && !var6.isEmpty()) {
            Box var7 = Z(var6, var4.getFacing(), var4.isExtending());
            if (var4.isSource() && !var4.isExtending()) {
               List var8 = U(var0, var1, var4.getPushedBlock());
               if (var8 == null) {
                  return aa(var1, var4.getFacing());
               }

               for (Box var10 : var8) {
                  var7 = ah(var7, var10);
               }
            }

            return var7;
         }
      }

      return aa(var1, (Direction)var2.get(Properties.FACING));
   }

   public static Box Z(List<Box> var0, Direction var1, boolean var2) {
      if (ln.a() && var0 != null && var1 != null) {
         double[] var3 = aj(var0);
         if (var3 != null) {
            double[] var4 = ln.j(var3, var1.getOffsetX(), var1.getOffsetY(), var1.getOffsetZ(), var2);
            if (var4 != null) {
               return var4.length == 0 ? null : new Box(var4[0], var4[1], var4[2], var4[3], var4[4], var4[5]);
            }
         }
      }

      Box var9 = null;
      double var10 = var2 ? -1.0 : 1.0;

      for (Box var7 : var0) {
         Box var8 = ah(var7, var7.offset(var1.getOffsetX() * var10, var1.getOffsetY() * var10, var1.getOffsetZ() * var10));
         var9 = var9 == null ? var8 : ah(var9, var8);
      }

      return var9;
   }

   private static Box aa(BlockPos var0, Direction var1) {
      Box var2 = new Box(var0.getX(), var0.getY(), var0.getZ(), var0.getX() + 1, var0.getY() + 1.5, var0.getZ() + 1);
      return ah(Z(List.of(var2), var1, true), Z(List.of(var2), var1, false));
   }

   private static cs ab(BlockPos var0, BlockState var1) {
      if (var1.contains(Properties.DOUBLE_BLOCK_HALF)) {
         boolean var3 = var1.get(Properties.DOUBLE_BLOCK_HALF) == DoubleBlockHalf.LOWER;
         return new cs(
            var3 ? var0.up() : var0.down(), (BlockState)var1.with(Properties.DOUBLE_BLOCK_HALF, var3 ? DoubleBlockHalf.UPPER : DoubleBlockHalf.LOWER)
         );
      } else if (var1.contains(Properties.BED_PART) && var1.contains(Properties.HORIZONTAL_FACING)) {
         boolean var2 = var1.get(Properties.BED_PART) == BedPart.FOOT;
         return new cs(
            var0.offset(var2 ? (Direction)var1.get(Properties.HORIZONTAL_FACING) : ((Direction)var1.get(Properties.HORIZONTAL_FACING)).getOpposite()),
            (BlockState)var1.with(Properties.BED_PART, var2 ? BedPart.HEAD : BedPart.FOOT)
         );
      } else {
         return null;
      }
   }

   private static long ac(int var0, int var1) {
      return (long)var0 << 32 | var1 & 4294967295L;
   }

   public static boolean ad(double var0, double var2, MinecraftClient var4) {
      double var5 = var4 != null && var4.player != null ? Math.min(0.6, var4.player.getStepHeight()) : 0.6;
      Boolean var7 = ln.m(var0, var2, var5);
      if (var7 != null) {
         return var7;
      }

      double var8 = var0 - var2;
      return Math.abs(var8) <= 0.08 ? true : var8 > 0.08 && var8 <= var5;
   }

   public static boolean ae(double var0, double var2) {
      return ad(var0, var2, null);
   }

   public static BlockPos af(ClientWorld var0, dL var1) {
      BlockPos var2 = var1.d();
      double var3 = var1.f() - var2.getY();
      if (var3 > 0.02
         && var3 <= 0.52
         && var0 != null
         && var0.isPosLoaded(var2.down())
         && hU.p(var0.getBlockState(var2.down()))
         && var0.getBlockState(var2).getCollisionShape(var0, var2).isEmpty()) {
         return var2;
      } else {
         return var3 > 0.02 ? var2.up() : var2;
      }
   }

   public static Box ag(double var0, double var2, double var4) {
      return new Box(var0 - 0.3, var2 + 1.0E-5, var4 - 0.3, var0 + 0.3, var2 + 1.8 - 1.0E-5, var4 + 0.3);
   }

   public static Box ah(Box var0, Box var1) {
      return new Box(
         Math.min(var0.minX, var1.minX),
         Math.min(var0.minY, var1.minY),
         Math.min(var0.minZ, var1.minZ),
         Math.max(var0.maxX, var1.maxX),
         Math.max(var0.maxY, var1.maxY),
         Math.max(var0.maxZ, var1.maxZ)
      );
   }

   public static boolean ai(Box var0, List<Box> var1) {
      for (Box var3 : var1) {
         if (var0.intersects(var3)) {
            return true;
         }
      }

      return false;
   }

   public static double[] aj(List<Box> var0) {
      if (var0 == null) {
         return null;
      }

      int var1 = var0.size();
      double[] var2 = new double[var1 * 6];
      int var3 = 0;

      for (int var4 = 0; var4 < var1; var4++) {
         Box var5 = (Box)var0.get(var4);
         if (var5 == null) {
            return null;
         }

         var2[var3++] = var5.minX;
         var2[var3++] = var5.minY;
         var2[var3++] = var5.minZ;
         var2[var3++] = var5.maxX;
         var2[var3++] = var5.maxY;
         var2[var3++] = var5.maxZ;
      }

      return var2;
   }

}
