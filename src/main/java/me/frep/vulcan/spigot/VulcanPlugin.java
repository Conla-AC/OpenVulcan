package me.frep.vulcan.spigot;

import org.bukkit.plugin.java.JavaPlugin;

public final class VulcanPlugin extends JavaPlugin {
   @Override
   public void onEnable() {
      Vulcan.INSTANCE.enable(this);
   }

   @Override
   public void onDisable() {
      Vulcan.INSTANCE.disable(this);
   }
}
