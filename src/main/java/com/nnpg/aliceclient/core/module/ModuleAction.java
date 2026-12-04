package com.nnpg.aliceclient.core.module;

import java.util.Objects;
import java.util.function.Supplier;
public record ModuleAction(String label, Runnable run, Supplier<String> status, String tooltip) {
public ModuleAction(String label, Runnable run, Supplier<String> status, String tooltip) {
      Objects.requireNonNull(label, "label");
      Objects.requireNonNull(run, "run");
      this.label = label;
      this.run = run;
      this.status = status;
      this.tooltip = tooltip;
   }

   public ModuleAction(String var1, Runnable var2) {
      this(var1, var2, null, null);
   }

}
