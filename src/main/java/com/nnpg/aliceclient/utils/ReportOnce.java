package com.nnpg.aliceclient.utils;

import java.util.Map;
import java.util.TreeMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class ReportOnce {
   private static final Logger LOG = LoggerFactory.getLogger("ALICE Client/ReportOnce");
   private static final Map<String, AtomicLong> COUNTS = new ConcurrentHashMap<>();
private ReportOnce() {
   }

   public static void report(String var0, Throwable var1) {
      if (var1 instanceof VirtualMachineError var3) {
         throw var3;
      } else {
         AtomicLong var2 = COUNTS.computeIfAbsent(var0, var0x -> new AtomicLong());
         if (var2.getAndIncrement() == 0L) {
            LOG.error("{} failed (later failures here are only counted)", var0, var1);
         }
      }
   }

   public static Map<String, Long> counts() {
      TreeMap var0 = new TreeMap();
      COUNTS.forEach((var1, var2) -> var0.put(var1, var2.get()));
      return var0;
   }

}
