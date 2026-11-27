package me.frep.vulcan.spigot.punishment;

import com.google.common.io.ByteArrayDataOutput;
import com.google.common.io.ByteStreams;
import java.awt.Color;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ThreadLocalRandom;
import me.clip.placeholderapi.PlaceholderAPI;
import me.frep.vulcan.api.event.VulcanDiscordWebhookPunishEvent;
import me.frep.vulcan.api.event.VulcanPunishEvent;
import me.frep.vulcan.api.event.VulcanPunishmentLogCreateEvent;
import me.frep.vulcan.spigot.config.Stats;
import me.frep.vulcan.spigot.util.LogUtil;
import me.frep.vulcan.spigot.util.ServerUtil;
import me.frep.vulcan.spigot.data.processor.PositionProcessor;
import me.frep.vulcan.spigot.util.ColorUtil;
import me.frep.vulcan.spigot.util.discord.DiscordWebhook$EmbedObject;
import me.frep.vulcan.spigot.data.processor.ConnectionProcessor;
import me.frep.vulcan.spigot.PunishmentCommandTask;
import me.frep.vulcan.spigot.util.discord.DiscordWebhook;
import me.frep.vulcan.spigot.data.processor.ClickProcessor;
import me.frep.vulcan.spigot.Vulcan;
import me.frep.vulcan.spigot.check.AbstractCheck;
import me.frep.vulcan.spigot.config.Config;
import me.frep.vulcan.spigot.data.PlayerData;
import me.frep.vulcan.spigot.data.processor.CombatProcessor;
import me.frep.vulcan.spigot.alert.AlertManager;
import me.frep.vulcan.spigot.util.MathUtil;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.plugin.Plugin;

public class PunishmentManager {
   private static String Vulcan_v = "PgNzo";
   private static final long a = 140011853447043L;
   private static final String[] b = new String[]{
      ", ",
      "%%__RESOURCE__%%",
      "%uuid%",
      "Ping | TPS",
      "%category%",
      "Server Name",
      "%player%",
      "%opponennt%",
      "%opponennt%",
      "punishments",
      "%server-name%",
      "%complex-type%",
      "%tps%",
      "%vl%",
      "%opponent%",
      "%vl%",
      "%z%",
      ", ",
      "punishment",
      "%complex-type%",
      "%prefix%",
      "%player%",
      "%client-version%",
      "%punishment-id",
      "%check%",
      "%%__USER__%%",
      "%type%",
      "Description",
      "vulcan:bungee",
      "None",
      "%world%",
      "%client-brand%",
      "%name%",
      "%server-name%",
      "ms | ",
      "%type%",
      "insert-url-here",
      "None",
      "%description%",
      "%uuid%",
      "%x%",
      "Client Version",
      "%description%",
      "%ping%",
      "%punishment-id",
      "%y%",
      "Client Brand",
      "%world%",
      "%dev%",
      "%%__NONCE__%%",
      "%prefix%",
      "%client-version%",
      "%check%",
      "vulcan.bypass.",
      "%opponent%",
      "%category%",
      "%version%",
      "%total-violations%",
      "%tps%",
      "Location",
      "%client-brand%"
   };

