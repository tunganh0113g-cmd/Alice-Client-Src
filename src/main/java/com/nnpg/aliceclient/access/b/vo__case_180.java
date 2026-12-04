package com.nnpg.aliceclient.access.b;

import com.google.gson.annotations.SerializedName;

public final class vo {
   @SerializedName("runtimeId")
   public String a;
   @SerializedName("seq")
   public long b;
   @SerializedName("nonce")
   public String c;
   @SerializedName("timestamp")
   public String d;
   @SerializedName("nativeAttestation")
   public String e = "";
   @SerializedName("machineFingerprint")
   public String f;
   @SerializedName("tombstone")
   public String g;
   @SerializedName("signature")
   public String h;
}
