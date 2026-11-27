package me.frep.vulcan.spigot.event;
import me.frep.vulcan.spigot.PermutedKeyState;
import me.frep.vulcan.spigot.Vulcan;

import java.lang.invoke.MethodHandles;
import me.frep.vulcan.spigot.data.PlayerData;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityResurrectEvent;

public class EventProcessor1_11 implements Listener {
   private static final long a = PermutedKeyState.createTransform(-5579028157728997849L, -3531561223304070345L, MethodHandles.lookup().lookupClass()).advanceAndExtract(216218058423916L);

   @EventHandler(ignoreCancelled = true)
   public void onResurrect(EntityResurrectEvent entityResurrectEvent) { if (!(entityResurrectEvent.getEntity() instanceof Player)) { return; }

      Player player = (Player)entityResurrectEvent.getEntity();

      PlayerData playerData = Vulcan.INSTANCE.getPlayerDataManager().getPlayerData((org.bukkit.entity.Player)(player));
      if (playerData == null) {
         return;
      }

      playerData.getActionProcessor().handleResurrect();
   }

   private static RuntimeException a(RuntimeException runtimeException) {
      return runtimeException;
   }
}
