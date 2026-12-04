package com.nnpg.aliceclient.modules;

import com.nnpg.aliceclient.AliceClient;
import com.nnpg.aliceclient.access.b.eU;
import com.nnpg.aliceclient.access.b.op;
import com.nnpg.aliceclient.access.b.tS;
import com.nnpg.aliceclient.access.b.w;
import com.nnpg.aliceclient.bridge.port18.GrimExperimentalContract;
import com.nnpg.aliceclient.bridge.port18.KillAuraSharedMath;
import com.nnpg.aliceclient.core.event.IListener;
import com.nnpg.aliceclient.core.event.events.DoAttackEvent;
import com.nnpg.aliceclient.core.event.events.DoItemUseEvent;
import com.nnpg.aliceclient.core.event.events.GameJoinedEvent;
import com.nnpg.aliceclient.core.event.events.GameLeftEvent;
import com.nnpg.aliceclient.core.event.events.PacketEvent;
import com.nnpg.aliceclient.core.event.events.SendMovementPacketsEvent;
import com.nnpg.aliceclient.core.event.events.StartBreakingBlockEvent;
import com.nnpg.aliceclient.core.event.events.TickEvent;
import com.nnpg.aliceclient.utils.DamageUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import net.minecraft.client.MinecraftClient;
import net.minecraft.item.BlockItem;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.network.packet.c2s.play.ClickSlotC2SPacket;
import net.minecraft.network.packet.c2s.play.ClientCommandC2SPacket;
import net.minecraft.network.packet.c2s.play.ClientStatusC2SPacket;
import net.minecraft.network.packet.c2s.play.ClientTickEndC2SPacket;
import net.minecraft.network.packet.c2s.play.HandSwingC2SPacket;
import net.minecraft.network.packet.c2s.play.PickItemFromBlockC2SPacket;
import net.minecraft.network.packet.c2s.play.PickItemFromEntityC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerActionC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerInteractBlockC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerInteractEntityC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerInteractItemC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket;
import net.minecraft.network.packet.c2s.play.UpdateSelectedSlotC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerActionC2SPacket.Action;
import net.minecraft.network.packet.s2c.play.UpdateSelectedSlotS2CPacket;
import net.minecraft.util.Hand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
public final class GrimCombatCoordinator {
   private static final int FIRST_PRIORITY = 1000000;
   private static final int LAST_PRIORITY = -1000000;
   private static final int EVENT_TICK_PRE_EARLY = 0;
   private static final int EVENT_TICK_PRE_LATE = 1;
   private static final int EVENT_PACKET_SEND = 2;
   private static final int EVENT_PACKET_SENT = 3;
   private static final int EVENT_PACKET_RECEIVE = 4;
   private static final int EVENT_MOVEMENT_POST = 5;
   private static final int EVENT_ATTACK = 6;
   private static final int EVENT_USE = 7;
   private static final int EVENT_BREAK = 8;
   private static final int EVENT_JOIN = 9;
   private static final int EVENT_LEFT = 10;
   private static final GrimCombatCoordinator INSTANCE = new GrimCombatCoordinator();
   private static final ThreadLocal<GrimCombatCoordinator.MiningPacketPass> ACTIVE_MINING_PACKET_PASS = new ThreadLocal<>();
   private static final ThreadLocal<GrimCombatCoordinator.PlacementPass> PRIORITY_PLACEMENT_PASS = new ThreadLocal<>();
   private static final ThreadLocal<GrimCombatCoordinator.UtilityBurstPass> UTILITY_BURST_PASS = new ThreadLocal<>();
   private final MinecraftClient mc = MinecraftClient.getInstance();
   private final List<GrimCombatCoordinator.Participant> activeParticipants = new ArrayList<>(2);
   private final Map<GrimCombatCoordinator.Participant, Object> activationGenerations = new IdentityHashMap<>();
   private final List<GrimCombatCoordinator.DetachingParticipant> detachingParticipants = new ArrayList<>(2);
   private final IListener[] listeners = new IListener[]{
      new GrimCombatCoordinator.CoordinatorListener(TickEvent.Pre.class, 1000000, 0),
      new GrimCombatCoordinator.CoordinatorListener(TickEvent.Pre.class, -1000000, 1),
      new GrimCombatCoordinator.CoordinatorListener(PacketEvent.Send.class, 1000000, 2),
      new GrimCombatCoordinator.CoordinatorListener(PacketEvent.Sent.class, -1000000, 3),
      new GrimCombatCoordinator.CoordinatorListener(PacketEvent.Receive.class, -1000000, 4),
      new GrimCombatCoordinator.CoordinatorListener(SendMovementPacketsEvent.Post.class, -1000000, 5),
      new GrimCombatCoordinator.CoordinatorListener(DoAttackEvent.class, 1000000, 6),
      new GrimCombatCoordinator.CoordinatorListener(DoItemUseEvent.class, 1000000, 7),
      new GrimCombatCoordinator.CoordinatorListener(StartBreakingBlockEvent.class, 1000000, 8),
      new GrimCombatCoordinator.CoordinatorListener(GameJoinedEvent.class, 1000000, 9),
      new GrimCombatCoordinator.CoordinatorListener(GameLeftEvent.class, 1000000, 10)
   };
   private boolean installed;
   private GrimCombatCoordinator.MiningParticipant miningToolOwner;
   private GrimCombatCoordinator.MiningParticipant miningPausedFor;
   private Object miningPausedGeneration;
   private Object miningToolActivationGeneration;
   private int miningToolSlot = -1;
   private int miningVisibleSlot = -1;
   private ItemStack miningToolStack;
   private long miningHoldDeadline;
   private long miningRestoreDeadline;
   private long miningEpoch;
   private long miningLeaseGeneration;
   private GrimCombatCoordinator.MiningCleanup miningCleanup;
   private GrimCombatCoordinator.Participant executingParticipant;
   private GrimCombatCoordinator.Participant selectedParticipantThisTick;
   private GrimCombatCoordinator.Participant actionOwnerThisEpoch;
   private GrimCombatCoordinator.Participant exclusiveCombatOwner;
   private long exclusiveCombatGeneration;
   private Object exclusiveCombatWorld;
   private Object exclusiveCombatPlayer;
   private GrimCombatCoordinator.Participant silentSlotOwner;
   private GrimCombatCoordinator.Participant silentLeaseOwner;
   private int silentLeaseSlot = -1;
   private GrimCombatCoordinator.Participant lookOwner;
   private boolean managedSlotSend;
   private boolean ownsSilentSlot;
   private boolean pendingSlotRestore;
   private boolean pendingLookRestore;
   private boolean allowPendingItemUse;
   private boolean actionTakenThisEpoch;
   private int sentActionCount;
   private int sentClickSlotCount;
   private int sentUtilityItemCount;
   private boolean externalEpochReserved;
   private boolean packetWindowClean;
   private boolean tickEndSeen;
   private boolean movementSentSinceTickEnd;
   private boolean packetOrderConflictAfterMovement;
   private boolean sendingEarlyEmergencyTickEnd;
   private boolean earlyEmergencyTickEndSent;
   private boolean suppressNextVanillaTickEnd;
   private volatile boolean emergencyOffhandCorrectionPending;
   private volatile long emergencyOffhandCorrectionToken;
   private PlayerActionC2SPacket managedOffhandSwapPacket;
   private boolean managedOffhandSwapSent;
   private int emergencyRestoreSlot = -1;
   private volatile boolean emergencyMainhandBridgePending;
   private volatile long emergencyMainhandBridgeToken;
   private int emergencyMainhandBridgeSlot = -1;
   private int emergencyMainhandRestoreSlot = -1;
   private int emergencyMainhandDeferredUserSlot = -1;
   private boolean emergencyMainhandRestoreRequested;
   private boolean emergencyMainhandClickArmed;
   private ClickSlotC2SPacket managedEmergencyMainhandClickPacket;
   private boolean managedEmergencyMainhandClickSent;
   private boolean forceNextAction;
   private boolean manualInputReservedThisTick;
   private GrimCombatCoordinator.Participant manualInputRetainedParticipant;
   private Object silentSlotGeneration;
   private Object silentLeaseGeneration;
   private Object lookGeneration;
   private Object executingGeneration;
   private Object selectedGeneration;
   private Object actionGeneration;
   private Object manualInputRetainedGeneration;
   private boolean allowPendingManualInteraction;
   private int serverSlot = -1;
   private int lastSentSlot = -1;
   private float serverYaw;
   private float serverPitch;
   private boolean serverLookKnown;
   private final op serverAttackCooldown = new op();
private static GrimCombatCoordinator.Participant placementOwner() {
      GrimCombatCoordinator.PlacementPass var0 = PRIORITY_PLACEMENT_PASS.get();
      return var0 == null ? null : var0.owner;
   }

   private static void invalidatePlacementPasses(GrimCombatCoordinator.Participant var0, Object var1) {
      for (GrimCombatCoordinator.PlacementPass var2 = PRIORITY_PLACEMENT_PASS.get(); var2 != null; var2 = var2.parent) {
         if (var2.owner == var0 && var2.generation == var1) {
            var2.owner = null;
         }
      }
   }

   private static GrimCombatCoordinator.Participant utilityBurstOwner() {
      GrimCombatCoordinator.UtilityBurstPass var0 = UTILITY_BURST_PASS.get();
      return var0 == null ? null : var0.owner;
   }

   private static void invalidateUtilityBurstPasses(GrimCombatCoordinator.Participant var0, Object var1) {
      for (GrimCombatCoordinator.UtilityBurstPass var2 = UTILITY_BURST_PASS.get(); var2 != null; var2 = var2.parent) {
         if (var2.owner == var0 && var2.generation == var1) {
            var2.owner = null;
         }
      }

      GrimCombatCoordinator.UtilityBurstPass var3 = UTILITY_BURST_PASS.get();
      if (var3 != null && var3.owner == null) {
         if (var3.parent == null) {
            UTILITY_BURST_PASS.remove();
         } else {
            UTILITY_BURST_PASS.set(var3.parent);
         }
      }
   }

   private void setMiningPausedFor(GrimCombatCoordinator.MiningParticipant var1) {
      this.miningPausedFor = var1;
      this.miningPausedGeneration = this.activationGenerations.get(var1);
   }

   private static void restoreMiningPass(GrimCombatCoordinator.MiningPacketPass var0) {
      if (var0 == null) {
         ACTIVE_MINING_PACKET_PASS.remove();
      } else {
         ACTIVE_MINING_PACKET_PASS.set(var0);
      }
   }

   private static void invalidateMiningPasses(GrimCombatCoordinator.Participant var0, Object var1) {
      for (GrimCombatCoordinator.MiningPacketPass var2 = ACTIVE_MINING_PACKET_PASS.get(); var2 != null; var2 = var2.parent) {
         if (var2.owner == var0 && var2.generation == var1) {
            var2.owner = null;
            var2.window = null;
            var2.valid = false;
         }
      }
   }

   private void setSilentSlotOwner(GrimCombatCoordinator.Participant var1) {
      this.silentSlotOwner = var1;
      this.silentSlotGeneration = this.activationGenerations.get(var1);
   }

   private void setSilentLeaseOwner(GrimCombatCoordinator.Participant var1) {
      this.silentLeaseOwner = var1;
      this.silentLeaseGeneration = this.activationGenerations.get(var1);
   }

   private void setLookOwner(GrimCombatCoordinator.Participant var1) {
      this.lookOwner = var1;
      this.lookGeneration = this.activationGenerations.get(var1);
   }

   private void setExecutingParticipant(GrimCombatCoordinator.Participant var1) {
      this.setExecutingParticipant(var1, this.activationGenerations.get(var1));
   }

   private void setExecutingParticipant(GrimCombatCoordinator.Participant var1, Object var2) {
      this.executingParticipant = var1;
      this.executingGeneration = var2;
   }

   private void clearExecutingScope(GrimCombatCoordinator.Participant var1, Object var2) {
      if (this.executingParticipant == var1 && this.executingGeneration == var2) {
         this.setExecutingParticipant(null);
      }
   }

   private boolean hasActivation(GrimCombatCoordinator.Participant var1, Object var2) {
      return var2 != null && this.activationGenerations.get(var1) == var2;
   }

   private boolean ownsCallbackLifetime(GrimCombatCoordinator.Participant var1, Object var2, long var3) {
      Object var5 = this.activationGenerations.get(var1);
      return (var5 == null || var5 == var2) && this.exclusiveCombatGeneration == var3;
   }

   private void setSelectedParticipant(GrimCombatCoordinator.Participant var1) {
      this.selectedParticipantThisTick = var1;
      this.selectedGeneration = this.activationGenerations.get(var1);
   }

   private void setActionOwner(GrimCombatCoordinator.Participant var1, Object var2) {
      this.actionOwnerThisEpoch = var1;
      this.actionGeneration = var2;
   }

   private void setManualInputRetainedParticipant(GrimCombatCoordinator.Participant var1) {
      this.manualInputRetainedParticipant = var1;
      this.manualInputRetainedGeneration = this.activationGenerations.get(var1);
   }

   private GrimCombatCoordinator() {
   }

   public static void install() {
      INSTANCE.installListeners();
   }

   public static void activate(GrimCombatCoordinator.Participant var0) {
      INSTANCE.activateParticipant(var0);
   }

   public static void deactivate(GrimCombatCoordinator.Participant var0) {
      INSTANCE.deactivateParticipant(var0);
   }

   public static boolean selectSilent(GrimCombatCoordinator.Participant var0, int var1) {
      return INSTANCE.selectSilentSlot(var0, var1);
   }

   public static boolean pp$2ef9c39d$miningCooperationActive() {
      return INSTANCE.activeParticipants.stream().anyMatch(GrimCombatCoordinator.Participant::supportsMiningHandoff);
   }

   public static boolean miningBlocks(GrimCombatCoordinator.Participant var0) {
      return INSTANCE.miningInteractionBlocked(var0);
   }

   public static GrimCombatCoordinator.MiningWindow openMiningWindow(GrimCombatCoordinator.MiningParticipant var0) {
      return INSTANCE.openMiningWindowInternal(var0);
   }

