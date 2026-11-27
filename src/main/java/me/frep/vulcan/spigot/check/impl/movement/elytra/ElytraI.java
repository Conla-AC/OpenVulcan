package me.frep.vulcan.spigot.check.impl.movement.elytra;

import com.github.retrooper.packetevents.event.PacketEvent;
import me.frep.vulcan.spigot.util.ServerUtil;
import me.frep.vulcan.spigot.check.AbstractCheck;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.data.PlayerData;
import me.frep.vulcan.spigot.exempt.type.ExemptType;
import org.bukkit.event.Event;

@CheckInfo(name = "Elytra", type = 'I', complexType = "Motion", description = "Invalid motion.")
public class ElytraI extends AbstractCheck {
   private static final String b = "deltaXZ=";

   public ElytraI(PlayerData playerData) {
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

      double deltaXZ = this.data.getPositionProcessor().getDeltaXZ();
      double var20 = 0.1 % (deltaXZ % 0.1);

      boolean var22 = this.isAnyExempt((Long)xorValue, new ExemptType[]{
            ExemptType.FIREWORK,
            ExemptType.EXPLOSION,
            ExemptType.RIPTIDE,
            ExemptType.WEB,
            ExemptType.DRAGON_DAMAGE,
            ExemptType.FLIGHT,
            ExemptType.VELOCITY,
            ExemptType.LIQUID
      });
      if (((!(var20 < 1.0E-8) || var22) || !(deltaXZ > 0.1))) {
         this.decayBuffer();
      } else { if (this.increaseBuffer() > this.MAX_BUFFER) {
            this.fail((Long)xorValue3, ("deltaXZ=" + deltaXZ));
         } }
   }

   @Override
   public void handleBukkitEvent(long var1, Event event2) {
   }

   private static RuntimeException a(RuntimeException runtimeException) {
      return runtimeException;
   }
}
