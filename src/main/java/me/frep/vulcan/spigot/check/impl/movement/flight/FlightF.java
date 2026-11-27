package me.frep.vulcan.spigot.check.impl.movement.flight;

import com.github.retrooper.packetevents.event.PacketEvent;
import com.github.retrooper.packetevents.protocol.player.ClientVersion;
import me.frep.vulcan.spigot.MovementFrame;
import me.frep.vulcan.spigot.data.processor.VelocityProcessor;
import me.frep.vulcan.spigot.data.processor.PositionProcessor;
import me.frep.vulcan.spigot.data.processor.ActionProcessor;
import me.frep.vulcan.spigot.check.AbstractCheck;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.data.PlayerData;
import me.frep.vulcan.spigot.exempt.type.ExemptType;
import org.bukkit.event.Event;

@CheckInfo(name = "Flight", type = 'F', experimental = true, complexType = "Prediction", description = "Invalid Y-Axis movement.")
public class FlightF extends AbstractCheck {
   private static String[] Vulcan_Q = null;
   private static final long b = 24333047167898L;

   public FlightF(PlayerData playerData) {
      super(playerData);
   }

   @Override
   public void handlePacket(PacketEvent packetEvent, long xorInput) {
      long xorValue = xorInput ^ 117490626550657L;
      long xorValue2 = xorInput ^ 19935562922155L;
      long xorValue3 = xorInput ^ 75826602220648L;
      long xorValue4 = xorInput ^ 56811410319268L;
      long xorValue5 = xorInput ^ 40146742852912L;

      if ((!(this.isPositionEvent((Long)xorValue3, packetEvent)) || this.isTeleporting()) || this.fuckedPosition()
         || this.data.getActionProcessor().getJumpBoostAmplifier() > 50
         || this.data.getActionProcessor().method_63922237cd48() > 50
         || this.data.getActionProcessor().isPacketGliding()) { return; }

      PositionProcessor positionProcessor = this.data.getPositionProcessor();

      java.lang.Integer var10004Slot1 = 0;
      java.lang.Long var10004Slot0 = xorValue4;

      MovementFrame movementFrame = positionProcessor.method_df25d5897df2(var10004Slot0, var10004Slot1);

      PositionProcessor positionProcessor2 = this.data.getPositionProcessor();

      java.lang.Integer var10004Slot1_ = 1;
      java.lang.Long var10004Slot0_ = xorValue4;

      MovementFrame movementFrame2 = positionProcessor2.method_df25d5897df2(var10004Slot0_, var10004Slot1_);

      boolean onGround = movementFrame.isOnGround();

      boolean onGround2 = movementFrame2.isOnGround();

      boolean hasQueuedVelocity2 = this.data.getVelocityProcessor().hasQueuedVelocity();

      boolean hasQueuedExplosion2 = this.data.getVelocityProcessor().hasQueuedExplosion();

      int clientAirTicks = this.data.getPositionProcessor().getClientAirTicks();

      double deltaY = movementFrame.getDeltaY();

      double deltaY2 = movementFrame2.getDeltaY();

      double var33 = this.method_208bf7e703ed((Long)xorValue2);
      double var35 = Math.abs(deltaY - var33);
      double var37 = 1.0E-8;

      if (this.data.getActionProcessor().method_3791941251f1() < 20) {
         return;
      }

      if (this.data.getActionProcessor().getSinceTeleportTicks() == 1) {
         var37 += 0.01;
      }

      if (clientAirTicks == 7) {
         var37 += 0.03;
      }

      if (Math.abs(deltaY - 0.40444491418477924) <= 0.025
         && this.data.getActionProcessor().getSinceBlockPlaceTicks() < 20) {
         var37 += 0.75;
      }

      if (this.data.getPositionProcessor().getSinceGlidingTicks() < 10) {
         var37 += 0.6;
      }

      if (this.data.getActionProcessor().getTicksSincePacketGliding() < 30) {
         var37 += 0.1;
      }

      if (this.data.getClientVersion().isOlderThanOrEquals(ClientVersion.V_1_8)) {
         if (!(this.data.getPositionProcessor().method_87a8fe88cd22())) {
            var37 += 0.03;
         } else { if (!(this.data.getPositionProcessor().method_34897bac17f4())) {
               var37 += 0.03;
            } }

         if (this.data.getActionProcessor().getSinceBlockPlaceTicks() < 20
            && this.data.getRotationProcessor().getPitch() < 45.0F) {
            var37 += 0.02;
         }

         if (clientAirTicks == 6 && this.data.getPositionProcessor().getDeltaXZ() < 0.1) {
            var37 += 0.1;
         }

         if (clientAirTicks == 7 && this.data.getPositionProcessor().getDeltaXZ() < 0.1) {
            var37 += 0.2;
         }

         if (clientAirTicks == 7) {
            ActionProcessor actionProcessor = this.data.getActionProcessor();

            if (Math.abs(deltaY - (0.0 - actionProcessor.method_a266db105403()) * 0.98F) < 5.0E-4) {
               var37 += 0.2;
            }
         }
      }

      boolean var39 = !movementFrame.isTeleport() && !onGround && !onGround2 && var35 > var37 && !hasQueuedVelocity2 && !hasQueuedExplosion2;

      boolean var157 = (this.isAnyExempt((Long)xorValue, new ExemptType[]{
            ExemptType.FLIGHT,
            ExemptType.LIQUID,
            ExemptType.WALL,
            ExemptType.CONDUIT,
            ExemptType.FARMLAND,
            ExemptType.SLOW_FALLING,
            ExemptType.LEVITATION,
            ExemptType.RIPTIDE,
            ExemptType.WEB,
            ExemptType.WATERLOGGED,
            ExemptType.SHULKER_BOX,
            ExemptType.SPECTATOR,
            ExemptType.SLEEPING,
            ExemptType.FISHING_ROD,
            ExemptType.SLIME,
            ExemptType.AROUND_SLIME,
            ExemptType.CHUNK,
            ExemptType.PLACED_SLIME,
            ExemptType.POWDER_SNOW,
            ExemptType.SEAGRASS,
            ExemptType.SCAFFOLDING,
            ExemptType.CLIMBABLE,
            ExemptType.SWIMMING,
            ExemptType.SHULKER,
            ExemptType.SIGN,
            ExemptType.JOINED_CHUNK_LOAD,
            ExemptType.EMPTIED_BUCKET,
            ExemptType.SWEET_BERRIES,
            ExemptType.BOAT,
            ExemptType.HONEY,
            ExemptType.SEA_PICKLE,
            ExemptType.ENDER_PEARL,
            ExemptType.TELEPORT,
            ExemptType.BUBBLE_COLUMN,
            ExemptType.VEHICLE,
            ExemptType.CHEST,
            ExemptType.PLACED_WEB,
            ExemptType.KELP,
            ExemptType.GLIDING,
            ExemptType.GLITCHED_BLOCKS_ABOVE
      })) || ((this.data.getPositionProcessor().method_7ddaa33b0cae()) || (!(this.data.getPositionProcessor().getSinceNearPistonTicks() >= 20) || (!(this.data.getPositionProcessor().getSinceCollidingVerticallyTicks() >= 20) || ((this.data.getPositionProcessor().method_b55f66e7abdc())))));

      boolean var40 = var157;
      if (var39 && !var40) {
         if (!(this.increaseBuffer() > this.MAX_BUFFER)
            && (!(var35 > 1.0) || this.data.getPositionProcessor().getSinceCollidingHorizontallyTicks() <= 20)) {
            return;
         }

         StringBuilder stringBuilder = new StringBuilder()
         .append("dY=")
         .append(deltaY)
         .append(" ldY=")
         .append(deltaY2)
         .append(" pre=")
         .append(var33)
         .append(" diff=")
         .append(var35)
         .append(" tol=")
         .append(var37)
         .append(" tick=")
         .append(clientAirTicks)
         .append(" tp=");

         ActionProcessor actionProcessor2 = this.data.getActionProcessor();

         stringBuilder = stringBuilder.append(actionProcessor2.getSinceTeleportTicks()).append(" t=");

         ActionProcessor actionProcessor3 = this.data.getActionProcessor();

         stringBuilder = stringBuilder.append(actionProcessor3.getTicksSincePacketGliding()).append(" v=");

         VelocityProcessor velocityProcessor = this.data.getVelocityProcessor();

         this.fail((Long)xorValue5, stringBuilder.append(velocityProcessor.getSinceVelocityTicks()).toString());
      } else {
         this.decayBuffer();
      }
   }

