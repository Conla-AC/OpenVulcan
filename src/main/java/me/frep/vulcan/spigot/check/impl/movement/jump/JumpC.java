package me.frep.vulcan.spigot.check.impl.movement.jump;

import com.github.retrooper.packetevents.event.PacketEvent;
import me.frep.vulcan.spigot.util.value.Values;
import me.frep.vulcan.spigot.data.processor.PositionProcessor;
import me.frep.vulcan.spigot.data.processor.ActionProcessor;
import me.frep.vulcan.spigot.check.AbstractCheck;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.config.Config;
import me.frep.vulcan.spigot.data.PlayerData;
import me.frep.vulcan.spigot.exempt.type.ExemptType;
import me.frep.vulcan.spigot.util.MathUtil;
import org.bukkit.event.Event;

@CheckInfo(name = "Jump", type = 'C', complexType = "Motion", description = "Invalid jump motion.")
public class JumpC extends AbstractCheck {
   private static boolean Vulcan_S = false;

   public JumpC(PlayerData playerData) {
      super(playerData);
   }

   @Override
   public void handlePacket(PacketEvent packetEvent, long xorInput) {
      long xorValue = xorInput ^ 117490626550657L;
      long xorValue2 = xorInput ^ 41786690056951L;
      long xorValue3 = xorInput ^ 75826602220648L;
      long xorValue4 = xorInput ^ 40146742852912L;

      if (!(this.isPositionEvent((Long)xorValue3, packetEvent)) || this.isTeleporting()
         || this.data.getActionProcessor().isCrawling() || this.data.getPositionProcessor().getSinceNearBedTicks() < 30) { return; }

      int clientAirTicks = this.data.getPositionProcessor().getClientAirTicks();

      double deltaY = this.data.getPositionProcessor().getDeltaY();
      if (clientAirTicks == 6 && deltaY < 0.033 || clientAirTicks == 7 && deltaY < 0.033
         || !(clientAirTicks < 9) || !(clientAirTicks > 0)) {
         return;
      }

      double deltaXZ = this.data.getPositionProcessor().getDeltaXZ();

      boolean nearGround = this.data.getPositionProcessor().isNearGround((Long)xorValue2);
      if (Config.GHOST_WATER_FIX && deltaXZ < 0.15 && nearGround) {
         for (double var27 : ((java.lang.Iterable<java.lang.Double>) (java.lang.Iterable<?>) Values.WATER_VALUES)) {
            if (Math.abs(deltaY) > 0.0 && Math.abs(deltaY - var27) < 0.01) {
               return;
            }
         }
      }

      double var108 = (Double)Values.JUMP_MOTION.get(clientAirTicks);

      ActionProcessor actionProcessor = this.data.getActionProcessor();

      double var95 = var108 + actionProcessor.getJumpBoostAmplifier() * 0.1F;
      double var28 = Math.abs(deltaY - var95);
      if (System.currentTimeMillis() - this.data.getJoinTime() < 30000L) {
         double var111 = this.data.getPositionProcessor().getX();

         PositionProcessor positionProcessor2 = this.data.getPositionProcessor();

         double var112 = var111 - positionProcessor2.getFirstJoinX();

         double var146 = this.data.getPositionProcessor().getY();

         PositionProcessor positionProcessor3 = this.data.getPositionProcessor();

         double var147 = var146 - positionProcessor3.getFirstJoinY();

         double var151 = this.data.getPositionProcessor().getZ();

         PositionProcessor positionProcessor4 = this.data.getPositionProcessor();

         java.lang.Double var10004Arg0 = null;
         java.lang.Double var10004Arg1 = null;
         final java.lang.Double var10004Arg2 = var151 - positionProcessor4.getFirstJoinZ();
         var10004Arg1 = var147;
         var10004Arg0 = var112;

         if (MathUtil.magnitude(var10004Arg0, var10004Arg1, var10004Arg2) < 4.0) {
            return;
         }
      }

      boolean var96 = this.data.getVelocityProcessor().getSinceExplosionTicks() < 80;

      boolean var31 = this.data.getActionProcessor().getSinceDamageTicks() < 20;

      boolean var137 = (this.isAnyExempt((Long)xorValue, new ExemptType[]{
            ExemptType.VELOCITY,
            ExemptType.COLLIDING_VERTICALLY,
            ExemptType.HOPPER,
            ExemptType.SLIME,
            ExemptType.SCAFFOLDING,
            ExemptType.BOAT,
            ExemptType.TRAPDOOR,
            ExemptType.STAIRS,
            ExemptType.SHULKER,
            ExemptType.FLIGHT,
            ExemptType.CREATIVE,
            ExemptType.SLAB,
            ExemptType.ILLEGAL_BLOCK,
            ExemptType.JUMP_BOOST_RAN_OUT,
            ExemptType.FENCE,
            ExemptType.JUMP_BOOST,
            ExemptType.HONEY,
            ExemptType.FISHING_ROD,
            ExemptType.WEB,
            ExemptType.FULLY_STUCK,
            ExemptType.SHULKER_BOX,
            ExemptType.VEHICLE,
            ExemptType.BED,
            ExemptType.SEA_PICKLE,
            ExemptType.CHAIN,
            ExemptType.SLEEPING,
            ExemptType.CANCELLED_BREAK,
            ExemptType.ANVIL,
            ExemptType.PISTON,
            ExemptType.TURTLE_EGG,
            ExemptType.DOOR,
            ExemptType.DEATH,
            ExemptType.PARTIALLY_STUCK,
            ExemptType.WALL,
            ExemptType.PLACED_WEB,
            ExemptType.BUBBLE_COLUMN,
            ExemptType.FROZEN,
            ExemptType.KELP,
            ExemptType.BLOCK_BREAK,
            ExemptType.SWEET_BERRIES,
            ExemptType.EMPTIED_BUCKET,
            ExemptType.SERVER_POSITION_FAST,
            ExemptType.FARMLAND,
            ExemptType.LENIENT_SCAFFOLDING,
            ExemptType.ATTACK_DAMAGE,
            ExemptType.SEAGRASS,
            ExemptType.DRIPSTONE,
            ExemptType.WATERLOGGED,
            ExemptType.CHEST,
            ExemptType.SOUL_SAND,
            ExemptType.GLITCHED_BLOCKS_ABOVE,
            ExemptType.POWDER_SNOW,
            ExemptType.SIGN,
            ExemptType.SEA_PICKLE
      })) || ((this.data.getPositionProcessor().isExemptJoined()) || ((this.data.getPositionProcessor().isExemptTeleport()) || ((this.data.getPositionProcessor().isExemptLiquid()) || ((this.data.getPositionProcessor().isExemptClimbable()) || ((this.data.getPositionProcessor().isExemptGliding()) || ((this.data.getPositionProcessor().isExemptRiptide()) || ((this.data.getPositionProcessor().isExemptElytra()) || ((this.data.getPositionProcessor().isExemptEnderPearl()) || ((this.data.getPositionProcessor().isExemptLevitation()) || ((this.data.getPositionProcessor().method_876b3faeaf1e())))))))))));

      boolean var32 = var137;

      boolean var140 = ((!this.data.getActionProcessor().isBridging()) && this.isAnyExempt((Long)xorValue, new ExemptType[]{ExemptType.BLOCK_PLACE}));

      boolean var33 = var140;
      boolean var34 = deltaY == 0.0 && var28 > 1.0E-10;
      if (((((!(var34) || var32) || var96) || var31) || var33)) {
         this.decayBuffer();
      } else { if (this.increaseBuffer() > this.MAX_BUFFER || var28 > 0.5 && var28 < 10.0) {
            this.fail((Long)xorValue4, ("deltaY=" + deltaY + " ticks=" + clientAirTicks + " difference=" + var28));
         } }
   }

   @Override
   public void handleBukkitEvent(long var1, Event event2) {
   }

   public static void setJumpCControlState(boolean var0) {
      Vulcan_S = var0;
   }

   // Legacy entry retained for reflective and external callers.
   public static void method_18e2c02f4968(boolean var0) {
      setJumpCControlState(var0);
   }

   public static boolean getJumpCControlState() {
      return Vulcan_S;
   }

   // Legacy entry retained for reflective and external callers.
   public static boolean method_0b146588be0c() {
      return getJumpCControlState();
   }

   public static boolean method_445d4cfff84b() {
      return true;
   }

   private static RuntimeException a(RuntimeException runtimeException) {
      return runtimeException;
   }
}
