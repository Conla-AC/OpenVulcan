package me.frep.vulcan.spigot.check.impl.combat.velocity;

import com.github.retrooper.packetevents.event.PacketEvent;
import com.github.retrooper.packetevents.util.Vector3d;
import java.util.LinkedList;
import me.frep.vulcan.spigot.data.processor.ActionProcessor;
import me.frep.vulcan.spigot.check.AbstractCheck;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.data.PlayerData;
import me.frep.vulcan.spigot.exempt.type.ExemptType;
import org.bukkit.event.Event;

@CheckInfo(name = "Velocity", type = 'A', complexType = "Vertical", description = "Vertical velocity modifications.")
public class VelocityA extends AbstractCheck {
   public VelocityA(PlayerData playerData) {
      super(playerData);
   }

   @Override
   public void handlePacket(PacketEvent packetEvent, long xorInput) {
      long xorValue = xorInput ^ 117490626550657L;
      long xorValue2 = xorInput ^ 75826602220648L;
      long xorValue3 = xorInput ^ 40146742852912L;

      if (!(this.isPositionEvent((Long)xorValue2, packetEvent)) || this.isTeleporting()
         || this.data.getPositionProcessor().isNearBorder()
         || !(this.data.getVelocityProcessor().hasQueuedVelocity())) { return; }

      double deltaY = this.data.getPositionProcessor().getDeltaY();

      ActionProcessor actionProcessor = this.data.getActionProcessor();

      if (Math.abs(deltaY - actionProcessor.method_902a0a341853()) < 0.001) {
         return;
      }

      LinkedList<Vector3d> queuedVelocities = this.data.getVelocityProcessor().getQueuedVelocities();

      for (Vector3d vector3d : ((java.lang.Iterable<Vector3d>) (java.lang.Iterable<?>) queuedVelocities)) {
         if (vector3d.getY() <= 0.0) {
            return;
         }
      }

      int sinceVelocityTicks = this.data.getVelocityProcessor().getSinceVelocityTicks();
      int var56 = queuedVelocities.size();
      double var23 = 0.0;
      double var25 = 0.0;
      boolean var27 = false;

      boolean var28 = this.isAnyExempt((Long)xorValue, new ExemptType[]{
            ExemptType.COLLIDING_VERTICALLY,
            ExemptType.LIQUID,
            ExemptType.FROZEN,
            ExemptType.CHUNK,
            ExemptType.FALL_DAMAGE,
            ExemptType.ENDER_PEARL,
            ExemptType.WEB,
            ExemptType.VOID,
            ExemptType.SLOW_FALLING,
            ExemptType.ENDER_PEARL,
            ExemptType.TRAPDOOR,
            ExemptType.SOUL_SAND,
            ExemptType.SLIME,
            ExemptType.COMBO_MODE,
            ExemptType.FLIGHT,
            ExemptType.VEHICLE,
            ExemptType.MYTHIC_MOB,
            ExemptType.ELYTRA,
            ExemptType.FENCE,
            ExemptType.WALL,
            ExemptType.FIREBALL,
            ExemptType.SWEET_BERRIES,
            ExemptType.PLACED_WEB
      });
      double var29 = 0.999;

      if (this.isAnyExempt((Long)xorValue, new ExemptType[]{ExemptType.COLLIDING_HORIZONTALLY})) {
         var29 -= 0.1;
      }

      if (this.isAnyExempt((Long)xorValue, new ExemptType[]{ExemptType.NETHERITE_ARMOR})) {
         var29 -= 0.1;
      }

      for (Vector3d vector3d2 : ((java.lang.Iterable<Vector3d>) (java.lang.Iterable<?>) queuedVelocities)) {
         double var33 = deltaY / vector3d2.getY();
         var25 = vector3d2.getY();
         var23 = var33;
         if (var33 >= var29) {
            var27 = true;
            break;
         }
      }

      if ((var27 || var28)) {
         this.decayBuffer();
      } else { if (this.increaseBuffer() > this.MAX_BUFFER) {
            this.fail((Long)xorValue3, ("percent=" + var23 * 100.0 + "% deltaY=" + deltaY + " velocity=" + var25 + " size=" + var56 + " ticks=" + sinceVelocityTicks));
         } }
   }

   @Override
   public void handleBukkitEvent(long var1, Event event2) {
   }

   private static RuntimeException a(RuntimeException runtimeException) {
      return runtimeException;
   }
}
