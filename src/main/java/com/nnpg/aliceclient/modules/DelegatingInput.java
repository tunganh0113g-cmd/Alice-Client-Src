package com.nnpg.aliceclient.modules;

import net.minecraft.client.input.Input;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.util.PlayerInput;
import net.minecraft.util.math.Vec2f;

public abstract class DelegatingInput extends Input {
   private Input delegate;
   private boolean dead;

   public DelegatingInput(Input var1) {
      this.delegate = var1;
      this.copyDelegateState();
   }

   public final Input delegate() {
      return this.delegate;
   }

   public final void pp$2ef9c39d$setDelegate(Input var1) {
      this.delegate = var1;
   }

   public final void kill() {
      this.dead = true;
   }

   public final boolean isDead() {
      return this.dead;
   }

   public void tick() {
      this.delegate.tick();
      this.copyDelegateState();
      if (!this.dead) {
         this.onActiveTick();
      }
   }

   public void onActiveTick() {
   }

   public static boolean spliceOut(ClientPlayerEntity var0, DelegatingInput var1) {
      if (var1 == null) {
         return false;
      }

      var1.kill();
      if (var0 == null) {
         return false;
      }

      if (var0.input == var1) {
         var0.input = var1.delegate();
         return true;
      }

      Input var2 = var0.input;

      while (var2 instanceof DelegatingInput) {
         DelegatingInput var3 = (DelegatingInput)var2;
         if (var3.delegate() == var1) {
            var3.pp$2ef9c39d$setDelegate(var1.delegate());
            return true;
         }

         var2 = var3.delegate();
      }

      return false;
   }

   public static boolean chainContains(ClientPlayerEntity var0, DelegatingInput var1) {
      if (var0 != null && var1 != null && !var1.isDead()) {
         Input var2 = var0.input;

         while (var2 instanceof DelegatingInput) {
            DelegatingInput var3 = (DelegatingInput)var2;
            if (var3 == var1) {
               return true;
            }

            var2 = var3.delegate();
         }

         return false;
      } else {
         return false;
      }
   }

   public final void copyDelegateState() {
      this.playerInput = this.delegate.playerInput == null ? PlayerInput.DEFAULT : this.delegate.playerInput;
      this.movementVector = this.delegate.getMovementInput() == null ? Vec2f.ZERO : this.delegate.getMovementInput();
   }

   public final void setState(PlayerInput var1, Vec2f var2) {
      this.playerInput = var1 == null ? PlayerInput.DEFAULT : var1;
      this.movementVector = var2 == null ? Vec2f.ZERO : var2;
   }
}
