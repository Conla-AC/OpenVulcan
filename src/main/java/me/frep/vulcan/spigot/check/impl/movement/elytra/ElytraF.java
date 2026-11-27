package me.frep.vulcan.spigot.check.impl.movement.elytra;
import me.frep.vulcan.spigot.check.impl.movement.elytra.ElytraN;

import com.github.retrooper.packetevents.event.PacketEvent;
import com.github.retrooper.packetevents.wrapper.play.client.WrapperPlayClientEntityAction;
import com.github.retrooper.packetevents.wrapper.play.client.WrapperPlayClientEntityAction.Action;
import me.frep.vulcan.spigot.util.ServerUtil;
import me.frep.vulcan.spigot.check.AbstractCheck;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.data.PlayerData;
import me.frep.vulcan.spigot.exempt.type.ExemptType;
import org.bukkit.event.Event;

@CheckInfo(name = "Elytra", type = 'F', complexType = "Packet", description = "Sending Elytra packets too quickly.")
public class ElytraF extends AbstractCheck {
   private long lastGlide;
   private static final long b = 86931994145672L;
   private static final String d = "delay=";

   public ElytraF(PlayerData playerData) {
      this(prepareConstructorState53_0(playerData), playerData);
   }

   private ElytraF(ConstructorState53_0 state, PlayerData playerData) {
      super(state.argument0);

      this.lastGlide = 0L;
   }

   private static ConstructorState53_0 prepareConstructorState53_0(PlayerData playerData) {
      ElytraN.getElytraNControlState();

      return new ConstructorState53_0(playerData);
   }

   private static final class ConstructorState53_0 {
      final me.frep.vulcan.spigot.data.PlayerData argument0;
      ConstructorState53_0(me.frep.vulcan.spigot.data.PlayerData argument0) {
         this.argument0 = argument0;
      }
   }

   @Override
   public void handlePacket(PacketEvent packetEvent, long xorInput) {
      long xorValue = xorInput ^ 117490626550657L;
      long xorValue2 = xorInput ^ 63832412935191L;
      long xorValue3 = xorInput ^ 40146742852912L;
      ElytraN.getElytraNControlState();

      if (!(this.isEntityActionEvent((Long)xorValue2, packetEvent)) || this.isTeleporting()
         || ServerUtil.isLowerThan1_9()
         || this.data.getEntityActionWrapper().getAction() != Action.START_FLYING_WITH_ELYTRA) { return; }

      long var19 = System.currentTimeMillis() - this.lastGlide;

      boolean var21 = this.isAnyExempt((Long)xorValue, new ExemptType[]{ExemptType.FAST});
      if ((!(var19 < 110L) || var21)) {
         this.decayBuffer();
      } else { if (this.increaseBuffer() > this.MAX_BUFFER) {
            this.fail((Long)xorValue3, ("delay=" + var19));
         } }

      this.lastGlide = System.currentTimeMillis();
   }

   @Override
   public void handleBukkitEvent(long var1, Event event2) {
   }

   private static RuntimeException a(RuntimeException runtimeException) {
      return runtimeException;
   }
}
