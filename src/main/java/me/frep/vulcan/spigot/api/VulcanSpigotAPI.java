package me.frep.vulcan.spigot.api;

import java.lang.invoke.MethodHandles;
import java.lang.reflect.Constructor;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;
import me.frep.vulcan.api.VulcanAPI;
import me.frep.vulcan.api.check.Check;
import me.frep.vulcan.api.data.IPlayerData;
import me.frep.vulcan.spigot.jday.JDay;
import me.frep.vulcan.spigot.util.PlayerUtil;
import me.frep.vulcan.spigot.util.ServerUtil;
import me.frep.vulcan.spigot.PermutedKeyState;
import me.frep.vulcan.spigot.Vulcan;
import me.frep.vulcan.spigot.check.AbstractCheck;
import me.frep.vulcan.spigot.check.manager.CheckManager;
import me.frep.vulcan.spigot.config.Config;
import me.frep.vulcan.spigot.data.PlayerData;
import org.bukkit.entity.Player;

public class VulcanSpigotAPI implements VulcanAPI {
   private static final long a = PermutedKeyState.createTransform(410790780230638906L, -1297581569777004728L, MethodHandles.lookup().lookupClass()).advanceAndExtract(114004960313213L);

   @Override
   public IPlayerData getPlayerData(Player player) {
      return Vulcan.INSTANCE.getPlayerDataManager().getPlayerData((org.bukkit.entity.Player)(player));
   }

   @Override
   public int getPing(Player player) {
      return PlayerUtil.getPing(player);
   }

   @Override
   public void executeBanWave() {
      JDay.executeBanWave();
   }

   @Override
   public boolean isFrozen(Player player) {
      return ((PlayerData)this.getPlayerData(player)).getPositionProcessor().isFrozen();
   }

   @Override
   public double getKurtosis(Player player) {
      return ((PlayerData)this.getPlayerData(player)).getClickProcessor().getKurtosis();
   }

   @Override
   public void setFrozen(Player player, boolean frozen) {
      PlayerData playerData = (PlayerData)this.getPlayerData(player);
      if (playerData != null) {
         playerData.getPositionProcessor().setFrozen((Boolean)frozen);
      }
   }

   @Override
   public int getSensitivity(Player player) {
      return ((PlayerData)this.getPlayerData(player)).getRotationProcessor().getSensitivity();
   }

   @Override
   public double getCps(Player player) {
      return ((PlayerData)this.getPlayerData(player)).getClickProcessor().getCps();
   }

   @Override
   public int getTransactionPing(Player player) {
      return (int)((PlayerData)this.getPlayerData(player)).getConfirmationProcessor().getConfirmationPing();
   }

   @Override
   public int getTotalViolations(Player player) {
      return this.getPlayerData(player).getTotalViolations();
   }

   @Override
   public int getCombatViolations(Player player) {
      return this.getPlayerData(player).getCombatViolations();
   }

   @Override
   public int getMovementViolations(Player player) {
      return this.getPlayerData(player).getMovementViolations();
   }

   @Override
   public int getPlayerViolations(Player player) {
      return this.getPlayerData(player).getPlayerViolations();
   }

   @Override
   public double getTps() {
      long xorValue = (a ^ 139400667234911L) ^ 122100195883584L;

      return ServerUtil.getTPS((Long)xorValue);
   }

   @Override
   public int getTicks() {
      return Vulcan.INSTANCE.getTickManager().getTicks();
   }

   @Override
   public int getJoinTicks(Player player) {
      return this.getPlayerData(player).getJoinTicks();
   }

   @Override
   public String getVulcanVersion() {
      return Vulcan.INSTANCE.getPlugin().getDescription().getVersion();
   }

   @Override
   public Check getCheck(Player player, String var2, char var3) {
      PlayerData playerData = Vulcan.INSTANCE.getPlayerDataManager().getPlayerData((org.bukkit.entity.Player)(player));
      if (playerData == null) {
         return null;
      }

      for (AbstractCheck abstractCheck : ((java.lang.Iterable<AbstractCheck>) (java.lang.Iterable<?>) playerData.getChecks())) {
         if (abstractCheck.getName().equals(var2) && Character.toString(abstractCheck.getType()).equals(Character.toString(var3))) {
            return abstractCheck;
         }
      }

      return null;
   }

   @Override
   public Map<String, me.frep.vulcan.spigot.check.data.CheckData> getCheckData() {
      return Config.CHECK_DATA;
   }

