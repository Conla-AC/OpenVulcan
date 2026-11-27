package me.frep.vulcan.spigot.hook.placeholderapi;
import me.frep.vulcan.spigot.Vulcan;
import me.frep.vulcan.spigot.VulcanPlugin;

import me.clip.placeholderapi.expansion.PlaceholderExpansion;
import me.frep.vulcan.spigot.data.PlayerData;
import org.bukkit.entity.Player;
import me.frep.vulcan.spigot.config.Stats;
import me.frep.vulcan.spigot.data.processor.ClickProcessor;

public class PlaceholderAPIExtension extends PlaceholderExpansion {
   private final VulcanPlugin plugin;
   private static int Vulcan_D = 48;
   private static final long a = 45564129868915L;

   public PlaceholderAPIExtension() {
      super();

      this.plugin = Vulcan.INSTANCE.getPlugin();
   }

   @Override
   public boolean persist() {
      return true;
   }

   @Override
   public boolean canRegister() {
      return true;
   }

   @Override
   public String getAuthor() {
      return this.plugin.getDescription().getAuthors().toString();
   }

   @Override
   public String getIdentifier() {
      return "Vulcan";
   }

   @Override
   public String getVersion() {
      return this.plugin.getDescription().getVersion();
   }

   @Override
   public String onPlaceholderRequest(Player player, String var2) {
      if (player == null) {
         return "";
      }

      PlayerData playerData = Vulcan.INSTANCE.getPlayerDataManager().getPlayerData((org.bukkit.entity.Player)(player));
      if (playerData == null) {
         return "";
      }

      switch (var2) {
         case "cps":
         Object[] objectArray = new Object[0];
         ClickProcessor clickProcessor = playerData.getClickProcessor();
         Object[] objectArray2 = new Object[0];
         return Double.toString(clickProcessor.getCps());
         case "total_violations":
         return Integer.toString(playerData.getTotalViolations());
         case "combat_violations":
         return Integer.toString(playerData.getCombatViolations());
         case "movement_violations":
         return Integer.toString(playerData.getMovementViolations());
         case "player_violations":
         return Integer.toString(playerData.getPlayerViolations());
         case "client_brand":
         return playerData.getClientBrand();
         case "total_punishments":
         Object[] objectArray3 = new Object[0];
         return Integer.toString(Stats.getPunishments());
         default:
         return null;
      }
   }

   public static void setPlaceholderAPIExtensionControlState(int var0) {
      Vulcan_D = var0;
   }

   // Legacy entry retained for reflective and external callers.
   public static void method_3d521024b1da(int var0) {
      setPlaceholderAPIExtensionControlState(var0);
   }

   public static int getPlaceholderAPIExtensionControlState() {
      return Vulcan_D;
   }

   // Legacy entry retained for reflective and external callers.
   public static int method_e58328b1617e() {
      return getPlaceholderAPIExtensionControlState();
   }

   public static int method_d1dc82c3c03e() {
      return 0;
   }

   private static RuntimeException a(RuntimeException runtimeException) {
      return runtimeException;
   }
}
