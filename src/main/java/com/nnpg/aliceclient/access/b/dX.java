package com.nnpg.aliceclient.access.b;

public record dX(String name, boolean copyInventory, int health, boolean grimSafe) {
   private final String a;
   private final boolean b;
   private final int c;
   private final boolean d;
public dX(String name, boolean copyInventory, int health, boolean grimSafe) {
      this.a = name;
      this.b = copyInventory;
      this.c = health;
      this.d = grimSafe;
   }

   public static dX a() {
      return new dX("AliceDummy", (boolean)((int)-748678355L ^ true), 20, (boolean)((int)-1325858879L ^ true));
   }

   public dX b(String var1) {
      return new dX(var1, this.b, this.c, this.d);
   }

   public String c() {
      return this.a;
   }

   public boolean d() {
      return this.b;
   }

   public int e() {
      return this.c;
   }

   public boolean f() {
      return this.d;
   }

}