   @Override
   public boolean hasAlertsEnabled(Player player) {
      return Vulcan.INSTANCE.getAlertManager().getAlertsEnabled().contains(player);
   }

   @Override
   public boolean isCheckEnabled(String var1) {
      for (Constructor constructor : ((java.lang.Iterable<Constructor>) (java.lang.Iterable<?>) CheckManager.CONSTRUCTORS)) {
         if (constructor.getClass().getSimpleName().equalsIgnoreCase(var1)) {
            return true;
         }
      }

      return false;
   }

   @Override
   public String getServerVersion() {
      return ServerUtil.getServerVersion().toString();
   }

   @Override
   public Set<String> getChecks() {
      return Config.ENABLED_CHECKS.keySet();
   }

   @Override
   public Map<String, Boolean> getEnabledChecks() {
      return Config.ENABLED_CHECKS;
   }

   @Override
   public Map<String, Integer> getMaxViolations() {
      return Config.MAX_VIOLATIONS;
   }

   @Override
   public Map<String, Integer> getAlertIntervals() {
      return Config.ALERT_INTERVAL;
   }

   @Override
   public Map<String, Integer> getMinimumViolationsToNotify() {
      return Config.MINIMUM_VL_TO_NOTIFY;
   }

   @Override
   public Map<String, java.util.List<String>> getPunishmentCommands() {
      return Config.PUNISHMENT_COMMANDS;
   }

   @Override
   public Map<String, Boolean> getPunishableChecks() {
      return Config.PUNISHABLE;
   }

   @Override
   public Map<String, Boolean> getBroadcastPunishments() {
      return Config.BROADCAST_PUNISHMENT;
   }

   @Override
   public Map<String, Integer> getMaximumPings() {
      return Config.MAXIMUM_PING;
   }

   @Override
   public Map<String, Double> getMinimumTps() {
      return Config.MINIMUM_TPS;
   }

   @Override
   public Map<String, Integer> getMaxBuffers() {
      return Config.MAX_BUFFERS;
   }

   @Override
   public Map<String, Double> getBufferDecays() {
      return Config.BUFFER_DECAYS;
   }

   @Override
   public Map<String, Double> getBufferMultiples() {
      return Config.BUFFER_MULTIPLES;
   }

   @Override
   public Map<String, Boolean> getHotbarShuffle() {
      return Config.HOTBAR_SHUFFLE;
   }

   @Override
   public Map<String, Integer> getHotbarShuffleMinimums() {
      return Config.HOTBAR_SHUFFLE_MINIMUM;
   }

   @Override
   public Map<String, Integer> getHotbarShuffleIntervals() {
      return Config.HOTBAR_SHUFFLE_EVERY;
   }

   @Override
   public Map<String, Boolean> getRandomRotation() {
      return Config.RANDOM_ROTATION;
   }

   @Override
   public Map<String, Integer> getRandomRotationMinimums() {
      return Config.RANDOM_ROTATION_MINIMUM;
   }

   @Override
   public Map<String, Integer> getRandomRotationIntervals() {
      return Config.RANDOM_ROTATION_EVERY;
   }

   @Override
   public List<me.frep.vulcan.api.check.Check> getChecks(Player player) {
      return ((List) ((PlayerData)this.getPlayerData(player)).getChecks().stream().map(((java.util.function.Function<me.frep.vulcan.spigot.check.AbstractCheck, me.frep.vulcan.api.check.Check>) (abstractCheck -> (Check)abstractCheck))).collect(Collectors.toList()));
   }

   @Override
   public void toggleAlerts(Player player) {
      long xorValue2 = (a ^ 53297255839745L) ^ 22103842057815L;

      Vulcan.INSTANCE.getAlertManager().toggleAlerts(player, (Long)xorValue2);
   }

   @Override
   public void toggleVerbose(Player player) {
      long xorValue3 = (a ^ 133452045057695L) ^ 25565370139058L;

      Vulcan.INSTANCE.getAlertManager().toggleVerbose(player, (Long)xorValue3);
   }

   @Override
   public void flag(Player player, String var2, String var3, String var4) {
      long xorValue4 = (a ^ 29513320817781L) ^ 84072858246558L;

      Vulcan.INSTANCE.getAlertManager().handleApiAlert((Long)xorValue4, player, var2, var3, var4);
   }

   private static RuntimeException a(RuntimeException runtimeException) {
      return runtimeException;
   }
}
