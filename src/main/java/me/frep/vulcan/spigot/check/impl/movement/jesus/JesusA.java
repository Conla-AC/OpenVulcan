package me.frep.vulcan.spigot.check.impl.movement.jesus;

import com.github.retrooper.packetevents.event.PacketEvent;
import me.frep.vulcan.spigot.check.AbstractCheck;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.data.PlayerData;
import me.frep.vulcan.spigot.exempt.type.ExemptType;
import org.bukkit.event.Event;

@CheckInfo(name = "Jesus", type = 'A', complexType = "Ground", description = "Walking on water.")
public class JesusA extends AbstractCheck {
   public JesusA(PlayerData playerData) {
      super(playerData);
   }

   @Override
   public void handlePacket(PacketEvent packetEvent, long xorInput) {
      long xorValue = xorInput ^ 117490626550657L;
      long xorValue2 = xorInput ^ 132317080445479L;
      long xorValue3 = xorInput ^ 75826602220648L;
      JesusE.getJesusEControlState();

      if (!(this.isPositionEvent((Long)xorValue3, packetEvent))) { return; }

      boolean onLiquid = this.data.getPositionProcessor().isOnLiquid();

      double deltaXZ = this.data.getPositionProcessor().getDeltaXZ();

      if (this.data.getPositionProcessor().getY() > 250.0) {
         return;
      }

      boolean clientOnGround = this.data.getPositionProcessor().isClientOnGround();

      boolean mathematicallyOnGround = this.data.getPositionProcessor().isMathematicallyOnGround();

      boolean var98 = (this.isAnyExempt((Long)xorValue, new ExemptType[]{
            ExemptType.LILY_PAD,
            ExemptType.STAIRS,
            ExemptType.SLAB,
            ExemptType.CAMPFIRE,
            ExemptType.CARPET,
            ExemptType.END_ROD,
            ExemptType.FENCE,
            ExemptType.BOAT,
            ExemptType.HAPPY_GHAST,
            ExemptType.CANCELLED_PLACE,
            ExemptType.CHAIN,
            ExemptType.SNOW,
            ExemptType.SWIMMING_JESUS,
            ExemptType.BED,
            ExemptType.TRAPDOOR,
            ExemptType.BOAT,
            ExemptType.DOLPHINS_GRACE,
            ExemptType.FLOWER_POT,
            ExemptType.SPECTATOR,
            ExemptType.SCAFFOLDING,
            ExemptType.SKULL,
            ExemptType.SEA_PICKLE,
            ExemptType.NEAR_SOLID,
            ExemptType.NOT_MOVING,
            ExemptType.BLOCK_PLACE
      })) || ((this.data.getPositionProcessor().isExemptFlight()) || ((this.data.getPositionProcessor().isExemptGliding()) || ((this.data.getPositionProcessor().isExemptLevitation()) || ((this.data.getPositionProcessor().isExemptVehicle()) || ((this.data.getPositionProcessor().isExemptRiptide()) || ((this.data.getPositionProcessor().isExemptTeleport()) || ((this.data.getPositionProcessor().isExemptChunk()) || ((this.data.getPositionProcessor().method_14c033c546c7()) || ((this.data.getPositionProcessor().isNearRepeater()) || ((this.data.getPositionProcessor().method_876b3faeaf1e()) || ((this.data.getPositionProcessor().method_825de05f7bed()) || (!(this.data.getPositionProcessor().method_a0318c346b21() >= 20)))))))))))));

      boolean var23 = var98;
      if ((((!(onLiquid) || (!(clientOnGround) && !(mathematicallyOnGround))) || var23) || !(deltaXZ > 0.1))) {
         this.decayBuffer();
      } else { if (this.increaseBuffer() > this.MAX_BUFFER) {
            this.failWithoutDetails((Long)xorValue2);

            this.data.getActionProcessor().setUpdateSwim((Boolean)true);
         } }
   }

   @Override
   public void handleBukkitEvent(long var1, Event event2) {
   }

   private static RuntimeException a(RuntimeException runtimeException) {
      return runtimeException;
   }
}
