package me.frep.vulcan.spigot.check.impl.movement.jesus;

import com.github.retrooper.packetevents.event.PacketEvent;
import me.frep.vulcan.spigot.util.ServerUtil;
import me.frep.vulcan.spigot.util.BlockUtil;
import me.frep.vulcan.spigot.check.AbstractCheck;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.data.PlayerData;
import me.frep.vulcan.spigot.exempt.type.ExemptType;
import org.bukkit.event.Event;

@CheckInfo(name = "Jesus", type = 'D', complexType = "Jump", description = "Jumping on/in water.")
public class JesusD extends AbstractCheck {
   private static final String b = "deltaY=";

   public JesusD(PlayerData playerData) {
      super(playerData);
   }

   @Override
   public void handlePacket(PacketEvent packetEvent, long xorInput) {
      boolean var79;
      boolean var74;

      long xorValue = xorInput ^ 117490626550657L;
      long xorValue2 = xorInput ^ 75826602220648L;
      long xorValue3 = xorInput ^ 40146742852912L;
      JesusE.getJesusEControlState();

      if (!(this.isPositionEvent((Long)xorValue2, packetEvent))) { return; }

      double deltaY = this.data.getPositionProcessor().getDeltaY();

      boolean onLiquid = this.data.getPositionProcessor().isOnLiquid();

      if (this.data.getPositionProcessor().getY() > 250.0) {
         return;
      }

      boolean var21;
      if (ServerUtil.isHigherThan1_13()) {
         var79 = (this.data.getPositionProcessor().getBlockBelowModern() != null) && (BlockUtil.isAir(this.data.getPositionProcessor().getBlockBelowModern()));

         var21 = var79;
      } else {
         var74 = (this.data.getPositionProcessor().getBlockBelow() != null) && (BlockUtil.isAir(this.data.getPositionProcessor().getBlockBelow()));

         var21 = var74;
      }

      boolean var100 = (this.isAnyExempt((Long)xorValue, new ExemptType[]{
            ExemptType.LILY_PAD,
            ExemptType.STAIRS,
            ExemptType.SLAB,
            ExemptType.CAMPFIRE,
            ExemptType.CARPET,
            ExemptType.END_ROD,
            ExemptType.FENCE,
            ExemptType.BOAT,
            ExemptType.NOT_MOVING,
            ExemptType.CANCELLED_PLACE,
            ExemptType.CHAIN,
            ExemptType.SNOW,
            ExemptType.SWIMMING_JESUS,
            ExemptType.BED,
            ExemptType.TRAPDOOR,
            ExemptType.BOAT,
            ExemptType.FULLY_SUBMERGED,
            ExemptType.VELOCITY,
            ExemptType.HAPPY_GHAST,
            ExemptType.BUBBLE_COLUMN,
            ExemptType.SWIMMING_ON_OLD_VERSION,
            ExemptType.SPECTATOR,
            ExemptType.CLIMBABLE,
            ExemptType.NEAR_SOLID,
            ExemptType.SLIME,
            ExemptType.HONEY,
            ExemptType.CHUNK,
            ExemptType.SCAFFOLDING,
            ExemptType.SKULL
      })) || ((this.data.getPositionProcessor().isNearRepeater()) || ((this.data.getPositionProcessor().method_14c033c546c7()) || ((this.data.getPositionProcessor().method_825de05f7bed()) || ((this.data.getPositionProcessor().isExemptFlight()) || ((this.data.getPositionProcessor().isExemptGliding()) || ((this.data.getPositionProcessor().isExemptElytra()) || ((this.data.getPositionProcessor().isExemptLevitation()) || ((this.data.getPositionProcessor().isExemptVehicle()) || ((this.data.getPositionProcessor().isExemptRiptide()) || ((this.data.getPositionProcessor().isExemptTeleport())))))))))));

      boolean var22 = var100;
      if (!onLiquid || !var21 || var22) {
         this.decayBuffer();
      } else if ((deltaY > 0.0) && (this.increaseBuffer() > this.MAX_BUFFER)) {
         this.fail((Long)xorValue3, ("deltaY=" + deltaY));

         this.data.getActionProcessor().setUpdateSwim((Boolean)true);
      }
   }

   @Override
   public void handleBukkitEvent(long var1, Event event2) {
   }

   private static RuntimeException a(RuntimeException runtimeException) {
      return runtimeException;
   }
}
