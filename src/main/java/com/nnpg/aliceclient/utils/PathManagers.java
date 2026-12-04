package com.nnpg.aliceclient.utils;

import com.nnpg.aliceclient.AliceClient;
import com.nnpg.aliceclient.bridge.PathManagerFactory;
import java.lang.reflect.Method;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.Function;
public final class PathManagers {
   public static final String BARITONE_API = "baritone.api.BaritoneAPI";
   private static final PathManagers.PathManager IDLE = new PathManagers.Idle();
   private static final PathManagers.PathManager BRIDGE_DELEGATE = new PathManagers.BridgePathManager();
private PathManagers() {
   }

   public static PathManagers.PathManager get() {
      return BRIDGE_DELEGATE;
   }

   public static PathManagers.PathManager getPathManager() {
      return get();
   }

   public static PathManagers.PathManager pp$5e1649ef$resolve(Function<String, Class<?>> var0) {
      try {
         Class var1 = (Class)var0.apply("baritone.api.BaritoneAPI");
         return var1 == null ? IDLE : new PathManagers.BaritonePathManager(var1);
      } catch (ReflectiveOperationException | RuntimeException | LinkageError var2) {
         AliceClient.LOG.warn("Baritone path check unavailable, reporting not pathing", var2);
         return IDLE;
      }
   }

private static final class BaritonePathManager implements PathManagers.PathManager {
      private final Method providerGetter;
      private final Method primaryGetter;
      private final Method behaviorGetter;
      private final Method pathingGetter;
      private final AtomicBoolean broken = new AtomicBoolean();
public BaritonePathManager(Class<?> var1) throws ReflectiveOperationException {
         this.providerGetter = var1.getMethod("getProvider");
         this.primaryGetter = this.providerGetter.getReturnType().getMethod("getPrimaryBaritone");
         this.behaviorGetter = this.primaryGetter.getReturnType().getMethod("getPathingBehavior");
         this.pathingGetter = this.behaviorGetter.getReturnType().getMethod("isPathing");
      }

      @Override
      public String getName() {
         return "Baritone";
      }

      @Override
      public boolean isPathing() {
         if (this.broken.get()) {
            return false;
         }

         try {
            Object var1 = this.providerGetter.invoke(null);
            Object var2 = var1 == null ? null : this.primaryGetter.invoke(var1);
            Object var3 = var2 == null ? null : this.behaviorGetter.invoke(var2);
            return var3 != null && Boolean.TRUE.equals(this.pathingGetter.invoke(var3));
         } catch (ReflectiveOperationException | RuntimeException | LinkageError var4) {
            if (this.broken.compareAndSet(false, true)) {
               AliceClient.LOG.warn("Baritone path check failed, reporting not pathing from now on", var4);
            }

            return false;
         }
      }

}

   private static final class BridgePathManager implements PathManagers.PathManager {
      @Override
      public String getName() {
         return PathManagerFactory.backendName();
      }

      @Override
      public boolean isPathing() {
         return PathManagerFactory.isPathing();
      }
   }

   private static final class Idle implements PathManagers.PathManager {
@Override
      public String getName() {
         return "None";
      }

      @Override
      public boolean isPathing() {
         return false;
      }

      static {
         _rqJ75iRY1SrNXpg/* $VF was: 4rqJ75iRY1SrNXpg */();
      }

@GeneratedMethod
      private static void _rqJ75iRY1SrNXpg/* $VF was: 4rqJ75iRY1SrNXpg */() {
         "None" = r7bO61LD29Xxpltt(new char[]{'\uda7a', '볞', '쳰', '髊'}, 46741L, 955894835);
      }
   }

   public interface PathManager extends PathManagerFactory.Backend {
      @Override
      String getName();

      @Override
      boolean isPathing();
   }
}
