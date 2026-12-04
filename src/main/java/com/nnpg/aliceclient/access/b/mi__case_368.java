package com.nnpg.aliceclient.access.b;

import java.util.Map;

public record mi(Map<String, hT> classes, Map<String, hT> resources) {
   private final Map<String, hT> a;
   private final Map<String, hT> b;

   private mi(Map<String, hT> classes, Map<String, hT> resources) {
      this.a = classes;
      this.b = resources;
   }
}
