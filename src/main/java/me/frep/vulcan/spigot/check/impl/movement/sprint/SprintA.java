package me.frep.vulcan.spigot.check.impl.movement.sprint;

import com.github.retrooper.packetevents.event.PacketEvent;
import me.frep.vulcan.spigot.check.AbstractCheck;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.data.PlayerData;
import me.frep.vulcan.spigot.exempt.type.ExemptType;
import org.bukkit.event.Event;

@CheckInfo(name = "Sprint", type = 'A', complexType = "Angle", description = "Invalid sprint direction.")
public class SprintA extends AbstractCheck {
   private static String[] Vulcan_M = null;

   public SprintA(PlayerData playerData) {
      super(playerData);
   }

   @Override
   public void handlePacket(PacketEvent packetEvent, long xorInput) {
      long xorValue = xorInput ^ 117490626550657L;
      long xorValue2 = xorInput ^ 75826602220648L;
      long xorValue3 = xorInput ^ 40146742852912L;

      if ((!(this.isPositionEvent((Long)xorValue2, packetEvent)) || this.isTeleporting())) { return; }

      float movementAngle = this.data.getRotationProcessor().getMovementAngle();

      int clientGroundTicks = this.data.getPositionProcessor().getClientGroundTicks();

      int sprintingTicks = this.data.getActionProcessor().getSprintingTicks();

      double deltaXZ = this.data.getPositionProcessor().getDeltaXZ();
      boolean var23 = sprintingTicks > 10 && movementAngle > 1.5 && clientGroundTicks > 6 && deltaXZ > 0.25;

      boolean var24 = this.isAnyExempt((Long)xorValue, new ExemptType[]{
            ExemptType.RIPTIDE,
            ExemptType.TELEPORT,
            ExemptType.WORLD_CHANGE,
            ExemptType.JOINED,
            ExemptType.SERVER_POSITION,
            ExemptType.SWIMMING,
            ExemptType.LIQUID,
            ExemptType.ICE,
            ExemptType.SWIMMING,
            ExemptType.SERVER_POSITION
      });
      if ((!(var23) || var24)) {
         this.decayBuffer();
      } else { if (this.increaseBuffer() > this.MAX_BUFFER) {
            this.fail((Long)xorValue3, ("angle=" + movementAngle + " ticks=" + sprintingTicks));
         } }
   }

   @Override
   public void handleBukkitEvent(long var1, Event event2) {
   }

   public static void setSprintAControlState(String[] stringArray) {
      Vulcan_M = stringArray;
   }

   // Legacy entry retained for reflective and external callers.
   public static void method_7016834d07a4(String[] stringArray) {
      setSprintAControlState(stringArray);
   }

   public static String[] getSprintAControlState() {
      return Vulcan_M;
   }

   // Legacy entry retained for reflective and external callers.
   public static String[] method_edf189246431() {
      return getSprintAControlState();
   }

   private static RuntimeException a(RuntimeException runtimeException) {
      return runtimeException;
   }
}
