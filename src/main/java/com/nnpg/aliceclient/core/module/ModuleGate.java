package com.nnpg.aliceclient.core.module;

@FunctionalInterface
public interface ModuleGate {
   ModuleGate ALLOW_ALL = () -> true;
   ModuleGate DENY = () -> false;

   boolean isOpen();
}
