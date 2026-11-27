package me.frep.vulcan.spigot;

import com.github.retrooper.packetevents.event.PacketListener;
import com.github.retrooper.packetevents.event.PacketReceiveEvent;
import com.github.retrooper.packetevents.event.PacketSendEvent;
import com.github.retrooper.packetevents.event.UserConnectEvent;
import com.github.retrooper.packetevents.event.UserDisconnectEvent;
import com.github.retrooper.packetevents.protocol.ConnectionState;
import com.github.retrooper.packetevents.protocol.packettype.PacketType.Configuration.Client;
import com.github.retrooper.packetevents.protocol.packettype.PacketType.Play.Server;
import com.github.retrooper.packetevents.wrapper.configuration.client.WrapperConfigClientPluginMessage;
import com.github.retrooper.packetevents.wrapper.play.client.WrapperPlayClientPluginMessage;
import java.util.UUID;
import me.frep.vulcan.spigot.config.Config;
import me.frep.vulcan.spigot.data.PlayerData;
import org.geysermc.floodgate.api.FloodgateApi;
import me.frep.vulcan.spigot.util.LogUtil;
import me.frep.vulcan.spigot.util.ServerUtil;

public class VulcanPacketListener implements PacketListener {
   private static int Vulcan_P = 101;
   private static final long a = 12593745811056L;

   @Override
   public void onPacketReceive(PacketReceiveEvent packetReceiveEvent) {
      long var4 = 0x2C581D911D26L;
      long var6 = 0x585528A49EB8L;
      if (packetReceiveEvent.getPacketType() == Client.PLUGIN_MESSAGE) {
         WrapperConfigClientPluginMessage wrapperConfigClientPluginMessage = new WrapperConfigClientPluginMessage(packetReceiveEvent);

         this.method_f114ca03df2e(wrapperConfigClientPluginMessage.getChannelName(), wrapperConfigClientPluginMessage.getData(), (Long)var6, packetReceiveEvent.getUser().getUUID());
      }

      if (((((!(packetReceiveEvent.getPacketType() instanceof com.github.retrooper.packetevents.protocol.packettype.PacketType.Play.Client) || (packetReceiveEvent.getUser() == null || packetReceiveEvent.getUser().getUUID() == null)) || ((Config.IGNORE_FLOODGATE && Vulcan.INSTANCE.isFloodgate2()) && FloodgateApi.getInstance().isFloodgatePlayer(packetReceiveEvent.getUser().getUUID()))) || (Config.IGNORE_GEYSER_UUIDS && packetReceiveEvent.getUser().getUUID().toString().startsWith("00000"))) || (Config.IGNORE_GEYSER_PREFIXES && packetReceiveEvent.getUser().getName().startsWith(Config.IGNORE_GEYSER_PREFIX)))) { return; }

      PlayerData playerData = Vulcan.INSTANCE.getPlayerDataManager().getPlayerData(packetReceiveEvent.getUser());
      if (playerData == null) {
         packetReceiveEvent.getUser().closeConnection();
      } else {
         if (packetReceiveEvent.getPacketType() == com.github.retrooper.packetevents.protocol.packettype.PacketType.Play.Client.PLUGIN_MESSAGE) {
            WrapperPlayClientPluginMessage wrapperPlayClientPluginMessage = new WrapperPlayClientPluginMessage(packetReceiveEvent);

            this.method_f114ca03df2e(wrapperPlayClientPluginMessage.getChannelName(), wrapperPlayClientPluginMessage.getData(), (Long)var6, packetReceiveEvent.getUser().getUUID());
         }

         if (playerData.getPlayer() == null && packetReceiveEvent.getPlayer() != null) {
            playerData.setPlayer(packetReceiveEvent.getPlayer());
         }

         Vulcan.INSTANCE.getReceivingPacketProcessor().handle(playerData, (Long)var4, packetReceiveEvent);
      }
   }

