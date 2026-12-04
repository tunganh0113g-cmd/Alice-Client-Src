package com.nnpg.aliceclient.core.account;

import java.nio.charset.StandardCharsets;
import java.util.Locale;
import java.util.Objects;
import java.util.Optional;
import java.util.UUID;
import java.util.regex.Pattern;
import net.minecraft.nbt.NbtCompound;
public final class Account {
   public static final String KEY_TYPE = "type";
   public static final String KEY_NAME = "name";
   private static final String OFFLINE_PREFIX = "OfflinePlayer:";
   private static final Pattern NAME = Pattern.compile("[A-Za-z0-9_]{3,16}");
   private final AccountType type;
   private final String name;
   private final UUID uuid;
private Account(AccountType var1, String var2, UUID var3) {
      this.type = var1;
      this.name = var2;
      this.uuid = var3;
   }

   public static Account offline(String var0) {
      if (!isValidName(var0)) {
         throw new IllegalArgumentException("Invalid offline account name: " + var0);
      } else {
         return new Account(AccountType.OFFLINE, var0, offlineUuid(var0));
      }
   }

   public static boolean isValidName(String var0) {
      return var0 != null && NAME.matcher(var0).matches();
   }

   public static UUID offlineUuid(String var0) {
      Objects.requireNonNull(var0, "name");
      return UUID.nameUUIDFromBytes(("OfflinePlayer:" + var0).getBytes(StandardCharsets.UTF_8));
   }

   public AccountType getType() {
      return this.type;
   }

   public String getName() {
      return this.name;
   }

   public UUID getUuid() {
      return this.uuid;
   }

   public NbtCompound toTag() {
      NbtCompound var1 = new NbtCompound();
      var1.putString("type", this.type.name());
      var1.putString("name", this.name);
      return var1;
   }

   public static Optional<Account> fromTag(NbtCompound var0) {
      Optional var1 = AccountType.fromName(var0.getString("type", ""));
      String var2 = var0.getString("name", "");
      if (!var1.isEmpty() && isValidName(var2)) {
         switch ((AccountType)var1.get()) {
            case OFFLINE:
               return Optional.of(offline(var2));
            default:
               throw new MatchException(null, null);
         }
      } else {
         return Optional.empty();
      }
   }

   @Override
   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else {
         return !(var1 instanceof Account var2) ? false : this.type == var2.type && this.name.equalsIgnoreCase(var2.name);
      }
   }

   @Override
   public int hashCode() {
      return Objects.hash(this.type, this.name.toLowerCase(Locale.ROOT));
   }

   @Override
   public String toString() {
      return "Account[" + this.type + " " + this.name + "]";
   }

}
