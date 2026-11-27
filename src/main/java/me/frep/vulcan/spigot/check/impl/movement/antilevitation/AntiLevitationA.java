package me.frep.vulcan.spigot.check.impl.movement.antilevitation;

import com.github.retrooper.packetevents.event.PacketEvent;
import me.frep.vulcan.spigot.util.ServerUtil;
import me.frep.vulcan.spigot.data.processor.ActionProcessor;
import me.frep.vulcan.spigot.check.AbstractCheck;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.data.PlayerData;
import me.frep.vulcan.spigot.exempt.type.ExemptType;
import org.bukkit.event.Event;

@CheckInfo(name = "Anti Levitation", type = 'A', complexType = "Ignore", description = "Ignored Levitation effect.")
public class AntiLevitationA extends AbstractCheck {
   private static int[] Vulcan_L = null;

   public AntiLevitationA(PlayerData playerData) {
      super(playerData);
   }

   @Override
   public void handlePacket(PacketEvent packetEvent, long xorInput) {
      long xorValue = xorInput ^ 117490626550657L;
      long xorValue2 = xorInput ^ 75826602220648L;
      long xorValue3 = xorInput ^ 40146742852912L;

      if (!(this.isPositionEvent((Long)xorValue2, packetEvent)) || this.isTeleporting()
         || ServerUtil.isLowerThan1_9() || this.data.getActionProcessor().getLevitationAmplifier() < 0) { return; }

      double deltaY = this.data.getPositionProcessor().getDeltaY();

      boolean mathematicallyOnGround = this.data.getPositionProcessor().isMathematicallyOnGround();

      boolean onGround = this.data.getPositionProcessor().isClientOnGround();

      boolean hasLevitation = this.data.getActionProcessor().isHasLevitation();

      boolean touchingAir = this.data.getPositionProcessor().isTouchingAir();
      boolean requiresCheck = hasLevitation && (onGround || deltaY < 0.0 || !touchingAir && mathematicallyOnGround);

      boolean exempt = this.isAnyExempt((Long)xorValue, new ExemptType[]{
            ExemptType.SCAFFOLDING,
            ExemptType.VOID,
            ExemptType.COLLIDING_VERTICALLY,
            ExemptType.TRAPDOOR,
            ExemptType.BED,
            ExemptType.SLIME,
            ExemptType.HONEY,
            ExemptType.VELOCITY,
            ExemptType.RIPTIDE,
            ExemptType.JOINED,
            ExemptType.SWIMMING,
            ExemptType.CHUNK,
            ExemptType.JOINED_CHUNK_LOAD,
            ExemptType.WEB,
            ExemptType.SLEEPING,
            ExemptType.DEATH,
            ExemptType.FROZEN,
            ExemptType.BLOCK_PLACE,
            ExemptType.BLOCK_BREAK,
            ExemptType.FULLY_STUCK,
            ExemptType.PARTIALLY_STUCK,
            ExemptType.WORLD_CHANGE,
            ExemptType.VEHICLE,
            ExemptType.BOAT,
            ExemptType.GLIDING,
            ExemptType.SLOW_FALLING,
            ExemptType.BUBBLE_COLUMN,
            ExemptType.SPECTATOR,
            ExemptType.DOLPHINS_GRACE,
            ExemptType.SHULKER_BOX,
            ExemptType.FENCE,
            ExemptType.FENCE_GATE,
            ExemptType.STAIRS
      })
      || this.data.getPositionProcessor().isExemptTeleport()
      || this.data.getPositionProcessor().isExemptClimbable()
      || this.data.getPositionProcessor().isExemptFlight()
      || this.data.getPositionProcessor().isExemptCreative()
      || this.data.getPositionProcessor().isExemptLiquid()
      || this.data.getPositionProcessor().isExemptElytra();

      if ((!(requiresCheck) || exempt)) {
         this.decayBuffer();
      } else { if (this.increaseBuffer() > this.MAX_BUFFER) {
            String var10001 = ("deltaY=" + deltaY + " onGround=" + onGround + " amplifier=");

            ActionProcessor actionProcessor = this.data.getActionProcessor();

            this.fail((Long)xorValue3, ((var10001 + actionProcessor.getLevitationAmplifier())));
         } }
   }

   @Override
   public void handleBukkitEvent(long var1, Event event2) {
   }

   public static void setAntiLevitationAControlState(int[] intArray) {
      Vulcan_L = intArray;
   }

   // Legacy entry retained for reflective and external callers.
   public static void method_f6f906d5bc13(int[] intArray) {
      setAntiLevitationAControlState(intArray);
   }

   public static int[] getAntiLevitationAControlState() {
      return Vulcan_L;
   }

   // Legacy entry retained for reflective and external callers.
   public static int[] method_0c70b799c340() {
      return getAntiLevitationAControlState();
   }

   private static RuntimeException a(RuntimeException runtimeException) {
      return runtimeException;
   }
}
