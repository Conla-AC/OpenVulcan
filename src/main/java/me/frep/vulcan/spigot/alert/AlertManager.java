package me.frep.vulcan.spigot.alert;

import com.google.common.io.ByteArrayDataOutput;
import com.google.common.io.ByteStreams;
import java.awt.Color;
import java.text.DecimalFormat;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import me.clip.placeholderapi.PlaceholderAPI;
import me.frep.vulcan.api.event.VulcanDisableAlertsEvent;
import me.frep.vulcan.api.event.VulcanEnableAlertsEvent;
import me.frep.vulcan.api.event.VulcanFlagEvent;
import me.frep.vulcan.api.event.VulcanPostFlagEvent;
import me.frep.vulcan.spigot.jday.JDay;
import me.frep.vulcan.spigot.util.PlayerUtil;
import me.frep.vulcan.spigot.util.LogUtil;
import me.frep.vulcan.spigot.util.ServerUtil;
import me.frep.vulcan.spigot.data.processor.PositionProcessor;
import me.frep.vulcan.spigot.util.ColorUtil;
import me.frep.vulcan.spigot.util.discord.DiscordWebhook$EmbedObject;
import me.frep.vulcan.spigot.data.processor.ConnectionProcessor;
import me.frep.vulcan.spigot.util.discord.DiscordWebhook;
import me.frep.vulcan.spigot.SchedulerUtil;
import me.frep.vulcan.spigot.Vulcan;
import me.frep.vulcan.spigot.check.AbstractCheck;
import me.frep.vulcan.spigot.config.Config;
import me.frep.vulcan.spigot.data.PlayerData;
import me.frep.vulcan.spigot.data.processor.CombatProcessor;
import me.frep.vulcan.spigot.util.MathUtil;
import net.md_5.bungee.api.chat.ClickEvent;
import net.md_5.bungee.api.chat.ComponentBuilder;
import net.md_5.bungee.api.chat.HoverEvent;
import net.md_5.bungee.api.chat.TextComponent;
import net.md_5.bungee.api.chat.ClickEvent.Action;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.geysermc.floodgate.FloodgateAPI;
import org.geysermc.floodgate.api.FloodgateApi;

public class AlertManager {
   private final Set<Player> alertsEnabled = new HashSet<>();
   private final Set<Player> verboseEnabled = new HashSet<>();
   private final DecimalFormat format = new DecimalFormat("##.##");
   private static boolean Vulcan__ = false;
   private static final long a = 82558134998778L;
   private static final String[] b = new String[]{
      "player",
      ", ",
      "%severity%",
      "#VULCAN#",
      "%z%",
      "%uuid%",
      "%category%",
      "Information",
      "None",
      "%total-violations%",
      "%x%",
      "vivecraft",
      "%player%",
      "%combat-violations%",
      "vivecraft",
      "%opponennt%",
      "%check%",
      "vulcan:bungee",
      "%z%",
      "%client-version%",
      "%x%",
      "Client Version",
      "00000",
      "%check%",
      ", ",
      "movement",
      "autoclicker",
      "timer",
      "%version%",
      "Server Name",
      "timer",
      "%opponent%",
      "%player-violations%",
      "%category%",
      "%ping%",
      "%tps%",
      "None",
      "%opponent%",
      "%info%",
      "%world%",
      "vulcan.bypass.",
      "%y%",
      "%max-vl%",
      "%complex-type%",
      "%version%",
      "%name%",
      "%type%",
      "Client Brand",
      "%info%",
      "%world%",
      "%client-version%",
      "%server-name%",
      "%client-brand%",
      "%total-violations%",
      "%y%",
      "#VULCAN#",
      "##.##",
      "alert",
      "%description%",
      "00000",
      "%movement-violations%",
      "%combat-violations%",
      "Location",
      "%description%",
      "movement",
      "%uuid%",
      "geyser",
      "%movement-violations%",
      "autoclicker",
      "%server-name%",
      "%vl%",
      "%cps%",
      "%opponennt%",
      "%client-brand%",
      "%max-vl%",
      "%cps%",
      "%vl%",
      "Ping | TPS",
      "Description",
      "combat",
      "%severity",
      "%complex-type%",
      "%player-violations%",
      "geyser",
      "%player%",
      "scaffold",
      "%dev%",
      "ms | ",
      "%ping%",
      "%type%",
      "%tps%",
      "%dev%",
      "insert-url-here"
   };

   public void toggleAlerts(Player player, long var2) {
      long var9 = var2;
      var9 = a ^ var9;
      long xorValue = var9 ^ 18977272745631L;
      int var11 = (int)((var9 ^ 18977272745631L) >>> 32);
      int var12 = (int)(xorValue << 32 >>> 48);
      int var13 = (int)(xorValue << 48 >>> 48);
      if (this.alertsEnabled.contains(player)) {
         this.alertsEnabled.remove(player);
         short var10002 = (short)var12;

         final java.lang.String alertS_DISABLED = Config.ALERTS_DISABLED;
         final java.lang.Integer var10006Arg3 = Integer.valueOf((short)var13);
         java.lang.Integer var10006Arg1 = Integer.valueOf(var10002);
         java.lang.Integer var10006Arg0 = var11;

         player.sendMessage(ColorUtil.translate(var10006Arg0, var10006Arg1, alertS_DISABLED, var10006Arg3));
         if (Config.ENABLE_API) {
            VulcanDisableAlertsEvent vulcanDisableAlertsEvent = new VulcanDisableAlertsEvent(player);

            if (ServerUtil.isHigherThan1_13()) {
               SchedulerUtil.runTask((Runnable)(((java.lang.Runnable) (() -> Bukkit.getPluginManager().callEvent(vulcanDisableAlertsEvent)))));
            } else {
               Bukkit.getPluginManager().callEvent(vulcanDisableAlertsEvent);
            }
         }
      } else {
         this.alertsEnabled.add(player);
         short var24 = (short)var12;

         final java.lang.String alertS_ENABLED = Config.ALERTS_ENABLED;
         final java.lang.Integer var25Arg3 = Integer.valueOf((short)var13);
         java.lang.Integer var25Arg1 = Integer.valueOf(var24);
         java.lang.Integer var25Arg0 = var11;

         player.sendMessage(ColorUtil.translate(var25Arg0, var25Arg1, alertS_ENABLED, var25Arg3));
         if (Config.ENABLE_API) {
            VulcanEnableAlertsEvent vulcanEnableAlertsEvent = new VulcanEnableAlertsEvent(player);

            if (ServerUtil.isHigherThan1_13()) {
               SchedulerUtil.runTask((Runnable)(((java.lang.Runnable) (() -> Bukkit.getPluginManager().callEvent(vulcanEnableAlertsEvent)))));
            } else {
               Bukkit.getPluginManager().callEvent(vulcanEnableAlertsEvent);
            }
         }
      }
   }

   public void toggleVerbose(Player player, long var2) {
      long var8 = var2;
      var8 = a ^ var8;
      long xorValue2 = var8 ^ 100325827405796L;
      int var11 = (int)((var8 ^ 100325827405796L) >>> 32);
      int var12 = (int)(xorValue2 << 32 >>> 48);
      int var13 = (int)(xorValue2 << 48 >>> 48);
      if (this.verboseEnabled.contains(player)) {
         this.verboseEnabled.remove(player);
         short var10002 = (short)var12;

         final java.lang.String verbosE_DISABLED = Config.VERBOSE_DISABLED;
         final java.lang.Integer var10006Arg3_ = Integer.valueOf((short)var13);
         java.lang.Integer var10006Arg1_ = Integer.valueOf(var10002);
         java.lang.Integer var10006Arg0_ = var11;

         player.sendMessage(ColorUtil.translate(var10006Arg0_, var10006Arg1_, verbosE_DISABLED, var10006Arg3_));
      } else {
         this.verboseEnabled.add(player);
         short var17 = (short)var12;

         final java.lang.String verbosE_ENABLED = Config.VERBOSE_ENABLED;
         final java.lang.Integer var18Arg3 = Integer.valueOf((short)var13);
         java.lang.Integer var18Arg1 = Integer.valueOf(var17);
         java.lang.Integer var18Arg0 = var11;

         player.sendMessage(ColorUtil.translate(var18Arg0, var18Arg1, verbosE_ENABLED, var18Arg3));
      }
   }

