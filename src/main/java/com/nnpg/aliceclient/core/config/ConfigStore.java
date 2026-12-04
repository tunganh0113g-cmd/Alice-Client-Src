package com.nnpg.aliceclient.core.config;

import com.nnpg.aliceclient.core.event.AliceHandler;
import com.nnpg.aliceclient.core.event.events.TickEvent;
import java.io.IOException;
import java.nio.file.AtomicMoveNotSupportedException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.function.LongSupplier;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.nbt.NbtIo;
import net.minecraft.nbt.NbtSizeTracker;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class ConfigStore {
   public static final int AUTOSAVE_TICKS = 20;
   public static final String EXTENSION = ".nbt";
   private static final Logger LOG = LoggerFactory.getLogger("ALICE Client/Config");
   private final Path directory;
   private final LongSupplier clock;
   private final List<ConfigStore.Entry> entries = new ArrayList<>();
   private int ticks;
public ConfigStore(Path var1) {
      this(var1, System::currentTimeMillis);
   }

   public ConfigStore(Path var1, LongSupplier var2) {
      this.directory = Objects.requireNonNull(var1, "directory");
      this.clock = var2;
   }

   public Path getDirectory() {
      return this.directory;
   }

   public void register(ConfigSystem var1) {
      Objects.requireNonNull(var1, "system");
      if (this.entry(var1) == null) {
         this.entries.add(new ConfigStore.Entry(var1));
      }
   }

   public Path fileOf(ConfigSystem var1) {
      return this.directory.resolve(var1.name() + ".nbt");
   }

   public void loadAll() {
      for (ConfigStore.Entry var2 : this.entries) {
         this.load(var2);
      }
   }

   public boolean load(ConfigSystem var1) {
      ConfigStore.Entry var2 = this.entry(var1);
      if (var2 == null) {
         throw new IllegalArgumentException("Not registered: " + var1.name());
      } else {
         return this.load(var2);
      }
   }

   public int saveChanged() {
      int var1 = 0;

      for (ConfigStore.Entry var3 : this.entries) {
         if (this.save(var3, false)) {
            var1++;
         }
      }

      return var1;
   }

   public void saveAll() {
      for (ConfigStore.Entry var2 : this.entries) {
         this.save(var2, true);
      }
   }

   @AliceHandler(order = 0)
   private void onTick(TickEvent.Post var1) {
      if (++this.ticks >= 20) {
         this.ticks = 0;
         this.saveChanged();
      }
   }

   private ConfigStore.Entry entry(ConfigSystem var1) {
      for (ConfigStore.Entry var3 : this.entries) {
         if (var3.system == var1) {
            return var3;
         }
      }

      return null;
   }

   private boolean load(ConfigStore.Entry var1) {
      Path var2 = this.fileOf(var1.system);
      deleteQuietly(temporaryOf(var2));
      if (!Files.isRegularFile(var2)) {
         return false;
      }

      try {
         NbtCompound var3 = NbtIo.readCompressed(var2, NbtSizeTracker.ofUnlimitedBytes());
         var1.system.fromTag(var3);
         var1.lastSaved = var1.system.toTag();
         return true;
      } catch (IOException | RuntimeException var7) {
         Path var4 = var2.resolveSibling(var2.getFileName() + ".corrupt-" + this.clock.getAsLong());
         LOG.error("Config {} could not be loaded; moved it to {} and kept defaults", new Object[]{var2, var4.getFileName(), var7});

         try {
            Files.move(var2, var4, StandardCopyOption.REPLACE_EXISTING);
         } catch (IOException var6) {
            LOG.error("Could not move unreadable config {} aside", var2, var6);
         }

         return false;
      }
   }

   private boolean save(ConfigStore.Entry var1, boolean var2) {
      NbtCompound var3;
      try {
         var3 = var1.system.toTag();
      } catch (RuntimeException var9) {
         LOG.error("Config {} could not be serialised", var1.system.name(), var9);
         return false;
      }

      if (!var2 && var3.equals(var1.lastSaved)) {
         return false;
      }

      Path var4 = this.fileOf(var1.system);
      Path var5 = temporaryOf(var4);

      try {
         Files.createDirectories(this.directory);
         NbtIo.writeCompressed(var3, var5);

         try {
            Files.move(var5, var4, StandardCopyOption.REPLACE_EXISTING, StandardCopyOption.ATOMIC_MOVE);
         } catch (AtomicMoveNotSupportedException var7) {
            Files.move(var5, var4, StandardCopyOption.REPLACE_EXISTING);
         }

         var1.lastSaved = var3;
         return true;
      } catch (IOException var8) {
         LOG.error("Config {} could not be saved", var4, var8);
         deleteQuietly(var5);
         return false;
      }
   }

   private static Path temporaryOf(Path var0) {
      return var0.resolveSibling(var0.getFileName() + ".tmp");
   }

   private static void deleteQuietly(Path var0) {
      try {
         Files.deleteIfExists(var0);
      } catch (IOException var2) {
      }
   }

private static final class Entry {
      public final ConfigSystem system;
      public NbtCompound lastSaved;

      public Entry(ConfigSystem var1) {
         this.system = var1;
      }
   }
}
