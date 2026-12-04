package com.nnpg.aliceclient.mixins;

import java.util.List;
import net.minecraft.client.gui.hud.ChatHud;
import net.minecraft.client.gui.hud.ChatHudLine;
import net.minecraft.client.gui.hud.ChatHudLine.Visible;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(ChatHud.class)
public interface ChatHudAccessor {
   @Accessor("messages")
   List<ChatHudLine> aliceclient$messages();

   @Accessor("visibleMessages")
   List<Visible> aliceclient$visibleMessages();

   @Invoker("refresh")
   void aliceclient$refresh();
}