   public void handleAlert(AbstractCheck abstractCheck, long var2, PlayerData playerData, String var5) {
      AbstractCheck abstractCheck2 = abstractCheck;
      long var11 = var2;
      PlayerData playerData2 = playerData;
      String var13 = var5;
      var11 = a ^ var11;
      long xorValue3 = var11 ^ 4658959019423L;
      long xorValue4 = var11 ^ 51258601035624L;
      long xorValue5 = var11 ^ 100377479738675L;
      long xorValue6 = var11 ^ 74086071759177L;
      long xorValue7 = var11 ^ 30202694699896L;
      long xorValue8 = var11 ^ 31283056177157L;
      long xorValue9 = var11 ^ 87642442216712L;
      long xorValue10 = var11 ^ 91728510526646L;
      long xorValue11 = var11 ^ 49008630368101L;
      int var31 = (int)((var11 ^ 49008630368101L) >>> 32);
      int var32 = (int)(xorValue11 << 32 >>> 48);
      int var33 = (int)(xorValue11 << 48 >>> 48);
      Map map = Config.ENABLED_CHECKS;

      { if ((!((Boolean)map.get(abstractCheck2.getCheckKeyPacked())) || !(System.currentTimeMillis() - playerData2.getLastPunishment() >= Config.PUNISHMENT_DELAY))) { return; }
         {
            if ((playerData2.getPlayer() != null) && (!playerData2.getPlayer().isOnline())
               || (Config.IGNORE_FLOODGATE && Vulcan.INSTANCE.isFloodgate1()) && FloodgateAPI.isBedrockPlayer(playerData2.getPlayer())
               || (Config.IGNORE_FLOODGATE && Vulcan.INSTANCE.isFloodgate2()) && FloodgateApi.getInstance().isFloodgatePlayer(playerData2.getPlayer().getUniqueId())) {
               return;
            }

            double tps2 = ServerUtil.getTPS((Long)xorValue6);
            Map<String, Double> minimuM_TPS = Config.MINIMUM_TPS;

            if (!(tps2 < (Double)minimuM_TPS.get(abstractCheck2.getCheckKeyPacked()))) {
               int ping2 = PlayerUtil.getPing(playerData2.getPlayer());
               Map<String, Integer> maximuM_PING = Config.MAXIMUM_PING;

               if ((ping2 <= (Integer)maximuM_PING.get(abstractCheck2.getCheckKeyPacked())) && (!Config.IGNORE_VIVECRAFT || !playerData2.getClientBrand().toLowerCase().contains("vivecraft"))) {
                  Player player = playerData2.getPlayer();
                  StringBuilder stringBuilder = new StringBuilder();

                  StringBuilder stringBuilder2 = stringBuilder.append("vulcan.bypass.");

                  if (!player.hasPermission(stringBuilder2.append(abstractCheck2.getCheckKeyPacked().toLowerCase()).toString())) {
                     if (Config.IGNORE_FLOODGATE && Vulcan.INSTANCE.isFloodgate1()
                        && FloodgateAPI.isBedrockPlayer(playerData2.getPlayer())
                        || Config.IGNORE_FLOODGATE && Vulcan.INSTANCE.isFloodgate2()
                        && FloodgateApi.getInstance().isFloodgatePlayer(playerData2.getPlayer().getUniqueId())) {
                        return;
                     }

                     if (!Config.IGNORE_GEYSER_CLIENT_BRAND || !playerData2.getClientBrand().toLowerCase().contains("geyser")) {
                        if (Config.IGNORE_GEYSER_UUIDS && playerData2.getPlayer().getUniqueId().toString().startsWith("00000")
                           || Config.IGNORE_GEYSER_PREFIXES && playerData2.getUsername().startsWith(Config.IGNORE_GEYSER_PREFIX)) {
                           return;
                        }

                        if (Config.ENABLE_API) {
                           VulcanFlagEvent vulcanFlagEvent = new VulcanFlagEvent(playerData2.getPlayer(), abstractCheck2, var13);
                           Bukkit.getPluginManager().callEvent(vulcanFlagEvent);
                           if (vulcanFlagEvent.isCancelled()) {
                              return;
                           }
                        }

                        String category = abstractCheck2.getCategory();

                        if (category.equals("movement")) {
                           playerData2.getPositionProcessor().setSinceFlagTicks((Integer)0);
                        }

                        abstractCheck2.setVl(abstractCheck2.getVl() + 1);
                        int vl = abstractCheck2.getVl();
                        if (!abstractCheck2.isExperimental()) {
                           if (!abstractCheck2.getName().equalsIgnoreCase("timer")) {
                              playerData2.setTotalViolations((Integer)(playerData2.getTotalViolations() + 1));
                           }

                           String name2 = abstractCheck2.getName();

                           if (name2.equalsIgnoreCase("timer")) {
                              playerData2.setTimerViolations((Integer)(playerData2.getTimerViolations() + 1));
                           }

                           String name3 = abstractCheck2.getName();

                           if (name3.equalsIgnoreCase("autoclicker")) {
                              playerData2.setAutoClickerViolations((Integer)(playerData2.getAutoClickerViolations() + 1));
                           }

                           if (abstractCheck2.getName().equalsIgnoreCase("scaffold")) {
                              playerData2.setScaffoldViolations((Integer)(playerData2.getScaffoldViolations() + 1));
                           }

                           switch (abstractCheck2.getCategory()) {
                              case "combat":
                              if (!abstractCheck2.getName().equalsIgnoreCase("autoclicker")) {
                                 playerData2.setCombatViolations((Integer)(playerData2.getCombatViolations() + 1));
                              }
                              break;
                              case "movement":
                              final java.lang.Integer movementViolations = playerData2.getMovementViolations() + 1;
                              playerData2.setMovementViolations(movementViolations);
                              break;
                              case "player":
                              if (!abstractCheck2.getName().equalsIgnoreCase("timer")) {
                                 playerData2.setPlayerViolations((Integer)(playerData2.getPlayerViolations() + 1));
                              }
                           }
                        }

                        map = Config.ALERT_INTERVAL;

                        int var180 = (Integer)map.get(abstractCheck2.getCheckKeyPacked());
                        map = Config.MINIMUM_VL_TO_NOTIFY;

                        int var181 = (Integer)map.get(abstractCheck2.getCheckKeyPacked());
                        int totalViolations = playerData2.getTotalViolations();
                        map = Config.MAX_VIOLATIONS;

                        int var39 = (Integer)map.get(abstractCheck2.getCheckKeyPacked());
                        if (vl % var180 == 0 && vl >= var181) {
                           if (Config.LOG_FILE_ENABLED) {
                              Vulcan.INSTANCE.getLogExecutor().execute(((java.lang.Runnable) (() -> {
                                    long var5x = 0x21A1EFD30F73L;

                                    LogUtil.logAlert(abstractCheck2, (Long)var5x, playerData2, var13);
                              })));
                           }

                           String username = playerData2.getUsername();
                           final java.lang.Long var97Arg0 = xorValue9;
                           String var41 = abstractCheck2.getCheckInfo(var97Arg0).description();
                           final java.lang.Long var98Arg0 = xorValue9;
                           String var42 = abstractCheck2.getCheckInfo(var98Arg0).name();

                           String var43 = MathUtil.trim((Double)playerData2.getPositionProcessor().getX());

                           String var44 = MathUtil.trim((Double)playerData2.getPositionProcessor().getY());

                           String var45 = MathUtil.trim((Double)playerData2.getPositionProcessor().getZ());

                           String name4 = playerData2.getPlayer().getWorld().getName();

                           String var47 = Integer.toString(PlayerUtil.getPing(playerData2.getPlayer()));
                           final java.lang.Long var111Arg0 = xorValue6;

                           String var48 = MathUtil.trim((Double)ServerUtil.getTPS(var111Arg0));
                           String var49 = Integer.toString(abstractCheck2.getVl());
                           String var50 = Integer.toString(playerData2.getTotalViolations());
                           String var51 = Integer.toString(var39);

                           String releaseName = playerData2.getClientVersion().getReleaseName();

                           String var53 = MathUtil.trim((Double)playerData2.getClickProcessor().getCps());
                           final java.lang.Long var117Arg0 = xorValue9;
                           String var210;
                           if (abstractCheck2.getCheckInfo(var117Arg0).experimental()) {
                              short var233 = (short)var32;
                              java.lang.Integer var10005Arg0 = null;
                              java.lang.Integer var10005Arg1 = null;
                              final java.lang.String experimentaL_SYMBOL = Config.EXPERIMENTAL_SYMBOL;
                              final java.lang.Integer var10005Arg3 = Integer.valueOf((short)var33);
                              var10005Arg1 = Integer.valueOf(var233);
                              var10005Arg0 = var31;

                              var210 = ColorUtil.translate(
                                 var10005Arg0, var10005Arg1, experimentaL_SYMBOL, var10005Arg3
                              );
                           } else {
                              var210 = "";
                           }

                           String var54 = var210;
                           byte var55 = 1;
                           if (Config.PER_CHECK_SEVERITY) {
                              if (vl >= Config.ALERTS_SEVERITY_2) {
                                 var55 = 2;
                              }

                              if (vl >= Config.ALERTS_SEVERITY_3) {
                                 var55 = 3;
                              }

                              if (vl >= Config.ALERTS_SEVERITY_4) {
                                 var55 = 4;
                              }

                              if (vl >= Config.ALERTS_SEVERITY_5) {
                                 var55 = 5;
                              }

                              if (vl >= Config.ALERTS_SEVERITY_6) {
                                 var55 = 6;
                              }

                              if (vl >= Config.ALERTS_SEVERITY_7) {
                                 var55 = 7;
                              }

                              if (vl >= Config.ALERTS_SEVERITY_8) {
                                 var55 = 8;
                              }

                              if (vl >= Config.ALERTS_SEVERITY_9) {
                                 var55 = 9;
                              }

                              if (vl >= Config.ALERTS_SEVERITY_10) {
                                 var55 = 10;
                              }
                           } else {
                              if (totalViolations >= Config.ALERTS_SEVERITY_2) {
                                 var55 = 2;
                              }

                              if (totalViolations >= Config.ALERTS_SEVERITY_3) {
                                 var55 = 3;
                              }

                              if (totalViolations >= Config.ALERTS_SEVERITY_4) {
                                 var55 = 4;
                              }

                              if (totalViolations >= Config.ALERTS_SEVERITY_5) {
                                 var55 = 5;
                              }

                              if (totalViolations >= Config.ALERTS_SEVERITY_6) {
                                 var55 = 6;
                              }

                              if (totalViolations >= Config.ALERTS_SEVERITY_7) {
                                 var55 = 7;
                              }

                              if (totalViolations >= Config.ALERTS_SEVERITY_8) {
                                 var55 = 8;
                              }

                              if (totalViolations >= Config.ALERTS_SEVERITY_9) {
                                 var55 = 9;
                              }

                              if (totalViolations >= Config.ALERTS_SEVERITY_10) {
                                 var55 = 10;
                              }
                           }

                           byte var56 = var55;

                           Player player2 = playerData2.getPlayer();
                           String var10002 = ("" + abstractCheck2.getDisplayName() + "#VULCAN#" + abstractCheck2.getDisplayType() + "#VULCAN#" + var49 + "#VULCAN#" + username + "#VULCAN#" + var51 + "#VULCAN#" + releaseName + "#VULCAN#" + var48 + "#VULCAN#" + var47 + "#VULCAN#" + var41 + "#VULCAN#" + var13 + "#VULCAN#" + var54 + "#VULCAN#");
                           java.lang.Long var10007Slot0 = null;
                           java.lang.Integer var10007Slot1 = Integer.valueOf(var56);
                           var10007Slot0 = xorValue4;

                           this.sendPluginMessage(player2, (Long)xorValue7, (((var10002 + this.getSeverity(var10007Slot0, var10007Slot1)))));
                           if (Config.ALERTS_TO_CONSOLE && (!Config.IGNORE_ALERTS_OVER_MAX_VIOLATIONS || vl <= var39 + Config.IGNORE_ALERTS_OVER_MAX_VIOLATIONS_AMOUNT)) {
                              short var235 = (short)var32;
                              java.lang.Integer var267Arg0 = null;
                              java.lang.Integer var267Arg1 = null;
                              final java.lang.String alertS_CONSOLE_FORMAT = Config.ALERTS_CONSOLE_FORMAT;
                              final java.lang.Integer var267Arg3 = Integer.valueOf((short)var33);
                              var267Arg1 = Integer.valueOf(var235);
                              var267Arg0 = var31;

                              String var211 = ColorUtil.translate(
                                 var267Arg0, var267Arg1, alertS_CONSOLE_FORMAT, var267Arg3
                              )
                              .replace("%player%", username)
                              .replaceAll("%max-vl%", var51)
                              .replaceAll("%check%", var42)
                              .replaceAll("%info%", var13)
                              .replaceAll("%server-name%", Config.SERVER_NAME)
                              .replaceAll("%cps%", var53);
                              final java.lang.String var123Arg0 = abstractCheck2.getCategory().toLowerCase();
                              final java.lang.Long var123Arg1 = xorValue8;
                              String var212 = var211.replaceAll("%category%", LogUtil.capitalize(var123Arg0, var123Arg1));
                              final java.lang.Long var124Arg0 = xorValue9;

                              String var214 = var212.replaceAll("%complex-type%", abstractCheck2.getCheckInfo(var124Arg0).complexType())
                              .replaceAll("%client-brand%", playerData2.getClientBrand())
                              .replaceAll("%x%", var43)
                              .replaceAll("%y%", var44).replaceAll("%uuid%", playerData2.getPlayer().getUniqueId().toString());

                              CombatProcessor combatProcessor = playerData2.getCombatProcessor();

                              String var240;
                              if (combatProcessor.getTrackedPlayer() == null) {
                                 var240 = "None";
                              } else {
                                 var240 = playerData2.getCombatProcessor().getTrackedPlayer().getName();
                              }

                              String var215 = var214.replaceAll("%opponennt%", var240)
                              .replaceAll("%z%", var45)
                              .replaceAll("%world%", name4)
                              .replaceAll("%total-violations%", var50)
                              .replaceAll("%ping%", var47)
                              .replaceAll("%description%", var41)
                              .replaceAll("%tps%", var48)
                              .replaceAll("%version%", releaseName);
                              final java.lang.Long var130Arg0 = xorValue9;
                              String var242;
                              if (abstractCheck2.getCheckInfo(var130Arg0).experimental()) {
                                 short var10003 = (short)var32;
                                 java.lang.Integer var10007Slot0_ = null;
                                 java.lang.Integer var10007Slot1_ = null;
                                 java.lang.String experimentaL_SYMBOL2 = Config.EXPERIMENTAL_SYMBOL;
                                 java.lang.Integer var10007Slot3 = Integer.valueOf((short)var33);
                                 var10007Slot1_ = Integer.valueOf(var10003);
                                 var10007Slot0_ = var31;

                                 var242 = ColorUtil.translate(
                                    var10007Slot0_, var10007Slot1_, experimentaL_SYMBOL2, var10007Slot3
                                 );
                              } else {
                                 var242 = "";
                              }

                              String var216 = var215.replaceAll("%dev%", var242);

                              String var217 = var216.replaceAll("%vl%", var49);
                              final java.lang.Long var132Arg0 = xorValue9;

                              ServerUtil.log(var217.replaceAll("%type%", Character.toString(abstractCheck2.getCheckInfo(var132Arg0).type())), (Long)xorValue3);
                           }

                           if (!this.alertsEnabled.isEmpty() && (!Config.IGNORE_ALERTS_OVER_MAX_VIOLATIONS || vl <= var39 + Config.IGNORE_ALERTS_OVER_MAX_VIOLATIONS_AMOUNT)) {
                              short var236 = (short)var32;
                              java.lang.Integer var268Slot0 = null;
                              java.lang.Integer var268Slot1 = null;
                              java.lang.String alertS_FORMAT = Config.ALERTS_FORMAT;
                              java.lang.Integer var268Slot3 = Integer.valueOf((short)var33);
                              var268Slot1 = Integer.valueOf(var236);
                              var268Slot0 = var31;

                              String var57 = ColorUtil.translate(
                                 var268Slot0, var268Slot1, alertS_FORMAT, var268Slot3
                              );
                              if (Vulcan.INSTANCE.isPlaceHolderAPI()) {
                                 var57 = PlaceholderAPI.setPlaceholders(playerData2.getPlayer(), var57);
                              }

                              short var258 = (short)var32;
                              java.lang.Integer var10007Slot0__ = null;
                              java.lang.Integer var10007Slot1__ = null;
                              java.lang.String var10007Slot2_ = var57;
                              java.lang.Integer var10007Slot3_ = Integer.valueOf((short)var33);
                              var10007Slot1__ = Integer.valueOf(var258);
                              var10007Slot0__ = var31;

                              String var243 = ColorUtil.translate(
                                 var10007Slot0__, var10007Slot1__, var10007Slot2_, var10007Slot3_
                              )
                              .replace("%player%", username)
                              .replaceAll("%ping%", var47)
                              .replaceAll("%tps%", var48)
                              .replaceAll("%max-vl%", var51);
                              java.lang.Long var10008Arg0 = null;
                              final java.lang.Integer var10008Arg1 = Integer.valueOf(var56);
                              var10008Arg0 = xorValue4;

                              String var244 = var243.replaceAll("%severity%", this.getSeverity(var10008Arg0, var10008Arg1))
                              .replaceAll("%client-brand%", playerData2.getClientBrand())
                              .replaceAll("%info%", var13)
                              .replaceAll("%cps%", var53)
                              .replaceAll("%server-name%", Config.SERVER_NAME);
                              final java.lang.String var138Arg0 = abstractCheck2.getCategory().toLowerCase();
                              final java.lang.Long var138Arg1 = xorValue8;
                              String var245 = var244.replaceAll("%category%", LogUtil.capitalize(var138Arg0, var138Arg1));
                              final java.lang.Long var139Arg0 = xorValue9;

                              String var247 = var245.replaceAll("%complex-type%", abstractCheck2.getCheckInfo(var139Arg0).complexType())
                              .replaceAll("%x%", var43)
                              .replaceAll("%y%", var44)
                              .replaceAll("%z%", var45).replaceAll("%uuid%", playerData2.getPlayer().getUniqueId().toString());

                              CombatProcessor combatProcessor3 = playerData2.getCombatProcessor();

                              String var263;
                              if (combatProcessor3.getTrackedPlayer() == null) {
                                 var263 = "None";
                              } else {
                                 combatProcessor3 = playerData2.getCombatProcessor();

                                 var263 = combatProcessor3.getTrackedPlayer().getName();
                              }

                              String var248 = var247.replaceAll("%opponennt%", var263);

                              String var249 = var248.replaceAll("%world%", name4).replaceAll("%total-violations%", var50);
                              final java.lang.Long var145Arg0 = xorValue9;
                              String var250 = var249.replaceAll("%check%", abstractCheck2.getCheckInfo(var145Arg0).name());
                              final java.lang.Long var146Arg0 = xorValue9;
                              String var251 = var250.replaceAll("%description%", abstractCheck2.getCheckInfo(var146Arg0).description())
                              .replaceAll("%version%", releaseName);
                              final java.lang.Long var147Arg0 = xorValue9;
                              String var265;
                              if (abstractCheck2.getCheckInfo(var147Arg0).experimental()) {
                                 short var269 = (short)var32;
                                 java.lang.Integer var10009Arg0 = null;
                                 java.lang.Integer var10009Arg1 = null;
                                 final java.lang.String experimentaL_SYMBOL3 = Config.EXPERIMENTAL_SYMBOL;
                                 final java.lang.Integer var10009Arg3 = Integer.valueOf((short)var33);
                                 var10009Arg1 = Integer.valueOf(var269);
                                 var10009Arg0 = var31;

                                 var265 = ColorUtil.translate(
                                    var10009Arg0, var10009Arg1, experimentaL_SYMBOL3, var10009Arg3
                                 );
                              } else {
                                 var265 = "";
                              }

                              String var252 = var251.replaceAll("%dev%", var265);

                              String var253 = var252.replaceAll("%vl%", var49);
                              final java.lang.Long var149Arg0 = xorValue9;
                              TextComponent textComponent = new TextComponent(
                                 TextComponent.fromLegacyText(
                                 var253.replaceAll("%type%", Character.toString(abstractCheck2.getCheckInfo(var149Arg0).type()))
                              )
                              );
                              TextComponent textComponent2 = textComponent;

                              for (String var60 : ((java.lang.Iterable<String>) (java.lang.Iterable<?>) Config.ALERTS_CLICK_COMMANDS)) {
                                 Action action = Action.RUN_COMMAND;

                                 String var266 = var60.replace("%player%", playerData2.getPlayer().getName());

                                 textComponent2.setClickEvent(new ClickEvent(action, var266.replaceAll("%uuid%", playerData2.getPlayer().getUniqueId().toString())));
                              }

                              StringBuilder stringBuilder3 = new StringBuilder();
                              int alertS_HOVER_MESSAGESSize = Config.ALERTS_HOVER_MESSAGES.size();
                              int var61 = 1;

                              for (String var63 : ((java.lang.Iterable<String>) (java.lang.Iterable<?>) Config.ALERTS_HOVER_MESSAGES)) {
                                 if (var61 == alertS_HOVER_MESSAGESSize) {
                                    stringBuilder3.append(var63);
                                 } else {
                                    stringBuilder3.append(var63).append("\n");
                                 }

                                 var61++;
                              }

                              String var237 = stringBuilder3.toString();
                              var258 = (short)var32;
                              java.lang.Integer var268Slot0_ = null;
                              java.lang.Integer var268Slot1_ = null;

                              java.lang.Integer var268Slot3_ = Integer.valueOf((short)var33);
                              var268Slot1_ = Integer.valueOf(var258);
                              var268Slot0_ = var31;

                              String var184 = ColorUtil.translate(
                                 var268Slot0_, var268Slot1_, var237, var268Slot3_
                              );
                              if (Vulcan.INSTANCE.isPlaceHolderAPI()) {
                                 var184 = PlaceholderAPI.setPlaceholders(playerData2.getPlayer(), var184);
                              }

                              String var219 = var184.replace("%player%", username)
                              .replaceAll("%check%", var42)
                              .replaceAll("%max-vl%", var51)
                              .replaceAll("%server-name%", Config.SERVER_NAME)
                              .replaceAll("%client-brand%", playerData2.getClientBrand());
                              java.lang.Long var10006Arg0__ = null;
                              final java.lang.Integer var10006Arg1__ = Integer.valueOf(var56);
                              var10006Arg0__ = xorValue4;

                              String var221 = var219.replaceAll("%severity", this.getSeverity(var10006Arg0__, var10006Arg1__))
                              .replaceAll("%x%", var43)
                              .replaceAll("%y%", var44).replaceAll("%uuid%", playerData2.getPlayer().getUniqueId().toString());
                              final java.lang.String var156Arg0 = abstractCheck2.getCategory().toLowerCase();
                              final java.lang.Long var156Arg1 = xorValue8;
                              String var222 = var221.replaceAll("%category%", LogUtil.capitalize(var156Arg0, var156Arg1))
                              .replaceAll("%z%", var45)
                              .replaceAll("%world%", name4)
                              .replaceAll("%vl%", var49)
                              .replaceAll("%combat-violations%", Integer.toString(playerData2.getCombatViolations()))
                              .replaceAll("%movement-violations%", Integer.toString(playerData2.getMovementViolations()))
                              .replaceAll("%player-violations%", Integer.toString(playerData2.getPlayerViolations()))
                              .replaceAll("%cps%", var53);
                              final java.lang.Long var157Arg0 = xorValue9;
                              String var223 = var222.replaceAll("%complex-type%", abstractCheck2.getCheckInfo(var157Arg0).complexType())
                              .replaceAll("%version%", releaseName)
                              .replaceAll("%total-violations%", var50)
                              .replaceAll("%ping%", var47);

                              CombatProcessor combatProcessor4 = playerData2.getCombatProcessor();

                              String var255;
                              if (combatProcessor4.getTrackedPlayer() == null) {
                                 var255 = "None";
                              } else {
                                 var255 = playerData2.getCombatProcessor().getTrackedPlayer().getName();
                              }

                              String var224 = var223.replaceAll("%opponennt%", var255).replaceAll("%description%", var41);
                              final java.lang.Long var162Arg0 = xorValue9;
                              String var257;
                              if (abstractCheck2.getCheckInfo(var162Arg0).experimental()) {
                                 var258 = (short)var32;
                                 java.lang.Integer var10007Slot0___ = null;
                                 java.lang.Integer var10007Slot1___ = null;
                                 java.lang.String experimentaL_SYMBOL4 = Config.EXPERIMENTAL_SYMBOL;
                                 java.lang.Integer var10007Slot3__ = Integer.valueOf((short)var33);
                                 var10007Slot1___ = Integer.valueOf(var258);
                                 var10007Slot0___ = var31;

                                 var257 = ColorUtil.translate(
                                    var10007Slot0___, var10007Slot1___, experimentaL_SYMBOL4, var10007Slot3__
                                 );
                              } else {
                                 var257 = "";
                              }

                              String var225 = var224.replaceAll("%dev%", var257);

                              final java.lang.Long var164Arg0 = xorValue9;
                              String var226 = var225.replaceAll("%type%", Character.toString(abstractCheck2.getCheckInfo(var164Arg0).type()))
                              .replaceAll("%tps%", var48)
                              .replaceAll("%info%", var13);
                              final java.lang.Long var165Arg0 = xorValue9;
                              String var238 = var226.replaceAll("%check%", abstractCheck2.getCheckInfo(var165Arg0).name());
                              var258 = (short)var32;
                              java.lang.Integer var268Slot0__ = null;
                              java.lang.Integer var268Slot1__ = null;

                              java.lang.Integer var268Slot3__ = Integer.valueOf((short)var33);
                              var268Slot1__ = Integer.valueOf(var258);
                              var268Slot0__ = var31;

                              String var185 = ColorUtil.translate(
                                 var268Slot0__, var268Slot1__, var238, var268Slot3__
                              );

                              if (ServerUtil.isHigherThan1_16()) {
                                 textComponent2.setHoverEvent(
                                    new HoverEvent(net.md_5.bungee.api.chat.HoverEvent.Action.SHOW_TEXT, TextComponent.fromLegacyText(var185))
                                 );
                              } else {
                                 textComponent2.setHoverEvent(
                                    new HoverEvent(net.md_5.bungee.api.chat.HoverEvent.Action.SHOW_TEXT, new ComponentBuilder(var185).create())
                                 );
                              }

                              if (Config.ENABLE_API) {
                                 VulcanPostFlagEvent vulcanPostFlagEvent = new VulcanPostFlagEvent(playerData2.getPlayer(), abstractCheck2, var13);
                                 Bukkit.getPluginManager().callEvent(vulcanPostFlagEvent);
                                 if (vulcanPostFlagEvent.isCancelled()) {
                                    if (!Config.ALERTS_CUSTOM_COMMANDS.isEmpty()) {
                                       if (Vulcan.INSTANCE.isPlaceHolderAPI()) {
                                          final java.lang.Runnable runnable = ((java.lang.Runnable) (() -> Config.ALERTS_CUSTOM_COMMANDS
                                             .forEach(
                                             ((java.util.function.Consumer<java.lang.String>) (var14x -> {
                                                long var17x = 0x3BC5153BA2A6L;
                                                long var19x = 0x68036AEA67ABL;
                                                long var21x = 0x34A894B33179L;
                                                long var10001x = 0xB240449D5C6L;
                                                int var23x = (int)((0xB240449D5C6L) >>> 32);
                                                int var24 = (int)(var10001x << 32 >>> 48);
                                                int var25x = (int)(var10001x << 48 >>> 48);

                                                Player var10000x = playerData2.getPlayer();
                                                String var42x = var14x.replace("%player%", username)
                                                .replaceAll("%max-vl%", var51)
                                                .replaceAll("%client-brand%", playerData2.getClientBrand());
                                                final java.lang.String var29xArg0 = abstractCheck2.getCategory().toLowerCase();
                                                final java.lang.Long var29xArg1 = var17x;
                                                String var43x = var42x.replaceAll(
                                                "%category%", LogUtil.capitalize(var29xArg0, var29xArg1)
                                             )
                                                .replaceAll("%server-name%", Config.SERVER_NAME)
                                                .replaceAll("%info%", var13);
                                                final java.lang.Long var30Arg0 = var19x;
                                                String var44x = var43x.replaceAll("%complex-type%", abstractCheck2.getCheckInfo(var30Arg0).complexType());
                                                final java.lang.Long var31xArg0 = var19x;
                                                String var45x = var44x.replaceAll("%check%", abstractCheck2.getCheckInfo(var31xArg0).name())
                                                .replaceAll("%ping%", var47);
                                                final java.lang.Long var32xArg0 = var19x;

                                                String var47x = var45x.replaceAll("%description%", abstractCheck2.getCheckInfo(var32xArg0).description())
                                                .replaceAll("%x%", var43).replaceAll("%uuid%", playerData2.getPlayer().getUniqueId().toString());

                                                CombatProcessor var10003x = playerData2.getCombatProcessor();

                                                String var51x;
                                                if (var10003x.getTrackedPlayer() == null) {
                                                   var51x = "None";
                                             } else {
                                                   var10003x = playerData2.getCombatProcessor();

                                                   var51x = var10003x.getTrackedPlayer().getName();
                                             }

                                                String var48x = var47x.replaceAll("%opponennt%", var51x)
                                                .replaceAll("%y%", var44)
                                                .replaceAll("%z%", var45)
                                                .replaceAll("%cps%", var53)
                                                .replaceAll("%world%", name4)
                                                .replaceAll("%total-violations%", Integer.toString(playerData2.getTotalViolations()))
                                                .replaceAll("%tps%", var48)
                                                .replaceAll("%version%", releaseName);
                                                final java.lang.Long var38xArg0 = var19x;
                                                String var53x;
                                                if (abstractCheck2.getCheckInfo(var38xArg0).experimental()) {
                                                   short var10004x = (short)var24;
                                                   java.lang.Integer var10008xArg0 = null;
                                                   java.lang.Integer var10008xArg1 = null;
                                                   final java.lang.String experimentaL_SYMBOL5 = Config.EXPERIMENTAL_SYMBOL;
                                                   final java.lang.Integer var10008xArg3 = Integer.valueOf((short)var25x);
                                                   var10008xArg1 = Integer.valueOf(var10004x);
                                                   var10008xArg0 = var23x;

                                                   var53x = ColorUtil.translate(
                                                   var10008xArg0, var10008xArg1, experimentaL_SYMBOL5, var10008xArg3
                                                );
                                             } else {
                                                   var53x = "";
                                             }

                                                String var50x = var48x.replaceAll("%dev%", var53x).replaceAll("%vl%", var49);
                                                final java.lang.Long var40xArg0 = var19x;

                                                ServerUtil.dispatchCommand(PlaceholderAPI.setPlaceholders(
                                                var10000x,
                                                var50x.replaceAll("%type%", Character.toString(abstractCheck2.getCheckInfo(var40xArg0).type()))
                                             ), (Long)var21x);
                                          }))
                                          )));
                                          SchedulerUtil.runTask(runnable);
                                       } else {
                                          final java.lang.Runnable runnable2 = ((java.lang.Runnable) (() -> Config.ALERTS_CUSTOM_COMMANDS
                                             .forEach(
                                             ((java.util.function.Consumer<java.lang.String>) (var14x -> {
                                                long var17x = 0x3BC5153BA2A6L;
                                                long var19x = 0x68036AEA67ABL;
                                                long var21x = 0x34A894B33179L;
                                                long var10001x = 0xB240449D5C6L;
                                                int var23x = (int)((0xB240449D5C6L) >>> 32);
                                                int var24 = (int)(var10001x << 32 >>> 48);
                                                int var25x = (int)(var10001x << 48 >>> 48);
                                                String var10000x = var14x.replace("%player%", username)
                                                .replaceAll("%max-vl%", var51)
                                                .replaceAll("%client-brand%", playerData2.getClientBrand())
                                                .replaceAll("%server-name%", Config.SERVER_NAME)
                                                .replaceAll("%info%", var13);

                                                CombatProcessor var10002x = playerData2.getCombatProcessor();

                                                String var49x;
                                                if (var10002x.getTrackedPlayer() == null) {
                                                   var49x = "None";
                                             } else {
                                                   var10002x = playerData2.getCombatProcessor();

                                                   var49x = var10002x.getTrackedPlayer().getName();
                                             }

                                                var10000x = var10000x.replaceAll("%opponennt%", var49x);
                                                final java.lang.Long var32xArg0_ = var19x;
                                                var10000x = var10000x.replaceAll("%complex-type%", abstractCheck2.getCheckInfo(var32xArg0_).complexType());
                                                final java.lang.Long var33xArg0 = var19x;
                                                var10000x = var10000x.replaceAll("%check%", abstractCheck2.getCheckInfo(var33xArg0).name())
                                                .replaceAll("%ping%", var47);
                                                final java.lang.Long var34Arg0 = var19x;
                                                var10000x = var10000x.replaceAll("%description%", abstractCheck2.getCheckInfo(var34Arg0).description())
                                                .replaceAll("%x%", var43)
                                                .replaceAll("%y%", var44)
                                                .replaceAll("%z%", var45);

                                                var10000x = var10000x.replaceAll("%uuid%", playerData2.getPlayer().getUniqueId().toString());
                                                final java.lang.String var36Arg0 = abstractCheck2.getCategory().toLowerCase();
                                                final java.lang.Long var36Arg1 = var17x;
                                                String var46x = var10000x.replaceAll(
                                                "%category%", LogUtil.capitalize(var36Arg0, var36Arg1)
                                             )
                                                .replaceAll("%cps%", var53)
                                                .replaceAll("%world%", name4)
                                                .replaceAll("%total-violations%", Integer.toString(playerData2.getTotalViolations()))
                                                .replaceAll("%tps%", var48)
                                                .replaceAll("%version%", releaseName);
                                                final java.lang.Long var37Arg0 = var19x;
                                                String var51x;
                                                if (abstractCheck2.getCheckInfo(var37Arg0).experimental()) {
                                                   short var10003x = (short)var24;
                                                   java.lang.Integer var10007xArg0 = null;
                                                   java.lang.Integer var10007xArg1 = null;
                                                   final java.lang.String experimentaL_SYMBOL6 = Config.EXPERIMENTAL_SYMBOL;
                                                   final java.lang.Integer var10007xArg3 = Integer.valueOf((short)var25x);
                                                   var10007xArg1 = Integer.valueOf(var10003x);
                                                   var10007xArg0 = var23x;

                                                   var51x = ColorUtil.translate(
                                                   var10007xArg0, var10007xArg1, experimentaL_SYMBOL6, var10007xArg3
                                                );
                                             } else {
                                                   var51x = "";
                                             }

                                                var10000x = var46x.replaceAll("%dev%", var51x);

                                                var10000x = var10000x.replaceAll("%vl%", var49);
                                                final java.lang.Long var39xArg0 = var19x;

                                                ServerUtil.dispatchCommand(var10000x.replaceAll("%type%", Character.toString(abstractCheck2.getCheckInfo(var39xArg0).type())), (Long)var21x);
                                          }))
                                          )));
                                          SchedulerUtil.runTask(runnable2);
                                       }
                                    }
                                    if (Config.ALERTS_WEBHOOK && !Config.ALERTS_WEBHOOK_URL.equalsIgnoreCase("insert-url-here")) {
                                       Vulcan.INSTANCE
                                       .method_046ceea8e372()
                                       .execute(
                                          ((java.lang.Runnable) (() -> {
                                             long var20 = 0x64D733B5A3EAL;
                                             long var22 = 0x185C96692D67L;
                                             long var24 = 0x3BC5153BA2A6L;
                                             long var26 = 0x68036AEA67ABL;
                                             long var28 = 0x2E02AB404F2L;
                                             long var10001x = 0xB240449D5C6L;
                                             int var30 = (int)((0xB240449D5C6L) >>> 32);
                                             int var31x = (int)(var10001x << 32 >>> 48);
                                             int var32x = (int)(var10001x << 48 >>> 48);

                                             int var34 = (Integer)Config.DISCORD_ALERT_INTERVAL.get(abstractCheck2.getCheckKeyPacked());
                                             if (vl % var34 == 0) {
                                                DiscordWebhook discordWebhook = new DiscordWebhook(Config.ALERTS_WEBHOOK_URL);

                                                discordWebhook.setAvatarUrl(Config.ALERTS_WEBHOOK_AVATAR_URL);

                                                discordWebhook.setUsername(Config.ALERTS_WEBHOOK_USERNAME);
                                                DiscordWebhook$EmbedObject discordWebhook$EmbedObject = new DiscordWebhook$EmbedObject();

                                                discordWebhook$EmbedObject.setTitle(Config.ALERTS_WEBHOOK_TITLE);

                                                String var111x = Config.ALERTS_WEBHOOK_THUMBNAIL.replaceAll("%uuid%", playerData2.getPlayer().getUniqueId().toString());

                                                discordWebhook$EmbedObject.setThumbnail(var111x.replaceAll("%name%", playerData2.getPlayer().getName()));

                                                discordWebhook$EmbedObject.setColor((Color)new Color(Config.ALERTS_WEBHOOK_COLOR_R, Config.ALERTS_WEBHOOK_COLOR_G, Config.ALERTS_WEBHOOK_COLOR_B));
                                                if (Vulcan.INSTANCE.isPlaceHolderAPI()) {
                                                   Player player3 = playerData2.getPlayer();
                                                   String var10002x = Config.ALERTS_WEBHOOK_DESCRIPTION
                                                   .replace("%player%", username)
                                                   .replaceAll("%check%", var42)
                                                   .replaceAll("%max-vl%", var51)
                                                   .replaceAll("%server-name%", Config.SERVER_NAME)
                                                   .replaceAll("%client-brand%", playerData2.getClientBrand())
                                                   .replaceAll("%x%", var43);

                                                   var10002x = var10002x.replaceAll("%uuid%", playerData2.getPlayer().getUniqueId().toString())
                                                   .replaceAll("%y%", var44);
                                                   final java.lang.String var49xArg0 = abstractCheck2.getCategory().toLowerCase();
                                                   final java.lang.Long var49xArg1 = var24;
                                                   var10002x = var10002x.replaceAll(
                                                   "%category%", LogUtil.capitalize(var49xArg0, var49xArg1)
                                                )
                                                   .replaceAll("%z%", var45);

                                                   var10002x = var10002x.replaceAll(
                                                   "%client-version%", playerData2.getUser().getClientVersion().getReleaseName()
                                                )
                                                   .replaceAll("%world%", name4)
                                                   .replaceAll("%vl%", var49)
                                                   .replaceAll("%cps%", var53);
                                                   final java.lang.Long var51xArg0 = var26;
                                                   String var130x = var10002x.replaceAll(
                                                   "%complex-type%", abstractCheck2.getCheckInfo(var51xArg0).complexType()
                                                )
                                                   .replaceAll("%version%", releaseName)
                                                   .replaceAll("%total-violations%", var50)
                                                   .replaceAll("%ping%", var47);

                                                   CombatProcessor var10004x = playerData2.getCombatProcessor();

                                                   String var150x;
                                                   if (var10004x.getTrackedPlayer() == null) {
                                                      var150x = "None";
                                                } else {
                                                      var10004x = playerData2.getCombatProcessor();

                                                      var150x = var10004x.getTrackedPlayer().getName();
                                                }

                                                   var10002x = var130x.replaceAll("%opponent%", var150x).replaceAll("%description%", var41);
                                                   final java.lang.Long var56xArg0 = var26;
                                                   String var152x;
                                                   if (abstractCheck2.getCheckInfo(var56xArg0).experimental()) {
                                                      short var10005x = (short)var31x;
                                                      java.lang.Integer var10009xArg0 = null;
                                                      java.lang.Integer var10009xArg1 = null;
                                                      final java.lang.String experimentaL_SYMBOL7 = Config.EXPERIMENTAL_SYMBOL;
                                                      final java.lang.Integer var10009xArg3 = Integer.valueOf((short)var32x);
                                                      var10009xArg1 = Integer.valueOf(var10005x);
                                                      var10009xArg0 = var30;

                                                      var152x = ColorUtil.translate(
                                                      var10009xArg0, var10009xArg1, experimentaL_SYMBOL7, var10009xArg3
                                                   );
                                                } else {
                                                      var152x = "";
                                                }

                                                   var10002x = var10002x.replaceAll("%dev%", var152x);
                                                   final java.lang.Long var58xArg0 = var26;

                                                   discordWebhook$EmbedObject.setDescription(PlaceholderAPI.setPlaceholders(
                                                   player3,
                                                   var10002x.replaceAll("%type%", Character.toString(abstractCheck2.getCheckInfo(var58xArg0).type()))
                                                   .replaceAll("%tps%", var48)
                                                   .replaceAll("%info%", var13)
                                                   .replaceAll("%check%", var42)
                                                ));
                                             } else {
                                                   String var114x = Config.ALERTS_WEBHOOK_DESCRIPTION
                                                   .replace("%player%", username)
                                                   .replaceAll("%check%", var42)
                                                   .replaceAll("%max-vl%", var51)
                                                   .replaceAll("%server-name%", Config.SERVER_NAME)
                                                   .replaceAll("%client-brand%", playerData2.getClientBrand())
                                                   .replaceAll("%x%", var43).replaceAll("%uuid%", playerData2.getPlayer().getUniqueId().toString())
                                                   .replaceAll("%y%", var44);
                                                   final java.lang.String var61xArg0 = abstractCheck2.getCategory().toLowerCase();
                                                   final java.lang.Long var61xArg1 = var24;

                                                   String var116x = var114x.replaceAll(
                                                   "%category%", LogUtil.capitalize(var61xArg0, var61xArg1)
                                                )
                                                   .replaceAll("%z%", var45).replaceAll(
                                                   "%client-version%", playerData2.getUser().getClientVersion().getReleaseName()
                                                )
                                                   .replaceAll("%world%", name4)
                                                   .replaceAll("%vl%", var49)
                                                   .replaceAll("%cps%", var53);
                                                   final java.lang.Long var63xArg0 = var26;
                                                   String var117x = var116x.replaceAll("%complex-type%", abstractCheck2.getCheckInfo(var63xArg0).complexType())
                                                   .replaceAll("%version%", releaseName)
                                                   .replaceAll("%total-violations%", var50)
                                                   .replaceAll("%ping%", var47);

                                                   CombatProcessor var10003x = playerData2.getCombatProcessor();

                                                   String var138x;
                                                   if (var10003x.getTrackedPlayer() == null) {
                                                      var138x = "None";
                                                } else {
                                                      var10003x = playerData2.getCombatProcessor();

                                                      var138x = var10003x.getTrackedPlayer().getName();
                                                }

                                                   String var118x = var117x.replaceAll("%opponent%", var138x).replaceAll("%description%", var41);
                                                   final java.lang.Long var68xArg0 = var26;
                                                   String var140x;
                                                   if (abstractCheck2.getCheckInfo(var68xArg0).experimental()) {
                                                      short var153x = (short)var31x;
                                                      java.lang.Integer var10008xArg0_ = null;
                                                      java.lang.Integer var10008xArg1_ = null;
                                                      final java.lang.String experimentaL_SYMBOL8 = Config.EXPERIMENTAL_SYMBOL;
                                                      final java.lang.Integer var10008xArg3_ = Integer.valueOf((short)var32x);
                                                      var10008xArg1_ = Integer.valueOf(var153x);
                                                      var10008xArg0_ = var30;

                                                      var140x = ColorUtil.translate(
                                                      var10008xArg0_, var10008xArg1_, experimentaL_SYMBOL8, var10008xArg3_
                                                   );
                                                } else {
                                                      var140x = "";
                                                }

                                                   String var119x = var118x.replaceAll("%dev%", var140x);

                                                   final java.lang.Long var70xArg0 = var26;

                                                   discordWebhook$EmbedObject.setDescription(var119x.replaceAll("%type%", Character.toString(abstractCheck2.getCheckInfo(var70xArg0).type()))
                                                   .replaceAll("%tps%", var48)
                                                   .replaceAll("%info%", var13)
                                                   .replaceAll("%check%", var42));
                                             }

                                                if (Config.ALERTS_WEBHOOK_DESCRIPTION_FIELD) {
                                                   final java.lang.String var72xArg0 = "Description";
                                                   final java.lang.String var72xArg1 = var41;
                                                   final java.lang.Boolean var72xArg2 = true;
                                                   discordWebhook$EmbedObject.addField("Description", var72xArg1, var72xArg2);
                                             }

                                                if (Config.ALERTS_WEBHOOK_INFORMATION_FIELD) {
                                                   final java.lang.String var73xArg0 = "Information";
                                                   final java.lang.String var73xArg1 = var13;
                                                   final java.lang.Boolean var73xArg2 = true;
                                                   discordWebhook$EmbedObject.addField("Information", var73xArg1, var73xArg2);
                                             }

                                                if (Config.ALERTS_WEBHOOK_SERVER_NAME_FIELD) {
                                                   final java.lang.String var74xArg0 = "Server Name";
                                                   final java.lang.String serveR_NAME = Config.SERVER_NAME;
                                                   final java.lang.Boolean var74xArg2 = true;
                                                   discordWebhook$EmbedObject.addField("Server Name", serveR_NAME, var74xArg2);
                                             }

                                                if (Config.ALERTS_WEBHOOK_CLIENT_BRAND_FIELD) {
                                                   final java.lang.String var75xArg0 = "Client Brand";
                                                   final java.lang.String clientBrand = playerData2.getClientBrand();
                                                   final java.lang.Boolean var75xArg2 = true;
                                                   discordWebhook$EmbedObject.addField("Client Brand", clientBrand, var75xArg2);
                                             }

                                                if (Config.ALERTS_WEBHOOK_CLIENT_VERSION_FIELD) {
                                                   final java.lang.String var77xArg0 = "Client Version";
                                                   final java.lang.String releaseName2 = playerData2.getUser().getClientVersion().getReleaseName();
                                                   final java.lang.Boolean var77xArg2 = true;
                                                   discordWebhook$EmbedObject.addField("Client Version", releaseName2, var77xArg2);
                                             }

                                                if (Config.ALERTS_WEBHOOK_PING_TPS_FIELD) {
                                                   StringBuilder stringBuilder4 = new StringBuilder();

                                                   ConnectionProcessor connectionProcessor = playerData2.getConnectionProcessor();

                                                   stringBuilder4 = stringBuilder4.append(connectionProcessor.getKeepAlivePing()).append("ms | ");
                                                   final java.lang.Long var80xArg0 = var20;
                                                   final java.lang.Double tps3 = ServerUtil.getTPS(var80xArg0);
                                                   final java.lang.String var82xArg0 = "Ping | TPS";
                                                   final java.lang.String var82xArg1 = stringBuilder4.append(MathUtil.trim(tps3)).toString();
                                                   final java.lang.Boolean var82xArg2 = true;
                                                   discordWebhook$EmbedObject.addField("Ping | TPS", var82xArg1, var82xArg2);
                                             }

                                                if (Config.ALERTS_WEBHOOK_LOCATION_FIELD) {
                                                   StringBuilder stringBuilder5 = new StringBuilder().append("(").append(name4).append(", ");

                                                   PositionProcessor positionProcessor = playerData2.getPositionProcessor();

                                                   stringBuilder5 = stringBuilder5.append(positionProcessor.getBlockX()).append(", ");

                                                   positionProcessor = playerData2.getPositionProcessor();

                                                   stringBuilder5 = stringBuilder5.append(positionProcessor.getBlockY()).append(", ");

                                                   positionProcessor = playerData2.getPositionProcessor();

                                                   final java.lang.String var89xArg0 = "Location";
                                                   final java.lang.String var89xArg1 = stringBuilder5.append(positionProcessor.getBlockZ()).append(")").toString();
                                                   final java.lang.Boolean var89xArg2 = true;
                                                   discordWebhook$EmbedObject.addField("Location", var89xArg1, var89xArg2);
                                             }

                                                discordWebhook.addEmbed(discordWebhook$EmbedObject);
                                                if (!Config.ALERTS_WEBHOOK_CONTENT.equals("")) {
                                                   String var120x = Config.ALERTS_WEBHOOK_CONTENT
                                                   .replace("%player%", username)
                                                   .replaceAll("%check%", var42)
                                                   .replaceAll("%max-vl%", var51)
                                                   .replaceAll("%server-name%", Config.SERVER_NAME)
                                                   .replaceAll("%client-brand%", playerData2.getClientBrand())
                                                   .replaceAll("%x%", var43)
                                                   .replaceAll("%y%", var44);

                                                   double cps2 = playerData2.getClickProcessor().getCps();
                                                   java.lang.Long var10007xArg0_ = null;
                                                   java.lang.Double var10007xArg1_ = null;
                                                   final java.lang.Integer var10007xArg2_ = 2;
                                                   var10007xArg1_ = cps2;
                                                   var10007xArg0_ = var28;

                                                   String var121x = var120x.replaceAll(
                                                   "%cps%",
                                                   Double.toString(MathUtil.round(var10007xArg0_, var10007xArg1_, var10007xArg2_))
                                                );
                                                   final java.lang.String var94xArg0 = abstractCheck2.getCategory().toLowerCase();
                                                   final java.lang.Long var94xArg1 = var24;

                                                   String var123x = var121x.replaceAll(
                                                   "%category%", LogUtil.capitalize(var94xArg0, var94xArg1)
                                                )
                                                   .replaceAll("%z%", var45).replaceAll("%uuid%", playerData2.getPlayer().getUniqueId().toString())
                                                   .replaceAll("%world%", name4)
                                                   .replaceAll("%vl%", var49)
                                                   .replaceAll("%cps%", var53);
                                                   final java.lang.Long var96xArg0 = var26;
                                                   String var124x = var123x.replaceAll("%complex-type%", abstractCheck2.getCheckInfo(var96xArg0).complexType())
                                                   .replaceAll("%version%", releaseName)
                                                   .replaceAll("%total-violations%", var50)
                                                   .replaceAll("%ping%", var47);

                                                   CombatProcessor combatProcessor5 = playerData2.getCombatProcessor();

                                                   String var147x;
                                                   if (combatProcessor5.getTrackedPlayer() == null) {
                                                      var147x = "None";
                                                } else {
                                                      var147x = playerData2.getCombatProcessor().getTrackedPlayer().getName();
                                                }

                                                   String var125x = var124x.replaceAll("%opponennt%", var147x).replaceAll("%description%", var41);
                                                   final java.lang.Long var101xArg0 = var26;
                                                   String var149x;
                                                   if (abstractCheck2.getCheckInfo(var101xArg0).experimental()) {
                                                      short var155x = (short)var31x;
                                                      java.lang.Integer var156xArg0 = null;
                                                      java.lang.Integer var156xArg1 = null;
                                                      final java.lang.String experimentaL_SYMBOL9 = Config.EXPERIMENTAL_SYMBOL;
                                                      final java.lang.Integer var156xArg3 = Integer.valueOf((short)var32x);
                                                      var156xArg1 = Integer.valueOf(var155x);
                                                      var156xArg0 = var30;

                                                      var149x = ColorUtil.translate(
                                                      var156xArg0, var156xArg1, experimentaL_SYMBOL9, var156xArg3
                                                   );
                                                } else {
                                                      var149x = "";
                                                }

                                                   String var126x = var125x.replaceAll("%dev%", var149x);

                                                   final java.lang.Long var103xArg0 = var26;

                                                   discordWebhook.setContent(var126x.replaceAll("%type%", Character.toString(abstractCheck2.getCheckInfo(var103xArg0).type()))
                                                   .replaceAll("%tps%", var48)
                                                   .replaceAll("%info%", var13)
                                                   .replaceAll("%check%", var42));
                                             }

                                                try {
                                                   if (Config.Vulcan_y4 && Vulcan.INSTANCE.method_f68414393973() < Config.Vulcan_Qk) {
                                                      discordWebhook.execute((Long)var22);
                                                      Vulcan.INSTANCE.method_70ae2d1514ac(Vulcan.INSTANCE.method_f68414393973() + 1);
                                                } else {
                                                      discordWebhook.execute((Long)var22);
                                                }
                                             } catch (Exception exception) {
                                             }
                                          }
                                       }))
                                       );
                                    }
                                    map = Config.PUNISHABLE;
                                    if ((Boolean)map.get(abstractCheck2.getCheckKeyPacked())) {
                                       final java.lang.Long var173Arg0 = xorValue9;
                                       if (!abstractCheck2.getCheckInfo(var173Arg0).experimental()) {
                                          if (Config.IGNORE_IN_JUDGEMENT_DAY && JDay.isInBanWave(playerData2.getPlayer(), (Long)xorValue5)) {
                                             return;
                                          }

                                          if (vl >= var39 && playerData2.getPlayer().isOnline()) {
                                             Vulcan.INSTANCE.getPunishmentManager().handlePunishment((Long)xorValue10, abstractCheck2, playerData2);
                                          }
                                       }
                                    }
                                    return;
                                 }
                              }

                              if (Config.ASYNC_ALERTS) {
                                 this.alertsEnabled.forEach(((java.util.function.Consumer<org.bukkit.entity.Player>) (var1x -> var1x.spigot().sendMessage(textComponent2))));
                              } else {
                                 SchedulerUtil.runTask((Runnable)(((java.lang.Runnable) (() -> this.alertsEnabled.forEach(((java.util.function.Consumer<org.bukkit.entity.Player>) (var1xx -> var1xx.spigot().sendMessage(textComponent2))))))));
                              }
                           }

                           if (!Config.ALERTS_CUSTOM_COMMANDS.isEmpty()) {
                              if (Vulcan.INSTANCE.isPlaceHolderAPI()) {
                                 final java.lang.Runnable runnable = ((java.lang.Runnable) (() -> Config.ALERTS_CUSTOM_COMMANDS
                                    .forEach(
                                    ((java.util.function.Consumer<java.lang.String>) (var14x -> {
                                       long var17x = 0x3BC5153BA2A6L;
                                       long var19x = 0x68036AEA67ABL;
                                       long var21x = 0x34A894B33179L;
                                       long var10001x = 0xB240449D5C6L;
                                       int var23x = (int)((0xB240449D5C6L) >>> 32);
                                       int var24 = (int)(var10001x << 32 >>> 48);
                                       int var25x = (int)(var10001x << 48 >>> 48);

                                       Player var10000x = playerData2.getPlayer();
                                       String var42x = var14x.replace("%player%", username)
                                       .replaceAll("%max-vl%", var51)
                                       .replaceAll("%client-brand%", playerData2.getClientBrand());
                                       final java.lang.String var29xArg0 = abstractCheck2.getCategory().toLowerCase();
                                       final java.lang.Long var29xArg1 = var17x;
                                       String var43x = var42x.replaceAll(
                                       "%category%", LogUtil.capitalize(var29xArg0, var29xArg1)
                                    )
                                       .replaceAll("%server-name%", Config.SERVER_NAME)
                                       .replaceAll("%info%", var13);
                                       final java.lang.Long var30Arg0 = var19x;
                                       String var44x = var43x.replaceAll("%complex-type%", abstractCheck2.getCheckInfo(var30Arg0).complexType());
                                       final java.lang.Long var31xArg0 = var19x;
                                       String var45x = var44x.replaceAll("%check%", abstractCheck2.getCheckInfo(var31xArg0).name())
                                       .replaceAll("%ping%", var47);
                                       final java.lang.Long var32xArg0 = var19x;

                                       String var47x = var45x.replaceAll("%description%", abstractCheck2.getCheckInfo(var32xArg0).description())
                                       .replaceAll("%x%", var43).replaceAll("%uuid%", playerData2.getPlayer().getUniqueId().toString());

                                       CombatProcessor var10003x = playerData2.getCombatProcessor();

                                       String var51x;
                                       if (var10003x.getTrackedPlayer() == null) {
                                          var51x = "None";
                                    } else {
                                          var10003x = playerData2.getCombatProcessor();

                                          var51x = var10003x.getTrackedPlayer().getName();
                                    }

                                       String var48x = var47x.replaceAll("%opponennt%", var51x)
                                       .replaceAll("%y%", var44)
                                       .replaceAll("%z%", var45)
                                       .replaceAll("%cps%", var53)
                                       .replaceAll("%world%", name4)
                                       .replaceAll("%total-violations%", Integer.toString(playerData2.getTotalViolations()))
                                       .replaceAll("%tps%", var48)
                                       .replaceAll("%version%", releaseName);
                                       final java.lang.Long var38xArg0 = var19x;
                                       String var53x;
                                       if (abstractCheck2.getCheckInfo(var38xArg0).experimental()) {
                                          short var10004x = (short)var24;
                                          java.lang.Integer var10008xArg0 = null;
                                          java.lang.Integer var10008xArg1 = null;
                                          final java.lang.String experimentaL_SYMBOL5 = Config.EXPERIMENTAL_SYMBOL;
                                          final java.lang.Integer var10008xArg3 = Integer.valueOf((short)var25x);
                                          var10008xArg1 = Integer.valueOf(var10004x);
                                          var10008xArg0 = var23x;

                                          var53x = ColorUtil.translate(
                                          var10008xArg0, var10008xArg1, experimentaL_SYMBOL5, var10008xArg3
                                       );
                                    } else {
                                          var53x = "";
                                    }

                                       String var50x = var48x.replaceAll("%dev%", var53x).replaceAll("%vl%", var49);
                                       final java.lang.Long var40xArg0 = var19x;

                                       ServerUtil.dispatchCommand(PlaceholderAPI.setPlaceholders(
                                       var10000x,
                                       var50x.replaceAll("%type%", Character.toString(abstractCheck2.getCheckInfo(var40xArg0).type()))
                                    ), (Long)var21x);
                                 }))
                                 )));
                                 SchedulerUtil.runTask(runnable);
                              } else {
                                 final java.lang.Runnable runnable2 = ((java.lang.Runnable) (() -> Config.ALERTS_CUSTOM_COMMANDS
                                    .forEach(
                                    ((java.util.function.Consumer<java.lang.String>) (var14x -> {
                                       long var17x = 0x3BC5153BA2A6L;
                                       long var19x = 0x68036AEA67ABL;
                                       long var21x = 0x34A894B33179L;
                                       long var10001x = 0xB240449D5C6L;
                                       int var23x = (int)((0xB240449D5C6L) >>> 32);
                                       int var24 = (int)(var10001x << 32 >>> 48);
                                       int var25x = (int)(var10001x << 48 >>> 48);
                                       String var10000x = var14x.replace("%player%", username)
                                       .replaceAll("%max-vl%", var51)
                                       .replaceAll("%client-brand%", playerData2.getClientBrand())
                                       .replaceAll("%server-name%", Config.SERVER_NAME)
                                       .replaceAll("%info%", var13);

                                       CombatProcessor var10002x = playerData2.getCombatProcessor();

                                       String var49x;
                                       if (var10002x.getTrackedPlayer() == null) {
                                          var49x = "None";
                                    } else {
                                          var10002x = playerData2.getCombatProcessor();

                                          var49x = var10002x.getTrackedPlayer().getName();
                                    }

                                       var10000x = var10000x.replaceAll("%opponennt%", var49x);
                                       final java.lang.Long var32xArg0_ = var19x;
                                       var10000x = var10000x.replaceAll("%complex-type%", abstractCheck2.getCheckInfo(var32xArg0_).complexType());
                                       final java.lang.Long var33xArg0 = var19x;
                                       var10000x = var10000x.replaceAll("%check%", abstractCheck2.getCheckInfo(var33xArg0).name())
                                       .replaceAll("%ping%", var47);
                                       final java.lang.Long var34Arg0 = var19x;
                                       var10000x = var10000x.replaceAll("%description%", abstractCheck2.getCheckInfo(var34Arg0).description())
                                       .replaceAll("%x%", var43)
                                       .replaceAll("%y%", var44)
                                       .replaceAll("%z%", var45);

                                       var10000x = var10000x.replaceAll("%uuid%", playerData2.getPlayer().getUniqueId().toString());
                                       final java.lang.String var36Arg0 = abstractCheck2.getCategory().toLowerCase();
                                       final java.lang.Long var36Arg1 = var17x;
                                       String var46x = var10000x.replaceAll(
                                       "%category%", LogUtil.capitalize(var36Arg0, var36Arg1)
                                    )
                                       .replaceAll("%cps%", var53)
                                       .replaceAll("%world%", name4)
                                       .replaceAll("%total-violations%", Integer.toString(playerData2.getTotalViolations()))
                                       .replaceAll("%tps%", var48)
                                       .replaceAll("%version%", releaseName);
                                       final java.lang.Long var37Arg0 = var19x;
                                       String var51x;
                                       if (abstractCheck2.getCheckInfo(var37Arg0).experimental()) {
                                          short var10003x = (short)var24;
                                          java.lang.Integer var10007xArg0 = null;
                                          java.lang.Integer var10007xArg1 = null;
                                          final java.lang.String experimentaL_SYMBOL6 = Config.EXPERIMENTAL_SYMBOL;
                                          final java.lang.Integer var10007xArg3 = Integer.valueOf((short)var25x);
                                          var10007xArg1 = Integer.valueOf(var10003x);
                                          var10007xArg0 = var23x;

                                          var51x = ColorUtil.translate(
                                          var10007xArg0, var10007xArg1, experimentaL_SYMBOL6, var10007xArg3
                                       );
                                    } else {
                                          var51x = "";
                                    }

                                       var10000x = var46x.replaceAll("%dev%", var51x);

                                       var10000x = var10000x.replaceAll("%vl%", var49);
                                       final java.lang.Long var39xArg0 = var19x;

                                       ServerUtil.dispatchCommand(var10000x.replaceAll("%type%", Character.toString(abstractCheck2.getCheckInfo(var39xArg0).type())), (Long)var21x);
                                 }))
                                 )));
                                 SchedulerUtil.runTask(runnable2);
                              }
                           }

                           if (Config.ALERTS_WEBHOOK && !Config.ALERTS_WEBHOOK_URL.equalsIgnoreCase("insert-url-here")) {
                              Vulcan.INSTANCE
                              .method_046ceea8e372()
                              .execute(
                                 ((java.lang.Runnable) (() -> {
                                    long var20 = 0x64D733B5A3EAL;
                                    long var22 = 0x185C96692D67L;
                                    long var24 = 0x3BC5153BA2A6L;
                                    long var26 = 0x68036AEA67ABL;
                                    long var28 = 0x2E02AB404F2L;
                                    long var10001x = 0xB240449D5C6L;
                                    int var30 = (int)((0xB240449D5C6L) >>> 32);
                                    int var31x = (int)(var10001x << 32 >>> 48);
                                    int var32x = (int)(var10001x << 48 >>> 48);

                                    int var34 = (Integer)Config.DISCORD_ALERT_INTERVAL.get(abstractCheck2.getCheckKeyPacked());
                                    if (vl % var34 == 0) {
                                       DiscordWebhook discordWebhook = new DiscordWebhook(Config.ALERTS_WEBHOOK_URL);

                                       discordWebhook.setAvatarUrl(Config.ALERTS_WEBHOOK_AVATAR_URL);

                                       discordWebhook.setUsername(Config.ALERTS_WEBHOOK_USERNAME);
                                       DiscordWebhook$EmbedObject discordWebhook$EmbedObject = new DiscordWebhook$EmbedObject();

                                       discordWebhook$EmbedObject.setTitle(Config.ALERTS_WEBHOOK_TITLE);

                                       String var111x = Config.ALERTS_WEBHOOK_THUMBNAIL.replaceAll("%uuid%", playerData2.getPlayer().getUniqueId().toString());

                                       discordWebhook$EmbedObject.setThumbnail(var111x.replaceAll("%name%", playerData2.getPlayer().getName()));

                                       discordWebhook$EmbedObject.setColor((Color)new Color(Config.ALERTS_WEBHOOK_COLOR_R, Config.ALERTS_WEBHOOK_COLOR_G, Config.ALERTS_WEBHOOK_COLOR_B));
                                       if (Vulcan.INSTANCE.isPlaceHolderAPI()) {
                                          Player player3 = playerData2.getPlayer();
                                          String var10002x = Config.ALERTS_WEBHOOK_DESCRIPTION
                                          .replace("%player%", username)
                                          .replaceAll("%check%", var42)
                                          .replaceAll("%max-vl%", var51)
                                          .replaceAll("%server-name%", Config.SERVER_NAME)
                                          .replaceAll("%client-brand%", playerData2.getClientBrand())
                                          .replaceAll("%x%", var43);

                                          var10002x = var10002x.replaceAll("%uuid%", playerData2.getPlayer().getUniqueId().toString())
                                          .replaceAll("%y%", var44);
                                          final java.lang.String var49xArg0 = abstractCheck2.getCategory().toLowerCase();
                                          final java.lang.Long var49xArg1 = var24;
                                          var10002x = var10002x.replaceAll(
                                          "%category%", LogUtil.capitalize(var49xArg0, var49xArg1)
                                       )
                                          .replaceAll("%z%", var45);

                                          var10002x = var10002x.replaceAll(
                                          "%client-version%", playerData2.getUser().getClientVersion().getReleaseName()
                                       )
                                          .replaceAll("%world%", name4)
                                          .replaceAll("%vl%", var49)
                                          .replaceAll("%cps%", var53);
                                          final java.lang.Long var51xArg0 = var26;
                                          String var130x = var10002x.replaceAll(
                                          "%complex-type%", abstractCheck2.getCheckInfo(var51xArg0).complexType()
                                       )
                                          .replaceAll("%version%", releaseName)
                                          .replaceAll("%total-violations%", var50)
                                          .replaceAll("%ping%", var47);

                                          CombatProcessor var10004x = playerData2.getCombatProcessor();

                                          String var150x;
                                          if (var10004x.getTrackedPlayer() == null) {
                                             var150x = "None";
                                       } else {
                                             var10004x = playerData2.getCombatProcessor();

                                             var150x = var10004x.getTrackedPlayer().getName();
                                       }

                                          var10002x = var130x.replaceAll("%opponent%", var150x).replaceAll("%description%", var41);
                                          final java.lang.Long var56xArg0 = var26;
                                          String var152x;
                                          if (abstractCheck2.getCheckInfo(var56xArg0).experimental()) {
                                             short var10005x = (short)var31x;
                                             java.lang.Integer var10009xArg0 = null;
                                             java.lang.Integer var10009xArg1 = null;
                                             final java.lang.String experimentaL_SYMBOL7 = Config.EXPERIMENTAL_SYMBOL;
                                             final java.lang.Integer var10009xArg3 = Integer.valueOf((short)var32x);
                                             var10009xArg1 = Integer.valueOf(var10005x);
                                             var10009xArg0 = var30;

                                             var152x = ColorUtil.translate(
                                             var10009xArg0, var10009xArg1, experimentaL_SYMBOL7, var10009xArg3
                                          );
                                       } else {
                                             var152x = "";
                                       }

                                          var10002x = var10002x.replaceAll("%dev%", var152x);
                                          final java.lang.Long var58xArg0 = var26;

                                          discordWebhook$EmbedObject.setDescription(PlaceholderAPI.setPlaceholders(
                                          player3,
                                          var10002x.replaceAll("%type%", Character.toString(abstractCheck2.getCheckInfo(var58xArg0).type()))
                                          .replaceAll("%tps%", var48)
                                          .replaceAll("%info%", var13)
                                          .replaceAll("%check%", var42)
                                       ));
                                    } else {
                                          String var114x = Config.ALERTS_WEBHOOK_DESCRIPTION
                                          .replace("%player%", username)
                                          .replaceAll("%check%", var42)
                                          .replaceAll("%max-vl%", var51)
                                          .replaceAll("%server-name%", Config.SERVER_NAME)
                                          .replaceAll("%client-brand%", playerData2.getClientBrand())
                                          .replaceAll("%x%", var43).replaceAll("%uuid%", playerData2.getPlayer().getUniqueId().toString())
                                          .replaceAll("%y%", var44);
                                          final java.lang.String var61xArg0 = abstractCheck2.getCategory().toLowerCase();
                                          final java.lang.Long var61xArg1 = var24;

                                          String var116x = var114x.replaceAll(
                                          "%category%", LogUtil.capitalize(var61xArg0, var61xArg1)
                                       )
                                          .replaceAll("%z%", var45).replaceAll(
                                          "%client-version%", playerData2.getUser().getClientVersion().getReleaseName()
                                       )
                                          .replaceAll("%world%", name4)
                                          .replaceAll("%vl%", var49)
                                          .replaceAll("%cps%", var53);
                                          final java.lang.Long var63xArg0 = var26;
                                          String var117x = var116x.replaceAll("%complex-type%", abstractCheck2.getCheckInfo(var63xArg0).complexType())
                                          .replaceAll("%version%", releaseName)
                                          .replaceAll("%total-violations%", var50)
                                          .replaceAll("%ping%", var47);

                                          CombatProcessor var10003x = playerData2.getCombatProcessor();

                                          String var138x;
                                          if (var10003x.getTrackedPlayer() == null) {
                                             var138x = "None";
                                       } else {
                                             var10003x = playerData2.getCombatProcessor();

                                             var138x = var10003x.getTrackedPlayer().getName();
                                       }

                                          String var118x = var117x.replaceAll("%opponent%", var138x).replaceAll("%description%", var41);
                                          final java.lang.Long var68xArg0 = var26;
                                          String var140x;
                                          if (abstractCheck2.getCheckInfo(var68xArg0).experimental()) {
                                             short var153x = (short)var31x;
                                             java.lang.Integer var10008xArg0_ = null;
                                             java.lang.Integer var10008xArg1_ = null;
                                             final java.lang.String experimentaL_SYMBOL8 = Config.EXPERIMENTAL_SYMBOL;
                                             final java.lang.Integer var10008xArg3_ = Integer.valueOf((short)var32x);
                                             var10008xArg1_ = Integer.valueOf(var153x);
                                             var10008xArg0_ = var30;

                                             var140x = ColorUtil.translate(
                                             var10008xArg0_, var10008xArg1_, experimentaL_SYMBOL8, var10008xArg3_
                                          );
                                       } else {
                                             var140x = "";
                                       }

                                          String var119x = var118x.replaceAll("%dev%", var140x);

                                          final java.lang.Long var70xArg0 = var26;

                                          discordWebhook$EmbedObject.setDescription(var119x.replaceAll("%type%", Character.toString(abstractCheck2.getCheckInfo(var70xArg0).type()))
                                          .replaceAll("%tps%", var48)
                                          .replaceAll("%info%", var13)
                                          .replaceAll("%check%", var42));
                                    }

                                       if (Config.ALERTS_WEBHOOK_DESCRIPTION_FIELD) {
                                          final java.lang.String var72xArg0 = "Description";
                                          final java.lang.String var72xArg1 = var41;
                                          final java.lang.Boolean var72xArg2 = true;
                                          discordWebhook$EmbedObject.addField("Description", var72xArg1, var72xArg2);
                                    }

                                       if (Config.ALERTS_WEBHOOK_INFORMATION_FIELD) {
                                          final java.lang.String var73xArg0 = "Information";
                                          final java.lang.String var73xArg1 = var13;
                                          final java.lang.Boolean var73xArg2 = true;
                                          discordWebhook$EmbedObject.addField("Information", var73xArg1, var73xArg2);
                                    }

                                       if (Config.ALERTS_WEBHOOK_SERVER_NAME_FIELD) {
                                          final java.lang.String var74xArg0 = "Server Name";
                                          final java.lang.String serveR_NAME = Config.SERVER_NAME;
                                          final java.lang.Boolean var74xArg2 = true;
                                          discordWebhook$EmbedObject.addField("Server Name", serveR_NAME, var74xArg2);
                                    }

                                       if (Config.ALERTS_WEBHOOK_CLIENT_BRAND_FIELD) {
                                          final java.lang.String var75xArg0 = "Client Brand";
                                          final java.lang.String clientBrand = playerData2.getClientBrand();
                                          final java.lang.Boolean var75xArg2 = true;
                                          discordWebhook$EmbedObject.addField("Client Brand", clientBrand, var75xArg2);
                                    }

                                       if (Config.ALERTS_WEBHOOK_CLIENT_VERSION_FIELD) {
                                          final java.lang.String var77xArg0 = "Client Version";
                                          final java.lang.String releaseName2 = playerData2.getUser().getClientVersion().getReleaseName();
                                          final java.lang.Boolean var77xArg2 = true;
                                          discordWebhook$EmbedObject.addField("Client Version", releaseName2, var77xArg2);
                                    }

                                       if (Config.ALERTS_WEBHOOK_PING_TPS_FIELD) {
                                          StringBuilder stringBuilder4 = new StringBuilder();

                                          ConnectionProcessor connectionProcessor = playerData2.getConnectionProcessor();

                                          stringBuilder4 = stringBuilder4.append(connectionProcessor.getKeepAlivePing()).append("ms | ");
                                          final java.lang.Long var80xArg0 = var20;
                                          final java.lang.Double tps3 = ServerUtil.getTPS(var80xArg0);
                                          final java.lang.String var82xArg0 = "Ping | TPS";
                                          final java.lang.String var82xArg1 = stringBuilder4.append(MathUtil.trim(tps3)).toString();
                                          final java.lang.Boolean var82xArg2 = true;
                                          discordWebhook$EmbedObject.addField("Ping | TPS", var82xArg1, var82xArg2);
                                    }

                                       if (Config.ALERTS_WEBHOOK_LOCATION_FIELD) {
                                          StringBuilder stringBuilder5 = new StringBuilder().append("(").append(name4).append(", ");

                                          PositionProcessor positionProcessor = playerData2.getPositionProcessor();

                                          stringBuilder5 = stringBuilder5.append(positionProcessor.getBlockX()).append(", ");

                                          positionProcessor = playerData2.getPositionProcessor();

                                          stringBuilder5 = stringBuilder5.append(positionProcessor.getBlockY()).append(", ");

                                          positionProcessor = playerData2.getPositionProcessor();

                                          final java.lang.String var89xArg0 = "Location";
                                          final java.lang.String var89xArg1 = stringBuilder5.append(positionProcessor.getBlockZ()).append(")").toString();
                                          final java.lang.Boolean var89xArg2 = true;
                                          discordWebhook$EmbedObject.addField("Location", var89xArg1, var89xArg2);
                                    }

                                       discordWebhook.addEmbed(discordWebhook$EmbedObject);
                                       if (!Config.ALERTS_WEBHOOK_CONTENT.equals("")) {
                                          String var120x = Config.ALERTS_WEBHOOK_CONTENT
                                          .replace("%player%", username)
                                          .replaceAll("%check%", var42)
                                          .replaceAll("%max-vl%", var51)
                                          .replaceAll("%server-name%", Config.SERVER_NAME)
                                          .replaceAll("%client-brand%", playerData2.getClientBrand())
                                          .replaceAll("%x%", var43)
                                          .replaceAll("%y%", var44);

                                          double cps2 = playerData2.getClickProcessor().getCps();
                                          java.lang.Long var10007xArg0_ = null;
                                          java.lang.Double var10007xArg1_ = null;
                                          final java.lang.Integer var10007xArg2_ = 2;
                                          var10007xArg1_ = cps2;
                                          var10007xArg0_ = var28;

                                          String var121x = var120x.replaceAll(
                                          "%cps%",
                                          Double.toString(MathUtil.round(var10007xArg0_, var10007xArg1_, var10007xArg2_))
                                       );
                                          final java.lang.String var94xArg0 = abstractCheck2.getCategory().toLowerCase();
                                          final java.lang.Long var94xArg1 = var24;

                                          String var123x = var121x.replaceAll(
                                          "%category%", LogUtil.capitalize(var94xArg0, var94xArg1)
                                       )
                                          .replaceAll("%z%", var45).replaceAll("%uuid%", playerData2.getPlayer().getUniqueId().toString())
                                          .replaceAll("%world%", name4)
                                          .replaceAll("%vl%", var49)
                                          .replaceAll("%cps%", var53);
                                          final java.lang.Long var96xArg0 = var26;
                                          String var124x = var123x.replaceAll("%complex-type%", abstractCheck2.getCheckInfo(var96xArg0).complexType())
                                          .replaceAll("%version%", releaseName)
                                          .replaceAll("%total-violations%", var50)
                                          .replaceAll("%ping%", var47);

                                          CombatProcessor combatProcessor5 = playerData2.getCombatProcessor();

                                          String var147x;
                                          if (combatProcessor5.getTrackedPlayer() == null) {
                                             var147x = "None";
                                       } else {
                                             var147x = playerData2.getCombatProcessor().getTrackedPlayer().getName();
                                       }

                                          String var125x = var124x.replaceAll("%opponennt%", var147x).replaceAll("%description%", var41);
                                          final java.lang.Long var101xArg0 = var26;
                                          String var149x;
                                          if (abstractCheck2.getCheckInfo(var101xArg0).experimental()) {
                                             short var155x = (short)var31x;
                                             java.lang.Integer var156xArg0 = null;
                                             java.lang.Integer var156xArg1 = null;
                                             final java.lang.String experimentaL_SYMBOL9 = Config.EXPERIMENTAL_SYMBOL;
                                             final java.lang.Integer var156xArg3 = Integer.valueOf((short)var32x);
                                             var156xArg1 = Integer.valueOf(var155x);
                                             var156xArg0 = var30;

                                             var149x = ColorUtil.translate(
                                             var156xArg0, var156xArg1, experimentaL_SYMBOL9, var156xArg3
                                          );
                                       } else {
                                             var149x = "";
                                       }

                                          String var126x = var125x.replaceAll("%dev%", var149x);

                                          final java.lang.Long var103xArg0 = var26;

                                          discordWebhook.setContent(var126x.replaceAll("%type%", Character.toString(abstractCheck2.getCheckInfo(var103xArg0).type()))
                                          .replaceAll("%tps%", var48)
                                          .replaceAll("%info%", var13)
                                          .replaceAll("%check%", var42));
                                    }

                                       try {
                                          if (Config.Vulcan_y4 && Vulcan.INSTANCE.method_f68414393973() < Config.Vulcan_Qk) {
                                             discordWebhook.execute((Long)var22);
                                             Vulcan.INSTANCE.method_70ae2d1514ac(Vulcan.INSTANCE.method_f68414393973() + 1);
                                       } else {
                                             discordWebhook.execute((Long)var22);
                                       }
                                    } catch (Exception exception) {
                                    }
                                 }
                              }))
                              );
                           }
                        }

                        map = Config.PUNISHABLE;

                        if ((Boolean)map.get(abstractCheck2.getCheckKeyPacked())) {
                           final java.lang.Long var173Arg0 = xorValue9;
                           if (!abstractCheck2.getCheckInfo(var173Arg0).experimental()) {
                              if (Config.IGNORE_IN_JUDGEMENT_DAY && JDay.isInBanWave(playerData2.getPlayer(), (Long)xorValue5)) {
                                 return;
                              }

                              if (vl >= var39 && playerData2.getPlayer().isOnline()) {
                                 Vulcan.INSTANCE.getPunishmentManager().handlePunishment((Long)xorValue10, abstractCheck2, playerData2);
                              }
                           }
                        }
                     }
                  }
               }
            }
         } }
   }

