package me.frep.vulcan.spigot.check.impl.combat.killaura;

import com.github.retrooper.packetevents.event.PacketEvent;
import com.github.retrooper.packetevents.protocol.player.ClientVersion;
import me.frep.vulcan.spigot.util.PlayerUtil;
import me.frep.vulcan.spigot.check.AbstractCheck;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.data.PlayerData;
import me.frep.vulcan.spigot.exempt.type.ExemptType;
import org.bukkit.entity.Player;
import org.bukkit.event.Event;

@CheckInfo(name = "Kill Aura", type = 'B', complexType = "Acceleration", experimental = false, description = "Invalid acceleration.")
public class KillAuraB extends AbstractCheck {
   private static final String b = "a=";

   public KillAuraB(PlayerData playerData) {
      super(playerData);
   }

   @Override
   public void handlePacket(PacketEvent packetEvent, long xorInput) {
      long xorValue = xorInput ^ 117490626550657L;
      long xorValue2 = xorInput ^ 38413083474165L;
      long xorValue3 = xorInput ^ 75826602220648L;
      long xorValue4 = xorInput ^ 40146742852912L;
      KillAuraL.getKillAuraLControlState();

      if (!(this.isPositionEvent((Long)xorValue3, packetEvent)) || !(this.hitTicks() < 3)
         || this.data.getPlayer() == null) { return; }

      double deltaXZ = this.data.getPositionProcessor().getDeltaXZ();

      double acceleration2 = this.data.getPositionProcessor().getAcceleration();

      final java.lang.Float var10004Arg2 = 0.21F;
      java.lang.Long var10004Arg1 = xorValue2;

      float baseSpeed = PlayerUtil.getBaseSpeed(this.data, var10004Arg1, var10004Arg2);

      long delay = this.data.getClickProcessor().getDelay();

      boolean sprinting = this.data.getActionProcessor().isSprinting();

      boolean var66 = (this.data.getCombatProcessor().getTarget() != null) && ((this.data.getCombatProcessor().getTarget() instanceof Player));

      boolean var28 = var66;

      boolean olderThan = this.data.getUser().getClientVersion().isOlderThan(ClientVersion.V_1_9);

      boolean var30 = this.isAnyExempt((Long)xorValue, new ExemptType[]{ExemptType.SOUL_SAND});
      boolean var31 = acceleration2 < 0.0025 && sprinting && deltaXZ > baseSpeed && delay < 500L && var28 && olderThan;
      if ((!(var31) || var30)) {
         this.decayBuffer();
      } else { if (this.increaseBuffer() > this.MAX_BUFFER) {
            this.fail((Long)xorValue4, ("a=" + acceleration2));
         } }
   }

   @Override
   public void handleBukkitEvent(long var1, Event event2) {
   }

   private static RuntimeException a(RuntimeException runtimeException) {
      return runtimeException;
   }
}
