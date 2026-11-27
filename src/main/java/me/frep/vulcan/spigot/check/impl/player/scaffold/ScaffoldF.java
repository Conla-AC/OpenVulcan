package me.frep.vulcan.spigot.check.impl.player.scaffold;

import com.github.retrooper.packetevents.event.PacketEvent;
import com.github.retrooper.packetevents.wrapper.play.client.WrapperPlayClientEntityAction;
import com.github.retrooper.packetevents.wrapper.play.client.WrapperPlayClientEntityAction.Action;
import me.frep.vulcan.spigot.util.PlayerUtil;
import me.frep.vulcan.spigot.util.BlockUtil;
import me.frep.vulcan.spigot.check.AbstractCheck;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.data.PlayerData;
import me.frep.vulcan.spigot.exempt.type.ExemptType;
import org.bukkit.event.Event;
import org.bukkit.event.block.BlockPlaceEvent;

@CheckInfo(name = "Scaffold", type = 'F', complexType = "Packet", description = "Invalid rotations")
public class ScaffoldF extends AbstractCheck {
   private long lastPlace;
   private long delay;
   private long lastSneak;
   private long sneakDelay;
   private boolean bridging;
   private boolean sneak;

   public ScaffoldF(PlayerData playerData) {
      super(playerData);
   }

   @Override
   public void handlePacket(PacketEvent packetEvent, long xorInput) {
      long xorValue = xorInput ^ 63832412935191L;

      if (!(this.isEntityActionEvent((Long)xorValue, packetEvent))) { return; }

      WrapperPlayClientEntityAction entityActionWrapper = this.data.getEntityActionWrapper();
      if ((entityActionWrapper.getAction() != Action.START_SNEAKING && entityActionWrapper.getAction() != Action.STOP_SNEAKING)) { return; }

      this.sneakDelay = System.currentTimeMillis() - this.lastSneak;
      this.sneak = true;
      this.lastSneak = System.currentTimeMillis();
   }

   @Override
   public void handleBukkitEvent(long xorInput2, Event event2) {
      long xorValue2 = xorInput2 ^ 121939903802382L;
      long xorValue3 = xorInput2 ^ 42690055556986L;
      long xorValue4 = xorInput2 ^ 36006186289855L;
      long xorValue5 = xorInput2 ^ 85886579249036L;
      if (!(event2 instanceof BlockPlaceEvent)) { return; }

      BlockPlaceEvent blockPlaceEvent = (BlockPlaceEvent)event2;
      if (blockPlaceEvent.isCancelled()
         || BlockUtil.isScaffolding(blockPlaceEvent.getBlock().getType()) || !blockPlaceEvent.getBlock().getType().isSolid()) {
         return;
      }

      final java.lang.Long var28Arg1 = xorValue5;
      this.bridging = PlayerUtil.isBridging(blockPlaceEvent, var28Arg1);
      this.delay = System.currentTimeMillis() - this.lastPlace;
      this.lastPlace = System.currentTimeMillis();

      double deltaXZ = this.data.getPositionProcessor().getDeltaXZ();

      final java.lang.Float var10004Arg2 = 0.27F;
      java.lang.Long var10004Arg1 = xorValue3;

      double baseSpeed = PlayerUtil.getBaseSpeed(this.data, var10004Arg1, var10004Arg2);

      boolean var25 = this.isAnyExempt((Long)xorValue2, new ExemptType[]{ExemptType.LIQUID, ExemptType.FLIGHT, ExemptType.CREATIVE, ExemptType.VEHICLE});
      boolean var26 = this.sneak && this.bridging && deltaXZ > baseSpeed && this.delay < 400L;
      if ((!(var26) || var25)) {
         this.decayBuffer();
      } else { if (this.increaseBuffer() > this.MAX_BUFFER) {
            this.fail((Long)xorValue4, ("delay=" + this.delay + " delta=" + deltaXZ + " sd=" + this.sneakDelay));
         } }

      this.sneak = false;
   }

   private static RuntimeException a(RuntimeException runtimeException) {
      return runtimeException;
   }
}