   public void handlePunishment(long var1, AbstractCheck abstractCheck, PlayerData playerData) {
      long var9 = var1;
      AbstractCheck abstractCheck2 = abstractCheck;
      PlayerData playerData2 = playerData;
      var9 = a ^ var9;
      long xorValue = var9 ^ 55663394843124L;
      long xorValue2 = var9 ^ 102139156429035L;
      long xorValue3 = var9 ^ 53092757515056L;
      long xorValue4 = var9 ^ 109469608603197L;
      Map map = Config.PUNISHABLE;

      { if ((!((Boolean)map.get(abstractCheck2.getCheckKeyPacked())) || playerData2.getPlayer() == null)) { return; }
         {
            if (System.currentTimeMillis() - playerData2.getLastPunishment() < Config.PUNISHMENT_DELAY) {
               return;
            }

            playerData2.setLastPunishment((Long)System.currentTimeMillis());

            Player player = playerData2.getPlayer();
            StringBuilder stringBuilder = new StringBuilder();

            stringBuilder = stringBuilder.append("vulcan.bypass.");

            if (player.hasPermission(stringBuilder.append(abstractCheck2.getCheckKeyPacked().toLowerCase()).toString())) {
               return;
            }

            if (Config.ENABLE_API) {
               VulcanPunishEvent vulcanPunishEvent = new VulcanPunishEvent(playerData2.getPlayer(), abstractCheck2);
               Bukkit.getPluginManager().callEvent(vulcanPunishEvent);
               if (vulcanPunishEvent.isCancelled()) {
                  return;
               }
            }

            if (Config.PUNISHMENT_FILE_ENABLED) {
               LogUtil.logPunishment((Long)xorValue2, abstractCheck2, playerData2);
               if (Config.ENABLE_API) {
                  VulcanPunishmentLogCreateEvent vulcanPunishmentLogCreateEvent = new VulcanPunishmentLogCreateEvent(playerData2.getPlayer());
                  Bukkit.getPluginManager().callEvent(vulcanPunishmentLogCreateEvent);
               }
            }

            int var71 = ThreadLocalRandom.current().nextInt(50000);
            if ((Config.PUNISHMENT_WEBHOOK && !Config.PUNISHMENT_WEBHOOK_URL.equalsIgnoreCase("insert-url-here")) && (!new VulcanDiscordWebhookPunishEvent(playerData2.getPlayer()).isCancelled())) {
               Vulcan.INSTANCE
               .method_046ceea8e372()
               .execute(
                  ((java.lang.Runnable) (() -> {
                     long var4x = 0x64D733B5A3EAL;
                     long var6 = 0x185C96692D67L;
                     long var8 = 0x3BC5153BA2A6L;
                     long var10 = 0x68036AEA67ABL;
                     long var10001x = 0xB240449D5C6L;
                     int var12x = (int)((0xB240449D5C6L) >>> 32);
                     int var13x = (int)(var10001x << 32 >>> 48);
                     int var14 = (int)(var10001x << 48 >>> 48);
                     DiscordWebhook discordWebhook = new DiscordWebhook(Config.PUNISHMENT_WEBHOOK_URL);

                     discordWebhook.setAvatarUrl(Config.PUNISHMENT_WEBHOOK_AVATAR_URL);

                     discordWebhook.setUsername(Config.PUNISHMENT_WEBHOOK_USERNAME);

                     DiscordWebhook$EmbedObject discordWebhook$EmbedObject = new DiscordWebhook$EmbedObject();

                     String var18 = MathUtil.trim((Double)playerData2.getPositionProcessor().getX());

                     String var19x = MathUtil.trim((Double)playerData2.getPositionProcessor().getY());

                     String var20 = MathUtil.trim((Double)playerData2.getPositionProcessor().getZ());

                     String name2 = playerData2.getPlayer().getWorld().getName();

                     discordWebhook$EmbedObject.setTitle(Config.PUNISHMENT_WEBHOOK_TITLE);

                     String var89x = Config.PUNISHMENT_WEBHOOK_THUMBNAIL.replaceAll("%uuid%", playerData2.getPlayer().getUniqueId().toString());

                     discordWebhook$EmbedObject.setThumbnail(var89x.replace("%name%", playerData2.getUsername()));

                     discordWebhook$EmbedObject.setColor((Color)new Color(Config.PUNISHMENT_WEBHOOK_COLOR_R, Config.PUNISHMENT_WEBHOOK_COLOR_G, Config.PUNISHMENT_WEBHOOK_COLOR_B));

                     String var91x = Config.PUNISHMENT_WEBHOOK_DESCRIPTION.replace("%player%", playerData2.getUsername());
                     final java.lang.Long var40xArg0 = var10;

                     String var93x = var91x.replaceAll("%check%", abstractCheck2.getCheckInfo(var40xArg0).name())
                     .replaceAll("%server-name%", Config.SERVER_NAME).replaceAll("%uuid%", playerData2.getPlayer().getUniqueId().toString())
                     .replaceAll("%x%", var18)
                     .replaceAll("%y%", var19x);

                     ClickProcessor clickProcessor = playerData2.getClickProcessor();

                     String var94x = var93x.replaceAll("%tps%", Double.toString(clickProcessor.getCps()))
                     .replaceAll("%total-violations%", Integer.toString(playerData2.getTotalViolations()))
                     .replaceAll("%z%", var20)
                     .replaceAll("%world%", name2);
                     Map maX_VIOLATIONS = Config.MAX_VIOLATIONS;

                     String var95x = var94x.replaceAll("%vl%", Integer.toString((Integer)maX_VIOLATIONS.get(abstractCheck2.getCheckKeyPacked())))
                     .replaceAll("%client-brand%", playerData2.getClientBrand());
                     final java.lang.String var45xArg0 = abstractCheck2.getCategory().toLowerCase();
                     final java.lang.Long var45xArg1 = var8;

                     String var97x = var95x.replaceAll("%category%", LogUtil.capitalize(var45xArg0, var45xArg1)).replaceAll("%world%", playerData2.getPlayer().getWorld().getName());
                     final java.lang.Long var47xArg0 = var10;

                     String var99x = var97x.replaceAll("%complex-type%", abstractCheck2.getCheckInfo(var47xArg0).complexType()).replaceAll("%version%", playerData2.getUser().getClientVersion().getReleaseName());

                     ConnectionProcessor connectionProcessor = playerData2.getConnectionProcessor();

                     String var100x = var99x.replaceAll("%ping%", Integer.toString(connectionProcessor.getKeepAlivePing()));

                     CombatProcessor combatProcessor = playerData2.getCombatProcessor();

                     String var113;
                     if (combatProcessor.getTrackedPlayer() == null) {
                        var113 = "None";
                  } else {
                        var113 = playerData2.getCombatProcessor().getTrackedPlayer().getName();
                  }

                     String var101x = var100x.replaceAll("%opponennt%", var113).replaceAll("%description%", abstractCheck2.getDescription());
                     final java.lang.Long var55xArg0 = var10;
                     String var115;
                     if (abstractCheck2.getCheckInfo(var55xArg0).experimental()) {
                        short var10004x = (short)var13x;
                        java.lang.Integer var10008Arg0 = null;
                        java.lang.Integer var10008Arg1 = null;
                        final java.lang.String experimentaL_SYMBOL = Config.EXPERIMENTAL_SYMBOL;
                        final java.lang.Integer var10008Arg3 = Integer.valueOf((short)var14);
                        var10008Arg1 = Integer.valueOf(var10004x);
                        var10008Arg0 = var12x;

                        var115 = ColorUtil.translate(var10008Arg0, var10008Arg1, experimentaL_SYMBOL, var10008Arg3);
                  } else {
                        var115 = "";
                  }

                     String var102x = var101x.replaceAll("%dev%", var115);
                     final java.lang.Long var57xArg0 = var10;
                     String var103x = var102x.replaceAll("%type%", Character.toString(abstractCheck2.getCheckInfo(var57xArg0).type()));
                     final java.lang.Long var58xArg0 = var4x;
                     final java.lang.Double tps2 = ServerUtil.getTPS(var58xArg0);

                     discordWebhook$EmbedObject.setDescription(var103x.replaceAll("%tps%", MathUtil.trim(tps2)).replaceAll("%check%", abstractCheck2.getName()));
                     if (Config.PUNISHMENT_WEBHOOK_DESCRIPTION_FIELD) {
                        final java.lang.String var61xArg0 = "Description";
                        final java.lang.String description2 = abstractCheck2.getDescription();
                        final java.lang.Boolean var61xArg2 = true;
                        discordWebhook$EmbedObject.addField("Description", description2, var61xArg2);
                  }

                     if (Config.PUNISHMENT_WEBHOOK_SERVER_NAME_FIELD) {
                        final java.lang.String var62xArg0 = "Server Name";
                        final java.lang.String serveR_NAME = Config.SERVER_NAME;
                        final java.lang.Boolean var62xArg2 = true;
                        discordWebhook$EmbedObject.addField("Server Name", serveR_NAME, var62xArg2);
                  }

                     if (Config.PUNISHMENT_WEBHOOK_CLIENT_BRAND_FIELD) {
                        final java.lang.String var63xArg0 = "Client Brand";
                        final java.lang.String clientBrand = playerData2.getClientBrand();
                        final java.lang.Boolean var63xArg2 = true;
                        discordWebhook$EmbedObject.addField("Client Brand", clientBrand, var63xArg2);
                  }

                     if (Config.PUNISHMENT_WEBHOOK_CLIENT_VERSION_FIELD) {
                        final java.lang.String var65xArg0 = "Client Version";
                        final java.lang.String releaseName = playerData2.getUser().getClientVersion().getReleaseName();
                        final java.lang.Boolean var65xArg2 = true;
                        discordWebhook$EmbedObject.addField("Client Version", releaseName, var65xArg2);
                  }

                     if (Config.PUNISHMENT_WEBHOOK_PING_TPS_FIELD) {
                        StringBuilder var10002x = new StringBuilder();

                        ConnectionProcessor connectionProcessor2 = playerData2.getConnectionProcessor();

                        var10002x = var10002x.append(connectionProcessor2.getKeepAlivePing()).append("ms | ");
                        final java.lang.Long var68xArg0 = var4x;
                        final java.lang.Double tps3 = ServerUtil.getTPS(var68xArg0);
                        final java.lang.String var70xArg0 = "Ping | TPS";
                        final java.lang.String var70xArg1 = var10002x.append(MathUtil.trim(tps3)).toString();
                        final java.lang.Boolean var70xArg2 = true;
                        discordWebhook$EmbedObject.addField("Ping | TPS", var70xArg1, var70xArg2);
                  }

                     if (Config.PUNISHMENT_WEBHOOK_LOCATION_FIELD) {
                        StringBuilder stringBuilder2 = new StringBuilder().append("(");

                        stringBuilder2 = stringBuilder2.append(playerData2.getPlayer().getWorld().getName()).append(", ");

                        PositionProcessor positionProcessor = playerData2.getPositionProcessor();

                        stringBuilder2 = stringBuilder2.append(positionProcessor.getBlockX()).append(", ");

                        PositionProcessor positionProcessor2 = playerData2.getPositionProcessor();

                        stringBuilder2 = stringBuilder2.append(positionProcessor2.getBlockY()).append(", ");

                        PositionProcessor positionProcessor3 = playerData2.getPositionProcessor();

                        final java.lang.String var78xArg0 = "Location";
                        final java.lang.String var78xArg1 = stringBuilder2.append(positionProcessor3.getBlockZ()).append(")").toString();
                        final java.lang.Boolean var78xArg2 = true;
                        discordWebhook$EmbedObject.addField("Location", var78xArg1, var78xArg2);
                  }

                     discordWebhook.addEmbed(discordWebhook$EmbedObject);
                     if (!Config.PUNISHMENTS_WEBHOOK_CONTENT.equals("")) {
                        String punishmentS_WEBHOOK_CONTENT = Config.PUNISHMENTS_WEBHOOK_CONTENT;

                        discordWebhook.setContent(punishmentS_WEBHOOK_CONTENT.replaceAll("%player%", playerData2.getUsername()));
                  }

                     try {
                        if (Config.Vulcan_y4) {
                           discordWebhook.execute((Long)var6);
                           Vulcan.INSTANCE.method_70ae2d1514ac(Vulcan.INSTANCE.method_f68414393973() + 1);
                     } else {
                           discordWebhook.execute((Long)var6);
                     }
                  } catch (Exception exception) {
                  }
               }))
               );
            }

            final java.lang.Long var37Arg0 = xorValue;

            final java.lang.Integer var37Arg2 = Stats.getPunishments() + 1;
            Stats.set(var37Arg0, "punishments", ((java.lang.Object) var37Arg2));
            if (!Config.PUNISHMENT_MESSAGE.equalsIgnoreCase("")) {
               if (Vulcan.INSTANCE.isPlaceHolderAPI()) {
                  AlertManager alertManager = Vulcan.INSTANCE.getAlertManager();

                  Player player2 = playerData2.getPlayer();
                  String var10002 = Config.PUNISHMENT_MESSAGE.replaceAll("%prefix%", Config.PREFIX).replaceAll("%punishment-id", Integer.toString(var71));

                  var10002 = var10002.replace("%player%", playerData2.getUsername());

                  var10002 = var10002.replaceAll("%uuid%", playerData2.getPlayer().getUniqueId().toString()).replaceAll("%server-name%", Config.SERVER_NAME);
                  final java.lang.String var41Arg0 = abstractCheck2.getCategory().toLowerCase();
                  final java.lang.Long var41Arg1 = xorValue3;
                  var10002 = var10002.replaceAll("%category%", LogUtil.capitalize(var41Arg0, var41Arg1));
                  final java.lang.Long var42Arg0 = xorValue4;
                  var10002 = var10002.replaceAll("%complex-type%", abstractCheck2.getCheckInfo(var42Arg0).complexType());
                  final java.lang.Long var43Arg0 = xorValue4;
                  var10002 = var10002.replaceAll("%description%", abstractCheck2.getCheckInfo(var43Arg0).description());
                  final java.lang.Long var44Arg0 = xorValue4;
                  String var98 = var10002.replaceAll("%check%", abstractCheck2.getCheckInfo(var44Arg0).name());

                  CombatProcessor combatProcessor3 = playerData2.getCombatProcessor();

                  String var103;
                  if (combatProcessor3.getTrackedPlayer() == null) {
                     var103 = "None";
                  } else {
                     combatProcessor3 = playerData2.getCombatProcessor();

                     var103 = combatProcessor3.getTrackedPlayer().getName();
                  }

                  var10002 = var98.replaceAll("%opponennt%", var103);

                  var10002 = var10002.replaceAll("%client-version%", playerData2.getUser().getClientVersion().getReleaseName())
                  .replaceAll("%client-brand%", playerData2.getClientBrand());
                  final java.lang.Long var50Arg0 = xorValue4;

                  alertManager.sendMessage(PlaceholderAPI.setPlaceholders(
                     player2,
                     var10002.replaceAll("%type%", Character.toString(abstractCheck2.getCheckInfo(var50Arg0).type()))
                     .replaceAll("%vl%", Integer.toString(abstractCheck2.getVl()))
                  ));
               } else {
                  AlertManager alertManager2 = Vulcan.INSTANCE.getAlertManager();

                  String var86 = Config.PUNISHMENT_MESSAGE
                  .replaceAll("%prefix%", Config.PREFIX)
                  .replaceAll("%server-name%", Config.SERVER_NAME)
                  .replaceAll("%punishment-id", Integer.toString(var71)).replace("%player%", playerData2.getUsername()).replaceAll("%uuid%", playerData2.getPlayer().getUniqueId().toString());
                  final java.lang.String var54Arg0 = abstractCheck2.getCategory().toLowerCase();
                  final java.lang.Long var54Arg1 = xorValue3;
                  String var87 = var86.replaceAll("%category%", LogUtil.capitalize(var54Arg0, var54Arg1));
                  final java.lang.Long var55Arg0 = xorValue4;
                  String var88 = var87.replaceAll("%complex-type%", abstractCheck2.getCheckInfo(var55Arg0).complexType());
                  final java.lang.Long var56Arg0 = xorValue4;
                  String var89 = var88.replaceAll("%description%", abstractCheck2.getCheckInfo(var56Arg0).description());

                  CombatProcessor combatProcessor4 = playerData2.getCombatProcessor();

                  String var101;
                  if (combatProcessor4.getTrackedPlayer() == null) {
                     var101 = "None";
                  } else {
                     combatProcessor4 = playerData2.getCombatProcessor();

                     var101 = combatProcessor4.getTrackedPlayer().getName();
                  }

                  String var90 = var89.replaceAll("%opponent%", var101);

                  final java.lang.Long var61Arg0 = xorValue4;

                  String var92 = var90.replaceAll("%check%", abstractCheck2.getCheckInfo(var61Arg0).name()).replaceAll("%client-version%", playerData2.getUser().getClientVersion().getReleaseName())
                  .replaceAll("%client-brand%", playerData2.getClientBrand());
                  final java.lang.Long var63Arg0 = xorValue4;

                  alertManager2.sendMessage(var92.replaceAll("%type%", Character.toString(abstractCheck2.getCheckInfo(var63Arg0).type()))
                     .replaceAll("%vl%", Integer.toString(abstractCheck2.getVl())));
               }
            }

            map = Config.BROADCAST_PUNISHMENT;

            boolean var72 = (Boolean)map.get(abstractCheck2.getCheckKeyPacked());
            if (var72) {
               Config.PUNISHMENT_BROADCAST
               .forEach(
                  ((java.util.function.Consumer<java.lang.String>) (var3x -> {
                     long var6 = 0x3BC5153BA2A6L;
                     long var8 = 0x68036AEA67ABL;

                     String var10000x = var3x.replace("%player%", playerData2.getPlayer().getName());

                     var10000x = var10000x.replaceAll("%client-version%", playerData2.getUser().getClientVersion().getReleaseName())
                     .replaceAll("%client-brand%", playerData2.getClientBrand());
                     final java.lang.Long var14Arg0 = var8;
                     var10000x = var10000x.replaceAll("%check%", abstractCheck2.getCheckInfo(var14Arg0).name())
                     .replaceAll("%server-name%", Config.SERVER_NAME);

                     String var26x = var10000x.replaceAll("%uuid%", playerData2.getPlayer().getUniqueId().toString());

                     CombatProcessor var10002x = playerData2.getCombatProcessor();

                     String var31x;
                     if (var10002x.getTrackedPlayer() == null) {
                        var31x = "None";
                  } else {
                        var10002x = playerData2.getCombatProcessor();

                        var31x = var10002x.getTrackedPlayer().getName();
                  }

                     var10000x = var26x.replaceAll("%opponent%", var31x);

                     final java.lang.Long var20Arg0 = var8;
                     var10000x = var10000x.replaceAll("%complex-type%", abstractCheck2.getCheckInfo(var20Arg0).complexType());
                     final java.lang.String var21Arg0 = abstractCheck2.getCategory().toLowerCase();
                     final java.lang.Long var21Arg1 = var6;
                     var10000x = var10000x.replaceAll("%category%", LogUtil.capitalize(var21Arg0, var21Arg1))
                     .replaceAll("%punishment-id", Integer.toString(var71));
                     final java.lang.Long var22xArg0 = var8;
                     var10000x = var10000x.replaceAll("%description%", abstractCheck2.getCheckInfo(var22xArg0).description());
                     final java.lang.Long var23xArg0 = var8;
                     ServerUtil.broadcast(
                     var10000x.replaceAll("%type%", Character.toString(abstractCheck2.getCheckInfo(var23xArg0).type()))
                  );
               }))
               );
            }

            map = Config.PUNISHMENT_COMMANDS;

            List list = (List)map.get(abstractCheck2.getCheckKeyPacked());
            if (!list.isEmpty()) {
               new PunishmentCommandTask(this, list, playerData2, var71, abstractCheck2).method_2d1a790613a1((Plugin)Vulcan.INSTANCE.getPlugin());
            }

            playerData2.getChecks().forEach(((java.util.function.Consumer<me.frep.vulcan.spigot.check.AbstractCheck>) (abstractCheck3 -> abstractCheck3.setVl(0))));
            return;
         } }
   }

