package me.frep.vulcan.spigot.check.impl.player.improbable;

import com.github.retrooper.packetevents.event.PacketEvent;
import com.github.retrooper.packetevents.wrapper.play.client.WrapperPlayClientInteractEntity;
import com.github.retrooper.packetevents.wrapper.play.client.WrapperPlayClientInteractEntity.InteractAction;
import me.frep.vulcan.spigot.check.AbstractCheck;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.config.Config;
import me.frep.vulcan.spigot.data.PlayerData;
import org.bukkit.event.Event;

@CheckInfo(name = "Improbable", type = 'A', complexType = "Combat", description = "Too many combined combat violations.")
public class ImprobableA extends AbstractCheck {
   private long lastFlag;
   private static final String b = "combatViolations=";

   public ImprobableA(PlayerData playerData) {
      super(playerData);
   }

   @Override
   public void handlePacket(PacketEvent packetEvent, long xorInput) {
      long xorValue = xorInput ^ 18843062298534L;
      long xorValue2 = xorInput ^ 40146742852912L;

      if (((!(this.isInteractEntityEvent((Long)xorValue, packetEvent)) || this.data.getUseEntityWrapper().getAction() != InteractAction.ATTACK) || !(System.currentTimeMillis() - this.lastFlag >= 60000L))) { return; }

      int combatViolations = this.data.getCombatViolations();
      if (combatViolations <= Config.IMPROBABLE_A_MAX_VIOLATIONS) { return; }

      this.fail((Long)xorValue2, ("combatViolations=" + combatViolations));
      this.lastFlag = System.currentTimeMillis();
   }

   @Override
   public void handleBukkitEvent(long var1, Event event2) {
   }

   private static RuntimeException a(RuntimeException runtimeException) {
      return runtimeException;
   }
}
