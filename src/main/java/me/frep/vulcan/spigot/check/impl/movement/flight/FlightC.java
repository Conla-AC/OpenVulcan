package me.frep.vulcan.spigot.check.impl.movement.flight;

import com.github.retrooper.packetevents.event.PacketEvent;
import me.frep.vulcan.spigot.data.processor.VelocityProcessor;
import me.frep.vulcan.spigot.check.AbstractCheck;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.config.Config;
import me.frep.vulcan.spigot.data.PlayerData;
import me.frep.vulcan.spigot.exempt.type.ExemptType;
import org.bukkit.event.Event;

@CheckInfo(name = "Flight", type = 'C', complexType = "Ascension", description = "Invalid Y-Axis movement.")
public class FlightC extends AbstractCheck {
   public FlightC(PlayerData playerData) {
      super(playerData);
   }

   @Override
   public void handlePacket(PacketEvent packetEvent, long xorInput) {
      long xorValue = xorInput ^ 117490626550657L;
      long xorValue2 = xorInput ^ 75826602220648L;
      long xorValue3 = xorInput ^ 40146742852912L;

      if ((!(this.isPositionEvent((Long)xorValue2, packetEvent)) || this.isTeleporting()) || this.fuckedPosition()
         || Config.FLIGHT_C_IGNORE_GHOST_BLOCKS
         && this.data.getPositionProcessor().isClientOnGround()
         && this.data.getPositionProcessor().isTouchingAir()
         && this.data.getPositionProcessor().isMathematicallyOnGround()
         || this.data.getActionProcessor().method_a266db105403() != 0.08
         || Config.Vulcan_gV
         && this.data.getPositionProcessor().getY() < 5.0 && this.data.getPositionProcessor().getY() > -5.0
         || this.data.getActionProcessor().getSinceDragonDamageTicks() < 200) { return; }

      int serverAirTicks = this.data.getPositionProcessor().getServerAirTicks();

      double deltaY = this.data.getPositionProcessor().getDeltaY();
      byte var21 = 7;

      if (this.isAnyExempt((Long)xorValue, new ExemptType[]{ExemptType.BLOCK_PLACE, ExemptType.CANCELLED_PLACE})) {
         var21 += 15;
      }

      if (Math.abs(deltaY) - 0.08307781780646728 < 0.001) {
         return;
      }

      boolean var22 = serverAirTicks > var21 && deltaY > 0.0;

      boolean var23 = this.data.getPositionProcessor().getSinceNearBedTicks() < 30;

      boolean var24 = this.data.getVelocityProcessor().getSinceExplosionTicks() < 100;

      boolean var132 = !(this.data.getPositionProcessor().getSinceNearSlimeTicks() >= 80) || (!(this.data.getActionProcessor().getSinceSlimePlaceTicks() >= 80));

      boolean var25 = var132;

      boolean var165 = (this.isAnyExempt((Long)xorValue, new ExemptType[]{
            ExemptType.SHULKER_BOX,
            ExemptType.BOAT,
            ExemptType.WORLD_CHANGE,
            ExemptType.JUMP_BOOST,
            ExemptType.FENCE,
            ExemptType.LAGGED_NEAR_GROUND,
            ExemptType.ILLEGAL_BLOCK,
            ExemptType.SHULKER,
            ExemptType.FROZEN,
            ExemptType.FISHING_ROD,
            ExemptType.CANCELLED_PLACE,
            ExemptType.NOT_MOVING,
            ExemptType.SPECTATOR,
            ExemptType.CHORUS_FRUIT,
            ExemptType.PISTON,
            ExemptType.NEAR_GROUND,
            ExemptType.LAGGED_NEAR_GROUND_MODERN,
            ExemptType.EMPTIED_BUCKET,
            ExemptType.GLIDING,
            ExemptType.ELYTRA,
            ExemptType.BOAT,
            ExemptType.PLACED_SLIME,
            ExemptType.DEAD
      })) || ((this.data.getPositionProcessor().isExemptFlight()) || ((this.data.getPositionProcessor().isExemptCreative()) || ((this.data.getPositionProcessor().isExemptJoined()) || ((this.data.getPositionProcessor().isExemptLiquid()) || ((this.data.getPositionProcessor().isExemptLevitation()) || ((this.data.getPositionProcessor().isExemptSlowFalling()) || ((this.data.getPositionProcessor().isExemptRiptide()) || ((this.data.getPositionProcessor().isExemptVehicle()) || ((this.data.getPositionProcessor().isExemptLenientScaffolding()) || ((this.data.getPositionProcessor().isExemptTeleport()) || ((this.data.getPositionProcessor().isExemptEnderPearl()) || ((this.data.getPositionProcessor().isExemptChunk()) || ((this.data.getPositionProcessor().isExemptComboMode()) || ((this.data.getPositionProcessor().isExemptMythicMob()) || ((this.data.getPositionProcessor().isExemptClimbable()) || ((this.data.getPositionProcessor().method_b55f66e7abdc())))))))))))))))));

      boolean var26 = var165;

      long flyingDelay = this.data.getConnectionProcessor().getFlyingDelay();

      boolean var172 = (!(this.data.getActionProcessor().getSinceNonFallDamageTicks() >= 40) && !(serverAirTicks >= 30)) || (!(this.data.getVelocityProcessor().getSinceVelocityEnqueueTicks() >= 40));

      boolean var29 = var172;

      int sinceTeleportTicks = this.data.getActionProcessor().getSinceTeleportTicks();
      if ((((((!(var22) || var26) || var25) || var29) || var23) || var24)) {
         this.decayBuffer();
      } else { if (this.increaseBuffer() > this.MAX_BUFFER) {
            String var10001 = ("deltaY=" + deltaY + " ticks=" + serverAirTicks + " delay=" + flyingDelay + " tp=" + sinceTeleportTicks + " v=");

            VelocityProcessor velocityProcessor2 = this.data.getVelocityProcessor();

            this.fail((Long)xorValue3, ((var10001 + velocityProcessor2.getSinceVelocityTicks())));
         } }
   }

   @Override
   public void handleBukkitEvent(long var1, Event event2) {
   }

   private static RuntimeException a(RuntimeException runtimeException) {
      return runtimeException;
   }
}
