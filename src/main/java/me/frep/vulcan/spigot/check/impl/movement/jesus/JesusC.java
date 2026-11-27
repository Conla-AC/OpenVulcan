package me.frep.vulcan.spigot.check.impl.movement.jesus;

import com.github.retrooper.packetevents.event.PacketEvent;
import me.frep.vulcan.spigot.check.AbstractCheck;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.data.PlayerData;
import me.frep.vulcan.spigot.exempt.type.ExemptType;
import org.bukkit.event.Event;

@CheckInfo(name = "Jesus", type = 'C', complexType = "Y Motion", description = "Invalid Y-Change in water.")
public class JesusC extends AbstractCheck {
   private static final String b = "deltaY=";

   public JesusC(PlayerData playerData) {
      super(playerData);
   }

   @Override
   public void handlePacket(PacketEvent packetEvent, long xorInput) {
      long exemptionKey = xorInput ^ 117490626550657L;
      long movementKey = xorInput ^ 75826602220648L;
      long failureKey = xorInput ^ 40146742852912L;
      JesusE.getJesusEControlState();

      if (!this.isPositionEvent(movementKey, packetEvent)) {
         return;
      }
      double deltaY = this.data.getPositionProcessor().getDeltaY();
      boolean onLiquid = this.data.getPositionProcessor().isOnLiquid();
      if (this.data.getPositionProcessor().getY() > 250.0) {
         return;
      }

      boolean exempt = this.isAnyExempt(exemptionKey, new ExemptType[]{
            ExemptType.LILY_PAD,
            ExemptType.STAIRS,
            ExemptType.SLAB,
            ExemptType.CAMPFIRE,
            ExemptType.CARPET,
            ExemptType.END_ROD,
            ExemptType.FENCE,
            ExemptType.BOAT,
            ExemptType.WEB,
            ExemptType.HAPPY_GHAST,
            ExemptType.CANCELLED_PLACE,
            ExemptType.CHAIN,
            ExemptType.SNOW,
            ExemptType.SWIMMING_JESUS,
            ExemptType.BED,
            ExemptType.TRAPDOOR,
            ExemptType.BOAT,
            ExemptType.FULLY_SUBMERGED,
            ExemptType.VELOCITY,
            ExemptType.BUBBLE_COLUMN,
            ExemptType.SWIMMING_ON_OLD_VERSION,
            ExemptType.SOUL_SAND,
            ExemptType.CLIMBABLE,
            ExemptType.SPECTATOR,
            ExemptType.NEAR_SOLID,
            ExemptType.SKULL,
            ExemptType.FLOWER_POT,
            ExemptType.CHUNK,
            ExemptType.NOT_MOVING,
            ExemptType.SCAFFOLDING
      })
      || this.data.getPositionProcessor().method_14c033c546c7()
      || this.data.getPositionProcessor().isNearRepeater()
      || this.data.getPositionProcessor().isExemptFlight()
      || this.data.getPositionProcessor().isExemptGliding()
      || this.data.getPositionProcessor().isExemptElytra()
      || this.data.getPositionProcessor().isExemptLevitation()
      || this.data.getPositionProcessor().isExemptVehicle()
      || this.data.getPositionProcessor().isExemptRiptide()
      || this.data.getPositionProcessor().isExemptTeleport()
      || this.data.getPositionProcessor().isNearWeb()
      || this.data.getPositionProcessor().method_876b3faeaf1e()
      || this.data.getPositionProcessor().method_825de05f7bed();

      if (((!(onLiquid) || exempt) || !(Math.abs(deltaY) < 0.001))) {
         this.decayBuffer();
      } else { if (this.increaseBuffer() > this.MAX_BUFFER) {
            this.fail(failureKey, "deltaY=" + deltaY);
            this.data.getActionProcessor().setUpdateSwim(true);
         } }
   }

   @Override
   public void handleBukkitEvent(long var1, Event event2) {
   }

   private static RuntimeException a(RuntimeException runtimeException) {
      return runtimeException;
   }
}
