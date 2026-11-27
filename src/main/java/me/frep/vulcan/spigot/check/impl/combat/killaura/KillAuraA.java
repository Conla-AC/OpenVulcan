package me.frep.vulcan.spigot.check.impl.combat.killaura;

import com.github.retrooper.packetevents.event.PacketEvent;
import com.github.retrooper.packetevents.wrapper.play.client.WrapperPlayClientInteractEntity;
import com.github.retrooper.packetevents.wrapper.play.client.WrapperPlayClientInteractEntity.InteractAction;
import me.frep.vulcan.spigot.check.AbstractCheck;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.data.PlayerData;
import me.frep.vulcan.spigot.exempt.type.ExemptType;
import org.bukkit.event.Event;

@CheckInfo(name = "Kill Aura", type = 'A', complexType = "Post", description = "Post UseEntity packets.")
public class KillAuraA extends AbstractCheck {
   private long lastFlying;
   private boolean sent;
   private static final long b = 65065719259249L;
   private static final String d = "delay=";

   public KillAuraA(PlayerData playerData) {
      super(playerData);
      KillAuraL.getKillAuraLControlState();
      this.lastFlying = 0L;
      this.sent = false;
   }

   @Override
   public void handlePacket(PacketEvent packetEvent, long xorInput) {
      long xorValue = xorInput ^ 117490626550657L;
      long xorValue2 = xorInput ^ 18843062298534L;
      long xorValue3 = xorInput ^ 40146742852912L;
      long xorValue4 = xorInput ^ 5100603201526L;
      KillAuraL.getKillAuraLControlState();

      if (this.isMovementEvent(packetEvent, (Long)xorValue4)) {
         long var20 = System.currentTimeMillis() - this.lastFlying;
         if (this.sent) {
            boolean var22 = this.isAnyExempt((Long)xorValue, new ExemptType[]{ExemptType.SPECTATOR});
            if (((!(var20 > 40L) || !(var20 < 100L)) || var22)) {
               this.decayBuffer();
            } else { if (this.increaseBuffer() > this.MAX_BUFFER) {
                  this.fail((Long)xorValue3, ("delay=" + var20));
               } }

            this.sent = false;
         }

         this.lastFlying = System.currentTimeMillis();
      } else {
         if (this.isInteractEntityEvent((Long)xorValue2, packetEvent)) {
            if (this.data.getUseEntityWrapper().getAction() != InteractAction.ATTACK) {
               return;
            }

            if ((System.currentTimeMillis() - this.lastFlying) < 5L) {
               this.sent = true;
            }
         }
      }
   }

   @Override
   public void handleBukkitEvent(long var1, Event event2) {
   }

   private static RuntimeException a(RuntimeException runtimeException) {
      return runtimeException;
   }
}
