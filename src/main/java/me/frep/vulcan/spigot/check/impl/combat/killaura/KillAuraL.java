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

@CheckInfo(name = "Kill Aura", type = 'L', complexType = "Strafe", experimental = true, description = "Impossible strafe.")
public class KillAuraL extends AbstractCheck {
   private static String[] Vulcan_V = new String[]{null, null, null};

   public KillAuraL(PlayerData playerData) {
      super(playerData);
   }

   @Override
   public void handlePacket(PacketEvent packetEvent, long xorInput) {
      long xorValue = xorInput ^ 117490626550657L;
      long xorValue2 = xorInput ^ 38413083474165L;
      long xorValue3 = xorInput ^ 75826602220648L;
      long xorValue4 = xorInput ^ 40146742852912L;
      getKillAuraLControlState();

      if (!(this.isPositionEvent((Long)xorValue3, packetEvent)) || !(this.hitTicks() < 3)
         || this.data.getPlayer() == null) { return; }

      double deltaXZ = this.data.getPositionProcessor().getDeltaXZ();

      double acceleration = this.data.getPositionProcessor().getAcceleration();

      final java.lang.Float var10004Arg2 = 0.275F;
      java.lang.Long var10004Arg1 = xorValue2;

      float baseSpeed = PlayerUtil.getBaseSpeed(this.data, var10004Arg1, var10004Arg2);

      long delay = this.data.getClickProcessor().getDelay();

      boolean sprinting = this.data.getActionProcessor().isSprinting();

      boolean var70 = (this.data.getCombatProcessor().getTarget() != null) && ((this.data.getCombatProcessor().getTarget() instanceof Player));

      boolean var28 = var70;
      boolean olderThan = this.data.getUser().getClientVersion().isOlderThan(ClientVersion.V_1_9);
      boolean var75 = !(this.data.getPlayer().getMaximumNoDamageTicks() >= 18) || ((var28) && ((((Player)this.data.getCombatProcessor().getTarget()).getMaximumNoDamageTicks() < 18)));

      boolean var30 = var75;

      boolean var31 = this.isAnyExempt((Long)xorValue, new ExemptType[]{ExemptType.SOUL_SAND});
      boolean var32 = acceleration < 0.0025 && !sprinting && deltaXZ > baseSpeed && delay < 500L && var28 && olderThan;
      if (((!(var32) || var31) || var30)) {
         this.decayBuffer();
      } else { if (this.increaseBuffer() > this.MAX_BUFFER) {
            this.fail((Long)xorValue4, ("d=" + deltaXZ + " a=" + acceleration + " s=" + delay));
         } }
   }

   @Override
   public void handleBukkitEvent(long var1, Event event2) {
   }

   public static void setKillAuraLControlState(String[] stringArray) {
      Vulcan_V = stringArray;
   }

   // Legacy entry retained for reflective and external callers.
   public static void method_bba8fbcacf95(String[] stringArray) {
      setKillAuraLControlState(stringArray);
   }

   public static String[] getKillAuraLControlState() {
      return Vulcan_V;
   }

   // Legacy entry retained for reflective and external callers.
   public static String[] method_6d6a5aad3dd2() {
      return getKillAuraLControlState();
   }

   private static RuntimeException a(RuntimeException runtimeException) {
      return runtimeException;
   }
}
