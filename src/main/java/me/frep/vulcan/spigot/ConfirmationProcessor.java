package me.frep.vulcan.spigot;

import com.github.retrooper.packetevents.netty.channel.ChannelHelper;
import com.github.retrooper.packetevents.protocol.ConnectionState;
import com.github.retrooper.packetevents.wrapper.PacketWrapper;
import com.github.retrooper.packetevents.wrapper.play.client.WrapperPlayClientPlayerFlying;
import com.github.retrooper.packetevents.wrapper.play.server.WrapperPlayServerPing;
import com.github.retrooper.packetevents.wrapper.play.server.WrapperPlayServerWindowConfirmation;
import java.util.Deque;
import java.util.concurrent.ConcurrentLinkedDeque;
import java.util.concurrent.TimeUnit;
import java.util.stream.Collectors;
import me.frep.vulcan.spigot.config.Config;
import me.frep.vulcan.spigot.data.PlayerData;
import me.frep.vulcan.spigot.alert.AlertManager;
import me.frep.vulcan.spigot.util.MathUtil;
import org.bukkit.entity.Player;
import me.frep.vulcan.spigot.data.processor.PositionProcessor;
import me.frep.vulcan.spigot.util.ColorUtil;
import me.frep.vulcan.spigot.util.ServerUtil;

public class ConfirmationProcessor {
   private final PlayerData data;
   private final Deque<PendingConfirmation> Vulcan_g = new ConcurrentLinkedDeque<>();
   private final Deque<Runnable> Vulcan_D = new ConcurrentLinkedDeque<>();
   private short confirmationId = -32348;
   private short lastConfirmationId = -69;
   private short Vulcan_G = -69;
   private long confirmationPing = 0L;
   private long lastFlying = -1L;
   private long flyingDelay = -1L;
   private long Vulcan_s = System.currentTimeMillis();
   private long lastFast = Long.MAX_VALUE;
   private int lastRepliedId = -42069;
   private static final long a = 135087351262630L;

   public ConfirmationProcessor(PlayerData playerData) {
      this.data = playerData;
   }

   public void method_e7fe8df01356(long var1, Runnable runnable) {
      PendingConfirmation pendingConfirmation = (PendingConfirmation)this.Vulcan_g.peekLast();
      if (pendingConfirmation == null) {
         runnable.run();
      } else {
         pendingConfirmation.getTasks().add(runnable);
      }
   }

   // Readable facade preserves dispatch through the legacy virtual entry.
   public void runAfterLatestConfirmation(long var1, Runnable runnable) {
      method_e7fe8df01356(var1, runnable);
   }

   public void method_1173c48e35d2(Runnable runnable2) {
      this.Vulcan_D.add(runnable2);
   }

   // Readable facade preserves dispatch through the legacy virtual entry.
   public void queueConfirmationTask(Runnable runnable2) {
      method_1173c48e35d2(runnable2);
   }

   public void method_c5804d4998a8(int var1, long var2) { if (!(this.data.method_2024fca3b7f8())) { return; }

      PendingConfirmation pendingConfirmation2 = new PendingConfirmation(var1, System.currentTimeMillis());
      if (!this.Vulcan_D.isEmpty()) {
         this.Vulcan_D.forEach(((java.util.function.Consumer<java.lang.Runnable>) (pendingConfirmation2::addTask)));
         this.Vulcan_D.clear();
      }

      this.Vulcan_g.add(pendingConfirmation2);
   }