   @Override
   public void handleBukkitEvent(long var1, Event event2) {
   }

   private double method_208bf7e703ed(long var1) {
      long var7 = var1;
      var7 = b ^ var7;
      long xorValue6 = var7 ^ 61209884419221L;
      double var10000 ;

      PositionProcessor positionProcessor = this.data.getPositionProcessor();

      final java.lang.Integer var10005Arg1 = 1;
      java.lang.Long var10005Arg0 = xorValue6;

      MovementFrame movementFrame3 = positionProcessor.method_df25d5897df2(var10005Arg0, var10005Arg1);

      if (!movementFrame3.isTeleport()) {
         var10000 = movementFrame3.getDeltaY();

         ActionProcessor actionProcessor = this.data.getActionProcessor();

         double var13 = (var10000 - actionProcessor.method_a266db105403()) * 0.98F;
         var10000 = Math.abs(var13);

         if (var10000 < (this.data.isClientOlderThan1_9() ? 0.005 : 0.003)) {
            var13 = 0.0;
         }

         return var13;
      }

      return 0.0;
   }

   public static void setFlightFControlState(String[] stringArray) {
      Vulcan_Q = stringArray;
   }

   // Legacy entry retained for reflective and external callers.
   public static void method_35ddd558d193(String[] stringArray) {
      setFlightFControlState(stringArray);
   }

   public static String[] getFlightFControlState() {
      return Vulcan_Q;
   }

   // Legacy entry retained for reflective and external callers.
   public static String[] method_8218b610a367() {
      return getFlightFControlState();
   }

   private static RuntimeException a(RuntimeException runtimeException) {
      return runtimeException;
   }
}
