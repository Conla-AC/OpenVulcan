package me.frep.vulcan.spigot;

import com.github.retrooper.packetevents.protocol.packettype.PacketType.Play.Client;

// $VF: synthetic class
public class ReceivingPacketSwitchTable {
   public static final int[] Vulcan_a = new int[Client.values().length];

   static {
      try {
         Vulcan_a[Client.PLAYER_FLYING.ordinal()] = 1;
      } catch (NoSuchFieldError noSuchFieldError) {
      }

      try {
         Vulcan_a[Client.PLAYER_POSITION.ordinal()] = 2;
      } catch (NoSuchFieldError noSuchFieldError2) {
      }

      try {
         Vulcan_a[Client.PLAYER_ROTATION.ordinal()] = 3;
      } catch (NoSuchFieldError noSuchFieldError3) {
      }

      try {
         Vulcan_a[Client.PLAYER_POSITION_AND_ROTATION.ordinal()] = 4;
      } catch (NoSuchFieldError noSuchFieldError4) {
      }

      try {
         Vulcan_a[Client.CLIENT_TICK_END.ordinal()] = 5;
      } catch (NoSuchFieldError noSuchFieldError5) {
      }

      try {
         Vulcan_a[Client.PONG.ordinal()] = 6;
      } catch (NoSuchFieldError noSuchFieldError6) {
      }

      try {
         Vulcan_a[Client.WINDOW_CONFIRMATION.ordinal()] = 7;
      } catch (NoSuchFieldError noSuchFieldError7) {
      }

      try {
         Vulcan_a[Client.ENTITY_ACTION.ordinal()] = 8;
      } catch (NoSuchFieldError noSuchFieldError8) {
      }

      try {
         Vulcan_a[Client.PLAYER_DIGGING.ordinal()] = 9;
      } catch (NoSuchFieldError noSuchFieldError9) {
      }

      try {
         Vulcan_a[Client.HELD_ITEM_CHANGE.ordinal()] = 10;
      } catch (NoSuchFieldError noSuchFieldError10) {
      }

      try {
         Vulcan_a[Client.VEHICLE_MOVE.ordinal()] = 11;
      } catch (NoSuchFieldError noSuchFieldError11) {
      }

      try {
         Vulcan_a[Client.CLIENT_STATUS.ordinal()] = 12;
      } catch (NoSuchFieldError noSuchFieldError12) {
      }

      try {
         Vulcan_a[Client.KEEP_ALIVE.ordinal()] = 13;
      } catch (NoSuchFieldError noSuchFieldError13) {
      }

      try {
         Vulcan_a[Client.PLAYER_BLOCK_PLACEMENT.ordinal()] = 14;
      } catch (NoSuchFieldError noSuchFieldError14) {
      }

      try {
         Vulcan_a[Client.INTERACT_ENTITY.ordinal()] = 15;
      } catch (NoSuchFieldError noSuchFieldError15) {
      }

      try {
         Vulcan_a[Client.CLICK_WINDOW.ordinal()] = 16;
      } catch (NoSuchFieldError noSuchFieldError16) {
      }

      try {
         Vulcan_a[Client.ANIMATION.ordinal()] = 17;
      } catch (NoSuchFieldError noSuchFieldError17) {
      }
   }
}
