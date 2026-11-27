package me.frep.vulcan.spigot.data.processor;

import com.github.retrooper.packetevents.protocol.player.DiggingAction;
import com.github.retrooper.packetevents.wrapper.play.client.WrapperPlayClientEntityAction.Action;
import org.bukkit.entity.EntityType;
import org.bukkit.event.entity.EntityDamageEvent.DamageCause;

// $VF: synthetic class
class ActionSwitchTable {
   static final int[] Vulcan_i;
   static final int[] Vulcan_I;
   static final int[] Vulcan_R;
   static final int[] Vulcan_O = new int[DamageCause.values().length];

   static {
      try {
         Vulcan_O[DamageCause.ENTITY_ATTACK.ordinal()] = 1;
      } catch (NoSuchFieldError noSuchFieldError) {
      }

      try {
         Vulcan_O[DamageCause.FIRE.ordinal()] = 2;
      } catch (NoSuchFieldError noSuchFieldError2) {
      }

      try {
         Vulcan_O[DamageCause.FIRE_TICK.ordinal()] = 3;
      } catch (NoSuchFieldError noSuchFieldError3) {
      }

      try {
         Vulcan_O[DamageCause.FALL.ordinal()] = 4;
      } catch (NoSuchFieldError noSuchFieldError4) {
      }

      try {
         Vulcan_O[DamageCause.MAGIC.ordinal()] = 5;
      } catch (NoSuchFieldError noSuchFieldError5) {
      }

      try {
         Vulcan_O[DamageCause.POISON.ordinal()] = 6;
      } catch (NoSuchFieldError noSuchFieldError6) {
      }

      try {
         Vulcan_O[DamageCause.CONTACT.ordinal()] = 7;
      } catch (NoSuchFieldError noSuchFieldError7) {
      }

      try {
         Vulcan_O[DamageCause.PROJECTILE.ordinal()] = 8;
      } catch (NoSuchFieldError noSuchFieldError8) {
      }

      try {
         Vulcan_O[DamageCause.LAVA.ordinal()] = 9;
      } catch (NoSuchFieldError noSuchFieldError9) {
      }

      Vulcan_R = new int[EntityType.values().length];

      try {
         Vulcan_R[EntityType.ENDER_DRAGON.ordinal()] = 1;
      } catch (NoSuchFieldError noSuchFieldError10) {
      }

      try {
         Vulcan_R[EntityType.IRON_GOLEM.ordinal()] = 2;
      } catch (NoSuchFieldError noSuchFieldError11) {
      }

      try {
         Vulcan_R[EntityType.FIREBALL.ordinal()] = 3;
      } catch (NoSuchFieldError noSuchFieldError12) {
      }

      try {
         Vulcan_R[EntityType.SMALL_FIREBALL.ordinal()] = 4;
      } catch (NoSuchFieldError noSuchFieldError13) {
      }

      try {
         Vulcan_R[EntityType.DRAGON_FIREBALL.ordinal()] = 5;
      } catch (NoSuchFieldError noSuchFieldError14) {
      }

      try {
         Vulcan_R[EntityType.WITHER.ordinal()] = 6;
      } catch (NoSuchFieldError noSuchFieldError15) {
      }

      try {
         Vulcan_R[EntityType.WITHER_SKULL.ordinal()] = 7;
      } catch (NoSuchFieldError noSuchFieldError16) {
      }

      try {
         Vulcan_R[EntityType.ENDER_CRYSTAL.ordinal()] = 8;
      } catch (NoSuchFieldError noSuchFieldError17) {
      }

      Vulcan_I = new int[DiggingAction.values().length];

      try {
         Vulcan_I[DiggingAction.START_DIGGING.ordinal()] = 1;
      } catch (NoSuchFieldError noSuchFieldError18) {
      }

      try {
         Vulcan_I[DiggingAction.FINISHED_DIGGING.ordinal()] = 2;
      } catch (NoSuchFieldError noSuchFieldError19) {
      }

      try {
         Vulcan_I[DiggingAction.CANCELLED_DIGGING.ordinal()] = 3;
      } catch (NoSuchFieldError noSuchFieldError20) {
      }

      try {
         Vulcan_I[DiggingAction.RELEASE_USE_ITEM.ordinal()] = 4;
      } catch (NoSuchFieldError noSuchFieldError21) {
      }

      try {
         Vulcan_I[DiggingAction.DROP_ITEM.ordinal()] = 5;
      } catch (NoSuchFieldError noSuchFieldError22) {
      }

      try {
         Vulcan_I[DiggingAction.DROP_ITEM_STACK.ordinal()] = 6;
      } catch (NoSuchFieldError noSuchFieldError23) {
      }

      Vulcan_i = new int[Action.values().length];

      try {
         Vulcan_i[Action.START_SPRINTING.ordinal()] = 1;
      } catch (NoSuchFieldError noSuchFieldError24) {
      }

      try {
         Vulcan_i[Action.STOP_SPRINTING.ordinal()] = 2;
      } catch (NoSuchFieldError noSuchFieldError25) {
      }

      try {
         Vulcan_i[Action.START_SNEAKING.ordinal()] = 3;
      } catch (NoSuchFieldError noSuchFieldError26) {
      }

      try {
         Vulcan_i[Action.STOP_SNEAKING.ordinal()] = 4;
      } catch (NoSuchFieldError noSuchFieldError27) {
      }

      try {
         Vulcan_i[Action.START_FLYING_WITH_ELYTRA.ordinal()] = 5;
      } catch (NoSuchFieldError noSuchFieldError28) {
      }
   }
}
