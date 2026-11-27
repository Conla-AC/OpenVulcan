package me.frep.vulcan.spigot.check;

import com.github.retrooper.packetevents.event.PacketEvent;
import com.github.retrooper.packetevents.event.simple.PacketPlayReceiveEvent;
import com.github.retrooper.packetevents.event.simple.PacketPlaySendEvent;
import com.github.retrooper.packetevents.protocol.packettype.PacketType.Play.Client;
import com.github.retrooper.packetevents.protocol.packettype.PacketType.Play.Server;
import java.util.Map;
import java.util.Objects;
import me.frep.vulcan.api.check.Check;
import me.frep.vulcan.api.event.VulcanSetbackEvent;
import me.frep.vulcan.spigot.util.PlayerUtil;
import me.frep.vulcan.spigot.util.ServerUtil;
import me.frep.vulcan.spigot.Vulcan;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.config.Config;
import me.frep.vulcan.spigot.data.PlayerData;
import me.frep.vulcan.spigot.exempt.type.ExemptType;
import me.frep.vulcan.spigot.alert.AlertManager;
import me.frep.vulcan.spigot.punishment.PunishmentManager;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.event.Event;

public abstract class AbstractCheck implements Check {
   protected final PlayerData data;
   private int vl;
   private double buffer;
   public final String checkKey;
   public final double MAX_BUFFER;
   public final double bufferDecay;
   public final double bufferMultiple;
   private static boolean Vulcan_G = true;
   private static final long a = 103624175594562L;

   public AbstractCheck(PlayerData playerData) {
      this.checkKey = this.getClass().getSimpleName();
      this.MAX_BUFFER = ((Integer)Config.MAX_BUFFERS.get(this.checkKey)).intValue();
      this.bufferDecay = (Double)Config.BUFFER_DECAYS.get(this.checkKey);
      this.bufferMultiple = (Double)Config.BUFFER_MULTIPLES.get(this.checkKey);
      this.data = playerData;
   }

   public abstract void handlePacket(PacketEvent packetEvent, long var2);

   public void fail(long var1, Object var3) {
      long var9 = var1;
      Object var8 = var3;
      var9 = a ^ var9;
      long xorValue = var9 ^ 6972488777649L;
      long xorValue2 = var9 ^ 139112149513889L;
      long xorValue3 = var9 ^ 45822211211132L;
      Object var17 = null;

      if (this.data.getPlayer() == null) { return; }

      int var34 = (((Boolean)Config.SETBACKS.get(this.getCheckKeyPacked())) ? 1 : 0);
      Object var10001 = var17;
      if (var9 >= 0L) {
         if (var34 != 0) {
            var34 = this.getVl();
            if (!(var9 <= 0L)) {
               var10001 = Config.MINIMUM_VIOLATIONS_TO_SETBACK.get(this.getCheckKeyPacked());
               if (!(var34 <= (Integer)var10001)) {
                  var34 = (Config.ENABLE_API ? 1 : 0);

                  if (var34 != 0) {
                     VulcanSetbackEvent vulcanSetbackEvent = new VulcanSetbackEvent(this.data.getPlayer(), this);
                     Bukkit.getPluginManager().callEvent(vulcanSetbackEvent);
                     if (var9 > 0L && !vulcanSetbackEvent.isCancelled()) {
                        this.data.getPositionProcessor().setback((Long)xorValue2);
                     }
                  } else {
                     Player player = this.data.getPlayer();
                     String var42 = "vulcan.bypass.setback.";
                     var34 = (player.hasPermission((var42 + this.getCheckKeyPacked().toLowerCase())) ? 1 : 0);
                     if (var34 == 0) {
                        this.data.getPositionProcessor().setback((Long)xorValue2);
                     }
                  }
               }
            } else {
               if (var34 == 0) {
                  this.data.getPositionProcessor().setback((Long)xorValue2);
               }
            }
         }
      } else {
         if (!(var34 <= (Integer)var10001)) {
            var34 = (Config.ENABLE_API ? 1 : 0);

            if (var34 == 0) {
               this.data.getPositionProcessor().setback((Long)xorValue2);
            }
         }
      }

      this.shuffleHotbar((Long)xorValue);

      this.applyRandomRotation((Long)xorValue3);

      this.multiplyBuffer((Double)this.bufferMultiple);
      Vulcan.INSTANCE.getAlertExecutor().execute(((java.lang.Runnable) (() -> {
            long var4 = 0x6CA0A2078459L;
            AlertManager alertManager = Vulcan.INSTANCE.getAlertManager();
            PlayerData playerData3 = this.data;

            alertManager.handleAlert(this, (Long)var4, playerData3, Objects.toString(var8));
      })));
   }

