package com.nnpg.aliceclient.access.b;

public record in(boolean alive, long latencyMs, boolean handshake, String message) {
   private final boolean a;
   private final long b;
   private final boolean c;
   private final String d;
public in(boolean alive, long latencyMs, boolean handshake, String message) {
      if (message == null) {
         message = "";
      }

      if (alive && latencyMs < (Long.parseUnsignedLong("8gm9m2jd9abob", 32) ^ -8621800548429648117L)) {
         throw new IllegalArgumentException("a live proxy needs a latency");
      }

      this.a = alive;
      this.b = latencyMs;
      this.c = handshake;
      this.d = message;
   }

   public static in a(long var0, boolean var2) {
      return new in((boolean)((int)35552729L ^ true), var0, var2, "");
   }

   public static in b(String var0) {
      return new in(
         (boolean)(0), Long.parseUnsignedLong("1d50o3nbsm1oa", 32) ^ -1626951881841116939L, (boolean)((int)-953591493L ^ true), var0
      );
   }

   public boolean c() {
      return this.a;
   }

   public long d() {
      return this.b;
   }

   public boolean e() {
      return this.c;
   }

   public String f() {
      return this.d;
   }

}
