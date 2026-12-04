package com.nnpg.aliceclient.bridge;

import java.util.List;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.item.Item;

public interface AutoEatContract {
   boolean isActive();

   boolean wantsMeal(ClientPlayerEntity var1);

   List<Item> blacklist();
}
