package com.nnpg.aliceclient.access.payload;

public final class PayloadConstants {
   public static final int SEED_PREFIX_BYTES = 8;
   public static final long INERT_SEED = 0L;
   public static final String BYTECODE_PREFIX = "ALICE-BC2-";
   public static final int WATERMARK_COUNT = 5;
   public static final int TOKEN_LENGTH = 32;
   public static final String HASHED_RESOURCE_PREFIX = "META-INF/alice/r/";
   public static final String HASHED_RESOURCE_SUFFIX = ".bin";
   public static final String RESOURCE_HASH_DOMAIN = "ALICE-RSRC-1\u0000";
   public static final int RESOURCE_HASH_HEX_LENGTH = 64;
   public static final String CLIENT_NAMESPACE = "com.nnpg.aliceclient.";
   public static final String ENTRY_CLASS = "com.nnpg.aliceclient.AliceClient";
   public static final String ACCESS_NAMESPACE = "com.nnpg.aliceclient.access.";
   public static final String MIXIN_NAMESPACE = "com.nnpg.aliceclient.mixins.";
   public static final String PAYLOAD_ENTRYPOINT = "com.nnpg.aliceclient.payload.PayloadEntry";
   public static final int MAX_RETAINED_BYTES = 33554432;
   public static final int MAX_HASHED_RESOURCES = 512;
   public static final int MAX_HASHED_RESOURCE_BYTES = 16777216;
private PayloadConstants() {
   }

   public static boolean ownsPayloadClass(String var0) {
      return var0 != null
         && var0.startsWith("com.nnpg.aliceclient.")
         && !var0.equals("com.nnpg.aliceclient.AliceClient")
         && !var0.startsWith("com.nnpg.aliceclient.access.")
         && !var0.startsWith("com.nnpg.aliceclient.mixins.");
   }

}
