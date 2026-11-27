package me.frep.vulcan.spigot.check.impl.movement.flight;

import com.github.retrooper.packetevents.event.PacketEvent;
import me.frep.vulcan.spigot.data.processor.VelocityProcessor;
import me.frep.vulcan.spigot.check.AbstractCheck;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.config.Config;
import me.frep.vulcan.spigot.data.PlayerData;
import me.frep.vulcan.spigot.exempt.type.ExemptType;
import org.bukkit.event.Event;

@CheckInfo(name = "Flight", type = 'E', complexType = "Hover", description = "Invalid Y-Axis movement.")
public class FlightE extends AbstractCheck {
   public FlightE(PlayerData playerData) {
      super(playerData);
   }

   @Override
   public void handlePacket(PacketEvent packetEvent, long xorInput) {
      long xorValue = xorInput ^ 117490626550657L;
      long xorValue2 = xorInput ^ 75826602220648L;
      long xorValue3 = xorInput ^ 40146742852912L;

      if ((!(this.isPositionEvent((Long)xorValue2, packetEvent)) || this.isTeleporting()) || this.fuckedPosition()
         || Config.FLIGHT_E_IGNORE_GHOST_BLOCKS
         && this.data.getPositionProcessor().isClientOnGround()
         && this.data.getPositionProcessor().isTouchingAir()
         && this.data.getPositionProcessor().isMathematicallyOnGround()
         || this.data.getActionProcessor().method_a266db105403() != 0.08) { return; }

      double deltaY2 = this.data.getPositionProcessor().getDeltaY();

      double lastDeltaY = this.data.getPositionProcessor().getLastDeltaY();
      double var22 = Math.abs(deltaY2 - lastDeltaY);

      boolean touchingAir = this.data.getPositionProcessor().isTouchingAir();

      int serverAirTicks = this.data.getPositionProcessor().getServerAirTicks();

      long flyingDelay = this.data.getConnectionProcessor().getFlyingDelay();
      boolean var28 = serverAirTicks > 3 && Math.abs(deltaY2) < 0.5 && var22 < 0.05 && touchingAir;

      boolean var153 = (this.isAnyExempt((Long)xorValue, new ExemptType[]{
            ExemptType.BED,
            ExemptType.EMPTIED_BUCKET,
            ExemptType.WEB,
            ExemptType.LAGGED_NEAR_GROUND,
            ExemptType.SLEEPING,
            ExemptType.JOINED_CHUNK_LOAD,
            ExemptType.ILLEGAL_BLOCK,
            ExemptType.BOAT,
            ExemptType.SHULKER,
            ExemptType.BLOCK_PLACE,
            ExemptType.LAGGED_NEAR_GROUND_MODERN,
            ExemptType.TRAPDOOR,
            ExemptType.WORLD_CHANGE,
            ExemptType.NOT_MOVING,
            ExemptType.LILY_PAD,
            ExemptType.SPECTATOR,
            ExemptType.SHULKER_BOX,
            ExemptType.GLIDING,
            ExemptType.ELYTRA,
            ExemptType.HONEY,
            ExemptType.CANCELLED_PLACE,
            ExemptType.FENCE,
            ExemptType.SWEET_BERRIES,
            ExemptType.DEAD
      })) || ((this.data.getPositionProcessor().isExemptFlight()) || ((this.data.getPositionProcessor().isExemptCreative()) || ((this.data.getPositionProcessor().isExemptJoined()) || ((this.data.getPositionProcessor().isExemptLiquid()) || ((this.data.getPositionProcessor().isExemptLevitation()) || ((this.data.getPositionProcessor().isExemptSlowFalling()) || ((this.data.getPositionProcessor().isExemptRiptide()) || ((this.data.getPositionProcessor().isExemptVehicle()) || ((this.data.getPositionProcessor().isExemptLenientScaffolding()) || ((this.data.getPositionProcessor().isExemptTeleport()) || ((this.data.getPositionProcessor().isExemptEnderPearl()) || ((this.data.getPositionProcessor().isExemptChunk()) || ((this.data.getPositionProcessor().isExemptComboMode()) || ((this.data.getPositionProcessor().isExemptMythicMob()) || ((this.data.getPositionProcessor().isExemptClimbable()) || ((this.data.getPositionProcessor().method_b55f66e7abdc()) || (!(this.data.getVelocityProcessor().getSinceExplosionTicks() >= 20) || (!(this.data.getVelocityProcessor().getSinceVelocityTicks() >= 20) || (!(this.data.getVelocityProcessor().getSinceVelocityEnqueueTicks() >= 20))))))))))))))))))));

      boolean var29 = var153;

      int sinceTeleportTicks = this.data.getActionProcessor().getSinceTeleportTicks();
      if ((!(var28) || var29)) {
         this.decayBuffer();
      } else { if (this.increaseBuffer() > this.MAX_BUFFER) {
            String var10001 = ("ticks=" + serverAirTicks + " acceleration=" + var22 + " deltaY=" + deltaY2 + " delay=" + flyingDelay + " tp=" + sinceTeleportTicks + " vel=");

            VelocityProcessor velocityProcessor = this.data.getVelocityProcessor();

            this.fail((Long)xorValue3, ((var10001 + velocityProcessor.getSinceVelocityTicks())));
         } }
   }

   @Override
   public void handleBukkitEvent(long var1, Event event2) {
   }

   private static RuntimeException a(RuntimeException runtimeException) {
      return runtimeException;
   }
}
