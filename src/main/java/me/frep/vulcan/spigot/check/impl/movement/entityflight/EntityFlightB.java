package me.frep.vulcan.spigot.check.impl.movement.entityflight;

import com.github.retrooper.packetevents.event.PacketEvent;
import me.frep.vulcan.spigot.util.ServerUtil;
import me.frep.vulcan.spigot.check.AbstractCheck;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.data.PlayerData;
import org.bukkit.entity.Camel;
import org.bukkit.entity.Donkey;
import org.bukkit.entity.Horse;
import org.bukkit.entity.Pig;
import org.bukkit.entity.SkeletonHorse;
import org.bukkit.entity.ZombieHorse;
import org.bukkit.event.Event;
import org.bukkit.potion.PotionEffectType;

@CheckInfo(name = "Entity Flight", type = 'B', complexType = "Hover", description = "Hovering while riding an entity.")
public class EntityFlightB extends AbstractCheck {
   private static String Vulcan_e = null;

   public EntityFlightB(PlayerData playerData) {
      super(playerData);
   }

   @Override
   public void handlePacket(PacketEvent packetEvent, long xorInput) {
      long xorValue = xorInput ^ 39099180204543L;
      long xorValue2 = xorInput ^ 40146742852912L;

      if (!(this.isVehicleMoveEvent(packetEvent, (Long)xorValue))
         || ServerUtil.isLowerThan1_9()
         || this.data.getPositionProcessor().getVehicleY() < 0.0 || this.data.getPlayer() == null
         || this.data.getPlayer().isDead()) { return; }

      boolean var16 = this.data.getPlayer().getVehicle() instanceof Horse;

      boolean var17 = this.data.getPlayer().getVehicle() instanceof Pig;

      boolean var110 = (ServerUtil.isHigherThan1_9()) && ((this.data.getPlayer().getVehicle() instanceof Donkey));

      boolean var18 = var110;

      boolean var19 = this.data.getPlayer().getVehicle() instanceof ZombieHorse;

      boolean var20 = this.data.getPlayer().getVehicle() instanceof SkeletonHorse;

      boolean var114 = (ServerUtil.method_afaed3ece28f()) && ((this.data.getPlayer().getVehicle() instanceof Camel));

      boolean var21 = var114;

      boolean var22 = this.data.getPositionProcessor().getSinceVehicleNearLiquidTicks() < 100;

      boolean var23 = this.data.getPositionProcessor().getSinceVehicleNearSlimeTicks() < 100;

      boolean var24 = this.data.getPositionProcessor().getSinceVehicleNearBubbleColumnTicks() < 100;

      int vehicleTicks = this.data.getPositionProcessor().getVehicleTicks();

      int vehicleAirTicks = this.data.getPositionProcessor().getVehicleAirTicks();

      double vehicleDeltaY = this.data.getPositionProcessor().getVehicleDeltaY();

      double lastVehicleDeltaY = this.data.getPositionProcessor().getLastVehicleDeltaY();
      double var31 = Math.abs(vehicleDeltaY - lastVehicleDeltaY);
      boolean var33 = vehicleAirTicks > 30 && Math.abs(vehicleDeltaY) < 5.0 && var31 < 0.05 && !var22 && !var23 && !var24 && vehicleTicks > 5 && vehicleDeltaY > -1.15;
      if (var16) {
         Horse horse = (Horse)this.data.getPlayer().getVehicle();

         if (ServerUtil.isHigherThan1_13() && horse.hasPotionEffect(PotionEffectType.LEVITATION)
            || ServerUtil.isHigherThan1_13() && horse.hasPotionEffect(PotionEffectType.SLOW_FALLING)
            || horse.isLeashed()) {
            return;
         }

         if (!(var33)) {
            this.decayBuffer();
         } else { if (this.increaseBuffer() > this.MAX_BUFFER) {
               this.fail((Long)xorValue2, ("[Horse] deltaY=" + vehicleDeltaY + " acceleration=" + var31 + " ticks=" + vehicleTicks));
            } }
      } else if (var17) {
         Pig pig = (Pig)this.data.getPlayer().getVehicle();

         if (ServerUtil.isHigherThan1_13() && pig.hasPotionEffect(PotionEffectType.LEVITATION)
            || ServerUtil.isHigherThan1_13() && pig.hasPotionEffect(PotionEffectType.SLOW_FALLING)
            || pig.isLeashed()) {
            return;
         }

         if (!(var33)) {
            this.decayBuffer();
         } else { if (this.increaseBuffer() > this.MAX_BUFFER) {
               this.fail((Long)xorValue2, ("[Pig] deltaY=" + vehicleDeltaY + " acceleration=" + var31 + " ticks=" + vehicleTicks));
            } }
      } else if (var18) {
         Donkey donkey = (Donkey)this.data.getPlayer().getVehicle();

         if (ServerUtil.isHigherThan1_13() && donkey.hasPotionEffect(PotionEffectType.LEVITATION)
            || ServerUtil.isHigherThan1_13() && donkey.hasPotionEffect(PotionEffectType.SLOW_FALLING)
            || donkey.isLeashed()) {
            return;
         }

         if (!(var33)) {
            this.decayBuffer();
         } else { if (this.increaseBuffer() > this.MAX_BUFFER) {
               this.fail((Long)xorValue2, ("[Pig] deltaY=" + vehicleDeltaY + " acceleration=" + var31 + " ticks=" + vehicleTicks));
            } }
      } else if (var20) {
         SkeletonHorse skeletonHorse = (SkeletonHorse)this.data.getPlayer().getVehicle();

         if (ServerUtil.isHigherThan1_13() && skeletonHorse.hasPotionEffect(PotionEffectType.LEVITATION)
            || ServerUtil.isHigherThan1_13() && skeletonHorse.hasPotionEffect(PotionEffectType.SLOW_FALLING)
            || skeletonHorse.isLeashed()) {
            return;
         }

         if (!(var33)) {
            this.decayBuffer();
         } else { if (this.increaseBuffer() > this.MAX_BUFFER) {
               this.fail((Long)xorValue2, ("[Skeleton Horse] deltaY=" + vehicleDeltaY + " acceleration=" + var31 + " ticks=" + vehicleTicks));
            } }
      } else if (var19) {
         ZombieHorse zombieHorse = (ZombieHorse)this.data.getPlayer().getVehicle();

         if (ServerUtil.isHigherThan1_13() && zombieHorse.hasPotionEffect(PotionEffectType.LEVITATION)
            || ServerUtil.isHigherThan1_13() && zombieHorse.hasPotionEffect(PotionEffectType.SLOW_FALLING)
            || zombieHorse.isLeashed()) {
            return;
         }

         if (!(var33)) {
            this.decayBuffer();
         } else { if (this.increaseBuffer() > this.MAX_BUFFER) {
               this.fail((Long)xorValue2, ("[Zombie Horse] deltaY=" + vehicleDeltaY + " acceleration=" + var31 + " ticks=" + vehicleTicks));
            } }
      } else if (var21) {
         Camel camel = (Camel)this.data.getPlayer().getVehicle();

         if (ServerUtil.isHigherThan1_13() && camel.hasPotionEffect(PotionEffectType.LEVITATION)
            || ServerUtil.isHigherThan1_13() && camel.hasPotionEffect(PotionEffectType.SLOW_FALLING)
            || camel.isLeashed()) {
            return;
         }

         if (!(var33)) {
            this.decayBuffer();
         } else { if (this.increaseBuffer() > this.MAX_BUFFER) {
               this.fail((Long)xorValue2, ("[Camel] deltaY=" + vehicleDeltaY + " acceleration=" + var31 + " ticks=" + vehicleTicks));
            } }
      }
   }

   @Override
   public void handleBukkitEvent(long var1, Event event2) {
   }

   public static void setEntityFlightBControlState(String var0) {
      Vulcan_e = var0;
   }

   // Legacy entry retained for reflective and external callers.
   public static void method_cf86e9eaa80d(String var0) {
      setEntityFlightBControlState(var0);
   }

   public static String getEntityFlightBControlState() {
      return Vulcan_e;
   }

   // Legacy entry retained for reflective and external callers.
   public static String method_186eb5d0cda2() {
      return getEntityFlightBControlState();
   }

   private static RuntimeException a(RuntimeException runtimeException) {
      return runtimeException;
   }
}
