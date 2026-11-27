package me.frep.vulcan.spigot.check.impl.player.groundspoof;

import com.github.retrooper.packetevents.event.PacketEvent;
import me.frep.vulcan.spigot.check.AbstractCheck;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.data.PlayerData;
import me.frep.vulcan.spigot.exempt.type.ExemptType;
import org.bukkit.event.Event;

@CheckInfo(name = "Ground Spoof", type = 'C', complexType = "Spoof", description = "Spoofed OnGround value.")
public class GroundSpoofC extends AbstractCheck {
   private static AbstractCheck[] Vulcan_s = null;

   public GroundSpoofC(PlayerData playerData) {
      super(playerData);
   }

   @Override
   public void handlePacket(PacketEvent packetEvent, long xorInput) {
      long xorValue = xorInput ^ 117490626550657L;
      long xorValue2 = xorInput ^ 75826602220648L;
      long xorValue3 = xorInput ^ 40146742852912L;

      if ((!(this.isPositionEvent((Long)xorValue2, packetEvent)) || this.fuckedPosition())) { return; }

      int clientAirTicks = this.data.getPositionProcessor().getClientAirTicks();

      double deltaY = this.data.getPositionProcessor().getDeltaY();

      boolean var21 = this.data.getActionProcessor().getSinceTeleportTicks() < 40;

      boolean var22 = this.isAnyExempt((Long)xorValue, new ExemptType[]{
            ExemptType.TELEPORT,
            ExemptType.ANVIL,
            ExemptType.LIQUID,
            ExemptType.WATERLOGGED,
            ExemptType.RIPTIDE,
            ExemptType.ELYTRA,
            ExemptType.GLIDING,
            ExemptType.JOINED,
            ExemptType.CLIMBABLE,
            ExemptType.LILY_PAD,
            ExemptType.SNOW,
            ExemptType.WORLD_CHANGE,
            ExemptType.VELOCITY,
            ExemptType.WEB,
            ExemptType.NEAR_GROUND,
            ExemptType.SLOW_FALLING,
            ExemptType.LEVITATION,
            ExemptType.SHULKER,
            ExemptType.SHULKER_BOX,
            ExemptType.HONEY,
            ExemptType.SLIME,
            ExemptType.FLIGHT,
            ExemptType.VOID,
            ExemptType.CANCELLED_PLACE,
            ExemptType.PLACED_SLIME,
            ExemptType.BLOCK_PLACE
      });
      boolean var23 = deltaY < -0.5 && clientAirTicks < 5;
      if (((!(var23) || var22) || var21)) {
         this.decayBuffer();
      } else { if (this.increaseBuffer() > this.MAX_BUFFER) {
            this.fail((Long)xorValue3, ("deltaY=" + deltaY + " airTicks=" + clientAirTicks));
         } }
   }

   @Override
   public void handleBukkitEvent(long var1, Event event2) {
   }

   public static void setGroundSpoofCControlState(AbstractCheck[] abstractCheckArray) {
      Vulcan_s = abstractCheckArray;
   }

   // Legacy entry retained for reflective and external callers.
   public static void method_3c5d9ee61bb6(AbstractCheck[] abstractCheckArray) {
      setGroundSpoofCControlState(abstractCheckArray);
   }

   public static AbstractCheck[] getGroundSpoofCControlState() {
      return Vulcan_s;
   }

   // Legacy entry retained for reflective and external callers.
   public static AbstractCheck[] method_d6208f13fa0a() {
      return getGroundSpoofCControlState();
   }

   private static RuntimeException a(RuntimeException runtimeException) {
      return runtimeException;
   }
}