   public void method_c8a0fe7bd2e9(long var1) {
      long var7 = var1;
      var7 = a ^ var7;
      long xorValue4 = var7 ^ 99520641507494L;
      long xorValue5 = var7 ^ 37733679114678L;
      long xorValue6 = var7 ^ 129161684607083L;

      if (this.data.getPlayer() == null) { return; }

      if ((Boolean)Config.SETBACKS.get(this.getCheckKeyPacked())) {
         int vl2 = this.getVl();
         Map<String, Integer> minimuM_VIOLATIONS_TO_SETBACK = Config.MINIMUM_VIOLATIONS_TO_SETBACK;

         if (vl2 > (Integer)minimuM_VIOLATIONS_TO_SETBACK.get(this.getCheckKeyPacked())) {
            if (Config.ENABLE_API) {
               VulcanSetbackEvent vulcanSetbackEvent = new VulcanSetbackEvent(this.data.getPlayer(), this);
               Bukkit.getPluginManager().callEvent(vulcanSetbackEvent);
               if (!vulcanSetbackEvent.isCancelled()) {
                  this.data.getPositionProcessor().setback((Long)xorValue5);
               }
            } else {
               Player player = this.data.getPlayer();
               StringBuilder stringBuilder = new StringBuilder().append("vulcan.bypass.setback.");

               if (!player.hasPermission(stringBuilder.append(this.getCheckKeyPacked().toLowerCase()).toString())) {
                  this.data.getPositionProcessor().setback((Long)xorValue5);
               }
            }
         }
      }

      this.shuffleHotbar((Long)xorValue4);

      this.applyRandomRotation((Long)xorValue6);

      this.multiplyBuffer((Double)this.bufferMultiple);
      Vulcan.INSTANCE.getAlertExecutor().execute(((java.lang.Runnable) (() -> {
            long var3 = 0x6CA0A2078459L;
            AlertManager alertManager2 = Vulcan.INSTANCE.getAlertManager();
            PlayerData playerData3 = this.data;
            final me.frep.vulcan.spigot.check.AbstractCheck abstractCheck = this;
            final java.lang.Long var5Arg1 = var3;
            final me.frep.vulcan.spigot.data.PlayerData playerData32 = playerData3;
            final java.lang.String var5Arg3 = "";
            alertManager2.handleAlert(abstractCheck, var5Arg1, playerData32, "");
      })));
   }

   // Readable facade preserves dispatch through the legacy virtual entry.
   public void failWithoutDetails(long var1) {
      method_c8a0fe7bd2e9(var1);
   }

   public void method_8e002d680cab() {
      Vulcan.INSTANCE.getAlertExecutor().execute(((java.lang.Runnable) (() -> {
            long var3 = 0x74DB8701F615L;
            PunishmentManager punishmentManager = Vulcan.INSTANCE.getPunishmentManager();
            PlayerData playerData = this.data;

            punishmentManager.handlePunishment((Long)var3, this, playerData);
      })));
   }

   // Readable facade preserves dispatch through the legacy virtual entry.
   public void queuePunishment() {
      method_8e002d680cab();
   }

   protected boolean method_08e5c2446d3c(long var1, ExemptType[] exemptTypeArray) {
      long var9 = var1;

      var9 = a ^ var9;
      long xorValue7 = var9 ^ 46941931560109L;

      return this.data.getExemptProcessor().isAnyExempt((Long)xorValue7, exemptTypeArray);
   }

