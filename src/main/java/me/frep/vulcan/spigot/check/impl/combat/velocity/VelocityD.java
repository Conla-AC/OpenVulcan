package me.frep.vulcan.spigot.check.impl.combat.velocity;

import com.github.retrooper.packetevents.event.PacketEvent;
import com.github.retrooper.packetevents.wrapper.play.client.WrapperPlayClientInteractEntity;
import com.github.retrooper.packetevents.wrapper.play.client.WrapperPlayClientPlayerFlying;
import com.github.retrooper.packetevents.wrapper.play.client.WrapperPlayClientInteractEntity.InteractAction;
import me.frep.vulcan.spigot.util.nms.MathHelper;
import me.frep.vulcan.spigot.data.processor.VelocityProcessor;
import me.frep.vulcan.spigot.data.processor.PositionProcessor;
import me.frep.vulcan.spigot.data.processor.ActionProcessor;
import me.frep.vulcan.spigot.util.type.Pair;
import me.frep.vulcan.spigot.check.AbstractCheck;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.data.PlayerData;
import me.frep.vulcan.spigot.exempt.type.ExemptType;
import org.bukkit.Location;
import org.bukkit.event.Event;

@CheckInfo(name = "Velocity", type = 'D', complexType = "Horizontal", description = "Horizontal velocity modifications.", experimental = true)
public class VelocityD extends AbstractCheck {
   private static final float SPEED_IN_AIR = 0.02F;
   private static final float FRICTION = 0.6F;
   private boolean hadPosition;
   private boolean hadHadPosition;
   private int attacks;
   private static String Vulcan_L = null;
   private static final long b = 16989404569877L;

   public VelocityD(PlayerData playerData) {
      super(playerData);

      this.hadPosition = false;
      this.hadHadPosition = false;
      this.attacks = 0;
   }

