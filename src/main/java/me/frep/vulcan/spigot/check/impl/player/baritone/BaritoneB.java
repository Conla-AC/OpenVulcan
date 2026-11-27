package me.frep.vulcan.spigot.check.impl.player.baritone;

import com.github.retrooper.packetevents.event.PacketEvent;
import com.github.retrooper.packetevents.protocol.player.DiggingAction;
import me.frep.vulcan.spigot.check.AbstractCheck;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.data.PlayerData;
import me.frep.vulcan.spigot.exempt.type.ExemptType;
import org.bukkit.event.Event;

@CheckInfo(name = "Baritone", type = 'B', complexType = "Large Rotation", description = "Checks for Baritone like rotations.")
public class BaritoneB extends AbstractCheck {
   private int breakTicks = 100;
   private static int Vulcan_Q = 0;

   public BaritoneB(PlayerData playerData) {
      super(playerData);
   }

   @Override
   public void handlePacket(PacketEvent packetEvent, long xorInput) {
      long xorValue = xorInput ^ 117490626550657L;
      long xorValue2 = xorInput ^ 120988089379106L;
      long xorValue3 = xorInput ^ 40146742852912L;
      long xorValue4 = xorInput ^ 12300339057493L;

      final java.lang.Long var24Arg1 = xorValue2;
      if (this.isRotationEvent(packetEvent, var24Arg1) && ++this.breakTicks < 5) {
         float deltaYaw = this.data.getRotationProcessor().getDeltaYaw();

         float deltaPitch = this.data.getRotationProcessor().getDeltaPitch();

         float pitch = this.data.getRotationProcessor().getPitch();

         boolean var23 = this.isAnyExempt((Long)xorValue, new ExemptType[]{ExemptType.PISTON});
         if ((((!(deltaYaw > 95.0F) || !(deltaPitch < 0.15)) || !(Math.abs(pitch) < 70.0F)) || var23)) {
            this.decayBuffer();
         } else { if (this.increaseBuffer() > this.MAX_BUFFER) {
               this.fail((Long)xorValue3, ("deltaPitch=" + deltaPitch + " deltaYaw=" + deltaYaw));
            } }
      } else {
         if (this.isDiggingEvent((Long)xorValue4, packetEvent)
            && (this.data.getBlockDigWrapper().getAction() == DiggingAction.CANCELLED_DIGGING)) {
            this.breakTicks = 0;
         }
      }
   }

   @Override
   public void handleBukkitEvent(long var1, Event event2) {
   }

   public static void setBaritoneBControlState(int var0) {
      Vulcan_Q = var0;
   }

   // Legacy entry retained for reflective and external callers.
   public static void method_38cc029c523e(int var0) {
      setBaritoneBControlState(var0);
   }

   public static int getBaritoneBControlState() {
      return Vulcan_Q;
   }

   // Legacy entry retained for reflective and external callers.
   public static int method_e2338b2270fd() {
      return getBaritoneBControlState();
   }

   public static int method_f3743cee77a2() {
      return 94;
   }

   private static RuntimeException a(RuntimeException runtimeException) {
      return runtimeException;
   }
}
