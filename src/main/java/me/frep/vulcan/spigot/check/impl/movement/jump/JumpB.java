package me.frep.vulcan.spigot.check.impl.movement.jump;

import com.github.retrooper.packetevents.event.PacketEvent;
import com.github.retrooper.packetevents.protocol.player.ClientVersion;
import me.frep.vulcan.spigot.util.ServerUtil;
import me.frep.vulcan.spigot.data.processor.VelocityProcessor;
import me.frep.vulcan.spigot.data.processor.ActionProcessor;
import me.frep.vulcan.spigot.check.AbstractCheck;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.data.PlayerData;
import me.frep.vulcan.spigot.exempt.type.ExemptType;
import org.bukkit.event.Event;

@CheckInfo(name = "Jump", type = 'B', complexType = "Height", description = "Invalid jump motion.")
public class JumpB extends AbstractCheck {
   public JumpB(PlayerData playerData) {
      super(playerData);
   }

   @Override
   public void handlePacket(PacketEvent packetEvent, long xorInput) {
      long xorValue = xorInput ^ 117490626550657L;
      long xorValue2 = xorInput ^ 75826602220648L;
      long xorValue3 = xorInput ^ 40146742852912L;

      if (!(this.isPositionEvent((Long)xorValue2, packetEvent)) || this.isTeleporting()
         || this.data.getActionProcessor().getTicksExisted() < 30) { return; }

      double deltaY2 = this.data.getPositionProcessor().getDeltaY();

      int clientAirTicks = this.data.getPositionProcessor().getClientAirTicks();

      boolean var141 = (this.data.getUser().getClientVersion().isNewerThanOrEquals(ClientVersion.V_1_9)) && ((this.data.getPositionProcessor().getSinceNearBedTicks() < 40));

      boolean var21 = var141;

      boolean var146 = (this.isAnyExempt((Long)xorValue, new ExemptType[]{
            ExemptType.JOINED,
            ExemptType.TELEPORT,
            ExemptType.RIPTIDE,
            ExemptType.VEHICLE,
            ExemptType.HONEY,
            ExemptType.GLIDING,
            ExemptType.LEVITATION,
            ExemptType.SLAB,
            ExemptType.FLIGHT,
            ExemptType.JUMP_BOOST_RAN_OUT,
            ExemptType.BOAT,
            ExemptType.BUBBLE_COLUMN,
            ExemptType.WALL,
            ExemptType.CREATIVE,
            ExemptType.SHULKER_BOX,
            ExemptType.ANVIL,
            ExemptType.SLIME,
            ExemptType.PISTON,
            ExemptType.TURTLE_EGG,
            ExemptType.DOOR,
            ExemptType.DEATH,
            ExemptType.ENDER_PEARL,
            ExemptType.PLACED_SLIME,
            ExemptType.CHORUS_FRUIT,
            ExemptType.MYTHIC_MOB,
            ExemptType.BLOCK_BREAK,
            ExemptType.FISHING_ROD,
            ExemptType.SLEEPING,
            ExemptType.SHULKER
      })) || (!(this.data.getPositionProcessor().getSinceFireworkTicks() >= 80) || (!(this.data.getPositionProcessor().getSinceElytraTicks() >= 20)));

      boolean var22 = var146;

      if (ServerUtil.isHigherThan1_9() && this.data.getPositionProcessor().getSinceRiptideTicks() < 250
         || this.data.getActionProcessor().method_a266db105403() < 0.0
         || this.data.getActionProcessor().method_3791941251f1() < 20) {
         return;
      }

      double var23 = this.data.getActionProcessor().method_902a0a341853();

      if (this.data.getPositionProcessor().isNearDaylightSensor()) {
         var23 += 0.1;
      }

      if (this.data.getPositionProcessor().getSinceNearFarmlandTicks() < 10) {
         var23++;
      }

      if (this.data.getPositionProcessor().isNearLantern()) {
         var23 += 0.2;
      }

      if (this.data.getPositionProcessor().isNearChain()) {
         var23 += 0.2;
      }

      if (this.isAnyExempt((Long)xorValue, new ExemptType[]{ExemptType.SEA_PICKLE})) {
         var23 += 0.2F;
      }

      if (this.data.getPositionProcessor().isNearCake()) {
         var23 += 0.1;
      }

      if (this.data.getPositionProcessor().isNearCampfire()) {
         var23 += 0.2F;
      }

      if (this.data.getPositionProcessor().isNearSnow()) {
         var23 += 0.1F;
      }

      if (this.data.getPositionProcessor().isNearAmethyst()) {
         var23 += 0.25;
      }

      if (this.data.getPositionProcessor().method_14c033c546c7()) {
         var23 += 0.1;
      }

      if (this.data.getPositionProcessor().isNearFlowerPot()) {
         var23 += 0.1;
      }

      if (this.data.getPositionProcessor().isNearBed()) {
         var23 += 0.1;
      }

      if (this.isAnyExempt((Long)xorValue, new ExemptType[]{ExemptType.SKULL})) {
         var23 += 0.1;
      }

      if (this.data.getPositionProcessor().isNearPowderSnow()) {
         var23 += 0.5;
      }

      if (this.data.getActionProcessor().getSinceHoglinDamageTicks() < 20) {
         var23 += 0.15F;
      }

      if (this.data.getActionProcessor().isHasJumpBoost() && this.data.getActionProcessor().getJumpBoostAmplifier() > 0) {
         ActionProcessor actionProcessor = this.data.getActionProcessor();

         var23 += actionProcessor.getJumpBoostAmplifier() * 0.125F;
      }

      if (this.data.getActionProcessor().method_ae9e1c718b83()
         && this.data.getActionProcessor().method_63922237cd48() > 0) {
         ActionProcessor actionProcessor2 = this.data.getActionProcessor();

         var23 += actionProcessor2.method_63922237cd48() * 0.125F;
      }

      if (this.data.getPositionProcessor().getSinceNearFenceTicks() < 5) {
         var23 += 0.125;
      }

      if (this.data.getActionProcessor().method_3884451ff7e2() < 20) {
         double var212 = this.data.getActionProcessor().method_902a0a341853();

         ActionProcessor actionProcessor3 = this.data.getActionProcessor();

         var23 += Math.max(var212, actionProcessor3.method_a2db6cf3bad6());
      }

      boolean hasQueuedExplosion2 = this.data.getVelocityProcessor().hasQueuedExplosion();

      int sinceExplosionTicks = this.data.getVelocityProcessor().getSinceExplosionTicks();

      boolean hasQueuedVelocity2 = this.data.getVelocityProcessor().hasQueuedVelocity();

      int sinceVelocityTicks = this.data.getVelocityProcessor().getSinceVelocityTicks();
      if (hasQueuedExplosion2) {
         VelocityProcessor velocityProcessor = this.data.getVelocityProcessor();

         var23 += 0.25 + Math.abs(velocityProcessor.getTotalExplosionY());
      } else if (sinceExplosionTicks < 40 && !this.data.getPositionProcessor().isClientOnGround()) {
         VelocityProcessor velocityProcessor2 = this.data.getVelocityProcessor();

         var23 += Math.abs(velocityProcessor2.getRetainedPositiveExplosionY() + 0.25) * Math.pow(0.98F, sinceExplosionTicks);
      }

      if (hasQueuedVelocity2) {
         VelocityProcessor velocityProcessor3 = this.data.getVelocityProcessor();

         var23 += 0.1 + Math.abs(velocityProcessor3.getVelocityY());
      } else if (sinceVelocityTicks < 40 && !this.data.getPositionProcessor().isClientOnGround()) {
         VelocityProcessor velocityProcessor4 = this.data.getVelocityProcessor();

         var23 += Math.abs(velocityProcessor4.getVelocityY()) * Math.pow(0.98F, sinceVelocityTicks);
      }

      if (this.data.getPositionProcessor().isNearStair()) {
         var23 += 0.1;
      }

      if (var23 < 0.4) {
         var23 = 0.42F;
      }

      if ((((!(clientAirTicks > 0) || !(deltaY2 > var23)) || var22) || var21)) {
         this.decayBuffer();
      } else { if (this.increaseBuffer() > this.MAX_BUFFER || deltaY2 - var23 > 1.0) {
            StringBuilder stringBuilder = new StringBuilder().append("deltaY=").append(deltaY2).append(" limit=").append(var23).append(" tp=");

            ActionProcessor actionProcessor4 = this.data.getActionProcessor();

            stringBuilder = stringBuilder.append(actionProcessor4.getSinceTeleportTicks()).append(" vY=");

            VelocityProcessor velocityProcessor5 = this.data.getVelocityProcessor();

            stringBuilder = stringBuilder.append(velocityProcessor5.getVelocityY()).append(" eY=");

            VelocityProcessor velocityProcessor6 = this.data.getVelocityProcessor();

            this.fail((Long)xorValue3, stringBuilder.append(velocityProcessor6.getTotalExplosionY()).toString());
         } }
   }

   @Override
   public void handleBukkitEvent(long var1, Event event2) {
   }

   private static RuntimeException a(RuntimeException runtimeException) {
      return runtimeException;
   }
}
