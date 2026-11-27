package me.frep.vulcan.spigot.util;

import java.util.List;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.check.data.CheckData;
import me.frep.vulcan.spigot.check.manager.CheckManager;
import me.frep.vulcan.spigot.config.Config;

public final class CacheUtil {
   private static final long a = 131653267882897L;
   
   public static void resetConfigValues(long unusedKey) {
      
      Config.CHECK_DATA.clear();
      Config.ENABLED_CHECKS.clear();
      Config.MAX_VIOLATIONS.clear();
      Config.ALERT_INTERVAL.clear();
      Config.MINIMUM_VL_TO_NOTIFY.clear();
      Config.PUNISHMENT_COMMANDS.clear();
      Config.PUNISHABLE.clear();
      Config.BROADCAST_PUNISHMENT.clear();
      
      Config.SETBACKS.clear();
      Config.MAX_BUFFERS.clear();
      Config.BUFFER_DECAYS.clear();
      Config.BUFFER_MULTIPLES.clear();
      Config.HOTBAR_SHUFFLE.clear();
      Config.HOTBAR_SHUFFLE_MINIMUM.clear();
      Config.HOTBAR_SHUFFLE_EVERY.clear();
      Config.RANDOM_ROTATION.clear();
      Config.RANDOM_ROTATION_MINIMUM.clear();
      Config.RANDOM_ROTATION_EVERY.clear();
      Config.DISCORD_ALERT_INTERVAL.clear();
      Config.MINIMUM_VIOLATIONS_TO_SETBACK.clear();
   }

