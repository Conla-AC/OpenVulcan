package me.frep.vulcan.spigot.check.impl.movement.nosaddle;

import com.github.retrooper.packetevents.event.PacketEvent;
import me.frep.vulcan.spigot.util.ServerUtil;
import me.frep.vulcan.spigot.SchedulerUtil;
import me.frep.vulcan.spigot.check.AbstractCheck;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.config.Config;
import me.frep.vulcan.spigot.data.PlayerData;
import org.bukkit.attribute.Attribute;
import org.bukkit.entity.Horse;
import org.bukkit.event.Event;
import org.bukkit.inventory.ItemStack;

@CheckInfo(name = "No Saddle", type = 'A', complexType = "Spoof", description = "Controlling an entity without a saddle.")
public class NoSaddleA extends AbstractCheck {
   private static boolean Vulcan_A = true;

   public NoSaddleA(PlayerData playerData) {
      super(playerData);
   }

   @Override
   public void handlePacket(PacketEvent packetEvent, long xorInput) {
      long xorValue = xorInput ^ 39099180204543L;
      long xorValue2 = xorInput ^ 40146742852912L;

      if (!(this.isVehicleMoveEvent(packetEvent, (Long)xorValue)) || ServerUtil.isLowerThan1_9()) { return; }

      boolean var41 = (this.data.getPlayer() != null) && ((this.data.getPlayer().getVehicle() instanceof Horse));

      boolean var16 = var41;

      double vehicleDeltaXZ = this.data.getPositionProcessor().getVehicleDeltaXZ();
      if (!(var16)) { return; }

      Horse horse = (Horse)this.data.getPlayer().getVehicle();
      if (horse == null || horse.isLeashed()) {
         return;
      }

      double var20 = horse.getAttribute(Attribute.GENERIC_MOVEMENT_SPEED).getBaseValue() * 2.5 + 0.1;
      ItemStack saddle = horse.getInventory().getSaddle();
      double var23 = var20 - vehicleDeltaXZ;
      boolean var25 = saddle == null && var23 < 0.3 && vehicleDeltaXZ > 0.15;

      int vehicleTicks = this.data.getPositionProcessor().getVehicleTicks();
      if ((!(var25) || !(vehicleTicks > 5))) {
         this.decayBuffer();
      } else { if (this.increaseBuffer() > this.MAX_BUFFER) {
            this.fail((Long)xorValue2, ("diff=" + var23 + " deltaXZ=" + vehicleDeltaXZ));
            if (Config.NO_SADDLE_A_KICKOUT) {
               SchedulerUtil.runTask((Runnable)(((java.lang.Runnable) (() -> {
                     this.data.getPlayer().leaveVehicle();
               }))));
            }
         } }
   }

   @Override
   public void handleBukkitEvent(long var1, Event event2) {
   }

   public static void setNoSaddleAControlState(boolean var0) {
      Vulcan_A = var0;
   }

   // Legacy entry retained for reflective and external callers.
   public static void method_d1e98cb164e2(boolean var0) {
      setNoSaddleAControlState(var0);
   }

   public static boolean getNoSaddleAControlState() {
      return Vulcan_A;
   }

   // Legacy entry retained for reflective and external callers.
   public static boolean method_c9bac38d9b3f() {
      return getNoSaddleAControlState();
   }

   public static boolean method_b7d97d8e3f0f() {
      return false;
   }

   private static RuntimeException a(RuntimeException runtimeException) {
      return runtimeException;
   }
}