   // Readable facade preserves dispatch through the legacy virtual entry.
   protected boolean isAnyExempt(long var1, ExemptType[] exemptTypeArray) {
      return method_08e5c2446d3c(var1, exemptTypeArray);
   }

   public int method_7fd71d4f843e() {
      return Vulcan.INSTANCE.getTickManager().getTicks();
   }

   // Readable facade preserves dispatch through the legacy virtual entry.
   public int getCurrentTick() {
      return method_7fd71d4f843e();
   }

   public double increaseBuffer() {
      return this.buffer = Math.min(10000.0, this.buffer + 1.0);
   }

   public double method_c2573aa39ae9(double var1) {
      return this.buffer = Math.max(0.0, this.buffer - var1);
   }

   // Readable facade preserves dispatch through the legacy virtual entry.
   public double decreaseBufferBy(double var1) {
      return method_c2573aa39ae9(var1);
   }

   public double increaseBufferBy(double var1) {
      return this.buffer = Math.min(10000.0, this.buffer + var1);
   }

   public void method_faf46c35252c() {
      this.buffer = 0.0;
   }

   // Readable facade preserves dispatch through the legacy virtual entry.
   public void resetBuffer() {
      method_faf46c35252c();
   }

   public void method_1f8856d7b392(double var1) {
      this.buffer *= var1;
   }

   // Readable facade preserves dispatch through the legacy virtual entry.
   public void multiplyBuffer(double var1) {
      method_1f8856d7b392(var1);
   }

   public void decayBuffer() {
      this.decreaseBufferBy((Double)this.bufferDecay);
   }

   public int hitTicks() {
      return this.data.getCombatProcessor().getHitTicks();
   }

   public boolean attacking(long var1, int var3) {
      return this.data.getCombatProcessor().getHitTicks() < var3
      && this.data.getCombatProcessor().getTicksSinceAttack() < var3 * 6;
   }

   public CheckInfo getCheckInfo(long var1) {
      long var7 = var1;
      var7 = a ^ var7;
      long xorValue8 = var7 ^ 56428610422865L;
      int var9 = (int)((var7 ^ 56428610422865L) >>> 32);
      int var10 = (int)(xorValue8 << 32 >>> 32);
      if (this.getClass().isAnnotationPresent(CheckInfo.class)) {
         return this.getClass().getAnnotation(CheckInfo.class);
      }

      final java.lang.String var10004Arg1 = "CheckInfo annotation hasn't been added to the class " + this.checkKey + ".";
      final java.lang.Integer var10004Arg2 = var10;
      java.lang.Integer var10004Arg0 = var9;

      ServerUtil.logError(var10004Arg0, var10004Arg1, var10004Arg2);
      return null;
   }

   public void method_8cee39884617(Object var1, long var2) {
      long var9 = var2;
      var9 = a ^ var9;
      long xorValue9 = var9 ^ 36873919706074L;

      ServerUtil.debug(var1, (Long)xorValue9);
   }

   // Readable facade preserves dispatch through the legacy virtual entry.
   public void debug(Object var1, long var2) {
      method_8cee39884617(var1, var2);
   }

   @Override
   public String getCategory() {
      String category = "";
      if (this.getClass().getName().contains("combat")) {
         category = "combat";
      } else if (this.getClass().getName().contains("movement")) {
         category = "movement";
      } else if (this.getClass().getName().contains("player")) {
         category = "player";
      }

      return category;
   }

   public boolean method_2024fca3b7f8() {
      return this.data.getActionProcessor().isTeleporting();
   }

   // Readable facade preserves dispatch through the legacy virtual entry.
   public boolean isTeleporting() {
      return method_2024fca3b7f8();
   }

   public boolean fuckedPosition() {
      return this.data.getPositionProcessor().isFuckedPosition();
   }

   @Override
   public String getName() {
      long var3 = 0x68036AEA67ABL;
      final java.lang.Long var5Arg0_ = var3;
      return this.getCheckInfo(var5Arg0_).name().toLowerCase().replaceAll(" ", "");
   }

   @Override
   public char getType() {
      long var3 = 0x68036AEA67ABL;
      final java.lang.Long var5Arg0__ = var3;
      return Character.toLowerCase(this.getCheckInfo(var5Arg0__).type());
   }

