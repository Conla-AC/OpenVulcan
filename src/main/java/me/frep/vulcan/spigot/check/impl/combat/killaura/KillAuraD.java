package me.frep.vulcan.spigot.check.impl.combat.killaura;

import com.github.retrooper.packetevents.event.PacketEvent;
import com.github.retrooper.packetevents.wrapper.play.client.WrapperPlayClientInteractEntity;
import com.github.retrooper.packetevents.wrapper.play.client.WrapperPlayClientInteractEntity.InteractAction;
import me.frep.vulcan.spigot.check.AbstractCheck;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.data.PlayerData;
import me.frep.vulcan.spigot.exempt.type.ExemptType;
import org.bukkit.event.Event;

@CheckInfo(name = "Kill Aura", type = 'D', complexType = "Multi Aura", experimental = false, description = "Attacked two entities at once.")
public class KillAuraD extends AbstractCheck {
   private int lastEntityId;
   private int ticks;

   public KillAuraD(PlayerData playerData) {
      super(playerData);
   }

   @Override
   public void handlePacket(PacketEvent packetEvent, long xorInput) {
      long xorValue = xorInput ^ 117490626550657L;
      long xorValue2 = xorInput ^ 18843062298534L;
      long xorValue3 = xorInput ^ 40146742852912L;
      long xorValue4 = xorInput ^ 5100603201526L;
      KillAuraL.getKillAuraLControlState();

      if (this.isInteractEntityEvent((Long)xorValue2, packetEvent)) {
         WrapperPlayClientInteractEntity useEntityWrapper = this.data.getUseEntityWrapper();
         if (useEntityWrapper.getAction() != InteractAction.ATTACK) {
            return;
         }

         boolean var21 = this.isAnyExempt((Long)xorValue, new ExemptType[]{ExemptType.CLIENT_VERSION, ExemptType.SERVER_VERSION});
         int entityId = useEntityWrapper.getEntityId();
         if (entityId != this.lastEntityId && !var21 && ++this.ticks > 1) {
            this.fail((Long)xorValue3, ("id=" + entityId + " lastId=" + this.lastEntityId));
         }

         this.lastEntityId = entityId;
      } else {
         if (this.isMovementEvent(packetEvent, (Long)xorValue4)) {
            this.ticks = 0;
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
