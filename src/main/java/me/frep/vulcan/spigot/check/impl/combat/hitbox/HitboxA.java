package me.frep.vulcan.spigot.check.impl.combat.hitbox;

import com.github.retrooper.packetevents.event.PacketEvent;
import com.github.retrooper.packetevents.wrapper.play.client.WrapperPlayClientInteractEntity;
import com.github.retrooper.packetevents.wrapper.play.client.WrapperPlayClientInteractEntity.InteractAction;
import me.frep.vulcan.spigot.util.ServerUtil;
import me.frep.vulcan.spigot.data.processor.ConnectionProcessor;
import me.frep.vulcan.spigot.Vulcan;
import me.frep.vulcan.spigot.check.AbstractCheck;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.config.Config;
import me.frep.vulcan.spigot.data.PlayerData;
import me.frep.vulcan.spigot.data.processor.CombatProcessor;
import me.frep.vulcan.spigot.data.processor.RotationProcessor;
import me.frep.vulcan.spigot.exempt.type.ExemptType;
import me.frep.vulcan.spigot.data.manager.PlayerDataManager;
import me.frep.vulcan.spigot.util.MathUtil;
import org.bukkit.Location;
import org.bukkit.entity.Player;
import org.bukkit.event.Event;
import org.bukkit.util.Vector;

@CheckInfo(name = "Hitbox", type = 'A', complexType = "History", description = "Attacked while not looking at target.")
public class HitboxA extends AbstractCheck {
   private boolean attacking;
   private static final long b = 94871270234156L;

   public HitboxA(PlayerData playerData) {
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
            if (this.attacking) {
               int ticks = Vulcan.INSTANCE.getTickManager().getTicks();

               int pingInTicks = MathUtil.getPingInTicks(this.data);

               double var24 = this.data.getPositionProcessor().getX();

               double var26 = this.data.getPositionProcessor().getZ();
               Vector vector = new Vector(var24, 0.0, var26);

               double var29 = this.data.getCombatProcessor().getTargetLocations().stream().filter(((java.util.function.Predicate<me.frep.vulcan.spigot.util.type.Pair>) (var2x -> {
                     return Math.abs(ticks - (Integer)var2x.getY() - pingInTicks) < 3;
               }))).mapToDouble(((java.util.function.ToDoubleFunction<me.frep.vulcan.spigot.util.type.Pair>) (var2x -> {
                     Vector vector2 = ((Location)var2x.getX()).toVector().setY(0.0).clone().subtract(vector);

                     float yaw = this.data.getRotationProcessor().getYaw();

                     RotationProcessor rotationProcessor = this.data.getRotationProcessor();

                     java.lang.Float var10004Arg0 = null;
                     final java.lang.Float pitch = rotationProcessor.getPitch();
                     var10004Arg0 = yaw;

                     Vector vector3 = this.getDirection(var10004Arg0, pitch).setY(0.0);
                     return vector2.angle(vector3);
               }))).min().orElse(-1.0);

               double complexDistance = this.data.getCombatProcessor().getComplexDistance();
               if (var29 == -1.0) {
                  this.decreaseBufferBy((Double)0.025);
               } else {
                  PlayerDataManager playerDataManager = Vulcan.INSTANCE.getPlayerDataManager();

                  CombatProcessor combatProcessor2 = this.data.getCombatProcessor();

                  PlayerData playerData3 = playerDataManager.getPlayerData((org.bukkit.entity.Player)(combatProcessor2.getTrackedPlayer()));
                  if (playerData3 == null) {
                     return;
                  }

                  boolean var34 = playerData3.getExemptProcessor().isAnyExempt((Long)xorValue2, new ExemptType[]{ExemptType.VEHICLE, ExemptType.BOAT});
                  double hitboX_A_MAX_ANGLE = Config.HITBOX_A_MAX_ANGLE;
                  long currentTimeMillis2 = System.currentTimeMillis();

                  ConnectionProcessor connectionProcessor = this.data.getConnectionProcessor();

                  if (currentTimeMillis2 - connectionProcessor.getLastFast() < 1500L) {
                     hitboX_A_MAX_ANGLE += 0.25;
                  }

                  boolean var37 = this.isAnyExempt((Long)xorValue, new ExemptType[]{ExemptType.CREATIVE, ExemptType.GLIDING, ExemptType.VEHICLE});

                  double deltaXZ = this.data.getPositionProcessor().getDeltaXZ();

                  float deltaYaw = this.data.getRotationProcessor().getDeltaYaw();

                  boolean var41 = complexDistance > (ServerUtil.isHigherThan1_9() ? 0.25 : 0.75);
                  if (((((!(var29 > hitboX_A_MAX_ANGLE) || !(var41)) || !(complexDistance < 10.0)) || var37) || var34)) {
                     this.decayBuffer();
                  } else { if (this.increaseBuffer() > this.MAX_BUFFER) {
                        this.fail((Long)xorValue4, ("angle=" + var29 + " distance=" + complexDistance + " dYaw=" + deltaYaw + " dXZ=" + deltaXZ));
                     } }
               }
            }

            this.attacking = false;
         }
      }
   }

   @Override
   public void handleBukkitEvent(long var1, Event event2) {
   }

   private Vector getDirection(float var1, float var2) {
      Vector vector = new Vector();
      double var10 = var1;
      double var12 = var2;
      vector.setY(-Math.sin(Math.toRadians(var12)));
      double var14 = Math.cos(Math.toRadians(var12));
      vector.setX(-var14 * Math.sin(Math.toRadians(var10)));
      vector.setZ(var14 * Math.cos(Math.toRadians(var10)));
      return vector;
   }

   private static RuntimeException a(RuntimeException runtimeException) {
      return runtimeException;
   }
}
