package me.frep.vulcan.spigot.check.impl.movement.wallclimb;

import com.github.retrooper.packetevents.event.PacketEvent;
import me.frep.vulcan.spigot.util.ServerUtil;
import me.frep.vulcan.spigot.data.processor.PositionProcessor;
import me.frep.vulcan.spigot.util.BlockUtil;
import me.frep.vulcan.spigot.check.AbstractCheck;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.data.PlayerData;
import me.frep.vulcan.spigot.exempt.type.ExemptType;
import org.bukkit.Material;
import org.bukkit.event.Event;

@CheckInfo(name = "Wall Climb", type = 'A', complexType = "Spider", description = "Climbing up a wall.")
public class WallClimbA extends AbstractCheck {
   private int ticks;
   private static boolean Vulcan_o = false;

   public WallClimbA(PlayerData playerData) {
      super(playerData);
   }

   @Override
   public void handlePacket(PacketEvent packetEvent, long xorInput) {
      long xorValue = xorInput ^ 117490626550657L;
      long xorValue2 = xorInput ^ 75826602220648L;
      long xorValue3 = xorInput ^ 40146742852912L;

      if (!(this.isPositionEvent((Long)xorValue2, packetEvent))) { return; }

      double var18 = Math.abs(this.data.getPositionProcessor().getX() % 1.0);

      double var20 = Math.abs(this.data.getPositionProcessor().getZ() % 1.0);

      double deltaY = this.data.getPositionProcessor().getDeltaY();

      if (this.data.getActionProcessor().method_a266db105403() != 0.08
         || this.data.getActionProcessor().method_3791941251f1() < 30 || Math.abs(deltaY - 0.20000005F) < 0.001
         || this.data.getActionProcessor().getDistanceFromLastBreak() < 1.25
         && this.data.getActionProcessor().getDistanceFromLastBreak() > 0.0) {
         return;
      }

      boolean collidingVertically = this.data.getPositionProcessor().isCollidingVertically();

      if ((var18 > 0.67 && var18 < 0.73 || var20 > 0.67 && var20 < 0.73 || var18 > 0.27 && var18 < 0.33 || var20 > 0.27 && var20 < 0.33)) {
         this.ticks++;
      } else {
         this.ticks = 0;
      }

      Material material;
      if (ServerUtil.isHigherThan1_13()) {
         material = this.data.getPositionProcessor().getBlockBelowModern();
      } else {
         material = this.data.getPositionProcessor().getBlockBelow();
      }

      if (material != null && !BlockUtil.isAir(material)) {
         this.ticks = 0;
      }

      if ((this.data.getPositionProcessor().getBlocksAbove() == null || this.data.getPositionProcessor().getBlocksBelow() == null)) { return; }

      int var29 = 0;
      int var30 = 0;

      PositionProcessor positionProcessor5 = this.data.getPositionProcessor();

      for (Material material2 : ((java.lang.Iterable<Material>) (java.lang.Iterable<?>) positionProcessor5.getBlocksAbove())) {
         if (BlockUtil.isAir(material2)) {
            var29++;
         }
      }

      PositionProcessor positionProcessor6 = this.data.getPositionProcessor();

      for (Material material3 : ((java.lang.Iterable<Material>) (java.lang.Iterable<?>) positionProcessor6.getBlocksBelow())) {
         if (BlockUtil.isAir(material3)) {
            var30++;
         }
      }

      boolean var68 = this.ticks > 5 && deltaY > 0.1 && var29 == var30;

      boolean var70 = this.isAnyExempt((Long)xorValue, new ExemptType[]{
            ExemptType.CLIMBABLE,
            ExemptType.SCAFFOLDING,
            ExemptType.JUMP_BOOST,
            ExemptType.ELYTRA,
            ExemptType.SNOW,
            ExemptType.BLOCK_PLACE,
            ExemptType.FLIGHT,
            ExemptType.CREATIVE,
            ExemptType.GLIDING,
            ExemptType.LEVITATION,
            ExemptType.DEAD,
            ExemptType.HAPPY_GHAST,
            ExemptType.VELOCITY,
            ExemptType.RIPTIDE,
            ExemptType.CANCELLED_PLACE,
            ExemptType.NEAR_GROUND,
            ExemptType.POWDER_SNOW,
            ExemptType.BOAT,
            ExemptType.SLIME,
            ExemptType.LIQUID,
            ExemptType.END_ROD,
            ExemptType.SHULKER,
            ExemptType.SHULKER_BOX,
            ExemptType.FISHING_ROD,
            ExemptType.FENCE,
            ExemptType.WALL,
            ExemptType.PACKET_EXPLOSION,
            ExemptType.KELP,
            ExemptType.CARPET,
            ExemptType.BUBBLE_COLUMN,
            ExemptType.WATERLOGGED,
            ExemptType.EMPTIED_BUCKET,
            ExemptType.TRAPDOOR
      });
      if (((!(var68) || var70) || !(collidingVertically))) {
         this.decayBuffer();
      } else { if (this.increaseBuffer() > this.MAX_BUFFER) {
            this.fail((Long)xorValue3, ("deltaY=" + deltaY + " ticks=" + this.ticks));
         } }
   }

   @Override
   public void handleBukkitEvent(long var1, Event event2) {
   }

   public static void setWallClimbAControlState(boolean var0) {
      Vulcan_o = var0;
   }

   // Legacy entry retained for reflective and external callers.
   public static void method_f8852af031a0(boolean var0) {
      setWallClimbAControlState(var0);
   }

   public static boolean getWallClimbAControlState() {
      return Vulcan_o;
   }

   // Legacy entry retained for reflective and external callers.
   public static boolean method_b1abe2185143() {
      return getWallClimbAControlState();
   }

   public static boolean method_929552b41ebf() {
      return true;
   }

   private static RuntimeException a(RuntimeException runtimeException) {
      return runtimeException;
   }
}
