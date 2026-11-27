package me.frep.vulcan.spigot.check.impl.player.badpackets;

import com.github.retrooper.packetevents.protocol.player.DiggingAction;

// $VF: synthetic class
class BadPackets8$1 {
   static final int[] Vulcan_p = new int[DiggingAction.values().length];

   static {
      try {
         Vulcan_p[DiggingAction.DROP_ITEM.ordinal()] = 1;
      } catch (NoSuchFieldError noSuchFieldError) {
      }

      try {
         Vulcan_p[DiggingAction.DROP_ITEM_STACK.ordinal()] = 2;
      } catch (NoSuchFieldError noSuchFieldError2) {
      }

      try {
         Vulcan_p[DiggingAction.RELEASE_USE_ITEM.ordinal()] = 3;
      } catch (NoSuchFieldError noSuchFieldError3) {
      }

      try {
         Vulcan_p[DiggingAction.SWAP_ITEM_WITH_OFFHAND.ordinal()] = 4;
      } catch (NoSuchFieldError noSuchFieldError4) {
      }

      try {
         Vulcan_p[DiggingAction.CANCELLED_DIGGING.ordinal()] = 5;
      } catch (NoSuchFieldError noSuchFieldError5) {
      }
   }
}
