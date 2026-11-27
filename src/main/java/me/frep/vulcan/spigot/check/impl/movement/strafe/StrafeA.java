package me.frep.vulcan.spigot.check.impl.movement.strafe;

import com.github.retrooper.packetevents.event.PacketEvent;
import me.frep.vulcan.spigot.check.AbstractCheck;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.data.PlayerData;
import me.frep.vulcan.spigot.exempt.type.ExemptType;
import me.frep.vulcan.spigot.util.MathUtil;
import org.bukkit.event.Event;

@CheckInfo(name = "Strafe", type = 'A', complexType = "Air", description = "Moving incorrectly in the air.")
public class StrafeA extends AbstractCheck {
   private boolean wasSprinting;
   private static String[] Vulcan_H = null;

   public StrafeA(PlayerData playerData) {
      super(playerData);
   }

   @Override
   public void handlePacket(PacketEvent packetEvent, long xorInput) {
      long xorValue = xorInput ^ 117490626550657L;
      long xorValue2 = xorInput ^ 75826602220648L;
      long xorValue3 = xorInput ^ 40146742852912L;

      if (((!(this.isPositionEvent((Long)xorValue2, packetEvent)) || this.isTeleporting()) || this.fuckedPosition())) { return; }

      boolean wasSprinting2 = this.data.getActionProcessor().isSprinting();

      int sinceSprintingTicks = this.data.getActionProcessor().getSinceSprintingTicks();

      int clientAirTicks = this.data.getPositionProcessor().getClientAirTicks();

      double lastDeltaX = this.data.getPositionProcessor().getLastDeltaX();

      double lastDeltaZ = this.data.getPositionProcessor().getLastDeltaZ();

      double deltaX = this.data.getPositionProcessor().getDeltaX();

      double deltaZ = this.data.getPositionProcessor().getDeltaZ();

      double deltaXZ = this.data.getPositionProcessor().getDeltaXZ();
      double var31 = lastDeltaX * 0.91F;
      double var33 = lastDeltaZ * 0.91F;
      double var35 = deltaX - var31;
      double var37 = deltaZ - var33;

      final java.lang.Double var10003Arg1 = var37;
      java.lang.Double var10003Arg0 = var35;

      double var39 = MathUtil.hypot(var10003Arg0, var10003Arg1);
      var39 /= this.wasSprinting ? 1.3 : 1.0;
      double var86 = var39 - (!wasSprinting2 && sinceSprintingTicks >= 2 ? 0.02 : 0.026);

      boolean var41 = this.data.getVelocityProcessor().getSinceVelocityTicks() < 3;

      boolean var42 = this.data.getPositionProcessor().getSinceNearPistonTicks() < 30;

      boolean var43 = this.isAnyExempt((Long)xorValue, new ExemptType[]{
            ExemptType.TELEPORT,
            ExemptType.PARTIALLY_STUCK,
            ExemptType.FIREWORK,
            ExemptType.DEATH,
            ExemptType.JOINED,
            ExemptType.WORLD_CHANGE,
            ExemptType.FLIGHT,
            ExemptType.FULLY_STUCK,
            ExemptType.GLIDING,
            ExemptType.CREATIVE,
            ExemptType.SPECTATOR,
            ExemptType.SOUL_SAND,
            ExemptType.ELYTRA,
            ExemptType.VEHICLE,
            ExemptType.ENTITY_COLLISION,
            ExemptType.DEPTH_STRIDER,
            ExemptType.FROZEN,
            ExemptType.LIQUID,
            ExemptType.DOLPHINS_GRACE,
            ExemptType.RIPTIDE,
            ExemptType.SWIMMING,
            ExemptType.CLIMBABLE,
            ExemptType.ENDER_PEARL,
            ExemptType.FIREBALL,
            ExemptType.CHORUS_FRUIT,
            ExemptType.BLOCK_BREAK,
            ExemptType.CANCELLED_MOVE
      });

      if (this.data.getPositionProcessor().getSinceNearClimbableTicks() < 100) {
         return;
      }

      boolean var44 = this.data.getVelocityProcessor().getSinceExplosionTicks() < 10;

      boolean var45 = this.data.getActionProcessor().getSinceBowBoostTicks() < 30;
      double var46 = 0.0075;

      if (this.data.getPositionProcessor().getSinceCollidingHorizontallyTicks() < 5) {
         var46 += 0.04;
      }

      boolean var48 = var86 > var46 && deltaXZ > 0.25 && clientAirTicks > 3;
      if ((((((!(var48) || var43) || var42) || var41) || var44) || var45)) {
         this.decayBuffer();
      } else { if (this.increaseBuffer() > this.MAX_BUFFER) {
            this.fail((Long)xorValue3, ("difference=" + var86 + " deltaXZ=" + deltaXZ));
         } }

      this.wasSprinting = wasSprinting2;
   }

   @Override
   public void handleBukkitEvent(long var1, Event event2) {
   }

   public static void setStrafeAControlState(String[] stringArray) {
      Vulcan_H = stringArray;
   }

   // Legacy entry retained for reflective and external callers.
   public static void method_bd550b59374b(String[] stringArray) {
      setStrafeAControlState(stringArray);
   }

   public static String[] getStrafeAControlState() {
      return Vulcan_H;
   }

   // Legacy entry retained for reflective and external callers.
   public static String[] method_7982f2e20136() {
      return getStrafeAControlState();
   }

   private static RuntimeException a(RuntimeException runtimeException) {
      return runtimeException;
   }
}
