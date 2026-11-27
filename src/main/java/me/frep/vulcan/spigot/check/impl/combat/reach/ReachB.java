package me.frep.vulcan.spigot.check.impl.combat.reach;

import com.github.retrooper.packetevents.event.PacketEvent;
import com.github.retrooper.packetevents.wrapper.play.client.WrapperPlayClientInteractEntity;
import com.github.retrooper.packetevents.wrapper.play.client.WrapperPlayClientInteractEntity.InteractAction;
import me.frep.vulcan.spigot.util.PlayerUtil;
import me.frep.vulcan.spigot.data.processor.ActionProcessor;
import me.frep.vulcan.spigot.data.processor.ConnectionProcessor;
import me.frep.vulcan.spigot.exempt.ExemptProcessor;
import me.frep.vulcan.spigot.Vulcan;
import me.frep.vulcan.spigot.check.AbstractCheck;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.config.Config;
import me.frep.vulcan.spigot.data.PlayerData;
import me.frep.vulcan.spigot.data.processor.CombatProcessor;
import me.frep.vulcan.spigot.exempt.type.ExemptType;
import org.bukkit.entity.Player;
import org.bukkit.event.Event;
import org.bukkit.util.Vector;

@CheckInfo(name = "Reach", type = 'B', complexType = "Simple", description = "Hit from too far away.")
public class ReachB extends AbstractCheck {
   private boolean attacking = false;
   private Player target;
   private static int[] Vulcan_d;
   private static final String b;

   public ReachB(PlayerData playerData) {
      super(playerData);
   }