   public static boolean selectMiningTool(GrimCombatCoordinator.MiningWindow var0, int var1) {
      if (!INSTANCE.validMiningWindow(var0)) {
         return false;
      }

      int var2 = INSTANCE.serverSlot;
      boolean var3 = false;

      try {
         var3 = INSTANCE.selectSilentSlot(var0.pp$2ef9c39d$owner(), var1);
      } finally {
         if (!var3
            && INSTANCE.serverSlot != var2
            && INSTANCE.activationGenerations.get(var0.pp$2ef9c39d$owner()) == var0.generation
            && INSTANCE.executingGeneration == var0.generation) {
            INSTANCE.setSilentSlotOwner(var0.pp$2ef9c39d$owner());
            INSTANCE.ownsSilentSlot = INSTANCE.serverSlot != INSTANCE.mc.player.getInventory().getSelectedSlot();
         }
      }

      if (!var3) {
         return false;
      }

      var0.toolSlot = var1;
      var0.toolStack = INSTANCE.mc.player.getInventory().getStack(var1).copy();
      return true;
   }

   public static boolean sendMiningWindowAction(GrimCombatCoordinator.MiningWindow var0, PlayerActionC2SPacket var1, Runnable var2) {
      if (INSTANCE.validMiningWindow(var0) && var1 != null && var2 != null) {
         GrimCombatCoordinator.MiningPacketPass var3 = ACTIVE_MINING_PACKET_PASS.get();
         GrimCombatCoordinator.MiningPacketPass var4 = new GrimCombatCoordinator.MiningPacketPass(var1, var3, var0.pp$2ef9c39d$owner(), var0.generation);
         var4.window = var0;
         ACTIVE_MINING_PACKET_PASS.set(var4);

         try {
            var2.run();
            return var4.sent;
         } finally {
            restoreMiningPass(var3);
         }
      } else {
         return false;
      }
   }

   public static boolean holdMiningTool(GrimCombatCoordinator.MiningWindow var0, long var1) {
      if (var0 != null
         && INSTANCE.executingParticipant == var0.pp$2ef9c39d$owner()
         && var0.generation == INSTANCE.activationGenerations.get(var0.pp$2ef9c39d$owner())
         && INSTANCE.executingGeneration == var0.generation
         && var0.pp$2ef9c39d$epoch() == INSTANCE.miningEpoch
         && var0.pp$2ef9c39d$lease() == INSTANCE.miningLeaseGeneration
         && var0.commandId == var0.pp$2ef9c39d$owner().miningCommandId()
         && var0.world == INSTANCE.mc.world
         && var0.player == INSTANCE.mc.player
         && var0.network == INSTANCE.mc.getNetworkHandler()
         && INSTANCE.serverSlot == var0.toolSlot
         && ItemStack.areItemsAndComponentsEqual(var0.toolStack, INSTANCE.mc.player.getInventory().getStack(var0.toolSlot))
         && INSTANCE.silentSlotOwner == var0.pp$2ef9c39d$owner()) {
         INSTANCE.miningToolOwner = var0.pp$2ef9c39d$owner();
         INSTANCE.miningToolActivationGeneration = var0.generation;
         INSTANCE.miningToolSlot = INSTANCE.serverSlot;
         INSTANCE.miningVisibleSlot = INSTANCE.mc.player.getInventory().getSelectedSlot();
         INSTANCE.miningToolStack = var0.toolStack;
         INSTANCE.miningHoldDeadline = var1;
         return true;
      } else {
         return false;
      }
   }

   public static void releaseMiningTool(GrimCombatCoordinator.MiningParticipant var0, long var1) {
      INSTANCE.releaseMiningToolInternal(var0, var1);
   }

   public static boolean miningToolReleased(GrimCombatCoordinator.MiningParticipant var0) {
      return INSTANCE.miningToolOwner != var0 && INSTANCE.silentSlotOwner != var0;
   }

   public static void queueMiningCleanup(GrimCombatCoordinator.MiningParticipant var0, PlayerActionC2SPacket var1, long var2) {
      if (var1.getAction() == Action.ABORT_DESTROY_BLOCK) {
         INSTANCE.miningCleanup = new GrimCombatCoordinator.MiningCleanup(
            var0, INSTANCE.activationGenerations.get(var0), var1, INSTANCE.mc.world, INSTANCE.mc.player, INSTANCE.mc.getNetworkHandler(), var2
         );
      }
   }

   private void drainMiningCleanup() {
      GrimCombatCoordinator.MiningCleanup var1 = this.miningCleanup;
      if (var1 != null) {
         if (var1.world != this.mc.world
            || var1.player != this.mc.player
            || var1.network != this.mc.getNetworkHandler()
            || System.nanoTime() >= var1.deadline
            || var1.attempts >= 3) {
            this.miningCleanup = null;
         } else if (this.packetWindowClean
            && !this.epochActionSpent()
            && !this.interactionBlocked()
            && !this.manualInputReservedThisTick
            && !this.manualInteractionHeld()
            && this.highestPriorityReservationOwner() == null) {
            GrimCombatCoordinator.Participant var2 = this.executingParticipant;
            Object var3 = this.executingGeneration;
            Object var4 = var1.generation;
            this.setExecutingParticipant(var1.owner, var4);

            try {
               var1.attempts++;
               if (sendMiningPacketPassthrough(var1.packet, () -> this.mc.getNetworkHandler().sendPacket(var1.packet)) && this.miningCleanup == var1) {
                  this.miningCleanup = null;
               }
            } finally {
               boolean var7 = var3 != null && this.activationGenerations.get(var2) == var3;
               if (this.executingParticipant == var1.owner && this.executingGeneration == var4) {
                  this.setExecutingParticipant(var7 ? var2 : null, var7 ? var3 : null);
               }
            }
         }
      }
   }

   private GrimCombatCoordinator.MiningParticipant pendingMiningOwner() {
      if (this.miningCleanup == null
         && (this.exclusiveCombatOwner == null || this.exclusiveCombatOwner.supportsMiningHandoff())
         && (this.silentLeaseOwner == null || this.silentLeaseOwner instanceof GrimCombatCoordinator.MiningParticipant)) {
         if ((this.manualInputReservedThisTick || this.manualInteractionHeld())
            && !(this.manualInputRetainedParticipant instanceof GrimCombatCoordinator.MiningParticipant)) {
            return null;
         }

         if (!this.emergencyOffhandCorrectionPending
            && !this.emergencyMainhandBridgePending
            && this.emergencyRestoreSlot < 0
            && this.highestPriorityReservationOwner() == null) {
            for (GrimCombatCoordinator.Participant var2 : this.activeParticipants) {
               if (var2.supportsMiningHandoff() && !var2.canYieldForMining()) {
                  return null;
               }
            }

            for (GrimCombatCoordinator.Participant var5 : this.activeParticipants) {
               if (var5 instanceof GrimCombatCoordinator.MiningParticipant var3
                  && var3.miningWindowReady()
                  && (!this.manualInputReservedThisTick || this.manualInputRetainedParticipant == var3)) {
                  return var3;
               }
            }

            return null;
         } else {
            return null;
         }
      } else {
         return null;
      }
   }

   private boolean miningInteractionBlocked(GrimCombatCoordinator.Participant var1) {
      if (var1 == null && this.miningToolOwner == null && !(this.actionOwnerThisEpoch instanceof GrimCombatCoordinator.MiningParticipant)) {
         return false;
      }

      if (var1 != null || !this.manualInputReservedThisTick && !this.manualInteractionHeld()) {
         if (this.epochActionSpent() && this.actionOwnerThisEpoch instanceof GrimCombatCoordinator.MiningParticipant && this.actionOwnerThisEpoch != var1) {
            return true;
         } else if (var1 == null) {
            return this.miningToolOwner != null;
         } else {
            return var1 instanceof GrimCombatCoordinator.MiningParticipant
               ? this.miningToolOwner != null && this.miningToolOwner != var1
               : var1.supportsMiningHandoff() && (this.miningToolOwner != null || this.pendingMiningOwner() != null);
         }
      } else {
         return false;
      }
   }

   private GrimCombatCoordinator.MiningWindow openMiningWindowInternal(GrimCombatCoordinator.MiningParticipant var1) {
      if (this.executingParticipant == var1
         && this.activeParticipants.contains(var1)
         && this.pendingMiningOwner() == var1
         && this.packetWindowClean
         && !this.epochActionSpent()
         && !this.externalEpochReserved
         && !this.cleanupInteractionBlocked()
         && (this.silentSlotOwner == null || this.silentSlotOwner == var1 || this.silentSlotOwner.supportsMiningHandoff())
         && (this.silentLeaseOwner == null || this.silentLeaseOwner == var1)) {
         Object var2 = this.activationGenerations.get(var1);
         if (var2 != null && this.executingGeneration == var2) {
            if (this.miningPausedFor != var1 || this.miningPausedGeneration != var2) {
               this.setMiningPausedFor(var1);

               for (GrimCombatCoordinator.Participant var4 : List.copyOf(this.activeParticipants)) {
                  if (var4.supportsMiningHandoff()) {
                     var4.yieldForMining();
                  }

                  if (this.activationGenerations.get(var1) != var2 || this.executingParticipant != var1 || this.executingGeneration != var2) {
                     return null;
                  }
               }

               if (this.lookOwner != null && this.lookOwner.supportsMiningHandoff()) {
                  this.pendingLookRestore = this.lookDiffersFromCamera();
                  if (!this.pendingLookRestore) {
                     this.setLookOwner(null);
                  }
               }
            }

            if (this.pendingLookRestore) {
               return null;
            }

            long var9 = this.miningEpoch;
            long var5 = ++this.miningLeaseGeneration;
            long var7 = var1.miningCommandId();
            return this.activationGenerations.get(var1) == var2
                  && this.executingParticipant == var1
                  && this.executingGeneration == var2
                  && this.miningEpoch == var9
                  && this.miningLeaseGeneration == var5
               ? new GrimCombatCoordinator.MiningWindow(var1, var2, var9, var5, var7, this.mc.world, this.mc.player, this.mc.getNetworkHandler())
               : null;
         } else {
            return null;
         }
      } else {
         return null;
      }
   }

   private boolean validMiningWindow(GrimCombatCoordinator.MiningWindow var1) {
      return var1 != null
         && var1.generation == this.activationGenerations.get(var1.pp$2ef9c39d$owner())
         && this.executingGeneration == var1.generation
         && var1.pp$2ef9c39d$epoch() == this.miningEpoch
         && var1.pp$2ef9c39d$lease() == this.miningLeaseGeneration
         && var1.commandId == var1.pp$2ef9c39d$owner().miningCommandId()
         && var1.world == this.mc.world
         && var1.player == this.mc.player
         && var1.network == this.mc.getNetworkHandler()
         && this.executingParticipant == var1.pp$2ef9c39d$owner()
         && this.activeParticipants.contains(var1.pp$2ef9c39d$owner())
         && this.packetWindowClean
         && !this.epochActionSpent()
         && !this.externalEpochReserved
         && !this.cleanupInteractionBlocked()
         && (!this.manualInputReservedThisTick && !this.manualInteractionHeld() || this.manualInputRetainedParticipant == var1.pp$2ef9c39d$owner())
         && !this.emergencyOffhandCorrectionPending
         && !this.emergencyMainhandBridgePending
         && this.emergencyRestoreSlot < 0
         && (
            var1.toolSlot < 0
               || this.serverSlot == var1.toolSlot
                  && ItemStack.areItemsAndComponentsEqual(var1.toolStack, this.mc.player.getInventory().getStack(var1.toolSlot))
         )
         && this.highestPriorityReservationOwner() == null;
   }

   private void releaseMiningToolInternal(GrimCombatCoordinator.MiningParticipant var1, long var2) {
      Object var4 = this.activationGenerations.get(var1);
      GrimCombatCoordinator.MiningParticipant var5 = this.miningPausedFor;
      Object var6 = this.miningPausedGeneration;
      if (this.miningToolOwner == var1) {
         this.miningToolOwner = null;
         this.miningToolActivationGeneration = null;
         this.miningToolSlot = -1;
         this.miningToolStack = null;
         this.miningLeaseGeneration++;
      }

      if (this.silentLeaseOwner == var1) {
         this.clearSilentLease();
      }

      if (this.silentSlotOwner == var1) {
         if (this.ownsSilentSlot) {
            this.pendingSlotRestore = true;
            if (this.miningRestoreDeadline == 0L) {
               this.miningRestoreDeadline = var2;
            }

            this.restoreOwnedSilentSlot();
         } else {
            this.setSilentSlotOwner(null);
         }
      }

      if (this.activationGenerations.get(var1) == var4
         && !var1.miningWindowReady()
         && this.activationGenerations.get(var1) == var4
         && this.miningPausedFor == var5
         && this.miningPausedGeneration == var6) {
         this.setMiningPausedFor(null);
      }
   }

   private void revokeMiningTool(boolean var1) {
      GrimCombatCoordinator.MiningParticipant var2 = this.miningToolOwner;
      if (var2 != null) {
         Object var3 = this.miningToolActivationGeneration;
         Object var4 = this.activationGenerations.get(var2);
         this.miningToolOwner = null;
         this.miningToolActivationGeneration = null;
         this.miningToolSlot = -1;
         this.miningToolStack = null;
         this.setMiningPausedFor(null);
         long var5 = ++this.miningLeaseGeneration;
         var2.miningPreempted();
         if (this.activationGenerations.get(var2) == var4 && this.miningToolOwner == null && this.miningLeaseGeneration == var5) {
            if (var1 && this.silentSlotOwner == var2 && this.silentSlotGeneration == var3) {
               this.setSilentSlotOwner(null);
               this.ownsSilentSlot = false;
               this.pendingSlotRestore = false;
               this.miningRestoreDeadline = 0L;
            } else {
               this.releaseMiningToolInternal(var2, System.nanoTime() + 500000000L);
            }
         }
      }
   }

   private void maintainMiningHold() {
      if (this.miningToolOwner != null) {
         boolean var1 = !this.activeParticipants.contains(this.miningToolOwner)
            || this.mc.player == null
            || this.serverSlot != this.miningToolSlot
            || this.mc.player.getInventory().getSelectedSlot() != this.miningVisibleSlot
            || !ItemStack.areItemsAndComponentsEqual(this.miningToolStack, this.mc.player.getInventory().getStack(this.miningToolSlot))
            || (this.manualInputReservedThisTick || this.manualInteractionHeld()) && this.manualInputRetainedParticipant != this.miningToolOwner
            || this.emergencyOffhandCorrectionPending
            || this.emergencyMainhandBridgePending
            || this.emergencyRestoreSlot >= 0
            || this.highestPriorityReservationOwner() != null;
         if (var1) {
            this.revokeMiningTool(true);
         } else if (System.nanoTime() >= this.miningHoldDeadline) {
            this.revokeMiningTool(false);
         }
      }

      if (this.miningRestoreDeadline != 0L) {
         if (!(this.silentSlotOwner instanceof GrimCombatCoordinator.MiningParticipant)) {
            this.miningRestoreDeadline = 0L;
         } else if (System.nanoTime() >= this.miningRestoreDeadline) {
            this.setSilentSlotOwner(null);
            this.ownsSilentSlot = false;
            this.pendingSlotRestore = false;
            this.miningRestoreDeadline = 0L;
            this.finishCleanupIfReady();
         }
      }

      if (this.miningToolOwner == null && this.pendingMiningOwner() == null) {
         this.setMiningPausedFor(null);
      }
   }