   @Override
   public String toString() {
      return super.toString();
   }

   @Override
   public int getVl() {
      return this.vl;
   }

   @Override
   public int getMaxVl() {
      return (Integer)Config.MAX_VIOLATIONS.get(this.checkKey);
   }

   @Override
   public int getMinimumVlToNotify() {
      return (Integer)Config.MINIMUM_VL_TO_NOTIFY.get(this.checkKey);
   }

   @Override
   public double getMaxBuffer() {
      return this.MAX_BUFFER;
   }

   @Override
   public String getDescription() {
      long var3 = 0x68036AEA67ABL;
      final java.lang.Long var5Arg0___ = var3;
      return this.getCheckInfo(var5Arg0___).description();
   }

   @Override
   public String getComplexType() {
      long var3 = 0x68036AEA67ABL;
      final java.lang.Long var5Arg0____ = var3;
      return this.getCheckInfo(var5Arg0____).complexType();
   }

   @Override
   public double getBufferDecay() {
      return this.bufferDecay;
   }

   @Override
   public int getAlertInterval() {
      return (Integer)Config.ALERT_INTERVAL.get(this.checkKey);
   }

   @Override
   public double getBufferMultiple() {
      return this.bufferMultiple;
   }

   @Override
   public boolean isExperimental() {
      long var3 = 0x68036AEA67ABL;
      final java.lang.Long var5Arg0_____ = var3;
      return this.getCheckInfo(var5Arg0_____).experimental();
   }

   @Override
   public boolean isPunishable() {
      return (Boolean)Config.PUNISHABLE.get(this.checkKey);
   }

   @Override
   public String getDisplayName() {
      long var3 = 0x68036AEA67ABL;
      final java.lang.Long var5Arg0______ = var3;
      return this.getCheckInfo(var5Arg0______).name();
   }

   @Override
   public char getDisplayType() {
      long var3 = 0x68036AEA67ABL;
      final java.lang.Long var5Arg0_______ = var3;
      return this.getCheckInfo(var5Arg0_______).type();
   }

   public void shuffleHotbar(long var1) {
      long var7 = var1;
      var7 = a ^ var7;

      if (this.data.getPlayer() == null) { return; }

      int var10 = ((Boolean)Config.HOTBAR_SHUFFLE.get(this.checkKey)) ? 1 : 0;
      int var11 = (Integer)Config.HOTBAR_SHUFFLE_MINIMUM.get(this.checkKey);
      int var12 = (Integer)Config.HOTBAR_SHUFFLE_EVERY.get(this.checkKey);
      int var17 = var10;
      if (var7 > 0L) {
         if (var10 == 0) {
            return;
         }

         var17 = this.vl;
      }

      int var10001 = var11;
      if (var7 > 0L) {
         if (var17 < var11) {
            return;
         }

         var17 = this.vl;
         var10001 = var12;
      }

      if (var17 % var10001 == 0) {
         PlayerUtil.shuffleHotbar(this.data.getPlayer());
      }
   }

   public void method_8a7243aa1bdb(long var1) {
      long var7 = var1;
      var7 = a ^ var7;
      long xorValue10 = var7 ^ 20967394701514L;

      if (this.data.getPlayer() == null) { return; }

      boolean var12 = (Boolean)Config.RANDOM_ROTATION.get(this.checkKey);
      int var13 = (Integer)Config.RANDOM_ROTATION_MINIMUM.get(this.checkKey);
      int var14 = (Integer)Config.RANDOM_ROTATION_EVERY.get(this.checkKey);
      if (var12 && this.vl >= var13 && this.vl % var14 == 0) {
         PlayerUtil.method_7c7538289bdb((Long)xorValue10, this.data);
      }
   }

   // Readable facade preserves dispatch through the legacy virtual entry.
   public void applyRandomRotation(long var1) {
      method_8a7243aa1bdb(var1);
   }

