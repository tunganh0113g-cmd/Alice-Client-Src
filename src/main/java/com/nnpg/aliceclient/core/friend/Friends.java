package com.nnpg.aliceclient.core.friend;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.UUID;
import net.minecraft.entity.player.PlayerEntity;
public final class Friends implements Iterable<Friend> {
   private final List<Friend> friends = new ArrayList<>();
public static Friends get() {
      return Friends.Global.INSTANCE;
   }

   public boolean add(Friend var1) {
      Objects.requireNonNull(var1, "friend");
      if (!Friend.isValidName(var1.getName())) {
         return false;
      }

      for (Friend var3 : this.friends) {
         if (var3.getName().equalsIgnoreCase(var1.getName())) {
            return false;
         }

         if (sameUuid(var3.getUuid(), var1.getUuid())) {
            return false;
         }
      }

      this.friends.add(var1);
      return true;
   }

   public boolean remove(Friend var1) {
      if (var1 == null) {
         return false;
      }

      int var2 = this.indexOf(var1.getName(), var1.getUuid());
      if (var2 < 0) {
         return false;
      }

      this.friends.remove(var2);
      return true;
   }

   public Friend get(String var1) {
      return this.get(var1, null);
   }

   public Friend get(PlayerEntity var1) {
      return var1 == null ? null : this.get(var1.getName().getString(), var1.getUuid());
   }

   public Friend get(String var1, UUID var2) {
      int var3 = this.indexOf(var1, var2);
      return var3 < 0 ? null : this.friends.get(var3);
   }

   public boolean isFriend(PlayerEntity var1) {
      return this.get(var1) != null;
   }

   public boolean isFriend(String var1) {
      return this.get(var1) != null;
   }

   public boolean isFriend(String var1, UUID var2) {
      return this.get(var1, var2) != null;
   }

   public boolean shouldAttack(PlayerEntity var1) {
      return !this.isFriend(var1);
   }

   public boolean shouldAttack(String var1, UUID var2) {
      return !this.isFriend(var1, var2);
   }

   public int count() {
      return this.friends.size();
   }

   public boolean isEmpty() {
      return this.friends.isEmpty();
   }

   public List<Friend> getAll() {
      return List.copyOf(this.friends);
   }

   @Override
   public Iterator<Friend> iterator() {
      return List.copyOf(this.friends).iterator();
   }

   public int replaceAll(Collection<Friend> var1) {
      List var2 = List.copyOf(var1);
      this.friends.clear();
      int var3 = 0;

      for (Friend var5 : var2) {
         if (!this.add(var5)) {
            var3++;
         }
      }

      return var3;
   }

   private int indexOf(String var1, UUID var2) {
      if (var2 != null) {
         for (int var3 = 0; var3 < this.friends.size(); var3++) {
            if (var2.equals(this.friends.get(var3).getUuid())) {
               return var3;
            }
         }
      }

      if (var1 == null) {
         return -1;
      }

      for (int var5 = 0; var5 < this.friends.size(); var5++) {
         Friend var4 = this.friends.get(var5);
         if ((var2 == null || var4.getUuid() == null) && var4.getName().equalsIgnoreCase(var1)) {
            return var5;
         }
      }

      return -1;
   }

   private static boolean sameUuid(UUID var0, UUID var1) {
      return var0 != null && var0.equals(var1);
   }

private static final class Global {
      public static final Friends INSTANCE = new Friends();
   }
}
