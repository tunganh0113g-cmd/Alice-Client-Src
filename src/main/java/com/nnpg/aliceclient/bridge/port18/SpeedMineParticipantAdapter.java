package com.nnpg.aliceclient.bridge.port18;

import com.nnpg.aliceclient.core.module.AttachmentScope;
import com.nnpg.aliceclient.modules.GrimCombatCoordinator;
import net.minecraft.network.packet.c2s.play.PlayerActionC2SPacket;

public final class SpeedMineParticipantAdapter implements GrimCombatCoordinator.MiningParticipant {
   private final AttachmentScope.Reference<GrimCombatCoordinator.MiningParticipant> participant;
   private final AttachmentScope.Reference<SpeedMineParticipantAdapter.IntentSlot> intentSlot;

   public SpeedMineParticipantAdapter(AttachmentScope var1, GrimCombatCoordinator.MiningParticipant var2) {
      this.participant = var1.retain(var2);
      this.intentSlot = var1.retain(new SpeedMineParticipantAdapter.IntentSlot());
   }

   @Override
   public boolean miningWindowReady() {
      GrimCombatCoordinator.MiningParticipant var1 = this.participant.get();
      return var1 != null && var1.miningWindowReady();
   }

   @Override
   public long miningCommandId() {
      GrimCombatCoordinator.MiningParticipant var1 = this.participant.get();
      return var1 == null ? -1L : var1.miningCommandId();
   }

   @Override
   public boolean miningActionAllowed(PlayerActionC2SPacket var1) {
      GrimCombatCoordinator.MiningParticipant var2 = this.participant.get();
      return var2 != null && var2.miningActionAllowed(var1);
   }

   @Override
   public void miningPreempted() {
      GrimCombatCoordinator.MiningParticipant var1 = this.participant.get();
      if (var1 != null) {
         var1.miningPreempted();
      }
   }

   @Override
   public void suspendForItemUse() {
      GrimCombatCoordinator.MiningParticipant var1 = this.participant.get();
      if (var1 != null) {
         var1.suspendForItemUse();
      }
   }

   @Override
   public boolean supportsMiningHandoff() {
      GrimCombatCoordinator.MiningParticipant var1 = this.participant.get();
      return var1 != null && var1.supportsMiningHandoff();
   }

   @Override
   public boolean canYieldForMining() {
      GrimCombatCoordinator.MiningParticipant var1 = this.participant.get();
      return var1 != null && var1.canYieldForMining();
   }

   @Override
   public void yieldForMining() {
      GrimCombatCoordinator.MiningParticipant var1 = this.participant.get();
      if (var1 != null) {
         var1.yieldForMining();
      }
   }

   @Override
   public boolean usesExclusiveCombatTurn() {
      GrimCombatCoordinator.MiningParticipant var1 = this.participant.get();
      return var1 != null && var1.usesExclusiveCombatTurn();
   }

   @Override
   public boolean runsDuringManualInput() {
      GrimCombatCoordinator.MiningParticipant var1 = this.participant.get();
      return var1 != null && var1.runsDuringManualInput();
   }

   @Override
   public boolean sharesParallelCombatEpoch() {
      GrimCombatCoordinator.MiningParticipant var1 = this.participant.get();
      return var1 != null && var1.sharesParallelCombatEpoch();
   }

   @Override
   public boolean hasExclusiveCombatWork() {
      GrimCombatCoordinator.MiningParticipant var1 = this.participant.get();
      return var1 != null && var1.hasExclusiveCombatWork();
   }

   @Override
   public boolean canYieldAfterExecution() {
      GrimCombatCoordinator.MiningParticipant var1 = this.participant.get();
      return var1 != null && var1.canYieldAfterExecution();
   }

   @Override
   public boolean canFollowEmergencyOffhandSwap() {
      GrimCombatCoordinator.MiningParticipant var1 = this.participant.get();
      return var1 != null && var1.canFollowEmergencyOffhandSwap();
   }

   @Override
   public boolean canYieldEpoch() {
      GrimCombatCoordinator.MiningParticipant var1 = this.participant.get();
      return var1 != null && var1.canYieldEpoch();
   }

   @Override
   public boolean reservesLowerPriorityEpochs() {
      GrimCombatCoordinator.MiningParticipant var1 = this.participant.get();
      return var1 != null && var1.reservesLowerPriorityEpochs();
   }

   @Override
   public void yieldToHigherPriority() {
      GrimCombatCoordinator.MiningParticipant var1 = this.participant.get();
      if (var1 != null) {
         var1.yieldToHigherPriority();
      }
   }

   @Override
   public boolean yieldToManualInput() {
      GrimCombatCoordinator.MiningParticipant var1 = this.participant.get();
      return var1 != null && var1.yieldToManualInput();
   }

   @Override
   public int combatPriority() {
      GrimCombatCoordinator.MiningParticipant var1 = this.participant.get();
      return var1 == null ? Integer.MIN_VALUE : var1.combatPriority();
   }

   @Override
   public GrimCombatCoordinator.Intent prepareCombatIntent() {
      GrimCombatCoordinator.MiningParticipant var1 = this.participant.get();
      SpeedMineParticipantAdapter.IntentSlot var2 = this.intentSlot.get();
      if (var1 != null && var2 != null) {
         GrimCombatCoordinator.Intent var3 = var1.prepareCombatIntent();
         return var3 != null && this.intentSlot.get() == var2 ? new SpeedMineParticipantAdapter.ScopedIntent(this, var2.pp$97a6c48a$replace(var3)) : null;
      } else {
         return null;
      }
   }

   private static final class IntentSlot {
      private Object generation;
      private GrimCombatCoordinator.Intent current;

      public synchronized Object pp$97a6c48a$replace(GrimCombatCoordinator.Intent var1) {
         this.generation = new Object();
         this.current = var1;
         return this.generation;
      }

      public synchronized GrimCombatCoordinator.Intent pp$97a6c48a$get(Object var1) {
         return this.generation == var1 ? this.current : null;
      }
   }

   private record ScopedIntent(SpeedMineParticipantAdapter adapter, Object generation) implements GrimCombatCoordinator.Intent {
      private GrimCombatCoordinator.Intent current() {
         SpeedMineParticipantAdapter.IntentSlot var1 = this.adapter.intentSlot.get();
         return var1 == null ? null : var1.pp$97a6c48a$get(this.generation);
      }

      @Override
      public GrimCombatCoordinator.Participant owner() {
         GrimCombatCoordinator.Intent var1 = this.current();
         if (var1 == null) {
            return null;
         }

         GrimCombatCoordinator.Participant var2 = var1.owner();
         GrimCombatCoordinator.MiningParticipant var3 = this.adapter.participant.get();
         return var3 != null && var2 == var3 ? this.adapter : var2;
      }

      @Override
      public void execute() {
         GrimCombatCoordinator.Intent var1 = this.current();
         if (var1 != null) {
            var1.execute();
         }
      }
   }
}
