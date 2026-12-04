package com.nnpg.aliceclient.access.payload;

public interface PayloadRuntimeHost {
   long authorizeShard(Class<?> var1);

   default long shardSealHash() {
      return 0L;
   }

   default boolean leaseAuthorized() {
      return false;
   }

   default String communityRequest(String var1) throws Exception {
      return null;
   }

   default void revokeShard() {
   }
}