   public boolean isRotationEvent(PacketEvent packetEvent, long var2) {
      long var8 = var2;
      var8 = a ^ var8;
      if (!(packetEvent instanceof PacketPlayReceiveEvent)) {
         return false;
      }

      PacketPlayReceiveEvent packetPlayReceiveEvent = (PacketPlayReceiveEvent)packetEvent;
      Client packetType = packetPlayReceiveEvent.getPacketType();
      Client client = Client.PLAYER_ROTATION;
      if (var8 >= 0L) {
         if (packetType == Client.PLAYER_ROTATION) {
            return true;
         }

         packetType = packetPlayReceiveEvent.getPacketType();
         client = Client.PLAYER_POSITION_AND_ROTATION;
      }

      return packetType == client;
   }

   public boolean method_8815c52b06f4(long var1, PacketEvent packetEvent) {
      return (packetEvent instanceof PacketPlayReceiveEvent) && (((PacketPlayReceiveEvent)packetEvent).getPacketType() == Client.INTERACT_ENTITY);
   }

   // Readable facade preserves dispatch through the legacy virtual entry.
   public boolean isInteractEntityEvent(long var1, PacketEvent packetEvent) {
      return method_8815c52b06f4(var1, packetEvent);
   }

   public boolean method_e212465aa809(PacketEvent packetEvent, long var2) {
      long var8 = var2;
      var8 = a ^ var8;

      if (!(packetEvent instanceof PacketPlayReceiveEvent)) {
         return false;
      }

      PacketPlayReceiveEvent packetPlayReceiveEvent = (PacketPlayReceiveEvent)packetEvent;
      Client packetType = packetPlayReceiveEvent.getPacketType();
      Client client = Client.PLAYER_FLYING;
      if (var8 >= 0L) {
         if (packetType == Client.PLAYER_FLYING) {
            return true;
         }

         packetType = packetPlayReceiveEvent.getPacketType();
         client = Client.PLAYER_POSITION;
      }

      if (var8 >= 0L) {
         if (packetType == client) {
            return true;
         }

         packetType = packetPlayReceiveEvent.getPacketType();
         client = Client.PLAYER_ROTATION;
      }

      return packetType == client ? true : packetPlayReceiveEvent.getPacketType() == Client.PLAYER_POSITION_AND_ROTATION;
   }

   // Readable facade preserves dispatch through the legacy virtual entry.
   public boolean isMovementEvent(PacketEvent packetEvent, long var2) {
      return method_e212465aa809(packetEvent, var2);
   }

   public boolean method_312a4a6e2099(long var1, PacketEvent packetEvent) {
      return (packetEvent instanceof PacketPlayReceiveEvent) && (((PacketPlayReceiveEvent)packetEvent).getPacketType() == Client.PLAYER_BLOCK_PLACEMENT);
   }

   // Readable facade preserves dispatch through the legacy virtual entry.
   public boolean isBlockPlacementEvent(long var1, PacketEvent packetEvent) {
      return method_312a4a6e2099(var1, packetEvent);
   }

   public boolean method_82a5bfdfb18d(long var1, PacketEvent packetEvent) {
      return (packetEvent instanceof PacketPlayReceiveEvent) && (((PacketPlayReceiveEvent)packetEvent).getPacketType() == Client.USE_ITEM);
   }

   // Readable facade preserves dispatch through the legacy virtual entry.
   public boolean isUseItemEvent(long var1, PacketEvent packetEvent) {
      return method_82a5bfdfb18d(var1, packetEvent);
   }

   public boolean method_51ebbc1b29b8(long var1, PacketEvent packetEvent) {
      long var9 = var1;

      var9 = a ^ var9;
      if (!(packetEvent instanceof PacketPlayReceiveEvent)) {
         return false;
      }

      PacketPlayReceiveEvent packetPlayReceiveEvent = (PacketPlayReceiveEvent)packetEvent;
      Client packetType = packetPlayReceiveEvent.getPacketType();
      Client client = Client.PLAYER_POSITION;
      if (var9 >= 0L) {
         if (packetType == Client.PLAYER_POSITION) {
            return true;
         }

         packetType = packetPlayReceiveEvent.getPacketType();
         client = Client.PLAYER_POSITION_AND_ROTATION;
      }

      return packetType == client;
   }

