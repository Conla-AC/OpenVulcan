package me.frep.vulcan.spigot.command.impl;
import me.frep.vulcan.spigot.ConfirmationProcessor;
import me.frep.vulcan.spigot.Vulcan;

import com.google.common.io.ByteArrayDataOutput;
import com.google.common.io.ByteStreams;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.UUID;
import java.util.Map.Entry;
import java.util.stream.Collectors;
import me.frep.vulcan.api.check.Check;
import me.frep.vulcan.spigot.reset.ResetManager;
import me.frep.vulcan.spigot.check.AbstractCheck;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.check.manager.CheckManager;
import me.frep.vulcan.spigot.config.Config;
import me.frep.vulcan.spigot.data.PlayerData;
import me.frep.vulcan.spigot.exempt.type.ExemptType;
import me.frep.vulcan.spigot.alert.AlertManager;
import me.frep.vulcan.spigot.data.manager.PlayerDataManager;
import me.frep.vulcan.spigot.util.MathUtil;
import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.util.Vector;
import me.frep.vulcan.spigot.command.CommandManager;
import me.frep.vulcan.spigot.data.processor.ActionProcessor;
import me.frep.vulcan.spigot.data.processor.ClickProcessor;
import me.frep.vulcan.spigot.data.processor.PositionProcessor;
import me.frep.vulcan.spigot.util.ColorUtil;
import me.frep.vulcan.spigot.util.PlayerUtil;
import me.frep.vulcan.spigot.util.ServerUtil;

public class VulcanCommand extends CommandManager implements CommandExecutor {
   private static String Vulcan_h = null;
   private static final long b = 115755641219915L;
   private static final String[] d = new String[]{
      "vulcan.freeze",
      "%combat-violations%",
      "&4&lNOTE! &cThis command emulates a real alert message, so if you are OP or have the bypass permission it will not work! If you use LuckPerms, you can negate the bypass permission by doing:",
      "%cps%",
      "%version%",
      "profile",
      "%sensitivity%",
      "%movement-5-violations%",
      "&cInvalid syntax!",
      "description",
      "%move-speed%",
      "%movement-5-name%",
      "%player-4-name%",
      "%combat-2-violations%",
      "kb",
      "%player%",
      "violations",
      "%transaction-ping%",
      "vulcan.bypass.speeda",
      "&7PacketEvents Version: &c",
      "%x%",
      "%staff%",
      ", ",
      "%combat-3-violations%",
      "%combat-1-violations%",
      "%potion-effects%",
      "vulcan.help",
      "vulcan.bypass.speeda",
      "vulcan.reset",
      "vulcan.rotate",
      "%y%",
      "vulcan.dump",
      "%player%",
      "%combat-violations%",
      "%check%",
      "vulcan.testalert",
      "%player-1-violations%",
      "Empty",
      "%version%",
      "testalert",
      " &8- &c/lp user ",
      "%total-4-name%",
      "%flying-delay%",
      "%player-5-violations%",
      "%nearby-blocks%",
      "%movement-4-name%",
      "Empty",
      "%client-brand%",
      "%movement-2-name%",
      "vulcan.clickalert",
      "vulcan.disablecheck",
      "%player-2-violations%",
      "%total-violations%",
      "Bungee:",
      "%total-3-violations%",
      "&7) VL: ",
      "vulcan.kb",
      "vulcan.description",
      "%combat-2-name%",
      "%movement-2-violations%",
      "%move-speed%",
      "vulcan.shuffle",
      "vulcan.top",
      "clickalert",
      "%uuid%",
      "%queued-transactions%",
      "dump",
      "Unresolved",
      "%client-version%",
      "%staff%",
      "%player-4-violations%",
      "%y%",
      "&7, &c",
      "%total-1-violations%",
      "%z%",
      "%combat-4-violations%",
      "Test Alert!",
      "%total-3-name%",
      "%combat-4-name%",
      "%nearby-blocks%",
      "packetevents",
      "knockback",
      "%keepalive-ping%",
      " &8- &b",
      "%combat-1-name%",
      "vulcan.profile",
      "bungee",
      "): ",
      "%combat-5-name%",
      "%player-2-name%",
      "ban",
      "connection",
      "%world%",
      "vulcan.violations",
      "&7TPS: &c",
      "vulcan:bungee",
      "rotate",
      "%player-violations%",
      " &7(&c",
      "%nearby-entities%",
      "%combat-3-name%",
      "%client-brand%",
      "shuffle",
      "reload",
      "Unresolved",
      "%world%",
      "%client-version%",
      "punishment",
      "%movement-3-name%",
      "top",
      "&7ID: &c",
      "%potion-effects%",
      " &7(&bType ",
      "%player-violations%",
      "%check%",
      "&cExemptions:",
      "%movement-4-violations%",
      "%sensitivity%",
      "%movement-1-name%",
      "%total-5-name%",
      "%movement-violations%",
      "%description%",
      "%uuid%",
      "%movement-3-violations%",
      "exempts",
      "freeze",
      "%last-replied-transaction%",
      "%movement-violations%",
      "help",
      "%total-violations%",
      "%x%",
      "&7):",
      "%total-2-name%",
      "%z%",
      "cps",
      "Test Alert!",
      "bungee:",
      "&7Server Software: &c",
      "%total-2-violations%",
      "%total-1-name%",
      "%player-3-violations%",
      "reset",
      "disablecheck",
      "%combat-5-violations%",
      "vulcan.knockback",
      "vulcan.cps",
      "&7Last Replied IDs: ",
      "%player-3-name%",
      "&cBypass Permission: ",
      " permission set vulcan.bypass.* false",
      "%movement-1-violations%",
      "vulcan.reload",
      "&7Vulcan Version: &c",
      "%nearby-entities%",
      "%player-5-name%",
      "Pending Confirmations (",
      "vulcan.help",
      "&7Total Violations for &c",
      "Bungee:",
      "%total-4-violations%",
      "vulcan.ban",
      "##.##",
      "must include player parameter",
      "vulcan.connection",
      "&7Nonce: &c",
      "%player-1-name%",
      "%total-5-violations%",
      "speed",
      "vulcan.exempts",
      "&7Server Version: &c",
      "%cps%",
      " &8- &7"
   };

