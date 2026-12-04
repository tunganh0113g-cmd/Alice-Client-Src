package com.nnpg.aliceclient.access.b;

import java.util.UUID;

public record jd(String name, UUID uuid) {
   private final String a;
   private final UUID b;

   public jd(String name, UUID uuid) {
      this.a = name;
      this.b = uuid;
   }
}
