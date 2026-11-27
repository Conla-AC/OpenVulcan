package me.frep.vulcan.spigot.check.impl.movement.boatfly;

import com.github.retrooper.packetevents.event.PacketEvent;
import me.frep.vulcan.spigot.util.ServerUtil;
import me.frep.vulcan.spigot.SchedulerUtil;
import me.frep.vulcan.spigot.Vulcan;
import me.frep.vulcan.spigot.check.AbstractCheck;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.config.Config;
import me.frep.vulcan.spigot.data.PlayerData;
import org.bukkit.entity.Boat;
import org.bukkit.event.Event;

@CheckInfo(name = "Boat Fly", type = 'A', complexType = "Vertical", description = "Moving upwards in a boat.")
public class BoatFlyA extends AbstractCheck {
   private static final String b = "deltaY=";

   public BoatFlyA(PlayerData playerData) {
      super(playerData);
   }

   @Override
   public void handlePacket(PacketEvent packetEvent, long xorInput) {
      long xorValue = xorInput ^ 39099180204543L;
      long xorValue2 = xorInput ^ 40146742852912L;

      if (!(this.isVehicleMoveEvent(packetEvent, (Long)xorValue))
         || ServerUtil.isLowerThan1_9() || this.data.getPlayer() == null || Vulcan.INSTANCE.method_4e4356ff6d51()) { return; }

      boolean var58 = (this.data.getPlayer().getVehicle() != null) && ((this.data.getPlayer().getVehicle() instanceof Boat));

      boolean var16 = var58;

      int vehicleTicks = this.data.getPositionProcessor().getVehicleTicks();
      if ((!(var16) || !(vehicleTicks > 5))) { return; }

      Boat boat = (Boat)this.data.getPlayer().getVehicle();

      double vehicleDeltaY = this.data.getPositionProcessor().getVehicleDeltaY();

      boolean var21 = this.data.getPositionProcessor().getSinceVehicleNearLiquidTicks() < 100;

      boolean var22 = this.data.getPositionProcessor().getSinceVehicleNearSlimeTicks() < 100;

      boolean var23 = this.data.getPositionProcessor().getSinceVehicleNearBubbleColumnTicks() < 100;

      boolean var24 = this.data.getPositionProcessor().getSinceVehicleNearPistonTicks() < 50;

      boolean var25 = this.data.getPositionProcessor().getSinceVehicleNearBedTicks() < 40;

      boolean vehicleInAir = this.data.getPositionProcessor().isVehicleInAir();

      if (this.data.getPositionProcessor().isVehicleNearEntity()
         || ServerUtil.isHigherThan1_13() && !boat.hasGravity()
         || Vulcan.INSTANCE.getFishingRodPulledBoats().containsKey(boat.getEntityId())) {
         return;
      }

      if (((((((!(vehicleDeltaY > 0.01) || var22) || var21) || var23) || var24) || var25) || !(vehicleInAir))) {
         this.decayBuffer();
      } else { if (this.increaseBuffer() > this.MAX_BUFFER) {
            this.fail((Long)xorValue2, ("deltaY=" + vehicleDeltaY));
            if (Config.BOAT_FLY_A_KICKOUT) {
               SchedulerUtil.runTask((Runnable)(((java.lang.Runnable) (() -> {
                     this.data.getPlayer().leaveVehicle();
               }))));
            }
         } }
   }

   @Override
   public void handleBukkitEvent(long var1, Event event2) {
   }

   private static RuntimeException a(RuntimeException runtimeException) {
      return runtimeException;
   }
}
