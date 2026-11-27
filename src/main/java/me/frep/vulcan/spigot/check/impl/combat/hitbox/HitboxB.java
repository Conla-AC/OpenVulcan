package me.frep.vulcan.spigot.check.impl.combat.hitbox;

import com.github.retrooper.packetevents.event.PacketEvent;
import com.github.retrooper.packetevents.wrapper.play.client.WrapperPlayClientInteractEntity;
import com.github.retrooper.packetevents.wrapper.play.client.WrapperPlayClientInteractEntity.InteractAction;
import me.frep.vulcan.spigot.util.ServerUtil;
import me.frep.vulcan.spigot.data.processor.PositionProcessor;
import me.frep.vulcan.spigot.Vulcan;
import me.frep.vulcan.spigot.check.AbstractCheck;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.config.Config;
import me.frep.vulcan.spigot.data.PlayerData;
import me.frep.vulcan.spigot.exempt.type.ExemptType;
import org.bukkit.entity.Player;
import org.bukkit.event.Event;
import org.bukkit.util.Vector;

@CheckInfo(name = "Hitbox", type = 'B', complexType = "Simple", description = "Attacked while not looking at target.")
public class HitboxB extends AbstractCheck {
   private boolean attacking;
   private Player target;
   private static AbstractCheck[] Vulcan_d = null;

   public HitboxB(PlayerData playerData) {
      super(playerData);
   }

   @Override
   public void handlePacket(PacketEvent packetEvent, long xorInput) {
      long xorValue = xorInput ^ 117490626550657L;
      long xorValue2 = xorInput ^ 33346327784302L;
      long xorValue3 = xorInput ^ 18843062298534L;
      long xorValue4 = xorInput ^ 40146742852912L;
      long xorValue5 = xorInput ^ 5100603201526L;

      if (this.isInteractEntityEvent((Long)xorValue3, packetEvent)) {
         if (this.data.getUseEntityWrapper().getAction() != InteractAction.ATTACK
            || !(this.data.getCombatProcessor().getTarget() instanceof Player)) {
            return;
         }

         this.attacking = true;
      } else {
         if (this.isMovementEvent(packetEvent, (Long)xorValue5)) {
            if (this.attacking && this.target != null) {
               PlayerData playerData2 = Vulcan.INSTANCE.getPlayerDataManager().getPlayerData((org.bukkit.entity.Player)(this.target));
               if (playerData2 == null) {
                  return;
               }

               double var70 = playerData2.getPositionProcessor().getX();

               PositionProcessor positionProcessor = this.data.getPositionProcessor();

               double var23 = var70 - positionProcessor.getX();

               double var72 = playerData2.getPositionProcessor().getZ();

               PositionProcessor positionProcessor2 = this.data.getPositionProcessor();

               double var25 = var72 - positionProcessor2.getZ();

               float yaw = this.data.getRotationProcessor().getYaw();
               double var28 = -Math.sin(yaw * (float) Math.PI / 180.0F) * 1.0 * 0.5;
               double var30 = Math.cos(yaw * (float) Math.PI / 180.0F) * 1.0 * 0.5;
               Vector vector = new Vector(var28, 0.0, var30);
               Vector vector2 = new Vector(var23, 0.0, var25);

               double complexDistance = this.data.getCombatProcessor().getComplexDistance();
               double var36 = Math.toDegrees(vector2.angle(vector));
               double hitboX_B_MAX_ANGLE = Config.HITBOX_B_MAX_ANGLE;

               boolean var40 = playerData2.getExemptProcessor().isAnyExempt((Long)xorValue2, new ExemptType[]{ExemptType.VEHICLE, ExemptType.BOAT});

               boolean var41 = this.isAnyExempt((Long)xorValue, new ExemptType[]{ExemptType.CREATIVE, ExemptType.VEHICLE, ExemptType.DEAD});

               boolean var42 = complexDistance > (ServerUtil.isHigherThan1_9() ? 0.3 : 0.8);
               if (complexDistance < 1.0) {
                  hitboX_B_MAX_ANGLE += 0.45;
               }

               if (((((!(var36 > hitboX_B_MAX_ANGLE) || !(var42)) || !(complexDistance < 10.0)) || var41) || var40)) {
                  this.decayBuffer();
               } else { if (this.increaseBuffer() > this.MAX_BUFFER) {
                     this.fail((Long)xorValue4, ("angle=" + var36 + " distance=" + complexDistance));
                  } }
            }

            this.attacking = false;
         }
      }
   }

   @Override
   public void handleBukkitEvent(long var1, Event event2) {
   }

   public static void setHitboxBControlState(AbstractCheck[] abstractCheckArray) {
      Vulcan_d = abstractCheckArray;
   }

   // Legacy entry retained for reflective and external callers.
   public static void method_2c410b06010b(AbstractCheck[] abstractCheckArray) {
      setHitboxBControlState(abstractCheckArray);
   }

   public static AbstractCheck[] getHitboxBControlState() {
      return Vulcan_d;
   }

   // Legacy entry retained for reflective and external callers.
   public static AbstractCheck[] method_913e41947354() {
      return getHitboxBControlState();
   }

   private static RuntimeException a(RuntimeException runtimeException) {
      return runtimeException;
   }
}
