package com.nnpg.aliceclient.access.b;

public record pb(String listener, Class<?> eventType, Throwable error, long count) {
   private final String a;
   private final Class<?> b;
   private final Throwable c;
   private final long d;

   public pb(String listener, Class<?> eventType, Throwable error, long count) {
      this.a = listener;
      this.b = eventType;
      this.c = error;
      this.d = count;
   }
}
