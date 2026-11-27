package me.frep.vulcan.spigot.data.processor;
import me.frep.vulcan.spigot.SchedulerUtil;
import me.frep.vulcan.spigot.Vulcan;

import java.util.HashMap;
import java.util.Map;
import me.frep.vulcan.spigot.config.Config;
import me.frep.vulcan.spigot.data.PlayerData;
import me.frep.vulcan.spigot.alert.AlertManager;
import org.bukkit.entity.Player;
import me.frep.vulcan.spigot.util.ColorUtil;
import me.frep.vulcan.spigot.util.PlayerUtil;
import me.frep.vulcan.spigot.util.ServerUtil;

public class ConnectionProcessor {
   private final PlayerData data;
   private int keepAlivePing;
   private final Map transactionQueue = new HashMap();
   private final Map pingQueue = new HashMap();
   private long lastFlying;
   private long flyingDelay;
   private long lastRepliedTransaction = System.currentTimeMillis();
   private long lastKeepAlive = System.currentTimeMillis();
   private long lastFast = System.currentTimeMillis();
   private boolean fast;
   private double keepAliveBuffer;
   private boolean keepAliveKicked;
   private int maxPingBuffer;
   private boolean maxPingKicked;
   private static int[] Vulcan_m = null;
   private static final long a = 30078925544773L;

   public ConnectionProcessor(PlayerData playerData) {
      this.data = playerData;
   }

   public void handleFlying(long var1) {
      long var7 = var1;
      var7 = a ^ var7;
      long xorValue = var7 ^ 122654905396805L;
      long xorValue2 = var7 ^ 137542337225983L;

      long lastFlying2 = System.currentTimeMillis();
      this.flyingDelay = lastFlying2 - this.lastFlying;
      this.fast = this.flyingDelay <= 5L;
      if (this.fast) {
         this.lastFast = System.currentTimeMillis();
      }

      int keepAlivePing2;
      if (this.data.getPlayer() == null) {
         keepAlivePing2 = 0;
      } else {
         keepAlivePing2 = PlayerUtil.getPing(this.data.getPlayer());
      }

      this.keepAlivePing = keepAlivePing2;
      this.lastFlying = lastFlying2;

      this.confirmKeepAliveConnection((Long)xorValue);

      this.handleMaxPingKick((Long)xorValue2);
   }

   public void handleKeepAlive() {
      this.lastKeepAlive = System.currentTimeMillis();
   }

