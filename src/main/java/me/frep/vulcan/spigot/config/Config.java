package me.frep.vulcan.spigot.config;

import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.logging.Level;
import me.frep.vulcan.spigot.util.CacheUtil;
import me.frep.vulcan.spigot.config.type.CommentedConfiguration;
import me.frep.vulcan.spigot.Vulcan;
import me.frep.vulcan.spigot.VulcanPlugin;
import org.bukkit.Bukkit;
import org.bukkit.Color;

public final class Config {
   public static final Map<String, me.frep.vulcan.spigot.check.data.CheckData> CHECK_DATA = new HashMap<>();
   public static final Map<String, Boolean> ENABLED_CHECKS = new HashMap<>();
   public static final Map<String, Integer> MAX_VIOLATIONS = new HashMap<>();
   public static final Map<String, Integer> ALERT_INTERVAL = new HashMap<>();
   public static final Map<String, Integer> MINIMUM_VL_TO_NOTIFY = new HashMap<>();
   public static final Map<String, java.util.List<String>> PUNISHMENT_COMMANDS = new HashMap<>();
   public static final Map<String, Boolean> PUNISHABLE = new HashMap<>();
   public static final Map<String, Boolean> BROADCAST_PUNISHMENT = new HashMap<>();
   public static final Map<String, Integer> MAXIMUM_PING = new HashMap<>();
   public static final Map<String, Double> MINIMUM_TPS = new HashMap<>();
   public static final Map<String, Boolean> SETBACKS = new HashMap<>();
   public static final Map<String, Integer> MAX_BUFFERS = new HashMap<>();
   public static final Map<String, Double> BUFFER_DECAYS = new HashMap<>();
   public static final Map<String, Double> BUFFER_MULTIPLES = new HashMap<>();
   public static final Map<String, Boolean> HOTBAR_SHUFFLE = new HashMap<>();
   public static final Map<String, Integer> HOTBAR_SHUFFLE_MINIMUM = new HashMap<>();
   public static final Map<String, Integer> HOTBAR_SHUFFLE_EVERY = new HashMap<>();
   public static final Map<String, Boolean> RANDOM_ROTATION = new HashMap<>();
   public static final Map<String, Integer> RANDOM_ROTATION_MINIMUM = new HashMap<>();
   public static final Map<String, Integer> RANDOM_ROTATION_EVERY = new HashMap<>();
   public static final Map<String, Integer> DISCORD_ALERT_INTERVAL = new HashMap<>();
   public static final Map<String, Integer> MINIMUM_VIOLATIONS_TO_SETBACK = new HashMap<>();
   public static String PREFIX;
   public static String NO_PERMISSION;
   public static String ALERTS_FORMAT;
   public static String ALERTS_ENABLED;
   public static String ALERTS_DISABLED;
   public static String CANT_EXECUTE_FROM_CONSOLE;
   public static String PUNISHMENT_MESSAGE;
   public static String BAN_COMMAND_SYNTAX;
   public static String RELOAD_SUCCESS;
   public static String KB_COMMAND_SYNTAX;
   public static String INVALID_TARGET;
   public static String KB_TEST_SUCCESS;
   public static String JDAY_COMMAND_SYNTAX;
   public static String JDAY_NO_PENDING_BANS;
   public static String JDAY_ADDED_TO_LIST;
   public static String RESET_COMMAND;
   public static String PROFILE_COMMAND_SYNTAX;
   public static String CLIENT_BRAND_ALERT_MESSAGE;
   public static String VERBOSE_ENABLED;
   public static String VERBOSE_DISABLED;
   public static String VERBOSE_FORMAT;
   public static String VIOLATION_RESET_MESSAGE;
   public static String ALERTS_CONSOLE_FORMAT;
   public static String LOG_FILE_ALERT_MESSAGE;
   public static String LOG_FILE_PUNISHMENT_MESSAGE;
   public static String ALERTS_SEVERITY_COLOR_1;
   public static String ALERTS_SEVERITY_COLOR_2;
   public static String ALERTS_SEVERITY_COLOR_3;
   public static String ALERTS_SEVERITY_COLOR_4;
   public static String ALERTS_SEVERITY_COLOR_5;
   public static String CPS_COMMAND;
   public static String NO_NEXT_PAGE;
   public static String NO_PREVIOUS_PAGE;
   public static String ENABLED_ALL_CHECKS;
   public static String DISABLED_ALL_CHECKS;
   public static String ENABLED_ALL_PUNISHMENTS;
   public static String DISABLED_ALL_PUNISHMENTS;
   public static String ENABLED_CHECK;
   public static String DISABLED_CHECK;
   public static String ENABLED_PUNISHMENT;
   public static String DISABLED_PUNISHMENT;
   public static String ENABLED_HOTBAR_SHUFFLE;
   public static String DISABLED_HOTBAR_SHUFFLE;
   public static String ENABLED_RANDOM_ROTATION;
   public static String DISABLED_RANDOM_ROTATION;
   public static String ENABLED_BROADCAST_PUNISHMENT;
   public static String DISABLED_BROADCAST_PUNISHMENT;
   public static String MUST_BE_AN_INTEGER;
   public static String MUST_BE_POSITIVE;
   public static String SET_MAX_BUFFER;
   public static String SET_HOTBAR_SHUFFLE_MINIMUM_VIOLATIONS;
   public static String SET_HOTBAR_SHUFFLE_INTERVAL;
   public static String SET_RANDOM_ROTATION_MINIMUM_VIOLATIONS;
   public static String SET_RANDOM_ROTATION_INTERVAL;
   public static String SET_ALERT_INTERVAL;
   public static String MUST_BE_NUMBER;
   public static String SET_BUFFER_MULTIPLE;
   public static String SET_BUFFER_DECAY;
   public static String SET_MAX_VIOLATIONS;
   public static String SET_MINIMUM_VIOLATIONS_TO_ALERT;
   public static String SET_MAXIMUM_PING;
   public static String SET_MINIMUM_TPS;
   public static String REMOVED_PUNISHMENT_COMMAND;
   public static String INVALID_INDEX_NUMBER;
   public static String STOPPED_EDITING_PUNISHMENT_COMMANDS;
   public static String ADDED_PUNISHMENT_COMMAND;
   public static String ENTER_PUNISHMENT_COMMAND;
   public static String REMOVE_PUNISHMENT_COMMAND;
   public static String DISABLE_CHECK_COMMAND_SYNTAX;
   public static String INVALID_CHECK;
   public static String CHECK_REMOVED;
   public static String VIOLATIONS_COMMAND_SYNTAX;
   public static String NO_LOGS;
   public static String CPS_COMMAND_SYNTAX;
   public static String CONNECTION_COMMAND_SYNTAX;
   public static String LOGS_COMMAND_SYNTAX;
   public static String NO_LOGS_FILE;
   public static String LOGS_COMMAND_NO_LOGS;
   public static String NO_PAGE;
   public static String LOGS_COMMAND_COLOR;
   public static String LOGS_COMMAND_HEADER_FOOTER;
   public static String UPDATE_AVAILABLE;
   public static String LATEST_VERSION;
   public static String SERVER_NAME;
   public static String FROZEN;
   public static String LOGGED_OUT_WHILE_FROZEN;
   public static String FROZE;
   public static String UNFROZE;
   public static String FREEZE_COMMAND_SYNTAX;
   public static String UNALLOWED_CLIENT_BRAND;
   public static String CLIENT_BRAND_CONSOLE_MESSAGE;
   public static String FLYING_NOT_ENABLED;
   public static String TOO_MANY_PACKETS;
   public static String INVALID_MOVE_PACKET;
   public static String IGNORE_GEYSER_PREFIX;
   public static String SHUFFLE_COMMAND_SYNTAX;
   public static String SHUFFLED_HOTBAR;
   public static String RANDOMLY_ROTATED;
   public static String ROTATE_COMMAND_SYNTAX;
   public static String GHOST_BLOCK_MESSAGE;
   public static String GUI_TITLE;
   public static String GHOST_BLOCK_STAFF_MESSAGE;
   public static String TOP_COMMAND_UNRESOLVED;
   public static String EXPERIMENTAL_SYMBOL;
   public static String RESET_COMMAND_SYNTAX;
   public static String VIOLATIONS_RESET;
   public static String UNKNOWN_COMMAND;
   public static String ALERTS_SEVERITY_COLOR_6;
   public static String ALERTS_SEVERITY_COLOR_7;
   public static String ALERTS_SEVERITY_COLOR_8;
   public static String ALERTS_SEVERITY_COLOR_9;
   public static String ALERTS_SEVERITY_COLOR_10;
   public static String STAFF_FROZE_BROADCAST;
   public static String STAFF_UNFROZE_BROADCAST;
   public static String GHOST_BLOCK_CONSOLE_MESSAGE;
   public static String JDAY_LIST_HEADER_FOOTER;
   public static String JDAY_LIST_FORMAT;
   public static String REMOVED_FROM_JDAY;
   public static String JDAY_REMOVE_COMMAND_SYNTAX;
   public static String ALERTS_WEBHOOK_URL;
   public static String ALERTS_WEBHOOK_AVATAR_URL;
   public static String ALERTS_WEBHOOK_USERNAME;
   public static String ALERTS_WEBHOOK_TITLE;
   public static String ALERTS_WEBHOOK_DESCRIPTION;
   public static String PUNISHMENT_WEBHOOK_URL;
   public static String PUNISHMENT_WEBHOOK_AVATAR_URL;
   public static String PUNISHMENT_WEBHOOK_USERNAME;
   public static String PUNISHMENT_WEBHOOK_TITLE;
   public static String PUNISHMENT_WEBHOOK_DESCRIPTION;
   public static String PUNISH_LOGS_HEADER_FOOTER;
   public static String PUNISH_LOGS_SYNTAX;
   public static String TRANSACTION_KICK_MESSAGE;
   public static String KEEPALIVE_KICK_MESSAGE;
   public static String TRANSACTION_STAFF_ALERT_MESSAGE;
   public static String KEEPALIVE_STAFF_ALERT_MESSAGE;
   public static String TRANSACTION_KICK_CONSOLE_MESSAGE;
   public static String KEEPALIVE_KICK_CONSOLE_MESSAGE;
   public static String MAX_PING_KICK_MESSAGE;
   public static String MAX_PING_KICK_STAFF_ALERT_MESSAGE;
   public static String MAX_PING_KICK_CONSOLE_MESSAGE;
   public static String ALERTS_WEBHOOK_THUMBNAIL;
   public static String PUNISHMENT_WEBHOOK_THUMBNAIL;
   public static String ALERTS_WEBHOOK_CONTENT;
   public static String PUNISHMENTS_WEBHOOK_CONTENT;
   public static String SENT_TEST_ALERT;
   public static String UNLOADED_CHUNK_SETBACK_MESSAGE;
   public static String DESYNC_KICK_MESSAGE;
   public static String DESYNC_STAFF_KICK_MESSAGE;
   public static String DESYNC_CONSOLE_MESSAGE;
   public static String Vulcan_CP;
   public static String Vulcan_gy;
   public static String Vulcan_Q3;
   public static String Vulcan_PN;
   public static String Vulcan_gg;
   public static String Vulcan_yJ;
   public static String Vulcan_yy;
   public static String Vulcan_u;
   public static String Vulcan_k;
   public static String Vulcan_T;
   public static String Vulcan_a;
   public static String Vulcan_gh;
   public static String Vulcan_Ck;
   public static String Vulcan_gr;
   public static long JOIN_CHECK_WAIT_TIME;
   public static long TIMER_D_MAX_BALANCE;
   public static long JDAY_COOLDOWN;
   public static long TRANSACTION_MAX_DELAY;
   public static long KEEPALIVE_MAX_DELAY;
   public static boolean JOIN_MESSAGE_ENABLED;
   public static boolean TOGGLE_ALERTS_ON_JOIN;
   public static boolean CLIENT_BRAND_ALERTS;
   public static boolean VIOLATION_RESET_MESSAGE_ENABLED;
   public static boolean VIOLATION_RESET;
   public static boolean ALERTS_TO_CONSOLE;
   public static boolean LOG_FILE_ENABLED;
   public static boolean PUNISHMENT_FILE_ENABLED;
   public static boolean PER_CHECK_SEVERITY;
   public static boolean CLIENT_BRAND_CONSOLE;
   public static boolean ENTITY_COLLISION_FIX;
   public static boolean CINEMATIC;
   public static boolean DEBUG;
   public static boolean CHECK_FOR_UPDATES;
   public static boolean PAPERSPIGOT;
   public static boolean GHOST_BLOCK_FIX;
   public static boolean GHOST_BLOCK_STAFF_MESSAGE_ENABLED;
   public static boolean ASYNC_ALERTS;
   public static boolean ENABLE_API;
   public static boolean IGNORE_GEYSER_UUIDS;
   public static boolean IGNORE_GEYSER_PREFIXES;
   public static boolean GHOST_BLOCK_SETBACK;
   public static boolean UPDATE_CHECKER;
   public static boolean KICK_ALERT_MESSAGES;
   public static boolean IGNORE_GEYSER_CLIENT_BRAND;
   public static boolean CLIENT_BRAND_RESOLVE;
   public static boolean GHOST_BLOCK_MESSAGE_ENABLED;
   public static boolean PUNISHMENT_STATISTIC_BROADCAST;
   public static boolean RUN_JUDGEMENT_DAY_AT_INTERVAL;
   public static boolean IGNORE_IN_JUDGEMENT_DAY;
   public static boolean GHOSTHAND_A_CANCEL;
   public static boolean IGNORE_VIVECRAFT;
   public static boolean BOAT_FLY_A_KICKOUT;
   public static boolean BOAT_FLY_B_KICKOUT;
   public static boolean ENTITY_FLIGHT_A_KICKOUT;
   public static boolean ENTITY_SPEED_A_KICKOUT;
   public static boolean NO_SADDLE_A_KICKOUT;
   public static boolean LENIENT_SCAFFOLDING;
   public static boolean BAD_PACKETS_V_KICKOUT;
   public static boolean SERVER_LAG_SPIKE;
   public static boolean FLIGHT_A_IGNORE_GHOST_BLOCKS;
   public static boolean FLIGHT_C_IGNORE_GHOST_BLOCKS;
   public static boolean FLIGHT_D_IGNORE_GHOST_BLOCKS;
   public static boolean GHOST_BLOCK_FIX_UPDATE_BLOCKS;
   public static boolean IGNORE_FLOODGATE;
   public static boolean BSTATS;
   public static boolean IGNORED_1_17;
   public static boolean FLIGHT_E_IGNORE_GHOST_BLOCKS;
   public static boolean GHOST_BLOCK_PRINT_TO_CONSOLE;
   public static boolean HOOK_MCMMO;
   public static boolean HOOK_MYTHICMOBS;
   public static boolean ALERTS_WEBHOOK;
   public static boolean ALERTS_WEBHOOK_SERVER_NAME_FIELD;
   public static boolean ALERTS_WEBHOOK_LOCATION_FIELD;
   public static boolean ALERTS_WEBHOOK_CLIENT_BRAND_FIELD;
   public static boolean ALERTS_WEBHOOK_INFORMATION_FIELD;
   public static boolean ALERTS_WEBHOOK_DESCRIPTION_FIELD;
   public static boolean ALERTS_WEBHOOK_CLIENT_VERSION_FIELD;
   public static boolean PUNISHMENT_WEBHOOK;
   public static boolean ALERTS_WEBHOOK_PING_TPS_FIELD;
   public static boolean TRANSACTION_KICK_ENABLED;
   public static boolean KEEPALIVE_KICK_ENABLED;
   public static boolean GHOST_WATER_FIX;
   public static boolean MAX_PING_KICK_ENABLED;
   public static boolean HOOK_GSIT;
   public static boolean PUNISHMENT_WEBHOOK_DESCRIPTION_FIELD;
   public static boolean PUNISHMENT_WEBHOOK_SERVER_NAME_FIELD;
   public static boolean PUNISHMENT_WEBHOOK_CLIENT_BRAND_FIELD;
   public static boolean PUNISHMENT_WEBHOOK_CLIENT_VERSION_FIELD;
   public static boolean PUNISHMENT_WEBHOOK_PING_TPS_FIELD;
   public static boolean PUNISHMENT_WEBHOOK_LOCATION_FIELD;
   public static boolean AIRPLACE_A_CANCEL;
   public static boolean IGNORE_ALERTS_OVER_MAX_VIOLATIONS;
   public static boolean CLIENT_BRAND_WHITELIST_ENABLED;
   public static boolean INCOMPATABILITY_MANAGER;
   public static boolean PLUGIN_MESSAGING;
   public static boolean HOOK_BREWERY;
   public static boolean SETBACK_LOWER_POSITION;
   public static boolean VELOCITY_WORLD_BORDER;
   public static boolean UNLOADED_CHUNK_SETBACK;
   public static boolean DESYNC_KICK_ENABLED;
   public static boolean ENTITY_CRAM_FIX_ENABLED;
   public static boolean Vulcan_y2;
   public static boolean Vulcan_yE;
   public static boolean Vulcan_y4;
   public static boolean Vulcan_gV;
   public static boolean Vulcan_Q4;
   public static boolean Vulcan_K;
   public static boolean Vulcan_CY;
   public static boolean Vulcan_s;
   public static boolean Vulcan_g4;
   public static boolean Vulcan_QX;
   public static boolean Vulcan_MC;
   public static boolean Vulcan_Qw;
   public static List<String> ALERTS_CLICK_COMMANDS;
   public static List<String> ALERTS_HOVER_MESSAGES;
   public static List<String> JDAY_COMMANDS;
   public static List<String> VERBOSE_CLICK_COMMANDS;
   public static List<String> JDAY_BROADCAST;
   public static List<String> JOIN_MESSAGE;
   public static List<String> PUNISHMENT_BROADCAST;
   public static List<String> HELP_COMMAND;
   public static List<String> BAN_COMMANDS;
   public static List<String> VERBOSE_HOVER_MESSAGES;
   public static List<String> BAN_COMMAND_BROADCAST;
   public static List<String> JDAY_STARTED_BROADCAST;
   public static List<String> PROFILE_COMMAND;
   public static List<String> ALERTS_CUSTOM_COMMANDS;
   public static List<String> CONNECTION_COMMAND;
   public static List<String> BLOCKED_CLIENT_BRANDS;
   public static List<String> CLICKALERT_COMMAND_COMMANDS;
   public static List<String> TOP_COMMAND;
   public static List<String> PUNISHMENT_STATISTIC_BROADCAST_MESSAGE;
   public static List<String> LOGGED_OUT_FROZEN_COMMANDS;
   public static List<String> JDAY_END_BROADCAST;
   public static List<String> CLIENT_BRAND_IGNORE_LIST;
   public static List<String> WHITELISTED_CLIENT_BRANDS;
   public static int AUTOCLICKER_A_MAX_CPS;
   public static int FASTPLACE_A_MAX_BLOCKS;
   public static int ALERTS_SEVERITY_2;
   public static int PUNISHMENT_STATISTIC_BROADCAST_INTERVAL;
   public static int ALERTS_SEVERITY_3;
   public static int ALERTS_SEVERITY_4;
   public static int ALERTS_SEVERITY_5;
   public static int PING_SPOOF_C_MAX_PING;
   public static int SCAFFOLD_K_MAX_BLOCKS;
   public static int MAX_VELOCITY_TICKS;
   public static int MAX_LOGS_FILE_SIZE;
   public static int IMPROBABLE_A_MAX_VIOLATIONS;
   public static int IMPROBABLE_B_MAX_VIOLATIONS;
   public static int IMPROBABLE_C_MAX_VIOLATIONS;
   public static int IMPROBABLE_D_MAX_VIOLATIONS;
   public static int PUNISHMENT_DELAY;
   public static int TIMER_C_MAX_PACKETS;
   public static int MAX_ALERT_VIOLATION;
   public static int FLIGHT_COOLDOWN;
   public static int FASTBREAK_A_MIN_DIFFERENCE;
   public static int JUDGEMENT_DAY_INTERVAL;
   public static int MIN_TICKS_EXISTED;
   public static int DESYNC_MAX_TICKS;
   public static int GHOST_BLOCK_MIN_TICKS;
   public static int ALERTS_SEVERITY_6;
   public static int ALERTS_SEVERITY_7;
   public static int ALERTS_SEVERITY_8;
   public static int ALERTS_SEVERITY_9;
   public static int ALERTS_SEVERITY_10;
   public static int IMPROBABLE_E_MAX_VIOLATIONS;
   public static int IMPROBABLE_F_MAX_SCAFFOLD_VIOLATIONS;
   public static int MAX_UNLOADED_CHUNK_TICKS;
   public static int ALERTS_WEBHOOK_COLOR_R;
   public static int ALERTS_WEBHOOK_COLOR_G;
   public static int ALERTS_WEBHOOK_COLOR_B;
   public static int PUNISHMENT_WEBHOOK_COLOR_R;
   public static int PUNISHMENT_WEBHOOK_COLOR_G;
   public static int PUNISHMENT_WEBHOOK_COLOR_B;
   public static int MAX_PING;
   public static int MAX_PING_KICK_TICKS;
   public static int IGNORE_ALERTS_OVER_MAX_VIOLATIONS_AMOUNT;
   public static int FASTPLACE_B_MAX_BLOCKS;
   public static int ENTITY_CRAM_FIX_AMOUNT;
   public static int ENTITY_CRAM_FIX_EXEMPT_TICKS;
   public static int Vulcan_yz;
   public static int Vulcan_Qk;
   public static int Vulcan_yZ;
   public static int Vulcan_Cp;
   public static double BOAT_FLY_A_MAX_SPEED;
   public static double ELYTRA_A_MAX_SPEED;
   public static double REACH_A_MAX_REACH;
   public static double HITBOX_A_MAX_ANGLE;
   public static double HITBOX_B_MAX_ANGLE;
   public static double ENTITY_SPEED_A_MAX_SPEED;
   public static double TIMER_A_MAX_SPEED;
   public static double REACH_B_MAX_REACH;
   public static double INTERACT_A_MAX_DISTANCE;
   public static double INTERACT_B_MAX_DISTANCE;
   public static double TIMER_B_MIN_SPEED;
   public static double SPEED_B_MIN_DIFFERENCE;
   public static double SPEED_C_MIN_DIFFERENCE;
   public static double SPEED_D_MIN_DIFFERENCE;
   public static double ELYTRA_L_MIN_DIFFERENCE;
   public static double ELYTRA_M_MIN_DIFFERENCE;
   public static double GHOST_BLOCK_MAX_BUFFER;
   public static double GHOST_BLOCK_BUFFER_DECAY;
   public static double AUTOCLICKER_T_MIN_KURTOSIS;
   public static double GHOST_BLOCK_MIN_TPS;
   public static double Vulcan_Qh;
   private static final String fileName = "config";
   private static CommentedConfiguration config;
   private static File file;
   private static int[] Vulcan_Ci = null;
   private static final long a = 73879633750984L;

