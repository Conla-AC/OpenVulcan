package me.frep.vulcan.spigot.util;
import me.frep.vulcan.spigot.ConfirmationProcessor;
import me.frep.vulcan.spigot.Vulcan;
import me.frep.vulcan.spigot.util.ColorUtil;
import me.frep.vulcan.spigot.util.PlayerUtil;
import me.frep.vulcan.spigot.util.ServerUtil;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;
import me.frep.vulcan.spigot.check.AbstractCheck;
import me.frep.vulcan.spigot.config.Config;
import me.frep.vulcan.spigot.data.PlayerData;
import me.frep.vulcan.spigot.data.processor.RotationProcessor;
import me.frep.vulcan.spigot.tick.TickManager;
import me.frep.vulcan.spigot.util.MathUtil;
import org.bukkit.entity.Player;
import me.frep.vulcan.spigot.data.processor.ActionProcessor;
import me.frep.vulcan.spigot.data.processor.ConnectionProcessor;
import me.frep.vulcan.spigot.data.processor.PositionProcessor;
import me.frep.vulcan.spigot.data.processor.VelocityProcessor;

public final class LogUtil {
   private static final long a = 102186473224358L;
   private static final String[] b = new String[]{
      " - Chestplate: ",
      "%x%",
      " - Since Gliding Ticks: ",
      "%client-brand%",
      "Location:",
      "--------------[ ",
      "All Violations:",
      " - Since Riptide Ticks: ",
      "HH:mm:ss",
      "%complex-type%",
      " - Client Brand: ",
      " - Since Explosion Ticks: ",
      " - Z: ",
      " - Combat Violations: ",
      " - Flying Delay: ",
      "%player%",
      "] [",
      "---------------------------------------------------------------------------",
      "%vl%",
      "%cps%",
      "%tps%",
      "ms ago",
      " - World: ",
      "violations.txt",
      "] ",
      "MM-dd-yyyy",
      " (Type ",
      "%type%",
      " - X: ",
      "Entities Nearby: ",
      ".zip",
      "This is a utility class and cannot be instantiated",
      " - Since Firework Ticks: ",
      " - Leggings: ",
      " - Boots: ",
      "%y%",
      " (Type ",
      " - Joined: ",
      "logs",
      " - Date: ",
      "Total Violations: ",
      " - Since Velocity Ticks: ",
      "yyyy-MM-dd-HH-mm-ss",
      " - Vehicle: ",
      " - Last Client Lag Spike: ",
      " - Y: ",
      " - UUID: ",
      "Potion Effects: ",
      " - Holding Item (Main Hand): ",
      " - GameMode: ",
      "%world%",
      "Blocks Nearby: ",
      "Armor:",
      " - Helmet: ",
      "Information:",
      "%ping%",
      ") ]--------------",
      " - Since Liquid Ticks: ",
      " seconds ago",
      " seconds ago",
      "MM-dd-yyyy",
      " - Since Teleport Ticks: ",
      "Blocks Nearby: ",
      " - Keep Alive Ping: ",
      " - Time: ",
      " - Ticks Existed: ",
      " - Since Vehicle Ticks: ",
      " - Server TPS: ",
      " - Player Violations: ",
      " - Queued Transactions: ",
      " - ",
      ") [VL: ",
      " - Last Server Lag Spike: ",
      " was punished for ",
      "%dev%",
      " - Holding Item: ",
      " - Sensitivity: ",
      "ms ago",
      "##.##",
      "%max-vl%",
      "%version%",
      "HH:mm:ss",
      "%description%",
      "Date & Time:",
      " - Last Damage: ",
      "] (",
      "violations.txt",
      "%z%",
      " - Holding Item (Off Hand): ",
      "Misc Information:",
      " - Transaction Ping: ",
      " - Since Wearing Elytra Ticks: ",
      "punishments.txt",
      "%check%",
      "##.##",
      " - Movement Violations: ",
      " - Version: "
   };

   public static final String capitalize(String var0, long var1) {
      return var0 != null && var0.length() != 0 ? var0.substring(0, 1).toUpperCase() + var0.substring(1) : var0;
   }

