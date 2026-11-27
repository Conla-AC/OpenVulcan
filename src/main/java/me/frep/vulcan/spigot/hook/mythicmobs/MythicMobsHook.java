package me.frep.vulcan.spigot.hook.mythicmobs;
import me.frep.vulcan.spigot.PermutedKeyState;
import me.frep.vulcan.spigot.Vulcan;

import java.lang.invoke.MethodHandles;
import me.frep.vulcan.spigot.data.manager.PlayerDataManager;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDamageByEntityEvent;

public class MythicMobsHook implements Listener {
   private static boolean Vulcan_i;
   private static final long a = PermutedKeyState.createTransform(3958712704471108450L, -2547800120354068635L, MethodHandles.lookup().lookupClass()).advanceAndExtract(187407233921955L);

   @EventHandler
   public void onDamage(EntityDamageByEntityEvent entityDamageByEntityEvent) { if (!(entityDamageByEntityEvent.getEntity() instanceof Player)) { return; }

      Player player = (Player)entityDamageByEntityEvent.getEntity();
      PlayerDataManager playerDataManager = Vulcan.INSTANCE.getPlayerDataManager();

      if ((playerDataManager.getPlayerData((org.bukkit.entity.Player)(player)) != null)
         && Vulcan.INSTANCE.isMythicMobsLatest()) {
      }
   }

   public static void setMythicMobsHookControlState(boolean var0) {
      Vulcan_i = var0;
   }

   // Legacy entry retained for reflective and external callers.
   public static void method_ab118c0a794e(boolean var0) {
      setMythicMobsHookControlState(var0);
   }

   public static boolean getMythicMobsHookControlState() {
      return Vulcan_i;
   }

   // Legacy entry retained for reflective and external callers.
   public static boolean method_5b238df1eeed() {
      return getMythicMobsHookControlState();
   }

   public static boolean method_cfe6d6fc3fe8() {
      return true;
   }

   private static RuntimeException a(RuntimeException runtimeException) {
      return runtimeException;
   }
}