   private void confirmKeepAliveConnection(long var1) {
      long var7 = var1;
      var7 = a ^ var7;
      long xorValue3 = var7 ^ 8287732831780L;
      long xorValue4 = var7 ^ 51847415397598L;
      int var11 = (int)((var7 ^ 51847415397598L) >>> 32);
      int var12 = (int)(xorValue4 << 32 >>> 48);
      int var13 = (int)(xorValue4 << 48 >>> 48);

      if (((this.data.getPlayer() == null || !(Config.KEEPALIVE_KICK_ENABLED)) || this.data.getPlayer().hasPermission("vulcan.bypass.connection.keepalive"))) { return; }

      long var15 = System.currentTimeMillis() - this.lastKeepAlive;
      if (var15 > Config.KEEPALIVE_MAX_DELAY && !this.keepAliveKicked) {
         if (++this.keepAliveBuffer > 5.0) {
            final java.lang.Runnable runnable = ((java.lang.Runnable) (() -> {
                  long var10001x = 0xB240449D5C6L;
                  int var3 = (int)((0xB240449D5C6L) >>> 32);
                  int var4 = (int)(var10001x << 32 >>> 48);
                  int var5 = (int)(var10001x << 48 >>> 48);

                  Player player = this.data.getPlayer();
                  short var10002x = (short)var4;
                  java.lang.Integer var10006Arg0 = null;
                  java.lang.Integer var10006Arg1 = null;
                  final java.lang.String keepalivE_KICK_MESSAGE = Config.KEEPALIVE_KICK_MESSAGE;
                  final java.lang.Integer var10006Arg3 = Integer.valueOf((short)var5);
                  var10006Arg1 = Integer.valueOf(var10002x);
                  var10006Arg0 = var3;

                  player.kickPlayer(ColorUtil.translate(var10006Arg0, var10006Arg1, keepalivE_KICK_MESSAGE, var10006Arg3));
            }));
            SchedulerUtil.runTask(runnable);
            if (!Config.KEEPALIVE_STAFF_ALERT_MESSAGE.equals("")) {
               AlertManager alertManager = Vulcan.INSTANCE.getAlertManager();
               String var29 = Config.KEEPALIVE_STAFF_ALERT_MESSAGE.replaceAll("%delay%", Long.toString(var15));

               alertManager.sendMessage(var29.replaceAll("%player%", this.data.getUsername()));
            }

            if (!Config.KEEPALIVE_KICK_CONSOLE_MESSAGE.equals("")) {
               String keepalivE_KICK_CONSOLE_MESSAGE = Config.KEEPALIVE_KICK_CONSOLE_MESSAGE;

               String var30 = keepalivE_KICK_CONSOLE_MESSAGE.replaceAll("%player%", this.data.getUsername()).replaceAll("%delay%", Long.toString(var15));
               short var31 = (short)var12;

               final java.lang.Integer var10005Arg3 = Integer.valueOf((short)var13);
               java.lang.Integer var10005Arg1 = Integer.valueOf(var31);
               java.lang.Integer var10005Arg0 = var11;

               ServerUtil.log(ColorUtil.translate(var10005Arg0, var10005Arg1, var30, var10005Arg3), (Long)xorValue3);
            }

            this.keepAliveKicked = true;
         } else if (this.keepAliveBuffer > 0.0) {
            this.keepAliveBuffer -= 0.1;
         }
      }

      return;
   }

   private void handleMaxPingKick(long var1) {
      long var7 = var1;
      var7 = a ^ var7;
      long xorValue5 = var7 ^ 23211671100574L;
      long xorValue6 = var7 ^ 67836507649636L;
      int var11 = (int)((var7 ^ 67836507649636L) >>> 32);
      int var12 = (int)(xorValue6 << 32 >>> 48);
      int var13 = (int)(xorValue6 << 48 >>> 48);

      if (((this.data.getPlayer() == null || !(Config.MAX_PING_KICK_ENABLED)) || this.data.getPlayer().hasPermission("vulcan.bypass.connection.max-ping"))) { return; }

      if (this.keepAlivePing > Config.MAX_PING && !this.maxPingKicked) {
         if (++this.maxPingBuffer > Config.MAX_PING_KICK_TICKS) {
            final java.lang.Runnable runnable2 = ((java.lang.Runnable) (() -> {
                  long var10001x = 0xB240449D5C6L;
                  int var3 = (int)((0xB240449D5C6L) >>> 32);
                  int var4 = (int)(var10001x << 32 >>> 48);
                  int var5 = (int)(var10001x << 48 >>> 48);

                  Player player = this.data.getPlayer();
                  short var10002x = (short)var4;
                  java.lang.Integer var10006Arg0_ = null;
                  java.lang.Integer var10006Arg1_ = null;
                  final java.lang.String maX_PING_KICK_MESSAGE = Config.MAX_PING_KICK_MESSAGE;
                  final java.lang.Integer var10006Arg3_ = Integer.valueOf((short)var5);
                  var10006Arg1_ = Integer.valueOf(var10002x);
                  var10006Arg0_ = var3;

                  player.kickPlayer(ColorUtil.translate(var10006Arg0_, var10006Arg1_, maX_PING_KICK_MESSAGE, var10006Arg3_));
            }));
            SchedulerUtil.runTask(runnable2);
            if (!Config.MAX_PING_KICK_STAFF_ALERT_MESSAGE.equals("")) {
               AlertManager alertManager = Vulcan.INSTANCE.getAlertManager();
               String var26 = Config.MAX_PING_KICK_STAFF_ALERT_MESSAGE.replaceAll("%ping%", Long.toString(this.keepAlivePing));

               alertManager.sendMessage(var26.replaceAll("%player%", this.data.getUsername()));
            }

            if (!Config.MAX_PING_KICK_CONSOLE_MESSAGE.equals("")) {
               String maX_PING_KICK_CONSOLE_MESSAGE = Config.MAX_PING_KICK_CONSOLE_MESSAGE;

               String var27 = maX_PING_KICK_CONSOLE_MESSAGE.replaceAll("%player%", this.data.getUsername()).replaceAll("%ping%", Long.toString(this.keepAlivePing));
               short var28 = (short)var12;

               final java.lang.Integer var10005Arg3_ = Integer.valueOf((short)var13);
               java.lang.Integer var10005Arg1_ = Integer.valueOf(var28);
               java.lang.Integer var10005Arg0_ = var11;

               ServerUtil.log(ColorUtil.translate(var10005Arg0_, var10005Arg1_, var27, var10005Arg3_), (Long)xorValue5);
            }

            this.maxPingKicked = true;
         }
      } else if (this.maxPingBuffer > 0) {
         this.maxPingBuffer--;
      }

      return;
   }