   // Readable facade preserves dispatch through the legacy virtual entry.
   public boolean isPositionEvent(long var1, PacketEvent packetEvent) {
      return method_51ebbc1b29b8(var1, packetEvent);
   }

   public boolean method_825de05f7bed(PacketEvent packetEvent, long var2) {
      return (packetEvent instanceof PacketPlayReceiveEvent) && (((PacketPlayReceiveEvent)packetEvent).getPacketType() == Client.ANIMATION);
   }

   // Readable facade preserves dispatch through the legacy virtual entry.
   public boolean isAnimationEvent(PacketEvent packetEvent, long var2) {
      return method_825de05f7bed(packetEvent, var2);
   }

   public boolean method_af4956152ae2(PacketEvent packetEvent, long var2) {
      return (packetEvent instanceof PacketPlayReceiveEvent) && (((PacketPlayReceiveEvent)packetEvent).getPacketType() == Client.VEHICLE_MOVE);
   }

   // Readable facade preserves dispatch through the legacy virtual entry.
   public boolean isVehicleMoveEvent(PacketEvent packetEvent, long var2) {
      return method_af4956152ae2(packetEvent, var2);
   }

   public boolean method_7ce9b3728a5a(long var1, PacketEvent packetEvent) {
      return (packetEvent instanceof PacketPlayReceiveEvent) && (((PacketPlayReceiveEvent)packetEvent).getPacketType() == Client.ENTITY_ACTION);
   }

   // Readable facade preserves dispatch through the legacy virtual entry.
   public boolean isEntityActionEvent(long var1, PacketEvent packetEvent) {
      return method_7ce9b3728a5a(var1, packetEvent);
   }

   public boolean method_e10218415f2e(long var1, PacketEvent packetEvent) {
      return (packetEvent instanceof PacketPlayReceiveEvent) && (((PacketPlayReceiveEvent)packetEvent).getPacketType() == Client.PLAYER_DIGGING);
   }

   // Readable facade preserves dispatch through the legacy virtual entry.
   public boolean isDiggingEvent(long var1, PacketEvent packetEvent) {
      return method_e10218415f2e(var1, packetEvent);
   }

   public boolean method_6045cbf0a05a(PacketEvent packetEvent, long var2) {
      return (packetEvent instanceof PacketPlayReceiveEvent) && (((PacketPlayReceiveEvent)packetEvent).getPacketType() == Client.PLAYER_ABILITIES);
   }

   // Readable facade preserves dispatch through the legacy virtual entry.
   public boolean isPlayerAbilitiesEvent(PacketEvent packetEvent, long var2) {
      return method_6045cbf0a05a(packetEvent, var2);
   }

   public boolean method_4bd3d2e297f0(PacketEvent packetEvent, long var2) {
      return (packetEvent instanceof PacketPlayReceiveEvent) && (((PacketPlayReceiveEvent)packetEvent).getPacketType() == Client.STEER_VEHICLE);
   }

   // Readable facade preserves dispatch through the legacy virtual entry.
   public boolean isSteerVehicleEvent(PacketEvent packetEvent, long var2) {
      return method_4bd3d2e297f0(packetEvent, var2);
   }

   public boolean method_afaed3ece28f(PacketEvent packetEvent, long var2) {
      return (packetEvent instanceof PacketPlayReceiveEvent) && (((PacketPlayReceiveEvent)packetEvent).getPacketType() == Client.CLIENT_STATUS);
   }

   // Readable facade preserves dispatch through the legacy virtual entry.
   public boolean isClientStatusEvent(PacketEvent packetEvent, long var2) {
      return method_afaed3ece28f(packetEvent, var2);
   }

   // Retain the two-argument entry point; its key never affected the result.
   public boolean method_124233772c92(long unusedKey, PacketEvent event) {
      return isHeldItemChangeEvent(event);
   }

   // Readable facade preserves dispatch through the legacy virtual entry.
   public boolean isHeldItemChangeEvent(long unusedKey, PacketEvent event) {
      return method_124233772c92(unusedKey, event);
   }

