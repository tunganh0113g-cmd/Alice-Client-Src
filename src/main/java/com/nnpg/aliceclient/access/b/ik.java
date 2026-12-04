package com.nnpg.aliceclient.access.b;

import java.security.GeneralSecurityException;

public interface ik {
   String keyHash() throws GeneralSecurityException;

   String sign(String var1) throws GeneralSecurityException;
}