   public static String spigot() {
      return "%%__USER__%%";
   }

   public static String nonce() {
      return "%%__NONCE__%%";
   }

   public static String resource() {
      return "%%__RESOURCE__%%";
   }

   private void sendPluginMessage(long var1, Player player, String var4) { if (!(Config.PLUGIN_MESSAGING)) { return; }

      ByteArrayDataOutput byteArrayDataOutput = ByteStreams.newDataOutput();

      byteArrayDataOutput.writeUTF("punishment");
      byteArrayDataOutput.writeUTF(var4);
      player.sendPluginMessage(Vulcan.INSTANCE.getPlugin(), "vulcan:bungee", byteArrayDataOutput.toByteArray());
   }

   public static void method_bedf6ee754da(PunishmentManager punishmentManager, Player player, String var2, long var3) {
      long var9 = var3;
      var9 = a ^ var9;
      long xorValue5 = var9 ^ 47141984149402L;

      punishmentManager.sendPluginMessage((Long)xorValue5, player, var2);
   }

   public static void setPunishmentManagerControlState(String var0) {
      Vulcan_v = var0;
   }

   // Legacy entry retained for reflective and external callers.
   public static void method_ff656b4d3cbb(String var0) {
      setPunishmentManagerControlState(var0);
   }

   public static String getPunishmentManagerControlState() {
      return Vulcan_v;
   }

   // Legacy entry retained for reflective and external callers.
   public static String method_7662dc3efe8b() {
      return getPunishmentManagerControlState();
   }

   private static Exception a(Exception exception2) {
      return exception2;
   }
}