   @Override
   public void handlePacket(PacketEvent packetEvent, long xorInput) {
      double var129;

      long xorValue = xorInput ^ 117490626550657L;
      long xorValue2 = xorInput ^ 33346327784302L;
      long xorValue3 = xorInput ^ 18843062298534L;
      long xorValue4 = xorInput ^ 40146742852912L;
      long xorValue5 = xorInput ^ 5100603201526L;
      int[] intArray = getReachBControlState();
      final java.lang.Long var50Arg0 = xorValue3;

      byte var10000 = (byte)(this.isInteractEntityEvent(var50Arg0, packetEvent) ? 1 : 0);
      if (intArray != null) {
         if (var10000 != 0) {
            WrapperPlayClientInteractEntity useEntityWrapper = this.data.getUseEntityWrapper();

            if (useEntityWrapper.getAction() != InteractAction.ATTACK
               || !(this.data.getCombatProcessor().getTarget() instanceof Player)) {
               this.target = null;
               this.attacking = false;
               return;
            }

            this.attacking = true;

            CombatProcessor combatProcessor2 = this.data.getCombatProcessor();

            this.target = (Player)combatProcessor2.getTarget();

            return;
         }

         final java.lang.Long var56Arg1 = xorValue5;
         var10000 = (byte)(this.isMovementEvent(packetEvent, var56Arg1) ? 1 : 0);
      }

      if (intArray != null) {
         if ((var10000 == 0)) {
            return;
         }

         var10000 = (byte)(this.attacking ? 1 : 0);
      }

      if ((var10000 == 0)) {
         return;
      }

      if (this.target != null) {
         PlayerData playerData2 = Vulcan.INSTANCE.getPlayerDataManager().getPlayerData((org.bukkit.entity.Player)(this.target));
         PlayerData playerData3 = playerData2;
         if (intArray != null) {
            if (playerData2 == null) {
               return;
            }

            playerData3 = playerData2;
         }

         if (intArray != null) {
            if (playerData3.getPlayer() == null) {
               return;
            }

            playerData3 = this.data;
         }

         double var23 = playerData3.getPositionProcessor().getX();

         double var25 = this.data.getPositionProcessor().getY();

         double var27 = this.data.getPositionProcessor().getZ();
         Vector vector = new Vector(var23, 0.0, var27);

         double var30 = playerData2.getPositionProcessor().getX();

         double var32 = playerData2.getPositionProcessor().getY();

         double var34 = playerData2.getPositionProcessor().getZ();
         Vector vector2 = new Vector(var30, 0.0, var34);
         double var37 = Math.abs(var25 - var32);

         double deltaXZ = this.data.getPositionProcessor().getDeltaXZ();
         double var41 = vector.distance(vector2) - 0.565;

         int clientGroundTicks = this.data.getPositionProcessor().getClientGroundTicks();

         double var44 = this.data.getActionProcessor().method_4f3d52a76248() + (Config.REACH_A_MAX_REACH - 3.0);
         var44 += 0.05;
         var44 += var37 * 0.9;
         double var100 = var44 + deltaXZ * 0.66;

         int var124 = (this.data.getActionProcessor().isSprinting() ? 1 : 0);
         if (intArray != null) {
            if (var124 != 0) {
               var100 += 0.32;
            }

            var124 = clientGroundTicks;
         }

         if (intArray != null) {
            if (var124 < 3) {
               var100 += 0.35;
            }

            var124 = (this.data.getActionProcessor().isHasSpeed() ? 1 : 0);
         }

         if (var124 != 0) {
            ActionProcessor actionProcessor3 = this.data.getActionProcessor();

            var100 += actionProcessor3.getSpeedAmplifier() * 0.125;
         }

         Player player = this.data.getPlayer();
         if (intArray != null) {
            if (player != null) {
               player = playerData2.getPlayer();

               if (player != null) {
                  player = this.data.getPlayer();
                  var129 = PlayerUtil.getYawDiff(player, playerData2.getPlayer());
               } else {
                  var129 = 101.0;
               }
            } else {
               var129 = 101.0;
            }
         } else {
            var129 = PlayerUtil.getYawDiff(player, playerData2.getPlayer());
         }

         double var46 = var129;
         double var141;
         int var130 = (var141 = var46 - 100.0) == 0.0 ? 0 : (var141 < 0.0 ? -1 : 1);
         if (intArray != null) {
            if (var130 > 0) {
               var100 += 1.25;
            }

            final java.lang.Long var88Arg0 = xorValue;
            final me.frep.vulcan.spigot.exempt.type.ExemptType[] exemptTypeArray = new ExemptType[]{
               ExemptType.TELEPORT, ExemptType.JOINED, ExemptType.PLUGIN_LOAD, ExemptType.WORLD_CHANGE, ExemptType.CREATIVE, ExemptType.VEHICLE
            };
            var130 = (this.isAnyExempt(var88Arg0, exemptTypeArray) ? 1 : 0);
         }

         int var48 = var130;
         final java.lang.Long var89Arg0 = xorValue;
         final me.frep.vulcan.spigot.exempt.type.ExemptType[] exemptTypeArray2 = new ExemptType[]{ExemptType.SERVER_POSITION};
         var10000 = (byte)(this.isAnyExempt(var89Arg0, exemptTypeArray2) ? 1 : 0);
         if (intArray != null) {
            if (var10000 == 0) {
               long currentTimeMillis2 = System.currentTimeMillis();
               ConnectionProcessor connectionProcessor = this.data.getConnectionProcessor();
               long var142;
               var10000 = (byte)((var142 = currentTimeMillis2 - connectionProcessor.getLastFast() - 1500L) == 0L ? 0 : (var142 < 0L ? -1 : 1));

               if (!(var10000 >= 0)) {
                  var100++;
               }
            } else {
               var100++;
            }

            ExemptProcessor exemptProcessor = playerData2.getExemptProcessor();
            final java.lang.Long var93Arg0 = xorValue2;
            final me.frep.vulcan.spigot.exempt.type.ExemptType[] exemptTypeArray3 = new ExemptType[]{ExemptType.VEHICLE, ExemptType.BOAT};
            var10000 = (byte)(exemptProcessor.isAnyExempt(var93Arg0, exemptTypeArray3) ? 1 : 0);
         }

         byte var49 = var10000;
         double var143;
         int var134 = (var143 = var41 - var100) == 0.0 ? 0 : (var143 < 0.0 ? -1 : 1);
         if (intArray == null) {
            if (var134 <= 0) {
               this.attacking = false;
               return;
            }
            this.fail((Long)xorValue4, (var41 + " > " + var100));
         } else { if (!(var134 <= 0)) {
               double var144;
               var134 = (var144 = var41 - 6.0) == 0.0 ? 0 : (var144 < 0.0 ? -1 : 1);

               if (!(var134 >= 0)) {
                  var134 = var48;

                  if (var134 == 0) {
                     var134 = var49;

                     if (var134 == 0) {
                        double var145;
                        var134 = (var145 = this.increaseBuffer() - this.MAX_BUFFER) == 0.0 ? 0 : (var145 < 0.0 ? -1 : 1);
                        if (var134 <= 0) {
                           this.attacking = false;
                           return;
                        }
                        this.fail((Long)xorValue4, (var41 + " > " + var100));

                        this.attacking = false;
                        return;
                     }
                  }
               }
            } }

         this.decayBuffer();

         this.attacking = false;
      }

      return;
   }

   @Override
   public void handleBukkitEvent(long var1, Event event2) {
   }

   public static void setReachBControlState(int[] intArray2) {
      Vulcan_d = intArray2;
   }

   // Legacy entry retained for reflective and external callers.
   public static void method_581bf1f9ce4c(int[] intArray2) {
      setReachBControlState(intArray2);
   }

   public static int[] getReachBControlState() {
      return Vulcan_d;
   }

   // Legacy entry retained for reflective and external callers.
   public static int[] method_45b891ed152e() {
      return getReachBControlState();
   }

   private static RuntimeException a(RuntimeException runtimeException) {
      return runtimeException;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static {
      // Strings verified from the original initializer; keep business initialization below.
      if (getReachBControlState() == null) {
         setReachBControlState((int[])(new int[5]));
      }
      b = " > ";
   }
}
