package com.nnpg.aliceclient.access.b;

import java.io.IOException;
import java.nio.file.Path;

public interface on {
   byte[] protect(byte[] var1) throws IOException;

   byte[] unprotect(byte[] var1) throws IOException;

   static on fileKey(Path var0) {
      return new ms(var0);
   }
}
