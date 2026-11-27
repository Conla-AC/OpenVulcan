package me.frep.vulcan.spigot.check.impl.player.timer;

import com.github.retrooper.packetevents.event.PacketEvent;
import com.github.retrooper.packetevents.protocol.player.ClientVersion;
import me.frep.vulcan.spigot.util.ServerUtil;
import me.frep.vulcan.spigot.check.AbstractCheck;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.config.Config;
import me.frep.vulcan.spigot.data.PlayerData;
import me.frep.vulcan.spigot.exempt.type.ExemptType;
import org.bukkit.event.Event;

@CheckInfo(name = "Timer", type = 'D', complexType = "Balance", description = "Increased game speed.")
public class TimerD extends AbstractCheck {
   private long lastFlying;
   private long balance;
   private int ticks;
   private static int[] Vulcan_I = null;
   private static final long b = 44001927335952L;

   public TimerD(PlayerData playerData) {
      super(playerData);

      this.lastFlying = 0L;
      this.balance = 0L;
      this.ticks = 0;
   }

   @Override
   public void handlePacket(PacketEvent packetEvent, long xorInput) {
      long xorValue2 = xorInput ^ 117490626550657L;
      long xorValue3 = xorInput ^ 39099180204543L;
      long xorValue = xorInput ^ 111366098396622L;
      long xorValue4 = xorInput ^ 40146742852912L;
      long xorValue5 = xorInput ^ 5100603201526L;

      if (((this.isMovementEvent(packetEvent, (Long)xorValue5) || this.isVehicleMoveEvent(packetEvent, (Long)xorValue3))) && (!this.fuckedPosition())) {
         long var22 = System.currentTimeMillis() - this.lastFlying;

         boolean var24 = this.isAnyExempt((Long)xorValue2, new ExemptType[]{ExemptType.JOINED, ExemptType.TPS, ExemptType.VEHICLE});

         if (this.data.getActionProcessor().isSitting()) {
            return;
         }

         if (this.lastFlying != 0L && !var24) {
            this.balance += 50L;
            this.balance -= var22;
            if (this.balance > Config.TIMER_D_MAX_BALANCE) {
               if (this.increaseBuffer() > this.MAX_BUFFER) {
                  this.fail((Long)xorValue4, ("balance=" + this.balance + " delay=" + var22));
               } else {
                  this.decayBuffer();
               }

               this.balance = -200L;
            }

            if (this.data.getUser().getClientVersion().isNewerThanOrEquals(ClientVersion.V_1_9)) {
               if (this.ticks % 400 == 0) {
                  this.balance = -200L;
                  this.ticks = 0;
               }
            } else if (this.ticks % 3000 == 0) {
               this.balance = -200L;
               this.ticks = 0;
            }
         }

         this.ticks++;
         this.lastFlying = System.currentTimeMillis();
         return;
      }

      if (this.isServerPositionEvent(packetEvent, (Long)xorValue)) {
         if (ServerUtil.isHigherThan1_9()) {
            this.balance -= 150L;
         } else {
            this.balance -= 50L;
         }
      }
   }

   @Override
   public void handleBukkitEvent(long var1, Event event2) {
   }

   public static void setTimerDControlState(int[] intArray) {
      Vulcan_I = intArray;
   }

   // Legacy entry retained for reflective and external callers.
   public static void method_15196bf87550(int[] intArray) {
      setTimerDControlState(intArray);
   }

   public static int[] getTimerDControlState() {
      return Vulcan_I;
   }

   // Legacy entry retained for reflective and external callers.
   public static int[] method_a71db65bc5e6() {
      return getTimerDControlState();
   }

   private static RuntimeException a(RuntimeException runtimeException) {
      return runtimeException;
   }
}
