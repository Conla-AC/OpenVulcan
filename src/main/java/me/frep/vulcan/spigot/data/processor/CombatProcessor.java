package me.frep.vulcan.spigot.data.processor;

import com.github.retrooper.packetevents.wrapper.play.client.WrapperPlayClientInteractEntity;
import com.github.retrooper.packetevents.wrapper.play.client.WrapperPlayClientInteractEntity.InteractAction;
import com.github.retrooper.packetevents.wrapper.play.server.WrapperPlayServerEntityRelativeMove;
import com.github.retrooper.packetevents.wrapper.play.server.WrapperPlayServerEntityRelativeMoveAndRotation;
import io.github.retrooper.packetevents.util.SpigotReflectionUtil;
import java.lang.invoke.MethodHandles;
import me.frep.vulcan.spigot.PermutedKeyState;
import me.frep.vulcan.spigot.util.type.Pair;
import me.frep.vulcan.spigot.util.type.EvictingList;
import me.frep.vulcan.spigot.Vulcan;
import me.frep.vulcan.spigot.data.PlayerData;
import me.frep.vulcan.spigot.tick.TickManager;
import me.frep.vulcan.spigot.util.MathUtil;
import org.bukkit.Location;
import org.bukkit.World;
import org.bukkit.entity.Entity;
import org.bukkit.entity.ItemFrame;
import org.bukkit.entity.Player;
import org.bukkit.util.Vector;

public class CombatProcessor {
   private final PlayerData data;
   private int hitTicks = 100;
   private int lastTargetAttackTick;
   private int lastPlayerAttackDamage;
   private int lastItemFrame;
   private Entity target;
   private Player trackedPlayer;
   private Player lastTrackedPlayer;
   private double distance;
   private double complexDistance;
   private final EvictingList targetLocations = new EvictingList(20);
   private static boolean Vulcan__;
   private static final long a = PermutedKeyState.createTransform(-4249382937773183200L, 3489751580115167756L, MethodHandles.lookup().lookupClass()).advanceAndExtract(15273480979902L);

   public CombatProcessor(PlayerData playerData) {
      this.data = playerData;
   }

   public void handleUseEntity(WrapperPlayClientInteractEntity wrapperPlayClientInteractEntity, long var2) {
      long var9 = var2;
      var9 = a ^ var9;

      if (this.data.getPlayer() == null) { return; }

      Entity entity2 = SpigotReflectionUtil.getEntityById(this.data.getPlayer().getWorld(), wrapperPlayClientInteractEntity.getEntityId());
      if (entity2 instanceof ItemFrame) {
         TickManager tickManager = Vulcan.INSTANCE.getTickManager();

         this.lastItemFrame = tickManager.getTicks();
      }

      if (wrapperPlayClientInteractEntity.getAction() != InteractAction.ATTACK) { return; }

      this.target = entity2;
      if (this.target != null && this.data.getPlayer() != null) {
         this.distance = this.data.getPlayer().getLocation().toVector().setY(0).distance(this.target.getLocation().toVector().setY(0)) - 0.42;
      }

      if (SpigotReflectionUtil.getEntityById(this.data.getPlayer().getWorld(), wrapperPlayClientInteractEntity.getEntityId()) instanceof Player) {
         this.lastTrackedPlayer = this.trackedPlayer == null ? (Player)entity2 : this.trackedPlayer;
         this.trackedPlayer = (Player)entity2;
         if (this.trackedPlayer != this.lastTrackedPlayer) {
            this.targetLocations.clear();
         }
      }

      this.hitTicks = 0;
   }

   public void handleRelEntityMove(WrapperPlayServerEntityRelativeMove wrapperPlayServerEntityRelativeMove, long var2) {
      long var9 = var2;
      var9 = a ^ var9;
      if ((this.trackedPlayer == null || this.trackedPlayer.getEntityId() != wrapperPlayServerEntityRelativeMove.getEntityId())) { return; }

      PlayerData playerData = Vulcan.INSTANCE.getPlayerDataManager().getPlayerData((org.bukkit.entity.Player)(this.trackedPlayer));
      if (playerData == null || playerData.getPlayer() == null) {
         return;
      }

      int ticks = Vulcan.INSTANCE.getTickManager().getTicks();

      World world = playerData.getPlayer().getWorld();

      double var15 = playerData.getPositionProcessor().getX() - wrapperPlayServerEntityRelativeMove.getDeltaX();

      double var17 = playerData.getPositionProcessor().getY() - wrapperPlayServerEntityRelativeMove.getDeltaY();

      double var19 = playerData.getPositionProcessor().getZ() - wrapperPlayServerEntityRelativeMove.getDeltaZ();
      Location location = new Location(world, var15, var17, var19);
      this.targetLocations.add(new Pair(location, ticks));
   }

