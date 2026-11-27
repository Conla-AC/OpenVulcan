package me.frep.vulcan.spigot.check.impl.combat.autoblock;

import com.github.retrooper.packetevents.event.PacketEvent;
import com.github.retrooper.packetevents.wrapper.play.client.WrapperPlayClientInteractEntity;
import com.github.retrooper.packetevents.wrapper.play.client.WrapperPlayClientInteractEntity.InteractAction;
import me.frep.vulcan.spigot.check.AbstractCheck;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.data.PlayerData;
import me.frep.vulcan.spigot.exempt.type.ExemptType;
import org.bukkit.event.Event;

@CheckInfo(name = "Auto Block", type = 'D', complexType = "Order", description = "Invalid attack order.")
public class AutoBlockD extends AbstractCheck {
   private boolean interacting;
   private boolean attacking;
   private static int[] Vulcan_n;
   private static final String[] b;

   public AutoBlockD(PlayerData playerData) {
      super(playerData);
   }

   @Override
   public void handlePacket(PacketEvent packetEvent, long xorInput) {
      long xorValue = xorInput ^ 117490626550657L;
      long xorValue2 = xorInput ^ 111015475079261L;
      long xorValue3 = xorInput ^ 18843062298534L;
      long xorValue4 = xorInput ^ 40146742852912L;
      long xorValue5 = xorInput ^ 5100603201526L;
      int[] intArray = getAutoBlockDControlState();

      boolean var10000 = this.isMovementEvent(packetEvent, (Long)xorValue5);
      if (intArray != null) {
         if (var10000) {
            this.attacking = false;
            this.interacting = false;

            return;
         }

         var10000 = this.isInteractEntityEvent((Long)xorValue3, packetEvent);
      }

      if (intArray != null) {
         if (var10000) {
            WrapperPlayClientInteractEntity useEntityWrapper = this.data.getUseEntityWrapper();
            InteractAction action = useEntityWrapper.getAction();
            InteractAction interactAction = InteractAction.ATTACK;

            if (action == InteractAction.ATTACK) {
               this.attacking = true;
            }

            action = useEntityWrapper.getAction();
            interactAction = InteractAction.INTERACT;

            if (action != interactAction) {
               action = useEntityWrapper.getAction();
               interactAction = InteractAction.INTERACT_AT;
               if (action == interactAction) {
                  this.interacting = true;
               }
            } else {
               this.interacting = true;
            }

            return;
         }

         var10000 = this.isBlockPlacementEvent((Long)xorValue2, packetEvent);
      }

      if (intArray != null) {
         if (!var10000) {
            return;
         }

         var10000 = this.isAnyExempt((Long)xorValue, new ExemptType[]{ExemptType.CLIENT_VERSION});
      }

      boolean var30 = var10000;
      boolean var33 = var30;
      if (intArray != null) {
         if (var30) {
            return;
         }

         var33 = this.attacking;
      }

      if (intArray != null) {
         if (!var33) {
            return;
         }

         var33 = this.interacting;
      }

      if (var33) {
         return;
      }

      String var35 = "";

      this.fail((Long)xorValue4, ((var35 + "a=" + this.attacking + " i=" + this.interacting)));
   }

   @Override
   public void handleBukkitEvent(long var1, Event event2) {
   }

   public static void setAutoBlockDControlState(int[] intArray2) {
      Vulcan_n = intArray2;
   }

   // Legacy entry retained for reflective and external callers.
   public static void method_c9a3122c0f6c(int[] intArray2) {
      setAutoBlockDControlState(intArray2);
   }

   public static int[] getAutoBlockDControlState() {
      return Vulcan_n;
   }

   // Legacy entry retained for reflective and external callers.
   public static int[] method_94be3250873e() {
      return getAutoBlockDControlState();
   }

   private static RuntimeException a(RuntimeException runtimeException) {
      return runtimeException;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static {
      // Strings verified from the original initializer; keep business initialization below.
      setAutoBlockDControlState((int[])(new int[2]));
      b = new String[]{" i=", "a="};
   }
}
