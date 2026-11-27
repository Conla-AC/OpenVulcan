package me.frep.vulcan.spigot.hook.mcmmo;
import me.frep.vulcan.spigot.PermutedKeyState;
import me.frep.vulcan.spigot.Vulcan;

import com.gmail.nossr50.datatypes.skills.SuperAbilityType;
import com.gmail.nossr50.events.skills.abilities.McMMOPlayerAbilityActivateEvent;
import com.gmail.nossr50.events.skills.abilities.McMMOPlayerAbilityDeactivateEvent;
import java.lang.invoke.MethodHandles;
import me.frep.vulcan.spigot.check.AbstractCheck;
import me.frep.vulcan.spigot.data.PlayerData;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import me.frep.vulcan.spigot.data.processor.ActionProcessor;

public class McMMOHook implements Listener {
   private static AbstractCheck[] Vulcan_t;
   private static final long a = PermutedKeyState.createTransform(2137546261043666098L, -1595863097971282768L, MethodHandles.lookup().lookupClass()).advanceAndExtract(181806394049120L);

   @EventHandler
   public void onActivate(McMMOPlayerAbilityActivateEvent mcMMOPlayerAbilityActivateEvent) {
      Player player = mcMMOPlayerAbilityActivateEvent.getPlayer();

      PlayerData playerData = Vulcan.INSTANCE.getPlayerDataManager().getPlayerData((org.bukkit.entity.Player)(player));
      if ((playerData == null || mcMMOPlayerAbilityActivateEvent.getAbility() != SuperAbilityType.BERSERK)) { return; }

      ActionProcessor actionProcessor = playerData.getActionProcessor();

      actionProcessor.setBerserking((Boolean)true);
   }

   @EventHandler
   public void onDeactivate(McMMOPlayerAbilityDeactivateEvent mcMMOPlayerAbilityDeactivateEvent) {
      Player player = mcMMOPlayerAbilityDeactivateEvent.getPlayer();

      PlayerData playerData = Vulcan.INSTANCE.getPlayerDataManager().getPlayerData((org.bukkit.entity.Player)(player));
      if ((playerData == null || mcMMOPlayerAbilityDeactivateEvent.getAbility() != SuperAbilityType.BERSERK)) { return; }

      ActionProcessor actionProcessor = playerData.getActionProcessor();

      actionProcessor.setBerserking((Boolean)false);
   }

   public static void setMcMMOHookControlState(AbstractCheck[] abstractCheckArray) {
      Vulcan_t = abstractCheckArray;
   }

   // Legacy entry retained for reflective and external callers.
   public static void method_9cbad1e13093(AbstractCheck[] abstractCheckArray) {
      setMcMMOHookControlState(abstractCheckArray);
   }

   public static AbstractCheck[] getMcMMOHookControlState() {
      return Vulcan_t;
   }

   // Legacy entry retained for reflective and external callers.
   public static AbstractCheck[] method_d5df370c6a7b() {
      return getMcMMOHookControlState();
   }

   private static RuntimeException a(RuntimeException runtimeException) {
      return runtimeException;
   }
}
