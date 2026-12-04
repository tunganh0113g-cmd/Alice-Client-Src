package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.AliceClient;
import com.nnpg.aliceclient.bridge.VelocityPlusPlusBridge;
import com.nnpg.aliceclient.core.event.IListener;
import com.nnpg.aliceclient.core.event.events.GameLeftEvent;
import com.nnpg.aliceclient.core.event.events.PacketEvent;
import com.nnpg.aliceclient.core.event.events.SendMovementPacketsEvent;
import com.nnpg.aliceclient.core.event.events.TickEvent;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.function.Consumer;
import net.minecraft.block.BlockState;
import net.minecraft.network.ClientConnection;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.c2s.common.CommonPongC2SPacket;
import net.minecraft.network.packet.c2s.play.ClientTickEndC2SPacket;
import net.minecraft.network.packet.c2s.play.HandSwingC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerActionC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerInputC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerInteractBlockC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerInteractEntityC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket;
import net.minecraft.network.packet.c2s.play.UpdateSelectedSlotC2SPacket;
import net.minecraft.network.packet.s2c.common.DisconnectS2CPacket;
import net.minecraft.network.packet.s2c.play.BlockUpdateS2CPacket;
import net.minecraft.network.packet.s2c.play.ChunkDeltaUpdateS2CPacket;
import net.minecraft.network.packet.s2c.play.PlayerActionResponseS2CPacket;
import net.minecraft.network.packet.s2c.play.PlayerPositionLookS2CPacket;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;

public final class gg {
   private final pe a;
   private final ClientConnection b;
   private final Object c;
   private final Object d;
   private final Path e;
   private final List<IListener> f;
   private final Map<Packet<?>, Integer> g;
   private final Map<Packet<?>, PacketEvent.Send> h;
   private final Map<BlockPos, Integer> i;
   private volatile boolean j;
   private volatile int k;
   private int l;
   private int m;
   private int n;
   private int o;
   private boolean p;
   private final Set<String> q;
   private ScheduledFuture<?> r;
   private ScheduledFuture<?> s;
private gg(cG var1, int var2) {
      this.t = var1;
      this.a = new pe(6000, 786432, System::nanoTime);
      this.b = cG.a.getNetworkHandler().getConnection();
      this.c = cG.a.world;
      this.d = cG.a.player;
      this.f = new ArrayList<>();
      this.g = new IdentityHashMap<>();
      this.h = new IdentityHashMap<>();
      this.i = new LinkedHashMap<>();
      this.q = new HashSet<>();
      this.e = cG.a.runDirectory.toPath().resolve("logs/alice-placement/" + var1.f + "-" + var2 % (3) + ".log");
   }

   private void a() {
      this.b(TickEvent.Pre.class, Integer.MAX_VALUE, var1 -> this.c());
      this.b(TickEvent.Post.class, -2147483648, var1 -> this.k("TICK_POST", ""));
      this.b(SendMovementPacketsEvent.Pre.class, Integer.MAX_VALUE, var1 -> this.k("MOVEMENT_PRE", ""));
      this.b(SendMovementPacketsEvent.Post.class, -2147483648, var1 -> this.k("MOVEMENT_POST", "not-proof-of-send"));
      this.b(PacketEvent.Send.class, Integer.MAX_VALUE, var1 -> {
         if (var1.connection == this.b) {
            this.f(var1);
         }
      });
      this.b(PacketEvent.Send.class, -2147483648, var1 -> {
         if (var1.connection == this.b) {
            this.e("SEND_LATE", var1.packet, "cancelled=" + var1.isCancelled());
         }
      });
      this.b(PacketEvent.Sent.class, -2147483648, var1 -> {
         if (var1.connection == this.b) {
            this.e("SENT_TAIL", var1.packet, "");
         }
      });
      this.b(PacketEvent.Receive.class, Integer.MAX_VALUE, var1 -> {
         if (var1.connection == this.b) {
            this.i(var1.packet);
         }
      });
      this.b(GameLeftEvent.class, Integer.MAX_VALUE, var1 -> this.n("game-left"));
      this.r = cG.e.schedule(() -> this.n("15s-limit"), Long.parseUnsignedLong("eras5ub6tdqvq", 32) ^ -1320814787821114379L, TimeUnit.SECONDS);
   }

   private <Event> void b(final Class<Event> var1, final int var2, final Consumer<Event> var3) {
      IListener var4 = new IListener() {
@Override
         public void call(Object var1x) {
            int var3x = Math.max(
                  Math.max(-1262621790, -247374448) + (1358553673), -1134453777
               )
               ^ 1217977450;

            while (true) {
               switch (var3x) {
                  case 178512819:
                  default:
                     if (gg.this.j) {
                        var3x = ((588979985) + (1436520817)) * (1861888679)
                           - (1692509336)
                           - (774697090);
                     } else {
                        var3x = -1620602568;
                        var3x = com.nnpg.aliceclient.access.b.d.a(var3x, 631994551);
                     }
                     break;
                  case 178512820:
                     return;
                  case 178512821:
                     throw null;
                  case 178512822:
                     try {
                        var3.accept(var1.cast(var1x));
                     } catch (RuntimeException | LinkageError var4x) {
                        var3x = Math.max(
                              Math.max(-860359532 ^ 133479690, -1893689695),
                              922316633
                           )
                           + (1659955253);
                        switch (var3x) {
                           case -1712695411:
                              ny.w(
                                 (boolean)((int)-339117867L ^ true),
                                 (boolean)(1),
                                 (boolean)((int)-945457665L ^ true),
                                 (boolean)(1),
                                 (boolean)((int)-1489839331L ^ true),
                                 Float.intBitsToFloat(1065353216)
                              );
                              return;
                           case -1712695410:
                           default:
                              gg.this.k("OBSERVER_ERROR", var4x.getClass().getSimpleName());
                              var3x = -956721104;
                              var3x = com.nnpg.aliceclient.access.b.d.c(var3x, -284155002);
                              continue;
                        }
                     }

                     var3x = -2140894924;
                     var3x = com.nnpg.aliceclient.access.b.d.b(var3x, -1015712134);
                     break;
                  case 178512823:
                     var3x = Math.max(
                              Math.max(-956721104, 1993392633) * -1973626245,
                              1124315632
                           )
                           / 15
                        + (103558449);
                     break;
                  case 178512824:
                     return;
               }
            }
         }

         @Override
         public Class<?> getTarget() {
            return var1;
         }

         @Override
         public int getPriority() {
            return var2;
         }

};
      this.f.add(var4);
      AliceClient.EVENT_BUS.subscribe(var4);
   }