   public static void restoreSilent(GrimCombatCoordinator.Participant var0) {
      INSTANCE.restoreSilentSlot(var0);
   }

   public static void holdSilent(GrimCombatCoordinator.Participant var0) {
      INSTANCE.holdSilentSlot(var0);
   }

   public static boolean pp$2ef9c39d$reclaimSilent(GrimCombatCoordinator.Participant var0, int var1) {
      return INSTANCE.reclaimSilentSlot(var0, var1);
   }

   public static boolean hasSilentSlot(GrimCombatCoordinator.Participant var0) {
      return INSTANCE.silentSlotOwner == var0 && INSTANCE.ownsSilentSlot || INSTANCE.silentLeaseOwner == var0;
   }

   public static void observeOwnedLook(GrimCombatCoordinator.Participant var0, float var1, float var2) {
      INSTANCE.observeParticipantLook(var0, var1, var2);
   }

   public static boolean canMaintainLook(GrimCombatCoordinator.Participant var0) {
      return INSTANCE.canMaintainLook(var0, false);
   }

   public static boolean canMaintainInventoryRefill(GrimCombatCoordinator.Participant var0) {
      return var0 != null && var0.usesExclusiveCombatTurn() && var0.hasExclusiveCombatWork() && INSTANCE.canMaintainLook(var0, true);
   }

   private boolean canMaintainLook(GrimCombatCoordinator.Participant var1, boolean var2) {
      if (!this.miningInteractionBlocked(var1)
         && var1 != null
         && this.activeParticipants.contains(var1)
         && (!var1.usesExclusiveCombatTurn() || this.exclusiveCombatOwner == var1 || var2 && var1.hasExclusiveCombatWork())
         && this.mc.player != null
         && this.mc.world != null
         && this.mc.getNetworkHandler() != null
         && !this.manualInputReservedThisTick
         && !this.manualInteractionHeld()
         && !this.cleanupInteractionBlocked()
         && !this.externalEpochReserved
         && !this.emergencyOffhandCorrectionPending
         && !this.emergencyMainhandBridgePending
         && this.emergencyRestoreSlot < 0
         && (this.executingParticipant == null || this.executingParticipant == var1)
         && (this.selectedParticipantThisTick == null || this.selectedParticipantThisTick == var1)
         && (!this.actionTakenThisEpoch || this.actionOwnerThisEpoch == var1)) {
         GrimCombatCoordinator.Participant var3 = this.highestPriorityReservationOwner();
         return var3 == null || var3 == var1 || var3.combatPriority() <= var1.combatPriority();
      } else {
         return false;
      }
   }

   public static boolean shouldDeferParallelLook(GrimCombatCoordinator.Participant var0) {
      if (var0 != null && var0.sharesParallelCombatEpoch()) {
         GrimCombatCoordinator.Participant var1 = INSTANCE.selectedParticipantThisTick;
         if (var1 == null && INSTANCE.actionTakenThisEpoch) {
            var1 = INSTANCE.actionOwnerThisEpoch;
         }

         return var1 != null && var1 != var0 && var1.sharesParallelCombatEpoch();
      } else {
         return false;
      }
   }

   public static boolean claimAction(GrimCombatCoordinator.Participant var0) {
      return INSTANCE.executingParticipant == var0
         && INSTANCE.activeParticipants.contains(var0)
         && !INSTANCE.epochActionSpent()
         && !INSTANCE.participantInteractionBlocked(var0);
   }

   public static boolean claimCrystalChainAction(GrimCombatCoordinator.Participant var0) {
      return INSTANCE.executingParticipant == var0
            && INSTANCE.activeParticipants.contains(var0)
            && !INSTANCE.manualInputReservedThisTick
            && !INSTANCE.manualInteractionHeld()
            && !INSTANCE.externalEpochReserved
            && !INSTANCE.participantInteractionBlocked(var0)
            && (!INSTANCE.epochActionSpent() || INSTANCE.actionOwnerThisEpoch == var0)
         ? INSTANCE.forceAllowNextActionInternal(var0)
         : false;
   }

   public static void clearCrystalChainAllowance(GrimCombatCoordinator.Participant var0) {
      if (INSTANCE.executingParticipant == var0 && INSTANCE.actionOwnerThisEpoch == var0) {
         INSTANCE.forceNextAction = false;
      }
   }

   public static boolean hasLowerPriorityParticipant(GrimCombatCoordinator.Participant var0) {
      if (var0 == null) {
         return false;
      }

      int var1 = var0.combatPriority();

      for (GrimCombatCoordinator.Participant var3 : INSTANCE.activeParticipants) {
         if (var3 != var0 && var3.combatPriority() < var1) {
            return true;
         }
      }

      return false;
   }

   public static float serverYaw() {
      return INSTANCE.serverYaw;
   }

   public static float serverPitch() {
      return INSTANCE.serverPitch;
   }

   public static boolean serverLookKnown() {
      return INSTANCE.serverLookKnown;
   }

   public static int serverSlot() {
      return INSTANCE.serverSlot;
   }

   public static float serverAttackProgress() {
      ItemStack var0 = INSTANCE.serverHeldStack();
      return var0 == null ? 1.0F : INSTANCE.serverAttackCooldown.c(DamageUtils.attackPeriodTicks(INSTANCE.mc.player, var0));
   }

   public static float pp$2ef9c39d$serverChargeAtLastAttack() {
      return INSTANCE.serverAttackCooldown.d();
   }

   private ItemStack serverHeldStack() {
      if (this.mc.player == null) {
         return null;
      }

      int var1 = this.serverSlot >= 0 && this.serverSlot <= 8 ? this.serverSlot : this.mc.player.getInventory().getSelectedSlot();
      return this.mc.player.getInventory().getStack(var1);
   }

   private void trackServerAttackCooldown(Object var1) {
      if (var1 instanceof PlayerInteractEntityC2SPacket var2 && KillAuraSharedMath.isAttackPacket(var2)) {
         ItemStack var4 = this.serverHeldStack();
         if (var4 != null) {
            this.serverAttackCooldown.a(DamageUtils.attackPeriodTicks(this.mc.player, var4));
         }
      } else if (var1 instanceof ClientTickEndC2SPacket) {
         ItemStack var3 = this.serverHeldStack();
         this.serverAttackCooldown.b(var3 == null ? null : var3.getItem());
      }
   }

   public static int observedServerSlot() {
      return INSTANCE.serverSlot;
   }

   public static int lastSentSlotValue() {
      return INSTANCE.lastSentSlot;
   }

   public static boolean runPriorityPlacement(GrimCombatCoordinator.Participant var0, Runnable var1) {
      if (var1 == null) {
         return false;
      }

      GrimCombatCoordinator.PlacementPass var2 = PRIORITY_PLACEMENT_PASS.get();
      GrimCombatCoordinator.PlacementPass var3 = new GrimCombatCoordinator.PlacementPass(var0, var2);
      PRIORITY_PLACEMENT_PASS.set(var3);
      int var4 = INSTANCE.sentActionCount;

      try {
         var1.run();
      } finally {
         if (var2 == null) {
            PRIORITY_PLACEMENT_PASS.remove();
         } else {
            PRIORITY_PLACEMENT_PASS.set(var2);
         }
      }

      return INSTANCE.sentActionCount != var4;
   }

   public static boolean runUtilityItemBurst(GrimCombatCoordinator.Participant var0, Runnable var1) {
      return INSTANCE.runUtilityItemBurstInternal(var0, var1);
   }

   public static boolean selectUtilitySlot(GrimCombatCoordinator.Participant var0, int var1) {
      return INSTANCE.selectUtilitySlotInternal(var0, var1);
   }

   public static int sentUtilityItemCount() {
      return INSTANCE.sentUtilityItemCount;
   }

   public static boolean pp$2ef9c39d$managedSlotSendInProgress() {
      return INSTANCE.managedSlotSend;
   }

   public static boolean pp$2ef9c39d$externalActionAvailable() {
      return !INSTANCE.epochActionSpent() && !INSTANCE.interactionBlocked() && INSTANCE.executingParticipant == null;
   }

   public static boolean combatOwnsCurrentEpoch() {
      return INSTANCE.actionOwnerThisEpoch != null || INSTANCE.externalEpochReserved;
   }

   public static boolean pp$2ef9c39d$cleanInventoryWindowAvailable() {
      return INSTANCE.inventoryWindowClean();
   }

   public static void pp$2ef9c39d$reserveExternalEpoch() {
      if (pp$2ef9c39d$externalActionAvailable()) {
         INSTANCE.externalEpochReserved = true;
      }
   }

   public static boolean claimLegacyInventoryEpoch(Object var0) {
      if (w.a(INSTANCE.mc.player) && !INSTANCE.externalEpochReserved && !INSTANCE.epochActionSpent()) {
         if (INSTANCE.executingParticipant == null) {
            if (!pp$2ef9c39d$externalActionAvailable()) {
               return false;
            }
         } else if (!(var0 instanceof GrimCombatCoordinator.Participant var1)
            || INSTANCE.executingParticipant != var1
            || !INSTANCE.activeParticipants.contains(var1)
            || INSTANCE.participantInteractionBlocked(var1)) {
            return false;
         }

         INSTANCE.externalEpochReserved = true;
         return true;
      } else {
         return false;
      }
   }

   public static boolean claimCleanExternalInventoryEpoch() {
      return claimLegacyInventoryEpoch(null) ? true : INSTANCE.claimCleanExternalInventoryEpochInternal();
   }

   public static boolean claimEmergencyExternalInventoryEpoch() {
      return INSTANCE.claimEmergencyExternalInventoryEpochInternal();
   }

   public static void releaseCleanExternalInventoryEpoch() {
      INSTANCE.externalEpochReserved = false;
   }

   public static boolean claimRotationFreeInventoryEpoch() {
      return claimLegacyInventoryEpoch(null) ? true : INSTANCE.claimEmergencyExternalInventoryEpochInternal();
   }

   public static boolean pp$2ef9c39d$swapHotbarItemToOffhand(int var0, long var1) {
      return INSTANCE.swapHotbarItemToOffhandInternal(var0, var1);
   }

   public static boolean tryCloseMovedEpochForEmergencyOffhandSwap() {
      return INSTANCE.tryCloseMovedEpochForEmergencyOffhandSwapInternal();
   }

   public static void pp$2ef9c39d$finishEmergencyOffhandCorrection(long var0) {
      if (var0 > 0L && INSTANCE.emergencyOffhandCorrectionToken == var0) {
         INSTANCE.emergencyOffhandCorrectionPending = false;
         INSTANCE.emergencyOffhandCorrectionToken = 0L;
      }
   }

   public static boolean emergencyOffhandCorrectionPending() {
      return INSTANCE.emergencyOffhandCorrectionPending || INSTANCE.emergencyRestoreSlot >= 0 || INSTANCE.emergencyMainhandBridgePending;
   }

   public static boolean selectEmergencyMainhandBridge(int var0, long var1) {
      return INSTANCE.selectEmergencyMainhandBridgeInternal(var0, var1);
   }

   public static boolean claimEmergencyMainhandBridgeInventoryEpoch(long var0) {
      return INSTANCE.claimEmergencyMainhandBridgeInventoryEpochInternal(var0);
   }

   public static boolean finishEmergencyMainhandBridgeClick(long var0, boolean var2) {
      return INSTANCE.finishEmergencyMainhandBridgeClickInternal(var0, var2);
   }

   public static void finishEmergencyMainhandBridgeAuthority(long var0) {
      INSTANCE.finishEmergencyMainhandBridgeAuthorityInternal(var0);
   }

   public static boolean retainEmergencyMainhandBridgeForNewPop(long var0) {
      return INSTANCE.retainEmergencyMainhandBridgeForNewPopInternal(var0);
   }

   public static void abortEmergencyMainhandBridge(long var0) {
      INSTANCE.abortEmergencyMainhandBridgeInternal(var0);
   }

   public static boolean emergencyMainhandBridgePending(long var0) {
      return var0 > 0L && INSTANCE.emergencyMainhandBridgePending && INSTANCE.emergencyMainhandBridgeToken == var0;
   }

   public static boolean forceAllowNextAction(GrimCombatCoordinator.Participant var0) {
      return INSTANCE.forceAllowNextActionInternal(var0);
   }

   public static void detach(GrimCombatCoordinator.Participant var0) {
      INSTANCE.detachParticipant(var0);
   }

   public static boolean runEventDrivenAction(GrimCombatCoordinator.Participant var0, Runnable var1) {
      return INSTANCE.runEventDrivenActionInternal(var0, var1);
   }

   public static void reserveManualInteraction(GrimCombatCoordinator.Participant var0) {
      if (var0 != null && INSTANCE.activeParticipants.contains(var0)) {
         INSTANCE.manualInputReservedThisTick = true;
         INSTANCE.yieldPassiveParticipantsForManualInput();
         if (INSTANCE.pendingSlotRestore) {
            INSTANCE.restoreOwnedSilentSlot();
         }
      }
   }

   private void installListeners() {
      if (!this.installed) {
         this.installed = true;
         this.initializeConnectionState();

         for (IListener var4 : this.listeners) {
            AliceClient.EVENT_BUS.subscribe(var4);
         }
      }
   }

   private void activateParticipant(GrimCombatCoordinator.Participant var1) {
      if (var1 != null && !this.activeParticipants.contains(var1)) {
         this.activeParticipants.add(var1);
         this.activationGenerations.put(var1, new Object());
         this.initializeSlotIfUnknown();
      }
   }

   private void deactivateParticipant(GrimCombatCoordinator.Participant var1) {
      if (var1 != null) {
         this.activeParticipants.remove(var1);
         this.activationGenerations.remove(var1);
         this.releaseExclusiveCombat(var1);
         var1.suspendForItemUse();
         if (var1 == this.manualInputRetainedParticipant) {
            this.setManualInputRetainedParticipant(null);
         }

         if (this.silentLeaseOwner == var1) {
            this.clearSilentLease();
         }

         if (this.silentSlotOwner == var1 && this.ownsSilentSlot) {
            this.pendingSlotRestore = true;
         }

         if (this.lookOwner == var1
            && this.serverLookKnown
            && this.mc != null
            && this.mc.player != null
            && !sameLook(this.serverYaw, this.serverPitch, this.mc.player.getYaw(), this.mc.player.getPitch())) {
            this.pendingLookRestore = true;
         }

         if (this.executingParticipant == var1) {
            this.setExecutingParticipant(null);
         }

         this.finishCleanupIfReady();
      }
   }