   public static void logAlert(AbstractCheck abstractCheck, long var1, PlayerData playerData, String var4) {
      long var8 = var1;

      var8 = a ^ var8;
      long xorValue = var8 ^ 28067477673023L;
      long xorValue2 = var8 ^ 23444638306430L;
      long xorValue3 = var8 ^ 130248372199955L;
      int var17 = (int)((var8 ^ 130248372199955L) >>> 32);
      int var18 = (int)(xorValue3 << 32 >>> 48);
      int var19 = (int)(xorValue3 << 48 >>> 48);

      try {
         File dataFolder = Vulcan.INSTANCE.getPlugin().getDataFolder();
         Calendar instance = Calendar.getInstance();

         SimpleDateFormat simpleDateFormat = new SimpleDateFormat("HH:mm:ss");
         if (!dataFolder.exists()) {
            dataFolder.mkdir();
         }

         File dataFolder2 = Vulcan.INSTANCE.getPlugin().getDataFolder();

         File file = new File(dataFolder2, "violations.txt");
         if (!file.exists()) {
            file.createNewFile();
         }

         FileWriter fileWriter = new FileWriter(file, true);
         PrintWriter printWriter = new PrintWriter(fileWriter);

         String var27 = MathUtil.trim((Double)playerData.getClickProcessor().getCps());

         SimpleDateFormat simpleDateFormat2 = new SimpleDateFormat("MM-dd-yyyy");
         int var29 = (Integer)Config.MAX_VIOLATIONS.get(abstractCheck.getClass().getSimpleName());
         String var67 = ("[" + simpleDateFormat2.format(new Date()) + "] [" + simpleDateFormat.format(instance.getTime()) + "] ");

         String var69 = Config.LOG_FILE_ALERT_MESSAGE.replaceAll("%player%", playerData.getUsername()).replaceAll("%max-vl%", Integer.toString(var29)).replaceAll("%cps%", var27);
         final java.lang.Long var43Arg0 = xorValue2;

         String var71 = var69.replaceAll("%check%", abstractCheck.getCheckInfo(var43Arg0).name()).replaceAll("%world%", playerData.getPlayer().getWorld().getName());

         PositionProcessor positionProcessor = playerData.getPositionProcessor();

         String var72 = var71.replaceAll("%x%", Double.toString(positionProcessor.getX()));

         positionProcessor = playerData.getPositionProcessor();

         String var73 = var72.replaceAll("%y%", Double.toString(positionProcessor.getY()));

         positionProcessor = playerData.getPositionProcessor();

         String var74 = var73.replaceAll("%z%", Double.toString(positionProcessor.getZ())).replaceAll("%client-brand%", playerData.getClientBrand());
         final java.lang.Long var51Arg0 = xorValue2;
         String var75 = var74.replaceAll("%complex-type%", abstractCheck.getCheckInfo(var51Arg0).complexType());
         DecimalFormat decimalFormat = new DecimalFormat("##.##");
         final java.lang.Long var52Arg0 = xorValue;
         String var76 = var75.replaceAll("%tps%", decimalFormat.format(ServerUtil.getTPS(var52Arg0)));

         final org.bukkit.entity.Player player2 = playerData.getPlayer();
         String var77 = var76.replaceAll("%ping%", Integer.toString(PlayerUtil.getPing(player2)));
         final java.lang.Long var55Arg0 = xorValue2;

         String var79 = var77.replaceAll("%description%", abstractCheck.getCheckInfo(var55Arg0).description()).replaceAll("%version%", playerData.getUser().getClientVersion().getReleaseName());
         final java.lang.Long var57Arg0 = xorValue2;
         String var86;
         if (abstractCheck.getCheckInfo(var57Arg0).experimental()) {
            short var10005 = (short)var18;
            java.lang.Integer var10009Arg0 = null;
            java.lang.Integer var10009Arg1 = null;
            final java.lang.String var10009Arg2 = "*";
            final java.lang.Integer var10009Arg3 = Integer.valueOf((short)var19);
            var10009Arg1 = Integer.valueOf(var10005);
            var10009Arg0 = var17;

            var86 = ColorUtil.translate(var10009Arg0, var10009Arg1, "*", var10009Arg3);
         } else {
            var86 = "";
         }

         String var80 = var79.replaceAll("%dev%", var86);

         String var81 = var80.replaceAll("%vl%", Integer.toString(abstractCheck.getVl()));
         final java.lang.Long var59Arg0 = xorValue2;
         printWriter.println(
            (var67 + var81.replaceAll("%type%", Character.toString(abstractCheck.getCheckInfo(var59Arg0).type())) + " " + var4)
         );

         if ((file.length() / 1000L) > Config.MAX_LOGS_FILE_SIZE) {
            StringBuilder stringBuilder = new StringBuilder().append(Vulcan.INSTANCE.getPlugin().getDataFolder()).append(File.separator);

            FileInputStream fileInputStream = new FileInputStream(stringBuilder.append("violations.txt").toString());
            File file2 = new File(Vulcan.INSTANCE.getPlugin().getDataFolder() + File.separator + "logs");
            if (!file2.exists()) {
               file2.mkdir();
            }

            SimpleDateFormat simpleDateFormat3 = new SimpleDateFormat("yyyy-MM-dd-HH-mm-ss");
            ZipOutputStream zipOutputStream = new ZipOutputStream(new FileOutputStream(file2 + File.separator + simpleDateFormat3.format(new Date()) + ".zip"));
            zipOutputStream.putNextEntry(new ZipEntry("violations.txt"));
            byte[] byteArray = new byte[1024];

            int var37;
            while ((var37 = fileInputStream.read(byteArray)) > 0) {
               zipOutputStream.write(byteArray, 0, var37);
            }

            zipOutputStream.close();
            fileInputStream.close();
            file.delete();
         }

         printWriter.flush();
         printWriter.close();
      } catch (IOException ioException) {
         ioException.printStackTrace();
      }
   }