   private void c() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.IndexOutOfBoundsException: Index -1 out of bounds for length 0
      //   at java.base/jdk.internal.util.Preconditions.outOfBounds(Preconditions.java:100)
      //   at java.base/jdk.internal.util.Preconditions.outOfBoundsCheckIndex(Preconditions.java:106)
      //   at java.base/jdk.internal.util.Preconditions.checkIndex(Preconditions.java:302)
      //   at java.base/java.util.Objects.checkIndex(Objects.java:385)
      //   at java.base/java.util.ArrayList.remove(ArrayList.java:551)
      //   at org.jetbrains.java.decompiler.util.collections.ListStack.pop(ListStack.java:31)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.processBlock(ExprProcessor.java:576)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.processStatement(ExprProcessor.java:141)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:227)
      //
      // Bytecode:
      // 000: ldc_w 1903318557
      // 003: i2l
      // 004: ldc_w 1198437776
      // 007: i2l
      // 008: lxor
      // 009: l2i
      // 00a: istore 7
      // 00c: iload 7
      // 00e: ldc_w -217236359
      // 011: i2l
      // 012: ldc_w 1331605400
      // 015: i2l
      // 016: lxor
      // 017: l2i
      // 018: invokestatic com/nnpg/aliceclient/access/b/bj.ap (II)I
      // 01b: istore 7
      // 01d: goto 22a
      // 020: aload 0
      // 021: getstatic com/nnpg/aliceclient/access/b/gg.u [Ljava/lang/String;
      // 024: bipush 16
      // 026: aaload
      // 027: invokevirtual com/nnpg/aliceclient/access/b/gg.g (Ljava/lang/String;)V
      // 02a: aload 0
      // 02b: getfield com/nnpg/aliceclient/access/b/gg.c Ljava/lang/Object;
      // 02e: getstatic com/nnpg/aliceclient/access/b/cG.a Lnet/minecraft/client/MinecraftClient;
      // 031: getfield net/minecraft/client/MinecraftClient.world Lnet/minecraft/client/world/ClientWorld;
      // 034: if_acmpne 52d
      // 037: goto 54d
      // 03a: aload 0
      // 03b: getfield com/nnpg/aliceclient/access/b/gg.d Ljava/lang/Object;
      // 03e: getstatic com/nnpg/aliceclient/access/b/cG.a Lnet/minecraft/client/MinecraftClient;
      // 041: getfield net/minecraft/client/MinecraftClient.player Lnet/minecraft/client/network/ClientPlayerEntity;
      // 044: if_acmpne 56b
      // 047: goto 58b
      // 04a: getstatic com/nnpg/aliceclient/access/b/cG.a Lnet/minecraft/client/MinecraftClient;
      // 04d: invokevirtual net/minecraft/client/MinecraftClient.getNetworkHandler ()Lnet/minecraft/client/network/ClientPlayNetworkHandler;
      // 050: ifnull 5b5
      // 053: goto 5f0
      // 056: getstatic com/nnpg/aliceclient/access/b/cG.a Lnet/minecraft/client/MinecraftClient;
      // 059: invokevirtual net/minecraft/client/MinecraftClient.getNetworkHandler ()Lnet/minecraft/client/network/ClientPlayNetworkHandler;
      // 05c: invokevirtual net/minecraft/client/network/ClientPlayNetworkHandler.getConnection ()Lnet/minecraft/network/ClientConnection;
      // 05f: aload 0
      // 060: getfield com/nnpg/aliceclient/access/b/gg.b Lnet/minecraft/network/ClientConnection;
      // 063: if_acmpeq 630
      // 066: goto 65e
      // 069: aload 0
      // 06a: getstatic com/nnpg/aliceclient/access/b/gg.u [Ljava/lang/String;
      // 06d: bipush 25
      // 06f: aaload
      // 070: invokevirtual com/nnpg/aliceclient/access/b/gg.n (Ljava/lang/String;)V
      // 073: return
      // 074: aload 0
      // 075: dup
      // 076: getfield com/nnpg/aliceclient/access/b/gg.k I
      // 079: ldc2_w -886638340
      // 07c: l2i
      // 07d: ldc_w -886638339
      // 080: ixor
      // 081: iadd
      // 082: putfield com/nnpg/aliceclient/access/b/gg.k I
      // 085: aload 0
      // 086: getstatic com/nnpg/aliceclient/access/b/gg.u [Ljava/lang/String;
      // 089: bipush 17
      // 08b: aaload
      // 08c: new java/lang/StringBuilder
      // 08f: dup
      // 090: invokespecial java/lang/StringBuilder.<init> ()V
      // 093: getstatic com/nnpg/aliceclient/access/b/gg.u [Ljava/lang/String;
      // 096: bipush 14
      // 098: aaload
      // 099: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 09c: aload 0
      // 09d: getfield com/nnpg/aliceclient/access/b/gg.c Ljava/lang/Object;
      // 0a0: invokestatic java/lang/System.identityHashCode (Ljava/lang/Object;)I
      // 0a3: invokevirtual java/lang/StringBuilder.append (I)Ljava/lang/StringBuilder;
      // 0a6: getstatic com/nnpg/aliceclient/access/b/gg.u [Ljava/lang/String;
      // 0a9: bipush 20
      // 0ab: aaload
      // 0ac: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 0af: aload 0
      // 0b0: getfield com/nnpg/aliceclient/access/b/gg.d Ljava/lang/Object;
      // 0b3: invokestatic java/lang/System.identityHashCode (Ljava/lang/Object;)I
      // 0b6: invokevirtual java/lang/StringBuilder.append (I)Ljava/lang/StringBuilder;
      // 0b9: getstatic com/nnpg/aliceclient/access/b/gg.u [Ljava/lang/String;
      // 0bc: bipush 27
      // 0be: aaload
      // 0bf: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 0c2: getstatic com/nnpg/aliceclient/access/b/cG.a Lnet/minecraft/client/MinecraftClient;
      // 0c5: getfield net/minecraft/client/MinecraftClient.player Lnet/minecraft/client/network/ClientPlayerEntity;
      // 0c8: invokevirtual net/minecraft/client/network/ClientPlayerEntity.getEntityPos ()Lnet/minecraft/util/math/Vec3d;
      // 0cb: invokevirtual java/lang/StringBuilder.append (Ljava/lang/Object;)Ljava/lang/StringBuilder;
      // 0ce: getstatic com/nnpg/aliceclient/access/b/gg.u [Ljava/lang/String;
      // 0d1: bipush 31
      // 0d3: aaload
      // 0d4: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 0d7: getstatic com/nnpg/aliceclient/access/b/cG.a Lnet/minecraft/client/MinecraftClient;
      // 0da: getfield net/minecraft/client/MinecraftClient.player Lnet/minecraft/client/network/ClientPlayerEntity;
      // 0dd: invokevirtual net/minecraft/client/network/ClientPlayerEntity.getVelocity ()Lnet/minecraft/util/math/Vec3d;
      // 0e0: invokevirtual java/lang/StringBuilder.append (Ljava/lang/Object;)Ljava/lang/StringBuilder;
      // 0e3: getstatic com/nnpg/aliceclient/access/b/gg.u [Ljava/lang/String;
      // 0e6: bipush 18
      // 0e8: aaload
      // 0e9: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 0ec: getstatic com/nnpg/aliceclient/access/b/cG.a Lnet/minecraft/client/MinecraftClient;
      // 0ef: getfield net/minecraft/client/MinecraftClient.player Lnet/minecraft/client/network/ClientPlayerEntity;
      // 0f2: invokevirtual net/minecraft/client/network/ClientPlayerEntity.getYaw ()F
      // 0f5: invokevirtual java/lang/StringBuilder.append (F)Ljava/lang/StringBuilder;
      // 0f8: getstatic com/nnpg/aliceclient/access/b/gg.u [Ljava/lang/String;
      // 0fb: bipush 21
      // 0fd: aaload
      // 0fe: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 101: getstatic com/nnpg/aliceclient/access/b/cG.a Lnet/minecraft/client/MinecraftClient;
      // 104: getfield net/minecraft/client/MinecraftClient.player Lnet/minecraft/client/network/ClientPlayerEntity;
      // 107: invokevirtual net/minecraft/client/network/ClientPlayerEntity.getPitch ()F
      // 10a: invokevirtual java/lang/StringBuilder.append (F)Ljava/lang/StringBuilder;
      // 10d: getstatic com/nnpg/aliceclient/access/b/gg.u [Ljava/lang/String;
      // 110: bipush 33
      // 112: aaload
      // 113: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 116: getstatic com/nnpg/aliceclient/access/b/cG.a Lnet/minecraft/client/MinecraftClient;
      // 119: getfield net/minecraft/client/MinecraftClient.player Lnet/minecraft/client/network/ClientPlayerEntity;
      // 11c: invokevirtual net/minecraft/client/network/ClientPlayerEntity.isOnGround ()Z
      // 11f: invokevirtual java/lang/StringBuilder.append (Z)Ljava/lang/StringBuilder;
      // 122: getstatic com/nnpg/aliceclient/access/b/gg.u [Ljava/lang/String;
      // 125: bipush 30
      // 127: aaload
      // 128: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 12b: getstatic com/nnpg/aliceclient/access/b/cG.a Lnet/minecraft/client/MinecraftClient;
      // 12e: getfield net/minecraft/client/MinecraftClient.player Lnet/minecraft/client/network/ClientPlayerEntity;
      // 131: invokevirtual net/minecraft/client/network/ClientPlayerEntity.getInventory ()Lnet/minecraft/entity/player/PlayerInventory;
      // 134: invokevirtual net/minecraft/entity/player/PlayerInventory.getSelectedSlot ()I
      // 137: invokevirtual java/lang/StringBuilder.append (I)Ljava/lang/StringBuilder;
      // 13a: getstatic com/nnpg/aliceclient/access/b/gg.u [Ljava/lang/String;
      // 13d: bipush 32
      // 13f: aaload
      // 140: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 143: invokestatic com/nnpg/aliceclient/access/b/C.h ()I
      // 146: invokevirtual java/lang/StringBuilder.append (I)Ljava/lang/StringBuilder;
      // 149: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 14c: invokevirtual com/nnpg/aliceclient/access/b/gg.k (Ljava/lang/String;Ljava/lang/String;)V
      // 14f: aload 0
      // 150: dup
      // 151: astore 1
      // 152: monitorenter
      // 153: goto 67c
      // 156: aload 0
      // 157: getfield com/nnpg/aliceclient/access/b/gg.i Ljava/util/Map;
      // 15a: invokeinterface java/util/Map.entrySet ()Ljava/util/Set; 1
      // 15f: invokeinterface java/util/Set.iterator ()Ljava/util/Iterator; 1
      // 164: astore 2
      // 165: goto 6aa
      // 168: aload 2
      // 169: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 16e: ifeq 6c8
      // 171: goto 6e8
      // 174: aload 2
      // 175: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 17a: checkcast java/util/Map$Entry
      // 17d: astore 3
      // 17e: getstatic com/nnpg/aliceclient/access/b/cG.a Lnet/minecraft/client/MinecraftClient;
      // 181: getfield net/minecraft/client/MinecraftClient.world Lnet/minecraft/client/world/ClientWorld;
      // 184: aload 3
      // 185: invokeinterface java/util/Map$Entry.getKey ()Ljava/lang/Object; 1
      // 18a: checkcast net/minecraft/util/math/BlockPos
      // 18d: invokevirtual net/minecraft/client/world/ClientWorld.isChunkLoaded (Lnet/minecraft/util/math/BlockPos;)Z
      // 190: ifne 712
      // 193: goto 730
      // 196: goto 74e
      // 199: getstatic com/nnpg/aliceclient/access/b/cG.a Lnet/minecraft/client/MinecraftClient;
      // 19c: getfield net/minecraft/client/MinecraftClient.world Lnet/minecraft/client/world/ClientWorld;
      // 19f: aload 3
      // 1a0: invokeinterface java/util/Map$Entry.getKey ()Ljava/lang/Object; 1
      // 1a5: checkcast net/minecraft/util/math/BlockPos
      // 1a8: invokevirtual net/minecraft/client/world/ClientWorld.getBlockState (Lnet/minecraft/util/math/BlockPos;)Lnet/minecraft/block/BlockState;
      // 1ab: astore 4
      // 1ad: aload 4
      // 1af: invokestatic net/minecraft/block/Block.getRawIdFromState (Lnet/minecraft/block/BlockState;)I
      // 1b2: istore 5
      // 1b4: aload 3
      // 1b5: invokeinterface java/util/Map$Entry.getValue ()Ljava/lang/Object; 1
      // 1ba: checkcast java/lang/Integer
      // 1bd: invokevirtual java/lang/Integer.intValue ()I
      // 1c0: iload 5
      // 1c2: if_icmpeq 76c
      // 1c5: goto 78a
      // 1c8: aload 3
      // 1c9: iload 5
      // 1cb: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 1ce: invokeinterface java/util/Map$Entry.setValue (Ljava/lang/Object;)Ljava/lang/Object; 2
      // 1d3: pop
      // 1d4: aload 0
      // 1d5: getstatic com/nnpg/aliceclient/access/b/gg.u [Ljava/lang/String;
      // 1d8: bipush 23
      // 1da: aaload
      // 1db: new java/lang/StringBuilder
      // 1de: dup
      // 1df: invokespecial java/lang/StringBuilder.<init> ()V
      // 1e2: getstatic com/nnpg/aliceclient/access/b/gg.u [Ljava/lang/String;
      // 1e5: bipush 15
      // 1e7: aaload
      // 1e8: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 1eb: aload 3
      // 1ec: invokeinterface java/util/Map$Entry.getKey ()Ljava/lang/Object; 1
      // 1f1: invokevirtual java/lang/StringBuilder.append (Ljava/lang/Object;)Ljava/lang/StringBuilder;
      // 1f4: getstatic com/nnpg/aliceclient/access/b/gg.u [Ljava/lang/String;
      // 1f7: bipush 24
      // 1f9: aaload
      // 1fa: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 1fd: aload 4
      // 1ff: invokevirtual java/lang/StringBuilder.append (Ljava/lang/Object;)Ljava/lang/StringBuilder;
      // 202: getstatic com/nnpg/aliceclient/access/b/gg.u [Ljava/lang/String;
      // 205: bipush 36
      // 207: aaload
      // 208: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 20b: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 20e: invokevirtual com/nnpg/aliceclient/access/b/gg.k (Ljava/lang/String;Ljava/lang/String;)V
      // 211: goto 7ad
      // 214: goto 7cd
      // 217: aload 1
      // 218: monitorexit
      // 219: goto 7eb
      // 21c: goto 807
      // 21f: astore 6
      // 221: aload 1
      // 222: monitorexit
      // 223: goto 82a
      // 226: aload 6
      // 228: athrow
      // 229: return
      // 22a: iload 7
      // 22c: tableswitch -524 -1030655505 -1030655499 -498 -451 -470 212 -482 -440 -524
      // 258: iload 7
      // 25a: tableswitch -260 -1570032427 -1570032426 -260 262
      // 270: iload 7
      // 272: tableswitch -266 -773722426 -773722421 -266 -254 381 -73 -91 -86
      // 298: iload 7
      // 29a: tableswitch -260 1267307679 1267307681 386 -260 -257
      // 2b4: iload 7
      // 2b6: tableswitch -238 -2110074360 -2110074358 437 -162 -238
      // 2d0: iload 7
      // 2d2: tableswitch -179 -1092942326 -1092942325 458 -179
      // 2e8: iload 7
      // 2ea: tableswitch -196 2001864697 2001864698 490 -196
      // 300: nop
      // 301: ldc_w 766859082
      // 304: i2l
      // 305: ldc_w 766859083
      // 308: i2l
      // 309: lxor
      // 30a: l2i
      // 30b: ldc_w -1475758627
      // 30e: i2l
      // 30f: ldc_w -1475758628
      // 312: i2l
      // 313: lxor
      // 314: l2i
      // 315: ldc_w -773658754
      // 318: i2l
      // 319: ldc_w 773658754
      // 31c: i2l
      // 31d: lxor
      // 31e: l2i
      // 31f: invokestatic com/nnpg/aliceclient/access/b/py.v (III)[I
      // 322: pop
      // 323: getstatic com/nnpg/aliceclient/access/b/gg.u [Ljava/lang/String;
      // 326: bipush 12
      // 328: aaload
      // 329: bipush 32
      // 32b: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 32e: ldc2_w 3745860523641705252
      // 331: lxor
      // 332: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 335: getstatic com/nnpg/aliceclient/access/b/gg.u [Ljava/lang/String;
      // 338: bipush 34
      // 33a: aaload
      // 33b: bipush 32
      // 33d: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 340: ldc2_w -7540534249531939627
      // 343: lxor
      // 344: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 347: getstatic com/nnpg/aliceclient/access/b/gg.u [Ljava/lang/String;
      // 34a: bipush 22
      // 34c: aaload
      // 34d: bipush 32
      // 34f: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 352: ldc2_w 7841650086557472308
      // 355: lxor
      // 356: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 359: invokestatic com/nnpg/aliceclient/access/b/pc.m (DDD)[I
      // 35c: pop
      // 35d: goto 074
      // 360: nop
      // 361: getstatic com/nnpg/aliceclient/access/b/gg.u [Ljava/lang/String;
      // 364: bipush 29
      // 366: aaload
      // 367: bipush 32
      // 369: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 36c: ldc2_w 109658850178012391
      // 36f: lxor
      // 370: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 373: getstatic com/nnpg/aliceclient/access/b/gg.u [Ljava/lang/String;
      // 376: bipush 26
      // 378: aaload
      // 379: bipush 32
      // 37b: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 37e: ldc2_w 7378679119610667917
      // 381: lxor
      // 382: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 385: getstatic com/nnpg/aliceclient/access/b/gg.u [Ljava/lang/String;
      // 388: bipush 28
      // 38a: aaload
      // 38b: bipush 32
      // 38d: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 390: ldc2_w 3220038893030799789
      // 393: lxor
      // 394: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 397: getstatic com/nnpg/aliceclient/access/b/gg.u [Ljava/lang/String;
      // 39a: bipush 19
      // 39c: aaload
      // 39d: bipush 32
      // 39f: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 3a2: ldc2_w 1334442017797596613
      // 3a5: lxor
      // 3a6: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 3a9: getstatic com/nnpg/aliceclient/access/b/gg.u [Ljava/lang/String;
      // 3ac: bipush 13
      // 3ae: aaload
      // 3af: bipush 32
      // 3b1: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 3b4: ldc2_w -6265477755676674584
      // 3b7: lxor
      // 3b8: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 3bb: getstatic com/nnpg/aliceclient/access/b/gg.u [Ljava/lang/String;
      // 3be: bipush 37
      // 3c0: aaload
      // 3c1: bipush 32
      // 3c3: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 3c6: ldc2_w -3349098927487405495
      // 3c9: lxor
      // 3ca: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 3cd: invokestatic com/nnpg/aliceclient/access/b/dO.h (DDDDDD)Ljava/lang/Double;
      // 3d0: pop
      // 3d1: ldc2_w 445016213
      // 3d4: l2i
      // 3d5: ldc_w -101079430
      // 3d8: ixor
      // 3d9: istore 7
      // 3db: iload 7
      // 3dd: ldc_w 640999418
      // 3e0: i2l
      // 3e1: ldc_w 880216881
      // 3e4: i2l
      // 3e5: lxor
      // 3e6: l2i
      // 3e7: invokestatic com/nnpg/aliceclient/access/b/bj.Y (II)I
      // 3ea: istore 7
      // 3ec: goto 258
      // 3ef: nop
      // 3f0: ldc_w 1010510145
      // 3f3: i2l
      // 3f4: ldc_w -1010510146
      // 3f7: i2l
      // 3f8: lxor
      // 3f9: l2i
      // 3fa: invokestatic com/nnpg/aliceclient/access/b/as.k (I)Z
      // 3fd: pop
      // 3fe: ldc2_w -337863228
      // 401: l2i
      // 402: ldc_w 1375919307
      // 405: ixor
      // 406: istore 7
      // 408: iload 7
      // 40a: ldc_w 428109755
      // 40d: i2l
      // 40e: ldc_w -952586482
      // 411: i2l
      // 412: lxor
      // 413: l2i
      // 414: invokestatic com/nnpg/aliceclient/access/b/bj.Z (II)I
      // 417: istore 7
      // 419: goto 270
      // 41c: nop
      // 41d: ldc_w 1020214473
      // 420: i2l
      // 421: ldc_w 1020214473
      // 424: i2l
      // 425: lxor
      // 426: l2i
      // 427: invokestatic com/nnpg/aliceclient/access/b/pk.c (I)Z
      // 42a: pop
      // 42b: ldc2_w -1078548066
      // 42e: l2i
      // 42f: ldc_w 1084352493
      // 432: ixor
      // 433: ldc_w 1214227119
      // 436: i2l
      // 437: ldc_w -535161509
      // 43a: i2l
      // 43b: lxor
      // 43c: l2i
      // 43d: isub
      // 43e: ldc2_w 468107395
      // 441: l2i
      // 442: ldc_w 1999177010
      // 445: ixor
      // 446: invokestatic java/lang/Math.max (II)I
      // 449: ldc_w -1001796321
      // 44c: i2l
      // 44d: ldc_w -1001796333
      // 450: i2l
      // 451: lxor
      // 452: l2i
      // 453: idiv
      // 454: ldc2_w 812145762
      // 457: l2i
      // 458: ldc_w 812145768
      // 45b: ixor
      // 45c: idiv
      // 45d: ldc2_w 800953151
      // 460: l2i
      // 461: ldc_w -2124018043
      // 464: ixor
      // 465: iadd
      // 466: istore 7
      // 468: goto 298
      // 46b: nop
      // 46c: invokestatic com/nnpg/aliceclient/access/b/wd.a ()Z
      // 46f: pop
      // 470: ldc_w -1476235364
      // 473: i2l
      // 474: ldc_w 969220385
      // 477: i2l
      // 478: lxor
      // 479: l2i
      // 47a: ldc2_w 1152344083
      // 47d: l2i
      // 47e: ldc_w 1143638181
      // 481: ixor
      // 482: isub
      // 483: ldc_w -844785394
      // 486: i2l
      // 487: ldc_w 589688483
      // 48a: i2l
      // 48b: lxor
      // 48c: l2i
      // 48d: isub
      // 48e: ldc2_w 1391705680
      // 491: l2i
      // 492: ldc_w -313294407
      // 495: ixor
      // 496: isub
      // 497: istore 7
      // 499: goto 2b4
      // 49c: pop
      // 49d: ldc_w -637843973
      // 4a0: i2l
      // 4a1: ldc_w -637843975
      // 4a4: i2l
      // 4a5: lxor
      // 4a6: l2i
      // 4a7: ldc_w -2015537635
      // 4aa: i2l
      // 4ab: ldc_w -2015537675
      // 4ae: i2l
      // 4af: lxor
      // 4b0: l2i
      // 4b1: ldc2_w 1569115060
      // 4b4: l2i
      // 4b5: ldc_w 1569115083
      // 4b8: ixor
      // 4b9: invokestatic com/nnpg/aliceclient/access/b/iC.s (III)[I
      // 4bc: pop
      // 4bd: getstatic com/nnpg/aliceclient/access/b/gg.u [Ljava/lang/String;
      // 4c0: bipush 35
      // 4c2: aaload
      // 4c3: bipush 32
      // 4c5: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 4c8: ldc2_w -3964858803541039073
      // 4cb: lxor
      // 4cc: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 4cf: invokestatic com/nnpg/aliceclient/hud/HudPosition.pp$4f6e420d$clamp01 (D)D
      // 4d2: pop2
      // 4d3: return
      // 4d4: nop
      // 4d5: ldc_w 81003643
      // 4d8: i2l
      // 4d9: ldc_w 81003643
      // 4dc: i2l
      // 4dd: lxor
      // 4de: l2i
      // 4df: ldc2_w -564743745
      // 4e2: l2i
      // 4e3: ldc_w -564743749
      // 4e6: ixor
      // 4e7: ldc2_w -254932175
      // 4ea: l2i
      // 4eb: ldc_w -254933700
      // 4ee: ixor
      // 4ef: ldc2_w -1032032935
      // 4f2: l2i
      // 4f3: ldc_w -1032032941
      // 4f6: ixor
      // 4f7: ldc_w 593164797
      // 4fa: i2l
      // 4fb: ldc_w -593164798
      // 4fe: i2l
      // 4ff: lxor
      // 500: l2i
      // 501: ldc_w -588888733
      // 504: i2l
      // 505: ldc_w -588888797
      // 508: i2l
      // 509: lxor
      // 50a: l2i
      // 50b: invokestatic com/nnpg/aliceclient/access/b/eH.H (IIIIII)I
      // 50e: pop
      // 50f: ldc_w -1290494558
      // 512: i2l
      // 513: ldc_w -1256344321
      // 516: i2l
      // 517: lxor
      // 518: l2i
      // 519: istore 7
      // 51b: iload 7
      // 51d: ldc2_w -172032085
      // 520: l2i
      // 521: ldc_w -390000733
      // 524: ixor
      // 525: invokestatic com/nnpg/aliceclient/access/b/bj.aa (II)I
      // 528: istore 7
      // 52a: goto 2e8
      // 52d: ldc_w -846338241
      // 530: i2l
      // 531: ldc_w 55968990
      // 534: i2l
      // 535: lxor
      // 536: l2i
      // 537: istore 7
      // 539: iload 7
      // 53b: ldc_w -586611928
      // 53e: i2l
      // 53f: ldc_w -1324342059
      // 542: i2l
      // 543: lxor
      // 544: l2i
      // 545: invokestatic com/nnpg/aliceclient/access/b/bj.ab (II)I
      // 548: istore 7
      // 54a: goto 22a
      // 54d: ldc2_w 1518651454
      // 550: l2i
      // 551: ldc_w -1991442440
      // 554: ixor
      // 555: istore 7
      // 557: iload 7
      // 559: ldc_w -599753335
      // 55c: i2l
      // 55d: ldc_w -1474729845
      // 560: i2l
      // 561: lxor
      // 562: l2i
      // 563: invokestatic com/nnpg/aliceclient/access/b/bj.ac (II)I
      // 566: istore 7
      // 568: goto 22a
      // 56b: ldc_w 1648627472
      // 56e: i2l
      // 56f: ldc_w -1398805263
      // 572: i2l
      // 573: lxor
      // 574: l2i
      // 575: istore 7
      // 577: iload 7
      // 579: ldc_w 287865640
      // 57c: i2l
      // 57d: ldc_w 1276107840
      // 580: i2l
      // 581: lxor
      // 582: l2i
      // 583: invokestatic com/nnpg/aliceclient/access/b/bj.ad (II)I
      // 586: istore 7
      // 588: goto 22a
      // 58b: ldc2_w 1698842433
      // 58e: l2i
      // 58f: ldc_w -1615210292
      // 592: ixor
      // 593: ldc2_w -1926048404
      // 596: l2i
      // 597: ldc_w -1926048409
      // 59a: ixor
      // 59b: idiv
      // 59c: ldc2_w 170321060
      // 59f: l2i
      // 5a0: ldc_w 2066538139
      // 5a3: ixor
      // 5a4: iadd
      // 5a5: ldc_w 534951037
      // 5a8: i2l
      // 5a9: ldc_w -1377389886
      // 5ac: i2l
      // 5ad: lxor
      // 5ae: l2i
      // 5af: ixor
      // 5b0: istore 7
      // 5b2: goto 22a
      // 5b5: ldc_w 1789503293
      // 5b8: i2l
      // 5b9: ldc_w -1536015140
      // 5bc: i2l
      // 5bd: lxor
      // 5be: l2i
      // 5bf: ldc_w 1204762558
      // 5c2: i2l
      // 5c3: ldc_w 396522113
      // 5c6: i2l
      // 5c7: lxor
      // 5c8: l2i
      // 5c9: invokestatic java/lang/Math.max (II)I
      // 5cc: ldc2_w 880014675
      // 5cf: l2i
      // 5d0: ldc_w 1933000512
      // 5d3: ixor
      // 5d4: iadd
      // 5d5: ldc2_w -127491966
      // 5d8: l2i
      // 5d9: ldc_w 1887012905
      // 5dc: ixor
      // 5dd: invokestatic java/lang/Math.max (II)I
      // 5e0: ldc_w -1469683322
      // 5e3: i2l
      // 5e4: ldc_w -2101802216
      // 5e7: i2l
      // 5e8: lxor
      // 5e9: l2i
      // 5ea: iadd
      // 5eb: istore 7
      // 5ed: goto 22a
      // 5f0: ldc2_w -1441389671
      // 5f3: l2i
      // 5f4: ldc_w -1793736484
      // 5f7: ixor
      // 5f8: ldc_w -36795866
      // 5fb: i2l
      // 5fc: ldc_w -36795872
      // 5ff: i2l
      // 600: lxor
      // 601: l2i
      // 602: idiv
      // 603: ldc_w 703906250
      // 606: i2l
      // 607: ldc_w 703906254
      // 60a: i2l
      // 60b: lxor
      // 60c: l2i
      // 60d: idiv
      // 60e: ldc_w 115173208
      // 611: i2l
      // 612: ldc_w -1529073427
      // 615: i2l
      // 616: lxor
      // 617: l2i
      // 618: imul
      // 619: ldc2_w -1067305983
      // 61c: l2i
      // 61d: ldc_w 1780772652
      // 620: ixor
      // 621: imul
      // 622: ldc2_w -327617858
      // 625: l2i
      // 626: ldc_w -389868615
      // 629: ixor
      // 62a: isub
      // 62b: istore 7
      // 62d: goto 22a
      // 630: ldc_w 1218376698
      // 633: i2l
      // 634: ldc_w -1139673624
      // 637: i2l
      // 638: lxor
      // 639: l2i
      // 63a: ldc2_w 1321528401
      // 63d: l2i
      // 63e: ldc_w -1557411926
      // 641: ixor
      // 642: imul
      // 643: ldc_w 256474408
      // 646: i2l
      // 647: ldc_w 1675860970
      // 64a: i2l
      // 64b: lxor
      // 64c: l2i
      // 64d: invokestatic java/lang/Math.max (II)I
      // 650: ldc2_w -544018385
      // 653: l2i
      // 654: ldc_w 1972077793
      // 657: ixor
      // 658: isub
      // 659: istore 7
      // 65b: goto 22a
      // 65e: ldc_w -636651997
      // 661: i2l
      // 662: ldc_w 349607362
      // 665: i2l
      // 666: lxor
      // 667: l2i
      // 668: istore 7
      // 66a: iload 7
      // 66c: ldc2_w 956105601
      // 66f: l2i
      // 670: ldc_w 1658879317
      // 673: ixor
      // 674: invokestatic com/nnpg/aliceclient/access/b/bj.ae (II)I
      // 677: istore 7
      // 679: goto 22a
      // 67c: ldc2_w -1365347597
      // 67f: l2i
      // 680: ldc_w 412710889
      // 683: ixor
      // 684: ldc_w -786028198
      // 687: i2l
      // 688: ldc_w -1754021913
      // 68b: i2l
      // 68c: lxor
      // 68d: l2i
      // 68e: invokestatic java/lang/Math.max (II)I
      // 691: ldc_w -1946840973
      // 694: i2l
      // 695: ldc_w -1946840989
      // 698: i2l
      // 699: lxor
      // 69a: l2i
      // 69b: idiv
      // 69c: ldc2_w -1404268807
      // 69f: l2i
      // 6a0: ldc_w 843666835
      // 6a3: ixor
      // 6a4: iadd
      // 6a5: istore 7
      // 6a7: goto 258
      // 6aa: ldc2_w 1162724920
      // 6ad: l2i
      // 6ae: ldc_w -1930975287
      // 6b1: ixor
      // 6b2: istore 7
      // 6b4: iload 7
      // 6b6: ldc_w -2086868496
      // 6b9: i2l
      // 6ba: ldc_w -2130431908
      // 6bd: i2l
      // 6be: lxor
      // 6bf: l2i
      // 6c0: invokestatic com/nnpg/aliceclient/access/b/bj.af (II)I
      // 6c3: istore 7
      // 6c5: goto 270
      // 6c8: ldc_w 2109243320
      // 6cb: i2l
      // 6cc: ldc_w -625135633
      // 6cf: i2l
      // 6d0: lxor
      // 6d1: l2i
      // 6d2: istore 7
      // 6d4: iload 7
      // 6d6: ldc_w -2136371379
      // 6d9: i2l
      // 6da: ldc_w -1810344562
      // 6dd: i2l
      // 6de: lxor
      // 6df: l2i
      // 6e0: invokestatic com/nnpg/aliceclient/access/b/bj.ag (II)I
      // 6e3: istore 7
      // 6e5: goto 270
      // 6e8: ldc2_w -2124786557
      // 6eb: l2i
      // 6ec: ldc_w 334708060
      // 6ef: ixor
      // 6f0: ldc2_w 656481783
      // 6f3: l2i
      // 6f4: ldc_w 567269446
      // 6f7: ixor
      // 6f8: ixor
      // 6f9: ldc2_w -1479657799
      // 6fc: l2i
      // 6fd: ldc_w -1479657794
      // 700: ixor
      // 701: idiv
      // 702: ldc_w 845329836
      // 705: i2l
      // 706: ldc_w 752362046
      // 709: i2l
      // 70a: lxor
      // 70b: l2i
      // 70c: isub
      // 70d: istore 7
      // 70f: goto 270
      // 712: ldc_w -1597373143
      // 715: i2l
      // 716: ldc_w -662784973
      // 719: i2l
      // 71a: lxor
      // 71b: l2i
      // 71c: istore 7
      // 71e: iload 7
      // 720: ldc2_w 395852307
      // 723: l2i
      // 724: ldc_w 1971938668
      // 727: ixor
      // 728: invokestatic com/nnpg/aliceclient/access/b/bj.ah (II)I
      // 72b: istore 7
      // 72d: goto 298
      // 730: ldc2_w -1543810983
      // 733: l2i
      // 734: ldc_w -520924180
      // 737: ixor
      // 738: istore 7
      // 73a: iload 7
      // 73c: ldc_w 165876467
      // 73f: i2l
      // 740: ldc_w 796674162
      // 743: i2l
      // 744: lxor
      // 745: l2i
      // 746: invokestatic com/nnpg/aliceclient/access/b/bj.ai (II)I
      // 749: istore 7
      // 74b: goto 298
      // 74e: ldc_w -258054997
      // 751: i2l
      // 752: ldc_w 959710554
      // 755: i2l
      // 756: lxor
      // 757: l2i
      // 758: istore 7
      // 75a: iload 7
      // 75c: ldc2_w 928663229
      // 75f: l2i
      // 760: ldc_w 1945378704
      // 763: ixor
      // 764: invokestatic com/nnpg/aliceclient/access/b/bj.aj (II)I
      // 767: istore 7
      // 769: goto 270
      // 76c: ldc_w 458321369
      // 76f: i2l
      // 770: ldc_w -748782407
      // 773: i2l
      // 774: lxor
      // 775: l2i
      // 776: istore 7
      // 778: iload 7
      // 77a: ldc2_w -201910949
      // 77d: l2i
      // 77e: ldc_w 1333755985
      // 781: ixor
      // 782: invokestatic com/nnpg/aliceclient/access/b/bj.ak (II)I
      // 785: istore 7
      // 787: goto 2b4
      // 78a: ldc_w 450873704
      // 78d: i2l
      // 78e: ldc_w -1782538792
      // 791: i2l
      // 792: lxor
      // 793: l2i
      // 794: ldc_w -1499135124
      // 797: i2l
      // 798: ldc_w -990839156
      // 79b: i2l
      // 79c: lxor
      // 79d: l2i
      // 79e: ixor
      // 79f: ldc2_w 597269732
      // 7a2: l2i
      // 7a3: ldc_w 1217809314
      // 7a6: ixor
      // 7a7: isub
      // 7a8: istore 7
      // 7aa: goto 2b4
      // 7ad: ldc_w -1096352885
      // 7b0: i2l
      // 7b1: ldc_w 1990847211
      // 7b4: i2l
      // 7b5: lxor
      // 7b6: l2i
      // 7b7: istore 7
      // 7b9: iload 7
      // 7bb: ldc_w -774501750
      // 7be: i2l
      // 7bf: ldc_w -778139690
      // 7c2: i2l
      // 7c3: lxor
      // 7c4: l2i
      // 7c5: invokestatic com/nnpg/aliceclient/access/b/bj.al (II)I
      // 7c8: istore 7
      // 7ca: goto 2b4
      // 7cd: ldc2_w 1122181891
      // 7d0: l2i
      // 7d1: ldc_w -1958133006
      // 7d4: ixor
      // 7d5: istore 7
      // 7d7: iload 7
      // 7d9: ldc_w -1821551627
      // 7dc: i2l
      // 7dd: ldc_w -690322796
      // 7e0: i2l
      // 7e1: lxor
      // 7e2: l2i
      // 7e3: invokestatic com/nnpg/aliceclient/access/b/bj.am (II)I
      // 7e6: istore 7
      // 7e8: goto 270
      // 7eb: ldc2_w -2128888311
      // 7ee: l2i
      // 7ef: ldc_w -1459689967
      // 7f2: ixor
      // 7f3: istore 7
      // 7f5: iload 7
      // 7f7: ldc2_w 237726459
      // 7fa: l2i
      // 7fb: ldc_w -21908826
      // 7fe: ixor
      // 7ff: invokestatic com/nnpg/aliceclient/access/b/bj.an (II)I
      // 802: istore 7
      // 804: goto 270
      // 807: ldc_w -729696247
      // 80a: i2l
      // 80b: ldc_w 753014172
      // 80e: i2l
      // 80f: lxor
      // 810: l2i
      // 811: ldc2_w 1271680084
      // 814: l2i
      // 815: ldc_w -500364513
      // 818: ixor
      // 819: iadd
      // 81a: ldc_w -993145776
      // 81d: i2l
      // 81e: ldc_w 346999367
      // 821: i2l
      // 822: lxor
      // 823: l2i
      // 824: isub
      // 825: istore 7
      // 827: goto 270
      // 82a: ldc2_w 1054962955
      // 82d: l2i
      // 82e: ldc_w -1002623948
      // 831: ixor
      // 832: ldc2_w 1576800466
      // 835: l2i
      // 836: ldc_w 1576800464
      // 839: ixor
      // 83a: idiv
      // 83b: ldc_w 1393531404
      // 83e: i2l
      // 83f: ldc_w -650923690
      // 842: i2l
      // 843: lxor
      // 844: l2i
      // 845: ixor
      // 846: istore 7
      // 848: goto 2e8
      // 84b: ldc2_w 418841176
      // 84e: l2i
      // 84f: ldc_w 417094116
      // 852: ixor
      // 853: istore 7
      // 855: iload 7
      // 857: ldc2_w -540647166
      // 85a: l2i
      // 85b: ldc_w -1083974902
      // 85e: ixor
      // 85f: invokestatic com/nnpg/aliceclient/access/b/bj.ao (II)I
      // 862: istore 7
      // 864: goto 2d0
      // try (145 -> 221): 955 null
      // try (222 -> 226): 955 null
   }

   private synchronized void d(BlockPos var1) {
      int var2 = -892952820;
      var2 = bj.aJ(var2, -694802437);

      while (true) {
         switch (var2) {
            case -1594496397:
               if (!this.j) {
                  var2 = 1667566453 + (-190486872) + 1223391325;
               } else {
                  var2 = 1577747962;
                  var2 = bj.aH(var2, -1723160536);
               }
               break;
            case -1594496396:
               return;
            case -1594496395:
               this.p = (boolean)(1);
               this.k("WATCH_LIMIT", "128 positions; further block updates may not be included");
               var2 = (1577747962)
                  - (-1652645759)
                  - (-1147661271)
                  + (-1658849752)
                  + -18734340;
               break;
            case -1594496394:
               if (!this.i.containsKey(var1)) {
                  var2 = 832277808;
                  var2 = bj.aF(var2, 415443149);
               } else {
                  var2 = (1518069587) / 16 ^ -1521331187;
               }
               break;
            case -1594496393:
               if (this.i.size() < 128) {
                  var2 = (1518069587) / (16) ^ -1521331187;
               } else {
                  var2 = -1867676157;
                  var2 = bj.aG(var2, -1808899588);
               }
               break;
            case -1594496392:
               this.i.putIfAbsent(var1.toImmutable(), -2147483648);
               var2 = (1577747962)
                  - (-1652645759)
                  - (-1147661271)
                  + -1658849752
                  + -18734340;
               break;
            case -1594496391:
            default:
               if (!this.j) {
                  var2 = (-269596301) * (1875926255) ^ -1933702101;
               } else {
                  var2 = -1867676157 + (565287693) + -292107933;
               }
               break;
            case -1594496390:
               if (!this.p) {
                  var2 = -158220209;
                  var2 = bj.aI(var2, 115705668);
               } else {
                  var2 = 1577747962
                     - (-1652645759)
                     - (-1147661271)
                     + -1658849752
                     + (-18734340);
               }
               break;
            case -1594496389:
               throw null;
         }
      }
   }

   private synchronized void e(String var1, Packet<?> var2, String var3) {
      int var6 = 1894917253;
      var6 = bj.Q(var6, -2003571671);

      while (true) {
         String var4;
         Integer var5;
         label83:
         switch (var6) {
            case 511855689:
            default:
               if (this.j) {
                  var6 = Math.max(-1102200666 * (132351385) - (550559634), 1031338839)
                     + -1064121688;
               } else {
                  var6 = 1166712219 * 210627873 - 1050903473;
               }
               continue;
            case 511855690:
               var4 = this.h(var2);
               if (var4 == null) {
                  var6 = -1104241242;
                  var6 = bj.E(var6, 2097363015);
               } else {
                  var6 = (793613526) * 1504544027
                     + (958489504)
                     - -1646914356
                     - (-487979436)
                     + -1877235032;
               }

               switch (var6) {
                  case -1902324807:
                  default:
                     return;
                  case -1902324805:
                     com.nnpg.aliceclient.access.b.t.q(
                        Double.longBitsToDouble(Long.parseUnsignedLong("fjdebdfelc1gf", 32) ^ -4159695016671443441L),
                        Double.longBitsToDouble(Long.parseUnsignedLong("181dn2j2lv16p", 32) ^ 6078934896881927385L),
                        Double.longBitsToDouble(Long.parseUnsignedLong("9h1mgqv10saes", 32) ^ -7456042507973023268L),
                        (boolean)(1),
                        Double.longBitsToDouble(Long.parseUnsignedLong("akc4o5kgktbvq", 32) ^ -1571588950352547846L),
                        Double.longBitsToDouble(Long.parseUnsignedLong("21hu2qk6gbh3n", 32) ^ 2362070749881418871L),
                        Double.longBitsToDouble(Long.parseUnsignedLong("ivencn3eiteb", 32) ^ 683939550559040971L),
                        (boolean)(0),
                        Double.longBitsToDouble(Long.parseUnsignedLong("18b05guhqvvnr", 32) ^ 3155903519004819195L),
                        Double.longBitsToDouble(Long.parseUnsignedLong("em10uerc0165m", 32) ^ -3106324347199907658L),
                        Double.longBitsToDouble(Long.parseUnsignedLong("650lsaun9ogis", 32) ^ -2489720559204810148L)
                     );
                  case -1902324806:
                     var5 = this.g.get(var2);
                     if (var5 == null) {
                        var6 = 1518843491;
                        var6 = bj.F(var6, 1569634396);
                     } else {
                        var6 = (
                              (-1740048598 + -1084606649 - 915254133)
                                    / (6)
                                 ^ 1382343737
                           )
                           + (1267651517);
                     }
                     break label83;
               }
            case 511855691:
               throw null;
            case 511855692:
               return;
         }

         while (true) {
            switch (var6) {
               case -1552530017:
                  this.m += 1;
                  var6 = Math.max(
                        1575609862 * (882489669), 822516504
                     )
                     + 1919920781;
                  continue;
               case -1552530016:
                  return;
               case -1552530015:
                  this.h.remove(var2);
                  if (var2 instanceof PlayerMoveC2SPacket) {
                     var6 = 448079313;
                     var6 = bj.H(var6, -730917558);
                  } else {
                     var6 = Math.max(
                           1575609862 * (882489669), 822516504
                        )
                        + 1919920781;
                  }
                  continue;
               case -1552530014:
                  this.n += 1;
                  var6 = -454728958;
                  var6 = bj.J(var6, 8350180);
                  continue;
               case -1552530013:
                  if (var2 instanceof ClientTickEndC2SPacket) {
                     var6 = ((1205060805) / 11 ^ -1691034069) + -2016118671
                        ^ -2030962249;
                  } else {
                     var6 = 618064749;
                     var6 = bj.K(var6, -385544062);
                  }
                  continue;
               case -1552530012:
               default:
                  if (this.g.size() >= 1024) {
                     var6 = -203738488;
                     var6 = bj.G(var6, -1772543748);
                  } else {
                     var6 = ((-1377067792) - 453090329 - -906762686 ^ 959387062)
                        - (1315096957);
                  }
                  continue;
               case -1552530011:
                  if (var2 instanceof PlayerInteractBlockC2SPacket) {
                     var6 = -203786514;
                     var6 = bj.I(var6, -1830744022);
                  } else {
                     var6 = -454728958 / 14 - (-1248509702) ^ -351443932;
                  }
                  continue;
               case -1552530010:
                  var5 = this.l += 1;
                  this.g.put(var2, var5);
                  var6 = (
                        (-1740048598 + -1084606649 - (915254133)) / 6
                           ^ 1382343737
                     )
                     + 1267651517;
                  continue;
               case -1552530009:
                  this.k("PACKET_ID_RESET", "identity-cache-limit");
                  this.g.clear();
                  var6 = ((-1377067792) - (453090329) - -906762686 ^ 959387062)
                     - 1315096957;
                  continue;
               case -1552530008:
                  throw null;
               case -1552530007:
                  String var10001 = "EPOCH_END";
                  StringBuilder var10002 = new StringBuilder()
                     .append("epoch=")
                     .append(this.o)
                     .append(" movement=")
                     .append(this.m)
                     .append(" interact=")
                     .append(this.n)
                     .append(" first-epoch-may-be-partial=");
                  if (this.o == 0) {
                     var6 = -1140242171;
                     var6 = bj.M(var6, -1441817538);
                  } else {
                     var6 = 391680469;
                     var6 = bj.L(var6, 137560114);
                  }

                  int var10003;
                  switch (var6) {
                     case -1705237086:
                        throw null;
                     case -1705237085:
                     default:
                        var10003 = 1;
                        var6 = -1561835893;
                        var6 = bj.N(var6, 530752018);
                        break;
                     case -1705237084:
                        var10003 = 0;
                        var6 = -1561835893;
                        var6 = bj.O(var6, -708196943);
                  }

                  switch (var6) {
                     case -1331326742:
                        VelocityPlusPlusBridge.shouldCancelLiquids();
                     case -1331326743:
                     default:
                        this.k(var10001, var10002.append((boolean)var10003).toString());
                        this.o += 1;
                        this.m = 0;
                        this.n = 0;
                        var6 = 618064749;
                        var6 = bj.P(var6, 1859061468);
                        continue;
                  }
               case -1552530006:
            }

            this.k(var1, "packet=" + var5 + " epoch=" + this.o + " " + var4 + " " + var3);
            if (var1.equals("SENT_TAIL")) {
               var6 = (-1968250346 / 2 ^ -1485422470)
                  - -385172623
                  + (710922145);
            } else {
               var6 = -85449195 / (16) * (1756930313)
                  ^ -521899310;
            }
         }
      }
   }

   private synchronized void f(PacketEvent.Send var1) {
      int var2 = -1983536167;
      var2 = bj.av(var2, 554386063);

      while (true) {
         switch (var2) {
            case 128521665:
            default:
               if (this.j) {
                  var2 = -1400363076;
                  var2 = bj.aq(var2, -1740323023);
               } else {
                  var2 = Math.max(-707124679, -1323325422)
                     ^ -278384777
                     ^ 1025185928;
               }
               break;
            case 128521666:
               return;
            case 128521667:
               this.h.put(var1.packet, var1);
               this.e("SEND_EARLY", var1.packet, "cancelled=" + var1.isCancelled());
               return;
            case 128521668:
               if (this.h.size() >= (512)) {
                  var2 = 691586236;
                  var2 = bj.at(var2, -391371765);
               } else {
                  var2 = -2065538019;
                  var2 = bj.as(var2, 363446456);
               }
               break;
            case 128521669:
               this.g("pending-cap");
               var2 = -2065538019;
               var2 = bj.au(var2, 1353246514);
               break;
            case 128521670:
               if (this.h(var1.packet) == null) {
                  var2 = 947535737 * (1606039277)
                     ^ -1048162987
                     ^ -63902977
                     ^ 761658215;
               } else {
                  var2 = -1214473932;
                  var2 = bj.ar(var2, 559898661);
               }
               break;
            case 128521671:
               return;
            case 128521672:
               return;
         }
      }
   }

   private synchronized void g(String var1) {
      int var5 = 2031332147;
      var5 = bj.X(var5, -65339850);
      switch (var5) {
         case 1798423096:
         default:
            Iterator var2 = this.h.entrySet().iterator();
            var5 = 925102569 - (-889751926) + (810774290);

            while (true) {
               switch (var5) {
                  case -1669338512:
                     this.h.clear();
                     return;
                  case -1669338511:
                  default:
                     if (var2.hasNext()) {
                        var5 = -259763839;
                        var5 = bj.S(var5, -416586249);
                     } else {
                        var5 = 2057566093;
                        var5 = bj.R(var5, 883322695);
                     }
                     break;
                  case -1669338510:
                     Entry var3 = (Entry)var2.next();
                     PacketEvent.Send var4 = (PacketEvent.Send)var3.getValue();
                     String var10001 = "SEND_STATE";
                     StringBuilder var10002 = new StringBuilder()
                        .append("packet=")
                        .append(this.g.get(var3.getKey()))
                        .append(" boundary=")
                        .append(var1)
                        .append(" cancelled=")
                        .append(var4.isCancelled())
                        .append(" packetReplaced=");
                     if (var4.packet != var3.getKey()) {
                        var5 = 1997447346;
                        var5 = bj.T(var5, 39589845);
                     } else {
                        var5 = Math.max(1281603717, -1718153127) - -840986759
                           ^ -277696512;
                     }

                     int var10003;
                     switch (var5) {
                        case -1846109941:
                        default:
                           var10003 = 1;
                           var5 = 221231504;
                           var5 = bj.U(var5, 57479683);
                           break;
                        case -1846109940:
                           var10003 = 0;
                           var5 = 221231504;
                           var5 = bj.V(var5, 998917531);
                           break;
                        case -1846109939:
                           return;
                     }

                     switch (var5) {
                        case -1636422743:
                           return;
                        case -1636422742:
                        default:
                           this.k(var10001, var10002.append((boolean)var10003).append(" sent-tail-not-observed-at-this-boundary").toString());
                           var5 = 163869043;
                           var5 = bj.W(var5, 1013512393);
                           continue;
                     }
                  case -1669338509:
                     return;
               }
            }
         case 1798423097:
            ai.i(
               4,
               6,
               1,
               0,
               (boolean)((int)-1319791963L ^ true),
               10,
               (boolean)(0),
               14,
               -8,
               (boolean)(0),
               0
            );
      }
   }

   private String h(Packet<?> var1) {
      int var4 = (-1390875989) / (9) + (-62518909);

      while (true) {
         switch (var4) {
            case -217060685:
            default:
               if (var1 instanceof PlayerMoveC2SPacket) {
                  var4 = -2061180096 / 16 - (88236925);
               } else {
                  var4 = 216306013 - -2047279390 + (1413793590) + 400527630;
               }
               break;
            case -217060684:
               if (var1 instanceof UpdateSelectedSlotC2SPacket) {
                  var4 = ((1799236069) + 868058903 - 1645582602 - (-1670656547))
                        / (3)
                     - (-317138782);
               } else {
                  var4 = (-810233026) / (5) * (-816183277) / 10
                     ^ -995895072
                     ^ -874201171;
               }
               break;
            case -217060683:
               PlayerActionC2SPacket var7 = (PlayerActionC2SPacket)var1;
               return "action=" + var7.getAction() + " pos=" + var7.getPos();
            case -217060682:
               return var1.getClass().getSimpleName();
            case -217060681:
               PlayerMoveC2SPacket var6 = (PlayerMoveC2SPacket)var1;
               return "move position="
                  + var6.changesPosition()
                  + " look="
                  + var6.changesLook()
                  + " xyz="
                  + var6.getX(Double.longBitsToDouble(Long.parseUnsignedLong("2j0b624s4sm60", 32) ^ 6231123783588927680L))
                  + ","
                  + var6.getY(Double.longBitsToDouble(Long.parseUnsignedLong("afbemt42lo1b3", 32) ^ -2858142092191070877L))
                  + ","
                  + var6.getZ(Double.NaN)
                  + " yaw="
                  + var6.getYaw(Float.intBitsToFloat(2143289344))
                  + " pitch="
                  + var6.getPitch(Float.intBitsToFloat(2143289344))
                  + " ground="
                  + var6.isOnGround();
            case -217060680:
               if (!(var1 instanceof PlayerInputC2SPacket)) {
                  var4 = -1302624656;
                  var4 = bj.x(var4, -1290991938);
               } else {
                  var4 = (-323438888 / (11) ^ -576020298) / (14)
                     ^ -242918268;
               }
               break;
            case -217060679:
               PlayerInteractBlockC2SPacket var5 = (PlayerInteractBlockC2SPacket)var1;
               BlockHitResult var3 = var5.getBlockHitResult();
               this.d(var3.getBlockPos());
               this.d(var3.getBlockPos().offset(var3.getSide()));
               return "interact sequence=" + var5.getSequence() + " hand=" + var5.getHand() + " clicked=" + var3.getBlockPos() + " face=" + var3.getSide() + " cursor=" + var3.getPos();
            case -217060678:
               if (var1 instanceof ClientTickEndC2SPacket) {
                  var4 = Math.max(
                        Math.max((1100710217) / (14), 1384010835),
                        1887143906
                     )
                     + (-2104204580);
               } else {
                  var4 = 1938247570;
                  var4 = bj.u(var4, -675426262);
               }
               break;
            case -217060676:
               return null;
            case -217060675:
               if (var1 instanceof CommonPongC2SPacket) {
                  var4 = -323438888;
                  var4 = bj.z(var4, 1179087503);
               } else {
                  var4 = -1510433629;
                  var4 = bj.y(var4, -1822796589);
               }
               break;
            case -217060674:
               return "tick-end";
            case -217060673:
               if (var1 instanceof PlayerInteractBlockC2SPacket) {
                  var4 = 1615691891 + -1832752570;
               } else {
                  var4 = (-2101420495) / (16) + 955471967 + -1041193871;
               }
               break;
            case -217060672:
               cg.p(0);
               aC.a();
            case -217060677:
               UpdateSelectedSlotC2SPacket var2 = (UpdateSelectedSlotC2SPacket)var1;
               return "slot=" + var2.getSelectedSlot();
            case -217060671:
               if (!(var1 instanceof HandSwingC2SPacket)) {
                  var4 = (1267419705 / 16 - (-1555676002)) * 1874548073
                     + (-45658187);
               } else {
                  var4 = -323438888;
                  var4 = bj.v(var4, 566908992);
               }
               break;
            case -217060670:
               if (!(var1 instanceof PlayerInteractEntityC2SPacket)) {
                  var4 = -26213763;
                  var4 = bj.w(var4, -980288435);
               } else {
                  var4 = ((-323438888) / 11 ^ -576020298) / 14
                     ^ -242918268;
               }
               break;
            case -217060669:
               if (var1 instanceof PlayerActionC2SPacket) {
                  var4 = 740006732 * 938245603 + (-575595951);
               } else {
                  var4 = -585033973;
                  var4 = bj.t(var4, -1549946672);
               }
         }
      }
   }

   private void i(Packet<?> var1) {
      int var6 = Math.max((-1995441054) * (-2087998441) - 292043842, 1431820196)
         ^ -963515456;

      while (true) {
         switch (var6) {
            case -1815724959:
               this.k("IN_DISCONNECT", "reason-omitted-see-client-screen");
               this.n("disconnect-packet");
               var6 = ((1114331986) - -2072610600 ^ -1465571706)
                  + 1606646139
                  + (514915825);
               break;
            case -1815724958:
               PlayerActionResponseS2CPacket var4 = (PlayerActionResponseS2CPacket)var1;
               this.k("IN_SEQUENCE", "sequence=" + var4.sequence() + " not-placement-success");
               var6 = 1114331986;
               var6 = bj.aA(var6, 1763476118);
               break;
            case -1815724957:
               if (var1 instanceof DisconnectS2CPacket) {
                  var6 = -575186011;
                  var6 = bj.aE(var6, 1572770058);
               } else {
                  var6 = ((1114331986) - -2072610600 ^ -1465571706)
                     + (1606646139)
                     + 514915825;
               }
               break;
            case -1815724956:
            default:
               if (var1 instanceof BlockUpdateS2CPacket) {
                  var6 = Math.max(1766009575, -414916404)
                     + -934754387
                     - -1647987158;
               } else {
                  var6 = 2091181261;
                  var6 = bj.aw(var6, -2087337183);
               }
               break;
            case -1815724955:
               if (var1 instanceof PlayerPositionLookS2CPacket) {
                  var6 = -263628366;
                  var6 = bj.aC(var6, 121002115);
               } else {
                  var6 = -932030275;
                  var6 = bj.aB(var6, 2030828095);
               }
               break;
            case -1815724954:
               PlayerPositionLookS2CPacket var5 = (PlayerPositionLookS2CPacket)var1;
               this.k("IN_CORRECTION", "teleport=" + var5.teleportId() + " change=" + var5.change() + " relativeFlags=" + var5.relatives() + " raw-not-resolved");
               var6 = 1114331986;
               var6 = bj.aD(var6, -91146062);
               break;
            case -1815724953:
               return;
            case -1815724952:
               return;
            case -1815724951:
               if (var1 instanceof PlayerActionResponseS2CPacket) {
                  var6 = Math.max(
                        (-297057431) - 366599685 + (1104706347), -1366396505
                     )
                     ^ -1987060499;
               } else {
                  var6 = 2125683145;
                  var6 = bj.az(var6, 120379891);
               }
               break;
            case -1815724950:
               BlockUpdateS2CPacket var2 = (BlockUpdateS2CPacket)var1;
               this.j(var2.getPos(), var2.getState());
               var6 = 1114331986;
               var6 = bj.ax(var6, 660139488);
               break;
            case -1815724949:
               if (var1 instanceof ChunkDeltaUpdateS2CPacket) {
                  var6 = (Math.max((-1478067437) * 1693522405, 2132397908) ^ -1220489141)
                     - (1030939564)
                     + (148898041);
               } else {
                  var6 = -250051560;
                  var6 = bj.ay(var6, 1928897021);
               }
               break;
            case -1815724948:
               ChunkDeltaUpdateS2CPacket var3 = (ChunkDeltaUpdateS2CPacket)var1;
               var3.visitUpdates(this::j);
               var6 = ((1114331986) - -2072610600 ^ -1465571706)
                  + (1606646139)
                  + (514915825);
         }
      }
   }

   private synchronized void j(BlockPos var1, BlockState var2) {
      int var3 = 1452240567 * 525952713 * (1341632627) / (4)
         ^ -1273064946;

      while (true) {
         switch (var3) {
            case 1543626467:
               throw null;
            case 1543626468:
               this.k("IN_BLOCK", "target=" + var1 + " state=" + var2 + " before-world-apply");
               var3 = (-200282643) - (72586763) + 1816495875;
               break;
            case 1543626469:
               return;
            case 1543626470:
            default:
               if (this.i.containsKey(var1)) {
                  var3 = Math.max(-2089691238 / (12), -905518611)
                        * (1392840889)
                        / (7)
                     + 1584996206;
               } else {
                  var3 = -200282643;
                  var3 = bj.A(var3, 1540606903);
               }
         }
      }
   }

   private void k(String param1, String param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.IndexOutOfBoundsException: Index -1 out of bounds for length 0
      //   at java.base/jdk.internal.util.Preconditions.outOfBounds(Preconditions.java:100)
      //   at java.base/jdk.internal.util.Preconditions.outOfBoundsCheckIndex(Preconditions.java:106)
      //   at java.base/jdk.internal.util.Preconditions.checkIndex(Preconditions.java:302)
      //   at java.base/java.util.Objects.checkIndex(Objects.java:385)
      //   at java.base/java.util.ArrayList.remove(ArrayList.java:551)
      //   at org.jetbrains.java.decompiler.util.collections.ListStack.pop(ListStack.java:31)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.processBlock(ExprProcessor.java:576)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.processStatement(ExprProcessor.java:141)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:227)
      //
      // Bytecode:
      // 000: ldc_w 645666035
      // 003: i2l
      // 004: ldc_w -1456703505
      // 007: i2l
      // 008: lxor
      // 009: l2i
      // 00a: istore 9
      // 00c: iload 9
      // 00e: ldc2_w -230899797
      // 011: l2i
      // 012: ldc_w 1863843499
      // 015: ixor
      // 016: invokestatic com/nnpg/aliceclient/access/b/bj.s (II)I
      // 019: istore 9
      // 01b: goto 1b6
      // 01e: aload 0
      // 01f: getfield com/nnpg/aliceclient/access/b/gg.j Z
      // 022: ifeq 461
      // 025: goto 484
      // 028: return
      // 029: getstatic com/nnpg/aliceclient/access/b/cG.b Ljava/lang/ThreadLocal;
      // 02c: invokevirtual java/lang/ThreadLocal.get ()Ljava/lang/Object;
      // 02f: checkcast com/nnpg/aliceclient/access/b/wj
      // 032: astore 3
      // 033: aload 3
      // 034: ifnonnull 4b6
      // 037: goto 4db
      // 03a: getstatic com/nnpg/aliceclient/access/b/gg.u [Ljava/lang/String;
      // 03d: bipush 102
      // 03f: aaload
      // 040: goto 4f7
      // 043: new java/lang/StringBuilder
      // 046: dup
      // 047: invokespecial java/lang/StringBuilder.<init> ()V
      // 04a: aload 3
      // 04b: getfield com/nnpg/aliceclient/access/b/wj.a Lcom/nnpg/aliceclient/access/b/gg;
      // 04e: invokevirtual com/nnpg/aliceclient/access/b/gg.l ()Ljava/lang/String;
      // 051: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 054: getstatic com/nnpg/aliceclient/access/b/gg.u [Ljava/lang/String;
      // 057: bipush 101
      // 059: aaload
      // 05a: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 05d: aload 3
      // 05e: getfield com/nnpg/aliceclient/access/b/wj.c Ljava/lang/String;
      // 061: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 064: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 067: goto 518
      // 06a: astore 4
      // 06c: new java/lang/StringBuilder
      // 06f: dup
      // 070: invokespecial java/lang/StringBuilder.<init> ()V
      // 073: getstatic com/nnpg/aliceclient/access/b/gg.u [Ljava/lang/String;
      // 076: bipush 110
      // 078: aaload
      // 079: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 07c: aload 0
      // 07d: getfield com/nnpg/aliceclient/access/b/gg.k I
      // 080: invokevirtual java/lang/StringBuilder.append (I)Ljava/lang/StringBuilder;
      // 083: getstatic com/nnpg/aliceclient/access/b/gg.u [Ljava/lang/String;
      // 086: bipush 112
      // 088: aaload
      // 089: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 08c: invokestatic java/lang/Thread.currentThread ()Ljava/lang/Thread;
      // 08f: invokevirtual java/lang/Thread.getName ()Ljava/lang/String;
      // 092: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 095: getstatic com/nnpg/aliceclient/access/b/gg.u [Ljava/lang/String;
      // 098: bipush 108
      // 09a: aaload
      // 09b: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 09e: aload 4
      // 0a0: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 0a3: getstatic com/nnpg/aliceclient/access/b/gg.u [Ljava/lang/String;
      // 0a6: bipush 72
      // 0a8: aaload
      // 0a9: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 0ac: aload 2
      // 0ad: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 0b0: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 0b3: astore 5
      // 0b5: aload 0
      // 0b6: getfield com/nnpg/aliceclient/access/b/gg.a Lcom/nnpg/aliceclient/access/b/pe;
      // 0b9: aload 1
      // 0ba: aload 5
      // 0bc: invokevirtual com/nnpg/aliceclient/access/b/pe.a (Ljava/lang/String;Ljava/lang/String;)V
      // 0bf: aload 1
      // 0c0: getstatic com/nnpg/aliceclient/access/b/gg.u [Ljava/lang/String;
      // 0c3: bipush 109
      // 0c5: aaload
      // 0c6: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 0c9: ifeq 536
      // 0cc: goto 552
      // 0cf: aload 2
      // 0d0: getstatic com/nnpg/aliceclient/access/b/gg.u [Ljava/lang/String;
      // 0d3: bipush 100
      // 0d5: aaload
      // 0d6: invokevirtual java/lang/String.contains (Ljava/lang/CharSequence;)Z
      // 0d9: ifne 577
      // 0dc: goto 5bd
      // 0df: aload 2
      // 0e0: getstatic com/nnpg/aliceclient/access/b/gg.u [Ljava/lang/String;
      // 0e3: bipush 106
      // 0e5: aaload
      // 0e6: invokevirtual java/lang/String.contains (Ljava/lang/CharSequence;)Z
      // 0e9: ifeq 5ef
      // 0ec: goto 60b
      // 0ef: ldc2_w 1618421277
      // 0f2: l2i
      // 0f3: ldc_w 1618421276
      // 0f6: ixor
      // 0f7: goto 64f
      // 0fa: ldc_w 1458460109
      // 0fd: i2l
      // 0fe: ldc_w 1458460109
      // 101: i2l
      // 102: lxor
      // 103: l2i
      // 104: goto 693
      // 107: istore 6
      // 109: iload 6
      // 10b: ifeq 6b1
      // 10e: goto 6d2
      // 111: aload 0
      // 112: getfield com/nnpg/aliceclient/access/b/gg.q Ljava/util/Set;
      // 115: dup
      // 116: astore 7
      // 118: monitorenter
      // 119: goto 6ee
      // 11c: aload 0
      // 11d: getfield com/nnpg/aliceclient/access/b/gg.q Ljava/util/Set;
      // 120: invokeinterface java/util/Set.size ()I 1
      // 125: ldc_w -559581595
      // 128: i2l
      // 129: ldc_w -559581599
      // 12c: i2l
      // 12d: lxor
      // 12e: l2i
      // 12f: if_icmpge 727
      // 132: goto 745
      // 135: aload 0
      // 136: getfield com/nnpg/aliceclient/access/b/gg.q Ljava/util/Set;
      // 139: aload 2
      // 13a: invokeinterface java/util/Set.add (Ljava/lang/Object;)Z 2
      // 13f: ifeq 768
      // 142: goto 79d
      // 145: aload 0
      // 146: getfield com/nnpg/aliceclient/access/b/gg.a Lcom/nnpg/aliceclient/access/b/pe;
      // 149: aload 1
      // 14a: aload 5
      // 14c: invokevirtual com/nnpg/aliceclient/access/b/pe.b (Ljava/lang/String;Ljava/lang/String;)V
      // 14f: goto 7d6
      // 152: aload 7
      // 154: monitorexit
      // 155: goto 808
      // 158: goto 834
      // 15b: astore 8
      // 15d: aload 7
      // 15f: monitorexit
      // 160: goto 869
      // 163: aload 8
      // 165: athrow
      // 166: goto 889
      // 169: aload 1
      // 16a: getstatic com/nnpg/aliceclient/access/b/gg.u [Ljava/lang/String;
      // 16d: bipush 103
      // 16f: aaload
      // 170: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 173: ifne 8b5
      // 176: goto 8dc
      // 179: aload 1
      // 17a: getstatic com/nnpg/aliceclient/access/b/gg.u [Ljava/lang/String;
      // 17d: bipush 10
      // 17f: aaload
      // 180: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 183: ifne 903
      // 186: goto 92d
      // 189: aload 1
      // 18a: getstatic com/nnpg/aliceclient/access/b/gg.u [Ljava/lang/String;
      // 18d: bipush 111
      // 18f: aaload
      // 190: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 193: ifne 973
      // 196: goto 991
      // 199: aload 1
      // 19a: getstatic com/nnpg/aliceclient/access/b/gg.u [Ljava/lang/String;
      // 19d: bipush 1
      // 19e: aaload
      // 19f: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 1a2: ifeq 9aa
      // 1a5: goto 9c8
      // 1a8: aload 0
      // 1a9: getfield com/nnpg/aliceclient/access/b/gg.a Lcom/nnpg/aliceclient/access/b/pe;
      // 1ac: aload 1
      // 1ad: aload 5
      // 1af: invokevirtual com/nnpg/aliceclient/access/b/pe.b (Ljava/lang/String;Ljava/lang/String;)V
      // 1b2: goto 9e1
      // 1b5: return
      // 1b6: iload 9
      // 1b8: tableswitch -410 342912682 342912685 -399 -410 284 -400
      // 1d8: iload 9
      // 1da: tableswitch -416 318241955 318241957 -407 -416 307
      // 1f4: iload 9
      // 1f6: tableswitch -396 -1503301138 -1503301137 280 -396
      // 20c: iload 9
      // 20e: tableswitch -319 162490533 162490537 -287 430 -276 -303 -319
      // 230: iload 9
      // 232: tableswitch -299 -1131336619 -1131336618 503 -299
      // 248: iload 9
      // 24a: tableswitch -313 -36559020 -36559013 -162 525 -225 -209 -193 -149 -177 -313
      // 278: iload 9
      // 27a: tableswitch -350 1064362888 1064362894 -296 147 -350 -325 -309 -276 -290
      // 2a4: iload 9
      // 2a6: tableswitch -331 -1903416653 -1903416652 -331 436
      // 2bc: iload 9
      // 2be: tableswitch -347 -1865041704 -1865041703 -347 416
      // 2d4: nop
      // 2d5: bipush 2
      // 2d6: ldc_w -929049215
      // 2d9: i2l
      // 2da: ldc_w -929049216
      // 2dd: i2l
      // 2de: lxor
      // 2df: l2i
      // 2e0: ldc2_w 766871594
      // 2e3: l2i
      // 2e4: ldc_w -766871596
      // 2e7: ixor
      // 2e8: ldc_w -308215411
      // 2eb: i2l
      // 2ec: ldc_w 308215410
      // 2ef: i2l
      // 2f0: lxor
      // 2f1: l2i
      // 2f2: invokestatic com/nnpg/aliceclient/access/b/iD.c (IZII)I
      // 2f5: pop
      // 2f6: ldc2_w 873093082
      // 2f9: l2i
      // 2fa: ldc_w -873093083
      // 2fd: ixor
      // 2fe: ldc2_w 1692384702
      // 301: l2i
      // 302: ldc_w 1692384700
      // 305: ixor
      // 306: invokestatic com/nnpg/aliceclient/access/b/G.q (II)I
      // 309: pop
      // 30a: goto 029
      // 30d: return
      // 30e: nop
      // 30f: ldc2_w -1823630691
      // 312: l2i
      // 313: ldc_w -1823630689
      // 316: ixor
      // 317: ldc_w -1757539893
      // 31a: i2l
      // 31b: ldc_w -1757539877
      // 31e: i2l
      // 31f: lxor
      // 320: l2i
      // 321: ldc2_w 754047958
      // 324: l2i
      // 325: ldc_w 754047964
      // 328: ixor
      // 329: bipush 2
      // 32a: ldc_w -1587663135
      // 32d: i2l
      // 32e: ldc_w -1587663136
      // 331: i2l
      // 332: lxor
      // 333: l2i
      // 334: ldc2_w -1569164617
      // 337: l2i
      // 338: ldc_w 1569164616
      // 33b: ixor
      // 33c: ldc2_w -2052065172
      // 33f: l2i
      // 340: ldc_w -2052065172
      // 343: ixor
      // 344: ldc_w 154501698
      // 347: i2l
      // 348: ldc_w 154501696
      // 34b: i2l
      // 34c: lxor
      // 34d: l2i
      // 34e: ldc_w -845239778
      // 351: i2l
      // 352: ldc_w -845239818
      // 355: i2l
      // 356: lxor
      // 357: l2i
      // 358: ldc_w 2126518230
      // 35b: i2l
      // 35c: ldc_w 2126518230
      // 35f: i2l
      // 360: lxor
      // 361: l2i
      // 362: ldc2_w -1560346318
      // 365: l2i
      // 366: ldc_w -1560346310
      // 369: ixor
      // 36a: invokestatic com/nnpg/aliceclient/access/b/ai.i (IIIIZIZIIZI)[I
      // 36d: pop
      // 36e: ldc_w -1999665991
      // 371: i2l
      // 372: ldc_w -1999665992
      // 375: i2l
      // 376: lxor
      // 377: l2i
      // 378: ldc2_w 816202462
      // 37b: l2i
      // 37c: ldc_w 816202460
      // 37f: ixor
      // 380: ldc_w -707680453
      // 383: i2l
      // 384: ldc_w -707678877
      // 387: i2l
      // 388: lxor
      // 389: l2i
      // 38a: ldc2_w 1108274440
      // 38d: l2i
      // 38e: ldc_w 1108274455
      // 391: ixor
      // 392: ldc2_w -367931022
      // 395: l2i
      // 396: ldc_w -367931021
      // 399: ixor
      // 39a: invokestatic com/nnpg/aliceclient/access/b/dz.n (IIIII)J
      // 39d: pop2
      // 39e: ldc_w 1705770624
      // 3a1: i2l
      // 3a2: ldc_w -1770653071
      // 3a5: i2l
      // 3a6: lxor
      // 3a7: l2i
      // 3a8: istore 9
      // 3aa: iload 9
      // 3ac: ldc2_w 1755596760
      // 3af: l2i
      // 3b0: ldc_w -1700683060
      // 3b3: ixor
      // 3b4: invokestatic com/nnpg/aliceclient/access/b/bj.e (II)I
      // 3b7: istore 9
      // 3b9: goto 1f4
      // 3bc: ldc_w -576840697
      // 3bf: i2l
      // 3c0: ldc_w 576840703
      // 3c3: i2l
      // 3c4: lxor
      // 3c5: l2i
      // 3c6: getstatic com/nnpg/aliceclient/access/b/gg.u [Ljava/lang/String;
      // 3c9: bipush 107
      // 3cb: aaload
      // 3cc: bipush 32
      // 3ce: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 3d1: ldc2_w -8584599577198528331
      // 3d4: lxor
      // 3d5: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 3d8: ldc_w -1858685480
      // 3db: i2l
      // 3dc: ldc_w -1858685392
      // 3df: i2l
      // 3e0: lxor
      // 3e1: l2i
      // 3e2: ldc_w -2132168107
      // 3e5: i2l
      // 3e6: ldc_w -2132168105
      // 3e9: i2l
      // 3ea: lxor
      // 3eb: l2i
      // 3ec: ldc_w 1680270865
      // 3ef: i2l
      // 3f0: ldc_w 1680270867
      // 3f3: i2l
      // 3f4: lxor
      // 3f5: l2i
      // 3f6: invokestatic com/nnpg/aliceclient/access/b/kx.p (IDIII)I
      // 3f9: pop
      // 3fa: getstatic com/nnpg/aliceclient/access/b/gg.u [Ljava/lang/String;
      // 3fd: bipush 104
      // 3ff: aaload
      // 400: bipush 32
      // 402: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 405: ldc2_w 7745458181425434941
      // 408: lxor
      // 409: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 40c: ldc2_w -1845527906
      // 40f: l2i
      // 410: ldc_w -1845527906
      // 413: ixor
      // 414: ldc2_w -1079090333
      // 417: l2i
      // 418: ldc_w -1079090334
      // 41b: ixor
      // 41c: ldc2_w 1504922955
      // 41f: l2i
      // 420: ldc_w 1504922954
      // 423: ixor
      // 424: invokestatic com/nnpg/aliceclient/access/b/ei.g (DZZZ)D
      // 427: pop2
      // 428: return
      // 429: nop
      // 42a: ldc_w -977836876
      // 42d: i2l
      // 42e: ldc_w -977836873
      // 431: i2l
      // 432: lxor
      // 433: l2i
      // 434: ldc_w 2126034972
      // 437: i2l
      // 438: ldc_w -2126034973
      // 43b: i2l
      // 43c: lxor
      // 43d: l2i
      // 43e: getstatic com/nnpg/aliceclient/access/b/gg.u [Ljava/lang/String;
      // 441: bipush 105
      // 443: aaload
      // 444: bipush 32
      // 446: invokestatic java/lang/Long.parseUnsignedLong (Ljava/lang/String;I)J
      // 449: ldc2_w 1642303304385215365
      // 44c: lxor
      // 44d: invokestatic java/lang/Double.longBitsToDouble (J)D
      // 450: invokestatic com/nnpg/aliceclient/access/b/sO.c (IID)Ljava/lang/Double;
      // 453: pop
      // 454: goto 107
      // 457: nop
      // 458: aconst_null
      // 459: athrow
      // 45a: nop
      // 45b: pop
      // 45c: aconst_null
      // 45d: athrow
      // 45e: nop
      // 45f: aconst_null
      // 460: athrow
      // 461: ldc_w -1554810814
      // 464: i2l
      // 465: ldc_w 1755113724
      // 468: i2l
      // 469: lxor
      // 46a: l2i
      // 46b: ldc2_w 335120955
      // 46e: l2i
      // 46f: ldc_w -517038511
      // 472: ixor
      // 473: ixor
      // 474: ldc_w -841790699
      // 477: i2l
      // 478: ldc_w 377791171
      // 47b: i2l
      // 47c: lxor
      // 47d: l2i
      // 47e: iadd
      // 47f: istore 9
      // 481: goto 1b6
      // 484: ldc_w 39359180
      // 487: i2l
      // 488: ldc_w 1441833745
      // 48b: i2l
      // 48c: lxor
      // 48d: l2i
      // 48e: ldc_w -1855977139
      // 491: i2l
      // 492: ldc_w -1449319638
      // 495: i2l
      // 496: lxor
      // 497: l2i
      // 498: iadd
      // 499: ldc2_w -289220210
      // 49c: l2i
      // 49d: ldc_w -289220222
      // 4a0: ixor
      // 4a1: idiv
      // 4a2: ldc_w 662089122
      // 4a5: invokestatic java/lang/Math.max (II)I
      // 4a8: ldc2_w -1555565721
      // 4ab: l2i
      // 4ac: ldc_w 1337864812
      // 4af: ixor
      // 4b0: iadd
      // 4b1: istore 9
      // 4b3: goto 1b6
      // 4b6: ldc_w 2065155555
      // 4b9: i2l
      // 4ba: ldc_w 84639914
      // 4bd: i2l
      // 4be: lxor
      // 4bf: l2i
      // 4c0: ldc_w -220363193
      // 4c3: i2l
      // 4c4: ldc_w -471204793
      // 4c7: i2l
      // 4c8: lxor
      // 4c9: l2i
      // 4ca: invokestatic java/lang/Math.max (II)I
      // 4cd: ldc2_w -56595767
      // 4d0: l2i
      // 4d1: ldc_w -1752948113
      // 4d4: ixor
      // 4d5: isub
      // 4d6: istore 9
      // 4d8: goto 1d8
      // 4db: ldc2_w -501044538
      // 4de: l2i
      // 4df: ldc_w 1622173374
      // 4e2: ixor
      // 4e3: istore 9
      // 4e5: iload 9
      // 4e7: ldc2_w 355359813
      // 4ea: l2i
      // 4eb: ldc_w 415294395
      // 4ee: ixor
      // 4ef: invokestatic com/nnpg/aliceclient/access/b/bj.f (II)I
      // 4f2: istore 9
      // 4f4: goto 1d8
      // 4f7: ldc2_w 770139337
      // 4fa: l2i
      // 4fb: ldc_w -463984370
      // 4fe: ixor
      // 4ff: ldc2_w 284105596
      // 502: l2i
      // 503: ldc_w 284105588
      // 506: ixor
      // 507: idiv
      // 508: ldc_w 1850654717
      // 50b: i2l
      // 50c: ldc_w 823928747
      // 50f: i2l
      // 510: lxor
      // 511: l2i
      // 512: ixor
      // 513: istore 9
      // 515: goto 1f4
      // 518: ldc_w -918442410
      // 51b: i2l
      // 51c: ldc_w 16704401
      // 51f: i2l
      // 520: lxor
      // 521: l2i
      // 522: istore 9
      // 524: iload 9
      // 526: ldc2_w 2108946026
      // 529: l2i
      // 52a: ldc_w -1391147590
      // 52d: ixor
      // 52e: invokestatic com/nnpg/aliceclient/access/b/bj.g (II)I
      // 531: istore 9
      // 533: goto 1f4
      // 536: ldc2_w 759632333
      // 539: l2i
      // 53a: ldc_w -30026614
      // 53d: ixor
      // 53e: istore 9
      // 540: iload 9
      // 542: ldc2_w -1683235558
      // 545: l2i
      // 546: ldc_w -1750063142
      // 549: ixor
      // 54a: invokestatic com/nnpg/aliceclient/access/b/bj.h (II)I
      // 54d: istore 9
      // 54f: goto 20c
      // 552: ldc_w -199187485
      // 555: i2l
      // 556: ldc_w 1105843899
      // 559: i2l
      // 55a: lxor
      // 55b: l2i
      // 55c: ldc_w 539165326
      // 55f: i2l
      // 560: ldc_w -1074350167
      // 563: i2l
      // 564: lxor
      // 565: l2i
      // 566: invokestatic java/lang/Math.max (II)I
      // 569: ldc2_w 265598160
      // 56c: l2i
      // 56d: ldc_w -1280136927
      // 570: ixor
      // 571: ixor
      // 572: istore 9
      // 574: goto 20c
      // 577: ldc_w -2009013637
      // 57a: i2l
      // 57b: ldc_w -604264055
      // 57e: i2l
      // 57f: lxor
      // 580: l2i
      // 581: ldc_w 1075041421
      // 584: i2l
      // 585: ldc_w -862873761
      // 588: i2l
      // 589: lxor
      // 58a: l2i
      // 58b: iadd
      // 58c: ldc_w 971875759
      // 58f: i2l
      // 590: ldc_w 29455482
      // 593: i2l
      // 594: lxor
      // 595: l2i
      // 596: ixor
      // 597: ldc_w 148589257
      // 59a: i2l
      // 59b: ldc_w 1585808383
      // 59e: i2l
      // 59f: lxor
      // 5a0: l2i
      // 5a1: invokestatic java/lang/Math.max (II)I
      // 5a4: ldc2_w 1818336243
      // 5a7: l2i
      // 5a8: ldc_w -882058384
      // 5ab: ixor
      // 5ac: iadd
      // 5ad: ldc_w -223552598
      // 5b0: i2l
      // 5b1: ldc_w 17857214
      // 5b4: i2l
      // 5b5: lxor
      // 5b6: l2i
      // 5b7: isub
      // 5b8: istore 9
      // 5ba: goto 20c
      // 5bd: ldc_w -1564064524
      // 5c0: ldc2_w -239124405
      // 5c3: l2i
      // 5c4: ldc_w -239124408
      // 5c7: ixor
      // 5c8: idiv
      // 5c9: ldc_w -718923458
      // 5cc: i2l
      // 5cd: ldc_w 1324357949
      // 5d0: i2l
      // 5d1: lxor
      // 5d2: l2i
      // 5d3: invokestatic java/lang/Math.max (II)I
      // 5d6: ldc_w -138153864
      // 5d9: i2l
      // 5da: ldc_w -138153857
      // 5dd: i2l
      // 5de: lxor
      // 5df: l2i
      // 5e0: idiv
      // 5e1: ldc2_w 1700171719
      // 5e4: l2i
      // 5e5: ldc_w -1799966850
      // 5e8: ixor
      // 5e9: isub
      // 5ea: istore 9
      // 5ec: goto 20c
      // 5ef: ldc2_w 2130668588
      // 5f2: l2i
      // 5f3: ldc_w -1383224981
      // 5f6: ixor
      // 5f7: istore 9
      // 5f9: iload 9
      // 5fb: ldc2_w 1354246106
      // 5fe: l2i
      // 5ff: ldc_w 120368686
      // 602: ixor
      // 603: invokestatic com/nnpg/aliceclient/access/b/bj.i (II)I
      // 606: istore 9
      // 608: goto 20c
      // 60b: ldc_w 1853985064
      // 60e: i2l
      // 60f: ldc_w 1027267290
      // 612: i2l
      // 613: lxor
      // 614: l2i
      // 615: ldc_w -261785063
      // 618: i2l
      // 619: ldc_w 2095528395
      // 61c: i2l
      // 61d: lxor
      // 61e: l2i
      // 61f: iadd
      // 620: ldc2_w 933125611
      // 623: l2i
      // 624: ldc_w 263359550
      // 627: ixor
      // 628: ixor
      // 629: ldc2_w 2013893442
      // 62c: l2i
      // 62d: ldc_w 777476724
      // 630: ixor
      // 631: invokestatic java/lang/Math.max (II)I
      // 634: ldc_w -284710624
      // 637: i2l
      // 638: ldc_w 1208674723
      // 63b: i2l
      // 63c: lxor
      // 63d: l2i
      // 63e: iadd
      // 63f: ldc_w 1949116191
      // 642: i2l
      // 643: ldc_w -2020506101
      // 646: i2l
      // 647: lxor
      // 648: l2i
      // 649: isub
      // 64a: istore 9
      // 64c: goto 20c
      // 64f: ldc2_w -1095403659
      // 652: l2i
      // 653: ldc_w 2060944998
      // 656: ixor
      // 657: ldc_w 1190736527
      // 65a: i2l
      // 65b: ldc_w -347994759
      // 65e: i2l
      // 65f: lxor
      // 660: l2i
      // 661: ixor
      // 662: ldc2_w -109845877
      // 665: l2i
      // 666: ldc_w 1685095939
      // 669: ixor
      // 66a: ixor
      // 66b: ldc_w 9497070
      // 66e: i2l
      // 66f: ldc_w 9497086
      // 672: i2l
      // 673: lxor
      // 674: l2i
      // 675: idiv
      // 676: ldc_w -1770012
      // 679: i2l
      // 67a: ldc_w -137310319
      // 67d: i2l
      // 67e: lxor
      // 67f: l2i
      // 680: invokestatic java/lang/Math.max (II)I
      // 683: ldc_w 2020291644
      // 686: i2l
      // 687: ldc_w 868758051
      // 68a: i2l
      // 68b: lxor
      // 68c: l2i
      // 68d: isub
      // 68e: istore 9
      // 690: goto 230
      // 693: ldc2_w -614740545
      // 696: l2i
      // 697: ldc_w 523844780
      // 69a: ixor
      // 69b: istore 9
      // 69d: iload 9
      // 69f: ldc_w 87025512
      // 6a2: i2l
      // 6a3: ldc_w 1737786671
      // 6a6: i2l
      // 6a7: lxor
      // 6a8: l2i
      // 6a9: invokestatic com/nnpg/aliceclient/access/b/bj.j (II)I
      // 6ac: istore 9
      // 6ae: goto 230
      // 6b1: ldc_w 1586164633
      // 6b4: i2l
      // 6b5: ldc_w 1659059060
      // 6b8: i2l
      // 6b9: lxor
      // 6ba: l2i
      // 6bb: ldc2_w 280897559
      // 6be: l2i
      // 6bf: ldc_w 1145477977
      // 6c2: ixor
      // 6c3: ixor
      // 6c4: ldc2_w -2141116675
      // 6c7: l2i
      // 6c8: ldc_w 354520398
      // 6cb: ixor
      // 6cc: iadd
      // 6cd: istore 9
      // 6cf: goto 248
      // 6d2: ldc2_w -497580897
      // 6d5: l2i
      // 6d6: ldc_w 1821028237
      // 6d9: ixor
      // 6da: istore 9
      // 6dc: iload 9
      // 6de: ldc2_w -1461503484
      // 6e1: l2i
      // 6e2: ldc_w 252153606
      // 6e5: ixor
      // 6e6: invokestatic com/nnpg/aliceclient/access/b/bj.k (II)I
      // 6e9: istore 9
      // 6eb: goto 248
      // 6ee: ldc_w 350597206
      // 6f1: i2l
      // 6f2: ldc_w 121484846
      // 6f5: i2l
      // 6f6: lxor
      // 6f7: l2i
      // 6f8: ldc_w -1181628188
      // 6fb: i2l
      // 6fc: ldc_w 534878997
      // 6ff: i2l
      // 700: lxor
      // 701: l2i
      // 702: iadd
      // 703: ldc_w -168583772
      // 706: i2l
      // 707: ldc_w -168583763
      // 70a: i2l
      // 70b: lxor
      // 70c: l2i
      // 70d: idiv
      // 70e: ldc_w -1261714099
      // 711: i2l
      // 712: ldc_w -1261714109
      // 715: i2l
      // 716: lxor
      // 717: l2i
      // 718: idiv
      // 719: ldc2_w 966390117
      // 71c: l2i
      // 71d: ldc_w -107263759
      // 720: ixor
      // 721: ixor
      // 722: istore 9
      // 724: goto 278
      // 727: ldc_w 36137570
      // 72a: i2l
      // 72b: ldc_w -2120362289
      // 72e: i2l
      // 72f: lxor
      // 730: l2i
      // 731: istore 9
      // 733: iload 9
      // 735: ldc2_w -1692535031
      // 738: l2i
      // 739: ldc_w -988623189
      // 73c: ixor
      // 73d: invokestatic com/nnpg/aliceclient/access/b/bj.l (II)I
      // 740: istore 9
      // 742: goto 278
      // 745: ldc_w -614292315
      // 748: i2l
      // 749: ldc_w -1281789575
      // 74c: i2l
      // 74d: lxor
      // 74e: l2i
      // 74f: ldc2_w 1488872881
      // 752: l2i
      // 753: ldc_w 2143045155
      // 756: ixor
      // 757: iadd
      // 758: ldc_w -1590032688
      // 75b: i2l
      // 75c: ldc_w 297212981
      // 75f: i2l
      // 760: lxor
      // 761: l2i
      // 762: ixor
      // 763: istore 9
      // 765: goto 278
      // 768: ldc_w -1373813271
      // 76b: i2l
      // 76c: ldc_w 765983044
      // 76f: i2l
      // 770: lxor
      // 771: l2i
      // 772: ldc2_w -1884983213
      // 775: l2i
      // 776: ldc_w -1405315626
      // 779: ixor
      // 77a: imul
      // 77b: ldc2_w -1577937046
      // 77e: l2i
      // 77f: ldc_w -1577937044
      // 782: ixor
      // 783: idiv
      // 784: ldc2_w 505216978
      // 787: l2i
      // 788: ldc_w -1425818695
      // 78b: ixor
      // 78c: imul
      // 78d: ldc_w 160045425
      // 790: i2l
      // 791: ldc_w 968174446
      // 794: i2l
      // 795: lxor
      // 796: l2i
      // 797: iadd
      // 798: istore 9
      // 79a: goto 278
      // 79d: ldc2_w 1313942267
      // 7a0: l2i
      // 7a1: ldc_w 2083246922
      // 7a4: ixor
      // 7a5: ldc2_w 178379615
      // 7a8: l2i
      // 7a9: ldc_w 505796605
      // 7ac: ixor
      // 7ad: iadd
      // 7ae: ldc_w -979573780
      // 7b1: i2l
      // 7b2: ldc_w -979573785
      // 7b5: i2l
      // 7b6: lxor
      // 7b7: l2i
      // 7b8: idiv
      // 7b9: ldc_w 37509814
      // 7bc: i2l
      // 7bd: ldc_w 1412561742
      // 7c0: i2l
      // 7c1: lxor
      // 7c2: l2i
      // 7c3: isub
      // 7c4: ldc2_w -2117647819
      // 7c7: l2i
      // 7c8: ldc_w 309200336
      // 7cb: ixor
      // 7cc: isub
      // 7cd: ldc_w 600686347
      // 7d0: ixor
      // 7d1: istore 9
      // 7d3: goto 278
      // 7d6: ldc_w -2010322001
      // 7d9: i2l
      // 7da: ldc_w 194402050
      // 7dd: i2l
      // 7de: lxor
      // 7df: l2i
      // 7e0: ldc_w 597288325
      // 7e3: imul
      // 7e4: ldc2_w -1071628035
      // 7e7: l2i
      // 7e8: ldc_w -1071628037
      // 7eb: ixor
      // 7ec: idiv
      // 7ed: ldc_w -33447141
      // 7f0: i2l
      // 7f1: ldc_w 1260316528
      // 7f4: i2l
      // 7f5: lxor
      // 7f6: l2i
      // 7f7: imul
      // 7f8: ldc_w -437959608
      // 7fb: i2l
      // 7fc: ldc_w -707103145
      // 7ff: i2l
      // 800: lxor
      // 801: l2i
      // 802: iadd
      // 803: istore 9
      // 805: goto 278
      // 808: ldc_w -1164482007
      // 80b: i2l
      // 80c: ldc_w -150002420
      // 80f: i2l
      // 810: lxor
      // 811: l2i
      // 812: ldc2_w 402477713
      // 815: l2i
      // 816: ldc_w 2094318217
      // 819: ixor
      // 81a: iadd
      // 81b: ldc_w 868630046
      // 81e: i2l
      // 81f: ldc_w 1865693344
      // 822: i2l
      // 823: lxor
      // 824: l2i
      // 825: isub
      // 826: ldc2_w -2118412960
      // 829: l2i
      // 82a: ldc_w 1645911663
      // 82d: ixor
      // 82e: iadd
      // 82f: istore 9
      // 831: goto 278
      // 834: ldc2_w 1573010673
      // 837: l2i
      // 838: ldc_w 418917625
      // 83b: ixor
      // 83c: ldc_w -1348197747
      // 83f: i2l
      // 840: ldc_w 1014538782
      // 843: i2l
      // 844: lxor
      // 845: l2i
      // 846: ixor
      // 847: ldc2_w -1987872682
      // 84a: l2i
      // 84b: ldc_w -1096120039
      // 84e: ixor
      // 84f: imul
      // 850: ldc_w 1974935081
      // 853: i2l
      // 854: ldc_w 1690681112
      // 857: i2l
      // 858: lxor
      // 859: l2i
      // 85a: iadd
      // 85b: ldc2_w 1407082284
      // 85e: l2i
      // 85f: ldc_w -188541099
      // 862: ixor
      // 863: isub
      // 864: istore 9
      // 866: goto 278
      // 869: ldc_w 372150044
      // 86c: i2l
      // 86d: ldc_w 583120253
      // 870: i2l
      // 871: lxor
      // 872: l2i
      // 873: istore 9
      // 875: iload 9
      // 877: ldc_w 1677264915
      // 87a: i2l
      // 87b: ldc_w -1238860347
      // 87e: i2l
      // 87f: lxor
      // 880: l2i
      // 881: invokestatic com/nnpg/aliceclient/access/b/bj.m (II)I
      // 884: istore 9
      // 886: goto 2bc
      // 889: ldc2_w -634352879
      // 88c: l2i
      // 88d: ldc_w -440704042
      // 890: ixor
      // 891: ldc_w -510870980
      // 894: i2l
      // 895: ldc_w -1850739003
      // 898: i2l
      // 899: lxor
      // 89a: l2i
      // 89b: isub
      // 89c: ldc2_w -2028719255
      // 89f: l2i
      // 8a0: ldc_w 866690159
      // 8a3: ixor
      // 8a4: iadd
      // 8a5: ldc_w 909056911
      // 8a8: i2l
      // 8a9: ldc_w -1334046476
      // 8ac: i2l
      // 8ad: lxor
      // 8ae: l2i
      // 8af: isub
      // 8b0: istore 9
      // 8b2: goto 248
      // 8b5: ldc2_w 1739150931
      // 8b8: l2i
      // 8b9: ldc_w 1697825645
      // 8bc: ixor
      // 8bd: ldc_w 1955372412
      // 8c0: i2l
      // 8c1: ldc_w 1955372396
      // 8c4: i2l
      // 8c5: lxor
      // 8c6: l2i
      // 8c7: idiv
      // 8c8: ldc_w -582895653
      // 8cb: imul
      // 8cc: ldc_w -1243394739
      // 8cf: i2l
      // 8d0: ldc_w 462420704
      // 8d3: i2l
      // 8d4: lxor
      // 8d5: l2i
      // 8d6: isub
      // 8d7: istore 9
      // 8d9: goto 248
      // 8dc: ldc_w -738127386
      // 8df: i2l
      // 8e0: ldc_w 638262769
      // 8e3: i2l
      // 8e4: lxor
      // 8e5: l2i
      // 8e6: ldc_w -1523586898
      // 8e9: i2l
      // 8ea: ldc_w -370912896
      // 8ed: i2l
      // 8ee: lxor
      // 8ef: l2i
      // 8f0: isub
      // 8f1: ldc_w 480692704
      // 8f4: ixor
      // 8f5: ldc2_w -1859446997
      // 8f8: l2i
      // 8f9: ldc_w -715019403
      // 8fc: ixor
      // 8fd: ixor
      // 8fe: istore 9
      // 900: goto 248
      // 903: ldc2_w -349016059
      // 906: l2i
      // 907: ldc_w -374741701
      // 90a: ixor
      // 90b: ldc_w 239961108
      // 90e: i2l
      // 90f: ldc_w 239961092
      // 912: i2l
      // 913: lxor
      // 914: l2i
      // 915: idiv
      // 916: ldc2_w -1282909568
      // 919: l2i
      // 91a: ldc_w 1858727259
      // 91d: ixor
      // 91e: imul
      // 91f: ldc2_w -1540723308
      // 922: l2i
      // 923: ldc_w 172415545
      // 926: ixor
      // 927: isub
      // 928: istore 9
      // 92a: goto 248
      // 92d: ldc2_w 1628371535
      // 930: l2i
      // 931: ldc_w -595675094
      // 934: ixor
      // 935: ldc_w 1862199473
      // 938: i2l
      // 939: ldc_w -1200620976
      // 93c: i2l
      // 93d: lxor
      // 93e: l2i
      // 93f: invokestatic java/lang/Math.max (II)I
      // 942: ldc_w 465225702
      // 945: i2l
      // 946: ldc_w 450546660
      // 949: i2l
      // 94a: lxor
      // 94b: l2i
      // 94c: iadd
      // 94d: ldc_w 168045289
      // 950: i2l
      // 951: ldc_w -725466911
      // 954: i2l
      // 955: lxor
      // 956: l2i
      // 957: ixor
      // 958: ldc_w -1085952599
      // 95b: i2l
      // 95c: ldc_w -1594086844
      // 95f: i2l
      // 960: lxor
      // 961: l2i
      // 962: invokestatic java/lang/Math.max (II)I
      // 965: ldc2_w 1499157652
      // 968: l2i
      // 969: ldc_w -2025600001
      // 96c: ixor
      // 96d: iadd
      // 96e: istore 9
      // 970: goto 248
      // 973: ldc2_w -1230807629
      // 976: l2i
      // 977: ldc_w -1271347059
      // 97a: ixor
      // 97b: istore 9
      // 97d: iload 9
      // 97f: ldc_w -368568805
      // 982: i2l
      // 983: ldc_w -1829060694
      // 986: i2l
      // 987: lxor
      // 988: l2i
      // 989: invokestatic com/nnpg/aliceclient/access/b/bj.n (II)I
      // 98c: istore 9
      // 98e: goto 248
      // 991: ldc_w -1545611066
      // 994: istore 9
      // 996: iload 9
      // 998: ldc_w 782579069
      // 99b: i2l
      // 99c: ldc_w 1120867545
      // 99f: i2l
      // 9a0: lxor
      // 9a1: l2i
      // 9a2: invokestatic com/nnpg/aliceclient/access/b/bj.o (II)I
      // 9a5: istore 9
      // 9a7: goto 248
      // 9aa: ldc_w 1665671920
      // 9ad: i2l
      // 9ae: ldc_w 1556335159
      // 9b1: i2l
      // 9b2: lxor
      // 9b3: l2i
      // 9b4: istore 9
      // 9b6: iload 9
      // 9b8: ldc2_w 2099658101
      // 9bb: l2i
      // 9bc: ldc_w 1274392852
      // 9bf: ixor
      // 9c0: invokestatic com/nnpg/aliceclient/access/b/bj.p (II)I
      // 9c3: istore 9
      // 9c5: goto 248
      // 9c8: ldc_w -78424263
      // 9cb: i2l
      // 9cc: ldc_w -104283641
      // 9cf: i2l
      // 9d0: lxor
      // 9d1: l2i
      // 9d2: istore 9
      // 9d4: iload 9
      // 9d6: ldc_w 473827383
      // 9d9: invokestatic com/nnpg/aliceclient/access/b/bj.q (II)I
      // 9dc: istore 9
      // 9de: goto 248
      // 9e1: ldc_w 1120149176
      // 9e4: i2l
      // 9e5: ldc_w 2102392447
      // 9e8: i2l
      // 9e9: lxor
      // 9ea: l2i
      // 9eb: istore 9
      // 9ed: iload 9
      // 9ef: ldc2_w -750045319
      // 9f2: l2i
      // 9f3: ldc_w 983826985
      // 9f6: ixor
      // 9f7: invokestatic com/nnpg/aliceclient/access/b/bj.r (II)I
      // 9fa: istore 9
      // 9fc: goto 248
      // 9ff: ldc_w 1067519211
      // a02: i2l
      // a03: ldc_w 1489584992
      // a06: i2l
      // a07: lxor
      // a08: l2i
      // a09: ldc_w -1684404667
      // a0c: i2l
      // a0d: ldc_w 2123381686
      // a10: i2l
      // a11: lxor
      // a12: l2i
      // a13: imul
      // a14: ldc_w 769318498
      // a17: i2l
      // a18: ldc_w 1331682014
      // a1b: i2l
      // a1c: lxor
      // a1d: l2i
      // a1e: invokestatic java/lang/Math.max (II)I
      // a21: ldc2_w -1320484061
      // a24: l2i
      // a25: ldc_w 1369217664
      // a28: ixor
      // a29: isub
      // a2a: ldc2_w -2053642110
      // a2d: l2i
      // a2e: ldc_w -27249334
      // a31: ixor
      // a32: isub
      // a33: ldc2_w 1646059795
      // a36: l2i
      // a37: ldc_w -200875226
      // a3a: ixor
      // a3b: ixor
      // a3c: istore 9
      // a3e: goto 2a4
      // try (127 -> 153): 1215 null
      // try (154 -> 158): 1215 null
   }

   private String l() {
      return this.t.f;
   }

   private synchronized void m() {
      int var1 = (-1764418374) / 13 + (-1896033010) - -1845878393;

      while (true) {
         switch (var1) {
            case -185879108:
               return;
            case -185879107:
            default:
               if (!this.j) {
                  var1 = 1436262922;
                  var1 = bj.b(var1, -588902443);
               } else {
                  var1 = 49869482;
                  var1 = bj.a(var1, -1564800220);
               }
               break;
            case -185879106:
               this.s = cG.e.schedule(() -> this.n("deactivate-tail"), Long.parseUnsignedLong("ajpiv64pj969v", 32) ^ -6204166771739158211L, TimeUnit.SECONDS);
               var1 = 49869482;
               var1 = bj.d(var1, 217603995);
               break;
            case -185879105:
               lN.c(
                  Double.longBitsToDouble(Long.parseUnsignedLong("dc7b5ogrsts2m", 32) ^ -7621949000923549610L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("82r9mlblu9esp", 32) ^ -4508887544198022247L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("dkea55kje4d9t", 32) ^ 7334469528377767229L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("84grb54umr0tk", 32) ^ 4446015082013230004L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("cvdr5pi4q7m92", 32) ^ 8095050784378706210L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("p3msbk8tmvmj", 32) ^ 904902867437715155L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("393mdc9i3jo25", 32) ^ -8399550432527392699L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("b6nq3aj29mfff", 32) ^ -909934568350728721L)
               );
               var1 = Math.max(Math.max(312067108, -85000025), -538174034)
                  ^ -1966866657;
               break;
            case -185879104:
               if (this.s == null) {
                  var1 = -382369629;
                  var1 = bj.c(var1, -792244084);
               } else {
                  var1 = ((49869482) - 634120977) * -323883439
                     - -1117733399
                     + -560113255
                     + -1365871453;
               }
         }
      }
   }

   private synchronized void n(String var1) {
      int var3 = 1205719916;
      var3 = bj.aQ(var3, 2145654187);

      while (true) {
         switch (var3) {
            case -1063985126:
               this.g("capture-end");
               String var2 = this.a.c(var1);
               this.j = (boolean)(1);
               if (this.r != null) {
                  var3 = (-278140295 / (5) - (-1541792390)) * -1340239005
                     ^ 32744576;
               } else {
                  var3 = -905448672;
                  var3 = bj.aM(var3, -1285297365);
               }

               while (true) {
                  switch (var3) {
                     case 1647741407:
                        cG.a.execute(this::o);
                        cG.e.execute(() -> {
                           try {
                              Files.createDirectories(this.e.getParent());
                              Files.writeString(this.e, var2, StandardCharsets.UTF_8);
                              if (this.t.h == null) {
                                 this.t.i = "saved:" + this.e.getFileName();
                              }
                           } catch (Exception var6x) {
                              if (this.t.h == null) {
                                 this.t.i = "write-error:" + var6x.getClass().getSimpleName();
                              }
                           } finally {
                              cG.d.release();
                           }
                        });
                        return;
                     case 1647741409:
                     default:
                        this.r.cancel((boolean)((int)465387558L ^ true));
                        var3 = -905448672;
                        var3 = bj.aN(var3, -72070093);
                        break;
                     case 1647741410:
                        ei.a();
                     case 1647741408:
                        this.s.cancel((boolean)((int)791056944L ^ true));
                        var3 = -2006427159 + (2122272712) ^ 1691426898;
                        break;
                     case 1647741411:
                        if (this.t.h == this) {
                           var3 = 933143012;
                           var3 = bj.aP(var3, 1472209330);
                        } else {
                           var3 = -1778087874;
                           var3 = bj.aO(var3, -345979322);
                        }
                        break;
                     case 1647741412:
                        if (this.s != null) {
                           var3 = 1504450097 ^ 689630715 ^ 310407722;
                        } else {
                           var3 = -2006427159 + (2122272712) ^ 1691426898;
                        }
                        break;
                     case 1647741413:
                        this.t.h = null;
                        var3 = ((-1778087874) - (987107617) ^ -1629239248)
                              * (-139264827)
                           + 1248337982;
                  }
               }
            case -1063985125:
            default:
               if (this.j) {
                  var3 = ((-1665989897) + 1283766022 ^ -89927598) * 718057145
                     + -1594663040
                     - (-739782437);
               } else {
                  var3 = 367312587;
                  var3 = bj.aL(var3, 2132855145);
               }
               break;
            case -1063985124:
               return;
            case -1063985123:
               oX.A(1, 1);
               var3 = -560966902;
               var3 = bj.aK(var3, -2057824422);
         }
      }
   }

   private void o() {
      int var3 = Math.max(
            (656443467) + (1957057106) + 1449626246 - (1941826938),
            -1928965090
         )
         ^ -929159050;

      while (true) {
         switch (var3) {
            case -1225891874:
               lN.e(1, 2);
               var3 = ((756210988) + -112093659 ^ -980599389) + (-1550605687);
               break;
            case -1225891873:
            default:
               Iterator var1 = this.f.iterator();
               var3 = Math.max(-1550448978, 1405674630) - (1094182241)
                  ^ 208852518;

               while (true) {
                  switch (var3) {
                     case 518138114:
                        return;
                     case 518138115:
                     default:
                        if (var1.hasNext()) {
                           var3 = 1739580768;
                           var3 = bj.C(var3, 1147263683);
                        } else {
                           var3 = -1771035501;
                           var3 = bj.B(var3, 1603914281);
                        }
                        break;
                     case 518138116:
                        IListener var2 = (IListener)var1.next();
                        AliceClient.EVENT_BUS.unsubscribe(var2);
                        var3 = -1550448978;
                        var3 = bj.D(var3, -135137317);
                        break;
                     case 518138117:
                        return;
                  }
               }
         }
      }
   }

}