   public static void save(long var0) {
      long var5 = var0;
      var5 = a ^ var5;
      long xorValue = var5 ^ 112923786775397L;

      try {
         config.save(file);
      } catch (Exception exception) {
         File dataFolder = Vulcan.INSTANCE.getPlugin().getDataFolder();
         String var10003 = "";

         File file2 = new File(dataFolder, (var10003 + "config.broken." + new Date().getTime()));
         Vulcan.INSTANCE.getPlugin().getLogger().log(Level.SEVERE, "Could not save: config.yml");
         Vulcan.INSTANCE.getPlugin().getLogger().log(Level.SEVERE, "Regenerating file and renaming the current file to: " + file2.getName());
         Vulcan.INSTANCE.getPlugin().getLogger().log(Level.SEVERE, "You can try fixing the file with a yaml parser online!");
         file.renameTo(file2);

         initialize((Long)xorValue);
      }
   }

   public static void reload(long var0) {
      long var5 = var0;
      var5 = a ^ var5;
      long xorValue2 = var5 ^ 88746924180991L;

      try {
         config.load(file);
      } catch (Exception exception2) {
         File dataFolder = Vulcan.INSTANCE.getPlugin().getDataFolder();
         String var10003 = "";

         File file3 = new File(dataFolder, (var10003 + "config.broken." + new Date().getTime()));
         Vulcan.INSTANCE.getPlugin().getLogger().log(Level.SEVERE, "Could not save: config.yml");
         Vulcan.INSTANCE.getPlugin().getLogger().log(Level.SEVERE, "Regenerating file and renaming the current file to: " + file3.getName());
         Vulcan.INSTANCE.getPlugin().getLogger().log(Level.SEVERE, "You can try fixing the file with a yaml parser online!");
         file.renameTo(file3);

         initialize((Long)xorValue2);
      }
   }