   public boolean isHeldItemChangeEvent(PacketEvent event) {
      return event instanceof PacketPlayReceiveEvent
      && ((PacketPlayReceiveEvent) event).getPacketType() == Client.HELD_ITEM_CHANGE;
   }

   public boolean method_87a8fe88cd22(PacketEvent packetEvent, long var2) {
      return (packetEvent instanceof PacketPlayReceiveEvent) && (((PacketPlayReceiveEvent)packetEvent).getPacketType() == Client.KEEP_ALIVE);
   }

   // Readable facade preserves dispatch through the legacy virtual entry.
   public boolean isKeepAliveEvent(PacketEvent packetEvent, long var2) {
      return method_87a8fe88cd22(packetEvent, var2);
   }

   public boolean method_43036f9cf215(long var1, PacketEvent packetEvent) {
      return (packetEvent instanceof PacketPlayReceiveEvent) && (((PacketPlayReceiveEvent)packetEvent).getPacketType() == Client.CLICK_WINDOW);
   }

   // Readable facade preserves dispatch through the legacy virtual entry.
   public boolean isClickWindowEvent(long var1, PacketEvent packetEvent) {
      return method_43036f9cf215(var1, packetEvent);
   }

   public boolean method_80d0cfc559d8(PacketEvent packetEvent, long var2) {
      return (packetEvent instanceof PacketPlayReceiveEvent) && (((PacketPlayReceiveEvent)packetEvent).getPacketType() == Client.SPECTATE);
   }

   // Readable facade preserves dispatch through the legacy virtual entry.
   public boolean isSpectateEvent(PacketEvent packetEvent, long var2) {
      return method_80d0cfc559d8(packetEvent, var2);
   }

   public boolean method_4dc680e5a99b(PacketEvent packetEvent, long var2) {
      return (packetEvent instanceof PacketPlaySendEvent) && (((PacketPlaySendEvent)packetEvent).getPacketType() == Server.PLAYER_POSITION_AND_LOOK);
   }

   // Readable facade preserves dispatch through the legacy virtual entry.
   public boolean isServerPositionEvent(PacketEvent packetEvent, long var2) {
      return method_4dc680e5a99b(packetEvent, var2);
   }

   public boolean method_21666567f522(PacketEvent packetEvent, long var2) {
      return (packetEvent instanceof PacketPlayReceiveEvent) && (((PacketPlayReceiveEvent)packetEvent).getPacketType() == Client.CLIENT_TICK_END);
   }

   // Readable facade preserves dispatch through the legacy virtual entry.
   public boolean isClientTickEndEvent(PacketEvent packetEvent, long var2) {
      return method_21666567f522(packetEvent, var2);
   }

   public abstract void handleBukkitEvent(long var1, Event event2);

   public PlayerData getDataPacked() {
      return this.data;
   }

   @Override
   public double getBuffer() {
      return this.buffer;
   }

   public String getCheckKeyPacked() {
      return this.checkKey;
   }

   public double getMAX_BUFFERPacked() {
      return this.MAX_BUFFER;
   }

   public double getBufferDecayPacked() {
      return this.bufferDecay;
   }

   public double getBufferMultiplePacked() {
      return this.bufferMultiple;
   }

   @Override
   public void setVl(int vl3) {
      this.vl = vl3;
   }

   @Override
   public void setBuffer(double buffer2) {
      this.buffer = buffer2;
   }

   public static void setControlSentinel(boolean var0) {
      Vulcan_G = var0;
   }

   // Legacy entry retained for reflective and external callers.
   public static void method_59e3d9c28669(boolean var0) {
      setControlSentinel(var0);
   }

   public static boolean getControlSentinel() {
      return Vulcan_G;
   }

   // Legacy entry retained for reflective and external callers.
   public static boolean method_63ceb5462310() {
      return getControlSentinel();
   }

   public static boolean getFallbackControlState() {
      return false;
   }

   // Legacy entry retained for reflective and external callers.
   public static boolean method_d2bf23de4066() {
      return getFallbackControlState();
   }

   private static RuntimeException b(RuntimeException runtimeException) {
      return runtimeException;
   }
}