   public void method_da3c67f919b0(long var1, int lastRepliedId2) {
      long var9 = var1;

      var9 = a ^ var9;
      long xorValue = var9 ^ 55722377899520L;
      long xorValue2 = var9 ^ 98443773564123L;

      { if ((this.data.method_80d0cfc559d8() || !(this.data.method_2024fca3b7f8()))) { return; }
         {
            PendingConfirmation pendingConfirmation3 = (PendingConfirmation)this.Vulcan_g.poll();
            if (pendingConfirmation3 == null) {
               AlertManager alertManager = Vulcan.INSTANCE.getAlertManager();
               String var49 = Config.Vulcan_PN.replaceAll("%id%", Integer.toString(lastRepliedId2));

               alertManager.sendMessage(var49.replaceAll("%player%", this.data.getUsername()));
               String var45 = Config.Vulcan_gg;

               ServerUtil.log(var45.replaceAll("%player%", this.data.getUsername()).replaceAll("%id%", Integer.toString(lastRepliedId2)), (Long)xorValue);
               if (Config.Vulcan_CY) {
                  this.logPendingConfirmations((long)((Long)xorValue2));
               }

               final java.lang.Runnable runnable3 = ((java.lang.Runnable) (() -> {
                     long var10001x = 0xB240449D5C6L;
                     int var3x = (int)((0xB240449D5C6L) >>> 32);
                     int var4 = (int)(var10001x << 32 >>> 48);
                     int var5 = (int)(var10001x << 48 >>> 48);

                     Player var8x = this.data.getPlayer();
                     short var10002x = (short)var4;
                     java.lang.Integer var10006Arg0 = null;
                     java.lang.Integer var10006Arg1 = null;
                     final java.lang.String var10006Arg2 = Config.Vulcan_Q3;
                     final java.lang.Integer var10006Arg3 = Integer.valueOf((short)var5);
                     var10006Arg1 = Integer.valueOf(var10002x);
                     var10006Arg0 = var3x;

                     var8x.kickPlayer(ColorUtil.translate(var10006Arg0, var10006Arg1, var10006Arg2, var10006Arg3));
               }));
               SchedulerUtil.runTask(runnable3);

               this.data.method_1f8856d7b392((Boolean)true);
               return;
            }

            if (lastRepliedId2 != pendingConfirmation3.getId() && (!Config.Vulcan_s || System.currentTimeMillis() - this.data.getJoinTime() >= 30000L)) {
               AlertManager alertManager2 = Vulcan.INSTANCE.getAlertManager();
               String var47 = Config.Vulcan_yy.replaceAll("%id%", Integer.toString(lastRepliedId2));

               var47 = var47.replaceAll("%last-id%", Integer.toString(pendingConfirmation3.getId()));

               alertManager2.sendMessage(var47.replaceAll("%player%", this.data.getUsername()));

               String var42 = Config.Vulcan_u.replaceAll("%id%", Integer.toString(lastRepliedId2)).replaceAll("%last-id%", Integer.toString(pendingConfirmation3.getId()));

               ServerUtil.log(var42.replaceAll("%player%", this.data.getUsername()), (Long)xorValue);
               if (Config.Vulcan_CY) {
                  this.logPendingConfirmations((long)((Long)xorValue2));
               }

               final java.lang.Runnable runnable4 = ((java.lang.Runnable) (() -> {
                     long var10001x = 0xB240449D5C6L;
                     int var3x = (int)((0xB240449D5C6L) >>> 32);
                     int var4 = (int)(var10001x << 32 >>> 48);
                     int var5 = (int)(var10001x << 48 >>> 48);

                     Player var8x = this.data.getPlayer();
                     short var10002x = (short)var4;
                     java.lang.Integer var10006Arg0_ = null;
                     java.lang.Integer var10006Arg1_ = null;
                     final java.lang.String var10006Arg2_ = Config.Vulcan_yJ;
                     final java.lang.Integer var10006Arg3_ = Integer.valueOf((short)var5);
                     var10006Arg1_ = Integer.valueOf(var10002x);
                     var10006Arg0_ = var3x;

                     var8x.kickPlayer(ColorUtil.translate(var10006Arg0_, var10006Arg1_, var10006Arg2_, var10006Arg3_));
               }));
               SchedulerUtil.runTask(runnable4);

               this.data.method_1f8856d7b392((Boolean)true);
               return;
            }

            this.lastRepliedId = lastRepliedId2;
            long currentTimeMillis2 = System.currentTimeMillis();

            this.confirmationPing = currentTimeMillis2 - pendingConfirmation3.getTimestamp();
            this.Vulcan_s = System.currentTimeMillis();

            pendingConfirmation3.runTasks();
            return;
         } }
   }

