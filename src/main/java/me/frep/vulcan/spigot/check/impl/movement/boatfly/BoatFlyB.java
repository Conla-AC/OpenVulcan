package me.frep.vulcan.spigot.check.impl.movement.boatfly;

import com.github.retrooper.packetevents.event.PacketEvent;
import me.frep.vulcan.spigot.util.ServerUtil;
import me.frep.vulcan.spigot.SchedulerUtil;
import me.frep.vulcan.spigot.Vulcan;
import me.frep.vulcan.spigot.check.AbstractCheck;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.config.Config;
import me.frep.vulcan.spigot.data.PlayerData;
import me.frep.vulcan.spigot.exempt.type.ExemptType;
import org.bukkit.entity.Boat;
import org.bukkit.event.Event;

@CheckInfo(name = "Boat Fly", type = 'B', complexType = "Vertical", description = "Moving too quickly horizontally.")
public class BoatFlyB extends AbstractCheck {
   public BoatFlyB(PlayerData playerData) {
      super(playerData);
   }

   @Override
   public void handlePacket(PacketEvent packetEvent, long xorInput) {
      long xorValue = xorInput ^ 117490626550657L;
      long xorValue2 = xorInput ^ 39099180204543L;
      long xorValue3 = xorInput ^ 40146742852912L;

      if (!(this.isVehicleMoveEvent(packetEvent, (Long)xorValue2))
         || ServerUtil.isLowerThan1_9() || this.data.getPlayer() == null) { return; }

      boolean var18 = this.data.getPlayer().getVehicle() instanceof Boat;

      int vehicleTicks = this.data.getPositionProcessor().getVehicleTicks();
      if ((!(vehicleTicks > 5) || !(var18))) { return; }

      Boat boat = (Boat)this.data.getPlayer().getVehicle();

      double vehicleDeltaXZ = this.data.getPositionProcessor().getVehicleDeltaXZ();

      double vehicleDeltaY = this.data.getPositionProcessor().getVehicleDeltaY();

      boolean var25 = this.data.getPositionProcessor().getSinceVehicleNearIceTicks() < 100;

      boolean var26 = this.data.getPositionProcessor().getSinceVehicleNearLiquidTicks() < 100;

      boolean var27 = this.data.getPositionProcessor().getSinceVehicleNearSlimeTicks() < 100;

      boolean var28 = this.data.getPositionProcessor().getSinceVehicleNearBubbleColumnTicks() < 100;

      boolean var29 = this.data.getPositionProcessor().getSinceVehicleNearPistonTicks() < 100;

      int boatsAround = this.data.getPositionProcessor().getBoatsAround();
      if (boat == null || ServerUtil.isHigherThan1_13() && !boat.hasGravity()
         || Vulcan.INSTANCE.getFishingRodPulledBoats().containsKey(boat.getEntityId())
         || this.data.getPositionProcessor().isVehicleNearEntity()) {
         return;
      }

      double var31 = 0.25;

      if (this.isAnyExempt((Long)xorValue, new ExemptType[]{ExemptType.WATERLOGGED})) {
         var31 += 0.2;
      }

      boolean var33 = vehicleDeltaXZ > var31 && vehicleDeltaY > -0.05 && !var26 && !var27 && !var28 && !var25 && !var29;
      if ((!(var33) || boatsAround != 1)) {
         this.decayBuffer();
      } else { if (this.increaseBuffer() > this.MAX_BUFFER) {
            this.fail((Long)xorValue3, ("deltaXZ=" + vehicleDeltaXZ + " deltaY=" + vehicleDeltaY));
            if (Config.BOAT_FLY_B_KICKOUT) {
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