   public void handleApiAlert(long var1, Player player, String var4, String var5, String var6) {
      long var15 = var1;

      String var14 = var4;
      String var11 = var5;
      String var12 = var6;
      var15 = a ^ var15;
      long xorValue12 = var15 ^ 82661418601432L;
      long xorValue13 = var15 ^ 13688633005838L;
      long xorValue14 = var15 ^ 109401774481698L;
      int var21 = (int)((var15 ^ 109401774481698L) >>> 32);
      int var22 = (int)(xorValue14 << 32 >>> 48);
      int var23 = (int)(xorValue14 << 48 >>> 48);

      PlayerData playerData = Vulcan.INSTANCE.getPlayerDataManager().getPlayerData((org.bukkit.entity.Player)(player));
      { if (playerData == null) { return; }
         {
            if ((playerData.getPlayer() != null && Config.IGNORE_FLOODGATE && Vulcan.INSTANCE.isFloodgate1())
               && FloodgateAPI.isBedrockPlayer(playerData.getPlayer())
               || (playerData.getPlayer() != null && Config.IGNORE_FLOODGATE && Vulcan.INSTANCE.isFloodgate2())
               && FloodgateApi.getInstance().isFloodgatePlayer(playerData.getPlayer().getUniqueId())) {
               return;
            }

            if ((!Config.IGNORE_VIVECRAFT || !playerData.getClientBrand().toLowerCase().contains("vivecraft"))
               && (!Config.IGNORE_GEYSER_CLIENT_BRAND || !playerData.getClientBrand().toLowerCase().contains("geyser"))) {
               if ((playerData.getPlayer() != null && Config.IGNORE_GEYSER_UUIDS) && playerData.getPlayer().getUniqueId().toString().startsWith("00000")
                  || (playerData.getPlayer() != null && Config.IGNORE_GEYSER_PREFIXES) && playerData.getPlayer().getName().startsWith(Config.IGNORE_GEYSER_PREFIX)) {
                  return;
               }

               String username2 = playerData.getUsername();

               String var27 = MathUtil.trim((Double)playerData.getPositionProcessor().getX());

               String var28 = MathUtil.trim((Double)playerData.getPositionProcessor().getY());

               String var29 = MathUtil.trim((Double)playerData.getPositionProcessor().getZ());

               String name2 = playerData.getPlayer().getWorld().getName();

               String var31 = Integer.toString(PlayerUtil.getPing(playerData.getPlayer()));
               final java.lang.Long var66Arg0 = xorValue13;

               String var32 = MathUtil.trim((Double)ServerUtil.getTPS(var66Arg0));
               String var33 = Integer.toString(playerData.getTotalViolations());

               String releaseName = playerData.getUser().getClientVersion().getReleaseName();

               String var35 = MathUtil.trim((Double)playerData.getClickProcessor().getCps());
               if (Config.ALERTS_TO_CONSOLE) {
                  short var114 = (short)var22;
                  java.lang.Integer var10005Slot0 = null;
                  java.lang.Integer var10005Slot1 = null;
                  java.lang.String alertS_CONSOLE_FORMAT2 = Config.ALERTS_CONSOLE_FORMAT;
                  java.lang.Integer var10005Slot3 = Integer.valueOf((short)var23);
                  var10005Slot1 = Integer.valueOf(var114);
                  var10005Slot0 = var21;

                  String var109 = ColorUtil.translate(var10005Slot0, var10005Slot1, alertS_CONSOLE_FORMAT2, var10005Slot3)
                  .replace("%player%", username2)
                  .replaceAll("%check%", var14)
                  .replaceAll("%type%", var11)
                  .replaceAll("%info%", var12)
                  .replaceAll("%server-name%", Config.SERVER_NAME)
                  .replaceAll("%cps%", var35)
                  .replaceAll("%client-brand%", playerData.getClientBrand())
                  .replaceAll("%x%", var27)
                  .replaceAll("%y%", var28);

                  CombatProcessor combatProcessor = playerData.getCombatProcessor();

                  String var118;
                  if (combatProcessor.getTrackedPlayer() == null) {
                     var118 = "None";
                  } else {
                     combatProcessor = playerData.getCombatProcessor();

                     var118 = combatProcessor.getTrackedPlayer().getName();
                  }

                  ServerUtil.log(var109.replaceAll("%opponennt%", var118)
                     .replaceAll("%z%", var29)
                     .replaceAll("%world%", name2)
                     .replaceAll("%total-violations%", var33)
                     .replaceAll("%ping%", var31)
                     .replaceAll("%tps%", var32)
                     .replaceAll("%version%", releaseName), (Long)xorValue12);
                  if (!this.alertsEnabled.isEmpty()) {
                     short var115 = (short)var22;
                     java.lang.Integer var10005Slot0_ = null;
                     java.lang.Integer var10005Slot1_ = null;
                     java.lang.String alertS_FORMAT2 = Config.ALERTS_FORMAT;
                     java.lang.Integer var10005Slot3_ = Integer.valueOf((short)var23);
                     var10005Slot1_ = Integer.valueOf(var115);
                     var10005Slot0_ = var21;

                     String var36 = ColorUtil.translate(var10005Slot0_, var10005Slot1_, alertS_FORMAT2, var10005Slot3_);
                     if (Vulcan.INSTANCE.isPlaceHolderAPI()) {
                        var36 = PlaceholderAPI.setPlaceholders(playerData.getPlayer(), var36);
                     }

                     short var10003 = (short)var22;
                     java.lang.Integer var10007Arg0 = null;
                     java.lang.Integer var10007Arg1 = null;
                     final java.lang.String var10007Arg2 = var36;
                     final java.lang.Integer var10007Arg3 = Integer.valueOf((short)var23);
                     var10007Arg1 = Integer.valueOf(var10003);
                     var10007Arg0 = var21;

                     String var120 = ColorUtil.translate(var10007Arg0, var10007Arg1, var10007Arg2, var10007Arg3)
                     .replace("%player%", username2)
                     .replaceAll("%ping%", var31)
                     .replaceAll("%tps%", var32)
                     .replaceAll("%client-brand%", playerData.getClientBrand())
                     .replaceAll("%info%", var12)
                     .replaceAll("%cps%", var35)
                     .replaceAll("%server-name%", Config.SERVER_NAME)
                     .replaceAll("%x%", var27)
                     .replaceAll("%y%", var28)
                     .replaceAll("%z%", var29);

                     CombatProcessor combatProcessor2 = playerData.getCombatProcessor();

                     String var128;
                     if (combatProcessor2.getTrackedPlayer() == null) {
                        var128 = "None";
                     } else {
                        combatProcessor2 = playerData.getCombatProcessor();

                        var128 = combatProcessor2.getTrackedPlayer().getName();
                     }

                     String var121 = var120.replaceAll("%opponennt%", var128);

                     TextComponent textComponent = new TextComponent(
                        TextComponent.fromLegacyText(
                        var121.replaceAll("%world%", name2)
                        .replaceAll("%total-violations%", var33)
                        .replaceAll("%check%", var14)
                        .replaceAll("%version%", releaseName)
                        .replaceAll("%type%", var11)
                     )
                     );
                     TextComponent textComponent2 = textComponent;

                     for (String var39 : ((java.lang.Iterable<String>) (java.lang.Iterable<?>) Config.ALERTS_CLICK_COMMANDS)) {
                        Action action = Action.RUN_COMMAND;

                        String var130 = var39.replace("%player%", playerData.getPlayer().getName());

                        textComponent2.setClickEvent(new ClickEvent(action, var130.replaceAll("%uuid%", playerData.getPlayer().getUniqueId().toString())));
                     }

                     StringBuilder stringBuilder6 = new StringBuilder();
                     int alertS_HOVER_MESSAGESSize2 = Config.ALERTS_HOVER_MESSAGES.size();
                     int var40 = 1;

                     for (String var42 : ((java.lang.Iterable<String>) (java.lang.Iterable<?>) Config.ALERTS_HOVER_MESSAGES)) {
                        if (var40 == alertS_HOVER_MESSAGESSize2) {
                           stringBuilder6.append(var42);
                        } else {
                           stringBuilder6.append(var42).append("\n");
                        }

                        var40++;
                     }

                     String var116 = stringBuilder6.toString();
                     var10003 = (short)var22;
                     java.lang.Integer var10005Slot0__ = null;
                     java.lang.Integer var10005Slot1__ = null;

                     java.lang.Integer var10005Slot3__ = Integer.valueOf((short)var23);
                     var10005Slot1__ = Integer.valueOf(var10003);
                     var10005Slot0__ = var21;

                     String var101 = ColorUtil.translate(var10005Slot0__, var10005Slot1__, var116, var10005Slot3__);
                     if (Vulcan.INSTANCE.isPlaceHolderAPI()) {
                        var101 = PlaceholderAPI.setPlaceholders(playerData.getPlayer(), var101);
                     }

                     String var111 = var101.replace("%player%", username2)
                     .replaceAll("%check%", var14)
                     .replaceAll("%server-name%", Config.SERVER_NAME)
                     .replaceAll("%client-brand%", playerData.getClientBrand())
                     .replaceAll("%x%", var27)
                     .replaceAll("%y%", var28)
                     .replaceAll("%z%", var29)
                     .replaceAll("%world%", name2)
                     .replaceAll("%cps%", var35)
                     .replaceAll("%version%", releaseName)
                     .replaceAll("%total-violations%", var33)
                     .replaceAll("%combat-violations%", Integer.toString(playerData.getCombatViolations()))
                     .replaceAll("%movement-violations%", Integer.toString(playerData.getMovementViolations()))
                     .replaceAll("%player-violations%", Integer.toString(playerData.getPlayerViolations()))
                     .replaceAll("%ping%", var31);

                     combatProcessor = playerData.getCombatProcessor();

                     String var123;
                     if (combatProcessor.getTrackedPlayer() == null) {
                        var123 = "None";
                     } else {
                        combatProcessor = playerData.getCombatProcessor();

                        var123 = combatProcessor.getTrackedPlayer().getName();
                     }

                     String var112 = var111.replaceAll("%opponennt%", var123);

                     String var117 = var112.replaceAll("%type%", var11).replaceAll("%tps%", var32).replaceAll("%info%", var12).replaceAll("%check%", var14);
                     var10003 = (short)var22;
                     java.lang.Integer var10005Slot0___ = null;
                     java.lang.Integer var10005Slot1___ = null;

                     java.lang.Integer var10005Slot3___ = Integer.valueOf((short)var23);
                     var10005Slot1___ = Integer.valueOf(var10003);
                     var10005Slot0___ = var21;

                     String var102 = ColorUtil.translate(var10005Slot0___, var10005Slot1___, var117, var10005Slot3___);

                     if (ServerUtil.isHigherThan1_16()) {
                        textComponent2.setHoverEvent(new HoverEvent(net.md_5.bungee.api.chat.HoverEvent.Action.SHOW_TEXT, TextComponent.fromLegacyText(var102)));
                     } else {
                        textComponent2.setHoverEvent(new HoverEvent(net.md_5.bungee.api.chat.HoverEvent.Action.SHOW_TEXT, new ComponentBuilder(var102).create()));
                     }

                     if (Config.ASYNC_ALERTS) {
                        this.alertsEnabled.forEach(((java.util.function.Consumer<org.bukkit.entity.Player>) (var1x -> var1x.spigot().sendMessage(textComponent2))));
                     } else {
                        SchedulerUtil.runTask((Runnable)(((java.lang.Runnable) (() -> this.alertsEnabled.forEach(((java.util.function.Consumer<org.bukkit.entity.Player>) (var1xx -> var1xx.spigot().sendMessage(textComponent2))))))));
                     }
                  }

                  if (!Config.ALERTS_CUSTOM_COMMANDS.isEmpty()) {
                     if (Vulcan.INSTANCE.isPlaceHolderAPI()) {
                        final java.lang.Runnable runnable3 = ((java.lang.Runnable) (() -> Config.ALERTS_CUSTOM_COMMANDS
                           .forEach(
                           ((java.util.function.Consumer<java.lang.String>) (var13x -> {
                              long var16 = 0x34A894B33179L;

                              Player var10000x = playerData.getPlayer();
                              String var10001x = var13x.replace("%player%", username2)
                              .replaceAll("%client-brand%", playerData.getClientBrand())
                              .replaceAll("%server-name%", Config.SERVER_NAME)
                              .replaceAll("%info%", var12)
                              .replaceAll("%check%", var14)
                              .replaceAll("%ping%", var31)
                              .replaceAll("%x%", var27);

                              CombatProcessor combatProcessor6 = playerData.getCombatProcessor();

                              String var27x;
                              if (combatProcessor6.getTrackedPlayer() == null) {
                                 var27x = "None";
                           } else {
                                 combatProcessor6 = playerData.getCombatProcessor();

                                 var27x = combatProcessor6.getTrackedPlayer().getName();
                           }

                              var10001x = var10001x.replaceAll("%opponennt%", var27x);

                              ServerUtil.dispatchCommand(PlaceholderAPI.setPlaceholders(
                              var10000x,
                              var10001x.replaceAll("%y%", var28)
                              .replaceAll("%z%", var29)
                              .replaceAll("%cps%", var35)
                              .replaceAll("%world%", name2)
                              .replaceAll("%total-violations%", Integer.toString(playerData.getTotalViolations()))
                              .replaceAll("%tps%", var32)
                              .replaceAll("%version%", releaseName)
                              .replaceAll("%type%", var11)
                           ), (Long)var16);
                        }))
                        )));
                        SchedulerUtil.runTask(runnable3);
                     } else {
                        final java.lang.Runnable runnable4 = ((java.lang.Runnable) (() -> Config.ALERTS_CUSTOM_COMMANDS
                           .forEach(
                           ((java.util.function.Consumer<java.lang.String>) (var13x -> {
                              long var16 = 0x34A894B33179L;
                              String var10000x = var13x.replace("%player%", username2)
                              .replaceAll("%client-brand%", playerData.getClientBrand())
                              .replaceAll("%server-name%", Config.SERVER_NAME)
                              .replaceAll("%info%", var12);

                              CombatProcessor combatProcessor7 = playerData.getCombatProcessor();

                              String var26x;
                              if (combatProcessor7.getTrackedPlayer() == null) {
                                 var26x = "None";
                           } else {
                                 combatProcessor7 = playerData.getCombatProcessor();

                                 var26x = combatProcessor7.getTrackedPlayer().getName();
                           }

                              var10000x = var10000x.replaceAll("%opponennt%", var26x);

                              ServerUtil.dispatchCommand(var10000x.replaceAll("%check%", var14)
                              .replaceAll("%ping%", var31)
                              .replaceAll("%x%", var27)
                              .replaceAll("%y%", var28)
                              .replaceAll("%z%", var29)
                              .replaceAll("%cps%", var35)
                              .replaceAll("%world%", name2)
                              .replaceAll("%total-violations%", Integer.toString(playerData.getTotalViolations()))
                              .replaceAll("%tps%", var32)
                              .replaceAll("%version%", releaseName)
                              .replaceAll("%type%", var11), (Long)var16);
                        }))
                        )));
                        SchedulerUtil.runTask(runnable4);
                     }
                  }
               }
            }
         } }
   }

