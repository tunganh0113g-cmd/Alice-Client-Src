package com.nnpg.aliceclient.core.proxy;

import com.nnpg.aliceclient.access.b.cv;
import io.netty.channel.ChannelHandler;
import io.netty.channel.ChannelPipeline;
import io.netty.handler.proxy.Socks4ProxyHandler;
import io.netty.handler.proxy.Socks5ProxyHandler;
import java.net.InetSocketAddress;
public final class ProxyHandlers {
   public static final String HANDLER_NAME = "alice_proxy";
private ProxyHandlers() {
   }

   public static void installIfEnabled(ChannelPipeline var0) {
      Proxy var1 = cv.a().d();
      if (var1 != null) {
         var0.addFirst("alice_proxy", create(var1));
      }
   }

   public static ChannelHandler create(Proxy var0) {
      InetSocketAddress var1 = new InetSocketAddress(var0.getAddress(), var0.getPort());
      if (var1.isUnresolved()) {
         throw new IllegalStateException("cannot resolve proxy host " + var0.getAddress());
      }

      String var2 = var0.getUsername().isEmpty() ? null : var0.getUsername();
      String var3 = var0.getPassword().isEmpty() ? null : var0.getPassword();

      return (ChannelHandler)(switch (var0.getType()) {
         case SOCKS4 -> new Socks4ProxyHandler(var1, var2);
         case SOCKS5 -> new Socks5ProxyHandler(var1, var2, var3);
      });
   }

}
