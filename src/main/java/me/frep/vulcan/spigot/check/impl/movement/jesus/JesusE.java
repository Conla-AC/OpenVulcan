package me.frep.vulcan.spigot.check.impl.movement.jesus;

import com.github.retrooper.packetevents.event.PacketEvent;
import me.frep.vulcan.spigot.util.PlayerUtil;
import me.frep.vulcan.spigot.util.ServerUtil;
import me.frep.vulcan.spigot.check.AbstractCheck;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.data.PlayerData;
import me.frep.vulcan.spigot.exempt.type.ExemptType;
import org.bukkit.event.Event;

@CheckInfo(name = "Jesus", type = 'E', complexType = "Speed", description = "Moving too quickly on water.")
public class JesusE extends AbstractCheck {
   private static String[] Vulcan_m = new String[]{null, null, null};

   public JesusE(PlayerData playerData) {
      super(playerData);
   }

   @Override
   public void handlePacket(PacketEvent packetEvent, long xorInput) {
      long xorValue = xorInput ^ 117490626550657L;
      long xorValue2 = xorInput ^ 38413083474165L;
      long xorValue3 = xorInput ^ 75826602220648L;
      long xorValue4 = xorInput ^ 40146742852912L;
      getJesusEControlState();

      if (!(this.isPositionEvent((Long)xorValue3, packetEvent))) { return; }

      double deltaXZ = this.data.getPositionProcessor().getDeltaXZ();

      boolean onLiquid = this.data.getPositionProcessor().isOnLiquid();

      if (!(this.data.getPositionProcessor().getY() > 250.0) && this.data.getPositionProcessor().isNearBorder()) {
      }

      boolean var101 = (this.isAnyExempt((Long)xorValue, new ExemptType[]{
            ExemptType.LILY_PAD,
            ExemptType.STAIRS,
            ExemptType.SLAB,
            ExemptType.CAMPFIRE,
            ExemptType.CARPET,
            ExemptType.END_ROD,
            ExemptType.FENCE,
            ExemptType.FLOWER_POT,
            ExemptType.HAPPY_GHAST,
            ExemptType.NOT_MOVING,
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
            ExemptType.FENCE,
            ExemptType.FENCE_GATE,
            ExemptType.SWIMMING_ON_OLD_VERSION,
            ExemptType.SPECTATOR,
            ExemptType.BLOCK_PLACE,
            ExemptType.CLIMBABLE,
            ExemptType.NEAR_SOLID,
            ExemptType.SLOW_FALLING,
            ExemptType.CHUNK,
            ExemptType.WALL,
            ExemptType.SCAFFOLDING,
            ExemptType.SLIME,
            ExemptType.SKULL
      })) || ((this.data.getPositionProcessor().method_825de05f7bed()) || ((this.data.getPositionProcessor().method_14c033c546c7()) || ((this.data.getPositionProcessor().isNearRepeater()) || ((this.data.getPositionProcessor().isExemptFlight()) || ((this.data.getPositionProcessor().isExemptGliding()) || ((this.data.getPositionProcessor().isExemptElytra()) || ((this.data.getPositionProcessor().isExemptLevitation()) || ((this.data.getPositionProcessor().isExemptVehicle()) || ((this.data.getPositionProcessor().isExemptRiptide()) || ((this.data.getPositionProcessor().isExemptTeleport()) || ((this.data.getPositionProcessor().method_876b3faeaf1e()))))))))))));

      boolean var23 = var101;

      final java.lang.Float var10004Arg2 = 0.166F;
      java.lang.Long var10004Arg1 = xorValue2;

      double baseSpeed = PlayerUtil.getBaseSpeed(this.data, var10004Arg1, var10004Arg2);
      if (this.data.getPositionProcessor().method_fe328c4aed6b() < 10) {
         baseSpeed += 0.35;
      } else { if (!(this.data.getPositionProcessor().getSinceSwimmingTicks() >= 20)) {
            baseSpeed += 0.35;
         } }

      if (ServerUtil.isHigherThan1_9() && this.data.getPositionProcessor().getSinceEntityCollisionTicks() < 20) {
         baseSpeed += 0.2;
      }

      if (!onLiquid || var23) {
         this.decayBuffer();
      } else if ((deltaXZ > baseSpeed) && (this.increaseBuffer() > this.MAX_BUFFER)) {
         this.fail((Long)xorValue4, ("deltaXZ=" + deltaXZ + " max=" + baseSpeed));

         this.data.getActionProcessor().setUpdateSwim((Boolean)true);
      }
   }

   @Override
   public void handleBukkitEvent(long var1, Event event2) {
   }

   public static void setJesusEControlState(String[] stringArray) {
      Vulcan_m = stringArray;
   }

   // Legacy entry retained for reflective and external callers.
   public static void method_7016834d07a4(String[] stringArray) {
      setJesusEControlState(stringArray);
   }

   public static String[] getJesusEControlState() {
      return Vulcan_m;
   }

   // Legacy entry retained for reflective and external callers.
   public static String[] method_e1c6af02496c() {
      return getJesusEControlState();
   }

   private static RuntimeException a(RuntimeException runtimeException) {
      return runtimeException;
   }
}
