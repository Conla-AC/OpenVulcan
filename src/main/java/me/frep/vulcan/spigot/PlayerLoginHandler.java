package me.frep.vulcan.spigot;

import com.github.retrooper.packetevents.protocol.player.User;
import me.frep.vulcan.spigot.Vulcan;
import me.frep.vulcan.spigot.check.manager.CheckManager;
import me.frep.vulcan.spigot.config.Config;
import me.frep.vulcan.spigot.data.PlayerData;
import me.frep.vulcan.spigot.packet.processor.SendingPacketProcessor;
import org.geysermc.floodgate.FloodgateAPI;
import org.geysermc.floodgate.api.FloodgateApi;

public class PlayerLoginHandler {
   private static final long a = 130603209337648L;
   private static final String b = "00000";

   public void handle(long var1, User user) {
      long var9 = var1;

      var9 = a ^ var9;
      long xorValue = var9 ^ 111632582247233L;
      long xorValue2 = var9 ^ 37873215989350L;
      int[] intArray = SendingPacketProcessor.getSendingPacketProcessorControlState();
      if (intArray != null) {
         if (Config.Vulcan_QX) {
            boolean var10000 = Config.IGNORE_FLOODGATE;

            if (Config.IGNORE_FLOODGATE) {
               var10000 = Vulcan.INSTANCE.isFloodgate1();
               if (var10000) {
                  var10000 = FloodgateAPI.isBedrockPlayer(user.getUUID());
                  if (var10000) {
                     return;
                  }
               }
            }
            var10000 = Config.IGNORE_FLOODGATE;

            if (var10000) {
               var10000 = Vulcan.INSTANCE.isFloodgate2();
               if (var10000) {
                  var10000 = FloodgateApi.getInstance().isFloodgatePlayer(user.getUUID());
                  if (var10000) {
                     return;
                  }
               }
            }
            var10000 = Config.IGNORE_GEYSER_UUIDS;

            if (var10000) {
               var10000 = user.getUUID().toString().startsWith("00000");
               if (var10000) {
                  return;
               }
            }
            var10000 = Config.IGNORE_GEYSER_PREFIXES;

            if (var10000) {
               var10000 = user.getName().startsWith(Config.IGNORE_GEYSER_PREFIX);
               if (var10000) {
                  return;
               }
            }
         }

         Vulcan.INSTANCE.getPlayerDataManager().add(user, (Long)xorValue);
      }

      PlayerData playerData = Vulcan.INSTANCE.getPlayerDataManager().getPlayerData(user);

      if (intArray != null) {
         if (playerData == null) {
            return;
         }

         playerData.setUsername(user.getName());

         playerData.setEntityId((Integer)user.getEntityId());

         playerData.setUUID(user.getUUID());

         playerData.setClientVersion(user.getClientVersion());
      }

      final java.lang.Long var23Arg1 = xorValue2;

      playerData.setChecks(CheckManager.loadChecks(playerData, var23Arg1));
   }

   private static RuntimeException a(RuntimeException runtimeException) {
      return runtimeException;
   }
}
