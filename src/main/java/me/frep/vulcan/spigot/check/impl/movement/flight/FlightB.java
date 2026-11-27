package me.frep.vulcan.spigot.check.impl.movement.flight;

import com.github.retrooper.packetevents.event.PacketEvent;
import me.frep.vulcan.spigot.util.value.Values;
import me.frep.vulcan.spigot.data.processor.ActionProcessor;
import me.frep.vulcan.spigot.check.AbstractCheck;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.config.Config;
import me.frep.vulcan.spigot.data.PlayerData;
import me.frep.vulcan.spigot.exempt.type.ExemptType;
import org.bukkit.event.Event;

@CheckInfo(name = "Flight", type = 'B', complexType = "Prediction [C]", description = "Invalid Y-Axis movement.")
public class FlightB extends AbstractCheck {
   public FlightB(PlayerData playerData) {
      super(playerData);
   }

   @Override
   public void handlePacket(PacketEvent packetEvent, long xorInput) {
      long xorValue = xorInput ^ 117490626550657L;
      long xorValue2 = xorInput ^ 41786690056951L;
      long xorValue3 = xorInput ^ 75826602220648L;
      long xorValue4 = xorInput ^ 40146742852912L;

      if ((!(this.isPositionEvent((Long)xorValue3, packetEvent)) || this.isTeleporting()) || this.fuckedPosition()
         || this.data.getActionProcessor().getJumpBoostAmplifier() > 50
         || this.data.getActionProcessor().method_63922237cd48() > 50) { return; }

      int clientAirTicks = this.data.getPositionProcessor().getClientAirTicks();

      double deltaY = this.data.getPositionProcessor().getDeltaY();

      double lastDeltaY = this.data.getPositionProcessor().getLastDeltaY();

      if ((Math.abs(deltaY - 0.11760000228882461) <= 0.001)) {
         return;
      }

      ActionProcessor actionProcessor = this.data.getActionProcessor();

      double var26 = (lastDeltaY - actionProcessor.method_a266db105403()) * 0.98F;
      double var28 = Math.abs(deltaY - var26);
      if (deltaY + 0.09800000190734881 <= 0.005 || this.data.getActionProcessor().method_3791941251f1() < 20) {
         return;
      }

      boolean var30 = this.data.getVelocityProcessor().getSinceVelocityTicks() < 20;

      boolean var168 = (this.isAnyExempt((Long)xorValue, new ExemptType[]{
            ExemptType.BOAT,
            ExemptType.PARTIALLY_STUCK,
            ExemptType.DEAD,
            ExemptType.CHAIN,
            ExemptType.WEB,
            ExemptType.PLACING,
            ExemptType.WATERLOGGED,
            ExemptType.SLIME,
            ExemptType.WORLD_CHANGE,
            ExemptType.HONEY,
            ExemptType.FISHING_ROD,
            ExemptType.EMPTIED_BUCKET,
            ExemptType.SWEET_BERRIES,
            ExemptType.BUBBLE_COLUMN,
            ExemptType.SCAFFOLDING,
            ExemptType.NOT_MOVING,
            ExemptType.SEAGRASS,
            ExemptType.SIGN,
            ExemptType.ANVIL,
            ExemptType.END_ROD,
            ExemptType.SPECTATOR,
            ExemptType.SHULKER,
            ExemptType.SHULKER_BOX,
            ExemptType.FENCE,
            ExemptType.KELP,
            ExemptType.BLOCK_BREAK,
            ExemptType.FENCE_GATE,
            ExemptType.JOINED_CHUNK_LOAD,
            ExemptType.DOLPHINS_GRACE,
            ExemptType.PLACED_WEB,
            ExemptType.SEAGRASS,
            ExemptType.WALL,
            ExemptType.SEA_PICKLE,
            ExemptType.CHEST,
            ExemptType.DRIPSTONE,
            ExemptType.POWDER_SNOW,
            ExemptType.FULLY_STUCK,
            ExemptType.GLIDING,
            ExemptType.ELYTRA,
            ExemptType.BED,
            ExemptType.SLEEPING,
            ExemptType.CANCELLED_MOVE,
            ExemptType.SIGN,
            ExemptType.CONDUIT
      })) || ((this.data.getPositionProcessor().isExemptFlight()) || ((this.data.getPositionProcessor().isExemptCreative()) || ((this.data.getPositionProcessor().isExemptJoined()) || ((this.data.getPositionProcessor().isExemptLiquid()) || ((this.data.getPositionProcessor().isExemptLevitation()) || ((this.data.getPositionProcessor().isExemptSlowFalling()) || ((this.data.getPositionProcessor().isExemptRiptide()) || ((this.data.getPositionProcessor().isExemptVehicle()) || ((this.data.getPositionProcessor().isExemptLenientScaffolding()) || ((this.data.getPositionProcessor().isExemptTeleport()) || ((this.data.getPositionProcessor().isExemptEnderPearl()) || ((this.data.getPositionProcessor().isExemptChunk()) || ((this.data.getPositionProcessor().isExemptComboMode()) || ((this.data.getPositionProcessor().isExemptMythicMob()) || ((this.data.getPositionProcessor().isExemptClimbable()) || ((this.data.getPositionProcessor().method_876b3faeaf1e()) || ((this.data.getPositionProcessor().method_b55f66e7abdc()) || ((this.data.getPositionProcessor().method_7ddaa33b0cae())))))))))))))))))));

      boolean var31 = var168;

      double deltaXZ = this.data.getPositionProcessor().getDeltaXZ();

      boolean nearGround = this.data.getPositionProcessor().isNearGround((Long)xorValue2);
      if (Config.GHOST_WATER_FIX && deltaXZ < 0.15 && nearGround) {
         for (double var36 : ((java.lang.Iterable<java.lang.Double>) (java.lang.Iterable<?>) Values.WATER_VALUES)) {
            if (Math.abs(deltaY) > 0.0 && Math.abs(deltaY - var36) < 0.01) {
               return;
            }
         }
      }

      int var117 = 7;

      if (this.data.getActionProcessor().isHasJumpBoost()) {
         ActionProcessor actionProcessor2 = this.data.getActionProcessor();

         var117 += actionProcessor2.getJumpBoostAmplifier();
      }

      boolean var118 = clientAirTicks > var117 && var28 > 1.0E-8;

      int sinceVelocityTicks = this.data.getVelocityProcessor().getSinceVelocityTicks();

      int sinceTeleportTicks = this.data.getActionProcessor().getSinceTeleportTicks();

      long flyingDelay = this.data.getConnectionProcessor().getFlyingDelay();

      boolean hasQueuedVelocity2 = this.data.getVelocityProcessor().hasQueuedVelocity();
      if ((((!(var118) || var31) || var30) || hasQueuedVelocity2)) {
         this.decayBuffer();
      } else { if (this.increaseBuffer() > this.MAX_BUFFER) {
            this.fail((Long)xorValue4, ("deltaY=" + deltaY + " difference=" + var28 + " ticks=" + clientAirTicks + " delay=" + flyingDelay + " tp=" + sinceTeleportTicks + " vel=" + sinceVelocityTicks));
         } }
   }

   @Override
   public void handleBukkitEvent(long var1, Event event2) {
   }

   private static RuntimeException a(RuntimeException runtimeException) {
      return runtimeException;
   }
}
