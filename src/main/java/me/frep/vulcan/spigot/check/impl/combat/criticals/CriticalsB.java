package me.frep.vulcan.spigot.check.impl.combat.criticals;

import com.github.retrooper.packetevents.event.PacketEvent;
import me.frep.vulcan.spigot.check.AbstractCheck;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.data.PlayerData;
import me.frep.vulcan.spigot.exempt.type.ExemptType;
import org.bukkit.event.Event;

@CheckInfo(name = "Criticals", type = 'B', complexType = "Modulo", description = "Tried to hit Critical hit on ground.")
public class CriticalsB extends AbstractCheck {
   private static int Vulcan_s = 75;
   private static final String b = "modulo=";

   public CriticalsB(PlayerData playerData) {
      super(playerData);
   }

   @Override
   public void handlePacket(PacketEvent packetEvent, long xorInput) {
      long xorValue = xorInput ^ 117490626550657L;
      long xorValue2 = xorInput ^ 18843062298534L;
      long xorValue3 = xorInput ^ 40146742852912L;

      if ((!(this.isInteractEntityEvent((Long)xorValue2, packetEvent)) || !(this.hitTicks() < 2))) { return; }

      double var18 = this.data.getPositionProcessor().getY() % 0.015625;
      boolean var20 = var18 < 1.0E-5 && var18 > 0.0;

      boolean var21 = this.isAnyExempt((Long)xorValue, new ExemptType[]{
            ExemptType.LIQUID,
            ExemptType.TRAPDOOR,
            ExemptType.COLLIDING_VERTICALLY,
            ExemptType.BOAT,
            ExemptType.TELEPORT,
            ExemptType.WEB,
            ExemptType.ENDER_PEARL,
            ExemptType.CHORUS_FRUIT,
            ExemptType.SERVER_POSITION,
            ExemptType.VEHICLE,
            ExemptType.FLIGHT,
            ExemptType.SLAB,
            ExemptType.STAIRS
      });
      if ((!(var20) || var21)) {
         this.decayBuffer();
      } else { if (this.increaseBuffer() > this.MAX_BUFFER) {
            this.fail((Long)xorValue3, ("modulo=" + var18));
         } }
   }

   @Override
   public void handleBukkitEvent(long var1, Event event2) {
   }

   public static void setCriticalsBControlState(int var0) {
      Vulcan_s = var0;
   }

   // Legacy entry retained for reflective and external callers.
   public static void method_de59a43f18f0(int var0) {
      setCriticalsBControlState(var0);
   }

   public static int getCriticalsBControlState() {
      return Vulcan_s;
   }

   // Legacy entry retained for reflective and external callers.
   public static int method_b9575bbeb4d0() {
      return getCriticalsBControlState();
   }

   public static int method_facac7ecb6ba() {
      return 0;
   }

   private static RuntimeException a(RuntimeException runtimeException) {
      return runtimeException;
   }
}