   private void detachParticipant(GrimCombatCoordinator.Participant var1) {
      if (var1 != null) {
         Object var2 = this.activationGenerations.get(var1);
         if (!this.detachingParticipants.stream().anyMatch(var2x -> var2x.participant() == var1 && (var2 == null || var2x.generation() == var2))) {
            GrimCombatCoordinator.DetachingParticipant var3 = new GrimCombatCoordinator.DetachingParticipant(var1, var2);
            this.detachingParticipants.add(var3);
            Set var4 = Collections.newSetFromMap(new IdentityHashMap());
            var4.add(var2);
            var4.add(null);
            if (this.executingParticipant == var1) {
               var4.add(this.executingGeneration);
            }

            if (this.selectedParticipantThisTick == var1) {
               var4.add(this.selectedGeneration);
            }

            if (this.actionOwnerThisEpoch == var1) {
               var4.add(this.actionGeneration);
            }

            if (this.silentSlotOwner == var1) {
               var4.add(this.silentSlotGeneration);
            }

            if (this.silentLeaseOwner == var1) {
               var4.add(this.silentLeaseGeneration);
            }

            if (this.lookOwner == var1) {
               var4.add(this.lookGeneration);
            }

            if (this.manualInputRetainedParticipant == var1) {
               var4.add(this.manualInputRetainedGeneration);
            }

            if (this.miningToolOwner == var1) {
               var4.add(this.miningToolActivationGeneration);
            }

            if (this.miningPausedFor == var1) {
               var4.add(this.miningPausedGeneration);
            }

            if (this.miningCleanup != null && this.miningCleanup.owner == var1) {
               var4.add(this.miningCleanup.generation);
            }

            for (GrimCombatCoordinator.PlacementPass var5 = PRIORITY_PLACEMENT_PASS.get(); var5 != null; var5 = var5.parent) {
               if (var5.owner == var1) {
                  var4.add(var5.generation);
               }
            }

            for (GrimCombatCoordinator.MiningPacketPass var10 = ACTIVE_MINING_PACKET_PASS.get(); var10 != null; var10 = var10.parent) {
               if (var10.owner == var1) {
                  var4.add(var10.generation);
               }
            }

            for (GrimCombatCoordinator.UtilityBurstPass var11 = UTILITY_BURST_PASS.get(); var11 != null; var11 = var11.parent) {
               if (var11.owner == var1) {
                  var4.add(var11.generation);
               }
            }

            for (Object var6 : var4) {
               invalidatePlacementPasses(var1, var6);
               invalidateMiningPasses(var1, var6);
               invalidateUtilityBurstPasses(var1, var6);
            }

            try {
               this.detachParticipantNow(var1, var2, var4);
            } finally {
               this.detachingParticipants.remove(var3);
            }
         }
      }
   }

   private void detachParticipantNow(GrimCombatCoordinator.Participant var1, Object var2, Set<Object> var3) {
      Throwable var4 = null;
      long var5 = this.miningLeaseGeneration;
      GrimCombatCoordinator.MiningCleanup var7 = this.miningCleanup;
      long var8 = this.exclusiveCombatGeneration;
      boolean var10 = this.exclusiveCombatOwner == var1;
      this.activeParticipants.removeIf(var1x -> var1x == var1);
      this.activationGenerations.remove(var1);

      try {
         this.releaseExclusiveCombat(var1);
      } catch (RuntimeException | Error var14) {
         var4 = var14;
      }

      try {
         var1.suspendForItemUse();
      } catch (RuntimeException | Error var13) {
         var4 = appendDetachFailure(var4, var13);
      }

      if (var1 == this.manualInputRetainedParticipant && var3.contains(this.manualInputRetainedGeneration)) {
         this.setManualInputRetainedParticipant(null);
      }

      if (this.silentLeaseOwner == var1 && var3.contains(this.silentLeaseGeneration)) {
         this.clearSilentLease();
      }

      try {
         if (this.silentSlotOwner == var1 && var3.contains(this.silentSlotGeneration) && this.ownsSilentSlot) {
            this.pendingSlotRestore = true;
         }

         if (this.lookOwner == var1
            && var3.contains(this.lookGeneration)
            && this.serverLookKnown
            && this.mc != null
            && this.mc.player != null
            && !sameLook(this.serverYaw, this.serverPitch, this.mc.player.getYaw(), this.mc.player.getPitch())) {
            this.pendingLookRestore = true;
         }
      } catch (RuntimeException | Error var12) {
         var4 = appendDetachFailure(var4, var12);
      }

      if (this.executingParticipant == var1 && var3.contains(this.executingGeneration)) {
         this.setExecutingParticipant(null);
      }

      this.finishDetachCleanupIfReady(var1, var2);
      if (this.executingParticipant == var1 && var3.contains(this.executingGeneration)) {
         this.setExecutingParticipant(null);
      }

      if (this.selectedParticipantThisTick == var1 && var3.contains(this.selectedGeneration)) {
         this.setSelectedParticipant(null);
      }

      if (this.actionOwnerThisEpoch == var1 && var3.contains(this.actionGeneration)) {
         this.setActionOwner(null, null);
      }

      if (var10 && this.exclusiveCombatOwner == var1 && this.exclusiveCombatGeneration == var8) {
         this.exclusiveCombatOwner = null;
         this.exclusiveCombatGeneration++;
      }

      if (this.silentLeaseOwner == var1 && var3.contains(this.silentLeaseGeneration)) {
         this.clearSilentLease();
      }

      if (this.silentSlotOwner == var1 && var3.contains(this.silentSlotGeneration)) {
         this.setSilentSlotOwner(null);
      }

      if (this.lookOwner == var1 && var3.contains(this.lookGeneration)) {
         this.setLookOwner(null);
      }

      if (this.manualInputRetainedParticipant == var1 && var3.contains(this.manualInputRetainedGeneration)) {
         this.setManualInputRetainedParticipant(null);
      }

      if (this.miningLeaseGeneration == var5 && this.miningToolOwner == var1 && var3.contains(this.miningToolActivationGeneration)) {
         this.miningToolOwner = null;
         this.miningToolActivationGeneration = null;
         this.miningToolSlot = -1;
         this.miningToolStack = null;
         this.miningLeaseGeneration++;
      }

      if (this.miningPausedFor == var1 && var3.contains(this.miningPausedGeneration)) {
         this.setMiningPausedFor(null);
      }

      if (this.miningCleanup == var7 && this.miningCleanup != null && this.miningCleanup.owner == var1 && var3.contains(this.miningCleanup.generation)) {
         this.miningCleanup = null;
      }

      this.finishDetachCleanupIfReady(var1, var2);
      if (var4 instanceof RuntimeException var15) {
         throw var15;
      } else if (var4 instanceof Error var11) {
         throw var11;
      }
   }

   private void finishDetachCleanupIfReady(GrimCombatCoordinator.Participant var1, Object var2) {
      if (!this.pendingSlotRestore && !this.pendingLookRestore) {
         if (!this.ownsSilentSlot && this.silentSlotOwner == var1 && this.silentSlotGeneration == var2) {
            this.setSilentSlotOwner(null);
         }

         if (this.lookOwner == var1 && this.lookGeneration == var2) {
            this.setLookOwner(null);
         }
      }
   }

   private static Throwable appendDetachFailure(Throwable var0, Throwable var1) {
      if (var0 == null) {
         return var1;
      }

      if (var0 != var1) {
         var0.addSuppressed(var1);
      }

      return var0;
   }

   private void onTickPreEarly() {
      this.setSelectedParticipant(null);
      if (this.mc.player != null && this.mc.world != null && this.mc.getNetworkHandler() != null) {
         if (this.exclusiveCombatWorld != this.mc.world || this.exclusiveCombatPlayer != this.mc.player) {
            this.resetConnectionState();
            this.exclusiveCombatWorld = this.mc.world;
            this.exclusiveCombatPlayer = this.mc.player;
         }

         this.initializeSlotIfUnknown();
         this.manualInputReservedThisTick = this.manualInteractionHeld();
         this.setManualInputRetainedParticipant(null);
         if (this.manualInputReservedThisTick) {
            this.yieldPassiveParticipantsForManualInput();
         }

         this.maintainMiningHold();
         if (this.emergencyRestoreSlot >= 0) {
            int var1 = this.emergencyRestoreSlot;
            if (this.serverSlot == var1 || this.sendManagedSlot(var1)) {
               this.emergencyRestoreSlot = -1;
            }
         }

         this.maintainEmergencyMainhandBridge();
         if (this.pendingSlotRestore) {
            this.restoreOwnedSilentSlot();
         }

         this.reconcileSilentLease();
         if (this.pendingLookRestore && this.serverLookKnown && sameLook(this.serverYaw, this.serverPitch, this.mc.player.getYaw(), this.mc.player.getPitch())) {
            this.pendingLookRestore = false;
            this.setLookOwner(null);
         }

         this.finishCleanupIfReady();
         this.drainMiningCleanup();
      } else {
         this.resetConnectionState();
      }
   }

   private void onTickPreLate() {
      if (this.mc.player != null && this.mc.world != null && !this.activeParticipants.isEmpty()) {
         GrimCombatCoordinator.Participant var1 = this.highestPriorityReservationOwner();
         if (var1 != null) {
            this.preemptLowerPriorityParticipants(var1);
         }

         boolean var2 = this.manualInputReservedThisTick && var1 == null;
         if (!var2 || this.manualInputRetainedParticipant != null) {
            boolean var3 = var1 != null ? this.emergencyMainhandBridgePending || this.emergencyRestoreSlot >= 0 : this.cleanupInteractionBlocked();
            if (!var3 && !this.epochActionSpent() && !this.externalEpochReserved) {
               ArrayList var4 = new ArrayList(this.activeParticipants.size());
               ArrayList var5 = new ArrayList<>(this.activeParticipants);
               var5.sort(Comparator.comparingInt(var1x -> var1x == this.exclusiveCombatOwner ? 0 : 1));

               for (GrimCombatCoordinator.Participant var7 : var5) {
                  if ((!var2 || var7 == this.manualInputRetainedParticipant)
                     && (var1 == null || var7.combatPriority() >= var1.combatPriority())
                     && !this.participantInteractionBlocked(var7)
                     && (var7.usesExclusiveCombatTurn() || !var7.canYieldEpoch())) {
                     try {
                        GrimCombatCoordinator.Intent var8 = var7.prepareCombatIntent();
                        if (var7 == this.exclusiveCombatOwner && !var7.hasExclusiveCombatWork()) {
                           this.releaseExclusiveCombat(var7);
                        }

                        if (var8 != null && var8.owner() == var7) {
                           var4.add(var8);
                        }
                     } catch (Throwable var24) {
                        this.releaseExclusiveCombat(var7);
                     }
                  }
               }

               if (!var4.isEmpty()) {
                  var4.sort(Comparator.<GrimCombatCoordinator.Intent>comparingInt(var0 -> var0.owner().combatPriority()).reversed());
                  boolean var25 = var4.stream()
                     .allMatch(var0 -> var0.owner() instanceof GrimCombatCoordinator.MiningParticipant || var0.owner().supportsMiningHandoff());
                  if (var25) {
                     var4.sort(Comparator.comparingInt(var0 -> var0.owner() instanceof GrimCombatCoordinator.MiningParticipant ? 0 : 1));
                  }

                  for (GrimCombatCoordinator.Intent var27 : var4) {
                     if (this.participantInteractionBlocked(var27.owner()) || this.externalEpochReserved) {
                        break;
                     }

                     if (this.acquireExclusiveCombat(var27.owner())) {
                        if (this.miningToolOwner != null && var27.owner() != this.miningToolOwner && !var27.owner().supportsMiningHandoff()) {
                           this.revokeMiningTool(true);
                        }

                        int var9 = this.sentActionCount;
                        int var10 = this.serverSlot;
                        GrimCombatCoordinator.Participant var11 = this.lookOwner;
                        this.setSelectedParticipant(var27.owner());
                        this.setExecutingParticipant(var27.owner());
                        GrimCombatCoordinator.Participant var12 = this.executingParticipant;
                        Object var13 = this.executingGeneration;
                        long var14 = this.exclusiveCombatGeneration;
                        boolean var16 = false;

                        try {
                           var27.execute();
                        } catch (Throwable var22) {
                           var16 = true;
                        } finally {
                           this.clearExecutingScope(var12, var13);
                        }

                        if (var16 && this.ownsCallbackLifetime(var12, var13, var14)) {
                           this.releaseExclusiveCombat(var27.owner());
                        }

                        if (!eU.b(
                           !GrimExperimentalContract.multiInteract() && (this.sentActionCount != var9 || this.actionTakenThisEpoch),
                           var16 || !var27.owner().canYieldAfterExecution(),
                           this.serverSlot != var10 || this.lookOwner != var11,
                           this.cleanupInteractionBlocked() || this.externalEpochReserved
                        )) {
                           break;
                        }

                        if (this.ownsCallbackLifetime(var12, var13, var14)) {
                           this.releaseExclusiveCombat(var27.owner());
                        }

                        if (this.selectedParticipantThisTick == var12 && this.selectedGeneration == var13) {
                           this.setSelectedParticipant(null);
                        }
                     }
                  }
               }
            }
         }
      }
   }

   private boolean exclusiveCombatBlocked(GrimCombatCoordinator.Participant var1) {
      return var1 != null && var1.usesExclusiveCombatTurn()
         ? this.exclusiveCombatOwner != null && this.exclusiveCombatOwner != var1
            || this.epochActionSpent()
               && this.actionOwnerThisEpoch != null
               && this.actionOwnerThisEpoch != var1
               && this.actionOwnerThisEpoch.usesExclusiveCombatTurn()
         : false;
   }

