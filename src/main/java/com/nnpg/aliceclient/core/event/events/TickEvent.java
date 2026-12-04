package com.nnpg.aliceclient.core.event.events;

public abstract class TickEvent {
   private TickEvent() {
   }

   public static final class Post extends TickEvent {
      private static final TickEvent.Post INSTANCE = new TickEvent.Post();

      private Post() {
      }

      public static TickEvent.Post get() {
         return INSTANCE;
      }
   }

   public static final class Pre extends TickEvent {
      private static final TickEvent.Pre INSTANCE = new TickEvent.Pre();

      private Pre() {
      }

      public static TickEvent.Pre get() {
         return INSTANCE;
      }
   }
}
