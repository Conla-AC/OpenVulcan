package me.frep.vulcan.spigot.check.impl.combat.reach;

import com.github.retrooper.packetevents.event.PacketEvent;
import com.github.retrooper.packetevents.wrapper.play.client.WrapperPlayClientInteractEntity;
import com.github.retrooper.packetevents.wrapper.play.client.WrapperPlayClientInteractEntity.InteractAction;
import me.frep.vulcan.spigot.data.processor.ConnectionProcessor;
import me.frep.vulcan.spigot.exempt.ExemptProcessor;
import me.frep.vulcan.spigot.Vulcan;
import me.frep.vulcan.spigot.check.AbstractCheck;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.config.Config;
import me.frep.vulcan.spigot.data.PlayerData;
import me.frep.vulcan.spigot.data.processor.CombatProcessor;
import me.frep.vulcan.spigot.exempt.type.ExemptType;
import me.frep.vulcan.spigot.data.manager.PlayerDataManager;
import me.frep.vulcan.spigot.util.MathUtil;
import org.bukkit.Location;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.entity.Player;
import org.bukkit.event.Event;
import org.bukkit.util.Vector;
import org.geysermc.floodgate.FloodgateAPI;
import org.geysermc.floodgate.api.FloodgateApi;

@CheckInfo(name = "Reach", type = 'A', complexType = "History", description = "Hit from too far away.")
public class ReachA extends AbstractCheck {
   private boolean attacking = true;
   private static final long b = 87727005871915L;

   public ReachA(PlayerData playerData) {
      super(playerData);
   }

