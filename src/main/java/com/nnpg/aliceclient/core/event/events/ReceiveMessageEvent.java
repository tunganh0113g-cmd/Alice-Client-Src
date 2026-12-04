package com.nnpg.aliceclient.core.event.events;

import com.nnpg.aliceclient.core.event.Cancellable;
import net.minecraft.client.gui.hud.MessageIndicator;
import net.minecraft.text.Text;

public final class ReceiveMessageEvent extends Cancellable {
   private static final ReceiveMessageEvent INSTANCE = new ReceiveMessageEvent();
   private Text message;
   private MessageIndicator indicator;
   private boolean modified;
   public int id;

   private ReceiveMessageEvent() {
   }

   public static ReceiveMessageEvent get(Text var0, MessageIndicator var1, int var2) {
      INSTANCE.message = var0;
      INSTANCE.indicator = var1;
      INSTANCE.id = var2;
      INSTANCE.modified = false;
      return INSTANCE;
   }

   public Text getMessage() {
      return this.message;
   }

   public MessageIndicator getIndicator() {
      return this.indicator;
   }

   public void setMessage(Text var1) {
      this.message = var1;
      this.modified = true;
   }

   public void setIndicator(MessageIndicator var1) {
      this.indicator = var1;
      this.modified = true;
   }

   public boolean isModified() {
      return this.modified;
   }
}