   public void handleFlying(WrapperPlayClientPlayerFlying wrapperPlayClientPlayerFlying, long var2) {
      long xorValue3;
      long xorValue4;
      long var16;
      {
         long var9 = var2;
         var9 = a ^ var9;
         xorValue3 = var9 ^ 5262003407284L;
         xorValue4 = var9 ^ 123061507797871L;

         var16 = System.currentTimeMillis() - this.Vulcan_s;
         if ((System.currentTimeMillis() - this.Vulcan_s > TimeUnit.SECONDS.toMillis(Config.Vulcan_yZ)
            && System.currentTimeMillis() - this.data.getJoinTime() > 30000L)
            && (!this.data.method_80d0cfc559d8())) {
            if (!Config.Vulcan_Qw) {
               AlertManager alertManager2 = Vulcan.INSTANCE.getAlertManager();
               String var73 = Config.Vulcan_T.replaceAll("%delay%", Long.toString(var16));
               alertManager2.sendMessage(var73.replaceAll("%player%", this.data.getUsername()));
               String var65 = Config.Vulcan_a.replaceAll("%delay%", Long.toString(var16));
               ServerUtil.log(var65.replaceAll("%player%", this.data.getUsername()), (Long)xorValue3);
               if (Config.Vulcan_CY) {
                  this.logPendingConfirmations((long)((Long)xorValue4));
               }
               this.data.method_1f8856d7b392((Boolean)true);
               final java.lang.Runnable runnable6 = ((java.lang.Runnable) (() -> {
                     long var10001x = 0xB240449D5C6L;
                     int var3 = (int)((0xB240449D5C6L) >>> 32);
                     int var4 = (int)(var10001x << 32 >>> 48);
                     int var5 = (int)(var10001x << 48 >>> 48);

                     Player player2 = this.data.getPlayer();
                     short var10002x = (short)var4;
                     java.lang.Integer var10006Arg0___ = null;
                     java.lang.Integer var10006Arg1___ = null;
                     final java.lang.String var10006Arg2___ = Config.Vulcan_k;
                     final java.lang.Integer var10006Arg3___ = Integer.valueOf((short)var5);
                     var10006Arg1___ = Integer.valueOf(var10002x);
                     var10006Arg0___ = var3;

                     player2.kickPlayer(ColorUtil.translate(var10006Arg0___, var10006Arg1___, var10006Arg2___, var10006Arg3___));
               }));
               SchedulerUtil.runTask(runnable6);
               return;
            }

            double var56 = this.data.getPositionProcessor().getX();

            PositionProcessor positionProcessor = this.data.getPositionProcessor();

            double var57 = var56 - positionProcessor.getFirstJoinX();

            double var70 = this.data.getPositionProcessor().getY();

            PositionProcessor positionProcessor2 = this.data.getPositionProcessor();

            double var71 = var70 - positionProcessor2.getFirstJoinY();

            double var77 = this.data.getPositionProcessor().getZ();

            PositionProcessor positionProcessor3 = this.data.getPositionProcessor();

            final java.lang.Double var10004Arg2 = var77 - positionProcessor3.getFirstJoinZ();
            java.lang.Double var10004Arg1 = var71;
            java.lang.Double var10004Arg0 = var57;

            if (!(MathUtil.magnitude(var10004Arg0, var10004Arg1, var10004Arg2) < 5.0)) {
               AlertManager alertManager2 = Vulcan.INSTANCE.getAlertManager();
               String var73 = Config.Vulcan_T.replaceAll("%delay%", Long.toString(var16));
               alertManager2.sendMessage(var73.replaceAll("%player%", this.data.getUsername()));
               String var65 = Config.Vulcan_a.replaceAll("%delay%", Long.toString(var16));
               ServerUtil.log(var65.replaceAll("%player%", this.data.getUsername()), (Long)xorValue3);
               if (Config.Vulcan_CY) {
                  this.logPendingConfirmations((long)((Long)xorValue4));
               }
               this.data.method_1f8856d7b392((Boolean)true);
               final java.lang.Runnable runnable6 = ((java.lang.Runnable) (() -> {
                     long var10001x = 0xB240449D5C6L;
                     int var3 = (int)((0xB240449D5C6L) >>> 32);
                     int var4 = (int)(var10001x << 32 >>> 48);
                     int var5 = (int)(var10001x << 48 >>> 48);

                     Player player2 = this.data.getPlayer();
                     short var10002x = (short)var4;
                     java.lang.Integer var10006Arg0___ = null;
                     java.lang.Integer var10006Arg1___ = null;
                     final java.lang.String var10006Arg2___ = Config.Vulcan_k;
                     final java.lang.Integer var10006Arg3___ = Integer.valueOf((short)var5);
                     var10006Arg1___ = Integer.valueOf(var10002x);
                     var10006Arg0___ = var3;

                     player2.kickPlayer(ColorUtil.translate(var10006Arg0___, var10006Arg1___, var10006Arg2___, var10006Arg3___));
               }));
               SchedulerUtil.runTask(runnable6);
               return;
            }
         }

         if (this.Vulcan_g.size() > Config.Vulcan_Cp
            && (!this.data.method_80d0cfc559d8() && System.currentTimeMillis() - this.data.getJoinTime() > 30000L && this.Vulcan_g.size() > 2000)
            && (!this.data.method_80d0cfc559d8())) {
            AlertManager alertManager = Vulcan.INSTANCE.getAlertManager();
            String var72 = Config.Vulcan_gh.replaceAll("%size%", Integer.toString(this.Vulcan_g.size()));

            alertManager.sendMessage(var72.replaceAll("%player%", this.data.getUsername()));
            String var61 = Config.Vulcan_Ck.replaceAll("%size%", Integer.toString(this.Vulcan_g.size()));

            ServerUtil.log(var61.replaceAll("%player%", this.data.getUsername()), (Long)xorValue3);
            if (Config.Vulcan_CY) {
               this.logPendingConfirmations((long)((Long)xorValue4));
            }

            this.data.method_1f8856d7b392((Boolean)true);
            final java.lang.Runnable runnable5 = ((java.lang.Runnable) (() -> {
                  long var10001x = 0xB240449D5C6L;
                  int var3 = (int)((0xB240449D5C6L) >>> 32);
                  int var4 = (int)(var10001x << 32 >>> 48);
                  int var5 = (int)(var10001x << 48 >>> 48);

                  Player player = this.data.getPlayer();
                  short var10002x = (short)var4;
                  java.lang.Integer var10006Arg0__ = null;
                  java.lang.Integer var10006Arg1__ = null;
                  final java.lang.String var10006Arg2__ = Config.Vulcan_gr;
                  final java.lang.Integer var10006Arg3__ = Integer.valueOf((short)var5);
                  var10006Arg1__ = Integer.valueOf(var10002x);
                  var10006Arg0__ = var3;

                  player.kickPlayer(ColorUtil.translate(var10006Arg0__, var10006Arg1__, var10006Arg2__, var10006Arg3__));
            }));
            SchedulerUtil.runTask(runnable5);

            this.data.method_1f8856d7b392((Boolean)true);
         }

         long currentTimeMillis3 = System.currentTimeMillis();
         if (this.lastFlying > 0L) {
            this.flyingDelay = currentTimeMillis3 - this.lastFlying;
            if (this.flyingDelay < 5L) {
               this.lastFast = currentTimeMillis3;
            }
         }

         this.lastFlying = currentTimeMillis3;
         return;
      }
   }

