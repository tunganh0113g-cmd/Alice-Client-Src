package com.nnpg.aliceclient.bridge.port18;

import net.minecraft.client.input.Input;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;

public interface KillAuraPlusPlusContract {
   boolean v1Running();

   boolean dispatchingAttack(Entity var1);

   PlayerEntity criticalsTarget();

   int ticksUntilCriticalAttack();

   PlayerEntity knockbackPreAimTarget();

   boolean canFollow();

   PlayerEntity followTarget(PlayerEntity var1, double var2);

   PlayerEntity strafeTarget();

   double strafeRange();

   boolean ownsMovementInput(Input var1);
}