   private boolean acquireExclusiveCombat(GrimCombatCoordinator.Participant var1) {
      if (!var1.usesExclusiveCombatTurn()) {
         return true;
      }

      if (this.exclusiveCombatOwner == var1) {
         return true;
      }

      GrimCombatCoordinator.Participant var2 = this.exclusiveCombatOwner;
      if (var2 != null) {
         if (var2.hasExclusiveCombatWork()) {
            return false;
         }

         this.releaseExclusiveCombat(var2);
      }

      if (this.exclusiveCombatBlocked(var1)) {
         return false;
      }

      this.exclusiveCombatOwner = var1;
      this.exclusiveCombatGeneration++;
      this.exclusiveCombatWorld = this.mc.world;
      this.exclusiveCombatPlayer = this.mc.player;

      for (GrimCombatCoordinator.Participant var4 : List.copyOf(this.activeParticipants)) {
         if (var4 != var1 && var4.usesExclusiveCombatTurn()) {
            var4.suspendForItemUse();
         }
      }

      return true;
   }

   private void releaseExclusiveCombat(GrimCombatCoordinator.Participant var1) {
      if (var1 != null && this.exclusiveCombatOwner == var1) {
         Object var2 = this.silentSlotGeneration;
         Object var3 = this.lookGeneration;
         this.exclusiveCombatOwner = null;
         long var4 = ++this.exclusiveCombatGeneration;
         var1.suspendForItemUse();
         if (this.exclusiveCombatGeneration == var4) {
            if (this.silentSlotOwner == var1 && this.silentSlotGeneration == var2 && this.ownsSilentSlot) {
               this.pendingSlotRestore = true;
            }

            if (this.lookOwner == var1 && this.lookGeneration == var3) {
               this.pendingLookRestore = this.lookDiffersFromCamera();
               if (!this.pendingLookRestore) {
                  this.setLookOwner(null);
               }
            }
         }
      }
   }

   private boolean selectSilentSlot(GrimCombatCoordinator.Participant var1, int var2) {
      if (!this.miningInteractionBlocked(var1)
         && this.executingParticipant == var1
         && this.activeParticipants.contains(var1)
         && !this.exclusiveCombatBlocked(var1)
         && var2 >= 0
         && var2 <= 8
         && this.mc.player != null
         && this.mc.getNetworkHandler() != null) {
         this.initializeSlotIfUnknown();
         int var3 = this.mc.player.getInventory().getSelectedSlot();
         if (this.serverSlot != var2 && !this.sendManagedSlot(var2)) {
            return false;
         }

         this.setSilentSlotOwner(var1);
         this.ownsSilentSlot = var2 != var3;
         return this.serverSlot == var2;
      } else {
         return false;
      }
   }

   private void restoreSilentSlot(GrimCombatCoordinator.Participant var1) {
      if (this.silentLeaseOwner == var1) {
         this.clearSilentLease();
      }

      if (this.silentSlotOwner == var1) {
         if (this.ownsSilentSlot) {
            this.restoreOwnedSilentSlot();
         } else {
            this.setSilentSlotOwner(null);
            this.reconcileSilentLease();
         }
      }
   }

   private void restoreOwnedSilentSlot() {
      if (!(this.silentSlotOwner instanceof GrimCombatCoordinator.MiningParticipant)
         || this.packetWindowClean && !this.actionTakenThisEpoch && !this.movementSentSinceTickEnd && this.miningToolOwner == null) {
         if (this.ownsSilentSlot && this.mc.player != null && this.mc.getNetworkHandler() != null) {
            int var1 = this.mc.player.getInventory().getSelectedSlot();
            GrimCombatCoordinator.Participant var2 = this.silentSlotOwner;
            Object var3 = this.silentSlotGeneration;
            GrimCombatCoordinator.Participant var4 = this.standingLeaseOwner();
            GrimCombatCoordinator.Participant var5 = this.silentLeaseOwner;
            Object var6 = this.silentLeaseGeneration;
            int var7 = var4 != null ? this.silentLeaseSlot : var1;
            if (this.serverSlot == var7 || this.sendManagedSlot(var7)) {
               if (this.silentSlotOwner != var2
                  || this.silentSlotGeneration != var3
                  || this.silentLeaseOwner != var5
                  || this.silentLeaseGeneration != var6
                  || var4 != null && this.silentLeaseSlot != var7) {
                  return;
               }

               if (var4 != null) {
                  this.setSilentSlotOwner(var4);
                  this.ownsSilentSlot = var7 != var1;
               } else {
                  this.ownsSilentSlot = false;
                  this.setSilentSlotOwner(null);
               }

               this.pendingSlotRestore = false;
               this.finishCleanupIfReady();
            }
         }
      }
   }

   private void holdSilentSlot(GrimCombatCoordinator.Participant var1) {
      if (var1 != null && this.silentSlotOwner == var1 && this.activeParticipants.contains(var1) && this.serverSlot >= 0) {
         this.setSilentLeaseOwner(var1);
         this.silentLeaseSlot = this.serverSlot;
      }
   }

   private boolean reclaimSilentSlot(GrimCombatCoordinator.Participant var1, int var2) {
      if (this.miningInteractionBlocked(var1)
         || var1 == null
         || !this.activeParticipants.contains(var1)
         || var2 < 0
         || var2 > 8
         || this.mc.player == null
         || this.mc.getNetworkHandler() == null
         || this.managedSlotSend) {
         return false;
      }

      if (this.silentLeaseOwner != null && this.silentLeaseOwner != var1) {
         return false;
      }

      if (this.silentSlotOwner != null && this.silentSlotOwner != var1 && this.ownsSilentSlot) {
         return false;
      }

      if (!this.pendingSlotRestore && this.emergencyRestoreSlot < 0 && !this.emergencyMainhandBridgePending && !this.emergencyOffhandCorrectionPending) {
         this.initializeSlotIfUnknown();
         if (this.serverSlot != var2 && !this.sendManagedSlot(var2)) {
            return false;
         }

         this.setSilentLeaseOwner(var1);
         this.silentLeaseSlot = var2;
         this.setSilentSlotOwner(var1);
         this.ownsSilentSlot = var2 != this.mc.player.getInventory().getSelectedSlot();
         return this.serverSlot == var2;
      } else {
         return false;
      }
   }

   private void reconcileSilentLease() {
      if (this.silentLeaseOwner != null) {
         if (!this.activeParticipants.contains(this.silentLeaseOwner) || this.silentLeaseSlot < 0 || this.silentLeaseSlot > 8) {
            this.clearSilentLease();
         } else if (this.mc.player != null
            && this.mc.getNetworkHandler() != null
            && !this.managedSlotSend
            && !this.pendingSlotRestore
            && this.emergencyRestoreSlot < 0
            && !this.emergencyMainhandBridgePending
            && !this.emergencyOffhandCorrectionPending) {
            if (this.serverSlot == this.silentLeaseSlot || this.sendManagedSlot(this.silentLeaseSlot)) {
               int var1 = this.mc.player.getInventory().getSelectedSlot();
               this.setSilentSlotOwner(this.silentLeaseOwner);
               this.ownsSilentSlot = this.silentLeaseSlot != var1;
               this.finishCleanupIfReady();
            }
         }
      }
   }

   private GrimCombatCoordinator.Participant standingLeaseOwner() {
      if (this.silentLeaseOwner == null || this.silentLeaseSlot < 0) {
         return null;
      } else if (!this.activeParticipants.contains(this.silentLeaseOwner)) {
         this.clearSilentLease();
         return null;
      } else {
         return this.silentLeaseOwner == this.silentSlotOwner ? null : this.silentLeaseOwner;
      }
   }

   private void clearSilentLease() {
      this.setSilentLeaseOwner(null);
      this.silentLeaseSlot = -1;
   }

   private void observeParticipantLook(GrimCombatCoordinator.Participant var1, float var2, float var3) {
      if (this.activeParticipants.contains(var1)) {
         this.serverYaw = var2;
         this.serverPitch = var3;
         this.serverLookKnown = true;
         this.setLookOwner(var1);
      }
   }

   private void onPacketSend(PacketEvent.Send var1) {
      GrimCombatCoordinator.MiningPacketPass var2 = ACTIVE_MINING_PACKET_PASS.get();
      if (this.miningToolOwner != null
         && (
            this.emergencyOffhandCorrectionPending
               || this.emergencyMainhandBridgePending
               || this.emergencyRestoreSlot >= 0
               || (this.manualInputReservedThisTick || this.manualInteractionHeld()) && this.manualInputRetainedParticipant != this.miningToolOwner
               || var1.packet instanceof UpdateSelectedSlotC2SPacket && !this.managedSlotSend
         )) {
         this.revokeMiningTool(true);
      }

      if (var2 != null && var2.valid && var1.packet == var2.packet) {
         if (var2.window != null
            ? !this.validMiningWindow(var2.window) || !var2.window.pp$2ef9c39d$owner().miningActionAllowed(var2.packet)
            : this.miningToolOwner != null) {
            var1.setCancelled(true);
         }
      } else {
         GrimCombatCoordinator.Participant var3 = utilityBurstOwner();
         if (var3 != null && var3 == this.executingParticipant && var1.packet instanceof PlayerInteractItemC2SPacket var4 && this.isUtilityThrow(var4)) {
            if (this.emergencyOffhandCorrectionPending || this.emergencyMainhandBridgePending || this.emergencyRestoreSlot >= 0 || this.externalEpochReserved) {
               var1.setCancelled(true);
            }
         } else {
            GrimCombatCoordinator.Participant var8 = placementOwner();
            if (var1.packet == this.managedOffhandSwapPacket
               || var8 != null
               || !this.miningInteractionBlocked(this.executingParticipant)
               || !isEmergencyBlockedPacket(var1.packet)
                  && (!(var1.packet instanceof UpdateSelectedSlotC2SPacket) || this.managedSlotSend || this.executingParticipant == null)) {
               if (var1.packet instanceof ClientTickEndC2SPacket && this.suppressNextVanillaTickEnd && !this.sendingEarlyEmergencyTickEnd) {
                  this.suppressNextVanillaTickEnd = false;
                  if (!this.movementSentSinceTickEnd) {
                     var1.setCancelled(true);
                     return;
                  }
               }

               if (var1.packet instanceof UpdateSelectedSlotC2SPacket var9 && this.emergencyMainhandBridgePending && !this.managedSlotSend) {
                  this.emergencyMainhandDeferredUserSlot = var9.getSelectedSlot();
                  var1.setCancelled(true);
               } else {
                  boolean var10 = false;
                  if (var1.packet instanceof ClickSlotC2SPacket var11 && this.emergencyMainhandBridgePending && this.emergencyMainhandClickArmed) {
                     this.emergencyMainhandClickArmed = false;
                     this.managedEmergencyMainhandClickPacket = var11;
                     this.managedEmergencyMainhandClickSent = false;
                     var10 = true;
                  }

                  if ((this.emergencyOffhandCorrectionPending || this.emergencyRestoreSlot >= 0 || this.emergencyMainhandBridgePending)
                     && isEmergencyBlockedPacket(var1.packet)
                     && !var10
                     && !this.emergencyCombatPacketAllowed()) {
                     var1.setCancelled(true);
                  } else if (this.externalEpochReserved && var1.packet != this.managedOffhandSwapPacket && isTargetedInteraction(var1.packet)) {
                     var1.setCancelled(true);
                  } else if (var8 != null && isTargetedInteraction(var1.packet)) {
                     this.forceNextAction = false;
                  } else if (this.allowPendingManualInteraction && this.executingParticipant == null && isTargetedInteraction(var1.packet)) {
                     this.allowPendingManualInteraction = false;
                     this.forceNextAction = false;
                  } else if (var1.packet instanceof PlayerInteractItemC2SPacket && this.allowPendingItemUse) {
                     this.allowPendingItemUse = false;
                  } else if (this.manualInputReservedThisTick && this.executingParticipant == null && isTargetedInteraction(var1.packet)) {
                     this.forceNextAction = false;
                  } else if (!(var1.packet instanceof PlayerInteractItemC2SPacket) || !this.isUtilityInteractItem()) {
                     if (!(var1.packet instanceof PlayerInteractBlockC2SPacket) || !this.shouldBypassBlockInteractGate()) {
                        if (isTargetedInteraction(var1.packet)) {
                           if (this.exclusiveCombatBlocked(this.executingParticipant)) {
                              this.forceNextAction = false;
                              var1.setCancelled(true);
                           } else {
                              boolean var12 = this.executingParticipant == null
                                 ? this.interactionBlocked()
                                 : this.participantInteractionBlocked(this.executingParticipant);
                              if (!var12 && !this.epochActionSpent()) {
                                 this.forceNextAction = false;
                              } else if (this.forceNextAction) {
                                 this.forceNextAction = false;
                              } else {
                                 var1.setCancelled(true);
                              }
                           }
                        }
                     }
                  }
               }
            } else {
               this.forceNextAction = false;
               var1.setCancelled(true);
            }
         }
      }
   }

   private void onPacketSent(PacketEvent.Sent var1) {
      this.trackServerAttackCooldown(var1.packet);
      GrimCombatCoordinator.MiningPacketPass var2 = ACTIVE_MINING_PACKET_PASS.get();
      if (var2 != null && var2.valid && var1.packet == var2.packet) {
         var2.sent = true;
         if (var2.window != null) {
            var2.window.sentAtNanos = System.nanoTime();
         }
      }

      if (var1.packet instanceof ClickSlotC2SPacket) {
         this.sentClickSlotCount++;
      }

      if (var1.packet == this.managedEmergencyMainhandClickPacket) {
         this.managedEmergencyMainhandClickSent = true;
         this.packetWindowClean = false;
      } else if (var1.packet == this.managedOffhandSwapPacket) {
         this.managedOffhandSwapSent = true;
      } else if (var1.packet instanceof UpdateSelectedSlotC2SPacket var6) {
         this.serverSlot = var6.getSelectedSlot();
         this.lastSentSlot = var6.getSelectedSlot();
         if (!this.managedSlotSend) {
            this.ownsSilentSlot = false;
            this.setSilentSlotOwner(null);
            this.pendingSlotRestore = false;
            this.finishCleanupIfReady();
         }
      } else if (var1.packet instanceof ClientTickEndC2SPacket) {
         this.miningEpoch++;
         if (this.sendingEarlyEmergencyTickEnd) {
            this.earlyEmergencyTickEndSent = true;
         }

         this.actionTakenThisEpoch = false;
         this.setActionOwner(null, null);
         this.forceNextAction = false;
         this.externalEpochReserved = false;
         this.allowPendingManualInteraction = false;
         this.packetWindowClean = true;
         this.tickEndSeen = true;
         this.movementSentSinceTickEnd = false;
         this.packetOrderConflictAfterMovement = false;
         this.maintainMiningHold();
         tS.k();
         tS.l();
         tS.m();
         tS.n();
      } else {
         if (isPacketOrderConflict(var1.packet)) {
            this.packetWindowClean = false;
            if (this.movementSentSinceTickEnd) {
               this.packetOrderConflictAfterMovement = true;
            }
         }

         if (var1.packet instanceof PlayerInteractItemC2SPacket var3
            && utilityBurstOwner() != null
            && utilityBurstOwner() == this.executingParticipant
            && this.isUtilityThrow(var3)) {
            this.sentUtilityItemCount++;
         } else if (var1.packet instanceof PlayerInteractEntityC2SPacket) {
            this.markActionSent();
         } else if (!(var1.packet instanceof PlayerInteractBlockC2SPacket)
            && !(var1.packet instanceof PlayerInteractItemC2SPacket)
            && !isTargetedPlayerAction(var1.packet)) {
            if (var1.packet instanceof PlayerMoveC2SPacket var5) {
               this.packetWindowClean = false;
               this.movementSentSinceTickEnd = true;
               this.packetOrderConflictAfterMovement = false;
               if (var5.changesLook()) {
                  this.serverYaw = var5.getYaw(this.serverYaw);
                  this.serverPitch = var5.getPitch(this.serverPitch);
                  this.serverLookKnown = true;
               }
            }
         } else {
            this.markActionSent();
         }
      }
   }

