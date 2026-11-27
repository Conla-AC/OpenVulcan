package me.frep.vulcan.spigot.check.impl.movement.elytra;

import com.github.retrooper.packetevents.event.PacketEvent;
import me.frep.vulcan.spigot.util.ServerUtil;
import me.frep.vulcan.spigot.check.AbstractCheck;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.config.Config;
import me.frep.vulcan.spigot.data.PlayerData;
import me.frep.vulcan.spigot.exempt.type.ExemptType;
import org.bukkit.event.Event;

@CheckInfo(name = "Elytra", type = 'A', complexType = "Limit", description = "Gliding too quickly on X/Z axis.")
public class ElytraA extends AbstractCheck {
   private static final String b = "deltaXZ=";

   public ElytraA(PlayerData playerData) {
      super(playerData);
   }

   @Override
   public void handlePacket(PacketEvent packetEvent, long xorInput) {
      long xorValue = xorInput ^ 117490626550657L;
      long xorValue2 = xorInput ^ 75826602220648L;
      long xorValue3 = xorInput ^ 40146742852912L;
      ElytraN.getElytraNControlState();

      if (!(this.isPositionEvent((Long)xorValue2, packetEvent)) || this.isTeleporting()
         || ServerUtil.isLowerThan1_9() || !this.data.getActionProcessor().isBukkitGliding()) { return; }

      double deltaXZ2 = this.data.getPositionProcessor().getDeltaXZ();

      boolean var42 = (this.isAnyExempt((Long)xorValue, new ExemptType[]{
            ExemptType.RIPTIDE,
            ExemptType.TELEPORT,
            ExemptType.WORLD_CHANGE,
            ExemptType.DEATH,
            ExemptType.ENDER_PEARL,
            ExemptType.CHORUS_FRUIT,
            ExemptType.SERVER_POSITION_FAST,
            ExemptType.DRAGON_DAMAGE,
            ExemptType.DOLPHINS_GRACE
      })) || (!(this.data.getPositionProcessor().getSinceFuckingEntityTicks() >= 200));

      boolean var20 = var42;

      boolean var21 = this.data.getPositionProcessor().getSinceRiptideTicks() < 400;
      if (((!(deltaXZ2 > Config.ELYTRA_A_MAX_SPEED) || var20) || var21)) {
         this.decayBuffer();
      } else { if (this.increaseBuffer() > this.MAX_BUFFER) {
            this.fail((Long)xorValue3, ("deltaXZ=" + deltaXZ2));
         } }
   }

   @Override
   public void handleBukkitEvent(long var1, Event event2) {
   }

   private static RuntimeException a(RuntimeException runtimeException) {
      return runtimeException;
   }
}
