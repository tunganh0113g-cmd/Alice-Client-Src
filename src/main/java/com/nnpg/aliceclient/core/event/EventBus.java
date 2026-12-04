package com.nnpg.aliceclient.core.event;

import com.nnpg.aliceclient.access.b.iy;
import com.nnpg.aliceclient.access.b.pb;
import java.util.Comparator;
import java.util.IdentityHashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.TreeMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.LongAdder;
import java.util.function.Consumer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class EventBus {
   private static final Logger LOG = LoggerFactory.getLogger("ALICE Client/EventBus");
   private static final IListener[] NO_LISTENERS = new IListener[0];
   private static final int[] NO_PRIORITIES = new int[0];
   private final Map<Class<?>, EventBus.Route> routes = new ConcurrentHashMap<>();
   private final Map<String, AtomicLong> failures = new ConcurrentHashMap<>();
   private final Object lock = new Object();
   private final Map<Object, List<IListener>> owners = new IdentityHashMap<>();
   private volatile Consumer<pb> failureSink = EventBus::logFailure;
public <T> T post(T var1) {
      Objects.requireNonNull(var1, "event");
      EventBus.Route var2 = this.route(var1.getClass());
      var2.posts.increment();
      IListener[] var3 = var2.listeners;
      if (var1 instanceof Cancellable var4) {
         var4.setCancelled(false);

         for (IListener var8 : var3) {
            this.call(var8, var1);
            if (var4.isCancelled()) {
               break;
            }
         }
      } else {
         for (IListener var12 : var3) {
            this.call(var12, var1);
         }
      }

      return (T)var1;
   }

   public boolean isListening(Class<?> var1) {
      EventBus.Route var2 = this.routes.get(var1);
      return var2 != null && var2.listeners.length > 0;
   }

   public boolean subscribe(IListener var1) {
      Objects.requireNonNull(var1, "listener");
      synchronized (this.lock) {
         return this.insert(var1);
      }
   }

   public boolean unsubscribe(IListener var1) {
      Objects.requireNonNull(var1, "listener");
      synchronized (this.lock) {
         return this.remove(var1);
      }
   }

   public List<IListener> subscribe(Object var1) {
      Objects.requireNonNull(var1, "owner");
      if (var1 instanceof IListener var9) {
         this.subscribe(var9);
         return List.of(var9);
      } else {
         synchronized (this.lock) {
            List var3 = this.owners.get(var1);
            if (var3 != null) {
               for (IListener var11 : var3) {
                  this.insert(var11);
               }

               return var3;
            } else {
               List var4 = List.copyOf(iy.a(var1, null));
               this.owners.put(var1, var4);

               for (IListener var6 : var4) {
                  this.insert(var6);
               }

               return var4;
            }
         }
      }
   }

   public boolean unsubscribe(Object var1) {
      Objects.requireNonNull(var1, "owner");
      if (var1 instanceof IListener var8) {
         return this.unsubscribe(var8);
      } else {
         synchronized (this.lock) {
            List var3 = this.owners.remove(var1);
            if (var3 == null) {
               return false;
            }

            for (IListener var5 : var3) {
               this.remove(var5);
            }

            return true;
         }
      }
   }

   public boolean isSubscribed(Object var1) {
      if (var1 instanceof IListener var10) {
         EventBus.Route var3 = this.routes.get(var10.getTarget());
         if (var3 == null) {
            return false;
         }

         for (IListener var7 : var3.listeners) {
            if (var7 == var10) {
               return true;
            }
         }

         return false;
      } else {
         synchronized (this.lock) {
            return this.owners.containsKey(var1);
         }
      }
   }

   public void setFailureSink(Consumer<pb> var1) {
      this.failureSink = Objects.requireNonNull(var1, "sink");
   }

   public long failureCount(String var1) {
      AtomicLong var2 = this.failures.get(var1);
      return var2 == null ? 0L : var2.get();
   }

   public Map<String, Long> failureCounts() {
      TreeMap var1 = new TreeMap();
      this.failures.forEach((var1x, var2) -> var1.put(var1x, var2.get()));
      return var1;
   }

   public long postCount(Class<?> var1) {
      EventBus.Route var2 = this.routes.get(var1);
      return var2 == null ? 0L : var2.posts.sum();
   }

   public Map<Class<?>, Long> postCounts() {
      TreeMap var1 = new TreeMap<>(Comparator.comparing(Class::getName));
      this.routes.forEach((var1x, var2) -> var1.put(var1x, var2.posts.sum()));
      return new LinkedHashMap<>(var1);
   }

   private EventBus.Route route(Class<?> var1) {
      EventBus.Route var2 = this.routes.get(var1);
      return var2 != null ? var2 : this.routes.computeIfAbsent(var1, var0 -> new EventBus.Route());
   }

   private void call(IListener var1, Object var2) {
      try {
         var1.call(var2);
      } catch (VirtualMachineError var4) {
         throw var4;
      } catch (Throwable var5) {
         this.recordFailure(var1, var2, var5);
      }
   }

   private void recordFailure(IListener var1, Object var2, Throwable var3) {
      String var4 = nameOf(var1);
      long var5 = this.failures.computeIfAbsent(var4, var0 -> new AtomicLong()).incrementAndGet();

      try {
         this.failureSink.accept(new pb(var4, var2.getClass(), var3, var5));
      } catch (VirtualMachineError var8) {
         throw var8;
      } catch (Throwable var9) {
         LOG.error("Event failure sink threw while reporting {}", var4, var9);
      }
   }

   private static String nameOf(IListener var0) {
      try {
         String var1 = var0.getName();
         if (var1 != null) {
            return var1;
         }
      } catch (RuntimeException var2) {
      }

      return var0.getClass().getName();
   }

   private static void logFailure(pb var0) {
      switch (pp$a4d8f9a5$logAction(var0.d())) {
         case STACK_TRACE:
            LOG.error("Event handler {} failed on {}", new Object[]{var0.a(), var0.b().getName(), var0.c()});
            break;
         case SUMMARY:
            LOG.warn("Event handler {} has failed {} times; latest: {}", new Object[]{var0.a(), var0.d(), var0.c().toString()});
         case NONE:
      }
   }

   public static EventBus.LogAction pp$a4d8f9a5$logAction(long var0) {
      if (var0 == 1L) {
         return EventBus.LogAction.STACK_TRACE;
      } else {
         return pp$a4d8f9a5$isPowerOfTen(var0) ? EventBus.LogAction.SUMMARY : EventBus.LogAction.NONE;
      }
   }

   public static boolean pp$a4d8f9a5$isPowerOfTen(long var0) {
      if (var0 < 1L) {
         return false;
      }

      while (var0 % 10L == 0L) {
         var0 /= 10L;
      }

      return var0 == 1L;
   }

   private boolean insert(IListener var1) {
      Class var2 = Objects.requireNonNull(var1.getTarget(), "listener target");
      int var3 = var1.getPriority();
      EventBus.Route var4 = this.route(var2);
      IListener[] var5 = var4.listeners;
      int[] var6 = var4.priorities;

      for (IListener var10 : var5) {
         if (var10 == var1) {
            return false;
         }
      }

      int var11 = var5.length;

      for (int var12 = 0; var12 < var6.length; var12++) {
         if (var6[var12] < var3) {
            var11 = var12;
            break;
         }
      }

      int var13 = var5.length + 1;
      IListener[] var14 = new IListener[var13];
      int[] var15 = new int[var13];
      System.arraycopy(var5, 0, var14, 0, var11);
      System.arraycopy(var6, 0, var15, 0, var11);
      var14[var11] = var1;
      var15[var11] = var3;
      System.arraycopy(var5, var11, var14, var11 + 1, var5.length - var11);
      System.arraycopy(var6, var11, var15, var11 + 1, var6.length - var11);
      var4.priorities = var15;
      var4.listeners = var14;
      return true;
   }

   private boolean remove(IListener var1) {
      EventBus.Route var2 = this.routes.get(var1.getTarget());
      if (var2 == null) {
         return false;
      }

      IListener[] var3 = var2.listeners;
      int var4 = -1;

      for (int var5 = 0; var5 < var3.length; var5++) {
         if (var3[var5] == var1) {
            var4 = var5;
            break;
         }
      }

      if (var4 < 0) {
         return false;
      }

      int var8 = var3.length - 1;
      IListener[] var6 = new IListener[var8];
      int[] var7 = new int[var8];
      System.arraycopy(var3, 0, var6, 0, var4);
      System.arraycopy(var2.priorities, 0, var7, 0, var4);
      System.arraycopy(var3, var4 + 1, var6, var4, var8 - var4);
      System.arraycopy(var2.priorities, var4 + 1, var7, var4, var8 - var4);
      var2.priorities = var7;
      var2.listeners = var8 == 0 ? NO_LISTENERS : var6;
      return true;
   }

public enum LogAction {
      STACK_TRACE,
      SUMMARY,
      NONE;

}

   private static final class Route {
      public volatile IListener[] listeners = EventBus.NO_LISTENERS;
      public int[] priorities = EventBus.NO_PRIORITIES;
      public final LongAdder posts = new LongAdder();
   }
}
