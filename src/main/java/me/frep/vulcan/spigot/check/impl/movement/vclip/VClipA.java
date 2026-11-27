package me.frep.vulcan.spigot.check.impl.movement.vclip;

import com.github.retrooper.packetevents.event.PacketEvent;
import me.frep.vulcan.spigot.util.value.Values;
import me.frep.vulcan.spigot.check.AbstractCheck;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.data.PlayerData;
import me.frep.vulcan.spigot.exempt.type.ExemptType;
import org.bukkit.event.Event;

@CheckInfo(name = "VClip", type = 'A', complexType = "Clip", description = "Large vertical movement.")
public class VClipA extends AbstractCheck {
   private static AbstractCheck[] Vulcan_I = new AbstractCheck[1];

   public VClipA(PlayerData playerData) {
      super(playerData);
   }

   @Override
   public void handlePacket(PacketEvent packetEvent, long xorInput) {
      long xorValue = xorInput ^ 117490626550657L;
      long xorValue2 = xorInput ^ 75826602220648L;
      long xorValue3 = xorInput ^ 40146742852912L;
      getVClipAControlState();

      if ((!(this.isPositionEvent((Long)xorValue2, packetEvent)) || this.isTeleporting()) || this.fuckedPosition()
         || this.data.getActionProcessor().getTicksExisted() < 30) { return; }

      int clientAirTicks = this.data.getPositionProcessor().getClientAirTicks();

      double deltaY = this.data.getPositionProcessor().getDeltaY();

      if (this.data.getActionProcessor().method_a266db105403() > 0.1 || !(clientAirTicks < 5) || !(clientAirTicks > 0)) {
         return;
      }

      double var21 = (Double)Values.JUMP_MOTION_DOWN.get(clientAirTicks);
      double var23 = Math.abs(deltaY - var21);

      boolean var25 = this.data.getVelocityProcessor().getSinceVelocityTicks() < 50;

      boolean var26 = this.data.getActionProcessor().getSinceDamageTicks() < 20;

      boolean var27 = this.isAnyExempt((Long)xorValue, new ExemptType[]{
            ExemptType.VELOCITY,
            ExemptType.JOINED,
            ExemptType.TELEPORT,
            ExemptType.LIQUID,
            ExemptType.CLIMBABLE,
            ExemptType.GLIDING,
            ExemptType.RIPTIDE,
            ExemptType.COLLIDING_VERTICALLY,
            ExemptType.HOPPER,
            ExemptType.SLIME,
            ExemptType.SCAFFOLDING,
            ExemptType.BOAT,
            ExemptType.TRAPDOOR,
            ExemptType.STAIRS,
            ExemptType.SHULKER,
            ExemptType.FLIGHT,
            ExemptType.CREATIVE,
            ExemptType.SLAB,
            ExemptType.ILLEGAL_BLOCK,
            ExemptType.TELEPORT,
            ExemptType.FENCE,
            ExemptType.JUMP_BOOST,
            ExemptType.HONEY,
            ExemptType.FISHING_ROD,
            ExemptType.WEB,
            ExemptType.FULLY_STUCK,
            ExemptType.SHULKER_BOX,
            ExemptType.ELYTRA,
            ExemptType.VEHICLE,
            ExemptType.BED,
            ExemptType.BLOCK_PLACE,
            ExemptType.SLEEPING,
            ExemptType.CANCELLED_BREAK,
            ExemptType.ANVIL,
            ExemptType.PISTON,
            ExemptType.TURTLE_EGG,
            ExemptType.DOOR,
            ExemptType.DEATH,
            ExemptType.PARTIALLY_STUCK,
            ExemptType.WALL,
            ExemptType.PLACED_WEB,
            ExemptType.ENDER_PEARL,
            ExemptType.LEVITATION,
            ExemptType.BUBBLE_COLUMN,
            ExemptType.FROZEN,
            ExemptType.BLOCK_BREAK,
            ExemptType.SWEET_BERRIES,
            ExemptType.EMPTIED_BUCKET,
            ExemptType.FARMLAND,
            ExemptType.LENIENT_SCAFFOLDING,
            ExemptType.ATTACK_DAMAGE,
            ExemptType.SEAGRASS,
            ExemptType.DRIPSTONE,
            ExemptType.WATERLOGGED,
            ExemptType.CHEST,
            ExemptType.SOUL_SAND,
            ExemptType.GLITCHED_BLOCKS_ABOVE,
            ExemptType.POWDER_SNOW
      });
      if (!var25 && !var26 && !var27 && deltaY < 0.0 && var23 > 0.75) {
         this.fail((Long)xorValue3, ("deltaY=" + deltaY + " ticks=" + clientAirTicks));
      }
   }

   @Override
   public void handleBukkitEvent(long var1, Event event2) {
   }

   public static void setVClipAControlState(AbstractCheck[] abstractCheckArray) {
      Vulcan_I = abstractCheckArray;
   }

   // Legacy entry retained for reflective and external callers.
   public static void method_034d40e4dc70(AbstractCheck[] abstractCheckArray) {
      setVClipAControlState(abstractCheckArray);
   }

   public static AbstractCheck[] getVClipAControlState() {
      return Vulcan_I;
   }

   // Legacy entry retained for reflective and external callers.
   public static AbstractCheck[] method_73755fdb1825() {
      return getVClipAControlState();
   }

   private static RuntimeException a(RuntimeException runtimeException) {
      return runtimeException;
   }
}
