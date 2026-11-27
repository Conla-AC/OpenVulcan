package me.frep.vulcan.spigot.check.impl.movement.fastclimb;

import com.github.retrooper.packetevents.event.PacketEvent;
import me.frep.vulcan.spigot.util.ServerUtil;
import me.frep.vulcan.spigot.util.BlockUtil;
import me.frep.vulcan.spigot.check.AbstractCheck;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.data.PlayerData;
import me.frep.vulcan.spigot.exempt.type.ExemptType;
import org.bukkit.Material;
import org.bukkit.event.Event;

@CheckInfo(name = "Fast Climb", type = 'A', complexType = "Limit", description = "Climbing too quickly")
public class FastClimbA extends AbstractCheck {
   private static boolean Vulcan_I = false;

   public FastClimbA(PlayerData playerData) {
      super(playerData);
   }

   @Override
   public void handlePacket(PacketEvent packetEvent, long xorInput) {
      long xorValue = xorInput ^ 137009251934887L;
      long xorValue2 = xorInput ^ 117490626550657L;
      long xorValue3 = xorInput ^ 75826602220648L;
      long xorValue4 = xorInput ^ 40146742852912L;

      if (!(this.isPositionEvent((Long)xorValue3, packetEvent))) { return; }

      int climbableTicks = this.data.getPositionProcessor().getClimbableTicks();

      double deltaY = this.data.getPositionProcessor().getDeltaY();

      boolean onClimbable = this.data.getPositionProcessor().isOnClimbable();

      if (this.data.getActionProcessor().method_a266db105403() < 0.08
         || this.data.getActionProcessor().getDistanceFromLastBreak() < 1.25
         && this.data.getActionProcessor().getDistanceFromLastBreak() > 0.0) {
         return;
      }

      boolean var24 = false;

      if (ServerUtil.isHigherThan1_13()) {
         if (this.data.getPositionProcessor().getBlockBelowModern() != null
            && this.data.getPositionProcessor().getBlockBelow2Modern() != null) {
            Material blockBelowModern = this.data.getPositionProcessor().getBlockBelowModern();

            Material blockBelow2Modern = this.data.getPositionProcessor().getBlockBelow2Modern();

            if (BlockUtil.isClimbable(blockBelowModern, (Long)xorValue)
               && BlockUtil.isClimbable(blockBelow2Modern, (Long)xorValue)) {
               var24 = true;
            }
         }
      } else {
         if (this.data.getPositionProcessor().getBlockBelow() != null
            && this.data.getPositionProcessor().getBlockBelow2() != null) {
            Material blockBelow = this.data.getPositionProcessor().getBlockBelow();

            Material blockBelow2 = this.data.getPositionProcessor().getBlockBelow2();

            if (BlockUtil.isClimbable(blockBelow, (Long)xorValue)
               && BlockUtil.isClimbable(blockBelow2, (Long)xorValue)) {
               var24 = true;
            }
         }
      }

      double var72 = 0.118;

      if (this.data.getVelocityProcessor().getSinceVelocityTicks() < 20
         || this.data.getVelocityProcessor().getSinceExplosionTicks() < 20 || !var24) {
         return;
      }

      boolean var27 = deltaY > var72 && climbableTicks > 3 && onClimbable;

      boolean var28 = this.isAnyExempt((Long)xorValue2, new ExemptType[]{
            ExemptType.JUMP_BOOST,
            ExemptType.FLIGHT,
            ExemptType.CREATIVE,
            ExemptType.GLIDING,
            ExemptType.LEVITATION,
            ExemptType.SLEEPING,
            ExemptType.ENDER_PEARL,
            ExemptType.TELEPORT,
            ExemptType.WORLD_CHANGE,
            ExemptType.DEATH,
            ExemptType.SCAFFOLDING,
            ExemptType.LIQUID,
            ExemptType.WATERLOGGED,
            ExemptType.BLOCK_PLACE,
            ExemptType.RIPTIDE,
            ExemptType.LIQUID,
            ExemptType.BUBBLE_COLUMN,
            ExemptType.SLIME,
            ExemptType.PROJECTILE_DAMAGE,
            ExemptType.WALL
      });
      if ((!(var27) || var28)) {
         this.decayBuffer();
      } else { if (this.increaseBuffer() > this.MAX_BUFFER || deltaY > 1.0) {
            this.fail((Long)xorValue4, ("deltaY=" + deltaY + " ticks=" + climbableTicks));
         } }
   }

   @Override
   public void handleBukkitEvent(long var1, Event event2) {
   }

   public static void setFastClimbAControlState(boolean var0) {
      Vulcan_I = var0;
   }

   // Legacy entry retained for reflective and external callers.
   public static void method_dfbe085e9e49(boolean var0) {
      setFastClimbAControlState(var0);
   }

   public static boolean getFastClimbAControlState() {
      return Vulcan_I;
   }

   // Legacy entry retained for reflective and external callers.
   public static boolean method_248b371cf35e() {
      return getFastClimbAControlState();
   }

   public static boolean method_61ee74e897bd() {
      return true;
   }

   private static RuntimeException a(RuntimeException runtimeException) {
      return runtimeException;
   }
}