   public void method_59667dda3802(long var1, WrapperPlayServerEntityRelativeMoveAndRotation wrapperPlayServerEntityRelativeMoveAndRotation) {
      long var8 = var1;

      var8 = a ^ var8;
      if ((this.trackedPlayer == null || this.trackedPlayer.getEntityId() != wrapperPlayServerEntityRelativeMoveAndRotation.getEntityId())) { return; }

      PlayerData playerData = Vulcan.INSTANCE.getPlayerDataManager().getPlayerData((org.bukkit.entity.Player)(this.trackedPlayer));
      if (playerData == null || playerData.getPlayer() == null) {
         return;
      }

      int ticks = Vulcan.INSTANCE.getTickManager().getTicks();

      World world = playerData.getPlayer().getWorld();

      double var15 = playerData.getPositionProcessor().getX() - wrapperPlayServerEntityRelativeMoveAndRotation.getDeltaX();

      double var17 = playerData.getPositionProcessor().getY() - wrapperPlayServerEntityRelativeMoveAndRotation.getDeltaY();

      double var19 = playerData.getPositionProcessor().getZ() - wrapperPlayServerEntityRelativeMoveAndRotation.getDeltaZ();
      Location location = new Location(world, var15, var17, var19);
      this.targetLocations.add(new Pair(location, ticks));
   }

   // Readable facade preserves dispatch through the legacy virtual entry.
   public void handleRelEntityMoveAndRotation(long var1, WrapperPlayServerEntityRelativeMoveAndRotation wrapperPlayServerEntityRelativeMoveAndRotation) {
      method_59667dda3802(var1, wrapperPlayServerEntityRelativeMoveAndRotation);
   }

   public void handleServerPosition() {
      this.targetLocations.clear();
   }

   public void handleBukkitAttack() {
      TickManager tickManager = Vulcan.INSTANCE.getTickManager();

      this.lastTargetAttackTick = tickManager.getTicks();
   }

   public void handleBukkitAttackDamage() {
      TickManager tickManager = Vulcan.INSTANCE.getTickManager();

      this.lastPlayerAttackDamage = tickManager.getTicks();
   }

   public int getTicksSinceAttack() {
      return Vulcan.INSTANCE.getTickManager().getTicks() - this.lastTargetAttackTick;
   }

   public int getTicksSinceAttackDamage() {
      return Vulcan.INSTANCE.getTickManager().getTicks() - this.lastPlayerAttackDamage;
   }

   public void handleFlying(long var1) {
      long var7 = var1;
      var7 = a ^ var7;

      this.hitTicks++;
      if ((this.targetLocations.isEmpty() || this.trackedPlayer == null)) { return; }

      int ticks = Vulcan.INSTANCE.getTickManager().getTicks();

      int pingInTicks = MathUtil.getPingInTicks(this.data);

      double var12 = this.data.getPositionProcessor().getX();

      double var14 = this.data.getPositionProcessor().getZ();
      Vector vector = new Vector(var12, 0.0, var14);

      CombatProcessor combatProcessor = this.data.getCombatProcessor();

      this.complexDistance = combatProcessor.getTargetLocations().stream().filter(((java.util.function.Predicate<me.frep.vulcan.spigot.util.type.Pair>) (pair -> {
            return Math.abs(ticks - (Integer)pair.getY() - pingInTicks) < 3;
      }))).mapToDouble(((java.util.function.ToDoubleFunction<me.frep.vulcan.spigot.util.type.Pair>) (var1x -> {
            Vector vector2 = ((Location)var1x.getX()).toVector().setY(0);
            return vector.distance(vector2) - 0.52;
      }))).min().orElse(-1.0);
   }

   public PlayerData getData() {
      return this.data;
   }

   public int getHitTicks() {
      return this.hitTicks;
   }

   public int getLastTargetAttackTick() {
      return this.lastTargetAttackTick;
   }

   public int getLastPlayerAttackDamage() {
      return this.lastPlayerAttackDamage;
   }

   public int getLastItemFrame() {
      return this.lastItemFrame;
   }

   public Entity getTarget() {
      return this.target;
   }

   public Player getTrackedPlayer() {
      return this.trackedPlayer;
   }

   public Player getLastTrackedPlayer() {
      return this.lastTrackedPlayer;
   }

   public double getDistance() {
      return this.distance;
   }

   public double getComplexDistance() {
      return this.complexDistance;
   }

   public EvictingList getTargetLocations() {
      return this.targetLocations;
   }

   public static void setCombatProcessorControlState(boolean var0) {
      Vulcan__ = var0;
   }

   // Legacy entry retained for reflective and external callers.
   public static void method_396b89ddabd8(boolean var0) {
      setCombatProcessorControlState(var0);
   }

   public static boolean getCombatProcessorControlState() {
      return Vulcan__;
   }

   // Legacy entry retained for reflective and external callers.
   public static boolean method_433ff042dcdb() {
      return getCombatProcessorControlState();
   }

   public static boolean method_b1abe2185143() {
      return false;
   }

   private static RuntimeException a(RuntimeException runtimeException) {
      return runtimeException;
   }
}
