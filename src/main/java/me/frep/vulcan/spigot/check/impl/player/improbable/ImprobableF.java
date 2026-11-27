package me.frep.vulcan.spigot.check.impl.player.improbable;

import com.github.retrooper.packetevents.event.PacketEvent;
import me.frep.vulcan.spigot.check.AbstractCheck;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.config.Config;
import me.frep.vulcan.spigot.data.PlayerData;
import org.bukkit.event.Event;

@CheckInfo(name = "Improbable", type = 'F', complexType = "Scaffold", description = "Too many combined Scaffold violations.")
public class ImprobableF extends AbstractCheck {
   private long lastFlag;
   private static int Vulcan_d = 0;
   private static final String b = "scaffoldViolations=";

   public ImprobableF(PlayerData playerData) {
      super(playerData);
   }

   @Override
   public void handlePacket(PacketEvent packetEvent, long xorInput) {
      long xorValue = xorInput ^ 75826602220648L;
      long xorValue2 = xorInput ^ 40146742852912L;

      if (!(this.isPositionEvent((Long)xorValue, packetEvent))) { return; }

      int scaffoldViolations = this.data.getScaffoldViolations();
      if ((!(System.currentTimeMillis() - this.lastFlag >= 60000L) || !(scaffoldViolations > Config.IMPROBABLE_F_MAX_SCAFFOLD_VIOLATIONS))) { return; }

      this.fail((Long)xorValue2, ("scaffoldViolations=" + scaffoldViolations));
      this.lastFlag = System.currentTimeMillis();
   }

   @Override
   public void handleBukkitEvent(long var1, Event event2) {
   }

   public static void setImprobableFControlState(int var0) {
      Vulcan_d = var0;
   }

   // Legacy entry retained for reflective and external callers.
   public static void method_26abd8b7f7da(int var0) {
      setImprobableFControlState(var0);
   }

   public static int getImprobableFControlState() {
      return Vulcan_d;
   }

   // Legacy entry retained for reflective and external callers.
   public static int method_6b3f3421c1a0() {
      return getImprobableFControlState();
   }

   public static int method_ff01b8ba634f() {
      return 113;
   }

   private static RuntimeException a(RuntimeException runtimeException) {
      return runtimeException;
   }
}
