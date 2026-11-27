package me.frep.vulcan.spigot.check.impl.combat.killaura;

import com.github.retrooper.packetevents.event.PacketEvent;
import com.github.retrooper.packetevents.wrapper.play.client.WrapperPlayClientInteractEntity;
import com.github.retrooper.packetevents.wrapper.play.client.WrapperPlayClientInteractEntity.InteractAction;
import com.google.common.collect.Lists;
import java.util.Collections;
import java.util.List;
import me.frep.vulcan.spigot.check.AbstractCheck;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.data.PlayerData;
import me.frep.vulcan.spigot.exempt.type.ExemptType;
import org.bukkit.event.Event;

@CheckInfo(name = "Kill Aura", type = 'K', complexType = "Pattern", description = "Attack pattern.")
public class KillAuraK extends AbstractCheck {
   private final List<Long> samples = Lists.newArrayList();
   private long lastAttack;
   private static final String b = "range=";

   public KillAuraK(PlayerData playerData) {
      super(playerData);
   }

   @Override
   public void handlePacket(PacketEvent packetEvent, long xorInput) {
      long xorValue = xorInput ^ 117490626550657L;
      long xorValue2 = xorInput ^ 18843062298534L;
      long xorValue3 = xorInput ^ 40146742852912L;
      KillAuraL.getKillAuraLControlState();

      if (!(this.isInteractEntityEvent((Long)xorValue2, packetEvent))
         || this.data.getUseEntityWrapper().getAction() != InteractAction.ATTACK
         || this.isAnyExempt((Long)xorValue, new ExemptType[]{ExemptType.FAST})) { return; }

      long var19 = System.currentTimeMillis() - this.lastAttack;
      this.samples.add(var19);
      if (this.samples.size() == 10) {
         Collections.sort(this.samples);
         long var21 = (Long)this.samples.get(this.samples.size() - 1) - (Long)this.samples.get(0);
         if (var21 >= 50L) {
            this.decayBuffer();
         } else { if (this.increaseBuffer() > this.MAX_BUFFER) {
               this.fail((Long)xorValue3, ("range=" + var21));
            } }

         this.samples.clear();
      }

      this.lastAttack = System.currentTimeMillis();
   }

   @Override
   public void handleBukkitEvent(long var1, Event event2) {
   }

   private static RuntimeException a(RuntimeException runtimeException) {
      return runtimeException;
   }
}