   public PlayerData getData() {
      return this.data;
   }

   public int getKeepAlivePing() {
      return this.keepAlivePing;
   }

   public Map getTransactionQueue() {
      return this.transactionQueue;
   }

   public Map getPingQueue() {
      return this.pingQueue;
   }

   public long getLastFlying() {
      return this.lastFlying;
   }

   public long getFlyingDelay() {
      return this.flyingDelay;
   }

   public long getLastRepliedTransaction() {
      return this.lastRepliedTransaction;
   }

   public long getLastKeepAlive() {
      return this.lastKeepAlive;
   }

   public long getLastFast() {
      return this.lastFast;
   }

   public boolean isFast() {
      return this.fast;
   }

   public double getKeepAliveBuffer() {
      return this.keepAliveBuffer;
   }

   public boolean isKeepAliveKicked() {
      return this.keepAliveKicked;
   }

   public int getMaxPingBuffer() {
      return this.maxPingBuffer;
   }

   public boolean isMaxPingKicked() {
      return this.maxPingKicked;
   }

   public void setKeepAlivePing(int keepAlivePing) {
      this.keepAlivePing = keepAlivePing;
   }

   public void setLastFlying(long lastFlying) {
      this.lastFlying = lastFlying;
   }

   public void setFlyingDelay(long flyingDelay) {
      this.flyingDelay = flyingDelay;
   }

   public void setLastRepliedTransaction(long lastRepliedTransaction) {
      this.lastRepliedTransaction = lastRepliedTransaction;
   }

   public void setLastKeepAlive(long lastKeepAlive) {
      this.lastKeepAlive = lastKeepAlive;
   }

   public void setLastFast(long lastFast) {
      this.lastFast = lastFast;
   }

   public void setFast(boolean fast) {
      this.fast = fast;
   }

   public void setKeepAliveBuffer(double keepAliveBuffer) {
      this.keepAliveBuffer = keepAliveBuffer;
   }

   public void setKeepAliveKicked(boolean keepAliveKicked) {
      this.keepAliveKicked = keepAliveKicked;
   }

   public void setMaxPingBuffer(int maxPingBuffer) {
      this.maxPingBuffer = maxPingBuffer;
   }

   public void setMaxPingKicked(boolean maxPingKicked) {
      this.maxPingKicked = maxPingKicked;
   }

   public static void setConnectionProcessorControlState(int[] intArray) {
      Vulcan_m = intArray;
   }

   // Legacy entry retained for reflective and external callers.
   public static void method_e31054069832(int[] intArray) {
      setConnectionProcessorControlState(intArray);
   }

   public static int[] getConnectionProcessorControlState() {
      return Vulcan_m;
   }

   // Legacy entry retained for reflective and external callers.
   public static int[] method_d16d0468e2f3() {
      return getConnectionProcessorControlState();
   }

   private static RuntimeException a(RuntimeException runtimeException) {
      return runtimeException;
   }
}