   public static void updateCheckValues(long unusedKey) {
      
      Class[] checkClasses = CheckManager.CHECKS;

      for (Class checkClass : checkClasses) {
         CheckInfo checkInfo = ((CheckInfo) checkClass.getAnnotation(CheckInfo.class));
         String category = "";
         if (checkClass.getName().contains("combat")) {
            
            category = "combat";
         } else if (checkClass.getName().contains("movement")) {
            
            category = "movement";
         } else if (checkClass.getName().contains("player")) {
            
            category = "player";
         }

         String normalizedName = checkInfo.name().replaceAll(" ", "").toLowerCase();
         char checkType = Character.toLowerCase(checkInfo.type());

         String configPath = ("" + "checks." + category + "." + normalizedName + "." + checkType + ".");
         
         boolean enabled = Config.getBoolean(((configPath + "enabled")));
         
         int maxViolations = Config.getInt(((configPath + "max-violations")));
         
         int minimumViolationsToNotify = Config.getInt(((configPath + "dont-alert-until")));
         
         int alertInterval = Config.getInt(((configPath + "alert-interval")));
         
         int maximumPing = Config.getInt(((configPath + "maximum-ping")));
         
         double minimumTps = Config.getDouble(((configPath + "minimum-tps")));
         
         List<String> punishmentCommands = Config.getStringList(((configPath + "punishment-commands")));
         
         boolean punishable = Config.getBoolean(((configPath + "punishable")));
         
         boolean broadcastPunishment = Config.getBoolean(((configPath + "broadcast-punishment")));
         
         boolean setback = Config.getBoolean(((configPath + "setback")));
         
         int discordAlertInterval = Config.getInt(((configPath + "discord-alert-interval")));
         
         int minimumViolationsToSetback = Config.getInt(((configPath + "min-vl-to-setback")));
         Config.ENABLED_CHECKS.put(checkClass.getSimpleName(), enabled);
         Config.MAX_VIOLATIONS.put(checkClass.getSimpleName(), maxViolations);
         Config.MINIMUM_VL_TO_NOTIFY.put(checkClass.getSimpleName(), minimumViolationsToNotify);
         Config.ALERT_INTERVAL.put(checkClass.getSimpleName(), alertInterval);
         Config.MAXIMUM_PING.put(checkClass.getSimpleName(), maximumPing);
         Config.MINIMUM_TPS.put(checkClass.getSimpleName(), minimumTps);
         Config.PUNISHMENT_COMMANDS.put(checkClass.getSimpleName(), punishmentCommands);
         Config.PUNISHABLE.put(checkClass.getSimpleName(), punishable);
         Config.BROADCAST_PUNISHMENT.put(checkClass.getSimpleName(), broadcastPunishment);
         Config.SETBACKS.put(checkClass.getSimpleName(), setback);
         Config.DISCORD_ALERT_INTERVAL.put(checkClass.getSimpleName(), discordAlertInterval);
         Config.MINIMUM_VIOLATIONS_TO_SETBACK.put(checkClass.getSimpleName(), minimumViolationsToSetback);
         
         int maxBuffer = Config.getInt(((configPath + "buffer.max")));
         
         double bufferMultiple = Config.getDouble(((configPath + "buffer.multiple")));
         
         double bufferDecay = Config.getDouble(((configPath + "buffer.decay")));
         Config.MAX_BUFFERS.put(checkClass.getSimpleName(), maxBuffer);
         Config.BUFFER_MULTIPLES.put(checkClass.getSimpleName(), bufferMultiple);
         Config.BUFFER_DECAYS.put(checkClass.getSimpleName(), bufferDecay);
         
         boolean hotbarShuffle = Config.getBoolean(((configPath + "hotbar-shuffle.enabled")));
         
         int hotbarShuffleMinimum = Config.getInt(((configPath + "hotbar-shuffle.minimum-vl-to-shuffle")));
         
         int hotbarShuffleInterval = Config.getInt(((configPath + "hotbar-shuffle.shuffle-every")));
         Config.HOTBAR_SHUFFLE.put(checkClass.getSimpleName(), hotbarShuffle);
         Config.HOTBAR_SHUFFLE_MINIMUM.put(checkClass.getSimpleName(), hotbarShuffleMinimum);
         Config.HOTBAR_SHUFFLE_EVERY.put(checkClass.getSimpleName(), hotbarShuffleInterval);
         
         boolean randomRotation = Config.getBoolean(((configPath + "random-rotation.enabled")));
         
         int randomRotationMinimum = Config.getInt(((configPath + "random-rotation.minimum-vl-to-randomly-rotate")));
         
         int randomRotationInterval = Config.getInt(((configPath + "random-rotation.rotate-every")));
         Config.RANDOM_ROTATION.put(checkClass.getSimpleName(), randomRotation);
         Config.RANDOM_ROTATION_MINIMUM.put(checkClass.getSimpleName(), randomRotationMinimum);
         Config.RANDOM_ROTATION_EVERY.put(checkClass.getSimpleName(), randomRotationInterval);
         if (Config.ENABLE_API) {
            CheckData checkData = new CheckData(checkClass.getSimpleName());
            
            checkData.setEnabled((Boolean)enabled);
            
            checkData.setPunishable((Boolean)punishable);
            
            checkData.setBroadcastPunishment((Boolean)broadcastPunishment);
            
            checkData.setHotbarShuffle((Boolean)hotbarShuffle);
            
            checkData.setRandomRotation((Boolean)randomRotation);
            
            checkData.setMaxViolations((Integer)maxViolations);
            
            checkData.setAlertInterval((Integer)alertInterval);
            
            checkData.setMinimumVlToNotify((Integer)minimumViolationsToNotify);
            
            checkData.setMaximumPing((Integer)maximumPing);
            
            checkData.setRandomRotationInterval((Integer)randomRotationInterval);
            
            checkData.setRandomRotationMinimumVl((Integer)randomRotationMinimum);
            
            checkData.setHotbarShuffleMinimumVl((Integer)hotbarShuffleMinimum);
            
            checkData.setHotbarShuffleInterval((Integer)hotbarShuffleInterval);
            
            checkData.setMinimumTps((Double)minimumTps);
            
            checkData.setMaxBuffer((Double)((double)maxBuffer));
            
            checkData.setBufferDecay((Double)bufferDecay);
            
            checkData.setBufferMultiple((Double)bufferMultiple);
            
            checkData.setPunishmentCommands(punishmentCommands);
            Config.CHECK_DATA.put(checkClass.getSimpleName(), checkData);
         }
      }
   }

   private CacheUtil() {
      throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
   }

   private static UnsupportedOperationException a(UnsupportedOperationException unsupportedOperationException) {
      return unsupportedOperationException;
   }

}