   private void markActionSent() {
      this.actionTakenThisEpoch = true;
      this.sentActionCount++;
      if (this.executingParticipant != null) {
         this.setActionOwner(this.executingParticipant, this.executingGeneration);
      } else {
         GrimCombatCoordinator.Participant var1 = placementOwner();
         if (var1 != null) {
            this.setActionOwner(var1, this.activationGenerations.get(var1));
         }
      }
   }

   public static int sentActionCount() {
      return INSTANCE.sentActionCount;
   }

   public static int sentClickSlotCount() {
      return INSTANCE.sentClickSlotCount;
   }

   public static boolean sendMiningPacketPassthrough(PlayerActionC2SPacket var0, Runnable var1) {
      if (var0 != null && var1 != null) {
         GrimCombatCoordinator.MiningPacketPass var2 = ACTIVE_MINING_PACKET_PASS.get();
         GrimCombatCoordinator.MiningPacketPass var3 = new GrimCombatCoordinator.MiningPacketPass(
            var0, var2, INSTANCE.executingParticipant, INSTANCE.executingGeneration
         );
         ACTIVE_MINING_PACKET_PASS.set(var3);

         try {
            var1.run();
            return var3.sent;
         } finally {
            restoreMiningPass(var2);
         }
      } else {
         return false;
      }
   }

   private boolean forceAllowNextActionInternal(GrimCombatCoordinator.Participant var1) {
      if (!this.miningInteractionBlocked(var1) && var1 != null && this.activeParticipants.contains(var1) && !this.exclusiveCombatBlocked(var1)) {
         GrimCombatCoordinator.Participant var2 = this.highestPriorityReservationOwner();
         if (var2 != null && var2 != var1 && var2.combatPriority() > var1.combatPriority()) {
            return false;
         }

         if (this.epochActionSpent() && this.actionOwnerThisEpoch == null) {
            return false;
         }

         if (this.epochActionSpent()
            && this.actionOwnerThisEpoch != null
            && this.actionOwnerThisEpoch != var1
            && this.actionOwnerThisEpoch.combatPriority() > var1.combatPriority()) {
            return false;
         }

         this.actionTakenThisEpoch = true;
         this.setActionOwner(var1, this.activationGenerations.get(var1));
         this.forceNextAction = true;
         return true;
      } else {
         return false;
      }
   }

