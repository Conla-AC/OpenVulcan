package me.frep.vulcan.spigot.check.impl.player.baritone;

import com.github.retrooper.packetevents.event.PacketEvent;
import com.github.retrooper.packetevents.protocol.player.DiggingAction;
import me.frep.vulcan.spigot.check.AbstractCheck;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.data.PlayerData;
import org.bukkit.event.Event;

@CheckInfo(name = "Baritone", type = 'A', complexType = "Rotations", description = "Checks for Baritone like rotations.")
public class BaritoneA extends AbstractCheck {
   private int breakTicks;

   public BaritoneA(PlayerData playerData) {
      super(playerData);
   }

   @Override
   public void handlePacket(PacketEvent packetEvent, long xorInput) {
      long xorValue = xorInput ^ 120988089379106L;
      long xorValue2 = xorInput ^ 40146742852912L;
      long xorValue3 = xorInput ^ 12300339057493L;

      final java.lang.Long var22Arg1 = xorValue;
      if (this.isRotationEvent(packetEvent, var22Arg1) && ++this.breakTicks < 10) {
         float deltaYaw = this.data.getRotationProcessor().getDeltaYaw();

         float deltaPitch = this.data.getRotationProcessor().getDeltaPitch();

         boolean cinematic = this.data.getRotationProcessor().isCinematic();

         if (((((!(deltaYaw < 0.005) || !(deltaPitch < 0.005)) || !(deltaYaw > 0.0)) || !(deltaPitch > 0.0)) || cinematic)) {
            this.decayBuffer();
         } else { if (this.increaseBuffer() > this.MAX_BUFFER) {
               this.fail((Long)xorValue2, ("deltaYaw=" + deltaYaw + " deltaPitch=" + deltaPitch));
            } }
      } else {
         if (this.isDiggingEvent((Long)xorValue3, packetEvent)
            && (this.data.getBlockDigWrapper().getAction() == DiggingAction.CANCELLED_DIGGING)) {
            this.breakTicks = 0;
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
