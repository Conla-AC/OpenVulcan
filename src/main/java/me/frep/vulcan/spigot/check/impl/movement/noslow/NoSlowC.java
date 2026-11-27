package me.frep.vulcan.spigot.check.impl.movement.noslow;

import com.github.retrooper.packetevents.event.PacketEvent;
import me.frep.vulcan.spigot.util.PlayerUtil;
import me.frep.vulcan.spigot.check.AbstractCheck;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.data.PlayerData;
import me.frep.vulcan.spigot.exempt.type.ExemptType;
import org.bukkit.event.Event;

@CheckInfo(name = "No Slow", type = 'C', complexType = "Web", description = "Moving too quickly in a web.")
public class NoSlowC extends AbstractCheck {
   private static int Vulcan_a = 0;

   public NoSlowC(PlayerData playerData) {
      super(playerData);
   }

   @Override
   public void handlePacket(PacketEvent packetEvent, long xorInput) {
      long xorValue = xorInput ^ 117490626550657L;
      long xorValue2 = xorInput ^ 38413083474165L;
      long xorValue3 = xorInput ^ 75826602220648L;
      long xorValue4 = xorInput ^ 40146742852912L;

      if (!(this.isPositionEvent((Long)xorValue3, packetEvent))) { return; }

      double deltaXZ = this.data.getPositionProcessor().getDeltaXZ();

      final java.lang.Float var10004Arg2 = 0.09F;
      java.lang.Long var10004Arg1 = xorValue2;

      double baseSpeed = PlayerUtil.getBaseSpeed(this.data, var10004Arg1, var10004Arg2);

      boolean inWeb = this.data.getPositionProcessor().isInWeb();

      boolean var25 = this.isAnyExempt((Long)xorValue, new ExemptType[]{
            ExemptType.FLIGHT,
            ExemptType.CREATIVE,
            ExemptType.VELOCITY,
            ExemptType.TELEPORT,
            ExemptType.ENDER_PEARL,
            ExemptType.CHORUS_FRUIT,
            ExemptType.RIPTIDE,
            ExemptType.ELYTRA,
            ExemptType.GLIDING,
            ExemptType.DEPTH_STRIDER,
            ExemptType.SERVER_POSITION_FAST,
            ExemptType.ELYTRA,
            ExemptType.GLIDING,
            ExemptType.SWIMMING,
            ExemptType.TRAPDOOR
      });
      boolean var26 = inWeb && deltaXZ > baseSpeed;
      if ((!(var26) || var25)) {
         this.decayBuffer();
      } else { if (this.increaseBuffer() > this.MAX_BUFFER) {
            this.fail((Long)xorValue4, ("deltaXZ=" + deltaXZ + " max=" + baseSpeed));
         } }
   }

   @Override
   public void handleBukkitEvent(long var1, Event event2) {
   }

   public static void setNoSlowCControlState(int var0) {
      Vulcan_a = var0;
   }

   // Legacy entry retained for reflective and external callers.
   public static void method_ad33828a2e8a(int var0) {
      setNoSlowCControlState(var0);
   }

   public static int getNoSlowCControlState() {
      return Vulcan_a;
   }

   // Legacy entry retained for reflective and external callers.
   public static int method_d04863865125() {
      return getNoSlowCControlState();
   }

   public static int method_7af399c29964() {
      return 98;
   }

   private static RuntimeException a(RuntimeException runtimeException) {
      return runtimeException;
   }
}
