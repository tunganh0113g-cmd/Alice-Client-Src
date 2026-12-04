package com.nnpg.aliceclient.core.keybind;

import java.util.Objects;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.util.InputUtil;
import net.minecraft.nbt.NbtCompound;
import org.lwjgl.glfw.GLFW;

public class Keybind {
   private static final int UNBOUND = -1;
   private boolean isKey = true;
   private int value = -1;
   private int modifiers;
private Keybind() {
   }

   private Keybind(boolean var1, int var2, int var3) {
      this.set(var1, var2, var3);
   }

   public static Keybind none() {
      return new Keybind();
   }

   public static Keybind fromKey(int var0) {
      return new Keybind(true, var0, 0);
   }

   public static Keybind fromKeys(int var0, int var1) {
      return new Keybind(true, var0, var1);
   }

   public static Keybind fromButton(int var0) {
      return new Keybind(false, var0, 0);
   }

   public boolean isSet() {
      return this.value != -1;
   }

   public boolean isKey() {
      return this.isKey;
   }

   public int getValue() {
      return this.value;
   }

   public int getModifiers() {
      return this.modifiers;
   }

   public boolean hasMods() {
      return this.isKey && this.modifiers != 0;
   }

   public void set(boolean var1, int var2, int var3) {
      this.isKey = var1;
      this.value = var2;
      this.modifiers = var1 ? var3 : 0;
   }

   public Keybind set(Keybind var1) {
      this.set(var1.isKey, var1.value, var1.modifiers);
      return this;
   }

   public void reset() {
      this.set(true, -1, 0);
   }

   public boolean matches(boolean var1, int var2, int var3) {
      return this.isSet() && this.isKey == var1 && this.value == var2 ? !this.hasMods() || (var3 & this.modifiers) == this.modifiers : false;
   }

   public boolean isPressed() {
      if (!this.isSet()) {
         return false;
      } else {
         MinecraftClient var1 = MinecraftClient.getInstance();
         if (var1 == null || var1.getWindow() == null) {
            return false;
         } else {
            return this.isKey ? InputUtil.isKeyPressed(var1.getWindow(), this.value) : GLFW.glfwGetMouseButton(var1.getWindow().getHandle(), this.value) == 1;
         }
      }
   }

   public Keybind copy() {
      return new Keybind(this.isKey, this.value, this.modifiers);
   }

   public NbtCompound toTag() {
      NbtCompound var1 = new NbtCompound();
      var1.putBoolean("isKey", this.isKey);
      var1.putInt("value", this.value);
      var1.putInt("modifiers", this.modifiers);
      return var1;
   }

   public Keybind fromTag(NbtCompound var1) {
      this.set(var1.getBoolean("isKey", true), var1.getInt("value", -1), var1.getInt("modifiers", 0));
      return this;
   }

   @Override
   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else {
         return !(var1 instanceof Keybind var2) ? false : this.isKey == var2.isKey && this.value == var2.value && this.modifiers == var2.modifiers;
      }
   }

   @Override
   public int hashCode() {
      return Objects.hash(this.isKey, this.value, this.modifiers);
   }

   @Override
   public String toString() {
      if (!this.isSet()) {
         return "none";
      }

      String var1 = this.isKey ? "key " + this.value : "mouse " + this.value;
      return this.modifiers == 0 ? var1 : var1 + " mods " + this.modifiers;
   }

}
