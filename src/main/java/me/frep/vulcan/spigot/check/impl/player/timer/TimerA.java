package me.frep.vulcan.spigot.check.impl.player.timer;

import com.github.retrooper.packetevents.event.PacketEvent;
import java.util.Collection;
import me.frep.vulcan.spigot.util.type.EvictingList;
import me.frep.vulcan.spigot.check.AbstractCheck;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.config.Config;
import me.frep.vulcan.spigot.data.PlayerData;
import me.frep.vulcan.spigot.exempt.type.ExemptType;
import me.frep.vulcan.spigot.util.MathUtil;
import org.bukkit.event.Event;

@CheckInfo(name = "Timer", type = 'A', complexType = "Average", description = "Increased game speed.")
public class TimerA extends AbstractCheck {
   private final EvictingList samples = new EvictingList(50);
   private long lastFlying;

   public TimerA(PlayerData playerData) {
      super(playerData);
   }

   @Override
   public void handlePacket(PacketEvent packetEvent, long xorInput) {
      long xorValue4 = xorInput ^ 117490626550657L;
      long xorValue5 = xorInput ^ 39099180204543L;
      long xorValue = xorInput ^ 111366098396622L;
      long xorValue2 = xorInput ^ 111015475079261L;
      long xorValue3 = xorInput ^ 118064700502841L;
      long xorValue6 = xorInput ^ 100089118492684L;
      long xorValue7 = xorInput ^ 40146742852912L;
      long xorValue8 = xorInput ^ 5100603201526L;
      long xorValue9 = xorInput ^ 19609950410636L;

      if (((this.isMovementEvent(packetEvent, (Long)xorValue8) || this.isVehicleMoveEvent(packetEvent, (Long)xorValue5))) && (!this.fuckedPosition())) {
         long var30 = System.currentTimeMillis() - this.lastFlying;

         boolean var32 = this.isAnyExempt((Long)xorValue4, new ExemptType[]{ExemptType.JOINED, ExemptType.TPS, ExemptType.VEHICLE});

         if (this.data.getActionProcessor().isSitting()) {
            return;
         }

         if (var30 > 4L && !var32) {
            this.samples.add(var30);
         }

         if (this.samples.isFull((Long)xorValue9)) {
            double average = MathUtil.getAverage((Long)xorValue6, (Collection)this.samples);
            double var35 = 50.0 / average;
            double var37 = var35 * 100.0;
            double timeR_A_MAX_SPEED = Config.TIMER_A_MAX_SPEED;

            if (this.isAnyExempt((Long)xorValue4, new ExemptType[]{ExemptType.WEB})) {
               timeR_A_MAX_SPEED += 0.05;
            }

            if (!(var35 >= timeR_A_MAX_SPEED)) {
               this.decayBuffer();
            } else { if (this.increaseBuffer() > this.MAX_BUFFER) {
                  this.fail((Long)xorValue7, ("speed=" + var37 + "% delay=" + var30));
               } }
         }

         this.lastFlying = System.currentTimeMillis();
         return;
      }

      if (this.isServerPositionEvent(packetEvent, (Long)xorValue)) {
         this.samples.add(150L);
      } else {
         if (this.data.is1_17()) {
            if ((!this.isBlockPlacementEvent((Long)xorValue2, packetEvent))
               && (!this.isUseItemEvent((Long)xorValue3, packetEvent))) {
               return;
            }

            this.samples.add(50L);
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
