package me.frep.vulcan.spigot.jday.config;
import me.frep.vulcan.spigot.Vulcan;

import java.io.File;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.configuration.file.YamlConfiguration;

public class JDayConfig {
   private final File userFile;
   private final FileConfiguration userConfig;
   private static int[] Vulcan_n = null;
   private static final long a = 50001673899722L;
   private static final String b = ".yml";

   public JDayConfig(String var1) {
      super();

      this.userFile = new File(Vulcan.INSTANCE.getPlugin().getDataFolder() + File.separator, var1 + ".yml");
      this.userConfig = YamlConfiguration.loadConfiguration(this.userFile);
   }

   public FileConfiguration getConfigFile() {
      return this.userConfig;
   }

   public void saveConfigFile() {
      try {
         this.getConfigFile().save(this.userFile);
      } catch (Exception exception) {
         exception.printStackTrace();
      }
   }

   public static void setJDayConfigControlState(int[] intArray) {
      Vulcan_n = intArray;
   }

   // Legacy entry retained for reflective and external callers.
   public static void method_17dd29c37a37(int[] intArray) {
      setJDayConfigControlState(intArray);
   }

   public static int[] getJDayConfigControlState() {
      return Vulcan_n;
   }

   // Legacy entry retained for reflective and external callers.
   public static int[] method_42adf2bbe2e0() {
      return getJDayConfigControlState();
   }

   private static RuntimeException a(RuntimeException runtimeException) {
      return runtimeException;
   }
}
