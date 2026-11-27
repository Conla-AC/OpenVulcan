package me.frep.vulcan.spigot.check.impl.player.scaffold;

import com.github.retrooper.packetevents.event.PacketEvent;
import me.frep.vulcan.spigot.data.processor.PositionProcessor;
import me.frep.vulcan.spigot.util.BlockUtil;
import me.frep.vulcan.spigot.check.AbstractCheck;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.data.PlayerData;
import me.frep.vulcan.spigot.data.processor.RotationProcessor;
import me.frep.vulcan.spigot.util.MathUtil;
import org.bukkit.block.BlockFace;
import org.bukkit.event.Event;
import org.bukkit.event.block.BlockPlaceEvent;

@CheckInfo(name = "Scaffold", type = 'M', complexType = "Expand", description = "Invalid block face.")
public class ScaffoldM extends AbstractCheck {
   private static final long b = 59957416723519L;

   public ScaffoldM(PlayerData playerData) {
      super(playerData);
   }

   @Override
   public void handlePacket(PacketEvent packetEvent, long var2) {
   }

   @Override
   public void handleBukkitEvent(long xorInput, Event event2) {
      long xorValue = xorInput ^ 113256502039494L;
      long xorValue2 = xorInput ^ 36006186289855L;
      if (!(event2 instanceof BlockPlaceEvent)) { return; }

      BlockPlaceEvent blockPlaceEvent = (BlockPlaceEvent)event2;
      if (blockPlaceEvent.isCancelled() || BlockUtil.isScaffolding(blockPlaceEvent.getBlock().getType())) {
         return;
      }

      double var10000 = blockPlaceEvent.getBlockPlaced().getY();

      PositionProcessor positionProcessor = this.data.getPositionProcessor();

      boolean var17 = var10000 < positionProcessor.getY();

      double var18 = Math.abs(this.data.getPositionProcessor().getX() - blockPlaceEvent.getBlockPlaced().getX());

      double var20 = Math.abs(this.data.getPositionProcessor().getZ() - blockPlaceEvent.getBlockPlaced().getZ());

      final java.lang.Double var10003Arg1 = var20;
      java.lang.Double var10003Arg0 = var18;

      double var22 = MathUtil.hypot(var10003Arg0, var10003Arg1);
      BlockFace blockFace = blockPlaceEvent.getBlockAgainst().getFace(blockPlaceEvent.getBlock());

      RotationProcessor rotationProcessor = this.data.getRotationProcessor();

      final java.lang.Float yaw = rotationProcessor.getYaw();
      java.lang.Long var10004Arg0 = xorValue;

      BlockFace blockFace2 = this.getCardinalDirection(var10004Arg0, yaw);

      if ((((!(var17) || !(var22 > 1.0)) || !(var22 < 6.0)) || blockFace != blockFace2)) {
         this.decayBuffer();
      } else { if (this.increaseBuffer() > this.MAX_BUFFER) {
            this.fail((Long)xorValue2, ("[1] face=" + blockFace + " direction=" + blockFace2 + " distance=" + var22));
         } }
   }

   private BlockFace getCardinalDirection(long var1, float var3) {
      long var9 = var1;

      var9 = b ^ var9;
      long xorValue3 = var9 ^ 101283298551445L;

      float var14 = (var3 - 90.0F) % 360.0F;
      if (var14 < 0.0F) {
         var14 = (float)(var14 + 360.0);
      }

      final java.lang.Float var10004Arg1_ = var14;
      java.lang.Long var10004Arg0_ = xorValue3;

      return this.getDirection(var10004Arg0_, var10004Arg1_);
   }

   private BlockFace getDirection(long var1, float var3) { if (0.0F <= var3 && var3 < 45.0F) {
         return BlockFace.WEST;
      }
      if (45.0F <= var3 && var3 < 135.0F) {
         return BlockFace.NORTH;
      }
      if (135.0F <= var3 && var3 < 225.0F) {
         return BlockFace.EAST;
      }
      if (225.0F <= var3 && var3 < 315.0F) {
         return BlockFace.SOUTH;
      }

      return 315.0F <= var3 && var3 < 360.0 ? BlockFace.WEST : BlockFace.SELF;
   }

   private static RuntimeException a(RuntimeException runtimeException) {
      return runtimeException;
   }
}
