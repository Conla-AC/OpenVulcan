package me.frep.vulcan.spigot.check.impl.movement.motion;

import com.github.retrooper.packetevents.event.PacketEvent;
import me.frep.vulcan.spigot.check.AbstractCheck;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.data.PlayerData;
import me.frep.vulcan.spigot.exempt.type.ExemptType;
import org.bukkit.event.Event;

@CheckInfo(name = "Motion", type = 'E', complexType = "Modulo", experimental = false, description = "Impossible movement values.")
public class MotionE extends AbstractCheck {
   private static boolean Vulcan_n = true;

   public MotionE(PlayerData playerData) {
      super(playerData);
   }

   @Override
   public void handlePacket(PacketEvent packetEvent, long xorInput) {
      long xorValue = xorInput ^ 117490626550657L;
      long xorValue2 = xorInput ^ 75826602220648L;
      long xorValue3 = xorInput ^ 40146742852912L;

      if (!(this.isPositionEvent((Long)xorValue2, packetEvent))
         || this.data.getPlayer() == null || this.data.getActionProcessor().isHasSlowness()
         || this.data.getPlayer().getWalkSpeed() > 0.25 || this.data.getActionProcessor().getSpeedAmplifier() > 3) { return; }

      double deltaXZ = this.data.getPositionProcessor().getDeltaXZ();
      double var20 = 0.1 % (deltaXZ % 0.1);

      boolean var22 = this.isAnyExempt((Long)xorValue, new ExemptType[]{
            ExemptType.TELEPORT,
            ExemptType.RIPTIDE,
            ExemptType.GLIDING,
            ExemptType.STAIRS,
            ExemptType.VELOCITY,
            ExemptType.JOINED,
            ExemptType.FLIGHT,
            ExemptType.CREATIVE,
            ExemptType.VEHICLE,
            ExemptType.WORLD_CHANGE,
            ExemptType.DOLPHINS_GRACE,
            ExemptType.SOUL_SPEED,
            ExemptType.SLIME,
            ExemptType.HONEY,
            ExemptType.DEATH,
            ExemptType.RIPTIDE,
            ExemptType.SLEEPING,
            ExemptType.LEVITATION,
            ExemptType.LIQUID,
            ExemptType.ANVIL,
            ExemptType.SERVER_POSITION,
            ExemptType.PISTON,
            ExemptType.WEB
      });
      boolean var23 = deltaXZ > 0.11 && var20 < 1.0E-8;
      if ((!(var23) || var22)) {
         this.decayBuffer();
      } else { if (this.increaseBuffer() > this.MAX_BUFFER) {
            this.fail((Long)xorValue3, ("deltaXZ=" + deltaXZ + " modulo=" + var20));
         } }
   }

   @Override
   public void handleBukkitEvent(long var1, Event event2) {
   }

   public static void setMotionEControlState(boolean var0) {
      Vulcan_n = var0;
   }

   // Legacy entry retained for reflective and external callers.
   public static void method_18e2c02f4968(boolean var0) {
      setMotionEControlState(var0);
   }

   public static boolean getMotionEControlState() {
      return Vulcan_n;
   }

   // Legacy entry retained for reflective and external callers.
   public static boolean method_1cd53a127ce9() {
      return getMotionEControlState();
   }

   public static boolean method_f26b487f85e3() {
      return false;
   }

   private static RuntimeException a(RuntimeException runtimeException) {
      return runtimeException;
   }
}
