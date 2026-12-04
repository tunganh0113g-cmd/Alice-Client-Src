package com.nnpg.aliceclient.core.account;

import java.util.Optional;
public enum AccountType {
   OFFLINE;

public static Optional<AccountType> fromName(String var0) {
      if (var0 == null) {
         return Optional.empty();
      }

      for (AccountType var4 : values()) {
         if (var4.name().equalsIgnoreCase(var0)) {
            return Optional.of(var4);
         }
      }

      return Optional.empty();
   }

}
