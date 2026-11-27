package me.frep.vulcan.spigot.check.impl.movement.flight;

import com.github.retrooper.packetevents.event.PacketEvent;
import me.frep.vulcan.spigot.check.AbstractCheck;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.config.Config;
import me.frep.vulcan.spigot.data.PlayerData;
import me.frep.vulcan.spigot.exempt.type.ExemptType;
import org.bukkit.event.Event;

@CheckInfo(name = "Flight", type = 'D', complexType = "Glide", description = "Invalid Y-Axis movement.")
public class FlightD extends AbstractCheck {
   public FlightD(PlayerData playerData) {
      super(playerData);
   }

   @Override
   public void handlePacket(PacketEvent packetEvent, long xorInput) {
      long xorValue = xorInput ^ 117490626550657L;
      long xorValue2 = xorInput ^ 75826602220648L;
      long xorValue3 = xorInput ^ 40146742852912L;

      if ((!(this.isPositionEvent((Long)xorValue2, packetEvent)) || this.isTeleporting()) || this.fuckedPosition()
         || Config.FLIGHT_D_IGNORE_GHOST_BLOCKS
         && this.data.getPositionProcessor().isClientOnGround()
         && this.data.getPositionProcessor().isTouchingAir()
         && this.data.getPositionProcessor().isMathematicallyOnGround()
         || this.data.getActionProcessor().method_a266db105403() != 0.08
         || Config.Vulcan_gV
         && this.data.getPositionProcessor().getY() < 5.0 && this.data.getPositionProcessor().getY() > -5.0) { return; }

      int serverAirTicks = this.data.getPositionProcessor().getServerAirTicks();

      double deltaY = this.data.getPositionProcessor().getDeltaY();

      if (this.data.getActionProcessor().getSinceDragonDamageTicks() < 200 || deltaY + 0.09800000190734881 <= 0.001
         || this.data.getActionProcessor().method_902a0a341853() > 2.0
         || this.data.getActionProcessor().method_3791941251f1() < 20) {
         return;
      }

      boolean var21 = this.data.getVelocityProcessor().getSinceExplosionTicks() < 100;

      boolean var22 = this.data.getPositionProcessor().getSinceNearBedTicks() < 30;

      boolean var159 = (this.isAnyExempt((Long)xorValue, new ExemptType[]{
            ExemptType.LAGGED_NEAR_GROUND,
            ExemptType.DEAD,
            ExemptType.WEB,
            ExemptType.JUMP_BOOST_RAN_OUT,
            ExemptType.EMPTIED_BUCKET,
            ExemptType.WORLD_CHANGE,
            ExemptType.ILLEGAL_BLOCK,
            ExemptType.BOAT,
            ExemptType.LIQUID,
            ExemptType.NOT_MOVING,
            ExemptType.FENCE,
            ExemptType.SHULKER,
            ExemptType.TRAPDOOR,
            ExemptType.SHULKER_BOX,
            ExemptType.NEAR_GROUND,
            ExemptType.FISHING_ROD,
            ExemptType.LAGGED_NEAR_GROUND_MODERN,
            ExemptType.VOID,
            ExemptType.CANCELLED_PLACE,
            ExemptType.SPECTATOR,
            ExemptType.SERVER_POSITION,
            ExemptType.PISTON,
            ExemptType.HIGH_JUMP_BOOST,
            ExemptType.NEAR_GROUND,
            ExemptType.SLIME,
            ExemptType.PARTIALLY_STUCK,
            ExemptType.FULLY_STUCK,
            ExemptType.RESPAWN,
            ExemptType.PLACED_SLIME,
            ExemptType.GLIDING,
            ExemptType.ELYTRA
      })) || ((this.data.getPositionProcessor().isExemptFlight()) || ((this.data.getPositionProcessor().isExemptCreative()) || ((this.data.getPositionProcessor().isExemptJoined()) || ((this.data.getPositionProcessor().isExemptLiquid()) || ((this.data.getPositionProcessor().isExemptLevitation()) || ((this.data.getPositionProcessor().isExemptSlowFalling()) || ((this.data.getPositionProcessor().isExemptRiptide()) || ((this.data.getPositionProcessor().isExemptVehicle()) || ((this.data.getPositionProcessor().isExemptLenientScaffolding()) || ((this.data.getPositionProcessor().isExemptTeleport()) || ((this.data.getPositionProcessor().isExemptEnderPearl()) || ((this.data.getPositionProcessor().isExemptChunk()) || ((this.data.getPositionProcessor().isExemptComboMode()) || ((this.data.getPositionProcessor().isExemptMythicMob()) || ((this.data.getPositionProcessor().isExemptClimbable()) || ((this.data.getPositionProcessor().method_b55f66e7abdc())))))))))))))))));

      boolean var23 = var159;
      byte var24 = 18;

      if (this.isAnyExempt((Long)xorValue, new ExemptType[]{ExemptType.BLOCK_PLACE, ExemptType.CANCELLED_PLACE})) {
         var24 += 30;
      }

      long flyingDelay = this.data.getConnectionProcessor().getFlyingDelay();
      boolean var27 = serverAirTicks > var24 && deltaY > -0.5;

      int sinceTeleportTicks = this.data.getActionProcessor().getSinceTeleportTicks();

      int sinceVelocityTicks = this.data.getVelocityProcessor().getSinceVelocityTicks();
      if (((((!(var27) || var23) || var21) || var22) || !(sinceVelocityTicks > 30))) {
         this.decayBuffer();
      } else { if (this.increaseBuffer() > this.MAX_BUFFER) {
            this.fail((Long)xorValue3, ("deltaY=" + deltaY + " ticks=" + serverAirTicks + " delay=" + flyingDelay + " tp=" + sinceTeleportTicks + " vel=" + sinceVelocityTicks));
         } }
   }

   @Override
   public void handleBukkitEvent(long var1, Event event2) {
   }

   private static RuntimeException a(RuntimeException runtimeException) {
      return runtimeException;
   }
}
