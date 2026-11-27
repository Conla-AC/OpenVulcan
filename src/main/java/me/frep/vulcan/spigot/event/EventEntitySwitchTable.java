package me.frep.vulcan.spigot.event;

import org.bukkit.entity.EntityType;

// $VF: synthetic class
class EventEntitySwitchTable {
   static final int[] Vulcan_A = new int[EntityType.values().length];

   static {
      try {
         Vulcan_A[EntityType.VILLAGER.ordinal()] = 1;
      } catch (NoSuchFieldError noSuchFieldError) {
      }

      try {
         Vulcan_A[EntityType.COW.ordinal()] = 2;
      } catch (NoSuchFieldError noSuchFieldError2) {
      }

      try {
         Vulcan_A[EntityType.CHICKEN.ordinal()] = 3;
      } catch (NoSuchFieldError noSuchFieldError3) {
      }

      try {
         Vulcan_A[EntityType.WOLF.ordinal()] = 4;
      } catch (NoSuchFieldError noSuchFieldError4) {
      }

      try {
         Vulcan_A[EntityType.ITEM_FRAME.ordinal()] = 5;
      } catch (NoSuchFieldError noSuchFieldError5) {
      }
   }
}
