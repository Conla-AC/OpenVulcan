package me.frep.vulcan.spigot.event;
import me.frep.vulcan.spigot.PermutedKeyState;
import me.frep.vulcan.spigot.Vulcan;

import java.lang.invoke.MethodHandles;
import me.frep.vulcan.spigot.data.PlayerData;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerRiptideEvent;

public class EventProcessor1_13 implements Listener {
   private static final long a = PermutedKeyState.createTransform(6671922966494151036L, -8262956140318811057L, MethodHandles.lookup().lookupClass()).advanceAndExtract(124469892606500L);

   @EventHandler(priority = EventPriority.MONITOR)
   public void onRiptide(PlayerRiptideEvent playerRiptideEvent) {
      Player player2 = playerRiptideEvent.getPlayer();

      PlayerData playerData = Vulcan.INSTANCE.getPlayerDataManager().getPlayerData((org.bukkit.entity.Player)(player2));
      if (playerData != null) {
         playerData.getPositionProcessor().setSinceRiptideTicks((Integer)0);
      }
   }

   private static RuntimeException a(RuntimeException runtimeException) {
      return runtimeException;
   }
}
