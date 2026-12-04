package com.nnpg.aliceclient.access.b;

import com.nnpg.aliceclient.core.event.events.PacketEvent;
import com.nnpg.aliceclient.core.module.AttachmentScope;
import com.nnpg.aliceclient.core.module.Module;
import com.nnpg.aliceclient.modules.GrimCombatCoordinator;
import java.util.function.UnaryOperator;
import net.minecraft.util.PlayerInput;

public final class bl implements AutoCloseable {
   private final dN a;

   public bl(GrimCombatCoordinator.Participant var1, UnaryOperator<PlayerInput> var2) {
      this.a = new dN(var1, var2);
   }

   private bl(AttachmentScope.Reference<Module> var1) {
      this.a = new dN(var1);
   }

   public static bl a(AttachmentScope.Reference<Module> var0) {
      return new bl(var0);
   }

   @Override
   public void close() {
      this.a.b();
   }

   public void b(Float var1) {
      this.a.e(var1);
   }

   public void c(float var1) {
      this.a.f(var1);
   }

   public void d() {
      this.a.k();
   }

   public void e() {
      this.a.m();
   }

   public void f(PacketEvent.Sent var1) {
      this.a.l(var1);
   }
}
