package me.frep.vulcan.spigot.check.impl.combat.criticals;

import com.github.retrooper.packetevents.event.PacketEvent;
import me.frep.vulcan.spigot.check.AbstractCheck;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.data.PlayerData;
import me.frep.vulcan.spigot.exempt.type.ExemptType;
import org.bukkit.event.Event;

@CheckInfo(name = "Criticals", type = 'A', complexType = "Ground", description = "Tried to hit Critical hit on ground.")
public class CriticalsA extends AbstractCheck {
   public CriticalsA(PlayerData playerData) {
      super(playerData);
   }

   @Override
   public void handlePacket(PacketEvent packetEvent, long xorInput) {
      long xorValue = xorInput ^ 117490626550657L;
      long xorValue2 = xorInput ^ 18843062298534L;
      long xorValue3 = xorInput ^ 40146742852912L;

      if ((!(this.isInteractEntityEvent((Long)xorValue2, packetEvent)) || !(this.hitTicks() < 2))) { return; }

      double var18 = Math.abs(this.data.getPositionProcessor().getDeltaY());

      double var20 = this.data.getPositionProcessor().getY() % 0.015625;

      boolean var53 = (this.isAnyExempt((Long)xorValue, new ExemptType[]{
            ExemptType.LIQUID,
            ExemptType.TRAPDOOR,
            ExemptType.COLLIDING_VERTICALLY,
            ExemptType.TELEPORT,
            ExemptType.BOAT,
            ExemptType.TELEPORT,
            ExemptType.WEB,
            ExemptType.ENDER_PEARL,
            ExemptType.CHORUS_FRUIT,
            ExemptType.ELYTRA,
            ExemptType.SERVER_POSITION,
            ExemptType.CARPET,
            ExemptType.VEHICLE,
            ExemptType.FARMLAND,
            ExemptType.GLIDING,
            ExemptType.SLAB
      }) || ((this.data.getPositionProcessor().isNearLantern() || ((this.data.getPositionProcessor().isNearFlowerPot() || ((this.data.getPositionProcessor().isNearPath() || this.data.getPositionProcessor().method_29e11c4fd7e6())))))));

      boolean var22 = var53;
      if (Math.abs(var18 - 7.504558659832128E-4) < 0.001) {
         return;
      }

      boolean var23 = var18 < 0.001 && var18 > 0.0 && var20 < 1.0E-5 || var18 == 0.0625;
      if ((!(var23) || var22)) {
         this.decayBuffer();
      } else { if (this.increaseBuffer() > this.MAX_BUFFER) {
            this.fail((Long)xorValue3, ("deltaY=" + var18 + " modulo=" + var20));
         } }
   }

   @Override
   public void handleBukkitEvent(long var1, Event event2) {
   }

   private static RuntimeException a(RuntimeException runtimeException) {
      return runtimeException;
   }
}
