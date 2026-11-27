package me.frep.vulcan.spigot.check.impl.player.badpackets;

import com.github.retrooper.packetevents.event.PacketEvent;
import com.github.retrooper.packetevents.protocol.player.ClientVersion;
import com.github.retrooper.packetevents.wrapper.play.client.WrapperPlayClientInteractEntity;
import com.github.retrooper.packetevents.wrapper.play.client.WrapperPlayClientInteractEntity.InteractAction;
import me.frep.vulcan.spigot.util.ServerUtil;
import me.frep.vulcan.spigot.check.AbstractCheck;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.data.PlayerData;
import me.frep.vulcan.spigot.exempt.type.ExemptType;
import org.bukkit.event.Event;

@CheckInfo(name = "Bad Packets", type = '7', complexType = "No Swing", description = "Hitting without swinging.", experimental = true)
public class BadPackets7 extends AbstractCheck {
   private boolean Vulcan_q;
   private boolean Vulcan_x;
   private boolean Vulcan_v;
   private boolean Vulcan_X;
   private static final String b = "swung=";

   public BadPackets7(PlayerData playerData) {
      super(playerData);

      this.Vulcan_q = this.data.getClientVersion().isNewerThan(ClientVersion.V_1_8);
   }

   @Override
   public void handlePacket(PacketEvent packetEvent, long xorInput) {
      long xorValue = xorInput ^ 117490626550657L;
      long xorValue2 = xorInput ^ 18843062298534L;
      long xorValue3 = xorInput ^ 40146742852912L;
      long xorValue4 = xorInput ^ 71336752885461L;

      if (this.data.getClientVersion().isOlderThan(ClientVersion.V_1_9)
         && ServerUtil.isHigherThan1_9()
         || this.isAnyExempt((Long)xorValue, new ExemptType[]{ExemptType.SPECTATOR})) {
         return;
      }

      if (this.isAnimationEvent(packetEvent, (Long)xorValue4)) {
         this.Vulcan_q = this.Vulcan_v = true;
         this.Vulcan_x = this.Vulcan_X = false;
      }

      if (!(this.isInteractEntityEvent((Long)xorValue2, packetEvent))) { return; }

      if (this.data.getUseEntityWrapper().getAction() == InteractAction.ATTACK) {
         this.Vulcan_x = true;

         if (this.data.is1_9() ? !this.Vulcan_q : !this.Vulcan_v) {
            this.fail((Long)xorValue3, ("swung=" + this.Vulcan_v));
         }
      }

      this.Vulcan_q = this.Vulcan_v;
   }

   @Override
   public void handleBukkitEvent(long var1, Event event2) {
   }

   private static RuntimeException a(RuntimeException runtimeException) {
      return runtimeException;
   }
}
