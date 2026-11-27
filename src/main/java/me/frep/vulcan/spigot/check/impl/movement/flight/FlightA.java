package me.frep.vulcan.spigot.check.impl.movement.flight;

import com.github.retrooper.packetevents.event.PacketEvent;
import me.frep.vulcan.spigot.data.processor.ActionProcessor;
import me.frep.vulcan.spigot.check.AbstractCheck;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.config.Config;
import me.frep.vulcan.spigot.data.PlayerData;
import me.frep.vulcan.spigot.exempt.type.ExemptType;
import org.bukkit.event.Event;

@CheckInfo(name = "Flight", type = 'A', complexType = "Prediction [S]", description = "Invalid Y-Axis movement.")
public class FlightA extends AbstractCheck {
   public FlightA(PlayerData playerData) {
      super(playerData);
   }

   @Override
   public void handlePacket(PacketEvent packetEvent, long xorInput) {
      long xorValue = xorInput ^ 117490626550657L;
      long xorValue2 = xorInput ^ 75826602220648L;
      long xorValue3 = xorInput ^ 40146742852912L;

      if ((!(this.isPositionEvent((Long)xorValue2, packetEvent)) || this.isTeleporting()) || this.fuckedPosition()
         || Config.FLIGHT_A_IGNORE_GHOST_BLOCKS
         && this.data.getPositionProcessor().isClientOnGround()
         && this.data.getPositionProcessor().isTouchingAir()
         && this.data.getPositionProcessor().isMathematicallyOnGround()
         || this.data.getVelocityProcessor().hasQueuedVelocity()) { return; }

      int serverAirTicks = this.data.getPositionProcessor().getServerAirTicks();

      double deltaY = this.data.getPositionProcessor().getDeltaY();

      if (((Math.abs(deltaY - 0.11760000228882461) <= 0.001)) && this.isAnyExempt((Long)xorValue, new ExemptType[]{ExemptType.FAST})
         || deltaY + 0.09800000190734881 <= 0.001) {
         return;
      }

      double lastDeltaY = this.data.getPositionProcessor().getLastDeltaY();

      ActionProcessor actionProcessor = this.data.getActionProcessor();

      double var24 = (lastDeltaY - actionProcessor.method_a266db105403()) * 0.98F;
      double var26 = Math.abs(deltaY - var24);

      boolean var28 = this.data.getVelocityProcessor().getSinceVelocityTicks() < 20;
      if ((serverAirTicks < 30) && this.isAnyExempt((Long)xorValue, new ExemptType[]{ExemptType.PISTON})) {
         return;
      }

      long flyingDelay = this.data.getConnectionProcessor().getFlyingDelay();
      int var31 = 6;

      if (this.data.getActionProcessor().isHasJumpBoost()) {
         ActionProcessor actionProcessor2 = this.data.getActionProcessor();

         var31 += actionProcessor2.getJumpBoostAmplifier();
      }

      if (this.data.getActionProcessor().method_ae9e1c718b83()) {
         ActionProcessor actionProcessor3 = this.data.getActionProcessor();

         var31 += actionProcessor3.method_63922237cd48();
      }

      boolean var32 = serverAirTicks > var31 && var26 > 1.0E-8 && serverAirTicks > 6;

      boolean var162 = (this.isAnyExempt((Long)xorValue, new ExemptType[]{
            ExemptType.SHULKER_BOX,
            ExemptType.WEB,
            ExemptType.BOAT,
            ExemptType.ILLEGAL_BLOCK,
            ExemptType.SLEEPING,
            ExemptType.SLOW_FALLING,
            ExemptType.SHULKER,
            ExemptType.TRAPDOOR,
            ExemptType.FISHING_ROD,
            ExemptType.LILY_PAD,
            ExemptType.SPECTATOR,
            ExemptType.HONEY,
            ExemptType.CHORUS_FRUIT,
            ExemptType.BED,
            ExemptType.CHAIN,
            ExemptType.WORLD_CHANGE,
            ExemptType.CANCELLED_PLACE,
            ExemptType.GLIDING,
            ExemptType.ELYTRA,
            ExemptType.LAGGED_NEAR_GROUND_MODERN,
            ExemptType.EMPTIED_BUCKET,
            ExemptType.DEAD,
            ExemptType.CANCELLED_BREAK,
            ExemptType.FENCE,
            ExemptType.LAGGED_NEAR_GROUND,
            ExemptType.BLOCK_PLACE_FAST,
            ExemptType.GLASS_PANE,
            ExemptType.NOT_MOVING
      })) || ((this.data.getPositionProcessor().isExemptFlight()) || ((this.data.getPositionProcessor().isExemptCreative()) || ((this.data.getPositionProcessor().isExemptJoined()) || ((this.data.getPositionProcessor().isExemptLiquid()) || ((this.data.getPositionProcessor().isExemptLevitation()) || ((this.data.getPositionProcessor().isExemptSlowFalling()) || ((this.data.getPositionProcessor().isExemptRiptide()) || ((this.data.getPositionProcessor().isExemptVehicle()) || ((this.data.getPositionProcessor().isExemptLenientScaffolding()) || ((this.data.getPositionProcessor().isExemptTeleport()) || ((this.data.getPositionProcessor().isExemptEnderPearl()) || ((this.data.getPositionProcessor().isExemptComboMode()) || ((this.data.getPositionProcessor().isExemptMythicMob()) || ((this.data.getPositionProcessor().isExemptClimbable()) || ((this.data.getPositionProcessor().isExemptChunk()) || ((this.data.getPositionProcessor().method_b55f66e7abdc())))))))))))))))));

      boolean var33 = var162;

      int sinceTeleportTicks = this.data.getActionProcessor().getSinceTeleportTicks();

      int sinceVelocityTicks = this.data.getVelocityProcessor().getSinceVelocityTicks();
      if (((!(var32) || var33) || var28)) {
         this.decayBuffer();
      } else { if (this.increaseBuffer() > this.MAX_BUFFER) {
            this.fail((Long)xorValue3, ("deltaY=" + deltaY + " difference=" + var26 + " ticks=" + serverAirTicks + " delay=" + flyingDelay + " tp=" + sinceTeleportTicks + " vel=" + sinceVelocityTicks));
         } }
   }

   @Override
   public void handleBukkitEvent(long var1, Event event2) {
   }

   private static RuntimeException a(RuntimeException runtimeException) {
      return runtimeException;
   }
}
