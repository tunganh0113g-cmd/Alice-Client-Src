package com.nnpg.aliceclient.core.event.events;

public abstract class SendMovementPacketsEvent {
   private SendMovementPacketsEvent() {
   }

   public static final class Post extends SendMovementPacketsEvent {
      private static final SendMovementPacketsEvent.Post INSTANCE = new SendMovementPacketsEvent.Post();

      private Post() {
      }

      public static SendMovementPacketsEvent.Post get() {
         return INSTANCE;
      }
   }

   public static final class Pre extends SendMovementPacketsEvent {
      private static final SendMovementPacketsEvent.Pre INSTANCE = new SendMovementPacketsEvent.Pre();

      private Pre() {
      }

      public static SendMovementPacketsEvent.Pre get() {
         return INSTANCE;
      }
   }
}