   private void method_f114ca03df2e(String var1, byte[] byteArray, long var3, UUID uuid) {
      long var13 = var3;

      var13 = a ^ var13;
      long xorValue = var13 ^ 115328598272622L;

      String var10001;
      if (ServerUtil.isHigherThan1_13()) {
         var10001 = "minecraft:brand";
      } else {
         var10001 = " MC|Brand";
      }

      if (var1.equals(var10001)) {
         try {
            final java.lang.String var20Arg0 = new String(byteArray, "UTF-8").substring(1);
            final java.lang.Long var20Arg1 = xorValue;
            String var17 = LogUtil.capitalize(var20Arg0, var20Arg1).replace(" (Velocity)", "");
            Vulcan.INSTANCE.method_e7847aa0a26f().put(uuid, var17);
         } catch (Exception exception) {
         }
      }
   }

   @Override
   public void onPacketSend(PacketSendEvent packetSendEvent) { if (((((packetSendEvent.getPacketType() == Server.SYSTEM_CHAT_MESSAGE || (packetSendEvent.getUser() == null || packetSendEvent.getUser().getUUID() == null)) || ((Config.IGNORE_FLOODGATE && Vulcan.INSTANCE.isFloodgate2()) && FloodgateApi.getInstance().isFloodgatePlayer(packetSendEvent.getUser().getUUID()))) || (Config.IGNORE_GEYSER_UUIDS && packetSendEvent.getUser().getUUID().toString().startsWith("00000"))) || (Config.IGNORE_GEYSER_PREFIXES && packetSendEvent.getUser().getName().startsWith(Config.IGNORE_GEYSER_PREFIX)))) { return; }

      if (packetSendEvent.getPacketType() == com.github.retrooper.packetevents.protocol.packettype.PacketType.Login.Server.LOGIN_SUCCESS) {
         packetSendEvent.getTasksAfterSend().add(((java.lang.Runnable) (() -> {
               long var3 = 0x4983E30C3EAL;

               Vulcan.INSTANCE.getUnresolvedManager().handle((Long)var3, packetSendEvent.getUser());
         })));
      }

      if (!(packetSendEvent.getPacketType() instanceof Server)) { return; }

      PlayerData playerData = Vulcan.INSTANCE.getPlayerDataManager().getPlayerData(packetSendEvent.getUser());
      if (playerData == null) {
         packetSendEvent.getUser().closeConnection();
      } else {
         if (playerData.getPlayer() == null && packetSendEvent.getPlayer() != null) {
            playerData.setPlayer(packetSendEvent.getPlayer());
         }

         Vulcan.INSTANCE.getSendingPacketProcessor().handle(playerData, packetSendEvent);
      }
   }

   @Override
   public void onUserDisconnect(UserDisconnectEvent userDisconnectEvent) {
      if (userDisconnectEvent.getUser() != null && userDisconnectEvent.getUser().getUUID() != null) {
         Vulcan.INSTANCE.getPlayerDataManager().removePlayerData((java.util.UUID)(userDisconnectEvent.getUser().getUUID()));
      }
   }

   @Override
   public void onUserConnect(UserConnectEvent userConnectEvent) {
      if (userConnectEvent.getUser().getConnectionState() == ConnectionState.PLAY) {
         userConnectEvent.setCancelled(true);
      }
   }

   public static void setVulcanPacketListenerControlState(int var0) {
      Vulcan_P = var0;
   }

   // Legacy entry retained for reflective and external callers.
   public static void method_c5c503196f67(int var0) {
      setVulcanPacketListenerControlState(var0);
   }

   public static int getVulcanPacketListenerControlState() {
      return Vulcan_P;
   }

   // Legacy entry retained for reflective and external callers.
   public static int method_6b3f3421c1a0() {
      return getVulcanPacketListenerControlState();
   }

   public static int method_1eeb18ec93f8() {
      return 0;
   }

   private static Exception a(Exception exception2) {
      return exception2;
   }
}