   private boolean runEventDrivenActionInternal(GrimCombatCoordinator.Participant var1, Runnable var2) {
      if (var1 != null
         && var2 != null
         && this.mc.player != null
         && this.mc.world != null
         && this.executingParticipant == null
         && this.activeParticipants.contains(var1)) {
         if (var1.runsDuringManualInput() || !this.manualInputReservedThisTick && !this.manualInteractionHeld()) {
            if (!var1.usesExclusiveCombatTurn()
               || this.selectedParticipantThisTick == null
               || this.selectedParticipantThisTick == var1
               || !this.selectedParticipantThisTick.usesExclusiveCombatTurn()
                  && (this.selectedParticipantThisTick.combatPriority() <= var1.combatPriority() || this.selectedParticipantThisTick.canYieldAfterExecution())) {
               GrimCombatCoordinator.Participant var3 = this.highestPriorityReservationOwner();
               if (var3 != null && var3 != var1 && var3.combatPriority() > var1.combatPriority()) {
                  return false;
               }

               if (this.participantInteractionBlocked(var1)) {
                  return false;
               }

               if (this.miningToolOwner != null && this.miningToolOwner != var1 && !var1.supportsMiningHandoff()) {
                  this.revokeMiningTool(true);
               }

               boolean var4 = this.exclusiveCombatOwner == var1;
               int var5 = this.sentActionCount;
               int var6 = this.serverSlot;
               GrimCombatCoordinator.Participant var7 = this.lookOwner;
               if (!this.acquireExclusiveCombat(var1)) {
                  return false;
               }

               this.setExecutingParticipant(var1);
               GrimCombatCoordinator.Participant var8 = this.executingParticipant;
               Object var9 = this.executingGeneration;
               long var10 = this.exclusiveCombatGeneration;

               try {
                  var2.run();
               } catch (Throwable var16) {
                  if (this.ownsCallbackLifetime(var8, var9, var10)) {
                     this.releaseExclusiveCombat(var1);
                  }
               } finally {
                  this.clearExecutingScope(var8, var9);
               }

               if (this.ownsCallbackLifetime(var8, var9, var10)
                  && !var4
                  && this.sentActionCount == var5
                  && !this.actionTakenThisEpoch
                  && this.serverSlot == var6
                  && this.lookOwner == var7
                  && var1.canYieldAfterExecution()) {
                  this.releaseExclusiveCombat(var1);
               }

               return true;
            } else {
               return false;
            }
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   private boolean utilityItemBurstAvailable(GrimCombatCoordinator.Participant var1) {
      if (var1 != null
         && this.activeParticipants.contains(var1)
         && this.mc.player != null
         && this.mc.world != null
         && this.mc.getNetworkHandler() != null
         && this.executingParticipant == null
         && !this.managedSlotSend
         && UTILITY_BURST_PASS.get() == null
         && !this.externalEpochReserved
         && !this.emergencyOffhandCorrectionPending
         && !this.emergencyMainhandBridgePending
         && this.emergencyRestoreSlot < 0) {
         GrimCombatCoordinator.Participant var2 = this.highestPriorityReservationOwner();
         return var2 == null || var2 == var1 || var2.combatPriority() <= var1.combatPriority();
      } else {
         return false;
      }
   }

   private boolean runUtilityItemBurstInternal(GrimCombatCoordinator.Participant var1, Runnable var2) {
      if (var2 != null && this.utilityItemBurstAvailable(var1)) {
         this.initializeSlotIfUnknown();
         int var3 = this.serverSlot;
         if (var3 >= 0 && var3 <= 8) {
            Object var4 = this.activationGenerations.get(var1);
            GrimCombatCoordinator.UtilityBurstPass var5 = UTILITY_BURST_PASS.get();
            GrimCombatCoordinator.UtilityBurstPass var6 = new GrimCombatCoordinator.UtilityBurstPass(var1, var4, var5);
            UTILITY_BURST_PASS.set(var6);
            this.setExecutingParticipant(var1);

            try {
               var2.run();
            } finally {
               if (this.executingParticipant == var1 && this.executingGeneration == var4) {
                  this.setExecutingParticipant(null);
               }

               if (UTILITY_BURST_PASS.get() == var6) {
                  if (var5 == null) {
                     UTILITY_BURST_PASS.remove();
                  } else {
                     UTILITY_BURST_PASS.set(var5);
                  }
               }

               this.returnUtilitySlot(var1, var4, var3);
            }

            return true;
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   private boolean selectUtilitySlotInternal(GrimCombatCoordinator.Participant var1, int var2) {
      return var1 != null
            && utilityBurstOwner() == var1
            && this.executingParticipant == var1
            && var2 >= 0
            && var2 <= 8
            && this.mc.player != null
            && this.mc.getNetworkHandler() != null
            && !this.emergencyOffhandCorrectionPending
            && !this.emergencyMainhandBridgePending
            && this.emergencyRestoreSlot < 0
         ? this.serverSlot == var2 || this.sendManagedSlot(var2) && this.serverSlot == var2
         : false;
   }

   private void returnUtilitySlot(GrimCombatCoordinator.Participant var1, Object var2, int var3) {
      if (this.activationGenerations.get(var1) == var2 && this.serverSlot != var3) {
         if (this.mc.getNetworkHandler() == null || !this.sendManagedSlot(var3)) {
            if (this.activationGenerations.get(var1) == var2 && this.mc.player != null) {
               this.setSilentSlotOwner(var1);
               this.ownsSilentSlot = this.serverSlot != this.mc.player.getInventory().getSelectedSlot();
               this.pendingSlotRestore = this.ownsSilentSlot;
               this.finishCleanupIfReady();
            }
         }
      }
   }

   private void onPacketReceive(PacketEvent.Receive var1) {
      if (var1.packet instanceof UpdateSelectedSlotS2CPacket var2) {
         final int var4 = var2.slot();
         this.mc.execute(new Runnable() {
            @Override
            public void run() {
               GrimCombatCoordinator.this.observeServerSlot(var4);
            }
         });
      }
   }

   private void observeServerSlot(int var1) {
      this.serverSlot = var1;
      if (var1 == this.emergencyRestoreSlot) {
         this.emergencyRestoreSlot = -1;
      }

      this.clearSilentLease();
      this.ownsSilentSlot = false;
      this.setSilentSlotOwner(null);
      this.pendingSlotRestore = false;
      if (this.emergencyMainhandBridgePending && this.emergencyMainhandRestoreRequested && var1 == this.resolveEmergencyMainhandRestoreSlot()) {
         this.clearEmergencyMainhandBridge();
      }

      this.finishCleanupIfReady();
   }

   private void onMovementPacketsPost() {
      if (this.pendingLookRestore && this.mc.player != null && this.serverLookKnown) {
         if (sameLook(this.serverYaw, this.serverPitch, this.mc.player.getYaw(), this.mc.player.getPitch())) {
            this.pendingLookRestore = false;
            this.setLookOwner(null);
            this.allowPendingItemUse = false;
            this.finishCleanupIfReady();
         }
      }
   }

   private void cancelAttack(DoAttackEvent var1) {
      if (!this.manualInputReservedThisTick && !this.manualInteractionHeld()) {
         if (this.interactionBlocked() || this.epochActionSpent()) {
            var1.setCancelled(true);
         }
      } else {
         this.yieldPassiveParticipantsForManualInput();
         this.allowPendingManualInteraction = true;
      }
   }

   private void cancelUse(DoItemUseEvent var1) {
      if (this.manualInputReservedThisTick || this.manualInteractionHeld()) {
         this.yieldPassiveParticipantsForManualInput();
         if (this.pendingSlotRestore) {
            this.restoreOwnedSilentSlot();
         }

         this.allowPendingItemUse = true;
         this.allowPendingManualInteraction = true;
      } else if (this.interactionBlocked() || this.epochActionSpent()) {
         try {
            if (this.mc.player != null) {
               ItemStack var6 = this.mc.player.getMainHandStack();
               if (var6.isOf(Items.EXPERIENCE_BOTTLE) || var6.isOf(Items.SPLASH_POTION) || var6.isOf(Items.LINGERING_POTION)) {
                  return;
               }

               ItemStack var7 = this.mc.player.getOffHandStack();
               if (var7.isOf(Items.EXPERIENCE_BOTTLE)) {
                  return;
               }
            }
         } catch (Throwable var5) {
         }

         var1.setCancelled(true);
      } else if (!this.activeParticipants.isEmpty()) {
         boolean var2 = this.lookDiffersFromCamera();
         if (this.ownsSilentSlot || var2) {
            for (GrimCombatCoordinator.Participant var4 : List.copyOf(this.activeParticipants)) {
               var4.suspendForItemUse();
            }

            if (this.ownsSilentSlot) {
               this.pendingSlotRestore = true;
               if (var2) {
                  this.pendingLookRestore = true;
               }

               var1.setCancelled(true);
            } else {
               this.pendingLookRestore = true;
               this.allowPendingItemUse = true;
            }
         }
      }
   }

   private void cancelBreak(StartBreakingBlockEvent var1) {
      if (!this.manualInputReservedThisTick && !this.manualInteractionHeld()) {
         if (this.interactionBlocked() || this.epochActionSpent()) {
            var1.setCancelled(true);
         }
      } else {
         this.yieldPassiveParticipantsForManualInput();
         this.allowPendingManualInteraction = true;
      }
   }

   private boolean sendManagedSlot(int var1) {
      if (var1 < 0 || var1 > 8 || this.mc.getNetworkHandler() == null) {
         return false;
      }

      if (this.serverSlot == var1) {
         return true;
      }

      if (this.lastSentSlot == var1) {
         int var2 = pp$2ef9c39d$bridgeSlot(var1);
         if (!this.sendOneSlot(var2) || this.serverSlot != var2) {
            return false;
         }
      }

      return this.sendOneSlot(var1) && this.serverSlot == var1;
   }

   private boolean swapHotbarItemToOffhandInternal(int var1, long var2) {
      if (var1 >= 0
         && var1 <= 8
         && var2 > 0L
         && this.mc.player != null
         && this.mc.getNetworkHandler() != null
         && this.packetWindowClean
         && !this.emergencyOffhandCorrectionPending
         && this.emergencyRestoreSlot < 0
         && !this.externalEpochReserved
         && (
            this.miningToolOwner == null
               ? pp$2ef9c39d$externalActionAvailable()
               : !this.epochActionSpent() && !this.cleanupInteractionBlocked() && this.executingParticipant == null
         )) {
         this.revokeMiningTool(true);
         this.initializeSlotIfUnknown();
         int var4 = this.serverSlot;
         if (var4 >= 0 && var4 <= 8) {
            this.externalEpochReserved = true;
            if (this.serverSlot != var1 && !this.sendManagedSlot(var1)) {
               this.actionTakenThisEpoch = true;
               if (this.serverSlot != var4 && !this.sendManagedSlot(var4)) {
                  this.emergencyRestoreSlot = var4;
               }

               return false;
            } else {
               PlayerActionC2SPacket var5 = new PlayerActionC2SPacket(Action.SWAP_ITEM_WITH_OFFHAND, BlockPos.ORIGIN, Direction.DOWN);
               this.managedOffhandSwapPacket = var5;
               this.managedOffhandSwapSent = false;

               try {
                  this.mc.getNetworkHandler().sendPacket(var5);
               } finally {
                  this.managedOffhandSwapPacket = null;
               }

               if (!this.managedOffhandSwapSent) {
                  this.actionTakenThisEpoch = true;
                  if (this.serverSlot != var4 && !this.sendManagedSlot(var4)) {
                     this.emergencyRestoreSlot = var4;
                  }

                  return false;
               } else {
                  this.emergencyOffhandCorrectionPending = true;
                  this.emergencyOffhandCorrectionToken = var2;
                  if (this.serverSlot != var4 && !this.sendManagedSlot(var4)) {
                     this.emergencyRestoreSlot = var4;
                  } else {
                     this.externalEpochReserved = false;
                  }

                  return true;
               }
            }
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   private boolean selectEmergencyMainhandBridgeInternal(int var1, long var2) {
      if (var1 >= 0
         && var1 <= 8
         && var2 > 0L
         && this.mc.player != null
         && this.mc.getNetworkHandler() != null
         && this.packetWindowClean
         && !this.emergencyOffhandCorrectionPending
         && this.emergencyRestoreSlot < 0
         && !this.emergencyMainhandBridgePending
         && !this.externalEpochReserved
         && this.emergencyBridgeActionAvailable()) {
         this.revokeMiningTool(true);
         this.initializeSlotIfUnknown();
         int var4 = this.serverSlot;
         if (var4 >= 0 && var4 <= 8) {
            this.externalEpochReserved = true;
            if (this.serverSlot != var1 && !this.sendManagedSlot(var1)) {
               this.actionTakenThisEpoch = true;
               if (this.serverSlot != var4 && !this.sendManagedSlot(var4)) {
                  this.emergencyRestoreSlot = var4;
               }

               this.externalEpochReserved = false;
               return false;
            } else {
               if (this.ownsSilentSlot || this.pendingSlotRestore) {
                  this.ownsSilentSlot = false;
                  this.setSilentSlotOwner(null);
                  this.pendingSlotRestore = false;
               }

               this.emergencyMainhandBridgePending = true;
               this.emergencyMainhandBridgeToken = var2;
               this.emergencyMainhandBridgeSlot = var1;
               this.emergencyMainhandRestoreSlot = var4;
               this.emergencyMainhandDeferredUserSlot = -1;
               this.emergencyMainhandRestoreRequested = false;
               this.emergencyMainhandClickArmed = false;
               this.managedEmergencyMainhandClickPacket = null;
               this.managedEmergencyMainhandClickSent = false;
               this.externalEpochReserved = false;
               return true;
            }
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   private boolean claimEmergencyMainhandBridgeInventoryEpochInternal(long var1) {
      if (this.emergencyMainhandBridgePending
         && this.emergencyMainhandBridgeToken == var1
         && !this.emergencyMainhandRestoreRequested
         && !this.emergencyMainhandClickArmed
         && this.managedEmergencyMainhandClickPacket == null
         && this.serverSlot == this.emergencyMainhandBridgeSlot
         && this.inventoryWindowClean()
         && !this.externalEpochReserved
         && !this.epochActionSpent()
         && this.executingParticipant == null
         && !this.emergencyOffhandCorrectionPending
         && this.emergencyRestoreSlot < 0) {
         this.externalEpochReserved = true;
         this.emergencyMainhandClickArmed = true;
         this.managedEmergencyMainhandClickSent = false;
         return true;
      } else {
         return false;
      }
   }

   private boolean finishEmergencyMainhandBridgeClickInternal(long var1, boolean var3) {
      if (this.emergencyMainhandBridgePending && this.emergencyMainhandBridgeToken == var1) {
         boolean var4 = this.managedEmergencyMainhandClickSent;
         this.emergencyMainhandClickArmed = false;
         this.managedEmergencyMainhandClickPacket = null;
         this.managedEmergencyMainhandClickSent = false;
         this.externalEpochReserved = false;
         if (!var4) {
            this.requestEmergencyMainhandRestore();
            return false;
         }

         if (!var3) {
            this.requestEmergencyMainhandRestore();
         }

         return true;
      } else {
         return false;
      }
   }

   private void finishEmergencyMainhandBridgeAuthorityInternal(long var1) {
      if (this.emergencyMainhandBridgePending && this.emergencyMainhandBridgeToken == var1) {
         this.requestEmergencyMainhandRestore();
      }
   }

   private boolean retainEmergencyMainhandBridgeForNewPopInternal(long var1) {
      if (var1 > 0L
         && this.emergencyMainhandBridgePending
         && this.emergencyMainhandBridgeToken == var1
         && this.emergencyMainhandBridgeSlot >= 0
         && this.emergencyMainhandBridgeSlot <= 8
         && this.serverSlot == this.emergencyMainhandBridgeSlot) {
         this.emergencyMainhandClickArmed = false;
         this.managedEmergencyMainhandClickPacket = null;
         this.managedEmergencyMainhandClickSent = false;
         this.emergencyMainhandRestoreRequested = false;
         this.externalEpochReserved = false;
         return true;
      } else {
         return false;
      }
   }

   private void abortEmergencyMainhandBridgeInternal(long var1) {
      if (this.emergencyMainhandBridgePending && this.emergencyMainhandBridgeToken == var1) {
         this.emergencyMainhandClickArmed = false;
         this.managedEmergencyMainhandClickPacket = null;
         this.managedEmergencyMainhandClickSent = false;
         this.externalEpochReserved = false;
         this.requestEmergencyMainhandRestore();
      }
   }

   private void requestEmergencyMainhandRestore() {
      if (this.emergencyMainhandBridgePending) {
         this.emergencyMainhandRestoreRequested = true;
         this.tryRestoreEmergencyMainhandBridge();
      }
   }

   private void maintainEmergencyMainhandBridge() {
      if (this.emergencyMainhandBridgePending) {
         if (this.emergencyMainhandRestoreRequested) {
            this.tryRestoreEmergencyMainhandBridge();
         } else {
            if (this.serverSlot != this.emergencyMainhandBridgeSlot && this.packetWindowClean && !this.externalEpochReserved) {
               this.sendManagedSlot(this.emergencyMainhandBridgeSlot);
            }
         }
      }
   }

   private void tryRestoreEmergencyMainhandBridge() {
      if (this.emergencyMainhandBridgePending && this.mc.player != null && this.mc.getNetworkHandler() != null) {
         int var1 = this.resolveEmergencyMainhandRestoreSlot();
         if (var1 >= 0 && var1 <= 8) {
            if (this.serverSlot == var1 || this.sendManagedSlot(var1)) {
               this.clearEmergencyMainhandBridge();
            }
         }
      }
   }

   private int resolveEmergencyMainhandRestoreSlot() {
      if (this.emergencyMainhandDeferredUserSlot >= 0 && this.emergencyMainhandDeferredUserSlot <= 8) {
         return this.emergencyMainhandDeferredUserSlot;
      }

      if (this.mc.player != null) {
         int var1 = this.mc.player.getInventory().getSelectedSlot();
         if (var1 >= 0 && var1 <= 8) {
            return var1;
         }
      }

      return this.emergencyMainhandRestoreSlot;
   }

   private void clearEmergencyMainhandBridge() {
      this.emergencyMainhandBridgePending = false;
      this.emergencyMainhandBridgeToken = 0L;
      this.emergencyMainhandBridgeSlot = -1;
      this.emergencyMainhandRestoreSlot = -1;
      this.emergencyMainhandDeferredUserSlot = -1;
      this.emergencyMainhandRestoreRequested = false;
      this.emergencyMainhandClickArmed = false;
      this.managedEmergencyMainhandClickPacket = null;
      this.managedEmergencyMainhandClickSent = false;
      this.externalEpochReserved = false;
   }

   private boolean claimCleanExternalInventoryEpochInternal() {
      if (this.inventoryWindowClean() && !this.externalEpochReserved && pp$2ef9c39d$externalActionAvailable()) {
         this.externalEpochReserved = true;
         return true;
      } else {
         return false;
      }
   }

   private boolean emergencyBridgeActionAvailable() {
      return !this.epochActionSpent()
         && !this.externalEpochReserved
         && !this.emergencyOffhandCorrectionPending
         && !this.emergencyMainhandBridgePending
         && this.emergencyRestoreSlot < 0;
   }

   private boolean claimEmergencyExternalInventoryEpochInternal() {
      if (this.inventoryWindowClean() && this.emergencyBridgeActionAvailable()) {
         this.revokeMiningTool(true);
         this.externalEpochReserved = true;
         return true;
      } else {
         return false;
      }
   }

   private boolean tryCloseMovedEpochForEmergencyOffhandSwapInternal() {
      if (!this.packetWindowClean
         && this.movementSentSinceTickEnd
         && !this.packetOrderConflictAfterMovement
         && !this.sendingEarlyEmergencyTickEnd
         && !this.suppressNextVanillaTickEnd
         && !this.emergencyOffhandCorrectionPending
         && this.emergencyRestoreSlot < 0
         && !this.cleanupInteractionBlocked()
         && this.executingParticipant == null
         && this.mc.player != null
         && this.mc.getNetworkHandler() != null) {
         this.earlyEmergencyTickEndSent = false;
         this.sendingEarlyEmergencyTickEnd = true;

         try {
            this.mc.getNetworkHandler().sendPacket(ClientTickEndC2SPacket.INSTANCE);
         } finally {
            this.sendingEarlyEmergencyTickEnd = false;
         }

         if (!this.earlyEmergencyTickEndSent) {
            return false;
         }

         this.suppressNextVanillaTickEnd = true;
         return true;
      } else {
         return false;
      }
   }

   private boolean sendOneSlot(int var1) {
      if (var1 >= 0 && var1 <= 8 && var1 != this.lastSentSlot && this.mc.getNetworkHandler() != null) {
         this.managedSlotSend = true;

         try {
            this.mc.getNetworkHandler().sendPacket(new UpdateSelectedSlotC2SPacket(var1));
         } finally {
            this.managedSlotSend = false;
         }

         return this.serverSlot == var1;
      } else {
         return false;
      }
   }

   private void initializeConnectionState() {
      this.resetConnectionState();
      this.initializeSlotIfUnknown();
      if (this.mc != null && this.mc.player != null) {
         this.serverYaw = this.mc.player.getYaw();
         this.serverPitch = this.mc.player.getPitch();
         this.serverLookKnown = true;
      }
   }

   private void initializeSlotIfUnknown() {
      if (this.serverSlot < 0 && this.mc != null && this.mc.player != null) {
         this.serverSlot = this.mc.player.getInventory().getSelectedSlot();
         this.lastSentSlot = this.serverSlot;
      }
   }

   private void resetConnectionState() {
      this.serverAttackCooldown.e();
      this.miningCleanup = null;
      this.miningToolOwner = null;
      this.setMiningPausedFor(null);
      this.miningToolSlot = -1;
      this.miningVisibleSlot = -1;
      this.miningToolStack = null;
      this.miningHoldDeadline = 0L;
      this.miningRestoreDeadline = 0L;
      this.miningEpoch++;
      this.miningLeaseGeneration++;
      this.releaseExclusiveCombat(this.exclusiveCombatOwner);
      this.exclusiveCombatWorld = null;
      this.exclusiveCombatPlayer = null;
      this.setExecutingParticipant(null);
      this.setSelectedParticipant(null);
      this.setActionOwner(null, null);
      this.setSilentSlotOwner(null);
      this.setSilentLeaseOwner(null);
      this.silentLeaseSlot = -1;
      this.setLookOwner(null);
      this.managedSlotSend = false;
      this.ownsSilentSlot = false;
      this.pendingSlotRestore = false;
      this.pendingLookRestore = false;
      this.allowPendingItemUse = false;
      this.actionTakenThisEpoch = false;
      this.sentClickSlotCount = 0;
      this.externalEpochReserved = false;
      this.packetWindowClean = false;
      this.tickEndSeen = false;
      this.movementSentSinceTickEnd = false;
      this.packetOrderConflictAfterMovement = false;
      this.sendingEarlyEmergencyTickEnd = false;
      this.earlyEmergencyTickEndSent = false;
      this.suppressNextVanillaTickEnd = false;
      this.emergencyOffhandCorrectionPending = false;
      this.emergencyOffhandCorrectionToken = 0L;
      this.managedOffhandSwapPacket = null;
      this.managedOffhandSwapSent = false;
      this.emergencyMainhandBridgePending = false;
      this.emergencyMainhandBridgeToken = 0L;
      this.emergencyMainhandBridgeSlot = -1;
      this.emergencyMainhandRestoreSlot = -1;
      this.emergencyMainhandDeferredUserSlot = -1;
      this.emergencyMainhandRestoreRequested = false;
      this.emergencyMainhandClickArmed = false;
      this.managedEmergencyMainhandClickPacket = null;
      this.managedEmergencyMainhandClickSent = false;
      this.forceNextAction = false;
      this.manualInputReservedThisTick = false;
      this.setManualInputRetainedParticipant(null);
      this.allowPendingManualInteraction = false;
      this.emergencyRestoreSlot = -1;
      this.serverSlot = -1;
      this.lastSentSlot = -1;
      this.serverYaw = 0.0F;
      this.serverPitch = 0.0F;
      this.serverLookKnown = false;
   }

   private GrimCombatCoordinator.Participant highestPriorityReservationOwner() {
      GrimCombatCoordinator.Participant var1 = null;

      for (GrimCombatCoordinator.Participant var3 : this.activeParticipants) {
         boolean var4;
         try {
            var4 = var3.reservesLowerPriorityEpochs();
         } catch (Throwable var6) {
            continue;
         }

         if (var4 && (var1 == null || var3.combatPriority() > var1.combatPriority())) {
            var1 = var3;
         }
      }

      return var1;
   }

   private void preemptLowerPriorityParticipants(GrimCombatCoordinator.Participant var1) {
      int var2 = var1.combatPriority();
      this.forceNextAction = false;

      for (GrimCombatCoordinator.Participant var4 : List.copyOf(this.activeParticipants)) {
         if (var4 != var1 && var4.combatPriority() < var2) {
            try {
               this.releaseExclusiveCombat(var4);
               var4.yieldToHigherPriority();
            } catch (Throwable var6) {
            }
         }
      }

      if (this.silentLeaseOwner != null && this.silentLeaseOwner != var1 && this.silentLeaseOwner.combatPriority() < var2) {
         this.clearSilentLease();
      }

      if (this.silentSlotOwner != null && this.silentSlotOwner != var1 && this.silentSlotOwner.combatPriority() < var2 && this.ownsSilentSlot) {
         this.restoreOwnedSilentSlot();
         if (this.ownsSilentSlot) {
            this.pendingSlotRestore = true;
         }
      }

      if (this.lookOwner != null && this.lookOwner != var1 && this.lookOwner.combatPriority() < var2) {
         if (this.lookDiffersFromCamera()) {
            this.pendingLookRestore = true;
         } else {
            this.setLookOwner(null);
            this.pendingLookRestore = false;
         }
      }
   }

   private boolean manualInteractionHeld() {
      return this.mc.currentScreen == null && (this.mc.options.useKey.isPressed() || this.mc.options.attackKey.isPressed());
   }

   private void yieldPassiveParticipantsForManualInput() {
      this.forceNextAction = false;
      GrimCombatCoordinator.Participant var1 = null;
      Iterator var2 = List.copyOf(this.activeParticipants).iterator();

      while (true) {
         GrimCombatCoordinator.Participant var3;
         while (true) {
            if (!var2.hasNext()) {
               this.setManualInputRetainedParticipant(var1);
               if (this.silentSlotOwner != null && this.ownsSilentSlot && this.silentSlotOwner != var1) {
                  this.pendingSlotRestore = true;
               }

               if (this.lookOwner != null && this.lookOwner != var1) {
                  if (this.lookDiffersFromCamera()) {
                     this.pendingLookRestore = true;
                  } else {
                     this.setLookOwner(null);
                     this.pendingLookRestore = false;
                  }
               }

               return;
            }

            var3 = (GrimCombatCoordinator.Participant)var2.next();
            if (!var3.reservesLowerPriorityEpochs()) {
               try {
                  this.releaseExclusiveCombat(var3);
                  if (var3.yieldToManualInput()) {
                     continue;
                  }
                  break;
               } catch (Throwable var5) {
               }
            }
         }

         if (var1 == null || var3.combatPriority() > var1.combatPriority()) {
            var1 = var3;
         }
      }
   }

   private boolean epochActionSpent() {
      return this.actionTakenThisEpoch && !GrimExperimentalContract.multiInteract();
   }

   private boolean inventoryWindowClean() {
      return this.packetWindowClean || GrimExperimentalContract.inventoryAfterAction() && this.tickEndSeen && !this.movementSentSinceTickEnd;
   }

   private boolean interactionBlocked() {
      return this.miningToolOwner != null
         || this.pendingSlotRestore
         || this.pendingLookRestore
         || this.externalEpochReserved
         || this.emergencyOffhandCorrectionPending
         || this.emergencyMainhandBridgePending
         || this.emergencyRestoreSlot >= 0;
   }

   private boolean cleanupInteractionBlocked() {
      return this.pendingSlotRestore || this.pendingLookRestore || this.emergencyMainhandBridgePending || this.emergencyRestoreSlot >= 0;
   }

   private boolean participantInteractionBlocked(GrimCombatCoordinator.Participant var1) {
      return this.miningInteractionBlocked(var1)
         || this.exclusiveCombatBlocked(var1)
         || this.cleanupInteractionBlocked()
         || this.emergencyOffhandCorrectionPending && (var1 == null || !var1.canFollowEmergencyOffhandSwap())
         || this.emergencyMainhandBridgePending;
   }

   private boolean emergencyCombatPacketAllowed() {
      return this.emergencyOffhandCorrectionPending
         && this.emergencyRestoreSlot < 0
         && this.executingParticipant != null
         && this.executingParticipant.canFollowEmergencyOffhandSwap();
   }

   private boolean lookDiffersFromCamera() {
      return this.mc.player != null && this.serverLookKnown && !sameLook(this.serverYaw, this.serverPitch, this.mc.player.getYaw(), this.mc.player.getPitch());
   }

   private void finishCleanupIfReady() {
      if (!this.pendingSlotRestore && !this.pendingLookRestore) {
         if (!this.ownsSilentSlot) {
            this.setSilentSlotOwner(null);
         }

         if (this.lookOwner != null && !this.activeParticipants.contains(this.lookOwner)) {
            this.setLookOwner(null);
         }
      }
   }

   public static int pp$2ef9c39d$bridgeSlot(int var0) {
      return (var0 + 1) % 9;
   }

   public static boolean sameLook(float var0, float var1, float var2, float var3) {
      return Float.compare(var0, var2) == 0 && Float.compare(var1, var3) == 0;
   }

   private static boolean isTargetedInteraction(Object var0) {
      return var0 instanceof PlayerInteractItemC2SPacket
         || var0 instanceof PlayerInteractBlockC2SPacket
         || var0 instanceof PlayerInteractEntityC2SPacket
         || isTargetedPlayerAction(var0);
   }

   private static boolean isTargetedPlayerAction(Object var0) {
      return !(var0 instanceof PlayerActionC2SPacket var1)
         ? false
         : var1.getAction() == Action.START_DESTROY_BLOCK
            || var1.getAction() == Action.STOP_DESTROY_BLOCK
            || var1.getAction() == Action.ABORT_DESTROY_BLOCK
            || var1.getAction() == Action.STAB
            || var1.getAction() == Action.SWAP_ITEM_WITH_OFFHAND;
   }

   private static boolean isEmergencyBlockedPacket(Object var0) {
      return var0 instanceof PlayerInteractItemC2SPacket
         || var0 instanceof PlayerInteractBlockC2SPacket
         || var0 instanceof PlayerInteractEntityC2SPacket
         || var0 instanceof PlayerActionC2SPacket
         || var0 instanceof ClickSlotC2SPacket
         || var0 instanceof PickItemFromBlockC2SPacket
         || var0 instanceof PickItemFromEntityC2SPacket
         || var0 instanceof HandSwingC2SPacket;
   }

   private static boolean isPacketOrderConflict(Object var0) {
      return var0 instanceof PlayerInteractItemC2SPacket
         || var0 instanceof PlayerInteractBlockC2SPacket
         || var0 instanceof PlayerInteractEntityC2SPacket
         || var0 instanceof PlayerActionC2SPacket
         || var0 instanceof ClickSlotC2SPacket
         || var0 instanceof PickItemFromBlockC2SPacket
         || var0 instanceof PickItemFromEntityC2SPacket
         || var0 instanceof ClientCommandC2SPacket
         || var0 instanceof ClientStatusC2SPacket;
   }

   private boolean isUtilityInteractItem() {
      if (this.mc.player == null) {
         return false;
      }

      try {
         ItemStack var1 = this.serverSlot >= 0 && this.serverSlot <= 8
            ? this.mc.player.getInventory().getStack(this.serverSlot)
            : this.mc.player.getMainHandStack();
         if (var1.isOf(Items.EXPERIENCE_BOTTLE)
            || var1.isOf(Items.SPLASH_POTION)
            || var1.isOf(Items.LINGERING_POTION)
            || var1.isOf(Items.ENDER_PEARL)
            || var1.isOf(Items.FIREWORK_ROCKET)
            || var1.isOf(Items.CHORUS_FRUIT)) {
            return true;
         }

         ItemStack var2 = this.mc.player.getOffHandStack();
         if (var2.isOf(Items.EXPERIENCE_BOTTLE)) {
            return true;
         }
      } catch (Throwable var3) {
      }

      return false;
   }

   private boolean isUtilityThrow(PlayerInteractItemC2SPacket var1) {
      if (this.mc.player == null) {
         return false;
      }

      ItemStack var2;
      if (var1.getHand() == Hand.OFF_HAND) {
         var2 = this.mc.player.getOffHandStack();
      } else {
         if (this.serverSlot < 0 || this.serverSlot > 8) {
            return false;
         }

         var2 = this.mc.player.getInventory().getStack(this.serverSlot);
      }

      return var2.isOf(Items.EXPERIENCE_BOTTLE);
   }

   private boolean shouldBypassBlockInteractGate() {
      if (this.executingParticipant != null) {
         return false;
      }

      if (this.activeParticipants.isEmpty()) {
         return true;
      }

      if (this.mc.player == null) {
         return false;
      }

      try {
         ItemStack var1 = this.mc.player.getMainHandStack();
         if (var1.getItem() instanceof BlockItem) {
            return true;
         }

         if (var1.isEmpty()) {
            return true;
         }

         ItemStack var2 = this.mc.player.getOffHandStack();
         if (var2.getItem() instanceof BlockItem) {
            return true;
         }
      } catch (Throwable var3) {
      }

      return true;
   }

   private void dispatch(int var1, Object var2) {
      switch (var1) {
         case 0:
            this.onTickPreEarly();
            break;
         case 1:
            this.onTickPreLate();
            break;
         case 2:
            this.onPacketSend((PacketEvent.Send)var2);
            break;
         case 3:
            this.onPacketSent((PacketEvent.Sent)var2);
            break;
         case 4:
            this.onPacketReceive((PacketEvent.Receive)var2);
            break;
         case 5:
            this.onMovementPacketsPost();
            break;
         case 6:
            this.cancelAttack((DoAttackEvent)var2);
            break;
         case 7:
            this.cancelUse((DoItemUseEvent)var2);
            break;
         case 8:
            this.cancelBreak((StartBreakingBlockEvent)var2);
            break;
         case 9:
            this.initializeConnectionState();
            break;
         case 10:
            this.resetConnectionState();
            break;
         default:
            throw new IllegalStateException("Unknown combat coordinator event " + var1);
      }
   }

private final class CoordinatorListener implements IListener {
      private final Class<?> target;
      private final int priority;
      private final int eventKind;

      private CoordinatorListener(Class<?> var2, int var3, int var4) {
         this.target = var2;
         this.priority = var3;
         this.eventKind = var4;
      }

      @Override
      public void call(Object var1) {
         GrimCombatCoordinator.this.dispatch(this.eventKind, var1);
      }

      @Override
      public Class<?> getTarget() {
         return this.target;
      }

      @Override
      public int getPriority() {
         return this.priority;
      }
   }

   private record DetachingParticipant(GrimCombatCoordinator.Participant participant, Object generation) {
   }

   public interface Intent {
      GrimCombatCoordinator.Participant owner();

      void execute();
   }

   private static final class MiningCleanup {
      private final GrimCombatCoordinator.MiningParticipant owner;
      private final Object generation;
      private final PlayerActionC2SPacket packet;
      private final Object world;
      private final Object player;
      private final Object network;
      private final long deadline;
      private int attempts;

      private MiningCleanup(
         GrimCombatCoordinator.MiningParticipant var1, Object var2, PlayerActionC2SPacket var3, Object var4, Object var5, Object var6, long var7
      ) {
         this.owner = var1;
         this.generation = var2;
         this.packet = var3;
         this.world = var4;
         this.player = var5;
         this.network = var6;
         this.deadline = var7;
      }
   }

   private static final class MiningPacketPass {
      private final PlayerActionC2SPacket packet;
      private GrimCombatCoordinator.MiningWindow window;
      private final GrimCombatCoordinator.MiningPacketPass parent;
      private GrimCombatCoordinator.Participant owner;
      private final Object generation;
      private boolean valid = true;
      private boolean sent;

      private MiningPacketPass(PlayerActionC2SPacket var1, GrimCombatCoordinator.MiningPacketPass var2, GrimCombatCoordinator.Participant var3, Object var4) {
         this.packet = var1;
         this.parent = var2;
         this.owner = var3;
         this.generation = var4;
      }
   }

   public interface MiningParticipant extends GrimCombatCoordinator.Participant {
      boolean miningWindowReady();

      long miningCommandId();

      boolean miningActionAllowed(PlayerActionC2SPacket var1);

      void miningPreempted();
   }

   public static final class MiningWindow {
      private final GrimCombatCoordinator.MiningParticipant owner;
      private final Object generation;
      private final long epoch;
      private final long lease;
      private final long commandId;
      private final Object world;
      private final Object player;
      private final Object network;
      public long sentAtNanos;
      private int toolSlot = -1;
      private ItemStack toolStack;

      private MiningWindow(GrimCombatCoordinator.MiningParticipant var1, Object var2, long var3, long var5, long var7, Object var9, Object var10, Object var11) {
         this.owner = var1;
         this.generation = var2;
         this.epoch = var3;
         this.lease = var5;
         this.commandId = var7;
         this.world = var9;
         this.player = var10;
         this.network = var11;
      }

      public GrimCombatCoordinator.MiningParticipant pp$2ef9c39d$owner() {
         return this.owner;
      }

      public long pp$2ef9c39d$epoch() {
         return this.epoch;
      }

      public long pp$2ef9c39d$lease() {
         return this.lease;
      }
   }

   public interface Participant {
      default boolean supportsMiningHandoff() {
         return false;
      }

      default boolean canYieldForMining() {
         return true;
      }

      default void yieldForMining() {
      }

      GrimCombatCoordinator.Intent prepareCombatIntent();

      void suspendForItemUse();

      default boolean usesExclusiveCombatTurn() {
         return false;
      }

      default boolean runsDuringManualInput() {
         return false;
      }

      default boolean sharesParallelCombatEpoch() {
         return false;
      }

      default boolean hasExclusiveCombatWork() {
         return false;
      }

      default boolean canYieldAfterExecution() {
         return false;
      }

      default boolean canFollowEmergencyOffhandSwap() {
         return false;
      }

      default boolean canYieldEpoch() {
         return false;
      }

      default boolean reservesLowerPriorityEpochs() {
         return false;
      }

      default void yieldToHigherPriority() {
         this.suspendForItemUse();
      }

      default boolean yieldToManualInput() {
         this.yieldToHigherPriority();
         return true;
      }

      default int combatPriority() {
         return 0;
      }
   }

   private static final class PlacementPass {
      private GrimCombatCoordinator.Participant owner;
      private final GrimCombatCoordinator.PlacementPass parent;
      private final Object generation;

      private PlacementPass(GrimCombatCoordinator.Participant var1, GrimCombatCoordinator.PlacementPass var2) {
         this.owner = var1;
         this.generation = GrimCombatCoordinator.INSTANCE.activationGenerations.get(var1);
         this.parent = var2;
      }
   }

   private static final class UtilityBurstPass {
      private GrimCombatCoordinator.Participant owner;
      private final Object generation;
      private final GrimCombatCoordinator.UtilityBurstPass parent;

      private UtilityBurstPass(GrimCombatCoordinator.Participant var1, Object var2, GrimCombatCoordinator.UtilityBurstPass var3) {
         this.owner = var1;
         this.generation = var2;
         this.parent = var3;
      }
   }
}
