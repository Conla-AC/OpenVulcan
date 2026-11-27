package me.frep.vulcan.spigot.check.impl.player.invalid;

import com.github.retrooper.packetevents.event.PacketEvent;
import com.github.retrooper.packetevents.protocol.player.ClientVersion;
import me.frep.vulcan.spigot.data.processor.ActionProcessor;
import me.frep.vulcan.spigot.check.AbstractCheck;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.data.PlayerData;
import me.frep.vulcan.spigot.exempt.type.ExemptType;
import org.bukkit.event.Event;

@CheckInfo(name = "Invalid", type = 'I', complexType = "Invalid Y movement", description = "Impossible Y change.")
public class InvalidI extends AbstractCheck {
   public InvalidI(PlayerData playerData) {
      super(playerData);
   }

   @Override
   public void handlePacket(PacketEvent packetEvent, long xorInput) {
      long xorValue = xorInput ^ 117490626550657L;
      long xorValue2 = xorInput ^ 75826602220648L;
      long xorValue3 = xorInput ^ 40146742852912L;

      if (!(this.isPositionEvent((Long)xorValue2, packetEvent)) || this.isTeleporting()
         || this.data.getUser().getClientVersion().isNewerThanOrEquals(ClientVersion.V_1_9)) { return; }

      double deltaY = this.data.getPositionProcessor().getDeltaY();

      int clientAirTicks = this.data.getPositionProcessor().getClientAirTicks();

      boolean var21 = this.data.getActionProcessor().getSinceNonFallDamageTicks() < 20;

      boolean var22 = this.data.getPositionProcessor().getSinceNearBedTicks() < 40;

      boolean var23 = this.data.getVelocityProcessor().getSinceVelocityTicks() < 100;

      boolean var24 = this.data.getActionProcessor().getSinceIronGolemDamageTicks() < 30;

      boolean var25 = this.data.getActionProcessor().getSinceDragonDamageTicks() < 200;

      boolean var26 = this.isAnyExempt((Long)xorValue, new ExemptType[]{ExemptType.FIREBALL});

      boolean var27 = this.isAnyExempt((Long)xorValue, new ExemptType[]{ExemptType.VEHICLE});

      boolean var28 = this.isAnyExempt((Long)xorValue, new ExemptType[]{
            ExemptType.JOINED,
            ExemptType.TELEPORT,
            ExemptType.RIPTIDE,
            ExemptType.HONEY,
            ExemptType.GLIDING,
            ExemptType.LEVITATION,
            ExemptType.SLAB,
            ExemptType.STAIRS,
            ExemptType.FLIGHT,
            ExemptType.JUMP_BOOST_RAN_OUT,
            ExemptType.ELYTRA,
            ExemptType.BUBBLE_COLUMN,
            ExemptType.WALL,
            ExemptType.CREATIVE,
            ExemptType.SHULKER_BOX,
            ExemptType.STAIRS,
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
      });
      double var29 = 1.25;
      if (var24) {
         var29 += 0.4F;
      }

      if (var26) {
         var29 += 0.5;
      }

      if (this.isAnyExempt((Long)xorValue, new ExemptType[]{ExemptType.BOAT})) {
         var29 += 0.125;
      }

      if (this.isAnyExempt((Long)xorValue, new ExemptType[]{ExemptType.SKULL})) {
         var29 += 0.1;
      }

      if (this.data.getPositionProcessor().isNearPowderSnow()) {
         var29 += 0.3;
      }

      if (this.data.getActionProcessor().getSinceHoglinDamageTicks() < 20) {
         var29 += 0.15F;
      }

      if (this.data.getActionProcessor().isHasJumpBoost()) {
         ActionProcessor actionProcessor = this.data.getActionProcessor();

         var29 += actionProcessor.getJumpBoostAmplifier() * 0.125F;
      }

      if (this.isAnyExempt((Long)xorValue, new ExemptType[]{ExemptType.FENCE})) {
         var29 += 0.25;
      }

      if ((((((((!(clientAirTicks > 0) || !(deltaY > var29)) || var21) || var28) || var22) || var23) || var25) || !(var27))) {
         this.decayBuffer();
      } else { if (this.increaseBuffer() > this.MAX_BUFFER || deltaY > 2.5) {
            this.fail((Long)xorValue3, ("deltaY=" + deltaY + " limit=" + var29));
         } }
   }

   @Override
   public void handleBukkitEvent(long var1, Event event2) {
   }

   private static RuntimeException a(RuntimeException runtimeException) {
      return runtimeException;
   }
}
