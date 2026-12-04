package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.core.module.Category;

public record e(Category category, String label) {
   private final Category a;
   private final String b;

   private e(Category category, String label) {
      this.a = category;
      this.b = label;
   }
}
