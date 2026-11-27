package me.frep.vulcan.spigot;

import com.github.retrooper.packetevents.protocol.packettype.PacketType.Play.Server;

// $VF: synthetic class
public class SendingPacketSwitchTable {
   public static final int[] Vulcan_s = new int[Server.values().length];

   static {
      try {
         Vulcan_s[Server.JOIN_GAME.ordinal()] = 1;
      } catch (NoSuchFieldError noSuchFieldError) {
      }

      try {
         Vulcan_s[Server.PING.ordinal()] = 2;
      } catch (NoSuchFieldError noSuchFieldError2) {
      }

      try {
         Vulcan_s[Server.WINDOW_CONFIRMATION.ordinal()] = 3;
      } catch (NoSuchFieldError noSuchFieldError3) {
      }

      try {
         Vulcan_s[Server.ENTITY_VELOCITY.ordinal()] = 4;
      } catch (NoSuchFieldError noSuchFieldError4) {
      }

      try {
         Vulcan_s[Server.EXPLOSION.ordinal()] = 5;
      } catch (NoSuchFieldError noSuchFieldError5) {
      }

      try {
         Vulcan_s[Server.PLAYER_POSITION_AND_LOOK.ordinal()] = 6;
      } catch (NoSuchFieldError noSuchFieldError6) {
      }

      try {
         Vulcan_s[Server.ENTITY_METADATA.ordinal()] = 7;
      } catch (NoSuchFieldError noSuchFieldError7) {
      }

      try {
         Vulcan_s[Server.UPDATE_ATTRIBUTES.ordinal()] = 8;
      } catch (NoSuchFieldError noSuchFieldError8) {
      }

      try {
         Vulcan_s[Server.PLAYER_ABILITIES.ordinal()] = 9;
      } catch (NoSuchFieldError noSuchFieldError9) {
      }

      try {
         Vulcan_s[Server.HELD_ITEM_CHANGE.ordinal()] = 10;
      } catch (NoSuchFieldError noSuchFieldError10) {
      }

      try {
         Vulcan_s[Server.ENTITY_EFFECT.ordinal()] = 11;
      } catch (NoSuchFieldError noSuchFieldError11) {
      }

      try {
         Vulcan_s[Server.REMOVE_ENTITY_EFFECT.ordinal()] = 12;
      } catch (NoSuchFieldError noSuchFieldError12) {
      }

      try {
         Vulcan_s[Server.CHANGE_GAME_STATE.ordinal()] = 13;
      } catch (NoSuchFieldError noSuchFieldError13) {
      }

      try {
         Vulcan_s[Server.ENTITY_RELATIVE_MOVE.ordinal()] = 14;
      } catch (NoSuchFieldError noSuchFieldError14) {
      }

      try {
         Vulcan_s[Server.ENTITY_RELATIVE_MOVE_AND_ROTATION.ordinal()] = 15;
      } catch (NoSuchFieldError noSuchFieldError15) {
      }

      try {
         Vulcan_s[Server.ENTITY_ANIMATION.ordinal()] = 16;
      } catch (NoSuchFieldError noSuchFieldError16) {
      }
   }
}