   public static void logPunishment(long var0, AbstractCheck abstractCheck, PlayerData playerData) {
      long var7 = var0;

      var7 = a ^ var7;
      long xorValue4 = var7 ^ 122383955438129L;
      long xorValue5 = var7 ^ 53174291311485L;
      long xorValue6 = var7 ^ 109516925398640L;

      try {
         File dataFolder = Vulcan.INSTANCE.getPlugin().getDataFolder();
         if (!dataFolder.exists()) {
            dataFolder.mkdir();
         }

         File dataFolder2 = Vulcan.INSTANCE.getPlugin().getDataFolder();

         File file3 = new File(dataFolder2, "punishments.txt");
         if (!file3.exists()) {
            file3.createNewFile();
         }

         FileWriter fileWriter2 = new FileWriter(file3, true);
         PrintWriter printWriter2 = new PrintWriter(fileWriter2);
         Calendar instance = Calendar.getInstance();

         SimpleDateFormat simpleDateFormat4 = new SimpleDateFormat("HH:mm:ss");
         SimpleDateFormat simpleDateFormat5 = new SimpleDateFormat("MM-dd-yyyy");
         StringBuilder stringBuilder2 = new StringBuilder().append("--------------[ ");

         stringBuilder2 = stringBuilder2.append(playerData.getUsername()).append(" was punished for ");
         final java.lang.String displayName = abstractCheck.getDisplayName();
         final java.lang.Long var29Arg1 = xorValue5;
         printWriter2.println(
            stringBuilder2.append(capitalize(displayName, var29Arg1))
            .append(" (Type ")
            .append(Character.toUpperCase(abstractCheck.getDisplayType()))
            .append(") ]--------------")
            .toString()
         );
         printWriter2.println("");
         printWriter2.println("Date & Time:");
         printWriter2.println(" - Date: " + simpleDateFormat5.format(new Date()));
         printWriter2.println(" - Time: " + simpleDateFormat4.format(instance.getTime()));
         printWriter2.println("");
         printWriter2.println("Location:");
         stringBuilder2 = new StringBuilder().append(" - World: ");

         printWriter2.println(stringBuilder2.append(playerData.getPlayer().getWorld().getName()).toString());
         stringBuilder2 = new StringBuilder().append(" - X: ");

         PositionProcessor positionProcessor = playerData.getPositionProcessor();

         printWriter2.println(stringBuilder2.append(positionProcessor.getX()).toString());
         stringBuilder2 = new StringBuilder().append(" - Y: ");

         PositionProcessor positionProcessor2 = playerData.getPositionProcessor();

         printWriter2.println(stringBuilder2.append(positionProcessor2.getY()).toString());
         stringBuilder2 = new StringBuilder().append(" - Z: ");

         PositionProcessor positionProcessor3 = playerData.getPositionProcessor();

         printWriter2.println(stringBuilder2.append(positionProcessor3.getZ()).toString());
         printWriter2.println("");
         printWriter2.println("Information:");
         stringBuilder2 = new StringBuilder().append(" - UUID: ");

         printWriter2.println(stringBuilder2.append(playerData.getPlayer().getUniqueId()).toString());
         stringBuilder2 = new StringBuilder().append(" - Keep Alive Ping: ");

         ConnectionProcessor connectionProcessor = playerData.getConnectionProcessor();

         printWriter2.println(stringBuilder2.append(connectionProcessor.getKeepAlivePing()).toString());
         stringBuilder2 = new StringBuilder().append(" - Transaction Ping: ");

         ConfirmationProcessor confirmationProcessor = playerData.getConfirmationProcessor();

         printWriter2.println(stringBuilder2.append(confirmationProcessor.getConfirmationPing()).toString());
         stringBuilder2 = new StringBuilder().append(" - Server TPS: ");
         DecimalFormat decimalFormat2 = new DecimalFormat("##.##");
         final java.lang.Long var42Arg0 = xorValue4;
         printWriter2.println(stringBuilder2.append(decimalFormat2.format(ServerUtil.getTPS(var42Arg0))).toString());
         stringBuilder2 = new StringBuilder().append(" - Sensitivity: ");

         RotationProcessor rotationProcessor = playerData.getRotationProcessor();

         printWriter2.println(stringBuilder2.append(rotationProcessor.getSensitivity()).toString());
         stringBuilder2 = new StringBuilder().append(" - GameMode: ");

         printWriter2.println(stringBuilder2.append(playerData.getPlayer().getGameMode()).toString());
         printWriter2.println(" - Client Brand: " + playerData.getClientBrand());
         stringBuilder2 = new StringBuilder().append(" - Vehicle: ");

         printWriter2.println(stringBuilder2.append(playerData.getPlayer().getVehicle()).toString());
         stringBuilder2 = new StringBuilder().append(" - Version: ");

         printWriter2.println(stringBuilder2.append(playerData.getClientVersion().getReleaseName()).toString());
         stringBuilder2 = new StringBuilder().append(" - Last Damage: ");

         VelocityProcessor velocityProcessor = playerData.getVelocityProcessor();

         printWriter2.println(stringBuilder2.append(velocityProcessor.getSinceVelocityTicks() / 20.0).append(" seconds ago").toString());
         printWriter2.println("");
         printWriter2.println("Total Violations: " + playerData.getTotalViolations());
         printWriter2.println(" - Combat Violations: " + playerData.getCombatViolations());
         printWriter2.println(" - Movement Violations: " + playerData.getMovementViolations());
         printWriter2.println(" - Player Violations: " + playerData.getPlayerViolations());
         printWriter2.println("");
         printWriter2.println("Misc Information:");
         stringBuilder2 = new StringBuilder().append(" - Since Teleport Ticks: ");

         ActionProcessor actionProcessor = playerData.getActionProcessor();

         printWriter2.println(stringBuilder2.append(actionProcessor.getSinceTeleportTicks()).toString());
         stringBuilder2 = new StringBuilder().append(" - Since Riptide Ticks: ");

         PositionProcessor positionProcessor4 = playerData.getPositionProcessor();

         printWriter2.println(stringBuilder2.append(positionProcessor4.getSinceRiptideTicks()).toString());
         stringBuilder2 = new StringBuilder().append(" - Flying Delay: ");

         ConnectionProcessor connectionProcessor2 = playerData.getConnectionProcessor();

         printWriter2.println(stringBuilder2.append(connectionProcessor2.getFlyingDelay()).toString());
         stringBuilder2 = new StringBuilder().append(" - Last Client Lag Spike: ");
         long currentTimeMillis2 = System.currentTimeMillis();

         ConfirmationProcessor confirmationProcessor2 = playerData.getConfirmationProcessor();

         printWriter2.println(stringBuilder2.append(currentTimeMillis2 - confirmationProcessor2.getLastFast()).append("ms ago").toString());
         stringBuilder2 = new StringBuilder().append(" - Last Server Lag Spike: ");
         long currentTimeMillis3 = System.currentTimeMillis();
         TickManager tickManager = Vulcan.INSTANCE.getTickManager();

         printWriter2.println(stringBuilder2.append(currentTimeMillis3 - tickManager.method_23be0e99c15b()).append("ms ago").toString());
         stringBuilder2 = new StringBuilder().append(" - Since Velocity Ticks: ");

         VelocityProcessor velocityProcessor2 = playerData.getVelocityProcessor();

         printWriter2.println(stringBuilder2.append(velocityProcessor2.getSinceVelocityTicks()).toString());
         stringBuilder2 = new StringBuilder().append(" - Since Firework Ticks: ");

         PositionProcessor positionProcessor5 = playerData.getPositionProcessor();

         printWriter2.println(stringBuilder2.append(positionProcessor5.getSinceFireworkTicks()).toString());
         stringBuilder2 = new StringBuilder().append(" - Ticks Existed: ");

         ActionProcessor actionProcessor2 = playerData.getActionProcessor();

         printWriter2.println(stringBuilder2.append(actionProcessor2.getTicksExisted()).toString());
         stringBuilder2 = new StringBuilder().append(" - Since Explosion Ticks: ");

         VelocityProcessor velocityProcessor3 = playerData.getVelocityProcessor();

         printWriter2.println(stringBuilder2.append(velocityProcessor3.getSinceExplosionTicks()).toString());
         stringBuilder2 = new StringBuilder().append(" - Since Vehicle Ticks: ");

         PositionProcessor positionProcessor6 = playerData.getPositionProcessor();

         printWriter2.println(stringBuilder2.append(positionProcessor6.getSinceVehicleTicks()).toString());
         stringBuilder2 = new StringBuilder().append(" - Since Liquid Ticks: ");

         PositionProcessor positionProcessor7 = playerData.getPositionProcessor();

         printWriter2.println(stringBuilder2.append(positionProcessor7.getSinceLiquidTicks()).toString());
         stringBuilder2 = new StringBuilder().append(" - Since Gliding Ticks: ");

         ActionProcessor actionProcessor3 = playerData.getActionProcessor();

         printWriter2.println(stringBuilder2.append(actionProcessor3.getTicksSincePacketGliding()).toString());
         stringBuilder2 = new StringBuilder().append(" - Since Wearing Elytra Ticks: ");

         PositionProcessor positionProcessor8 = playerData.getPositionProcessor();

         printWriter2.println(stringBuilder2.append(positionProcessor8.getSinceElytraTicks()).toString());
         stringBuilder2 = new StringBuilder().append(" - Queued Transactions: ");

         printWriter2.println(stringBuilder2.append(playerData.getPendingTransactions()).toString());
         printWriter2.println(" - Joined: " + (System.currentTimeMillis() - playerData.getJoinTime()) / 1000L + " seconds ago");

         if (ServerUtil.isHigherThan1_9()) {
            stringBuilder2 = new StringBuilder().append(" - Holding Item (Main Hand): ");

            printWriter2.println(stringBuilder2.append(playerData.getPlayer().getInventory().getItemInMainHand()).toString());
            stringBuilder2 = new StringBuilder().append(" - Holding Item (Off Hand): ");

            printWriter2.println(stringBuilder2.append(playerData.getPlayer().getInventory().getItemInOffHand()).toString());
         } else {
            stringBuilder2 = new StringBuilder().append(" - Holding Item: ");

            printWriter2.println(stringBuilder2.append(playerData.getPlayer().getInventory().getItemInHand()).toString());
         }

         printWriter2.println("");

         printWriter2.println("Armor:");
         stringBuilder2 = new StringBuilder().append(" - Helmet: ");

         printWriter2.println(stringBuilder2.append(playerData.getPlayer().getInventory().getHelmet()).toString());
         stringBuilder2 = new StringBuilder().append(" - Chestplate: ");

         printWriter2.println(stringBuilder2.append(playerData.getPlayer().getInventory().getChestplate()).toString());
         stringBuilder2 = new StringBuilder().append(" - Leggings: ");

         printWriter2.println(stringBuilder2.append(playerData.getPlayer().getInventory().getLeggings()).toString());
         stringBuilder2 = new StringBuilder().append(" - Boots: ");

         printWriter2.println(stringBuilder2.append(playerData.getPlayer().getInventory().getBoots()).toString());
         printWriter2.println("");
         printWriter2.println("All Violations:");

         for (AbstractCheck abstractCheck3 : ((java.lang.Iterable<AbstractCheck>) (java.lang.Iterable<?>) playerData.getChecks())) {
            if (abstractCheck3.getVl() > 0) {
               stringBuilder2 = new StringBuilder().append(" - ");
               final java.lang.String displayName2 = abstractCheck3.getDisplayName();
               final java.lang.Long var85Arg1 = xorValue5;
               stringBuilder2 = stringBuilder2.append(capitalize(displayName2, var85Arg1))
               .append(" (Type ")
               .append(Character.toUpperCase(abstractCheck3.getType()))
               .append(") [VL: ")
               .append(abstractCheck3.getVl())
               .append("] (");
               final java.lang.Long var86Arg0 = xorValue6;
               printWriter2.println(stringBuilder2.append(abstractCheck3.getCheckInfo(var86Arg0).description()).append(")").toString());
            }
         }

         printWriter2.println("");

         if (ServerUtil.isHigherThan1_13()) {
            if (playerData.getPositionProcessor().getNearbyBlocksModern() != null) {
               stringBuilder2 = new StringBuilder().append("Blocks Nearby: ");

               PositionProcessor positionProcessor9 = playerData.getPositionProcessor();

               printWriter2.println(stringBuilder2.append(positionProcessor9.getNearbyBlocksModern()).toString());
            }
         } else {
            if (playerData.getPositionProcessor().getNearbyBlocks() != null) {
               stringBuilder2 = new StringBuilder().append("Blocks Nearby: ");

               PositionProcessor positionProcessor10 = playerData.getPositionProcessor();

               printWriter2.println(stringBuilder2.append(positionProcessor10.getNearbyBlocks()).toString());
            }
         }

         if (playerData.getPositionProcessor().getNearbyEntities() != null) {
            stringBuilder2 = new StringBuilder().append("Entities Nearby: ");

            PositionProcessor positionProcessor11 = playerData.getPositionProcessor();

            printWriter2.println(stringBuilder2.append(positionProcessor11.getNearbyEntities()).toString());
         }

         stringBuilder2 = new StringBuilder();

         stringBuilder2 = stringBuilder2.append("Potion Effects: ");

         printWriter2.println(stringBuilder2.append(playerData.getPlayer().getActivePotionEffects()).toString());
         printWriter2.println("---------------------------------------------------------------------------");
         printWriter2.println("");
         printWriter2.println("");
         printWriter2.flush();
         printWriter2.close();
      } catch (IOException ioException2) {
         ioException2.printStackTrace();
      }
   }

   private LogUtil() {
      throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
   }

   private static Exception a(Exception exception) {
      return exception;
   }
}
