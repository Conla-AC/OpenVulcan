package me.frep.vulcan.spigot.check.impl.movement.speed;

import com.github.retrooper.packetevents.event.PacketEvent;
import me.frep.vulcan.spigot.check.AbstractCheck;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.data.PlayerData;
import me.frep.vulcan.spigot.exempt.type.ExemptType;
import org.bukkit.event.Event;

@CheckInfo(name = "Speed", type = 'A', complexType = "Friction", description = "Invalid friction.")
public class SpeedA extends AbstractCheck {
   public SpeedA(PlayerData playerData) {
      super(playerData);
   }

   @Override
   public void handlePacket(PacketEvent packetEvent, long xorInput) {
      long xorValue = xorInput ^ 117490626550657L;
      long xorValue2 = xorInput ^ 75826602220648L;
      long xorValue3 = xorInput ^ 40146742852912L;

      if ((!(this.isPositionEvent((Long)xorValue2, packetEvent)) || this.isTeleporting()) || this.fuckedPosition()
         || this.data.getActionProcessor().getSinceCrystalDamageTicks() < 3) { return; }

      double deltaXZ2 = this.data.getPositionProcessor().getDeltaXZ();

      double var23 = this.data.getPositionProcessor().getLastDeltaXZ() * 0.91F + 0.026;
      double var25 = deltaXZ2 - var23;

      int clientAirTicks = this.data.getPositionProcessor().getClientAirTicks();

      boolean var28 = this.data.getPositionProcessor().getSinceAroundPistonTicks() < 15;

      boolean var29 = this.data.getVelocityProcessor().getSinceVelocityTicks() < 3;

      boolean var92 = (this.isAnyExempt((Long)xorValue, new ExemptType[]{
            ExemptType.ILLEGAL_BLOCK,
            ExemptType.FULLY_STUCK,
            ExemptType.DOLPHINS_GRACE,
            ExemptType.WEB,
            ExemptType.SLEEPING,
            ExemptType.GLIDING,
            ExemptType.ELYTRA,
            ExemptType.DEPTH_STRIDER,
            ExemptType.VOID,
            ExemptType.WORLD_CHANGE,
            ExemptType.CHUNK,
            ExemptType.JOINED,
            ExemptType.ENTITY_COLLISION,
            ExemptType.ANVIL,
            ExemptType.TRAPDOOR,
            ExemptType.SPECTATOR,
            ExemptType.PARTIALLY_STUCK,
            ExemptType.FENCE_GATE,
            ExemptType.FROZEN,
            ExemptType.CHORUS_FRUIT,
            ExemptType.BLOCK_BREAK,
            ExemptType.CANCELLED_MOVE
      })) || ((this.data.getPositionProcessor().isExemptFlight()) || ((this.data.getPositionProcessor().isExemptCreative()) || ((this.data.getPositionProcessor().isExemptTeleport()) || ((this.data.getPositionProcessor().isExemptLiquid()) || ((this.data.getPositionProcessor().isExemptRiptide()) || ((this.data.getPositionProcessor().isExemptEnderPearl()) || ((this.data.getPositionProcessor().isExemptVehicle()))))))));

      boolean var30 = var92;

      boolean var31 = this.data.getVelocityProcessor().getSinceExplosionTicks() < 5;
      if (clientAirTicks > 2 && !var29 && !var30 && !var28 && deltaXZ2 > 0.25 && !var31) {
         if (!(var25 > 1.0E-5)) {
            this.decayBuffer();
         } else { if (this.increaseBuffer() > this.MAX_BUFFER) {
               this.fail((Long)xorValue3, ("difference=" + var25 + " ticks=" + clientAirTicks + " deltaXZ=" + deltaXZ2));
            } }
      }
   }

   @Override
   public void handleBukkitEvent(long var1, Event event2) {
   }

   private static RuntimeException a(RuntimeException runtimeException) {
      return runtimeException;
   }
}
