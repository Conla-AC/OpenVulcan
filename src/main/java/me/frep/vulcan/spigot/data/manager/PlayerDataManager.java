package me.frep.vulcan.spigot.data.manager;

import com.github.retrooper.packetevents.protocol.player.User;
import java.lang.invoke.MethodHandles;
import java.util.Collection;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import me.frep.vulcan.spigot.PermutedKeyState;
import me.frep.vulcan.spigot.data.PlayerData;
import org.bukkit.entity.Player;

public final class PlayerDataManager {
   private final Map<UUID, PlayerData> playerDataMap = new ConcurrentHashMap<>();
   private static String Vulcan_K;
   private static final long a = PermutedKeyState.createTransform(-576408030574765918L, 123288466990357875L, MethodHandles.lookup().lookupClass()).advanceAndExtract(123571831987564L);

   public PlayerData method_d7a95dd01fdb(Player player2) {
      return (PlayerData)this.playerDataMap.get(player2.getUniqueId());
   }

   // Readable facade preserves dispatch through the legacy virtual entry.
   public PlayerData getPlayerData(Player player2) {
      return method_d7a95dd01fdb(player2);
   }

   public PlayerData getPlayerData(User user) {
      return (PlayerData)this.playerDataMap.get(user.getUUID());
   }

   public void add(User user, long var2) {
      long var8 = var2;
      var8 = a ^ var8;

      this.playerDataMap.put(user.getUUID(), new PlayerData(user));
   }

   public void method_1fabb6a47957(UUID uuid) {
      this.playerDataMap.remove(uuid);
   }

   // Readable facade preserves dispatch through the legacy virtual entry.
   public void removePlayerData(UUID uuid) {
      method_1fabb6a47957(uuid);
   }

   public void remove(User user, long var2) {
      long var9 = var2;
      var9 = a ^ var9;

      this.playerDataMap.remove(user.getUUID());
   }

   public Collection getAllData() {
      return this.playerDataMap.values();
   }

   public static void setPlayerDataManagerControlState(String var0) {
      Vulcan_K = var0;
   }

   // Legacy entry retained for reflective and external callers.
   public static void method_a75af5d06640(String var0) {
      setPlayerDataManagerControlState(var0);
   }

   public static String getPlayerDataManagerControlState() {
      return Vulcan_K;
   }

   // Legacy entry retained for reflective and external callers.
   public static String method_9ab606573cec() {
      return getPlayerDataManagerControlState();
   }

   private static RuntimeException a(RuntimeException runtimeException) {
      return runtimeException;
   }
}
