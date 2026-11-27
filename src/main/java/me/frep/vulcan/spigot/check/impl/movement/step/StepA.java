package me.frep.vulcan.spigot.check.impl.movement.step;

import com.github.retrooper.packetevents.event.PacketEvent;
import com.github.retrooper.packetevents.protocol.player.ClientVersion;
import me.frep.vulcan.spigot.check.AbstractCheck;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.data.PlayerData;
import me.frep.vulcan.spigot.exempt.type.ExemptType;
import org.bukkit.event.Event;

@CheckInfo(name = "Step", type = 'A', complexType = "Vanilla", description = "Invalid Step height.")
public class StepA extends AbstractCheck {
   private static final String b = "deltaY=";

   public StepA(PlayerData playerData) {
      super(playerData);
   }

   @Override
   public void handlePacket(PacketEvent packetEvent, long xorInput) {
      long xorValue = xorInput ^ 117490626550657L;
      long xorValue2 = xorInput ^ 75826602220648L;
      long xorValue3 = xorInput ^ 40146742852912L;
      StepC.getStepCControlState();

      if ((!(this.isPositionEvent((Long)xorValue2, packetEvent)) || this.isTeleporting())) { return; }

      boolean var37;

      double deltaY2 = this.data.getPositionProcessor().getDeltaY();

      boolean clientOnGround = this.data.getPositionProcessor().isClientOnGround();

      boolean var21 = this.isAnyExempt((Long)xorValue, new ExemptType[]{
            ExemptType.JOINED,
            ExemptType.TELEPORT,
            ExemptType.SHULKER_BOX,
            ExemptType.SPECTATOR,
            ExemptType.WORLD_CHANGE,
            ExemptType.RIPTIDE,
            ExemptType.BOAT,
            ExemptType.VEHICLE,
            ExemptType.PISTON,
            ExemptType.SHULKER,
            ExemptType.ENDER_PEARL,
            ExemptType.SLEEPING,
            ExemptType.BED,
            ExemptType.BLOCK_BREAK
      });
      if (clientOnGround) {
         double var40;
         if (this.data.getClientVersion().isNewerThanOrEquals(ClientVersion.V_1_21_2)) {
            var40 = this.data.getActionProcessor().method_b893f4b949d0();
         } else {
            var40 = 0.6F;
         }

         var37 = (deltaY2 > var40);
      } else { var37 = false; }

      boolean var22 = var37;
      if (var22 && !var21) {
         this.fail((Long)xorValue3, ("deltaY=" + deltaY2));
      }
   }

   @Override
   public void handleBukkitEvent(long var1, Event event2) {
   }

   private static RuntimeException a(RuntimeException runtimeException) {
      return runtimeException;
   }
}
