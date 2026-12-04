package com.nnpg.aliceclient.access.b;

import java.util.List;
import java.util.Objects;

public record vV(String name, List<bc> entries) {
   private final String a;
   private final List<bc> b;
public vV(String name, List<bc> entries) {
      Objects.requireNonNull(name, "name");
      entries = List.copyOf(Objects.requireNonNull(entries, "entries"));
      this.a = name;
      this.b = entries;
   }

}
