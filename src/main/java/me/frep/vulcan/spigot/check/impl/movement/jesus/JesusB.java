package me.frep.vulcan.spigot.check.impl.movement.jesus;

import com.github.retrooper.packetevents.event.PacketEvent;
import me.frep.vulcan.spigot.check.AbstractCheck;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.data.PlayerData;
import me.frep.vulcan.spigot.exempt.type.ExemptType;
import org.bukkit.event.Event;

@CheckInfo(name = "Jesus", type = 'B', complexType = "Motion", description = "Invalid Y-change in water.")
public class JesusB extends AbstractCheck {
   public JesusB(PlayerData playerData) {
      super(playerData);
   }

   @Override
   public void handlePacket(PacketEvent packetEvent, long xorInput) {
      long xorValue = xorInput ^ 117490626550657L;
      long xorValue2 = xorInput ^ 75826602220648L;
      long xorValue3 = xorInput ^ 40146742852912L;
      JesusE.getJesusEControlState();

      if (!(this.isPositionEvent((Long)xorValue2, packetEvent))) { return; }

      double deltaY = this.data.getPositionProcessor().getDeltaY();

      double deltaXZ = this.data.getPositionProcessor().getDeltaXZ();

      boolean onLiquid = this.data.getPositionProcessor().isOnLiquid();

      if (this.data.getPositionProcessor().getY() > 250.0) {
         return;
      }

      boolean var99 = (this.isAnyExempt((Long)xorValue, new ExemptType[]{
            ExemptType.LILY_PAD,
            ExemptType.STAIRS,
            ExemptType.SLAB,
            ExemptType.CAMPFIRE,
            ExemptType.CARPET,
            ExemptType.END_ROD,
            ExemptType.FENCE,
            ExemptType.BOAT,
            ExemptType.FLOWER_POT,
            ExemptType.CANCELLED_PLACE,
            ExemptType.CHAIN,
            ExemptType.SNOW,
            ExemptType.SWIMMING_JESUS,
            ExemptType.BED,
            ExemptType.TRAPDOOR,
            ExemptType.BOAT,
            ExemptType.FULLY_SUBMERGED,
            ExemptType.BUBBLE_COLUMN,
            ExemptType.VELOCITY,
            ExemptType.DEPTH_STRIDER,
            ExemptType.DOLPHINS_GRACE,
            ExemptType.SEA_PICKLE,
            ExemptType.SWIMMING_ON_OLD_VERSION,
            ExemptType.SPECTATOR,
            ExemptType.SOUL_SAND,
            ExemptType.NOT_MOVING,
            ExemptType.NEAR_SOLID,
            ExemptType.CHUNK,
            ExemptType.SKULL,
            ExemptType.CLIMBABLE,
            ExemptType.HAPPY_GHAST,
            ExemptType.SCAFFOLDING,
            ExemptType.SLOW_FALLING
      })) || ((this.data.getPositionProcessor().method_14c033c546c7()) || ((this.data.getPositionProcessor().isExemptFlight()) || ((this.data.getPositionProcessor().isExemptGliding()) || ((this.data.getPositionProcessor().isExemptElytra()) || ((this.data.getPositionProcessor().isExemptLevitation()) || ((this.data.getPositionProcessor().isExemptVehicle()) || ((this.data.getPositionProcessor().isExemptRiptide()) || ((this.data.getPositionProcessor().isExemptTeleport()) || ((this.data.getPositionProcessor().method_876b3faeaf1e()) || ((this.data.getPositionProcessor().isNearRepeater()) || ((this.data.getPositionProcessor().method_825de05f7bed()) || (!(this.data.getPositionProcessor().method_a0318c346b21() >= 20)))))))))))));

      boolean var23 = var99;
      double var24 = 0.11;

      if (this.data.getPositionProcessor().method_fe328c4aed6b() < 10) {
         var24 += 0.05;
      }

      if (onLiquid && !var23) {
         if ((!(Math.abs(deltaY) < 0.015) || !(deltaXZ > var24))) {
            this.decayBuffer();
         } else { if (this.increaseBuffer() > this.MAX_BUFFER) {
               this.fail((Long)xorValue3, ("deltaY=" + deltaY + " deltaXZ=" + deltaXZ));

               this.data.getActionProcessor().setUpdateSwim((Boolean)true);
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
