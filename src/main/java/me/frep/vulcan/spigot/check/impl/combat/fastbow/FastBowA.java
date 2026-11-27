package me.frep.vulcan.spigot.check.impl.combat.fastbow;

import com.github.retrooper.packetevents.event.PacketEvent;
import me.frep.vulcan.spigot.util.ServerUtil;
import me.frep.vulcan.spigot.check.AbstractCheck;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.data.PlayerData;
import me.frep.vulcan.spigot.exempt.type.ExemptType;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.entity.Arrow;
import org.bukkit.event.Event;
import org.bukkit.event.entity.ProjectileLaunchEvent;

@CheckInfo(name = "Fast Bow", type = 'A', complexType = "Limit", description = "Shooting a bow too quickly")
public class FastBowA extends AbstractCheck {
   private long lastShot;
   private static AbstractCheck[] Vulcan_z = new AbstractCheck[2];

   public FastBowA(PlayerData playerData) {
      super(playerData);
   }

   @Override
   public void handlePacket(PacketEvent packetEvent, long var2) {
   }

   @Override
   public void handleBukkitEvent(long xorInput, Event event2) {
      long xorValue = xorInput ^ 121939903802382L;
      long xorValue2 = xorInput ^ 36006186289855L;
      getFastBowAControlState();
      if (!(event2 instanceof ProjectileLaunchEvent)) { return; }

      ProjectileLaunchEvent projectileLaunchEvent = (ProjectileLaunchEvent)event2;
      if (!(projectileLaunchEvent.getEntity() instanceof Arrow) || this.data.getPlayer() == null) { return; }

      Arrow arrow = (Arrow)projectileLaunchEvent.getEntity();
      boolean var39 = (this.data.getPlayer().getItemInHand().getType().toString().contains("CROSS")) || ((ServerUtil.isHigherThan1_9()) && ((this.data.getPlayer().getInventory().getItemInOffHand().getType().toString().contains("CROSS"))));

      boolean var18 = var39;
      boolean var42 = (this.data.getPlayer().getItemInHand().getType().toString().contains("BOW")) || ((ServerUtil.isHigherThan1_9()) && ((this.data.getPlayer().getInventory().getItemInOffHand().getType().toString().contains("BOW"))));

      boolean var19 = var42;

      if (ServerUtil.isHigherThan1_14()
         && (this.data.getPlayer().getInventory().getItemInMainHand().getEnchantmentLevel(Enchantment.MULTISHOT) > 0
         || this.data.getPlayer().getInventory().getItemInOffHand().getEnchantmentLevel(Enchantment.MULTISHOT) > 0)
         || (!(arrow.getVelocity().length() > 2.0) || var18) || !(var19)) {
         return;
      }

      long var20 = System.currentTimeMillis() - this.lastShot;

      boolean var22 = this.isAnyExempt((Long)xorValue, new ExemptType[]{ExemptType.FAST, ExemptType.ELYTRA, ExemptType.GLIDING});
      if ((!(var20 < 750L) || var22)) {
         this.decayBuffer();
      } else { if (this.increaseBuffer() > this.MAX_BUFFER) {
            this.fail((Long)xorValue2, ("length=" + arrow.getVelocity().length() + " delay=" + var20));
         } }

      this.lastShot = System.currentTimeMillis();
   }

   public static void setFastBowAControlState(AbstractCheck[] abstractCheckArray) {
      Vulcan_z = abstractCheckArray;
   }

   // Legacy entry retained for reflective and external callers.
   public static void method_906ce76f1848(AbstractCheck[] abstractCheckArray) {
      setFastBowAControlState(abstractCheckArray);
   }

   public static AbstractCheck[] getFastBowAControlState() {
      return Vulcan_z;
   }

   // Legacy entry retained for reflective and external callers.
   public static AbstractCheck[] method_3c7467af5a3a() {
      return getFastBowAControlState();
   }

   private static RuntimeException a(RuntimeException runtimeException) {
      return runtimeException;
   }
}