   @Override
   public void handlePacket(PacketEvent packetEvent, long xorInput) {
      long xorValue = xorInput ^ 117490626550657L;
      long xorValue2 = xorInput ^ 8818350681450L;
      long xorValue3 = xorInput ^ 18843062298534L;
      long xorValue4 = xorInput ^ 40146742852912L;
      long xorValue5 = xorInput ^ 5100603201526L;
      long xorValue6 = xorInput ^ 108162801567410L;

      if (this.isMovementEvent(packetEvent, (Long)xorValue5)
         && (!this.isTeleporting())) {
         if (this.data.getPositionProcessor().isNearBorder()) {
            return;
         }

         WrapperPlayClientPlayerFlying flyingWrapper = this.data.getFlyingWrapper();

         VelocityProcessor velocityProcessor = this.data.getVelocityProcessor();

         int sinceVelocityTicks = velocityProcessor.getSinceVelocityTicks();

         boolean hasQueuedVelocity2 = this.data.getVelocityProcessor().hasQueuedVelocity();

         boolean var28 = this.isAnyExempt((Long)xorValue, new ExemptType[]{
               ExemptType.SLOW_FALLING,
               ExemptType.LEVITATION,
               ExemptType.COLLIDING_VERTICALLY,
               ExemptType.COLLIDING_HORIZONTALLY,
               ExemptType.ELYTRA,
               ExemptType.GLIDING,
               ExemptType.RIPTIDE,
               ExemptType.ENTITY_COLLISION,
               ExemptType.SWEET_BERRIES,
               ExemptType.LIQUID,
               ExemptType.CLIMBABLE,
               ExemptType.FALL_DAMAGE,
               ExemptType.ICE,
               ExemptType.SOUL_SAND,
               ExemptType.HONEY,
               ExemptType.CAKE,
               ExemptType.NETHERITE_ARMOR,
               ExemptType.FROZEN,
               ExemptType.CHUNK,
               ExemptType.TRAPDOOR,
               ExemptType.DOOR,
               ExemptType.ILLEGAL_BLOCK,
               ExemptType.VEHICLE,
               ExemptType.DOLPHINS_GRACE,
               ExemptType.MYTHIC_MOB,
               ExemptType.PLACED_WEB,
               ExemptType.VOID,
               ExemptType.CAULDRON,
               ExemptType.FENCE,
               ExemptType.WEB,
               ExemptType.WATERLOGGED,
               ExemptType.ENDER_PEARL,
               ExemptType.FISHING_ROD,
               ExemptType.RESPAWN,
               ExemptType.DRAGON_DAMAGE,
               ExemptType.TELEPORT,
               ExemptType.DEATH,
               ExemptType.WORLD_CHANGE,
               ExemptType.FLIGHT
         });
         if (sinceVelocityTicks <= 6 && !var28) {
            PositionProcessor positionProcessor = this.data.getPositionProcessor();

            if (positionProcessor.getSinceCollidingVerticallyTicks() >= 3
               && ((!(this.data.getVelocityProcessor().getVelocityX() < 0.01) || !(this.data.getVelocityProcessor().getVelocityY() < 0.01)) || !(this.data.getVelocityProcessor().getVelocityZ() < 0.01))) {
               float var29 = 0.91F;
               float var30 = 0.91F;
               boolean lastLastClientOnGround = this.data.getPositionProcessor().isLastLastClientOnGround();
               boolean lastClientOnGround = this.data.getPositionProcessor().isLastClientOnGround();
               if (lastClientOnGround) {
                  var29 = 0.54600006F;
               }
               if (lastLastClientOnGround) {
                  var30 = 0.54600006F;
               }
               double var33 = Double.MAX_VALUE;
               for (int var36 = 0; var36 < 9; var36++) {
                  for (int var37 = 0; var37 < 2; var37++) {
                     for (int var38 = 0; var38 < 2; var38++) {
                        for (int var39 = 0; var39 < 2; var39++) {
                           for (int var40 = 0; var40 < 2; var40++) {
                              boolean var41 = var37 == 0;
                              boolean var42 = var38 == 0;
                              boolean var43 = var39 == 0;
                              boolean var44 = var40 == 0;
                              java.lang.Long var10004Arg0 = null;
                              final java.lang.Integer var10004Arg1 = var36;
                              var10004Arg0 = xorValue6;

                              Pair pair = this.getKeyIndex(var10004Arg0, var10004Arg1);

                              float var46 = (Float)pair.getX();

                              float var47 = (Float)pair.getY();
                              if (var42) {
                                 var46 = (float)(var46 * 0.2);
                                 var47 = (float)(var47 * 0.2);
                              }

                              if (this.data.getActionProcessor().isSneaking()) {
                                 var46 *= 0.3F;
                                 var47 *= 0.3F;
                              }

                              float var140 = var46 * 0.98F;
                              float var141 = var47 * 0.98F;
                              double var173;
                              if (hasQueuedVelocity2) {
                                 var173 = velocityProcessor.getVelocityX();
                              } else {
                                 var173 = this.data.getPositionProcessor().getLastDeltaX();
                              }

                              double var48 = var173;
                              double var176;
                              if (hasQueuedVelocity2) {
                                 var176 = velocityProcessor.getVelocityY();
                              } else {
                                 var176 = this.data.getPositionProcessor().getLastDeltaY();
                              }

                              double var50 = var176;
                              double var179;
                              if (hasQueuedVelocity2) {
                                 var179 = velocityProcessor.getVelocityZ();
                              } else {
                                 var179 = this.data.getPositionProcessor().getLastDeltaZ();
                              }

                              double var52 = var179;

                              double attributeSpeed = this.getAttributeSpeed(this.data, (Long)xorValue2);
                              if (var41) {
                                 attributeSpeed += attributeSpeed * 0.3F;
                              }

                              float var56 = this.data.is1_13() ? 0.21600002F : 0.16277136F;

                              double var57 = this.data.is1_9() ? 0.003 : 0.005;
                              float var59 = var56 / (var29 * var29 * var29);
                              float var60;
                              if (lastClientOnGround) {
                                 var60 = (float)attributeSpeed * var59;
                              } else {
                                 var60 = (float)(var41 ? 0.025999999418854714 : 0.02F);
                              }

                              if (!this.data.is1_9() && this.attacks > 0 && var43) {
                                 var48 *= 0.6;
                                 var52 *= 0.6;
                              }

                              if (!hasQueuedVelocity2) {
                                 var50 -= 0.08;
                                 var48 *= var30;
                                 var50 *= 0.98F;
                                 var52 *= var30;
                              }

                              if (Math.abs(var48) < var57) {
                                 var48 = 0.0;
                              }

                              if (Math.abs(var50) < var57) {
                                 var50 = 0.0;
                              }

                              if (Math.abs(var52) < var57) {
                                 var52 = 0.0;
                              }

                              if (var44 && lastClientOnGround) {
                                 var50 = 0.42F;

                                 if (this.data.getActionProcessor().isHasJumpBoost()) {
                                    ActionProcessor actionProcessor = this.data.getActionProcessor();

                                    var50 += actionProcessor.getJumpBoostAmplifier() * 0.1F;
                                 }

                                 if (var41) {
                                    float var61 = this.data.getRotationProcessor().getYaw() * (float) (Math.PI / 180.0);
                                    final java.lang.Float var121Arg0 = var61;
                                    var48 -= MathHelper.sin(var121Arg0) * 0.2F;
                                    final java.lang.Float var122Arg0 = var61;
                                    var52 += MathHelper.cos(var122Arg0) * 0.2F;
                                 }
                              }

                              float var148 = var141 * var141 + var140 * var140;
                              double var62 = 0.0;
                              double var64 = 0.0;
                              if (var148 > 1.0E-4F) {
                                 float var149 = MathHelper.sqrt_float((Float)var148);
                                 if (var149 < 1.0F) {
                                    var149 = 1.0F;
                                 }

                                 var148 = var60 / var149;
                                 float var66 = var141 * var148;
                                 float var67 = var140 * var148;

                                 float yaw = this.data.getRotationProcessor().getYaw();

                                 float var69 = MathHelper.sin((Float)(yaw * (float) Math.PI / 180.0F));

                                 float var70 = MathHelper.cos((Float)(yaw * (float) Math.PI / 180.0F));
                                 double var71 = var66 * var70 - var67 * var69;
                                 double var73 = var67 * var70 + var66 * var69;
                                 var62 = var71;
                                 var64 = var73;
                              }

                              var48 += var62;
                              var52 += var64;

                              Location location = this.data.getPositionProcessor().getFrom().clone().add(var48, 0.0, var52);
                              location.setY(0.0);

                              Location location2 = this.data.getPositionProcessor().getTo().clone();
                              location2.setY(0.0);
                              double var152 = location2.distanceSquared(location);
                              if (var152 < var33) {
                                 var33 = var152;
                              }
                           }
                        }
                     }
                  }
               }
               if (!(var33 > 10.0)) {
                  double var139 = 5.0E-6 + (this.hadPosition && this.hadHadPosition ? 0.0 : 0.001);

                  if (this.data.is1_9()) {
                     var139 += 0.001;
                  }

                  if (!(var33 > var139)) {
                     this.decayBuffer();
                  } else { if (this.increaseBuffer() > this.MAX_BUFFER) {
                        this.fail((Long)xorValue4, ("offset=" + var33 + " threshold=" + var139 + " tick=" + sinceVelocityTicks));
                     } }
               }
            }
         }

         this.hadHadPosition = this.hadPosition;
         this.hadPosition = flyingWrapper.hasPositionChanged();
         this.attacks = 0;
         return;
      }

      if (this.isInteractEntityEvent((Long)xorValue3, packetEvent)
         && (this.data.getUseEntityWrapper().getAction() == InteractAction.ATTACK)) {
         this.attacks++;
      }
   }

