package me.frep.vulcan.spigot;

@FunctionalInterface
public interface ValueChangeObserver {
   void handle(Object[] objectArray);
}
