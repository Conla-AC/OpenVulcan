package me.frep.vulcan.spigot.check.impl.combat.aim;

import com.github.retrooper.packetevents.event.PacketEvent;
import me.frep.vulcan.spigot.check.AbstractCheck;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.data.PlayerData;
import me.frep.vulcan.spigot.exempt.type.ExemptType;
import org.bukkit.event.Event;

@CheckInfo(name = "Aim", type = 'Y', complexType = "Rotation", description = "Generic rotation analysis heuristic.")
public class AimY extends AbstractCheck {
   private static int[] Vulcan_q = null;

   public AimY(PlayerData playerData) {
      super(playerData);
   }

   @Override
   public void handlePacket(PacketEvent packetEvent, long xorInput) {
      long xorValue = xorInput ^ 117490626550657L;
      long xorValue2 = xorInput ^ 120988089379106L;
      long xorValue3 = xorInput ^ 40146742852912L;

      if (((!(this.isRotationEvent(packetEvent, (Long)xorValue2)) || !(this.hitTicks() < 3)) || this.isTeleporting())) { return; }

      float lastFuckedPredictedYaw = this.data.getRotationProcessor().getLastFuckedPredictedYaw();

      float fuckedPredictedYaw = this.data.getRotationProcessor().getFuckedPredictedYaw();
      float var20 = Math.abs(fuckedPredictedYaw - lastFuckedPredictedYaw);

      double distance = this.data.getCombatProcessor().getDistance();

      boolean var44 = (this.isAnyExempt((Long)xorValue, new ExemptType[]{ExemptType.TELEPORT, ExemptType.DEATH, ExemptType.WORLD_CHANGE}) || (!(this.data.getActionProcessor().getSinceTeleportTicks() >= 20)));

      if (var44) {
         return;
      }

      if (distance > 0.6 && var20 > 20.0F && distance < 10.0) {
         this.fail((Long)xorValue3, ("diff=" + var20 + " dist=" + distance));
      }
   }

   @Override
   public void handleBukkitEvent(long var1, Event event2) {
   }

   public static void setAimYControlState(int[] intArray) {
      Vulcan_q = intArray;
   }

   // Legacy entry retained for reflective and external callers.
   public static void method_6db2d7681bc1(int[] intArray) {
      setAimYControlState(intArray);
   }

   public static int[] getAimYControlState() {
      return Vulcan_q;
   }

   // Legacy entry retained for reflective and external callers.
   public static int[] method_c617bde9c928() {
      return getAimYControlState();
   }

   private static RuntimeException a(RuntimeException runtimeException) {
      return runtimeException;
   }
}
