package com.nnpg.aliceclient.access.b;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionStage;
import java.util.concurrent.Executor;

public interface nI {
   CompletionStage<Boolean> install(hH var1);

   default void gateOpened() {
   }

   void suspend();

   void revoke();

   static nI disabled() {
      return new nI() {
         @Override
         public CompletionStage<Boolean> install(hH var1) {
            return CompletableFuture.completedFuture(Boolean.valueOf((boolean)(1)));
         }

         @Override
         public void suspend() {
         }

         @Override
         public void revoke() {
         }
      };
   }

   static nI of(final nO var0, final Executor var1) {
      return new nI() {
         @Override
         public CompletionStage<Boolean> install(hH var1x) {
            return var0.f(var1, var1x.a(), var1x.b(), var1x.c(), var1x.d(), var1x.e(), var1x.f(), var1x.g());
         }

         @Override
         public void suspend() {
            var0.m();
         }

         @Override
         public void revoke() {
            var0.n();
         }
      };
   }
}