   private void method_59667dda3802(long var1) {
      long var7 = var1;
      var7 = a ^ var7;
      long xorValue5 = var7 ^ 19761735456637L;
      StringBuilder stringBuilder = new StringBuilder();

      ServerUtil.log((String)stringBuilder.append("Pending Confirmations (").append(this.Vulcan_g.size()).append("): ").append((Object) (this.Vulcan_g.stream().map(((java.util.function.Function<me.frep.vulcan.spigot.PendingConfirmation, java.lang.String>) (var0 -> {
            return String.valueOf(var0.getId());
      }))).collect(Collectors.joining(", ")))).toString(), (Long)xorValue5);

      ServerUtil.log((("Time since last replied Confirmation: " + (System.currentTimeMillis() - this.Vulcan_s))), (Long)xorValue5);

      ServerUtil.log((("Time since joining: " + (System.currentTimeMillis() - this.data.getJoinTime()))), (Long)xorValue5);

      ServerUtil.log((("Last Replied ID: " + this.lastRepliedId)), (Long)xorValue5);
      stringBuilder = new StringBuilder().append("Last Replied IDs: ");

      ServerUtil.log((String)stringBuilder.append(this.data.method_71a2033b7010().stream().map(((java.util.function.Function<java.lang.Integer, java.lang.String>) (String::valueOf))).collect(Collectors.joining(", "))).toString(), (Long)xorValue5);
      stringBuilder = new StringBuilder().append("Last Raw IDs: ");

      ServerUtil.log((String)stringBuilder.append(this.data.method_8e6d277c0ab0().stream().map(((java.util.function.Function<java.lang.Integer, java.lang.String>) (String::valueOf))).collect(Collectors.joining(", "))).toString(), (Long)xorValue5);
   }

   // Readable facade preserves dispatch through the legacy virtual entry.
   private void logPendingConfirmations(long var1) {
      method_59667dda3802(var1);
   }

