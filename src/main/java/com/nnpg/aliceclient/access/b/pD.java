package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.core.module.AttachmentScope;
import com.nnpg.aliceclient.core.module.Module;
import net.minecraft.client.input.Input;

public interface pD {
   boolean isActive();

   boolean releasingForwardForMovement();

   boolean ownsMovementInput(Input var1);

   AttachmentScope.Reference<Module> attachmentReference();
}