   public static void initialize(long var0) {
      long var5 = var0;
      var5 = a ^ var5;
      long xorValue3 = var5 ^ 126205100217126L;
      long xorValue4 = var5 ^ 3179143472527L;
      long xorValue5 = var5 ^ 192200713045L;
      if (!Vulcan.INSTANCE.getPlugin().getDataFolder().exists()) {
         Vulcan.INSTANCE.getPlugin().getDataFolder().mkdir();
      }

      file = new File(Vulcan.INSTANCE.getPlugin().getDataFolder(), "config.yml");
      if (!file.exists()) {
         file.getParentFile().mkdirs();

         copy(Vulcan.INSTANCE.getPlugin().getResource("config.yml"), file, (Long)xorValue3);
      }

      config = CommentedConfiguration.method_d88fc8f46306(file, (Long)xorValue4);

      try {
         CommentedConfiguration commentedConfiguration = config;
         File file4 = file;
         VulcanPlugin plugin = Vulcan.INSTANCE.getPlugin();

         commentedConfiguration.syncWithConfig(file4, (Long)xorValue5, plugin.getResource("config.yml"), new String[]{"NONE"});
      } catch (Exception exception3) {
      }
   }

   private static void copy(InputStream inputStream, File file5, long var2) {
      long var7 = var2;
      var7 = a ^ var7;

      try {
         FileOutputStream fileOutputStream = new FileOutputStream(file5);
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

   public static void updateConfig(long var0) {
      long var5 = var0;
      var5 = a ^ var5;
      long unusedKey = var5 ^ 97187696506157L;

      try {
         PREFIX = getString("prefix");

         ALERTS_FORMAT = getString("alerts.format");

         NO_PERMISSION = getString("messages.no-permission");

         UNLOADED_CHUNK_SETBACK = getBoolean("unloaded-chunks.setback-enabled");

         UNLOADED_CHUNK_SETBACK_MESSAGE = getString("unloaded-chunks.message");

         MAX_UNLOADED_CHUNK_TICKS = getInt("unloaded-chunks.max-ticks");

         DESYNC_KICK_ENABLED = getBoolean("connection.desync.kick-enabled");

         DESYNC_MAX_TICKS = getInt("connection.desync.max-ticks");

         DESYNC_KICK_MESSAGE = getString("connection.desync.kick-message");

         DESYNC_STAFF_KICK_MESSAGE = getString("connection.desync.staff-alert-message");

         DESYNC_CONSOLE_MESSAGE = getString("connection.desync.console-message");

         ALERTS_ENABLED = getString("alerts.toggled-on-message");

         ALERTS_DISABLED = getString("alerts.toggled-off-message");

         ALERTS_HOVER_MESSAGES = getStringList("alerts.hover-message");

         ALERTS_CLICK_COMMANDS = getStringList("alerts.click-commands");

         CANT_EXECUTE_FROM_CONSOLE = getString("messages.cant-execute-from-console");

         JDAY_COMMANDS = getStringList("judgement-days.commands");

         JDAY_BROADCAST = getStringList("judgement-days.broadcast");

         JDAY_END_BROADCAST = getStringList("judgement-days.ended-broadcast");

         JOIN_MESSAGE_ENABLED = getBoolean("join-message.enabled");

         JOIN_MESSAGE = getStringList("join-message.message");

         TOGGLE_ALERTS_ON_JOIN = getBoolean("settings.toggle-alerts-on-join");

         PUNISHMENT_MESSAGE = getString("punishments.message");

         PUNISHMENT_BROADCAST = getStringList("punishments.broadcast");

         HELP_COMMAND = getStringList("commands.help");

         Vulcan_y4 = getBoolean("discord-webhook.cooldown");

         Vulcan_yz = getInt("discord-webhook.cooldown-reset-ticks");

         Vulcan_Qk = getInt("discord-webhook.cooldown-max-webhooks");

         JDAY_LIST_HEADER_FOOTER = getString("commands.jday.list-header-footer");

         PUNISH_LOGS_HEADER_FOOTER = getString("commands.punishlogs.header-footer");

         JDAY_LIST_FORMAT = getString("commands.jday.list-format");

         GHOST_WATER_FIX = getBoolean("ghost-blocks-fix.ghost-water-fix");

         SETBACK_LOWER_POSITION = getBoolean("settings.dont-setback-lower-positions");

         TRANSACTION_KICK_MESSAGE = getString("connection.transaction.kick-message");

         KEEPALIVE_KICK_MESSAGE = getString("connection.keepalive.kick-message");

         MAX_PING_KICK_MESSAGE = getString("connection.max-ping.kick-message");

         TRANSACTION_KICK_ENABLED = getBoolean("connection.transaction.kick-enabled");

         KEEPALIVE_KICK_ENABLED = getBoolean("connection.keepalive.kick-enabled");

         MAX_PING_KICK_ENABLED = getBoolean("connection.max-ping.kick-enabled");

         MAX_PING = getInt("connection.max-ping.max-ping");

         VELOCITY_WORLD_BORDER = getBoolean("settings.velocity-world-border");

         INCOMPATABILITY_MANAGER = getBoolean("settings.incompatability-manager");

         PLUGIN_MESSAGING = getBoolean("settings.plugin-messaging");

         MAX_PING_KICK_TICKS = getInt("connection.max-ping.max-ticks");

         TRANSACTION_STAFF_ALERT_MESSAGE = getString("connection.transaction.staff-alert-message");

         KEEPALIVE_STAFF_ALERT_MESSAGE = getString("connection.keepalive.staff-alert-message");

         MAX_PING_KICK_STAFF_ALERT_MESSAGE = getString("connection.max-ping.staff-alert-message");

         TRANSACTION_KICK_CONSOLE_MESSAGE = getString("connection.transaction.console-message");

         MAX_PING_KICK_CONSOLE_MESSAGE = getString("connection.max-ping.console-message");

         KEEPALIVE_KICK_CONSOLE_MESSAGE = getString("connection.keepalive.console-message");

         TRANSACTION_MAX_DELAY = getLong("connection.transaction.max-delay");

         KEEPALIVE_MAX_DELAY = getLong("connection.keepalive.max-delay");

         PUNISHMENT_WEBHOOK = getBoolean("discord-webhook.punishments.enabled");

         PUNISHMENT_WEBHOOK_URL = getString("discord-webhook.punishments.url");

         PUNISHMENT_WEBHOOK_AVATAR_URL = getString("discord-webhook.punishments.avatar");

         PUNISHMENT_WEBHOOK_THUMBNAIL = getString("discord-webhook.punishments.thumbnail");

         PUNISHMENT_WEBHOOK_COLOR_R = getInt("discord-webhook.punishments.color-r");

         PUNISHMENT_WEBHOOK_COLOR_G = getInt("discord-webhook.punishments.color-g");

         PUNISHMENT_WEBHOOK_COLOR_B = getInt("discord-webhook.punishments.color-b");

         PUNISHMENT_WEBHOOK_USERNAME = getString("discord-webhook.punishments.username");

         PUNISHMENT_WEBHOOK_TITLE = getString("discord-webhook.punishments.title");

         IGNORE_ALERTS_OVER_MAX_VIOLATIONS = getBoolean("settings.ignore-alerts-over-max-violations");

         IGNORE_ALERTS_OVER_MAX_VIOLATIONS_AMOUNT = getInt("settings.ignore-alerts-over-max-violations-amount");

         PUNISHMENT_WEBHOOK_DESCRIPTION = getString("discord-webhook.punishments.description");

         PUNISH_LOGS_SYNTAX = getString("messages.punishlogs-syntax");

         ALERTS_WEBHOOK = getBoolean("discord-webhook.alerts.enabled");

         ALERTS_WEBHOOK_URL = getString("discord-webhook.alerts.url");

         ALERTS_WEBHOOK_AVATAR_URL = getString("discord-webhook.alerts.avatar");

         ALERTS_WEBHOOK_THUMBNAIL = getString("discord-webhook.alerts.thumbnail");

         ALERTS_WEBHOOK_COLOR_R = getInt("discord-webhook.alerts.color-r");

         ALERTS_WEBHOOK_COLOR_G = getInt("discord-webhook.alerts.color-g");

         ALERTS_WEBHOOK_COLOR_B = getInt("discord-webhook.alerts.color-b");

         ALERTS_WEBHOOK_USERNAME = getString("discord-webhook.alerts.username");

         ALERTS_WEBHOOK_TITLE = getString("discord-webhook.alerts.title");

         ALERTS_WEBHOOK_DESCRIPTION = getString("discord-webhook.alerts.description");

         ALERTS_WEBHOOK_SERVER_NAME_FIELD = getBoolean("discord-webhook.alerts.server-name-field");

         ALERTS_WEBHOOK_CONTENT = getString("discord-webhook.alerts.content");

         PUNISHMENTS_WEBHOOK_CONTENT = getString("discord-webhook.punishments.content");

         PUNISHMENT_WEBHOOK_SERVER_NAME_FIELD = getBoolean("discord-webhook.punishments.server-name-field");

         ALERTS_WEBHOOK_LOCATION_FIELD = getBoolean("discord-webhook.alerts.location-field");

         PUNISHMENT_WEBHOOK_LOCATION_FIELD = getBoolean("discord-webhook.punishments.location-field");

         ALERTS_WEBHOOK_CLIENT_BRAND_FIELD = getBoolean("discord-webhook.alerts.client-brand-field");

         PUNISHMENT_WEBHOOK_CLIENT_BRAND_FIELD = getBoolean("discord-webhook.punishments.client-brand-field");

         ALERTS_WEBHOOK_INFORMATION_FIELD = getBoolean("discord-webhook.alerts.information-field");

         ALERTS_WEBHOOK_DESCRIPTION_FIELD = getBoolean("discord-webhook.alerts.description-field");

         PUNISHMENT_WEBHOOK_DESCRIPTION_FIELD = getBoolean("discord-webhook.punishments.description-field");

         ALERTS_WEBHOOK_CLIENT_VERSION_FIELD = getBoolean("discord-webhook.alerts.client-version-field");

         PUNISHMENT_WEBHOOK_CLIENT_VERSION_FIELD = getBoolean("discord-webhook.punishments.client-version-field");

         ALERTS_WEBHOOK_PING_TPS_FIELD = getBoolean("discord-webhook.alerts.ping-tps-field");

         PUNISHMENT_WEBHOOK_PING_TPS_FIELD = getBoolean("discord-webhook.punishments.ping-tps-field");

         JDAY_REMOVE_COMMAND_SYNTAX = getString("messages.jday-remove-syntax");

         BAN_COMMAND_SYNTAX = getString("messages.ban-command-syntax");

         BAN_COMMANDS = getStringList("commands.ban.commands");

         BAN_COMMAND_BROADCAST = getStringList("commands.ban.broadcast");

         RELOAD_SUCCESS = getString("messages.reload-success");

         KB_COMMAND_SYNTAX = getString("messages.kb-command-syntax");

         INVALID_TARGET = getString("messages.invalid-target");

         KB_TEST_SUCCESS = getString("messages.kb-test-success");

         JDAY_COMMAND_SYNTAX = getString("messages.jday-command-syntax");

         JDAY_NO_PENDING_BANS = getString("messages.jday-no-pending-bans");

         JDAY_STARTED_BROADCAST = getStringList("judgement-days.started-broadcast");

         JDAY_ADDED_TO_LIST = getString("messages.jday-added-to-list");

         RESET_COMMAND = getString("messages.reset-command");

         SERVER_LAG_SPIKE = getBoolean("settings.server-lag-spike");

         PROFILE_COMMAND_SYNTAX = getString("messages.profile-command-syntax");

         PROFILE_COMMAND = getStringList("commands.profile");

         CLIENT_BRAND_ALERTS = getBoolean("client-brand-alerts.enabled");

         CLIENT_BRAND_ALERT_MESSAGE = getString("client-brand-alerts.message");

         CLIENT_BRAND_RESOLVE = getBoolean("client-brand-alerts.resolve");

         REMOVED_FROM_JDAY = getString("messages.removed-from-jday");

         VERBOSE_ENABLED = getString("verbose.toggled-on-message");

         VERBOSE_DISABLED = getString("verbose.toggled-off-message");

         VERBOSE_HOVER_MESSAGES = getStringList("verbose.hover-message");

         VERBOSE_CLICK_COMMANDS = getStringList("verbose.click-commands");

         VERBOSE_FORMAT = getString("verbose.format");

         VIOLATION_RESET = getBoolean("violation-reset.enabled");

         VIOLATION_RESET_MESSAGE_ENABLED = getBoolean("violation-reset.message-enabled");

         VIOLATION_RESET_MESSAGE = getString("violation-reset.message");

         ALERTS_TO_CONSOLE = getBoolean("alerts.print-to-console");

         ALERTS_CONSOLE_FORMAT = getString("alerts.console-format");

         LOG_FILE_ENABLED = getBoolean("log-file.enabled");

         LOG_FILE_ALERT_MESSAGE = getString("log-file.alert-message");

         LOG_FILE_PUNISHMENT_MESSAGE = getString("log-file.punishment-message");

         PUNISHMENT_FILE_ENABLED = getBoolean("punishment-file.enabled");

         AUTOCLICKER_A_MAX_CPS = getInt("checks.combat.autoclicker.a.max-cps");

         AUTOCLICKER_T_MIN_KURTOSIS = getInt("checks.combat.autoclicker.t.min-kurtosis");

         CLICKALERT_COMMAND_COMMANDS = getStringList("alerts.click-alert-command-commands");

         FASTPLACE_A_MAX_BLOCKS = getInt("checks.player.fastplace.a.max-blocks");

         FASTPLACE_B_MAX_BLOCKS = getInt("checks.player.fastplace.b.max-blocks");

         AIRPLACE_A_CANCEL = getBoolean("checks.player.airplace.a.cancel");

         IGNORE_VIVECRAFT = getBoolean("settings.ignore-vivecraft");

         BOAT_FLY_A_KICKOUT = getBoolean("checks.movement.boatfly.a.kick-out");

         BOAT_FLY_B_KICKOUT = getBoolean("checks.movement.boatfly.b.kick-out");

         ENTITY_SPEED_A_KICKOUT = getBoolean("checks.movement.entityspeed.a.kick-out");

         ENTITY_FLIGHT_A_KICKOUT = getBoolean("checks.movement.entityflight.a.kick-out");

         SPEED_B_MIN_DIFFERENCE = getDouble("checks.movement.speed.b.min-difference");

         SPEED_C_MIN_DIFFERENCE = getDouble("checks.movement.speed.c.min-difference");

         SPEED_D_MIN_DIFFERENCE = getDouble("checks.movement.speed.d.min-difference");

         FLIGHT_A_IGNORE_GHOST_BLOCKS = getBoolean("checks.movement.flight.a.ignore-ghost-blocks");

         FLIGHT_C_IGNORE_GHOST_BLOCKS = getBoolean("checks.movement.flight.c.ignore-ghost-blocks");

         FLIGHT_D_IGNORE_GHOST_BLOCKS = getBoolean("checks.movement.flight.d.ignore-ghost-blocks");

         FLIGHT_E_IGNORE_GHOST_BLOCKS = getBoolean("checks.movement.flight.e.ignore-ghost-blocks");

         ELYTRA_L_MIN_DIFFERENCE = getDouble("checks.movement.elytra.l.min-difference");

         ELYTRA_M_MIN_DIFFERENCE = getDouble("checks.movement.elytra.m.min-difference");

         NO_SADDLE_A_KICKOUT = getBoolean("checks.movement.nosaddle.a.kick-out");

         NO_SADDLE_A_KICKOUT = getBoolean("checks.player.badpackets.v.kick-out");

         BOAT_FLY_A_MAX_SPEED = getDouble("checks.movement.boatfly.a.max-speed");

         ELYTRA_A_MAX_SPEED = getDouble("checks.movement.elytra.a.max-speed");

         REACH_A_MAX_REACH = getDouble("checks.combat.reach.a.max-reach");

         REACH_B_MAX_REACH = getDouble("checks.combat.reach.b.max-reach");

         IGNORE_GEYSER_PREFIXES = getBoolean("settings.ignore-geyser-prefixes");

         IGNORE_GEYSER_PREFIX = getString("settings.ignore-geyser-prefix");

         SCAFFOLD_K_MAX_BLOCKS = getInt("checks.player.scaffold.k.max-blocks");

         HITBOX_A_MAX_ANGLE = getDouble("checks.combat.hitbox.a.max-angle");

         HITBOX_B_MAX_ANGLE = getDouble("checks.combat.hitbox.b.max-angle");

         TIMER_B_MIN_SPEED = getDouble("checks.player.timer.b.min-speed");

         INTERACT_A_MAX_DISTANCE = getDouble("checks.player.interact.a.max-distance");

         INTERACT_B_MAX_DISTANCE = getDouble("checks.player.interact.b.max-distance");

         ENTITY_SPEED_A_MAX_SPEED = getDouble("checks.movement.entityspeed.a.max-speed");

         IMPROBABLE_A_MAX_VIOLATIONS = getInt("checks.player.improbable.a.max-combat-violations");

         IMPROBABLE_B_MAX_VIOLATIONS = getInt("checks.player.improbable.b.max-movement-violations");

         IMPROBABLE_C_MAX_VIOLATIONS = getInt("checks.player.improbable.c.max-player-violations");

         IMPROBABLE_D_MAX_VIOLATIONS = getInt("checks.player.improbable.d.max-autoclicker-violations");

         IMPROBABLE_E_MAX_VIOLATIONS = getInt("checks.player.improbable.e.max-total-violations");

         IMPROBABLE_F_MAX_SCAFFOLD_VIOLATIONS = getInt("checks.player.improbable.f.max-scaffold-violations");

         GHOSTHAND_A_CANCEL = getBoolean("checks.player.ghosthand.a.cancel");

         FASTBREAK_A_MIN_DIFFERENCE = getInt("checks.player.fastbreak.a.min-difference");

         ALERTS_CUSTOM_COMMANDS = getStringList("alerts.custom-commands");

         TIMER_A_MAX_SPEED = getDouble("checks.player.timer.a.max-speed");

         TIMER_C_MAX_PACKETS = getInt("checks.player.timer.c.max-packets");

         TIMER_D_MAX_BALANCE = getLong("checks.player.timer.d.max-balance");

         IGNORE_GEYSER_UUIDS = getBoolean("settings.ignore-geyser-uuids");

         IGNORED_1_17 = getBoolean("settings.ignore-1-17");

         ALERTS_SEVERITY_2 = getInt("alerts.severity.violations.2");

         ALERTS_SEVERITY_3 = getInt("alerts.severity.violations.3");

         ALERTS_SEVERITY_4 = getInt("alerts.severity.violations.4");

         ALERTS_SEVERITY_5 = getInt("alerts.severity.violations.5");

         ALERTS_SEVERITY_6 = getInt("alerts.severity.violations.6");

         ALERTS_SEVERITY_7 = getInt("alerts.severity.violations.7");

         ALERTS_SEVERITY_8 = getInt("alerts.severity.violations.8");

         ALERTS_SEVERITY_9 = getInt("alerts.severity.violations.9");

         ALERTS_SEVERITY_10 = getInt("alerts.severity.violations.10");

         ALERTS_SEVERITY_COLOR_1 = getString("alerts.severity.colors.1");

         ALERTS_SEVERITY_COLOR_2 = getString("alerts.severity.colors.2");

         ALERTS_SEVERITY_COLOR_3 = getString("alerts.severity.colors.3");

         ALERTS_SEVERITY_COLOR_4 = getString("alerts.severity.colors.4");

         ALERTS_SEVERITY_COLOR_5 = getString("alerts.severity.colors.5");

         ALERTS_SEVERITY_COLOR_6 = getString("alerts.severity.colors.6");

         ALERTS_SEVERITY_COLOR_7 = getString("alerts.severity.colors.7");

         ALERTS_SEVERITY_COLOR_8 = getString("alerts.severity.colors.8");

         ALERTS_SEVERITY_COLOR_9 = getString("alerts.severity.colors.9");

         ALERTS_SEVERITY_COLOR_10 = getString("alerts.severity.colors.10");

         PER_CHECK_SEVERITY = getBoolean("settings.per-check-severities");

         PING_SPOOF_C_MAX_PING = getInt("checks.player.pingspoof.c.max-ping");

         ENTITY_COLLISION_FIX = getBoolean("settings.entity-collision-fix");

         CINEMATIC = getBoolean("settings.cinematic");

         CPS_COMMAND = getString("commands.cps");

         DEBUG = getBoolean("settings.debug");

         SENT_TEST_ALERT = getString("messages.sent-test-alert");

         NO_NEXT_PAGE = getString("messages.no-next-page");

         NO_PREVIOUS_PAGE = getString("messages.no-previous-page");

         ENABLED_ALL_CHECKS = getString("messages.enabled-all-checks");

         DISABLED_ALL_CHECKS = getString("messages.disabled-all-checks");

         ENABLED_ALL_PUNISHMENTS = getString("messages.enabled-all-punishments");

         DISABLED_ALL_PUNISHMENTS = getString("messages.disabled-all-punishments");

         ENABLED_CHECK = getString("messages.enabled-check");

         DISABLED_CHECK = getString("messages.disabled-check");

         ENABLED_PUNISHMENT = getString("messages.enabled-punishment");

         DISABLED_PUNISHMENT = getString("messages.disabled-punishment");

         ENABLED_HOTBAR_SHUFFLE = getString("messages.enabled-hotbar-shuffle");

         DISABLED_HOTBAR_SHUFFLE = getString("messages.disabled-hotbar-shuffle");

         ENABLED_RANDOM_ROTATION = getString("messages.enabled-random-rotation");

         DISABLED_RANDOM_ROTATION = getString("messages.disabled-random-rotation");

         ENABLED_BROADCAST_PUNISHMENT = getString("messages.enabled-broadcast-punishment");

         DISABLED_BROADCAST_PUNISHMENT = getString("messages.disabled-broadcast-punishment");

         MUST_BE_AN_INTEGER = getString("messages.must-be-an-integer");

         MUST_BE_POSITIVE = getString("messages.must-be-positive");

         SET_MAX_BUFFER = getString("messages.set-max-buffer");

         SET_HOTBAR_SHUFFLE_MINIMUM_VIOLATIONS = getString("messages.set-hotbar-shuffle-minimum-violations");

         SET_HOTBAR_SHUFFLE_INTERVAL = getString("messages.set-hotbar-interval");

         SET_RANDOM_ROTATION_MINIMUM_VIOLATIONS = getString("messages.set-random-rotation-minimum-violations");

         SET_RANDOM_ROTATION_INTERVAL = getString("messages.set-random-rotation-interval");

         SET_ALERT_INTERVAL = getString("messages.set-alert-interval");

         MUST_BE_NUMBER = getString("messages.must-be-number");

         SET_BUFFER_MULTIPLE = getString("messages.set-buffer-multiple");

         SET_BUFFER_DECAY = getString("messages.set-buffer-decay");

         SET_MAX_VIOLATIONS = getString("messages.set-max-violations");

         SET_MINIMUM_VIOLATIONS_TO_ALERT = getString("messages.set-minimum-violations-to-alert");

         SET_MAXIMUM_PING = getString("messages.set-maximum-ping");

         SET_MINIMUM_TPS = getString("messages.set-minimum-tps");

         REMOVED_PUNISHMENT_COMMAND = getString("messages.removed-punishment-command");

         INVALID_INDEX_NUMBER = getString("messages.invalid-index-number");

         STOPPED_EDITING_PUNISHMENT_COMMANDS = getString("messages.stopped-editing-punishment-commands");

         ADDED_PUNISHMENT_COMMAND = getString("messages.added-punishment-command");

         ENTER_PUNISHMENT_COMMAND = getString("messages.enter-punishment-command");

         REMOVE_PUNISHMENT_COMMAND = getString("messages.remove-punishment-command");

         DISABLE_CHECK_COMMAND_SYNTAX = getString("messages.disable-check-command-syntax");

         INVALID_CHECK = getString("messages.invalid-check");

         CHECK_REMOVED = getString("messages.check-removed");

         VIOLATIONS_COMMAND_SYNTAX = getString("messages.violations-command-syntax");

         NO_LOGS = getString("messages.no-logs");

         CPS_COMMAND_SYNTAX = getString("messages.cps-command-syntax");

         CONNECTION_COMMAND_SYNTAX = getString("messages.connection-command-syntax");

         CONNECTION_COMMAND = getStringList("commands.connection");

         LOGS_COMMAND_SYNTAX = getString("messages.logs-command-syntax");

         NO_LOGS_FILE = getString("messages.no-logs-file");

         LOGS_COMMAND_NO_LOGS = getString("messages.logs-command-no-logs");

         NO_PAGE = getString("messages.no-page");

         LOGS_COMMAND_COLOR = getString("commands.logs.color");

         LOGS_COMMAND_HEADER_FOOTER = getString("commands.logs.header-footer");

         CHECK_FOR_UPDATES = getBoolean("settings.check-for-updates");

         UPDATE_AVAILABLE = getString("messages.update-available");

         IGNORE_FLOODGATE = getBoolean("settings.ignore-floodgate");

         LATEST_VERSION = getString("messages.latest-version");

         PAPERSPIGOT = getBoolean("settings.paperspigot");

         BSTATS = getBoolean("settings.bstats");

         CLIENT_BRAND_IGNORE_LIST = getStringList("client-brand-alerts.ignore-alerts-list");

         MAX_VELOCITY_TICKS = getInt("settings.max-velocity-ticks");

         MAX_LOGS_FILE_SIZE = getInt("settings.max-logs-file-size");

         SERVER_NAME = getString("settings.server-name");

         FROZEN = getString("messages.frozen");

         LOGGED_OUT_WHILE_FROZEN = getString("messages.logged-out-while-frozen");

         FROZE = getString("messages.froze");

         UNFROZE = getString("messages.unfroze");

         FREEZE_COMMAND_SYNTAX = getString("messages.freeze-command-syntax");

         BLOCKED_CLIENT_BRANDS = getStringList("client-brand-alerts.blocked-client-brands");

         UNALLOWED_CLIENT_BRAND = getString("client-brand-alerts.unallowed-client-brand-kick-message");

         ASYNC_ALERTS = getBoolean("settings.async-alerts");

         ENABLE_API = getBoolean("settings.enable-api");

         UPDATE_CHECKER = getBoolean("settings.update-checker");

         KICK_ALERT_MESSAGES = getBoolean("kick-alert-messages.enabled");

         FLYING_NOT_ENABLED = getString("kick-alert-messages.messages.flying-not-enabled");

         TOO_MANY_PACKETS = getString("kick-alert-messages.messages.too-many-packets");

         INVALID_MOVE_PACKET = getString("kick-alert-messages.messages.invalid-move-packet");

         PUNISHMENT_DELAY = getInt("settings.punishment-delay");

         IGNORE_GEYSER_CLIENT_BRAND = getBoolean("settings.ignore-flags-geyser-client-brand");

         JOIN_CHECK_WAIT_TIME = getLong("settings.join-check-wait-time");

         MIN_TICKS_EXISTED = getInt("settings.min-ticks-existed");

         MAX_ALERT_VIOLATION = getInt("settings.max-alert-violation");

         SHUFFLE_COMMAND_SYNTAX = getString("messages.shuffle-command-syntax");

         SHUFFLED_HOTBAR = getString("messages.shuffled-hotbar");

         ROTATE_COMMAND_SYNTAX = getString("messages.rotate-command-syntax");

         RANDOMLY_ROTATED = getString("messages.randomly-rotated");

         TOP_COMMAND = getStringList("commands.top");

         GHOST_BLOCK_FIX = getBoolean("ghost-blocks-fix.enabled");

         GHOST_BLOCK_MIN_TPS = getDouble("ghost-blocks-fix.minimum-tps");

         GHOST_BLOCK_MAX_BUFFER = getDouble("ghost-blocks-fix.buffer.max");

         GHOST_BLOCK_BUFFER_DECAY = getDouble("ghost-blocks-fix.buffer.decay");

         GHOST_BLOCK_MESSAGE = getString("ghost-blocks-fix.message");

         GHOST_BLOCK_MIN_TICKS = getInt("ghost-blocks-fix.ticks");

         GHOST_BLOCK_FIX_UPDATE_BLOCKS = getBoolean("ghost-blocks-fix.update-blocks");

         GUI_TITLE = getString("gui.title");

         FLIGHT_COOLDOWN = getInt("settings.flight-cooldown");

         GHOST_BLOCK_MESSAGE_ENABLED = getBoolean("ghost-blocks-fix.message-enabled");

         GHOST_BLOCK_STAFF_MESSAGE_ENABLED = getBoolean("ghost-blocks-fix.staff-message-enabled");

         GHOST_BLOCK_STAFF_MESSAGE = getString("ghost-blocks-fix.staff-message");

         GHOST_BLOCK_SETBACK = getBoolean("ghost-blocks-fix.setback");

         GHOST_BLOCK_PRINT_TO_CONSOLE = getBoolean("ghost-blocks-fix.print-to-console");

         Vulcan_gV = getBoolean("ghost-blocks-fix.ignore-legacy-via");

         CLIENT_BRAND_CONSOLE = getBoolean("client-brand-alerts.console");

         CLIENT_BRAND_CONSOLE_MESSAGE = getString("client-brand-alerts.console-message");

         TOP_COMMAND_UNRESOLVED = getString("settings.top-command-unresolved");

         JDAY_COOLDOWN = getLong("judgement-days.cooldown");

         PUNISHMENT_STATISTIC_BROADCAST = getBoolean("punishment-statistics-broadcast.enabled");

         PUNISHMENT_STATISTIC_BROADCAST_MESSAGE = getStringList("punishment-statistics-broadcast.broadcast");

         PUNISHMENT_STATISTIC_BROADCAST_INTERVAL = getInt("punishment-statistics-broadcast.interval");

         RUN_JUDGEMENT_DAY_AT_INTERVAL = getBoolean("judgement-days.run-at-interval");

         JUDGEMENT_DAY_INTERVAL = getInt("judgement-days.interval");

         LOGGED_OUT_FROZEN_COMMANDS = getStringList("freeze.logged-out-while-frozen-commands");

         EXPERIMENTAL_SYMBOL = getString("alerts.experimental-symbol");

         IGNORE_IN_JUDGEMENT_DAY = getBoolean("settings.ignore-if-in-judgement-day");

         RESET_COMMAND_SYNTAX = getString("messages.reset-command-syntax");

         VIOLATIONS_RESET = getString("messages.violations-reset");

         UNKNOWN_COMMAND = getString("messages.unknown-command");

         STAFF_FROZE_BROADCAST = getString("messages.froze-staff-broadcast");

         STAFF_UNFROZE_BROADCAST = getString("messages.unfroze-staff-broadcast");

         LENIENT_SCAFFOLDING = getBoolean("settings.lenient-scaffolding");

         GHOST_BLOCK_CONSOLE_MESSAGE = getString("ghost-blocks-fix.console-message");

         ENTITY_COLLISION_FIX = getBoolean("settings.entity-collision");

         HOOK_MCMMO = getBoolean("settings.hook-mcmmo");

         HOOK_MYTHICMOBS = getBoolean("settings.hook-mythicmobs");

         HOOK_GSIT = getBoolean("settings.hook-gsit");

         HOOK_BREWERY = getBoolean("settings.hook-brewery");

         WHITELISTED_CLIENT_BRANDS = getStringList("client-brand-alerts.whitelisted-client-brands");

         CLIENT_BRAND_WHITELIST_ENABLED = getBoolean("client-brand-alerts.whitelist-enabled");

         ENTITY_CRAM_FIX_ENABLED = getBoolean("settings.entity-cram-fix-enabled");

         ENTITY_CRAM_FIX_AMOUNT = getInt("settings.entity-cram-entities-amount");

         ENTITY_CRAM_FIX_EXEMPT_TICKS = getInt("settings.entity-cram-exempt-ticks");

         Vulcan_y2 = getBoolean("settings.lenient-elytra-handling");

         Vulcan_Qh = getDouble("checks.movement.entityspeed.a.min-difference");

         Vulcan_yE = getBoolean("settings.handle-attributes");

         Vulcan_gy = getString("commands.description");

         Vulcan_CP = getString("messages.description-command-syntax");

         Vulcan_Q3 = getString("connection.invalid.kick-message");

         Vulcan_PN = getString("connection.invalid.staff-alert-message");

         Vulcan_gg = getString("connection.invalid.console-alert-message");

         Vulcan_yJ = getString("connection.out-of-order.kick-message");

         Vulcan_yy = getString("connection.out-of-order.staff-alert-message");

         Vulcan_u = getString("connection.out-of-order.console-alert-message");

         Vulcan_yZ = getInt("connection.no-response.delay-in-seconds");

         Vulcan_k = getString("connection.no-response.kick-message");

         Vulcan_T = getString("connection.no-response.staff-alert-message");

         Vulcan_a = getString("connection.no-response.console-alert-message");

         Vulcan_Qw = getBoolean("connection.no-response.code-of-conduct-fix");

         Vulcan_Q4 = getBoolean("connection.out-of-order.enabled");

         Vulcan_K = getBoolean("connection.invalid.enabled");

         Vulcan_CY = getBoolean("connection.debug-messages");

         Vulcan_Cp = getInt("connection.max-size.amount");

         Vulcan_gh = getString("connection.max-size.staff-alert-message");

         Vulcan_Ck = getString("connection.max-size.console-alert-message");

         Vulcan_gr = getString("connection.max-size.kick-message");

         Vulcan_s = getBoolean("connection.other-anticheat-support");

         Vulcan_g4 = getBoolean("connection.ignore-ids-over-0");

         Vulcan_QX = getBoolean("settings.dont-register-geyser");

         Vulcan_MC = getBoolean("settings.testing-stuff");

         CacheUtil.updateCheckValues((Long)unusedKey);
      } catch (Exception exception5) {
         Bukkit.getLogger().severe("Error while loading Vulcan's configuration file!");
         exception5.printStackTrace();
      }
   }

   public static boolean getBoolean(String var0) {
      return config.getBoolean(var0);
   }

   public static String getString(String var0) {
      return config.getString(var0);
   }

   public static int getInt(String var0) {
      return config.getInt(var0);
   }

   public static double getDouble(String var0) {
      return config.getDouble(var0);
   }

   public static long getLong(String var0) {
      return config.getLong(var0);
   }

   public static List<String> getStringList(String path) {
      return config.getStringList(path);
   }

   public static boolean isString(String var0) {
      return config.isString(var0);
   }

   public static Color getColor(String var0) {
      return config.getColor(var0);
   }

   public static boolean isColor(String var0) {
      return config.isColor(var0);
   }

   public static void setValue(String var0, long var1, Object var3) {
      Vulcan.INSTANCE.getPlugin().getConfig().set(var0, var3);
      Vulcan.INSTANCE.getPlugin().saveConfig();
      Vulcan.INSTANCE.getPlugin().reloadConfig();
   }

   private Config() {
      throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
   }

   public static void setConfigControlState(int[] intArray) {
      Vulcan_Ci = intArray;
   }

   // Legacy entry retained for reflective and external callers.
   public static void method_95cec6bbec40(int[] intArray) {
      setConfigControlState(intArray);
   }

   public static int[] getConfigControlState() {
      return Vulcan_Ci;
   }

   // Legacy entry retained for reflective and external callers.
   public static int[] method_a957dfe0f0b7() {
      return getConfigControlState();
   }

   private static Exception a(Exception exception6) {
      return exception6;
   }
}
