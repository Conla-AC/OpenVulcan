package me.frep.vulcan.spigot.config;
import me.frep.vulcan.spigot.Vulcan;
import me.frep.vulcan.spigot.VulcanPlugin;

import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.util.Date;
import java.util.logging.Level;
import me.frep.vulcan.spigot.config.type.CommentedConfiguration;

public final class Stats {
   private static final String fileName = "stats";
   private static CommentedConfiguration config;
   private static File file;
   private static final long a = 1138193883420L;
   
   public static void save(long var0) {
      long var5 = var0;
      var5 = a ^ var5;
      long xorValue = var5 ^ 27010901564201L;

      try {
         config.save(file);
      } catch (Exception exception) {
         File dataFolder = Vulcan.INSTANCE.getPlugin().getDataFolder();
         String var10003 = "";
         
         File file2 = new File(dataFolder, (var10003 + "stats.broken." + new Date().getTime()));
         Vulcan.INSTANCE.getPlugin().getLogger().log(Level.SEVERE, "Could not save: stats.yml");
         Vulcan.INSTANCE.getPlugin().getLogger().log(Level.SEVERE, "Regenerating file and renaming the current file to: " + file2.getName());
         Vulcan.INSTANCE.getPlugin().getLogger().log(Level.SEVERE, "You can try fixing the file with a yaml parser online!");
         file.renameTo(file2);
         
         initialize((Long)xorValue);
      }
   }

   public static void reload(long var0) {
      long var5 = var0;
      var5 = a ^ var5;
      long xorValue2 = var5 ^ 133130750416139L;

      try {
         config.load(file);
      } catch (Exception exception2) {
         File dataFolder = Vulcan.INSTANCE.getPlugin().getDataFolder();
         String var10003 = "";
         
         File file3 = new File(dataFolder, (var10003 + "stats.broken." + new Date().getTime()));
         Vulcan.INSTANCE.getPlugin().getLogger().log(Level.SEVERE, "Could not save: stats.yml");
         Vulcan.INSTANCE.getPlugin().getLogger().log(Level.SEVERE, "Regenerating file and renaming the current file to: " + file3.getName());
         Vulcan.INSTANCE.getPlugin().getLogger().log(Level.SEVERE, "You can try fixing the file with a yaml parser online!");
         file.renameTo(file3);
         
         initialize((Long)xorValue2);
      }
   }

   public static void initialize(long var0) {
      long var5 = var0;
      var5 = a ^ var5;
      long xorValue3 = var5 ^ 64586581981187L;
      long xorValue4 = var5 ^ 123939513874512L;
      long xorValue5 = var5 ^ 125825782070922L;
      if (!Vulcan.INSTANCE.getPlugin().getDataFolder().exists()) {
         Vulcan.INSTANCE.getPlugin().getDataFolder().mkdir();
      }

      file = new File(Vulcan.INSTANCE.getPlugin().getDataFolder(), "stats.yml");
      if (!file.exists()) {
         file.getParentFile().mkdirs();
         InputStream resource = Vulcan.INSTANCE.getPlugin().getResource("stats.yml");
         File file4 = file;
         
         copy((Long)xorValue3, resource, file4);
      }

      config = CommentedConfiguration.method_d88fc8f46306(file, (Long)xorValue4);

      try {
         CommentedConfiguration commentedConfiguration = config;
         File file5 = file;
         VulcanPlugin plugin = Vulcan.INSTANCE.getPlugin();
         
         commentedConfiguration.syncWithConfig(file5, (Long)xorValue5, plugin.getResource("stats.yml"), new String[]{"NONE"});
      } catch (Exception exception3) {
      }
   }

   private static void copy(long var0, InputStream inputStream, File file6) {
      
      try {
         FileOutputStream fileOutputStream = new FileOutputStream(file6);
         byte[] byteArray = new byte[1024];

         int var14;
         while ((var14 = inputStream.read(byteArray)) > 0) {
            fileOutputStream.write(byteArray, 0, var14);
         }

         fileOutputStream.close();
         inputStream.close();
      } catch (Exception exception4) {
         exception4.printStackTrace();
      }
   }

   public static int getInt(String var0) {
      
      return config.getInt(var0);
   }

   public static int getPunishments() {
      
      return getInt("punishments");
   }

   public static void set(long var0, String var2, Object var3) {
      long var9 = var0;
      
      var9 = a ^ var9;
      long xorValue6 = var9 ^ 71464206185747L;
      long xorValue7 = var9 ^ 36812478790449L;
      
      config.set(var2, var3);
      
      save((Long)xorValue6);
      
      reload((Long)xorValue7);
   }

   private Stats() {
      throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
   }

   private static Exception a(Exception exception5) {
      return exception5;
   }

}
