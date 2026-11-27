package me.frep.vulcan.spigot.check.impl.movement.speed;

import com.github.retrooper.packetevents.event.PacketEvent;
import java.util.UUID;
import me.frep.vulcan.spigot.util.ServerUtil;
import me.frep.vulcan.spigot.data.processor.VelocityProcessor;
import me.frep.vulcan.spigot.data.processor.PositionProcessor;
import me.frep.vulcan.spigot.data.processor.ActionProcessor;
import me.frep.vulcan.spigot.check.AbstractCheck;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.config.Config;
import me.frep.vulcan.spigot.data.PlayerData;
import me.frep.vulcan.spigot.exempt.type.ExemptType;
import org.bukkit.event.Event;

@CheckInfo(name = "Speed", type = 'C', complexType = "Air", description = "Moving too quickly in the air.")
public class SpeedC extends AbstractCheck {
   public final UUID Vulcan_Q;
   private static final long b = 11621811626013L;

   public SpeedC(PlayerData playerData) {
      super(playerData);

      this.Vulcan_Q = UUID.fromString("662a6b8d-da3e-4c1c-8813-96ea6097278d");
   }

   @Override
   public void handlePacket(PacketEvent packetEvent, long xorInput) {
      long xorValue = xorInput ^ 117490626550657L;
      long xorValue2 = xorInput ^ 75826602220648L;
      long xorValue3 = xorInput ^ 40146742852912L;

      { if (((!(this.isPositionEvent((Long)xorValue2, packetEvent)) || this.isTeleporting()) || this.fuckedPosition())) { return; }
         {
            if (this.data.getActionProcessor().getJumpBoostAmplifier() > 50
               || this.data.getActionProcessor().method_63922237cd48() > 50) {
               return;
            }

            double deltaXZ = this.data.getPositionProcessor().getDeltaXZ();

            double deltaY = this.data.getPositionProcessor().getDeltaY();

            int clientAirTicks = this.data.getPositionProcessor().getClientAirTicks();

            boolean var23 = this.data.getPositionProcessor().getSinceIceTicks() < 40;

            boolean var24 = this.data.getPositionProcessor().getSinceCollidingVerticallyTicks() < 30;

            boolean var25 = this.data.getPositionProcessor().getSinceNearSlimeTicks() < 30;

            boolean var26 = this.data.getPositionProcessor().getSinceSoulSpeedTicks() < 30;
            double var27 = 0.3625;

            double var31 = this.data.getActionProcessor().getGenericMovementSpeed() / 0.1;
            double var115 = var27 * var31;
            if (var24) {
               var115 += 0.1;
            }

            if (this.isAnyExempt((Long)xorValue, new ExemptType[]{ExemptType.CANCELLED_PLACE})) {
               var115 += 0.1;
            }

            if (this.data.getPositionProcessor().getSinceAroundSlimeTicks() < 15) {
               var115 += 0.6;
            }

            if (clientAirTicks == 2
               && this.data.getPositionProcessor().getSinceCollidingVerticallyTicks() < 50 && deltaY == -0.07840000152587834) {
               var115 += 0.165;
            }

            if (var23) {
               var115 += 0.25;
            }

            if (var24 && var23) {
               var115 += 0.3;
            }

            if (this.isAnyExempt((Long)xorValue, new ExemptType[]{ExemptType.STAIRS})) {
               var115 += 0.05;
            }

            if (var25) {
               var115 += 0.1;
            }

            if (ServerUtil.isHigherThan1_16() && var26) {
               var115 += 0.3;
            }

            int sinceVelocityTicks = this.data.getVelocityProcessor().getSinceVelocityTicks();

            VelocityProcessor velocityProcessor = this.data.getVelocityProcessor();

            double var116 = var115 + velocityProcessor.getMaxQueuedVelocityXZ() * Math.pow(0.915F, sinceVelocityTicks);
            if (sinceVelocityTicks < 10) {
               var116 += 0.025;
            }

            int sinceExplosionTicks = this.data.getVelocityProcessor().getSinceExplosionTicks();

            VelocityProcessor velocityProcessor2 = this.data.getVelocityProcessor();

            double var117 = var116 + velocityProcessor2.getRetainedPositiveExplosionXZ() * Math.pow(0.915F, sinceExplosionTicks);
            if (sinceExplosionTicks < 10) {
               var117 += 0.025;
            }

            if (ServerUtil.isHigherThan1_13() && this.data.getPositionProcessor().getSinceHoneyTicks() < 20) {
               var117 += 0.125;
            }

            if (this.data.getActionProcessor().getSinceIcePlaceTicks() < 40) {
               var117 += 0.2;
            }

            if (this.isAnyExempt((Long)xorValue, new ExemptType[]{ExemptType.FARMLAND})) {
               var117 += 0.025;
            }

            if (ServerUtil.isHigherThan1_9() && Config.ENTITY_COLLISION_FIX
               && this.data.getPositionProcessor().getSinceEntityCollisionTicks() < 20) {
               var117 += 0.1;
            }

            if (this.isAnyExempt((Long)xorValue, new ExemptType[]{ExemptType.PISTON})) {
               var117 += 0.325;
            }

            if (this.isAnyExempt((Long)xorValue, new ExemptType[]{ExemptType.SNOW})) {
               var117 += 0.05;
            }

            if (this.data.getActionProcessor().getSinceFireballDamageTicks() < 30) {
               var117 += 0.75;
            }

            if (this.data.getActionProcessor().getSinceCrystalDamageTicks() < 5) {
               var117++;
            } else {
               if (this.data.getActionProcessor().getSinceCrystalDamageTicks() > 5
                  && this.data.getActionProcessor().getSinceCrystalDamageTicks() < 25) {
                  var117 += 0.5;
               }
            }

            if (this.data.getPositionProcessor().getSinceSpeedTicks() < 15
               && this.data.getPositionProcessor().getSinceSpeedTicks() < 0) {
               ActionProcessor actionProcessor = this.data.getActionProcessor();

               var117 += actionProcessor.method_ce52dff5259f() * 0.075;
            }

            {
               if (this.data.getPositionProcessor().getSinceGlidingTicks() < 30) {
                  PositionProcessor positionProcessor2 = this.data.getPositionProcessor();
                  var117 += positionProcessor2.getLastGlidingDeltaXZ() + 0.15;
               } else { if (!(this.data.getActionProcessor().getTicksSincePacketGliding() >= 30)) {
                     PositionProcessor positionProcessor2 = this.data.getPositionProcessor();
                     var117 += positionProcessor2.getLastGlidingDeltaXZ() + 0.15;
                  } }
            }

            if (var117 < 0.36) {
               var117 = 0.36;
            }

            boolean var35 = this.isAnyExempt((Long)xorValue, new ExemptType[]{
                  ExemptType.JOINED,
                  ExemptType.ILLEGAL_BLOCK,
                  ExemptType.RIPTIDE,
                  ExemptType.SHULKER,
                  ExemptType.CHORUS_FRUIT,
                  ExemptType.FLIGHT,
                  ExemptType.CREATIVE,
                  ExemptType.VEHICLE,
                  ExemptType.SHULKER_BOX,
                  ExemptType.CHUNK,
                  ExemptType.DRAGON_DAMAGE,
                  ExemptType.FISHING_ROD,
                  ExemptType.DOLPHINS_GRACE,
                  ExemptType.ENDER_PEARL,
                  ExemptType.TELEPORT,
                  ExemptType.WORLD_CHANGE,
                  ExemptType.FROZEN,
                  ExemptType.DEATH,
                  ExemptType.SLEEPING,
                  ExemptType.BOAT,
                  ExemptType.SPECTATOR,
                  ExemptType.GLIDING,
                  ExemptType.ANVIL,
                  ExemptType.FULLY_STUCK,
                  ExemptType.PARTIALLY_STUCK,
                  ExemptType.CANCELLED_MOVE,
                  ExemptType.ENTITY_CRAM_FIX
            });
            double var36 = deltaXZ - var117;
            boolean var38 = clientAirTicks > 1 && var36 > Config.SPEED_C_MIN_DIFFERENCE;
            if (var38 && !var35) {
               if (!(this.increaseBuffer() > this.MAX_BUFFER)
                  && (!(var36 > 0.5) || !(var36 < 100.0)
                  || this.isAnyExempt((Long)xorValue, new ExemptType[]{ExemptType.SERVER_POSITION_FAST}))) {
                  return;
               }

               String var174 = ("speed=" + deltaXZ + " max=" + var117 + " diff=" + var36 + " ticks=" + clientAirTicks + " deltaY=" + deltaY + " t=");

               ActionProcessor actionProcessor2 = this.data.getActionProcessor();

               this.fail((Long)xorValue3, ((var174 + actionProcessor2.getTicksSincePacketGliding())));
            } else {
               this.decayBuffer();
            }
         } }
   }

   @Override
   public void handleBukkitEvent(long var1, Event event2) {
   }

   private static RuntimeException a(RuntimeException runtimeException) {
      return runtimeException;
   }
}