   private String getSeverity(long var1, int var3) {
      long var8 = var1;

      var8 = a ^ var8;
      long xorValue15 = var8 ^ 80376906811127L;
      int var11 = (int)((var8 ^ 80376906811127L) >>> 32);
      int var12 = (int)(xorValue15 << 32 >>> 48);
      int var13 = (int)(xorValue15 << 48 >>> 48);
      switch (var3) {
         case 1:
         short var34 = (short)var12;
         java.lang.Integer var43Arg0 = null;
         java.lang.Integer var43Arg1 = null;
         final java.lang.String alertS_SEVERITY_COLOR_1 = Config.ALERTS_SEVERITY_COLOR_1;
         final java.lang.Integer var43Arg3 = Integer.valueOf((short)var13);
         var43Arg1 = Integer.valueOf(var34);
         var43Arg0 = var11;

         return ColorUtil.translate(var43Arg0, var43Arg1, alertS_SEVERITY_COLOR_1, var43Arg3);
         case 2:
         short var33 = (short)var12;
         java.lang.Integer var42Arg0 = null;
         java.lang.Integer var42Arg1 = null;
         final java.lang.String alertS_SEVERITY_COLOR_2 = Config.ALERTS_SEVERITY_COLOR_2;
         final java.lang.Integer var42Arg3 = Integer.valueOf((short)var13);
         var42Arg1 = Integer.valueOf(var33);
         var42Arg0 = var11;

         return ColorUtil.translate(var42Arg0, var42Arg1, alertS_SEVERITY_COLOR_2, var42Arg3);
         case 3:
         short var32 = (short)var12;
         java.lang.Integer var41Arg0 = null;
         java.lang.Integer var41Arg1 = null;
         final java.lang.String alertS_SEVERITY_COLOR_3 = Config.ALERTS_SEVERITY_COLOR_3;
         final java.lang.Integer var41Arg3 = Integer.valueOf((short)var13);
         var41Arg1 = Integer.valueOf(var32);
         var41Arg0 = var11;

         return ColorUtil.translate(var41Arg0, var41Arg1, alertS_SEVERITY_COLOR_3, var41Arg3);
         case 4:
         short var31 = (short)var12;
         java.lang.Integer var40Arg0 = null;
         java.lang.Integer var40Arg1 = null;
         final java.lang.String alertS_SEVERITY_COLOR_4 = Config.ALERTS_SEVERITY_COLOR_4;
         final java.lang.Integer var40Arg3 = Integer.valueOf((short)var13);
         var40Arg1 = Integer.valueOf(var31);
         var40Arg0 = var11;

         return ColorUtil.translate(var40Arg0, var40Arg1, alertS_SEVERITY_COLOR_4, var40Arg3);
         case 5:
         short var30 = (short)var12;
         java.lang.Integer var39Arg0 = null;
         java.lang.Integer var39Arg1 = null;
         final java.lang.String alertS_SEVERITY_COLOR_5 = Config.ALERTS_SEVERITY_COLOR_5;
         final java.lang.Integer var39Arg3 = Integer.valueOf((short)var13);
         var39Arg1 = Integer.valueOf(var30);
         var39Arg0 = var11;

         return ColorUtil.translate(var39Arg0, var39Arg1, alertS_SEVERITY_COLOR_5, var39Arg3);
         case 6:
         short var29 = (short)var12;
         java.lang.Integer var38Arg0 = null;
         java.lang.Integer var38Arg1 = null;
         final java.lang.String alertS_SEVERITY_COLOR_6 = Config.ALERTS_SEVERITY_COLOR_6;
         final java.lang.Integer var38Arg3 = Integer.valueOf((short)var13);
         var38Arg1 = Integer.valueOf(var29);
         var38Arg0 = var11;

         return ColorUtil.translate(var38Arg0, var38Arg1, alertS_SEVERITY_COLOR_6, var38Arg3);
         case 7:
         short var28 = (short)var12;
         java.lang.Integer var37Arg0_ = null;
         java.lang.Integer var37Arg1 = null;
         final java.lang.String alertS_SEVERITY_COLOR_7 = Config.ALERTS_SEVERITY_COLOR_7;
         final java.lang.Integer var37Arg3 = Integer.valueOf((short)var13);
         var37Arg1 = Integer.valueOf(var28);
         var37Arg0_ = var11;

         return ColorUtil.translate(var37Arg0_, var37Arg1, alertS_SEVERITY_COLOR_7, var37Arg3);
         case 8:
         short var27 = (short)var12;
         java.lang.Integer var36Arg0_ = null;
         java.lang.Integer var36Arg1_ = null;
         final java.lang.String alertS_SEVERITY_COLOR_8 = Config.ALERTS_SEVERITY_COLOR_8;
         final java.lang.Integer var36Arg3 = Integer.valueOf((short)var13);
         var36Arg1_ = Integer.valueOf(var27);
         var36Arg0_ = var11;

         return ColorUtil.translate(var36Arg0_, var36Arg1_, alertS_SEVERITY_COLOR_8, var36Arg3);
         case 9:
         short var26 = (short)var12;
         java.lang.Integer var35Arg0 = null;
         java.lang.Integer var35Arg1 = null;
         final java.lang.String alertS_SEVERITY_COLOR_9 = Config.ALERTS_SEVERITY_COLOR_9;
         final java.lang.Integer var35Arg3 = Integer.valueOf((short)var13);
         var35Arg1 = Integer.valueOf(var26);
         var35Arg0 = var11;

         return ColorUtil.translate(var35Arg0, var35Arg1, alertS_SEVERITY_COLOR_9, var35Arg3);
         case 10:
         short var25 = (short)var12;
         java.lang.Integer var10005Arg0_ = null;
         java.lang.Integer var10005Arg1_ = null;
         final java.lang.String alertS_SEVERITY_COLOR_10 = Config.ALERTS_SEVERITY_COLOR_10;
         final java.lang.Integer var10005Arg3_ = Integer.valueOf((short)var13);
         var10005Arg1_ = Integer.valueOf(var25);
         var10005Arg0_ = var11;

         return ColorUtil.translate(var10005Arg0_, var10005Arg1_, alertS_SEVERITY_COLOR_10, var10005Arg3_);
         default:
         return "";
      }
   }

