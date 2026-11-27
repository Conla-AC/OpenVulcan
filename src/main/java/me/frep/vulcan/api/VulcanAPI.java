package me.frep.vulcan.api;

import java.util.List;
import java.util.Map;
import java.util.Set;
import me.frep.vulcan.api.check.Check;
import me.frep.vulcan.api.data.IPlayerData;
import org.bukkit.entity.Player;

public interface VulcanAPI {
   void toggleAlerts(Player player);

   void toggleVerbose(Player player);

   IPlayerData getPlayerData(Player player);

   int getPing(Player player);

   double getKurtosis(Player player);

   int getTransactionPing(Player player);

   int getSensitivity(Player player);

   void executeBanWave();

   void setFrozen(Player player, boolean var2);

   double getCps(Player player);

   int getTotalViolations(Player player);

   boolean isFrozen(Player player);

   int getMovementViolations(Player player);

   int getPlayerViolations(Player player);

   int getCombatViolations(Player player);

   double getTps();

   String getServerVersion();

   Map getCheckData();

   int getJoinTicks(Player player);

   boolean hasAlertsEnabled(Player player);

   Check getCheck(Player player, String var2, char var3);

   String getVulcanVersion();

   boolean isCheckEnabled(String var1);

   int getTicks();

   List<me.frep.vulcan.api.check.Check> getChecks(Player player);

   Map<String, Boolean> getEnabledChecks();

   Map<String, Integer> getMaxViolations();

   Map<String, Integer> getAlertIntervals();

   Map<String, Integer> getMinimumViolationsToNotify();

   Map<String, java.util.List<String>> getPunishmentCommands();

   Map<String, Boolean> getPunishableChecks();

   Map<String, Boolean> getBroadcastPunishments();

   Map<String, Integer> getMaximumPings();

   Map<String, Double> getMinimumTps();

   Map<String, Integer> getMaxBuffers();

   Map<String, Double> getBufferDecays();

   Map<String, Double> getBufferMultiples();

   Map<String, Boolean> getHotbarShuffle();

   Map<String, Integer> getHotbarShuffleMinimums();

   Map<String, Integer> getHotbarShuffleIntervals();

   Map<String, Boolean> getRandomRotation();

   Map<String, Integer> getRandomRotationMinimums();

   Map<String, Integer> getRandomRotationIntervals();

   Set<String> getChecks();

   void flag(Player player, String var2, String var3, String var4);
}