   @Override
   public void handleBukkitEvent(long var1, Event event2) {
   }

   private Pair getKeyIndex(long var1, int var3) {
      float var12 = 0.0F;

      float var13 = 0.0F;
      switch (var3) {
         case 0:
         var12 = 1.0F;
         break;
         case 1:
         var12 = 1.0F;
         var13 = -1.0F;
         break;
         case 2:
         var13 = -1.0F;
         break;
         case 3:
         var12 = -1.0F;
         var13 = -1.0F;
         break;
         case 4:
         var12 = -1.0F;
         break;
         case 5:
         var12 = -1.0F;
         var13 = 1.0F;
         break;
         case 6:
         var13 = 1.0F;
         break;
         case 7:
         var12 = 1.0F;
         var13 = 1.0F;
         break;
         case 8:
         var12 = 0.0F;
         var13 = 0.0F;
      }

      return new Pair(var12, var13);
   }

   public float getAttributeSpeed(PlayerData playerData, long var2) {
      ActionProcessor actionProcessor = playerData.getActionProcessor();

      double genericMovementSpeed = actionProcessor.getGenericMovementSpeed();

      actionProcessor = playerData.getActionProcessor();

      genericMovementSpeed += actionProcessor.getSpeedAmplifier() * 0.2 * genericMovementSpeed;
      return (float)genericMovementSpeed;
   }

   public static void setVelocityDControlState(String var0) {
      Vulcan_L = var0;
   }

   // Legacy entry retained for reflective and external callers.
   public static void method_455d7f435366(String var0) {
      setVelocityDControlState(var0);
   }

   public static String getVelocityDControlState() {
      return Vulcan_L;
   }

   // Legacy entry retained for reflective and external callers.
   public static String method_22c03f866f69() {
      return getVelocityDControlState();
   }

   private static RuntimeException a(RuntimeException runtimeException) {
      return runtimeException;
   }
}
