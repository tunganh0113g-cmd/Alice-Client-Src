package com.nnpg.aliceclient.core.module;

import com.nnpg.aliceclient.access.b.fQ;
import com.nnpg.aliceclient.access.b.iy;
import com.nnpg.aliceclient.core.event.IListener;
import com.nnpg.aliceclient.core.keybind.Keybind;
import com.nnpg.aliceclient.core.setting.Settings;
import java.util.ArrayList;
import java.util.IllegalFormatException;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import net.minecraft.client.MinecraftClient;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.text.Text;
public abstract class Module {
   public final MinecraftClient mc = MinecraftClient.getInstance();
   public final Category category;
   public final String name;
   public final String title;
   public final String description;
   public final Settings settings = new Settings();
   public final Keybind keybind = Keybind.none();
   public boolean toggleOnBindRelease;
   public boolean runInMainMenu;
   public boolean favorite;
   private Modules registry;
   private boolean active;
   private boolean running;
   private List<IListener> handlers;
   private volatile AttachmentScope attachmentScope = AttachmentScope.closed();
   private volatile AttachmentScope.Reference<Module> attachmentReference = this.attachmentScope.retain(this);
public Module(Category var1, String var2, String var3) {
      this.category = Objects.requireNonNull(var1, "category");
      Objects.requireNonNull(var2, "name");
      if (var2.isBlank()) {
         throw new IllegalArgumentException("Module name must not be blank");
      }

      this.name = var2;
      this.title = fQ.a(var2);
      this.description = var3 == null ? "" : var3;
   }

   public void onActivate() {
   }

   public void onDeactivate() {
   }

   public void onRegistryAttached() {
   }

   public IListener bindAttachmentListener(IListener var1) {
      return var1;
   }

   public void onRegistryDetached() {
   }

   public String getInfoString() {
      return null;
   }

   public List<ModuleAction> actions() {
      return List.of();
   }

   public final boolean isActive() {
      return this.active;
   }

   public final boolean isRunning() {
      return this.running;
   }

   public final AttachmentScope attachmentScope() {
      return this.attachmentScope;
   }

   public final AttachmentScope.Reference<Module> attachmentReference() {
      return this.attachmentReference;
   }

   public final void toggle() {
      Modules var1 = this.registry();
      if (!this.active) {
         if (!var1.isOpen()) {
            return;
         }

         this.active = true;
         var1.pp$fcdfc3c7$activated(this);
         if (var1.pp$fcdfc3c7$shouldRun(this) && !this.start()) {
            this.markInactive();
         }
      } else {
         this.stop();
         this.markInactive();
      }
   }

   public final void enable() {
      if (!this.active) {
         this.toggle();
      }
   }

   public final void disable() {
      if (this.active) {
         this.toggle();
      }
   }

   public void info(String var1, Object... var2) {
      this.send(ModuleMessages.Level.INFO, Text.literal(pp$fcdfc3c7$format(var1, var2)));
   }

   public void info(Text var1) {
      this.send(ModuleMessages.Level.INFO, var1);
   }

   public void warning(String var1, Object... var2) {
      this.send(ModuleMessages.Level.WARNING, Text.literal(pp$fcdfc3c7$format(var1, var2)));
   }

   public void error(String var1, Object... var2) {
      this.send(ModuleMessages.Level.ERROR, Text.literal(pp$fcdfc3c7$format(var1, var2)));
   }

   public NbtCompound toTag() {
      NbtCompound var1 = new NbtCompound();
      var1.putString("name", this.name);
      var1.putBoolean("active", this.active);
      var1.put("keybind", this.keybind.toTag());
      var1.putBoolean("toggleOnKeyRelease", this.toggleOnBindRelease);
      if (this.favorite) {
         var1.putBoolean("favorite", true);
      }

      var1.put("settings", this.settings.toTag());
      return var1;
   }

   public Module fromTag(NbtCompound var1) {
      var1.getCompound("keybind").ifPresent(this.keybind::fromTag);
      this.toggleOnBindRelease = var1.getBoolean("toggleOnKeyRelease", this.toggleOnBindRelease);
      this.favorite = var1.getBoolean("favorite", false);
      var1.getCompound("settings").ifPresent(this.settings::fromTag);
      if (var1.getBoolean("active", false) != this.active) {
         this.toggle();
      }

      return this;
   }

   @Override
   public String toString() {
      return this.name;
   }

