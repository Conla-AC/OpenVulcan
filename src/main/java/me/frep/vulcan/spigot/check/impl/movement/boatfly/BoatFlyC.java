package me.frep.vulcan.spigot.check.impl.movement.boatfly;

import com.github.retrooper.packetevents.event.PacketEvent;
import me.frep.vulcan.spigot.util.ServerUtil;
import me.frep.vulcan.spigot.Vulcan;
import me.frep.vulcan.spigot.check.AbstractCheck;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.data.PlayerData;
import org.bukkit.entity.Boat;
import org.bukkit.event.Event;

@CheckInfo(name = "Boat Fly", type = 'C', complexType = "Hover", description = "Hovering in a boat.")
public class BoatFlyC extends AbstractCheck {
   private static AbstractCheck[] Vulcan_w = null;

   public BoatFlyC(PlayerData playerData) {
      super(playerData);
   }

   @Override
   public void handlePacket(PacketEvent packetEvent, long xorInput) {
      long xorValue = xorInput ^ 39099180204543L;
      long xorValue2 = xorInput ^ 40146742852912L;

      if (!(this.isVehicleMoveEvent(packetEvent, (Long)xorValue))
         || ServerUtil.isLowerThan1_9() || this.data.getPlayer() == null) { return; }

      boolean var16 = this.data.getPlayer().getVehicle() instanceof Boat;

      int vehicleTicks = this.data.getPositionProcessor().getVehicleTicks();
      if ((!(vehicleTicks > 5) || !(var16))) { return; }

      Boat boat = (Boat)this.data.getPlayer().getVehicle();
      if (Vulcan.INSTANCE.getFishingRodPulledBoats().containsKey(boat.getEntityId())) {
         return;
      }

      double vehicleDeltaY = this.data.getPositionProcessor().getVehicleDeltaY();

      double lastVehicleDeltaY = this.data.getPositionProcessor().getLastVehicleDeltaY();
      double var23 = Math.abs(vehicleDeltaY - lastVehicleDeltaY);

      int vehicleAirTicks = this.data.getPositionProcessor().getVehicleAirTicks();
      boolean var26 = vehicleDeltaY > -0.05 && var23 < 0.025 && vehicleAirTicks > 5;

      if (this.data.getPositionProcessor().isVehicleNearEntity()
         || ServerUtil.isHigherThan1_13() && !boat.hasGravity()) {
         return;
      }

      boolean var27 = this.data.getPositionProcessor().getSinceVehicleNearIceTicks() < 50;

      boolean var28 = this.data.getPositionProcessor().getSinceVehicleNearLiquidTicks() < 50;

      boolean var29 = this.data.getPositionProcessor().getSinceVehicleNearSlimeTicks() < 50;

      boolean var30 = this.data.getPositionProcessor().getSinceVehicleNearBubbleColumnTicks() < 50;

      boolean var31 = this.data.getPositionProcessor().getSinceVehicleNearPistonTicks() < 50;

      int boatsAround = this.data.getPositionProcessor().getBoatsAround();
      if (((((((!(var26) || var27) || var28) || var29) || var30) || var31) || boatsAround != 1)) {
         this.decayBuffer();
      } else { if (this.increaseBuffer() > this.MAX_BUFFER) {
            this.fail((Long)xorValue2, ("accel=" + var23 + " deltaY=" + vehicleDeltaY));
         } }
   }

   @Override
   public void handleBukkitEvent(long var1, Event event2) {
   }

   public static void setBoatFlyCControlState(AbstractCheck[] abstractCheckArray) {
      Vulcan_w = abstractCheckArray;
   }

   // Legacy entry retained for reflective and external callers.
   public static void method_3557cdf1c679(AbstractCheck[] abstractCheckArray) {
      setBoatFlyCControlState(abstractCheckArray);
   }

   public static AbstractCheck[] getBoatFlyCControlState() {
      return Vulcan_w;
   }

   // Legacy entry retained for reflective and external callers.
   public static AbstractCheck[] method_0d3cef62043f() {
      return getBoatFlyCControlState();
   }

   private static RuntimeException a(RuntimeException runtimeException) {
      return runtimeException;
   }
}
