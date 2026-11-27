package me.frep.vulcan.spigot.check.impl.movement.entityflight;

import com.github.retrooper.packetevents.event.PacketEvent;
import me.frep.vulcan.spigot.util.ServerUtil;
import me.frep.vulcan.spigot.SchedulerUtil;
import me.frep.vulcan.spigot.check.AbstractCheck;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.config.Config;
import me.frep.vulcan.spigot.data.PlayerData;
import org.bukkit.entity.Camel;
import org.bukkit.entity.Donkey;
import org.bukkit.entity.Horse;
import org.bukkit.entity.Pig;
import org.bukkit.entity.SkeletonHorse;
import org.bukkit.entity.ZombieHorse;
import org.bukkit.event.Event;
import org.bukkit.potion.PotionEffectType;

@CheckInfo(name = "Entity Flight", type = 'A', complexType = "Ascension", description = "Ascending while riding an entity.")
public class EntityFlightA extends AbstractCheck {
   public EntityFlightA(PlayerData playerData) {
      super(playerData);
   }

   @Override
   public void handlePacket(PacketEvent packetEvent, long xorInput) {
      long xorValue = xorInput ^ 39099180204543L;
      long xorValue2 = xorInput ^ 40146742852912L;

      if (!(this.isVehicleMoveEvent(packetEvent, (Long)xorValue))
         || ServerUtil.isLowerThan1_9() || this.data.getPositionProcessor().getVehicleY() < 0.0) { return; }

      boolean var16 = this.data.getPlayer().getVehicle() instanceof Horse;

      boolean var17 = this.data.getPlayer().getVehicle() instanceof Pig;

      boolean var106 = (ServerUtil.isHigherThan1_9()) && ((this.data.getPlayer().getVehicle() instanceof Donkey));

      boolean var18 = var106;

      boolean var19 = this.data.getPlayer().getVehicle() instanceof ZombieHorse;

      boolean var20 = this.data.getPlayer().getVehicle() instanceof SkeletonHorse;

      boolean var110 = (ServerUtil.method_afaed3ece28f()) && ((this.data.getPlayer().getVehicle() instanceof Camel));

      boolean var21 = var110;

      boolean var22 = this.data.getPositionProcessor().getSinceVehicleNearLiquidTicks() < 100;

      boolean var23 = this.data.getPositionProcessor().getSinceVehicleNearSlimeTicks() < 100;

      boolean var24 = this.data.getPositionProcessor().getSinceVehicleNearBubbleColumnTicks() < 100;

      int vehicleTicks = this.data.getPositionProcessor().getVehicleTicks();

      int vehicleAirTicks = this.data.getPositionProcessor().getVehicleAirTicks();

      double vehicleDeltaY = this.data.getPositionProcessor().getVehicleDeltaY();
      boolean var29 = vehicleAirTicks > 30 && vehicleDeltaY > 0.0 && !var22 && !var23 && !var24 && vehicleTicks > 5;
      if (var16) {
         Horse horse = (Horse)this.data.getPlayer().getVehicle();
         if (horse.isLeashed() || ServerUtil.isHigherThan1_13() && horse.hasPotionEffect(PotionEffectType.LEVITATION)
            || ServerUtil.isHigherThan1_13() && horse.hasPotionEffect(PotionEffectType.SLOW_FALLING)) {
            return;
         }

         if (!(var29)) {
            this.decayBuffer();
         } else { if (this.increaseBuffer() > this.MAX_BUFFER) {
               this.fail((Long)xorValue2, ("[Horse] deltaY=" + vehicleDeltaY + " ticks=" + vehicleAirTicks));
               if (Config.ENTITY_FLIGHT_A_KICKOUT) {
                  SchedulerUtil.runTask((Runnable)(((java.lang.Runnable) (() -> {
                        this.data.getPlayer().leaveVehicle();
                  }))));
               }
            } }
      } else if (var17) {
         Pig pig = (Pig)this.data.getPlayer().getVehicle();
         if (pig.isLeashed() || ServerUtil.isHigherThan1_13() && pig.hasPotionEffect(PotionEffectType.LEVITATION)
            || ServerUtil.isHigherThan1_13() && pig.hasPotionEffect(PotionEffectType.SLOW_FALLING)) {
            return;
         }

         if (!(var29)) {
            this.decayBuffer();
         } else { if (this.increaseBuffer() > this.MAX_BUFFER) {
               this.fail((Long)xorValue2, ("[Pig] deltaY=" + vehicleDeltaY + " ticks=" + vehicleAirTicks));
               if (Config.ENTITY_FLIGHT_A_KICKOUT) {
                  SchedulerUtil.runTask((Runnable)(((java.lang.Runnable) (() -> {
                        this.data.getPlayer().leaveVehicle();
                  }))));
               }
            } }
      } else if (var18) {
         Donkey donkey = (Donkey)this.data.getPlayer().getVehicle();
         if (donkey.isLeashed() || ServerUtil.isHigherThan1_13() && donkey.hasPotionEffect(PotionEffectType.LEVITATION)
            || ServerUtil.isHigherThan1_13() && donkey.hasPotionEffect(PotionEffectType.SLOW_FALLING)) {
            return;
         }

         if (!(var29)) {
            this.decayBuffer();
         } else { if (this.increaseBuffer() > this.MAX_BUFFER) {
               this.fail((Long)xorValue2, ("[Donkey] deltaY=" + vehicleDeltaY + " ticks=" + vehicleAirTicks));
               if (Config.ENTITY_FLIGHT_A_KICKOUT) {
                  SchedulerUtil.runTask((Runnable)(((java.lang.Runnable) (() -> {
                        this.data.getPlayer().leaveVehicle();
                  }))));
               }
            } }
      } else if (var19) {
         ZombieHorse zombieHorse = (ZombieHorse)this.data.getPlayer().getVehicle();
         if (zombieHorse.isLeashed()
            || ServerUtil.isHigherThan1_13() && zombieHorse.hasPotionEffect(PotionEffectType.LEVITATION)
            || ServerUtil.isHigherThan1_13() && zombieHorse.hasPotionEffect(PotionEffectType.SLOW_FALLING)) {
            return;
         }

         if (!(var29)) {
            this.decayBuffer();
         } else { if (this.increaseBuffer() > this.MAX_BUFFER) {
               this.fail((Long)xorValue2, ("[Zombie Horse] deltaY=" + vehicleDeltaY + " ticks=" + vehicleAirTicks));
               if (Config.ENTITY_FLIGHT_A_KICKOUT) {
                  SchedulerUtil.runTask((Runnable)(((java.lang.Runnable) (() -> {
                        this.data.getPlayer().leaveVehicle();
                  }))));
               }
            } }
      } else if (var20) {
         SkeletonHorse skeletonHorse = (SkeletonHorse)this.data.getPlayer().getVehicle();
         if (skeletonHorse.isLeashed()
            || ServerUtil.isHigherThan1_13() && skeletonHorse.hasPotionEffect(PotionEffectType.LEVITATION)
            || ServerUtil.isHigherThan1_13() && skeletonHorse.hasPotionEffect(PotionEffectType.SLOW_FALLING)) {
            return;
         }

         if (!(var29)) {
            this.decayBuffer();
         } else { if (this.increaseBuffer() > this.MAX_BUFFER) {
               this.fail((Long)xorValue2, ("[Skeleton Horse] deltaY=" + vehicleDeltaY + " ticks=" + vehicleAirTicks));
               if (Config.ENTITY_FLIGHT_A_KICKOUT) {
                  SchedulerUtil.runTask((Runnable)(((java.lang.Runnable) (() -> {
                        this.data.getPlayer().leaveVehicle();
                  }))));
               }
            } }
      } else if (var21) {
         Camel camel = (Camel)this.data.getPlayer().getVehicle();
         if (camel.isLeashed() || ServerUtil.isHigherThan1_13() && camel.hasPotionEffect(PotionEffectType.LEVITATION)
            || ServerUtil.isHigherThan1_13() && camel.hasPotionEffect(PotionEffectType.SLOW_FALLING)) {
            return;
         }

         if (!(var29)) {
            this.decayBuffer();
         } else { if (this.increaseBuffer() > this.MAX_BUFFER) {
               this.fail((Long)xorValue2, ("[Camel] deltaY=" + vehicleDeltaY + " ticks=" + vehicleAirTicks));
               if (Config.ENTITY_FLIGHT_A_KICKOUT) {
                  SchedulerUtil.runTask((Runnable)(((java.lang.Runnable) (() -> {
                        this.data.getPlayer().leaveVehicle();
                  }))));
               }
            } }
      }
   }

   @Override
   public void handleBukkitEvent(long var1, Event event2) {
   }

   private static RuntimeException a(RuntimeException runtimeException) {
      return runtimeException;
   }
}