   public final void pp$fcdfc3c7$attach(Modules var1) {
      if (this.registry != null && this.registry != var1) {
         throw new IllegalStateException("Module " + this.name + " is already in another registry");
      }

      Modules var2 = this.registry;
      this.registry = var1;
      boolean var3 = false;
      AttachmentScope var4 = null;
      boolean var5 = false;

      try {
         this.handlers();
         if (var2 == null) {
            var3 = true;
            var4 = new AttachmentScope();
            this.attachmentScope = var4;
            this.attachmentReference = var4.retain(this);
            this.onRegistryAttached();
            ArrayList var6 = new ArrayList(this.handlers.size());

            for (IListener var8 : this.handlers) {
               Module.Gated var9 = (Module.Gated)var8;
               IListener var10 = Objects.requireNonNull(this.bindAttachmentListener(var9.delegate), "attachment listener");
               if (var10 == var9.delegate) {
                  var6.add(var8);
               } else {
                  if (var10.getTarget() != var9.getTarget() || var10.getPriority() != var9.getPriority() || !Objects.equals(var10.getName(), var9.getName())) {
                     throw new IllegalStateException("Attachment listener metadata changed: " + var9.getName());
                  }

                  var6.add(new Module.Gated(var10, var1));
               }
            }

            this.handlers = List.copyOf(var6);
         }

         var5 = true;
      } catch (RuntimeException | LinkageError var16) {
         if (var3) {
            try {
               this.onRegistryDetached();
            } catch (RuntimeException | LinkageError var15) {
               var16.addSuppressed(var15);
            }
         }

         this.registry = var2;
         if (var2 == null) {
            this.handlers = null;
         }

         throw var16;
      } finally {
         if (var4 != null && !var5) {
            var4.close();
         }
      }
   }

   public final void pp$fcdfc3c7$detach() {
      try {
         if (this.registry != null) {
            this.onRegistryDetached();
         }
      } finally {
         try {
            this.attachmentScope.close();
         } finally {
            this.registry = null;
            this.handlers = null;
         }
      }
   }

   public final boolean pp$fcdfc3c7$isAttachedTo(Modules var1) {
      return this.registry == var1;
   }

   public final void pp$fcdfc3c7$sessionStarted() {
      if (this.active && !this.running && this.registry.isOpen() && this.registry.pp$fcdfc3c7$shouldRun(this) && !this.start()) {
         this.markInactive();
      }
   }

   public final void pp$fcdfc3c7$sessionEnded() {
      this.stop();
   }

   private Modules registry() {
      if (this.registry == null) {
         throw new IllegalStateException("Module " + this.name + " has not been added to Modules");
      } else {
         return this.registry;
      }
   }

   private boolean start() {
      if (this.running) {
         return true;
      }

      this.running = true;

      for (IListener var2 : this.handlers()) {
         this.registry.pp$fcdfc3c7$bus().subscribe(var2);
      }

      try {
         this.onActivate();
         return true;
      } catch (VirtualMachineError var3) {
         throw var3;
      } catch (Throwable var4) {
         this.unsubscribeHandlers();
         this.running = false;
         this.registry.pp$fcdfc3c7$reportFailure(this, "onActivate", var4);
         return false;
      }
   }

   private void stop() {
      if (this.running) {
         this.running = false;
         this.unsubscribeHandlers();

         try {
            this.onDeactivate();
         } catch (VirtualMachineError var2) {
            throw var2;
         } catch (Throwable var3) {
            this.registry.pp$fcdfc3c7$reportFailure(this, "onDeactivate", var3);
         }
      }
   }

   private void markInactive() {
      if (this.active) {
         this.active = false;
         this.registry.pp$fcdfc3c7$deactivated(this);
      }
   }

   private void unsubscribeHandlers() {
      for (IListener var2 : this.handlers()) {
         this.registry.pp$fcdfc3c7$bus().unsubscribe(var2);
      }
   }

   private List<IListener> handlers() {
      if (this.handlers == null) {
         ArrayList var1 = new ArrayList();

         for (IListener var3 : iy.a(this, Module.class)) {
            var1.add(new Module.Gated(var3, this.registry));
         }

         this.handlers = List.copyOf(var1);
      }

      return this.handlers;
   }

   private void send(ModuleMessages.Level var1, Text var2) {
      this.registry().pp$fcdfc3c7$messages().send(this, var1, var2);
   }

   public static String pp$fcdfc3c7$format(String var0, Object... var1) {
      if (var0 == null) {
         return "null";
      }

      if (var1 != null && var1.length != 0) {
         try {
            return String.format(Locale.ROOT, var0, var1);
         } catch (IllegalFormatException var8) {
            StringBuilder var3 = new StringBuilder(var0);

            for (Object var7 : var1) {
               var3.append(' ').append(var7);
            }

            return var3.toString();
         }
      } else {
         return var0;
      }
   }

private static final class Gated implements IListener {
      private final IListener delegate;
      private final Modules registry;

      public Gated(IListener var1, Modules var2) {
         this.delegate = var1;
         this.registry = var2;
      }

      @Override
      public Class<?> getTarget() {
         return this.delegate.getTarget();
      }

      @Override
      public int getPriority() {
         return this.delegate.getPriority();
      }

      @Override
      public void call(Object var1) {
         if (this.registry.isOpen()) {
            this.delegate.call(var1);
         }
      }

      @Override
      public String getName() {
         return this.delegate.getName();
      }

      @Override
      public String toString() {
         return this.delegate.toString();
      }
   }
}