   public void sendConfirmation(long var1, boolean var3) { if ((!(this.data.method_2024fca3b7f8()) || this.data.getUser().getEncoderState() != ConnectionState.PLAY)) { return; }

      Runnable runnable7 = ((java.lang.Runnable) (() -> {
            long var3x = 0xF6924263D76L;
            long var5 = 0x6AF388017AC6L;

            short lastConfirmationId2 = this.nextConfirmationId((long)((Long)var5));
            java.lang.Long var10004Arg0_ = null;
            final java.lang.Integer var10004Arg1_ = Integer.valueOf(lastConfirmationId2);
            var10004Arg0_ = var3x;

            this.sendConfirmationPacket((long)(var10004Arg0_), (int)(var10004Arg1_));
            this.lastConfirmationId = lastConfirmationId2;
      }));
      if (var3) {
         ChannelHelper.runInEventLoop(this.data.getUser().getChannel(), runnable7);
      } else {
         runnable7.run();
      }

      return;
   }

   public void method_e06d0f90c5c6(long var1, int var3) {
      PacketWrapper packetWrapper;
      if (ServerUtil.isHigherThan1_17()) {
         packetWrapper = new WrapperPlayServerPing(var3);
      } else {
         packetWrapper = new WrapperPlayServerWindowConfirmation(0, (short)var3, false);
      }

      this.data.getUser().sendPacket(packetWrapper);
   }

   // Readable facade preserves dispatch through the legacy virtual entry.
   public void sendConfirmationPacket(long var1, int var3) {
      method_e06d0f90c5c6(var1, var3);
   }

   public short method_ad1ba7365e4b(long var1) {
      this.confirmationId++;
      if (this.confirmationId > -420) {
         this.confirmationId = -32348;
      }

      return this.confirmationId;
   }

   // Readable facade preserves dispatch through the legacy virtual entry.
   public short nextConfirmationId(long var1) {
      return method_ad1ba7365e4b(var1);
   }

   public PlayerData getData() {
      return this.data;
   }

   public Deque<PendingConfirmation> method_703b562c0397() {
      return this.Vulcan_g;
   }

   // Readable facade preserves dispatch through the legacy virtual entry.
   public Deque<PendingConfirmation> getPendingConfirmations() {
      return method_703b562c0397();
   }

   public Deque<Runnable> method_1f8a569fbc69() {
      return this.Vulcan_D;
   }

   // Readable facade preserves dispatch through the legacy virtual entry.
   public Deque<Runnable> getQueuedConfirmationTasks() {
      return method_1f8a569fbc69();
   }

   public short getConfirmationId() {
      return this.confirmationId;
   }

   public short getLastConfirmationId() {
      return this.lastConfirmationId;
   }

   public short method_28bbec72f285() {
      return this.Vulcan_G;
   }

   // Readable facade preserves dispatch through the legacy virtual entry.
   public short getJoinGameConfirmationId() {
      return method_28bbec72f285();
   }

   public long getConfirmationPing() {
      return this.confirmationPing;
   }

   public long getLastFlying() {
      return this.lastFlying;
   }

   public long getFlyingDelay() {
      return this.flyingDelay;
   }

   public long method_8d0bf9176bdf() {
      return this.Vulcan_s;
   }

   public long getLastFast() {
      return this.lastFast;
   }

   public int getLastRepliedId() {
      return this.lastRepliedId;
   }

   public void setConfirmationId(int confirmationId2) {
      this.confirmationId = (short)confirmationId2;
   }

   public void setLastConfirmationId(int lastConfirmationId3) {
      this.lastConfirmationId = (short)lastConfirmationId3;
   }

   public void method_ba51f3029a22(int var1) {
      this.Vulcan_G = (short)var1;
   }

   // Readable facade preserves dispatch through the legacy virtual entry.
   public void setJoinGameConfirmationId(int var1) {
      method_ba51f3029a22(var1);
   }

   public void setConfirmationPing(long confirmationPing) {
      this.confirmationPing = confirmationPing;
   }

   public void setLastFlying(long lastFlying) {
      this.lastFlying = lastFlying;
   }

   public void setFlyingDelay(long flyingDelay) {
      this.flyingDelay = flyingDelay;
   }

   public void method_241c7ed8f8e0(long var1) {
      this.Vulcan_s = var1;
   }

   public void setLastFast(long lastFast) {
      this.lastFast = lastFast;
   }

   public void setLastRepliedId(int lastRepliedId) {
      this.lastRepliedId = lastRepliedId;
   }

   private static RuntimeException a(RuntimeException runtimeException) {
      return runtimeException;
   }
}
