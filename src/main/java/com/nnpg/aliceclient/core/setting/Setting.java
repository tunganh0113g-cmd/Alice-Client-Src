package com.nnpg.aliceclient.core.setting;

import com.nnpg.aliceclient.access.b.fQ;
import java.util.Objects;
import java.util.function.Consumer;
import java.util.function.Supplier;
import net.minecraft.nbt.NbtElement;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public abstract class Setting<T> implements Supplier<T> {
   public static final Logger LOG = LoggerFactory.getLogger("ALICE Client/Settings");
   public final String name;
   public final String title;
   public final String description;
   public final T defaultValue;
   public T value;
   private final IVisible visible;
   private final Consumer<T> onChanged;
public Setting(String var1, String var2, T var3, Consumer<T> var4, IVisible var5) {
      Objects.requireNonNull(var1, "name");
      if (var1.isBlank()) {
         throw new IllegalArgumentException("Setting name must not be blank");
      }

      this.name = var1;
      this.title = fQ.a(var1);
      this.description = var2 == null ? "" : var2;
      this.defaultValue = Objects.requireNonNull((T)var3, () -> "default value of setting " + var1);
      this.onChanged = var4;
      this.visible = var5;
      this.value = this.copy((T)var3);
   }

   @Override
   public T get() {
      return this.value;
   }

   public boolean set(T var1) {
      if (var1 != null && this.isValueValid((T)var1)) {
         this.value = this.copy((T)var1);
         this.onChanged();
         return true;
      } else {
         return false;
      }
   }

   public void reset() {
      this.value = this.copy(this.defaultValue);
      this.onChanged();
   }

   public T getDefaultValue() {
      return this.defaultValue;
   }

   public boolean isVisible() {
      return this.visible == null || this.visible.isVisible();
   }

   public boolean isChanged() {
      return !Objects.equals(this.value, this.defaultValue);
   }

   public boolean parse(String var1) {
      if (var1 == null) {
         return false;
      }

      Object var2;
      try {
         var2 = this.parseValue(var1.trim());
      } catch (RuntimeException var4) {
         return false;
      }

      return var2 != null && this.set((T)var2);
   }

   public void onChanged() {
      if (this.onChanged != null) {
         this.onChanged.accept(this.value);
      }
   }

   @Override
   public String toString() {
      return this.valueToString(this.value);
   }

   public abstract boolean isValueValid(T var1);

   public abstract T parseValue(String var1);

   public abstract NbtElement save(T var1);

   public abstract T load(NbtElement var1);

   public T copy(T var1) {
      return (T)var1;
   }

   public String valueToString(T var1) {
      return String.valueOf(var1);
   }

   public final void checkDefault() {
      if (!this.isValueValid(this.defaultValue)) {
         LOG.warn("Setting {} has a default value outside its bounds: {}", this.name, this.valueToString(this.defaultValue));
      }
   }

   public final NbtElement pp$31e7d4a0$saveValue() {
      return this.save(this.value);
   }

   public final boolean pp$31e7d4a0$loadValue(NbtElement var1) {
      Object var2;
      try {
         var2 = this.load(var1);
      } catch (RuntimeException var4) {
         var2 = null;
      }

      if (var2 != null && this.isValueValid((T)var2)) {
         this.value = this.copy((T)var2);
         this.onChanged();
         return true;
      } else {
         this.reset();
         return false;
      }
   }

public abstract static class SettingBuilder<B extends Setting.SettingBuilder<B, V, S>, V, S extends Setting<V>> {
      public String name;
      public String description = "";
      public V defaultValue;
      public IVisible visible;
      public Consumer<V> onChanged;

      public SettingBuilder(V var1) {
         this.defaultValue = (V)var1;
      }

      public B name(String var1) {
         this.name = var1;
         return this.self();
      }

      public B description(String var1) {
         this.description = var1;
         return this.self();
      }

      public B defaultValue(V var1) {
         this.defaultValue = (V)var1;
         return this.self();
      }

      public B visible(IVisible var1) {
         this.visible = var1;
         return this.self();
      }

      public B onChanged(Consumer<V> var1) {
         this.onChanged = var1;
         return this.self();
      }

      public abstract S build();

      public final B self() {
         return (B)this;
      }
   }
}