   @Override
   public void handlePacket(PacketEvent packetEvent, long xorInput) {
      boolean var86;

      long xorValue = xorInput ^ 117490626550657L;
      long xorValue2 = xorInput ^ 33346327784302L;
      long xorValue3 = xorInput ^ 18843062298534L;
      long xorValue4 = xorInput ^ 40146742852912L;
      long xorValue5 = xorInput ^ 5100603201526L;
      int[] intArray = ReachB.getReachBControlState();
      final java.lang.Long var37Arg0 = xorValue3;

      int var10000 = (this.isInteractEntityEvent(var37Arg0, packetEvent) ? 1 : 0);
      if (intArray != null) {
         if (var10000 != 0) {
            if (this.data.getUseEntityWrapper().getAction() != InteractAction.ATTACK
               || !(this.data.getCombatProcessor().getTarget() instanceof Player)) {
               return;
            }

            this.attacking = true;

            return;
         }

         final java.lang.Long var41Arg1 = xorValue5;
         var10000 = (this.isMovementEvent(packetEvent, var41Arg1) ? 1 : 0);
      }

      if (intArray != null) {
         if (var10000 == 0) {
            return;
         }

         var10000 = (this.attacking ? 1 : 0);
      }

      if (intArray != null) {
         if (var10000 == 0) {
            return;
         }

         var10000 = Vulcan.INSTANCE.getTickManager().getTicks();
      }

      {
         double var29;
         {
            int var72 = var10000;

            int pingInTicks = MathUtil.getPingInTicks(this.data);

            double var24 = this.data.getPositionProcessor().getX();

            double var26 = this.data.getPositionProcessor().getZ();
            Vector vector = new Vector(var24, 0.0, var26);

            var29 = this.data.getCombatProcessor().getTargetLocations().stream().filter(((java.util.function.Predicate<me.frep.vulcan.spigot.util.type.Pair>) (var2x -> {
                  int[] intArray2 = ReachB.getReachBControlState();

                  int var10000x = Math.abs(var72 - (Integer)var2x.getY() - pingInTicks);
                  if (intArray2 != null) {
                     var10000x = var10000x < 3 ? 1 : 0;
               }

                  return ((var10000x & 1) != 0);
            }))).mapToDouble(((java.util.function.ToDoubleFunction<me.frep.vulcan.spigot.util.type.Pair>) (var1x -> {
                  Vector var2x = ((Location)var1x.getX()).toVector().setY(0);
                  return vector.distance(var2x) - 0.52;
            }))).min().orElse(-1.0);
            if (intArray != null) {
               if (var29 != -1.0) {
                  PlayerDataManager playerDataManager = Vulcan.INSTANCE.getPlayerDataManager();
                  CombatProcessor combatProcessor3 = this.data.getCombatProcessor();
                  PlayerData playerData2 = playerDataManager.getPlayerData((org.bukkit.entity.Player)(combatProcessor3.getTrackedPlayer()));
                  if (intArray != null && playerData2 == null || playerData2.getPlayer() == null) {
                     return;
                  }
                  var86 = Config.IGNORE_GEYSER_CLIENT_BRAND;

                  if (Config.IGNORE_GEYSER_CLIENT_BRAND) {
                     var86 = playerData2.getClientBrand().toLowerCase().contains("geyser");
                     if (var86) {
                        return;
                     }
                  }
                  var86 = Config.IGNORE_GEYSER_UUIDS;

                  if (var86) {
                     var86 = playerData2.getUUID().toString().startsWith("00000");
                     if (var86) {
                        return;
                     }
                  }
                  var86 = Config.IGNORE_GEYSER_PREFIXES;

                  if (var86) {
                     var86 = playerData2.getUsername().startsWith(Config.IGNORE_GEYSER_PREFIX);
                     if (var86) {
                        return;
                     }
                  }
                  var86 = Config.IGNORE_FLOODGATE;

                  if (var86) {
                     var86 = Vulcan.INSTANCE.isFloodgate1();
                     if (var86) {
                        var86 = FloodgateAPI.isBedrockPlayer(playerData2.getPlayer());
                        if (var86) {
                           return;
                        }
                     }
                  }
                  var86 = Config.IGNORE_FLOODGATE;

                  if (var86) {
                     var86 = Vulcan.INSTANCE.isFloodgate2();

                     if (var86) {
                        var86 = FloodgateApi.getInstance().isFloodgatePlayer(playerData2.getPlayer().getUniqueId());
                        if (var86) {
                           return;
                        }
                     }
                  }

                  Player player = this.data.getPlayer();

                  if (player != null) {
                     player = this.data.getPlayer();
                     var10000 = player.getItemInHand().getEnchantmentLevel(Enchantment.KNOCKBACK);

                     if (var10000 > 0) {
                        var10000 = 1;
                     } else {
                        var10000 = 0;
                     }
                  } else {
                     var10000 = 0;
                  }

                  int var32 = var10000;
                  final java.lang.Long var61Arg0 = xorValue;
                  final me.frep.vulcan.spigot.exempt.type.ExemptType[] exemptTypeArray = new ExemptType[]{ExemptType.CREATIVE, ExemptType.VEHICLE, ExemptType.BOAT};
                  byte var33 = (byte)(this.isAnyExempt(var61Arg0, exemptTypeArray) ? 1 : 0);
                  ExemptProcessor exemptProcessor = playerData2.getExemptProcessor();
                  final java.lang.Long var63Arg0 = xorValue2;
                  final me.frep.vulcan.spigot.exempt.type.ExemptType[] exemptTypeArray2 = new ExemptType[]{ExemptType.VEHICLE, ExemptType.BOAT};
                  byte var34 = (byte)(exemptProcessor.isAnyExempt(var63Arg0, exemptTypeArray2) ? 1 : 0);
                  double var35 = this.data.getActionProcessor().method_4f3d52a76248() + (Config.REACH_A_MAX_REACH - 3.0);
                  long currentTimeMillis2 = System.currentTimeMillis();
                  ConnectionProcessor connectionProcessor = this.data.getConnectionProcessor();
                  long var101;
                  int var96 = (var101 = currentTimeMillis2 - connectionProcessor.getLastFast() - 1500L) == 0L ? 0 : (var101 < 0L ? -1 : 1);

                  if (var96 < 0) {
                     var35 += 1.15;
                  }

                  final java.lang.Long var68Arg0 = xorValue;
                  final me.frep.vulcan.spigot.exempt.type.ExemptType[] exemptTypeArray3 = new ExemptType[]{ExemptType.LIQUID};
                  var96 = (this.isAnyExempt(var68Arg0, exemptTypeArray3) ? 1 : 0);

                  if (var96 != 0) {
                     var35 += 0.1;
                  }

                  double var102;
                  var96 = (var102 = var29 - var35) == 0.0 ? 0 : (var102 < 0.0 ? -1 : 1);

                  if (var96 <= 0) {
                     this.decayBuffer();
                     this.attacking = false;
                     return;
                  }

                  double var103;
                  var96 = (var103 = var29 - 8.0) == 0.0 ? 0 : (var103 < 0.0 ? -1 : 1);

                  if (var96 >= 0) {
                     this.decayBuffer();
                     this.attacking = false;
                     return;
                  }

                  var96 = var32;

                  if (var96 != 0) {
                     this.decayBuffer();
                     this.attacking = false;
                     return;
                  }

                  var96 = var33;

                  if (var96 != 0) {
                     this.decayBuffer();
                     this.attacking = false;
                     return;
                  }

                  var96 = var34;

                  if (var96 != 0) {
                     this.decayBuffer();
                     this.attacking = false;
                     return;
                  }

                  double var104;
                  var96 = (var104 = this.increaseBuffer() - this.MAX_BUFFER) == 0.0 ? 0 : (var104 < 0.0 ? -1 : 1);

                  if (var96 <= 0) {
                     this.attacking = false;
                     return;
                  }

                  this.fail((Long)xorValue4, ("distance=" + var29));

                  this.attacking = false;
                  return;
               }

               this.decreaseBufferBy((Double)0.025);
            }

            if (intArray != null) {
               this.attacking = false;
               return;
            }
         }

         PlayerDataManager playerDataManager = Vulcan.INSTANCE.getPlayerDataManager();

         CombatProcessor combatProcessor3 = this.data.getCombatProcessor();

         PlayerData playerData2 = playerDataManager.getPlayerData((org.bukkit.entity.Player)(combatProcessor3.getTrackedPlayer()));

         if (intArray != null && playerData2 == null || playerData2.getPlayer() == null) {
            return;
         }

         var86 = Config.IGNORE_GEYSER_CLIENT_BRAND;

         if (var86) {
            return;
         }

         Player player = this.data.getPlayer();

         player.getItemInHand().getEnchantmentLevel(Enchantment.KNOCKBACK);

         final java.lang.Long var61Arg0 = xorValue;
         final me.frep.vulcan.spigot.exempt.type.ExemptType[] exemptTypeArray = new ExemptType[]{ExemptType.CREATIVE, ExemptType.VEHICLE, ExemptType.BOAT};
         byte var33 = (byte)(this.isAnyExempt(var61Arg0, exemptTypeArray) ? 1 : 0);

         ExemptProcessor exemptProcessor = playerData2.getExemptProcessor();
         final java.lang.Long var63Arg0 = xorValue2;
         final me.frep.vulcan.spigot.exempt.type.ExemptType[] exemptTypeArray2 = new ExemptType[]{ExemptType.VEHICLE, ExemptType.BOAT};
         byte var34 = (byte)(exemptProcessor.isAnyExempt(var63Arg0, exemptTypeArray2) ? 1 : 0);

         double var35 = this.data.getActionProcessor().method_4f3d52a76248() + (Config.REACH_A_MAX_REACH - 3.0);
         long currentTimeMillis2 = System.currentTimeMillis();

         ConnectionProcessor connectionProcessor = this.data.getConnectionProcessor();

         long var101;
         int var96 = (var101 = currentTimeMillis2 - connectionProcessor.getLastFast() - 1500L) == 0L ? 0 : (var101 < 0L ? -1 : 1);

         if (var96 <= 0) {
            this.attacking = false;
            return;
         }

         this.fail((Long)xorValue4, ("distance=" + var29));

         this.decayBuffer();
      }

      this.attacking = false;
   }

   @Override
   public void handleBukkitEvent(long var1, Event event2) {
   }

   private static RuntimeException a(RuntimeException runtimeException) {
      return runtimeException;
   }
}
