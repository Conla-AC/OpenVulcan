package me.frep.vulcan.spigot.check.impl.player.badpackets;

import com.github.retrooper.packetevents.event.PacketEvent;
import com.github.retrooper.packetevents.event.PacketReceiveEvent;
import com.github.retrooper.packetevents.wrapper.play.client.WrapperPlayClientSteerVehicle;
import me.frep.vulcan.spigot.check.AbstractCheck;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.data.PlayerData;
import org.bukkit.event.Event;

@CheckInfo(name = "Bad Packets", type = 'F', complexType = "Steer Vehicle", description = "Invalid Steer Vehicle packet.")
public class BadPacketsF extends AbstractCheck {
   public BadPacketsF(PlayerData playerData) {
      super(playerData);
   }

   @Override
   public void handlePacket(PacketEvent packetEvent, long xorInput) {
      long xorValue = xorInput ^ 102826379876655L;
      long xorValue2 = xorInput ^ 40146742852912L;

      if (!(this.isSteerVehicleEvent(packetEvent, (Long)xorValue))) { return; }

      WrapperPlayClientSteerVehicle wrapperPlayClientSteerVehicle = new WrapperPlayClientSteerVehicle((PacketReceiveEvent)packetEvent);
      float forward = wrapperPlayClientSteerVehicle.getForward();
      float sideways = wrapperPlayClientSteerVehicle.getSideways();

      if ((Math.abs(forward) > 0.98F || Math.abs(sideways) > 0.98F)) {
         this.fail((Long)xorValue2, ("forward=" + forward + " side=" + sideways));
      }
   }

   @Override
   public void handleBukkitEvent(long var1, Event event2) {
   }

   private static RuntimeException a(RuntimeException runtimeException) {
      return runtimeException;
   }
}