   public void sendMessage(String var1) {
      String var6 = var1;
      this.alertsEnabled.forEach(((java.util.function.Consumer<org.bukkit.entity.Player>) (var1x -> {
            long var10001 = 0xB240449D5C6L;
            int var4 = (int)((0xB240449D5C6L) >>> 32);
            int var5 = (int)(var10001 << 32 >>> 48);
            int var6x = (int)(var10001 << 48 >>> 48);
            short var10002 = (short)var5;
            java.lang.Integer var10006Arg0___ = null;
            java.lang.Integer var10006Arg1___ = null;
            final java.lang.String var10006Arg2__ = var6;
            final java.lang.Integer var10006Arg3__ = Integer.valueOf((short)var6x);
            var10006Arg1___ = Integer.valueOf(var10002);
            var10006Arg0___ = var4;

            var1x.sendMessage(ColorUtil.translate(var10006Arg0___, var10006Arg1___, var10006Arg2__, var10006Arg3__));
      })));
   }

   private void sendPluginMessage(Player player, long var2, String var4) { if (!(Config.PLUGIN_MESSAGING)) { return; }

      ByteArrayDataOutput byteArrayDataOutput = ByteStreams.newDataOutput();

      byteArrayDataOutput.writeUTF("alert");
      byteArrayDataOutput.writeUTF(var4);
      player.sendPluginMessage(Vulcan.INSTANCE.getPlugin(), "vulcan:bungee", byteArrayDataOutput.toByteArray());
   }

   public Set<Player> getAlertsEnabled() {
      return this.alertsEnabled;
   }

   public Set<Player> getVerboseEnabled() {
      return this.verboseEnabled;
   }

   public static void setAlertManagerControlState(boolean var0) {
      Vulcan__ = var0;
   }

   // Legacy entry retained for reflective and external callers.
   public static void method_39b52128690e(boolean var0) {
      setAlertManagerControlState(var0);
   }

   public static boolean getAlertManagerControlState() {
      return Vulcan__;
   }

   // Legacy entry retained for reflective and external callers.
   public static boolean method_0f3a3660f1cd() {
      return getAlertManagerControlState();
   }

   public static boolean method_fbec83c88d67() {
      return true;
   }

   private static Exception a(Exception exception2) {
      return exception2;
   }
}
