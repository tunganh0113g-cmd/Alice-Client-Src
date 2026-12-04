package com.nnpg.aliceclient.core.friend;

import java.util.Objects;
import java.util.Optional;
import java.util.UUID;
import net.minecraft.nbt.NbtCompound;
public final class Friend {
   public static final String KEY_NAME = "name";
   public static final String KEY_UUID = "uuid";
   private final String name;
   private final UUID uuid;
public Friend(String var1, UUID var2) {
      this.name = Objects.requireNonNull(var1, "name");
      this.uuid = var2;
   }

   public Friend(String var1) {
      this(var1, null);
   }

   public String getName() {
      return this.name;
   }

   public UUID getUuid() {
      return this.uuid;
   }

   public static boolean isValidName(String var0) {
      return var0 != null && !var0.isBlank() && var0.chars().noneMatch(Character::isWhitespace);
   }

   public NbtCompound toTag() {
      NbtCompound var1 = new NbtCompound();
      var1.putString("name", this.name);
      if (this.uuid != null) {
         var1.putString("uuid", this.uuid.toString());
      }

      return var1;
   }

   public static Optional<Friend> fromTag(NbtCompound var0) {
      String var1 = var0.getString("name", "");
      if (!isValidName(var1)) {
         return Optional.empty();
      }

      if (!var0.contains("uuid")) {
         return Optional.of(new Friend(var1));
      }

      UUID var2 = parseUuid(var0.getString("uuid", ""));
      return var2 == null ? Optional.empty() : Optional.of(new Friend(var1, var2));
   }

   private static UUID parseUuid(String var0) {
      try {
         return UUID.fromString(var0);
      } catch (IllegalArgumentException var2) {
         return null;
      }
   }

   @Override
   public String toString() {
      return this.uuid == null
         ? "Friend[" + this.name + "]"
         : "Friend[" + this.name + " " + this.uuid + "]";
   }

}