   @Override
   public boolean onCommand(CommandSender commandSender, Command command2, String var3, String[] stringArray) {
      long var7 = 0x5A2BA66CB6ABL;
      long var9 = 0x5580C3F7E68DL;
      long var11 = 0x76A81F795368L;
      long var13 = 0x64D733B5A3EAL;
      long var15 = 0x7F9858CBC29L;
      long var17 = 0x59CA3D9E157L;
      long var19 = 0x34A894B33179L;
      long var21 = 0x68036AEA67ABL;
      long var10001 = 0xB240449D5C6L;
      int var23 = (int)((0xB240449D5C6L) >>> 32);
      int var24 = (int)(var10001 << 32 >>> 48);
      int var25 = (int)(var10001 << 48 >>> 48);
      if (stringArray.length == 0) {
         if (!commandSender.hasPermission("vulcan.help")) {
            String nO_PERMISSION = Config.NO_PERMISSION;

            this.sendMessage(commandSender, (Long)var7, nO_PERMISSION);
            return true;
         }

         Config.HELP_COMMAND.forEach(((java.util.function.Consumer<java.lang.String>) (var2x -> {
               long var5x = 0x5A2BA66CB6ABL;

               this.sendMessage(commandSender, (Long)var5x, var2x.replaceAll("%version%", Vulcan.INSTANCE.getPlugin().getDescription().getVersion()));
         })));
      } else {
         String var10000 = stringArray[0];

         if (var10000.equalsIgnoreCase("help")) {
            if (!commandSender.hasPermission("vulcan.help")) {
               String nO_PERMISSION2 = Config.NO_PERMISSION;

               this.sendMessage(commandSender, (Long)var7, nO_PERMISSION2);
               return true;
            }

            Config.HELP_COMMAND.forEach(((java.util.function.Consumer<java.lang.String>) (var2x -> {
                  long var5x = 0x5A2BA66CB6ABL;

                  this.sendMessage(commandSender, (Long)var5x, var2x.replaceAll("%version%", Vulcan.INSTANCE.getPlugin().getDescription().getVersion()));
            })));
         } else {
            var10000 = stringArray[0];

            if (var10000.equalsIgnoreCase("top")) {
               if (!commandSender.hasPermission("vulcan.top")) {
                  String nO_PERMISSION3 = Config.NO_PERMISSION;

                  this.sendMessage(commandSender, (Long)var7, nO_PERMISSION3);
                  return true;
               }

               HashMap<UUID, Integer> hashMap = new HashMap<>();
               HashMap<UUID, Integer> hashMap2 = new HashMap<>();
               HashMap<UUID, Integer> hashMap3 = new HashMap<>();
               HashMap<UUID, Integer> hashMap4 = new HashMap<>();
               PlayerDataManager playerDataManager = Vulcan.INSTANCE.getPlayerDataManager();

               for (PlayerData playerData : ((java.lang.Iterable<PlayerData>) (java.lang.Iterable<?>) playerDataManager.getAllData())) {
                  hashMap.put(playerData.getPlayer().getUniqueId(), playerData.getTotalViolations());

                  hashMap2.put(playerData.getPlayer().getUniqueId(), playerData.getCombatViolations());

                  hashMap3.put(playerData.getPlayer().getUniqueId(), playerData.getMovementViolations());

                  hashMap4.put(playerData.getPlayer().getUniqueId(), playerData.getPlayerViolations());
               }

               Map<UUID, Integer> map2 = hashMap.entrySet()
               .stream()
               .sorted(Collections.reverseOrder(Entry.comparingByValue()))
               .collect(Collectors.toMap(Entry::getKey, Entry::getValue, (first, duplicate) -> first, LinkedHashMap::new));
               Map<UUID, Integer> map3 = hashMap2.entrySet()
               .stream()
               .sorted(Collections.reverseOrder(Entry.comparingByValue()))
               .collect(Collectors.toMap(Entry::getKey, Entry::getValue, (first, duplicate) -> first, LinkedHashMap::new));
               Map<UUID, Integer> map4 = hashMap3.entrySet()
               .stream()
               .sorted(Collections.reverseOrder(Entry.comparingByValue()))
               .collect(Collectors.toMap(Entry::getKey, Entry::getValue, (first, duplicate) -> first, LinkedHashMap::new));
               Map<UUID, Integer> map5 = hashMap4.entrySet()
               .stream()
               .sorted(Collections.reverseOrder(Entry.comparingByValue()))
               .collect(Collectors.toMap(Entry::getKey, Entry::getValue, (first, duplicate) -> first, LinkedHashMap::new));
               Object[] objectArray = map2.keySet().toArray();
               Object[] objectArray2 = map3.keySet().toArray();
               Object[] objectArray3 = map4.keySet().toArray();
               Object[] objectArray4 = map5.keySet().toArray();
               UUID uuid2 = null;
               if (objectArray.length > 0 && objectArray[0] != null && objectArray[0] instanceof UUID) {
                  uuid2 = (UUID)objectArray[0];
               }

               UUID uuid3 = null;
               if (objectArray.length > 1 && objectArray[1] != null && objectArray[1] instanceof UUID) {
                  uuid3 = (UUID)objectArray[1];
               }

               UUID uuid4 = null;
               if (objectArray.length > 2 && objectArray[2] != null && objectArray[2] instanceof UUID) {
                  uuid4 = (UUID)objectArray[2];
               }

               UUID uuid5 = null;
               if (objectArray.length > 3 && objectArray[3] != null && objectArray[3] instanceof UUID) {
                  uuid5 = (UUID)objectArray[3];
               }

               UUID uuid6 = null;
               if (objectArray.length > 4 && objectArray[4] != null && objectArray[4] instanceof UUID) {
                  uuid6 = (UUID)objectArray[4];
               }

               Player player = null;
               if (uuid2 != null) {
                  player = Bukkit.getPlayer(uuid2);
               }

               Player player2 = null;
               if (uuid3 != null) {
                  player2 = Bukkit.getPlayer(uuid3);
               }

               Player player3 = null;
               if (uuid4 != null) {
                  player3 = Bukkit.getPlayer(uuid4);
               }

               Player player4 = null;
               if (uuid5 != null) {
                  player4 = Bukkit.getPlayer(uuid5);
               }

               Player player5 = null;
               if (uuid6 != null) {
                  player5 = Bukkit.getPlayer(uuid6);
               }

               UUID uuid7 = null;
               if (objectArray2.length > 0 && objectArray2[0] != null && objectArray2[0] instanceof UUID) {
                  uuid7 = (UUID)objectArray2[0];
               }

               UUID uuid8 = null;
               if (objectArray2.length > 1 && objectArray2[1] != null && objectArray2[1] instanceof UUID) {
                  uuid8 = (UUID)objectArray2[1];
               }

               UUID uuid9 = null;
               if (objectArray2.length > 2 && objectArray2[2] != null && objectArray2[2] instanceof UUID) {
                  uuid9 = (UUID)objectArray2[2];
               }

               UUID uuid10 = null;
               if (objectArray2.length > 3 && objectArray2[3] != null && objectArray2[3] instanceof UUID) {
                  uuid10 = (UUID)objectArray2[3];
               }

               UUID uuid11 = null;
               if (objectArray2.length > 4 && objectArray2[4] != null && objectArray2[4] instanceof UUID) {
                  uuid11 = (UUID)objectArray2[4];
               }

               Player player6 = null;
               if (uuid7 != null) {
                  player6 = Bukkit.getPlayer(uuid7);
               }

               Player player7 = null;
               if (uuid8 != null) {
                  player7 = Bukkit.getPlayer(uuid8);
               }

               Player player8 = null;
               if (uuid9 != null) {
                  player8 = Bukkit.getPlayer(uuid9);
               }

               Player player9 = null;
               if (uuid10 != null) {
                  player9 = Bukkit.getPlayer(uuid10);
               }

               Player player10 = null;
               if (uuid11 != null) {
                  player10 = Bukkit.getPlayer(uuid11);
               }

               UUID uuid12 = null;
               if (objectArray3.length > 0 && objectArray3[0] != null && objectArray3[0] instanceof UUID) {
                  uuid12 = (UUID)objectArray3[0];
               }

               UUID uuid13 = null;
               if (objectArray3.length > 1 && objectArray3[1] != null && objectArray3[1] instanceof UUID) {
                  uuid13 = (UUID)objectArray3[1];
               }

               UUID uuid14 = null;
               if (objectArray3.length > 2 && objectArray3[2] != null && objectArray3[2] instanceof UUID) {
                  uuid14 = (UUID)objectArray3[2];
               }

               UUID uuid15 = null;
               if (objectArray3.length > 3 && objectArray3[3] != null && objectArray3[3] instanceof UUID) {
                  uuid15 = (UUID)objectArray3[3];
               }

               UUID uuid16 = null;
               if (objectArray3.length > 4 && objectArray3[4] != null && objectArray3[4] instanceof UUID) {
                  uuid16 = (UUID)objectArray3[4];
               }

               Player player11 = null;
               if (uuid12 != null) {
                  player11 = Bukkit.getPlayer(uuid12);
               }

               Player player12 = null;
               if (uuid13 != null) {
                  player12 = Bukkit.getPlayer(uuid13);
               }

               Player player13 = null;
               if (uuid14 != null) {
                  player13 = Bukkit.getPlayer(uuid14);
               }

               Player player14 = null;
               if (uuid15 != null) {
                  player14 = Bukkit.getPlayer(uuid15);
               }

               Player player15 = null;
               if (uuid16 != null) {
                  player15 = Bukkit.getPlayer(uuid16);
               }

               UUID uuid17 = null;
               if (objectArray4.length > 0 && objectArray4[0] != null && objectArray4[0] instanceof UUID) {
                  uuid17 = (UUID)objectArray4[0];
               }

               UUID uuid18 = null;
               if (objectArray4.length > 1 && objectArray4[1] != null && objectArray4[1] instanceof UUID) {
                  uuid18 = (UUID)objectArray4[1];
               }

               UUID uuid19 = null;
               if (objectArray4.length > 2 && objectArray4[2] != null && objectArray4[2] instanceof UUID) {
                  uuid19 = (UUID)objectArray4[2];
               }

               UUID uuid20 = null;
               if (objectArray4.length > 3 && objectArray4[3] != null && objectArray4[3] instanceof UUID) {
                  uuid20 = (UUID)objectArray4[3];
               }

               UUID uuid21 = null;
               if (objectArray4.length > 4 && objectArray4[4] != null && objectArray4[4] instanceof UUID) {
                  uuid21 = (UUID)objectArray4[4];
               }

               Player player16 = null;
               if (uuid17 != null) {
                  player16 = Bukkit.getPlayer(uuid17);
               }

               Player player17 = null;
               if (uuid18 != null) {
                  player17 = Bukkit.getPlayer(uuid18);
               }

               Player player18 = null;
               if (uuid19 != null) {
                  player18 = Bukkit.getPlayer(uuid19);
               }

               Player player19 = null;
               if (uuid20 != null) {
                  player19 = Bukkit.getPlayer(uuid20);
               }

               Player player20 = null;
               if (uuid21 != null) {
                  player20 = Bukkit.getPlayer(uuid21);
               }

               String var79 = player == null ? Config.TOP_COMMAND_UNRESOLVED : player.getName();
               String var80 = player2 == null ? Config.TOP_COMMAND_UNRESOLVED : player2.getName();
               String var81 = player3 == null ? Config.TOP_COMMAND_UNRESOLVED : player3.getName();
               String var82 = player4 == null ? Config.TOP_COMMAND_UNRESOLVED : player4.getName();
               String var83 = player5 == null ? Config.TOP_COMMAND_UNRESOLVED : player5.getName();
               String var84 = uuid2 == null ? "0" : ((Integer)map2.get(uuid2)).toString();
               String var85 = uuid3 == null ? "0" : ((Integer)map2.get(uuid3)).toString();
               String var86 = uuid4 == null ? "0" : ((Integer)map2.get(uuid4)).toString();
               String var87 = uuid5 == null ? "0" : ((Integer)map2.get(uuid5)).toString();
               String var88 = uuid6 == null ? "0" : ((Integer)map2.get(uuid6)).toString();
               String var89 = player6 == null ? Config.TOP_COMMAND_UNRESOLVED : player6.getName();
               String var90 = player7 == null ? Config.TOP_COMMAND_UNRESOLVED : player7.getName();
               String var91 = player8 == null ? Config.TOP_COMMAND_UNRESOLVED : player8.getName();
               String var92 = player9 == null ? Config.TOP_COMMAND_UNRESOLVED : player9.getName();
               String var93 = player10 == null ? Config.TOP_COMMAND_UNRESOLVED : player10.getName();
               String var94 = uuid7 == null ? "0" : ((Integer)map3.get(uuid7)).toString();
               String var95 = uuid8 == null ? "0" : ((Integer)map3.get(uuid8)).toString();
               String var96 = uuid9 == null ? "0" : ((Integer)map3.get(uuid9)).toString();
               String var97 = uuid10 == null ? "0" : ((Integer)map3.get(uuid10)).toString();
               String var98 = uuid11 == null ? "0" : ((Integer)map3.get(uuid11)).toString();
               String var99 = player11 == null ? Config.TOP_COMMAND_UNRESOLVED : player11.getName();
               String var100 = player12 == null ? Config.TOP_COMMAND_UNRESOLVED : player12.getName();
               String var101 = player13 == null ? Config.TOP_COMMAND_UNRESOLVED : player13.getName();
               String var102 = player14 == null ? Config.TOP_COMMAND_UNRESOLVED : player14.getName();
               String var103 = player15 == null ? Config.TOP_COMMAND_UNRESOLVED : player15.getName();
               String var104 = uuid12 == null ? "0" : ((Integer)map4.get(uuid12)).toString();
               String var105 = uuid13 == null ? "0" : ((Integer)map4.get(uuid13)).toString();
               String var106 = uuid14 == null ? "0" : ((Integer)map4.get(uuid14)).toString();
               String var107 = uuid15 == null ? "0" : ((Integer)map4.get(uuid15)).toString();
               String var108 = uuid16 == null ? "0" : ((Integer)map4.get(uuid16)).toString();
               String var109 = player16 == null ? Config.TOP_COMMAND_UNRESOLVED : player16.getName();
               String var110 = player17 == null ? Config.TOP_COMMAND_UNRESOLVED : player17.getName();
               String var111 = player18 == null ? Config.TOP_COMMAND_UNRESOLVED : player18.getName();
               String var112 = player19 == null ? Config.TOP_COMMAND_UNRESOLVED : player19.getName();
               String var113 = player20 == null ? Config.TOP_COMMAND_UNRESOLVED : player20.getName();
               String var114 = uuid17 == null ? "0" : ((Integer)map5.get(uuid17)).toString();
               String var115 = uuid18 == null ? "0" : ((Integer)map5.get(uuid18)).toString();
               String var116 = uuid19 == null ? "0" : ((Integer)map5.get(uuid19)).toString();
               String var117 = uuid20 == null ? "0" : ((Integer)map5.get(uuid20)).toString();
               String var118 = uuid21 == null ? "0" : ((Integer)map5.get(uuid21)).toString();
               Config.TOP_COMMAND
               .forEach(
                  ((java.util.function.Consumer<java.lang.String>) (var42x -> {
                     long var45x = 0x5A2BA66CB6ABL;

                     this.sendMessage(commandSender, (Long)var45x, var42x.replaceAll("%total-1-name%", var79)
                     .replaceAll("%total-2-name%", var80)
                     .replaceAll("%total-3-name%", var81)
                     .replaceAll("%total-4-name%", var82)
                     .replaceAll("%total-5-name%", var83)
                     .replaceAll("%total-1-violations%", var84)
                     .replaceAll("%total-2-violations%", var85)
                     .replaceAll("%total-3-violations%", var86)
                     .replaceAll("%total-4-violations%", var87)
                     .replaceAll("%total-5-violations%", var88)
                     .replaceAll("%combat-1-name%", var89)
                     .replaceAll("%combat-2-name%", var90)
                     .replaceAll("%combat-3-name%", var91)
                     .replaceAll("%combat-4-name%", var92)
                     .replaceAll("%combat-5-name%", var93)
                     .replaceAll("%combat-1-violations%", var94)
                     .replaceAll("%combat-2-violations%", var95)
                     .replaceAll("%combat-3-violations%", var96)
                     .replaceAll("%combat-4-violations%", var97)
                     .replaceAll("%combat-5-violations%", var98)
                     .replaceAll("%movement-1-name%", var99)
                     .replaceAll("%movement-2-name%", var100)
                     .replaceAll("%movement-3-name%", var101)
                     .replaceAll("%movement-4-name%", var102)
                     .replaceAll("%movement-5-name%", var103)
                     .replaceAll("%movement-1-violations%", var104)
                     .replaceAll("%movement-2-violations%", var105)
                     .replaceAll("%movement-3-violations%", var106)
                     .replaceAll("%movement-4-violations%", var107)
                     .replaceAll("%movement-5-violations%", var108)
                     .replaceAll("%player-1-name%", var109)
                     .replaceAll("%player-2-name%", var110)
                     .replaceAll("%player-3-name%", var111)
                     .replaceAll("%player-4-name%", var112)
                     .replaceAll("%player-5-name%", var113)
                     .replaceAll("%player-1-violations%", var114)
                     .replaceAll("%player-2-violations%", var115)
                     .replaceAll("%player-3-violations%", var116)
                     .replaceAll("%player-4-violations%", var117)
                     .replaceAll("%player-5-violations%", var118));
               }))
               );
            } else {
               var10000 = stringArray[0];

               if (var10000.equalsIgnoreCase("exempts")) {
                  if (!commandSender.hasPermission("vulcan.exempts")) {
                     String nO_PERMISSION4 = Config.NO_PERMISSION;

                     this.sendMessage(commandSender, (Long)var7, nO_PERMISSION4);
                     return true;
                  }

                  if (stringArray.length == 1) {
                     final java.lang.Long var128Arg1 = var7;
                     final java.lang.String var128Arg2 = "must include player parameter";
                     this.sendMessage(commandSender, var128Arg1, "must include player parameter");
                  } else {
                     Player player21 = Bukkit.getPlayer(stringArray[1]);
                     if (player21 == null) {
                        String invaliD_TARGET = Config.INVALID_TARGET;

                        this.sendMessage(commandSender, (Long)var7, invaliD_TARGET);
                        return true;
                     }

                     PlayerData playerData2 = Vulcan.INSTANCE.getPlayerDataManager().getPlayerData((org.bukkit.entity.Player)(player21));
                     if (playerData2 == null) {
                        String invaliD_TARGET2 = Config.INVALID_TARGET;

                        this.sendMessage(commandSender, (Long)var7, invaliD_TARGET2);
                        return true;
                     }

                     ArrayList arrayList = new ArrayList();

                     for (ExemptType exemptType : ExemptType.values()) {
                        if (playerData2.getExemptProcessor().isExempt((Long)var9, exemptType)) {
                           arrayList.add(exemptType.toString());
                        }
                     }

                     this.sendLine((Long)var15, commandSender);

                     final java.lang.Long var134Arg1 = var7;
                     final java.lang.String var134Arg2 = "&cExemptions:";
                     this.sendMessage(commandSender, var134Arg1, "&cExemptions:");
                     arrayList.forEach(((java.util.function.Consumer<java.lang.String>) (var2x -> {
                           long var5x = 0x5A2BA66CB6ABL;

                           this.sendMessage(commandSender, (Long)var5x, ((" &8- &7" + var2x)));
                     })));

                     this.sendMessage(commandSender, (Long)var7, (("&cBypass Permission: " + player21.hasPermission("vulcan.bypass.speeda"))));

                     this.sendLine((Long)var15, commandSender);
                  }
               } else {
                  var10000 = stringArray[0];

                  if (var10000.equalsIgnoreCase("reload")) {
                     if (!commandSender.hasPermission("vulcan.reload")) {
                        String nO_PERMISSION5 = Config.NO_PERMISSION;

                        this.sendMessage(commandSender, (Long)var7, nO_PERMISSION5);
                        return true;
                     }

                     Vulcan.INSTANCE.method_083739154880();
                     String reloaD_SUCCESS = Config.RELOAD_SUCCESS;

                     this.sendMessage(commandSender, (Long)var7, reloaD_SUCCESS);
                  } else {
                     var10000 = stringArray[0];

                     if (var10000.equalsIgnoreCase("description")) {
                        if (!commandSender.hasPermission("vulcan.description")) {
                           String nO_PERMISSION6 = Config.NO_PERMISSION;

                           this.sendMessage(commandSender, (Long)var7, nO_PERMISSION6);
                           return true;
                        }

                        if (stringArray.length == 1) {
                           String var483 = Config.Vulcan_CP;

                           this.sendMessage(commandSender, (Long)var7, var483);
                           return true;
                        }

                        String var305 = stringArray[1].toLowerCase();

                        for (Class javaType : CheckManager.CHECKS) {
                           CheckInfo checkInfo = ((CheckInfo) javaType.getAnnotation(CheckInfo.class));
                           String var372 = (checkInfo.name() + checkInfo.type()).replace(" ", "");
                           if (var305.equalsIgnoreCase(var372.toLowerCase())) {
                              this.sendMessage(commandSender, (Long)var7, Config.Vulcan_gy.replaceAll("%check%", var372).replaceAll("%description%", checkInfo.description()));
                           }
                        }
                     } else {
                        var10000 = stringArray[0];

                        if (var10000.equalsIgnoreCase("testalert")) {
                           if (commandSender.hasPermission("vulcan.testalert")) {
                              if (commandSender instanceof Player) {
                                 Player player22 = (Player)commandSender;

                                 PlayerData playerData3 = Vulcan.INSTANCE.getPlayerDataManager().getPlayerData((org.bukkit.entity.Player)(player22));
                                 if (playerData3 == null) {
                                    String invaliD_TARGET3 = Config.INVALID_TARGET;

                                    this.sendMessage(commandSender, (Long)var7, invaliD_TARGET3);
                                    return true;
                                 }

                                 if (commandSender.hasPermission("vulcan.bypass.speeda")) {
                                    this.sendLine((Long)var15, commandSender);

                                    final java.lang.Long var147Arg1 = var7;
                                    final java.lang.String var147Arg2 = "&4&lNOTE! &cThis command emulates a real alert message, so if you are OP or have the bypass permission it will not work! If you use LuckPerms, you can negate the bypass permission by doing:";
                                    this.sendMessage(
                                       commandSender,
                                       var147Arg1,
                                       "&4&lNOTE! &cThis command emulates a real alert message, so if you are OP or have the bypass permission it will not work! If you use LuckPerms, you can negate the bypass permission by doing:"
                                    );

                                    this.sendMessage(commandSender, (Long)var7, ((" &8- &c/lp user " + commandSender.getName() + " permission set vulcan.bypass.* false")));

                                    this.sendLine((Long)var15, commandSender);
                                    return true;
                                 }

                                 for (Check check2 : ((java.lang.Iterable<Check>) (java.lang.Iterable<?>) playerData3.getChecks())) {
                                    if (check2.getDisplayName().toLowerCase().equals("speed")
                                       && Character.toString(check2.getDisplayType()).toLowerCase().equals("a")) {
                                       Vulcan.INSTANCE.getAlertExecutor().execute(((java.lang.Runnable) (() -> {
                                             long var4x = 0x6CA0A2078459L;
                                             AlertManager alertManager3 = Vulcan.INSTANCE.getAlertManager();

                                             final me.frep.vulcan.spigot.check.AbstractCheck check22 = ((AbstractCheck)check2);
                                             final java.lang.Long var7xArg1 = var4x;
                                             final me.frep.vulcan.spigot.data.PlayerData playerData32 = playerData3;
                                             final java.lang.String var7xArg3 = "Test Alert!";
                                             alertManager3.handleAlert(check22, var7xArg1, playerData32, "Test Alert!");
                                             alertManager3 = Vulcan.INSTANCE.getAlertManager();
                                             final me.frep.vulcan.spigot.check.AbstractCheck check23 = (AbstractCheck)check2;
                                             final java.lang.Long var8Arg1 = var4x;
                                             final me.frep.vulcan.spigot.data.PlayerData playerData33 = playerData3;
                                             final java.lang.String var8Arg3 = "Test Alert!";
                                             alertManager3.handleAlert(check23, var8Arg1, playerData33, "Test Alert!");
                                             alertManager3 = Vulcan.INSTANCE.getAlertManager();
                                             final me.frep.vulcan.spigot.check.AbstractCheck check24 = (AbstractCheck)check2;
                                             final java.lang.Long var9xArg1 = var4x;
                                             final me.frep.vulcan.spigot.data.PlayerData playerData34 = playerData3;
                                             final java.lang.String var9xArg3 = "Test Alert!";
                                             alertManager3.handleAlert(check24, var9xArg1, playerData34, "Test Alert!");
                                       })));
                                    }
                                 }

                                 String senT_TEST_ALERT = Config.SENT_TEST_ALERT;

                                 this.sendMessage(commandSender, (Long)var7, senT_TEST_ALERT);
                                 return true;
                              }

                              String canT_EXECUTE_FROM_CONSOLE = Config.CANT_EXECUTE_FROM_CONSOLE;

                              this.sendMessage(commandSender, (Long)var7, canT_EXECUTE_FROM_CONSOLE);
                              return true;
                           }

                           String nO_PERMISSION7 = Config.NO_PERMISSION;

                           this.sendMessage(commandSender, (Long)var7, nO_PERMISSION7);
                           return true;
                        }

                        var10000 = stringArray[0];

                        if (var10000.equalsIgnoreCase("clickalert")) {
                           if (!commandSender.hasPermission("vulcan.clickalert")) {
                              String nO_PERMISSION8 = Config.NO_PERMISSION;

                              this.sendMessage(commandSender, (Long)var7, nO_PERMISSION8);
                              return true;
                           }

                           if (!(commandSender instanceof Player)) {
                              String canT_EXECUTE_FROM_CONSOLE2 = Config.CANT_EXECUTE_FROM_CONSOLE;

                              this.sendMessage(commandSender, (Long)var7, canT_EXECUTE_FROM_CONSOLE2);
                              return true;
                           }

                           if (stringArray.length == 1) {
                              final java.lang.Long var154Arg1 = var7;
                              final java.lang.String var154Arg2 = "&cInvalid syntax!";
                              this.sendMessage(commandSender, var154Arg1, "&cInvalid syntax!");
                           } else {
                              Player player23 = Bukkit.getPlayer(stringArray[1]);
                              if (player23 == null) {
                                 String invaliD_TARGET4 = Config.INVALID_TARGET;

                                 this.sendMessage(commandSender, (Long)var7, invaliD_TARGET4);
                              } else {
                                 Player player24 = (Player)commandSender;
                                 Config.CLICKALERT_COMMAND_COMMANDS.forEach(((java.util.function.Consumer<java.lang.String>) (var2x -> player24.performCommand(var2x.replaceAll("%player%", player23.getName())))));
                              }
                           }
                        } else {
                           var10000 = stringArray[0];

                           if (var10000.equalsIgnoreCase("disablecheck")) {
                              if (!commandSender.hasPermission("vulcan.disablecheck")) {
                                 String nO_PERMISSION9 = Config.NO_PERMISSION;

                                 this.sendMessage(commandSender, (Long)var7, nO_PERMISSION9);
                                 return true;
                              }

                              if (stringArray.length == 1) {
                                 String disablE_CHECK_COMMAND_SYNTAX = Config.DISABLE_CHECK_COMMAND_SYNTAX;

                                 this.sendMessage(commandSender, (Long)var7, disablE_CHECK_COMMAND_SYNTAX);
                              } else {
                                 String var307 = stringArray[1];
                                 if (!Config.ENABLED_CHECKS.containsKey(var307) || !(Boolean)Config.ENABLED_CHECKS.get(var307)) {
                                    String invaliD_CHECK = Config.INVALID_CHECK;

                                    this.sendMessage(commandSender, (Long)var7, invaliD_CHECK);
                                    return true;
                                 }

                                 Config.ENABLED_CHECKS.remove(var307);
                                 Config.ENABLED_CHECKS.put(var307, false);

                                 this.sendMessage(commandSender, (Long)var7, Config.DISABLED_CHECK.replaceAll("%check%", var307));
                              }
                           } else {
                              var10000 = stringArray[0];

                              if (var10000.equalsIgnoreCase("freeze")) {
                                 if (!commandSender.hasPermission("vulcan.freeze")) {
                                    String nO_PERMISSION10 = Config.NO_PERMISSION;

                                    this.sendMessage(commandSender, (Long)var7, nO_PERMISSION10);
                                    return true;
                                 }

                                 if (stringArray.length == 1) {
                                    String freezE_COMMAND_SYNTAX = Config.FREEZE_COMMAND_SYNTAX;

                                    this.sendMessage(commandSender, (Long)var7, freezE_COMMAND_SYNTAX);
                                    return true;
                                 }

                                 Player player25 = Bukkit.getPlayer(stringArray[1]);
                                 if (player25 == null) {
                                    String invaliD_TARGET5 = Config.INVALID_TARGET;

                                    this.sendMessage(commandSender, (Long)var7, invaliD_TARGET5);
                                    return true;
                                 }

                                 PlayerData playerData4 = Vulcan.INSTANCE.getPlayerDataManager().getPlayerData((org.bukkit.entity.Player)(player25));
                                 if (playerData4 == null) {
                                    String invaliD_TARGET6 = Config.INVALID_TARGET;

                                    this.sendMessage(commandSender, (Long)var7, invaliD_TARGET6);
                                    return true;
                                 }

                                 if (playerData4.getPositionProcessor().isFrozen()) {
                                    playerData4.getPositionProcessor().setFrozen((Boolean)false);

                                    this.sendMessage(commandSender, (Long)var7, Config.UNFROZE.replaceAll("%player%", player25.getName()));
                                    AlertManager alertManager = Vulcan.INSTANCE.getAlertManager();
                                    String var10002 = Config.STAFF_UNFROZE_BROADCAST.replaceAll("%player%", player25.getName()).replaceAll("%staff%", commandSender.getName());
                                    short var10004 = (short)var24;
                                    java.lang.Integer var10006Arg0 = null;
                                    java.lang.Integer var10006Arg1 = null;

                                    final java.lang.Integer var10006Arg3 = Integer.valueOf((short)var25);
                                    var10006Arg1 = Integer.valueOf(var10004);
                                    var10006Arg0 = var23;

                                    alertManager.sendMessage(ColorUtil.translate(var10006Arg0, var10006Arg1, var10002, var10006Arg3));
                                 } else {
                                    playerData4.getPositionProcessor().setFrozen((Boolean)true);

                                    this.sendMessage(commandSender, (Long)var7, Config.FROZE.replaceAll("%player%", player25.getName()));
                                    AlertManager alertManager2 = Vulcan.INSTANCE.getAlertManager();

                                    String var468 = Config.STAFF_FROZE_BROADCAST.replaceAll("%player%", player25.getName()).replaceAll("%staff%", commandSender.getName());
                                    short var534 = (short)var24;
                                    java.lang.Integer var536Arg0 = null;
                                    java.lang.Integer var536Arg1 = null;

                                    final java.lang.Integer var536Arg3 = Integer.valueOf((short)var25);
                                    var536Arg1 = Integer.valueOf(var534);
                                    var536Arg0 = var23;

                                    alertManager2.sendMessage(ColorUtil.translate(var536Arg0, var536Arg1, var468, var536Arg3));
                                 }
                              } else {
                                 var10000 = stringArray[0];

                                 if (var10000.equalsIgnoreCase("ban")) {
                                    if (!commandSender.hasPermission("vulcan.ban")) {
                                       String nO_PERMISSION11 = Config.NO_PERMISSION;

                                       this.sendMessage(commandSender, (Long)var7, nO_PERMISSION11);
                                       return true;
                                    }

                                    if (stringArray.length == 1) {
                                       String baN_COMMAND_SYNTAX = Config.BAN_COMMAND_SYNTAX;

                                       this.sendMessage(commandSender, (Long)var7, baN_COMMAND_SYNTAX);
                                    } else {
                                       String var309 = stringArray[1];
                                       Player player26 = Bukkit.getPlayer(var309);
                                       if (player26 == null) {
                                          String invaliD_TARGET7 = Config.INVALID_TARGET;

                                          this.sendMessage(commandSender, (Long)var7, invaliD_TARGET7);
                                          return true;
                                       }

                                       for (String var348 : ((java.lang.Iterable<String>) (java.lang.Iterable<?>) Config.BAN_COMMANDS)) {
                                          if (!var348.startsWith("Bungee:") && !var348.startsWith("bungee")) {
                                             String var465 = var348.replaceAll("%player%", var309);
                                             short var497 = (short)var24;
                                             java.lang.Integer var535Arg0 = null;
                                             java.lang.Integer var535Arg1 = null;

                                             final java.lang.Integer var535Arg3 = Integer.valueOf((short)var25);
                                             var535Arg1 = Integer.valueOf(var497);
                                             var535Arg0 = var23;

                                             ServerUtil.dispatchCommand(ColorUtil.translate(
                                                var535Arg0, var535Arg1, var465, var535Arg3
                                             ), (Long)var19);
                                          } else {
                                             String var496 = var348.replaceAll("Bungee:", "").replaceAll("bungee:", "");
                                             short var10005 = (short)var24;
                                             java.lang.Integer var10007Arg0 = null;
                                             java.lang.Integer var10007Arg1 = null;

                                             final java.lang.Integer var10007Arg3 = Integer.valueOf((short)var25);
                                             var10007Arg1 = Integer.valueOf(var10005);
                                             var10007Arg0 = var23;

                                             this.sendPluginMessage(player26, ColorUtil.translate(
                                                var10007Arg0, var10007Arg1, var496, var10007Arg3
                                             )
                                                .replaceAll("%player%", var309));
                                          }
                                       }

                                       Config.BAN_COMMAND_BROADCAST.forEach(((java.util.function.Consumer<java.lang.String>) (var1x -> ServerUtil.broadcast(var1x.replaceAll("%player%", var309)))));
                                    }
                                 } else {
                                    var10000 = stringArray[0];

                                    if (var10000.equalsIgnoreCase("shuffle")) {
                                       if (commandSender.hasPermission("vulcan.shuffle")) {
                                          if (stringArray.length == 1) {
                                             String shufflE_COMMAND_SYNTAX = Config.SHUFFLE_COMMAND_SYNTAX;

                                             this.sendMessage(commandSender, (Long)var7, shufflE_COMMAND_SYNTAX);
                                          } else {
                                             String var310 = stringArray[1];
                                             Player player27 = Bukkit.getPlayer(var310);
                                             if (player27 == null) {
                                                String invaliD_TARGET8 = Config.INVALID_TARGET;

                                                this.sendMessage(commandSender, (Long)var7, invaliD_TARGET8);
                                                return true;
                                             }

                                             PlayerUtil.shuffleHotbar(player27);

                                             this.sendMessage(commandSender, (Long)var7, Config.SHUFFLED_HOTBAR.replaceAll("%player%", var310));
                                          }
                                       }
                                    } else if (stringArray[0].equalsIgnoreCase("rotate")) {
                                       if (commandSender.hasPermission("vulcan.rotate")) {
                                          if (stringArray.length == 1) {
                                             String rotatE_COMMAND_SYNTAX = Config.ROTATE_COMMAND_SYNTAX;

                                             this.sendMessage(commandSender, (Long)var7, rotatE_COMMAND_SYNTAX);
                                          } else {
                                             String var311 = stringArray[1];
                                             Player player28 = Bukkit.getPlayer(var311);
                                             if (player28 == null) {
                                                String invaliD_TARGET9 = Config.INVALID_TARGET;

                                                this.sendMessage(commandSender, (Long)var7, invaliD_TARGET9);
                                                return true;
                                             }

                                             PlayerUtil.rotateRandomly(player28, (Long)var17);
                                             if (commandSender instanceof Player) {
                                                this.sendMessage(commandSender, (Long)var7, Config.RANDOMLY_ROTATED.replaceAll("%player%", var311));
                                             }
                                          }
                                       }
                                    } else if (stringArray[0].equalsIgnoreCase("violations")) {
                                       if (!commandSender.hasPermission("vulcan.violations")) {
                                          String nO_PERMISSION12 = Config.NO_PERMISSION;

                                          this.sendMessage(commandSender, (Long)var7, nO_PERMISSION12);
                                          return true;
                                       }

                                       if (stringArray.length == 1) {
                                          String violationS_COMMAND_SYNTAX = Config.VIOLATIONS_COMMAND_SYNTAX;

                                          this.sendMessage(commandSender, (Long)var7, violationS_COMMAND_SYNTAX);
                                       } else {
                                          String var312 = stringArray[1];
                                          Player player29 = Bukkit.getPlayer(var312);
                                          if (player29 == null) {
                                             String invaliD_TARGET10 = Config.INVALID_TARGET;

                                             this.sendMessage(commandSender, (Long)var7, invaliD_TARGET10);
                                             return true;
                                          }

                                          PlayerData playerData5 = Vulcan.INSTANCE.getPlayerDataManager().getPlayerData((org.bukkit.entity.Player)(player29));
                                          if (playerData5 == null) {
                                             String invaliD_TARGET11 = Config.INVALID_TARGET;

                                             this.sendMessage(commandSender, (Long)var7, invaliD_TARGET11);
                                             return true;
                                          }

                                          int totalViolations = playerData5.getTotalViolations();
                                          if (totalViolations < 1) {
                                             String nO_LOGS = Config.NO_LOGS;

                                             this.sendMessage(commandSender, (Long)var7, nO_LOGS);
                                             return true;
                                          }

                                          this.sendLine((Long)var15, commandSender);
                                          StringBuilder stringBuilder = new StringBuilder();

                                          this.sendMessage(commandSender, (Long)var7, stringBuilder.append("&7Total Violations for &c")
                                             .append(var312)
                                             .append(" &7(&c")
                                             .append(totalViolations)
                                             .append("&7):")
                                             .toString());

                                          for (AbstractCheck abstractCheck : ((java.lang.Iterable<AbstractCheck>) (java.lang.Iterable<?>) playerData5.getChecks())) {
                                             if (abstractCheck.getVl() > 0) {
                                                stringBuilder = new StringBuilder().append(" &8- &b");
                                                final java.lang.Long var200Arg0 = var21;

                                                this.sendMessage(commandSender, (Long)var7, stringBuilder.append(abstractCheck.getCheckInfo(var200Arg0).name())
                                                   .append(" &7(&bType ")
                                                   .append(Character.toUpperCase(abstractCheck.getType()))
                                                   .append("&7) VL: ")
                                                   .append(abstractCheck.getVl())
                                                   .toString());
                                             }
                                          }

                                          this.sendLine((Long)var15, commandSender);
                                       }
                                    } else {
                                       var10000 = stringArray[0];

                                       if (var10000.equalsIgnoreCase("cps")) {
                                          if (!commandSender.hasPermission("vulcan.cps")) {
                                             String nO_PERMISSION13 = Config.NO_PERMISSION;

                                             this.sendMessage(commandSender, (Long)var7, nO_PERMISSION13);
                                             return true;
                                          }

                                          if (stringArray.length == 1) {
                                             String cpS_COMMAND_SYNTAX = Config.CPS_COMMAND_SYNTAX;

                                             this.sendMessage(commandSender, (Long)var7, cpS_COMMAND_SYNTAX);
                                          } else {
                                             String var313 = stringArray[1];
                                             Player player30 = Bukkit.getPlayer(var313);
                                             if (player30 == null) {
                                                String invaliD_TARGET12 = Config.INVALID_TARGET;

                                                this.sendMessage(commandSender, (Long)var7, invaliD_TARGET12);
                                                return true;
                                             }

                                             PlayerData playerData6 = Vulcan.INSTANCE.getPlayerDataManager().getPlayerData((org.bukkit.entity.Player)(player30));
                                             if (playerData6 == null) {
                                                String invaliD_TARGET13 = Config.INVALID_TARGET;

                                                this.sendMessage(commandSender, (Long)var7, invaliD_TARGET13);
                                                return true;
                                             }

                                             DecimalFormat decimalFormat = new DecimalFormat("##.##");

                                             ClickProcessor clickProcessor = playerData6.getClickProcessor();

                                             String var350 = decimalFormat.format(clickProcessor.getCps());

                                             this.sendMessage(commandSender, (Long)var7, Config.CPS_COMMAND.replaceAll("%cps%", var350).replace("%player%", var313));
                                          }
                                       } else {
                                          var10000 = stringArray[0];

                                          if (!var10000.equalsIgnoreCase("kb") && !stringArray[0].equalsIgnoreCase("knockback")) {
                                             var10000 = stringArray[0];

                                             if (var10000.equalsIgnoreCase("reset")) {
                                                if (!commandSender.hasPermission("vulcan.reset")) {
                                                   String nO_PERMISSION14 = Config.NO_PERMISSION;

                                                   this.sendMessage(commandSender, (Long)var7, nO_PERMISSION14);
                                                   return true;
                                                }

                                                if (stringArray.length == 1) {
                                                   ResetManager.reset((Long)var11);
                                                } else {
                                                   String var315 = stringArray[1];
                                                   Player player31 = Bukkit.getPlayer(var315);
                                                   if (player31 == null) {
                                                      String invaliD_TARGET14 = Config.INVALID_TARGET;

                                                      this.sendMessage(commandSender, (Long)var7, invaliD_TARGET14);
                                                      return true;
                                                   }

                                                   PlayerData playerData7 = Vulcan.INSTANCE.getPlayerDataManager().getPlayerData((org.bukkit.entity.Player)(player31));
                                                   if (playerData7 == null) {
                                                      String invaliD_TARGET15 = Config.INVALID_TARGET;

                                                      this.sendMessage(commandSender, (Long)var7, invaliD_TARGET15);
                                                      return true;
                                                   }

                                                   for (Check check3 : ((java.lang.Iterable<Check>) (java.lang.Iterable<?>) playerData7.getChecks())) {
                                                      check3.setVl(0);
                                                      check3.setBuffer(0.0);
                                                   }

                                                   playerData7.setMovementViolations((Integer)0);

                                                   playerData7.setTotalViolations((Integer)0);

                                                   playerData7.setCombatViolations((Integer)0);

                                                   playerData7.setAutoClickerViolations((Integer)0);

                                                   playerData7.setScaffoldViolations((Integer)0);

                                                   playerData7.setPlayerViolations((Integer)0);

                                                   playerData7.setTimerViolations((Integer)0);

                                                   this.sendMessage(commandSender, (Long)var7, Config.VIOLATIONS_RESET.replaceAll("%player%", var315));
                                                }
                                             } else {
                                                var10000 = stringArray[0];

                                                if (var10000.equalsIgnoreCase("connection")) {
                                                   if (!commandSender.hasPermission("vulcan.connection")) {
                                                      String nO_PERMISSION15 = Config.NO_PERMISSION;

                                                      this.sendMessage(commandSender, (Long)var7, nO_PERMISSION15);
                                                      return true;
                                                   }

                                                   if (stringArray.length == 1) {
                                                      String connectioN_COMMAND_SYNTAX = Config.CONNECTION_COMMAND_SYNTAX;

                                                      this.sendMessage(commandSender, (Long)var7, connectioN_COMMAND_SYNTAX);
                                                   } else {
                                                      Player player32 = Bukkit.getPlayer(stringArray[1]);
                                                      if (player32 == null) {
                                                         String invaliD_TARGET16 = Config.INVALID_TARGET;

                                                         this.sendMessage(commandSender, (Long)var7, invaliD_TARGET16);
                                                         return true;
                                                      }

                                                      PlayerData playerData8 = Vulcan.INSTANCE.getPlayerDataManager().getPlayerData((org.bukkit.entity.Player)(player32));
                                                      if (playerData8 == null) {
                                                         String invaliD_TARGET17 = Config.INVALID_TARGET;

                                                         this.sendMessage(commandSender, (Long)var7, invaliD_TARGET17);
                                                         return true;
                                                      }

                                                      String var352 = Long.toString(playerData8.getConfirmationProcessor().getConfirmationPing());

                                                      String var361 = Integer.toString(playerData8.getConnectionProcessor().getKeepAlivePing());
                                                      long currentTimeMillis2 = System.currentTimeMillis();

                                                      ConfirmationProcessor confirmationProcessor = playerData8.getConfirmationProcessor();

                                                      String var368 = Long.toString(currentTimeMillis2 - confirmationProcessor.method_8d0bf9176bdf());

                                                      String var373 = Long.toString(playerData8.getConnectionProcessor().getFlyingDelay());

                                                      String var377 = Integer.toString(playerData8.getConfirmationProcessor().getPendingConfirmations().size());
                                                      Config.CONNECTION_COMMAND
                                                      .forEach(
                                                         ((java.util.function.Consumer<java.lang.String>) (var8 -> {
                                                            long var11x = 0x5A2BA66CB6ABL;

                                                            this.sendMessage(commandSender, (Long)var11x, var8.replaceAll("%player%", player32.getName())
                                                            .replaceAll("%transaction-ping%", var352)
                                                            .replaceAll("%keepalive-ping%", var361)
                                                            .replaceAll("%queued-transactions%", var377)
                                                            .replaceAll("%last-replied-transaction%", var368)
                                                            .replaceAll("%flying-delay%", var373));
                                                      }))
                                                      );
                                                      StringBuilder stringBuilder2 = new StringBuilder().append("Pending Confirmations (");

                                                      ConfirmationProcessor confirmationProcessor2 = playerData8.getConfirmationProcessor();

                                                      stringBuilder2 = stringBuilder2.append(confirmationProcessor2.getPendingConfirmations().size()).append("): ");

                                                      confirmationProcessor2 = playerData8.getConfirmationProcessor();

                                                      this.sendMessage(commandSender, (Long)var7, (String)stringBuilder2.append((Object) (confirmationProcessor2.getPendingConfirmations().stream().map(((java.util.function.Function<me.frep.vulcan.spigot.PendingConfirmation, java.lang.String>) (var0 -> {
                                                            return String.valueOf(var0.getId());
                                                      }))).collect(Collectors.joining(", ")))).toString());
                                                      stringBuilder2 = new StringBuilder().append("&7Last Replied IDs: ");

                                                      this.sendMessage(commandSender, (Long)var7, (String)stringBuilder2.append(
                                                         playerData8.method_71a2033b7010().stream().map(((java.util.function.Function<java.lang.Integer, java.lang.String>) (String::valueOf))).collect(Collectors.joining("&7, &c"))
                                                      )
                                                         .toString());
                                                   }
                                                } else {
                                                   var10000 = stringArray[0];

                                                   if (var10000.equalsIgnoreCase("dump")) {
                                                      if (!commandSender.hasPermission("vulcan.dump")) {
                                                         String nO_PERMISSION16 = Config.NO_PERMISSION;

                                                         this.sendMessage(commandSender, (Long)var7, nO_PERMISSION16);
                                                         return true;
                                                      }

                                                      this.sendLine((Long)var15, commandSender);

                                                      this.sendMessage(commandSender, (Long)var7, (("&7Vulcan Version: &c" + Vulcan.INSTANCE.getPlugin().getDescription().getVersion())));
                                                      StringBuilder stringBuilder3 = new StringBuilder().append("&7Server Version: &c");

                                                      this.sendMessage(commandSender, (Long)var7, stringBuilder3.append(ServerUtil.getServerVersion()).toString());

                                                      this.sendMessage(commandSender, (Long)var7, (("&7Server Software: &c" + Bukkit.getName() + " " + Bukkit.getVersion())));

                                                      this.sendMessage(commandSender, (Long)var7, (("&7PacketEvents Version: &c"
                                                         + Bukkit.getPluginManager().getPlugin("packetevents").getDescription().getVersion())));

                                                      final java.lang.Long var260Arg1 = var7;
                                                      final java.lang.String var260Arg2 = "";
                                                      this.sendMessage(commandSender, var260Arg1, "");
                                                      stringBuilder3 = new StringBuilder().append("&7TPS: &c");
                                                      final java.lang.Long var261Arg0 = var13;

                                                      this.sendMessage(commandSender, (Long)var7, stringBuilder3.append(ServerUtil.getTPS(var261Arg0)).toString());

                                                      final java.lang.Long var263Arg1 = var7;
                                                      final java.lang.String var263Arg2 = "";
                                                      this.sendMessage(commandSender, var263Arg1, "");

                                                      this.sendMessage(commandSender, (Long)var7, (("&7ID: &c" + Vulcan.INSTANCE.getSpigot())));

                                                      this.sendMessage(commandSender, (Long)var7, (("&7Nonce: &c" + Vulcan.INSTANCE.getNonce())));

                                                      this.sendLine((Long)var15, commandSender);
                                                   } else {
                                                      var10000 = stringArray[0];

                                                      if (!var10000.equalsIgnoreCase("profile")) {
                                                         String unknowN_COMMAND = Config.UNKNOWN_COMMAND;

                                                         this.sendMessage(commandSender, (Long)var7, unknowN_COMMAND);
                                                         return true;
                                                      }

                                                      if (!commandSender.hasPermission("vulcan.profile")) {
                                                         String nO_PERMISSION17 = Config.NO_PERMISSION;

                                                         this.sendMessage(commandSender, (Long)var7, nO_PERMISSION17);
                                                         return true;
                                                      }

                                                      if (stringArray.length == 1) {
                                                         String profilE_COMMAND_SYNTAX = Config.PROFILE_COMMAND_SYNTAX;

                                                         this.sendMessage(commandSender, (Long)var7, profilE_COMMAND_SYNTAX);
                                                      } else {
                                                         String var317 = stringArray[1];
                                                         Player player33 = Bukkit.getPlayer(var317);
                                                         if (player33 == null) {
                                                            String invaliD_TARGET18 = Config.INVALID_TARGET;

                                                            this.sendMessage(commandSender, (Long)var7, invaliD_TARGET18);
                                                            return true;
                                                         }

                                                         PlayerData playerData9 = Vulcan.INSTANCE.getPlayerDataManager().getPlayerData((org.bukkit.entity.Player)(player33));
                                                         if (playerData9 != null) {
                                                            if (ServerUtil.isHigherThan1_13()) {
                                                               String var353 = playerData9.getClientBrand() == null ? "Unresolved" : playerData9.getClientBrand();

                                                               String var362 = Integer.toString(playerData9.getRotationProcessor().getSensitivity());
                                                               String var369 = Integer.toString(playerData9.getTotalViolations());
                                                               String var374 = Integer.toString(playerData9.getCombatViolations());
                                                               String var378 = Integer.toString(playerData9.getMovementViolations());
                                                               String var380 = Integer.toString(playerData9.getPlayerViolations());

                                                               String releaseName = playerData9.getUser().getClientVersion().getReleaseName();

                                                               String var384 = MathUtil.trim((Double)playerData9.getClickProcessor().getCps());

                                                               String var386 = playerData9.getPlayer().getUniqueId().toString();

                                                               if (playerData9.getPositionProcessor().getNearbyBlocksModern() == null) {
                                                                  var10000 = "Empty";
                                                               } else {
                                                                  var10000 = playerData9.getPositionProcessor().getNearbyBlocksModern().toString();
                                                               }

                                                               String var388 = var10000;

                                                               if (playerData9.getPositionProcessor().getNearbyEntities() == null) {
                                                                  var10000 = "Empty";
                                                               } else {
                                                                  var10000 = playerData9.getPositionProcessor().getNearbyEntities().toString();
                                                               }

                                                               String var390 = var10000;
                                                               Config.PROFILE_COMMAND
                                                               .forEach(
                                                                  ((java.util.function.Consumer<java.lang.String>) (var15x -> {
                                                                     long var18 = 0x5A2BA66CB6ABL;

                                                                     String var10002x = var15x.replaceAll("%player%", var317)
                                                                     .replaceAll("%client-brand%", var353)
                                                                     .replaceAll("%cps%", var384)
                                                                     .replaceAll("%uuid%", var386);

                                                                     ActionProcessor var10004x = playerData9.getActionProcessor();

                                                                     var10002x = var10002x.replaceAll(
                                                                     "%move-speed%", Double.toString(var10004x.getGenericMovementSpeed())
                                                                  );

                                                                     PositionProcessor var37x = playerData9.getPositionProcessor();

                                                                     var10002x = var10002x.replaceAll("%x%", Integer.toString(var37x.getBlockX()));

                                                                     PositionProcessor var38x = playerData9.getPositionProcessor();

                                                                     var10002x = var10002x.replaceAll("%y%", Integer.toString(var38x.getBlockY()));

                                                                     PositionProcessor var39x = playerData9.getPositionProcessor();

                                                                     var10002x = var10002x.replaceAll("%z%", Integer.toString(var39x.getBlockZ()));

                                                                     var10002x = var10002x.replaceAll(
                                                                     "%world%", playerData9.getPlayer().getWorld().getName()
                                                                  );

                                                                     this.sendMessage(commandSender, (Long)var18, var10002x.replaceAll(
                                                                     "%potion-effects%",
                                                                     playerData9.getPlayer().getActivePotionEffects().toString()
                                                                  )
                                                                     .replaceAll("%nearby-blocks%", var388)
                                                                     .replaceAll("%nearby-entities%", var390)
                                                                     .replaceAll("%client-version%", releaseName)
                                                                     .replaceAll("%total-violations%", var369)
                                                                     .replaceAll("%combat-violations%", var374)
                                                                     .replaceAll("%movement-violations%", var378)
                                                                     .replaceAll("%player-violations%", var380)
                                                                     .replaceAll("%sensitivity%", var362));
                                                               }))
                                                               );
                                                            } else {
                                                               String var354 = playerData9.getClientBrand() == null ? "Unresolved" : playerData9.getClientBrand();

                                                               String var363 = Integer.toString(playerData9.getRotationProcessor().getSensitivity());
                                                               String var370 = Integer.toString(playerData9.getTotalViolations());
                                                               String var375 = Integer.toString(playerData9.getCombatViolations());
                                                               String var379 = Integer.toString(playerData9.getMovementViolations());
                                                               String var381 = Integer.toString(playerData9.getPlayerViolations());

                                                               String releaseName2 = playerData9.getUser().getClientVersion().getReleaseName();

                                                               String var385 = MathUtil.trim((Double)playerData9.getClickProcessor().getCps());

                                                               String var387 = playerData9.getPlayer().getUniqueId().toString();

                                                               if (playerData9.getPositionProcessor().getNearbyBlocks() == null) {
                                                                  var10000 = "Empty";
                                                               } else {
                                                                  var10000 = playerData9.getPositionProcessor().getNearbyBlocks().toString();
                                                               }

                                                               String var389 = var10000;

                                                               if (playerData9.getPositionProcessor().getNearbyEntities() == null) {
                                                                  var10000 = "Empty";
                                                               } else {
                                                                  var10000 = playerData9.getPositionProcessor().getNearbyEntities().toString();
                                                               }

                                                               String var391 = var10000;
                                                               Config.PROFILE_COMMAND
                                                               .forEach(
                                                                  ((java.util.function.Consumer<java.lang.String>) (var15x -> {
                                                                     long var18 = 0x5A2BA66CB6ABL;

                                                                     String var10002x = var15x.replaceAll("%player%", var317)
                                                                     .replaceAll("%client-brand%", var354)
                                                                     .replaceAll("%cps%", var385)
                                                                     .replaceAll("%uuid%", var387);

                                                                     ActionProcessor var10004x = playerData9.getActionProcessor();

                                                                     var10002x = var10002x.replaceAll(
                                                                     "%move-speed%", Double.toString(var10004x.getGenericMovementSpeed())
                                                                  );

                                                                     PositionProcessor var37x = playerData9.getPositionProcessor();

                                                                     var10002x = var10002x.replaceAll("%x%", Integer.toString(var37x.getBlockX()));

                                                                     PositionProcessor var38x = playerData9.getPositionProcessor();

                                                                     var10002x = var10002x.replaceAll("%y%", Integer.toString(var38x.getBlockY()));

                                                                     PositionProcessor var39x = playerData9.getPositionProcessor();

                                                                     var10002x = var10002x.replaceAll("%z%", Integer.toString(var39x.getBlockZ()));

                                                                     var10002x = var10002x.replaceAll(
                                                                     "%world%", playerData9.getPlayer().getWorld().getName()
                                                                  );

                                                                     this.sendMessage(commandSender, (Long)var18, var10002x.replaceAll(
                                                                     "%potion-effects%",
                                                                     playerData9.getPlayer().getActivePotionEffects().toString()
                                                                  )
                                                                     .replaceAll("%nearby-blocks%", var389)
                                                                     .replaceAll("%nearby-entities%", var391)
                                                                     .replaceAll("%client-version%", releaseName2)
                                                                     .replaceAll("%total-violations%", var370)
                                                                     .replaceAll("%combat-violations%", var375)
                                                                     .replaceAll("%movement-violations%", var379)
                                                                     .replaceAll("%player-violations%", var381)
                                                                     .replaceAll("%sensitivity%", var363));
                                                               }))
                                                               );
                                                            }
                                                         }
                                                      }
                                                   }
                                                }
                                             }
                                          } else {
                                             if (!commandSender.hasPermission("vulcan.kb") && !commandSender.hasPermission("vulcan.knockback")) {
                                                String nO_PERMISSION18 = Config.NO_PERMISSION;

                                                this.sendMessage(commandSender, (Long)var7, nO_PERMISSION18);
                                                return true;
                                             }

                                             if (stringArray.length == 1) {
                                                String kB_COMMAND_SYNTAX = Config.KB_COMMAND_SYNTAX;

                                                this.sendMessage(commandSender, (Long)var7, kB_COMMAND_SYNTAX);
                                             } else {
                                                String var314 = stringArray[1];
                                                Player player34 = Bukkit.getPlayer(var314);
                                                if (player34 == null) {
                                                   String invaliD_TARGET19 = Config.INVALID_TARGET;

                                                   this.sendMessage(commandSender, (Long)var7, invaliD_TARGET19);
                                                   return true;
                                                }

                                                Vector vector = new Vector(0.75, 1.0, 0.75);
                                                player34.setVelocity(vector);

                                                this.sendMessage(commandSender, (Long)var7, Config.KB_TEST_SUCCESS.replaceAll("%player%", var314));
                                             }
                                          }
                                       }
                                    }
                                 }
                              }
                           }
                        }
                     }
                  }
               }
            }
         }
      }

      return true;
   }

   private void sendPluginMessage(Player player, String var2) {
      ByteArrayDataOutput byteArrayDataOutput = ByteStreams.newDataOutput();

      byteArrayDataOutput.writeUTF("punishment");
      byteArrayDataOutput.writeUTF(var2);
      player.sendPluginMessage(Vulcan.INSTANCE.getPlugin(), "vulcan:bungee", byteArrayDataOutput.toByteArray());
   }

   public static void setVulcanCommandControlState(String var0) {
      Vulcan_h = var0;
   }

   // Legacy entry retained for reflective and external callers.
   public static void method_a7a6d845a737(String var0) {
      setVulcanCommandControlState(var0);
   }

   public static String getVulcanCommandControlState() {
      return Vulcan_h;
   }

   // Legacy entry retained for reflective and external callers.
   public static String method_88ec89ee3528() {
      return getVulcanCommandControlState();
   }

   private static RuntimeException a(RuntimeException runtimeException) {
      return runtimeException;
   }
}
