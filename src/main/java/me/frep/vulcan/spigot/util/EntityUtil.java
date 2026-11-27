package me.frep.vulcan.spigot.util;

import org.bukkit.entity.Entity;

public final class EntityUtil {
   private static final long a = 130558214654495L;

   public static boolean isShulker(Entity entity2) {
      return entity2.getType().toString().equals("SHULKER");
   }

   public static boolean isBoat(long var0, Entity entity2) {
      return entity2.getType().toString().contains("BOAT") || entity2.getType().toString().contains("RAFT");
   }

   public static boolean isHappyGhast(Entity entity2) {
      return entity2.getType().toString().equals("HAPPY_GHAST");
   }

   // Legacy entry retained for reflective and external callers.
   public static boolean method_74546ed9c1f6(Entity entity2) {
      return isHappyGhast(entity2);
   }

   private EntityUtil() {
      throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
   }

   private static UnsupportedOperationException a(UnsupportedOperationException unsupportedOperationException) {
      return unsupportedOperationException;
   }
}
