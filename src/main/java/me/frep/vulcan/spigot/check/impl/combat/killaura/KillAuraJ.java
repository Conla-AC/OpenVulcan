package me.frep.vulcan.spigot.check.impl.combat.killaura;

import com.github.retrooper.packetevents.event.PacketEvent;
import com.github.retrooper.packetevents.wrapper.play.client.WrapperPlayClientInteractEntity;
import com.github.retrooper.packetevents.wrapper.play.client.WrapperPlayClientInteractEntity.InteractAction;
import me.frep.vulcan.spigot.check.AbstractCheck;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.data.PlayerData;
import org.bukkit.event.Event;

@CheckInfo(name = "Kill Aura", type = 'J', complexType = "Frequency", experimental = false, description = "Attack frequency.")
public class KillAuraJ extends AbstractCheck {
   private int movements;
   private int lastMovements;
   private int total;
   private int invalid;
   private static final String b = "invalid=";

   public KillAuraJ(PlayerData playerData) {
      super(playerData);
   }

   @Override
   public void handlePacket(PacketEvent packetEvent, long xorInput) {
      long xorValue = xorInput ^ 18843062298534L;
      long xorValue2 = xorInput ^ 40146742852912L;
      long xorValue3 = xorInput ^ 5100603201526L;
      KillAuraL.getKillAuraLControlState();

      if (this.isInteractEntityEvent((Long)xorValue, packetEvent)) {
         if (this.data.getUseEntityWrapper().getAction() == InteractAction.ATTACK) {
            if ((this.data.getClickProcessor().getCps() > 7.2 && this.movements < 4 && this.lastMovements < 4)) {
               if ((this.movements == this.lastMovements)) {
                  this.invalid++;
               }

               if (++this.total == 30) {
                  if (this.invalid <= 28) {
                     this.decayBuffer();
                  } else { if (this.increaseBuffer() > this.MAX_BUFFER) {
                        this.fail((Long)xorValue2, ("invalid=" + this.invalid));
                     } }

                  this.invalid = 0;
                  this.total = 0;
               }
            }

            this.lastMovements = this.movements;
            this.movements = 0;
         }
      } else {
         if (this.isMovementEvent(packetEvent, (Long)xorValue3)) {
            this.movements++;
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
