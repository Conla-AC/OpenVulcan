package me.frep.vulcan.spigot.exempt.type;

import com.github.retrooper.packetevents.protocol.player.ClientVersion;
import java.util.function.Function;
import me.frep.vulcan.spigot.util.PlayerUtil;
import me.frep.vulcan.spigot.util.ServerUtil;
import me.frep.vulcan.spigot.data.processor.PositionProcessor;
import me.frep.vulcan.spigot.data.processor.ActionProcessor;
import me.frep.vulcan.spigot.util.BlockUtil;
import me.frep.vulcan.spigot.data.processor.ClickProcessor;
import me.frep.vulcan.spigot.Vulcan;
import me.frep.vulcan.spigot.config.Config;
import me.frep.vulcan.spigot.data.PlayerData;
import me.frep.vulcan.spigot.data.processor.CombatProcessor;
import me.frep.vulcan.spigot.tick.TickManager;
import org.bukkit.GameMode;
import org.bukkit.World;
import org.bukkit.util.NumberConversions;

public enum ExemptType {
   TPS(var0 -> {
         long var3 = 0x64D733B5A3EAL;
         final java.lang.Long var5Arg0 = var3;
         return ServerUtil.getTPS(var5Arg0) < 19.25;
   }),
   CHUNK(var0 -> {
         if (var0.getPlayer() != null) {
            World var10000x = var0.getPlayer().getWorld();

            int var8 = NumberConversions.floor(var0.getPositionProcessor().getX()) >> 4;

            PositionProcessor var10002 = var0.getPositionProcessor();

            if (!var10000x.isChunkLoaded(var8, NumberConversions.floor(var10002.getZ()) >> 4)) {
               return true;
         }
      }

         return false;
   }),
   JOINED(var0 -> {
         if ((System.currentTimeMillis() - var0.getJoinTime() >= Config.JOIN_CHECK_WAIT_TIME)
         && (var0.getActionProcessor().getPositionTicksExisted() >= Config.MIN_TICKS_EXISTED)) {
            return false;
      }

         return true;
   }),
   CAKE(var0 -> {
         return var0.getPositionProcessor().isNearCake();
   }),
   BAMBOO(var0 -> {
         return var0.getPositionProcessor().isNearBamboo();
   }),
   HAPPY_GHAST(var0 -> {
         PositionProcessor var10000x = var0.getPositionProcessor();

         if (!var10000x.method_75d26dee25ae()) {
            var10000x = var0.getPositionProcessor();

            if (var10000x.method_3f98cb9d3dfa() >= 25) {
               return false;
         }
      }

         return true;
   }),
   PACKET_EXPLOSION(var0 -> {
         return var0.getVelocityProcessor().getSinceExplosionTicks() < 16;
   }),
   ENTITY_CRAM_FIX(var0 -> {
         if (Config.ENTITY_CRAM_FIX_ENABLED
         && (var0.getPositionProcessor().getSinceFuckingEntityTicks() < Config.ENTITY_CRAM_FIX_EXEMPT_TICKS)) {
            return true;
      }

         return false;
   }),
   AROUND_SLIME(var0 -> {
         return var0.getPositionProcessor().getSinceAroundSlimeTicks() < 20;
   }),
   SIGN(var0 -> {
         return var0.getPositionProcessor().isNearSign();
   }),
   PRESSURE_PLATE(var0 -> {
         return var0.getPositionProcessor().isNearPressurePlate();
   }),
   SWIMMING(var0 -> {
         if (ServerUtil.isHigherThan1_9()
         && (var0.getPositionProcessor().getSinceSwimmingTicks() < 40)) {
            return true;
      }

         return false;
   }),
   SWIMMING_JESUS(var0 -> {
         if (ServerUtil.isHigherThan1_9()
         && (var0.getPositionProcessor().getSinceSwimmingTicks() < 5)) {
            return true;
      }

         return false;
   }),
   COLLIDING_HORIZONTALLY(var0 -> {
         return var0.getPositionProcessor().isCollidingHorizontally();
   }),
   DRIPSTONE(var0 -> {
         return var0.getPositionProcessor().isNearDripstone();
   }),
   HIGH_FLY_SPEED(var0 -> {
         return var0.getPositionProcessor().getSinceHighFlySpeedTicks() < 100;
   }),
   GLITCHED_BLOCKS_ABOVE(var0 -> {
         PositionProcessor var10000x = var0.getPositionProcessor();

         if (var10000x.getGlitchedBlocksAbove() != null) {
            var10000x = var0.getPositionProcessor();

            if (!var10000x.getGlitchedBlocksAbove().stream().allMatch((java.util.function.Predicate<org.bukkit.Material>) BlockUtil::isAir)) {
               return true;
         }
      }

         return false;
   }),
   PROJECTILE_DAMAGE(var0 -> {
         return var0.getActionProcessor().getSinceProjectileDamageTicks() < 20;
   }),
   CHEST(var0 -> {
         return var0.getPositionProcessor().isNearChest();
   }),
   ATTACK_DAMAGE(var0 -> {
         return var0.getActionProcessor().getSinceAttackDamageTicks() < 80;
   }),
   SKULL(var0 -> {
         return var0.getPositionProcessor().isNearSkull();
   }),
   EXPLOSION(var0 -> {
         return var0.getVelocityProcessor().getSinceExplosionTicks() < 50;
   }),
   STAIRS(var0 -> {
         return var0.getPositionProcessor().isNearStair();
   }),
   HIGH_LEVITATION(var0 -> {
         if (ServerUtil.isHigherThan1_9()
         && (var0.getActionProcessor().getLevitationAmplifier() > 10)) {
            return true;
      }

         return false;
   }),
   FENCE_GATE(var0 -> {
         return var0.getPositionProcessor().isNearFenceGate();
   }),
   POWDER_SNOW(var0 -> {
         return var0.getPositionProcessor().isNearPowderSnow();
   }),
   DRAGON_DAMAGE(var0 -> {
         return var0.getActionProcessor().getSinceDragonDamageTicks() < 60;
   }),
   JUMP_BOOST_RAN_OUT(var0 -> {
         PositionProcessor var10000x = var0.getPositionProcessor();

         if (var10000x.getSinceJumpBoostTicks() > 0) {
            var10000x = var0.getPositionProcessor();

            if (var10000x.getSinceJumpBoostTicks() < 30) {
               return true;
         }
      }

         return false;
   }),
   LAGGED_NEAR_GROUND(var0 -> {
         long var3 = 0x1B271929A389L;
         long var5 = 0x61012264275L;

         PositionProcessor var10000x = var0.getPositionProcessor();

         if (!var10000x.isNearGround((Long)var3)) {
            var10000x = var0.getPositionProcessor();

            if (var10000x.isAirBelow((Long)var5)) {
               return false;
         }
      }

         return var0.getConnectionProcessor().isFast() ? true : false;
   }),
   SNOW(var0 -> {
         return var0.getPositionProcessor().isNearSnow();
   }),
   NETHERITE_ARMOR(var0 -> {
         long var3 = 0x5512FBAAE6E2L;

         return PlayerUtil.isWearingNetherite(var0, (Long)var3);
   }),
   FAST_ZERO(var0 -> {
         if ((var0.getPositionProcessor().getDeltaY() == 0.0)
         && var0.getConnectionProcessor().isFast()) {
            return true;
      }

         return false;
   }),
   JOINED_CHUNK_LOAD(var0 -> {
         if (System.currentTimeMillis() - var0.getJoinTime() < 30000L) {
            PositionProcessor var10000x = var0.getPositionProcessor();

            if (var10000x.getDeltaY() < -0.05F) {
               var10000x = var0.getPositionProcessor();

               if (var10000x.getDeltaY() > -0.1F) {
                  return true;
            }
         }
      }

         return false;
   }),
   NEAR_SOLID(var0 -> {
         return var0.getPositionProcessor().isNearSolid();
   }),
   CAMPFIRE(var0 -> {
         return var0.getPositionProcessor().isNearCampfire();
   }),
   CANCELLED_MOVE(var0 -> {
         return var0.getActionProcessor().getSinceCancelledMoveTicks() < 5;
   }),
   CARPET(var0 -> {
         return var0.getPositionProcessor().isNearCarpet();
   }),
   FLOWER_POT(var0 -> {
         return var0.getPositionProcessor().isNearFlowerPot();
   }),
   EMPTIED_BUCKET(var0 -> {
         return var0.getActionProcessor().getSinceBucketEmptyTicks() < 15;
   }),
   END_ROD(var0 -> {
         return var0.getPositionProcessor().isNearEndRod();
   }),
   HOPPER(var0 -> {
         return var0.getPositionProcessor().isNearHopper();
   }),
   CHAIN(var0 -> {
         return var0.getPositionProcessor().isNearChain();
   }),
   DOOR(var0 -> {
         return var0.getPositionProcessor().isNearDoor();
   }),
   PICKED_UP_ITEM(var0 -> {
         int var4 = Vulcan.INSTANCE.getTickManager().getTicks();

         ActionProcessor var10001 = var0.getActionProcessor();

         return var4 - var10001.getLastItemPickup() < 30;
   }),
   ANVIL(var0 -> {
         return var0.getPositionProcessor().isNearAnvil();
   }),
   LAGGED_NEAR_GROUND_MODERN(var0 -> {
         long var3 = 0x27E1F33D7BFL;
         long var5 = 0x61012264275L;

         if (ServerUtil.isHigherThan1_13()
         && (var0.getConnectionProcessor().getFlyingDelay() < 10L)
         && (var0.getPositionProcessor().isNearGroundModern((Long)var3)
         || !var0.getPositionProcessor().isAirBelow((Long)var5))) {
            return true;
      }

         return false;
   }),
   FULLY_SUBMERGED(var0 -> {
         return var0.getPositionProcessor().isFullySubmerged();
   }),
   RESPAWN(var0 -> {
         int var4 = Vulcan.INSTANCE.getTickManager().getTicks();

         ActionProcessor var10001 = var0.getActionProcessor();

         return var4 - var10001.getLastRespawn() < 20;
   }),
   ICE(var0 -> {
         PositionProcessor var10000x = var0.getPositionProcessor();

         if (var10000x.getSinceNearIceTicks() >= 20) {
            var10000x = var0.getPositionProcessor();

            if (!var10000x.isNearIce()) {
               return false;
         }
      }

         return true;
   }),
   BED(var0 -> {
         PositionProcessor var10000x = var0.getPositionProcessor();

         if (!var10000x.isNearBed()) {
            var10000x = var0.getPositionProcessor();

            if (var10000x.getSinceNearBedTicks() >= 30) {
               return false;
         }
      }

         return true;
   }),
   SLAB(var0 -> {
         return var0.getPositionProcessor().isNearSlab();
   }),
   HIGH_JUMP_BOOST(var0 -> {
         return var0.getActionProcessor().getJumpBoostAmplifier() > 2;
   }),
   LILY_PAD(var0 -> {
         return var0.getPositionProcessor().isNearLilyPad();
   }),
   HIGH_SPEED(var0 -> {
         return var0.getActionProcessor().getSpeedAmplifier() > 5;
   }),
   WALL(var0 -> {
         return var0.getPositionProcessor().isNearWall();
   }),
   SWEET_BERRIES(var0 -> {
         return var0.getPositionProcessor().isNearSweetBerries();
   }),
   CONDUIT(var0 -> {
         return var0.getPositionProcessor().isNearConduit();
   }),
   PLACED_WEB(var0 -> {
         return var0.getActionProcessor().getSinceWebPlaceTicks() < 25;
   }),
   PISTON(var0 -> {
         PositionProcessor var10000x = var0.getPositionProcessor();

         if (!var10000x.isNearPiston()) {
            var10000x = var0.getPositionProcessor();

            if (var10000x.getSinceNearPistonTicks() >= 20) {
               return false;
         }
      }

         return true;
   }),
   CHORUS_FRUIT(var0 -> {
         return var0.getActionProcessor().getSinceChorusFruitTeleportTicks() < 25;
   }),
   ENDER_PEARL(var0 -> {
         return var0.getActionProcessor().getSinceEnderPearlTicks() < 5;
   }),
   NEAR_GROUND(var0 -> {
         long var3 = 0x1B271929A389L;

         return var0.getPositionProcessor().isNearGround((Long)var3);
   }),
   SLEEPING(var0 -> {
         if ((var0.getPlayer() != null)
         && var0.getPlayer().isSleeping()) {
            return true;
      }

         TickManager var10000x = Vulcan.INSTANCE.getTickManager();

         int var9 = var10000x.getTicks();

         ActionProcessor var10001 = var0.getActionProcessor();

         if (var9 - var10001.getLastBedEnter() >= 40) {
            var10000x = Vulcan.INSTANCE.getTickManager();

            int var11 = var10000x.getTicks();

            var10001 = var0.getActionProcessor();

            if (var11 - var10001.getLastBedLeave() >= 40) {
               return false;
         }
      }

         return true;
   }),
   SOUL_SPEED(var0 -> {
         if (ServerUtil.isHigherThan1_16()
         && (var0.getPositionProcessor().getSinceSoulSpeedTicks() < 60)) {
            return true;
      }

         return false;
   }),
   TRAPDOOR(var0 -> {
         PositionProcessor var10000x = var0.getPositionProcessor();

         if (var10000x.getSinceTrapdoorTicks() >= 20) {
            var10000x = var0.getPositionProcessor();

            if (!var10000x.isNearTrapdoor()) {
               return false;
         }
      }

         return true;
   }),
   FISHING_ROD(var0 -> {
         if (ServerUtil.isHigherThan1_9()
         && (var0.getPositionProcessor().getSinceFishingRodTicks() < 100)) {
            return true;
      }

         return false;
   }),
   PLUGIN_LOAD(var0 -> System.currentTimeMillis() - Vulcan.INSTANCE.getStartTime() < 10000L),
   RIPTIDE(var0 -> {
         if (ServerUtil.isHigherThan1_13()
         && (var0.getPositionProcessor().getSinceRiptideTicks() < 80)) {
            return true;
      }

         return false;
   }),
   FIREWORK(var0 -> {
         if (ServerUtil.isHigherThan1_9()
         && (var0.getPositionProcessor().getSinceFireworkTicks() < 150)) {
            return true;
      }

         return false;
   }),
   SPECTATOR(var0 -> {
         if (ServerUtil.isHigherThan1_8()
         && ((var0.getPlayer() != null)
         && (var0.getPlayer().getGameMode() == GameMode.SPECTATOR)
         || (var0.getPlayer() != null)
         && (var0.getPlayer().getGameMode() == GameMode.SPECTATOR))) {
            return true;
      }

         return false;
   }),
   CAULDRON(var0 -> {
         return var0.getPositionProcessor().isNearCauldron();
   }),
   ENTITY_COLLISION(var0 -> {
         if (Config.ENTITY_COLLISION_FIX
         && (var0.getPositionProcessor().getSinceEntityCollisionTicks() < 8)) {
            return true;
      }

         return false;
   }),
   DEATH(var0 -> {
         return var0.getActionProcessor().getSinceDeathTicks() < 25;
   }),
   DEPTH_STRIDER(var0 -> {
         if (var0.getActionProcessor().isWearingDepthStrider()
         && (var0.getPositionProcessor().getSinceLiquidTicks() < 30)) {
            return true;
      }

         return false;
   }),
   LEVITATION(var0 -> {
         if (ServerUtil.isHigherThan1_9()
         && (var0.getPositionProcessor().getSinceLevitationTicks() < 75)) {
            return true;
      }

         return false;
   }),
   FROZEN(var0 -> {
         return var0.getPositionProcessor().isFrozen();
   }),
   DIGGING(var0 -> {
         if (!var0.getActionProcessor().isDigging()) {
            int var10 = Vulcan.INSTANCE.getTickManager().getTicks();

            ActionProcessor var10001 = var0.getActionProcessor();

            if (var10 - var10001.getLastDiggingTick() >= 20) {
               int var12 = Vulcan.INSTANCE.getTickManager().getTicks();

               var10001 = var0.getActionProcessor();

               if (var12 - var10001.getLastBukkitDiggingTick() >= 20) {
                  return false;
            }
         }
      }

         return true;
   }),
   BLOCK_BREAK(var0 -> {
         return var0.getActionProcessor().getSinceBlockBreakTicks() < 25;
   }),
   PLACING(var0 -> {
         return var0.getActionProcessor().getSinceBlockPlaceTicks() < 10;
   }),
   SERVER_POSITION(var0 -> {
         return var0.getActionProcessor().getSinceTeleportTicks() < 8;
   }),
   SERVER_POSITION_FAST(var0 -> {
         return var0.getActionProcessor().getSinceTeleportTicks() < 5;
   }),
   CANCELLED_PLACE(var0 -> {
         return var0.getActionProcessor().getSinceCancelledPlaceTicks() < 40;
   }),
   BLOCK_PLACE(var0 -> {
         return var0.getActionProcessor().getSinceBlockPlaceTicks() < 30;
   }),
   BLOCK_PLACE_FAST(var0 -> {
         return var0.getActionProcessor().getSinceBlockPlaceTicks() < 15;
   }),
   SWIMMING_ON_OLD_VERSION(var0 -> {
         if ((var0.getPositionProcessor().getSinceLiquidTicks() < 60)
         && var0.getUser().getClientVersion().isNewerThanOrEquals(ClientVersion.V_1_13)
         && ServerUtil.isLowerThan1_13()) {
            return true;
      }

         return false;
   }),
   FULLY_STUCK(var0 -> {
         return var0.getPositionProcessor().isFullyStuck();
   }),
   PLACED_CLIMBABLE(var0 -> {
         return var0.getActionProcessor().getSinceClimbablePlaceTicks() < 30;
   }),
   PARTIALLY_STUCK(var0 -> {
         return var0.getPositionProcessor().isPartiallyStuck();
   }),
   NOT_MOVING(var0 -> {
         return !var0.getPositionProcessor().isMoving();
   }),
   PLACED_SLIME(var0 -> {
         return var0.getActionProcessor().getSinceSlimePlaceTicks() < 120;
   }),
   FIREBALL(var0 -> {
         return var0.getActionProcessor().getSinceFireballDamageTicks() < 25;
   }),
   WORLD_CHANGE(var0 -> {
         return var0.getActionProcessor().getSinceWorldChangeTicks() < 40;
   }),
   FALL_DAMAGE(var0 -> {
         return var0.getActionProcessor().getSinceFallDamageTicks() < 40;
   }),
   ILLEGAL_BLOCK(var0 -> {
         PositionProcessor var10000x = var0.getPositionProcessor();

         if (!var10000x.isNearDaylightSensor()) {
            var10000x = var0.getPositionProcessor();

            if (!var10000x.isNearBrewingStand()) {
               var10000x = var0.getPositionProcessor();

               if (!var10000x.isNearCarpet()) {
                  var10000x = var0.getPositionProcessor();

                  if (!var10000x.isNearWall()) {
                     var10000x = var0.getPositionProcessor();

                     if (!var10000x.isNearSkull()) {
                        var10000x = var0.getPositionProcessor();

                        if (!var10000x.isNearPortalFrame()) {
                           var10000x = var0.getPositionProcessor();

                           if (!var10000x.isNearScaffolding()) {
                              var10000x = var0.getPositionProcessor();

                              if (!var10000x.isNearCampfire()) {
                                 return false;
                           }
                        }
                     }
                  }
               }
            }
         }
      }

         return true;
   }),
   HONEY(var0 -> {
         if (ServerUtil.isHigherThan1_9()) {
            PositionProcessor var10000x = var0.getPositionProcessor();

            if (var10000x.isNearHoney()) {
               return true;
         }

            var10000x = var0.getPositionProcessor();

            if (var10000x.getSinceHoneyTicks() < 30) {
               return true;
         }
      }

         return false;
   }),
   SCAFFOLDING(var0 -> {
         if (ServerUtil.isHigherThan1_9()) {
            PositionProcessor var10000x = var0.getPositionProcessor();

            if (var10000x.isNearScaffolding()) {
               return true;
         }

            var10000x = var0.getPositionProcessor();

            if (var10000x.getSinceNearScaffoldingTicks() < 30) {
               return true;
         }
      }

         return false;
   }),
   HALF_BLOCK(var0 -> {
         PositionProcessor var10000x = var0.getPositionProcessor();

         if (!var10000x.isNearStair()) {
            var10000x = var0.getPositionProcessor();

            if (!var10000x.isNearSlab()) {
               return false;
         }
      }

         return true;
   }),
   SHULKER(var0 -> {
         PositionProcessor var10000x = var0.getPositionProcessor();

         if (!var10000x.isNearShulker()) {
            var10000x = var0.getPositionProcessor();

            if (var10000x.method_80a2631231d2() >= 20) {
               return false;
         }
      }

         return true;
   }),
   GLIDING(var0 -> {
         if (ServerUtil.isHigherThan1_9()
         && (var0.getActionProcessor().getTicksSincePacketGliding() < 10)) {
            return true;
      }

         return false;
   }),
   ELYTRA(var0 -> {
         if ((!var0.getActionProcessor().isWearingElytra())
         && (var0.getPositionProcessor().getSinceElytraTicks() >= 100)) {
            return false;
      }

         return true;
   }),
   VELOCITY(var0 -> {
         return var0.getVelocityProcessor().getSinceVelocityTicks() < 40;
   }),
   DEAD(var0 -> {
         if ((var0.getPlayer() != null)
         && var0.getPlayer().isDead()) {
            return true;
      }

         return false;
   }),
   WEB(var0 -> {
         PositionProcessor var10000x = var0.getPositionProcessor();

         if (var10000x.getSinceWebTicks() < 25) {
            var10000x = var0.getPositionProcessor();

            if (var10000x.getDeltaY() < 0.1) {
               return true;
         }
      }

         return false;
   }),
   SOUL_SAND(var0 -> {
         return var0.getPositionProcessor().isNearSoulSand();
   }),
   CINEMATIC(var0 -> {
         if (Config.CINEMATIC
         && var0.getRotationProcessor().isCinematic()) {
            return true;
      }

         return false;
   }),
   FAST(var0 -> {
         return var0.getConnectionProcessor().isFast();
   }),
   LENIENT_SCAFFOLDING(var0 -> {
         if (Config.LENIENT_SCAFFOLDING
         && ServerUtil.isHigherThan1_9()) {
            ActionProcessor var10000x = var0.getActionProcessor();

            if (var10000x.getDistanceFromLastScaffoldPlace() < 3.0) {
               var10000x = var0.getActionProcessor();

               if (var10000x.getDistanceFromLastScaffoldPlace() > 0.0) {
                  return true;
            }
         }
      }

         return false;
   }),
   WINDOW_CLICK(var0 -> {
         int var4 = Vulcan.INSTANCE.getTickManager().getTicks();

         ActionProcessor var10001 = var0.getActionProcessor();

         return var4 - var10001.getLastWindowClick() < 15;
   }),
   DROPPED_ITEM(var0 -> {
         int var4 = Vulcan.INSTANCE.getTickManager().getTicks();

         ActionProcessor var10001 = var0.getActionProcessor();

         return var4 - var10001.getLastDropItemTick() < 15;
   }),
   CANCELLED_BREAK(var0 -> {
         int var4 = Vulcan.INSTANCE.getTickManager().getTicks();

         ActionProcessor var10001 = var0.getActionProcessor();

         return var4 - var10001.getLastCancelledBreak() < 40;
   }),
   MYTHIC_MOB(var0 -> {
         return var0.getActionProcessor().getSinceMythicMobTicks() < 50;
   }),
   CREATIVE(var0 -> {
         if ((var0.getPlayer() != null)
         && (var0.getPlayer().getGameMode() == GameMode.CREATIVE)) {
            return true;
      }

         return var0.getActionProcessor().getGameMode() != GameMode.CREATIVE ? false : true;
   }),
   AUTOCLICKER_NON_DIG(var0 -> {
         long var3 = 0x23722DFD3A10L;

         if ((!var0.getExemptProcessor().isAnyExempt((Long)var3, new ExemptType[]{PLACING, DIGGING, BLOCK_BREAK, FAST, DROPPED_ITEM, WINDOW_CLICK, CANCELLED_BREAK, CREATIVE}))
         && (var0.getActionProcessor().getSinceGlassBottleFillTicks() >= 15)) {
            int var17 = Vulcan.INSTANCE.getTickManager().getTicks();

            CombatProcessor var10001 = var0.getCombatProcessor();

            if (var17 - var10001.getLastItemFrame() >= 20) {
               int var19 = Vulcan.INSTANCE.getTickManager().getTicks();

               ActionProcessor var21 = var0.getActionProcessor();

               if (var19 - var21.getLastProjectileThrow() >= 20) {
                  return false;
            }
         }
      }

         return true;
   }),
   AUTOCLICKER(var0 -> {
         long var3 = 0x23722DFD3A10L;

         if (!var0.getExemptProcessor().isAnyExempt((Long)var3, new ExemptType[]{PLACING, DIGGING, BLOCK_BREAK, FAST, DROPPED_ITEM, WINDOW_CLICK, CREATIVE, CANCELLED_BREAK})) {
            long var34 = System.currentTimeMillis();

            ActionProcessor var10001 = var0.getActionProcessor();

            if ((var34 - var10001.getLastStartDestroy() >= 110L)
            && (var0.getPositionProcessor().getSinceFireworkTicks() >= 20)) {
               long var36 = System.currentTimeMillis();

               ClickProcessor var50 = var0.getClickProcessor();

               if (var36 - var50.method_976aa0125785() >= 3000L) {
                  long var37 = System.currentTimeMillis();

                  ClickProcessor var51 = var0.getClickProcessor();

                  if ((var37 - var51.getLastInteractEntity() >= 250L) && (var0.getActionProcessor().getSinceGlassBottleFillTicks() >= 15)) {
                     long var39 = System.currentTimeMillis();

                     var10001 = var0.getActionProcessor();

                     if (var39 - var10001.getLastAbort() >= 110L) {
                        long var40 = System.currentTimeMillis();

                        var10001 = var0.getActionProcessor();

                        if (var40 - var10001.getLastStopDestroy() >= 110L) {
                           int var42 = Vulcan.INSTANCE.getTickManager().getTicks();

                           var10001 = var0.getActionProcessor();

                           if (var42 - var10001.getLastFishEvent() >= 20) {
                              int var44 = Vulcan.INSTANCE.getTickManager().getTicks();

                              var10001 = var0.getActionProcessor();

                              if (var44 - var10001.getLastProjectileThrow() >= 20) {
                                 int var46 = Vulcan.INSTANCE.getTickManager().getTicks();

                                 CombatProcessor var56 = var0.getCombatProcessor();

                                 if (var46 - var56.getLastItemFrame() >= 20) {
                                    if (var0.getActionProcessor().getDistanceFromLastAbort() < 6.5
                                    && var0.getActionProcessor().getDistanceFromLastAbort() > 0.0) {
                                       return true;
                                 }

                                    return false;
                              }
                           }
                        }
                     }
                  }
               }
            }
         }
      }

         return true;
   }),
   COLLIDING_VERTICALLY(var0 -> {
         return var0.getPositionProcessor().getSinceCollidingVerticallyTicks() < 20;
   }),
   SLOW_FALLING(var0 -> {
         if (ServerUtil.isHigherThan1_9()
         && (var0.getPositionProcessor().getSinceSlowFallingTicks() < 40)) {
            return true;
      }

         return false;
   }),
   BUBBLE_COLUMN(var0 -> {
         if (ServerUtil.isHigherThan1_9()
         && (var0.getPositionProcessor().getSinceBubbleColumnTicks() < 40)) {
            return true;
      }

         return false;
   }),
   FENCE(var0 -> {
         PositionProcessor var10000x = var0.getPositionProcessor();

         if (!var10000x.isNearFence()) {
            var10000x = var0.getPositionProcessor();

            if (var10000x.getSinceNearFenceTicks() >= 7) {
               return false;
         }
      }

         return true;
   }),
   JUMP_BOOST(var0 -> {
         if ((var0.getPositionProcessor().getSinceJumpBoostTicks() >= 40)
         && (!var0.getActionProcessor().method_ae9e1c718b83())) {
            return false;
      }

         return true;
   }),
   FLIGHT(var0 -> {
         if ((var0.getPlayer() != null)
         && var0.getPlayer().getAllowFlight()) {
            return true;
      }

         return var0.getPositionProcessor().getSinceFlyingTicks() >= Config.FLIGHT_COOLDOWN ? false : true;
   }),
   COMBO_MODE(var0 -> {
         if ((var0.getActionProcessor().getSinceAttackDamageTicks() < 25)
         && (var0.getPlayer() != null)
         && (var0.getPlayer().getMaximumNoDamageTicks() < 15)) {
            return true;
      }

         return false;
   }),
   DOLPHINS_GRACE(var0 -> {
         long var3 = 0x777B9D50E16AL;

         if (ServerUtil.isHigherThan1_9()
         && (var0.getPositionProcessor().getSinceDolphinsGraceTicks() < 50
         || PlayerUtil.hasDolphinsGrace(var0, (Long)var3))) {
            return true;
      }

         return false;
   }),
   TELEPORT(var0 -> {
         ActionProcessor var10000x = var0.getActionProcessor();

         if (var10000x.getSinceBukkitTeleportTicks() >= 10) {
            var10000x = var0.getActionProcessor();

            if (!var10000x.isTeleporting()) {
               return false;
         }
      }

         return true;
   }),
   SERVER_VERSION(var0 -> {
         return ServerUtil.isHigherThan1_9();
   }),
   KELP(var0 -> {
         return var0.getPositionProcessor().isNearKelp();
   }),
   CLIENT_VERSION(var0 -> {
         return var0.getUser().getClientVersion().isNewerThanOrEquals(ClientVersion.V_1_9);
   }),
   SLIME(var0 -> {
         PositionProcessor var10000x = var0.getPositionProcessor();

         if (!var10000x.isNearSlime()) {
            var10000x = var0.getPositionProcessor();

            if (var10000x.getSinceNearSlimeTicks() >= 65) {
               return false;
         }
      }

         return true;
   }),
   BOAT(var0 -> {
         return var0.getPositionProcessor().isNearBoat();
   }),
   SEA_PICKLE(var0 -> {
         return var0.getPositionProcessor().isNearSeaPickle();
   }),
   SEAGRASS(var0 -> {
         return var0.getPositionProcessor().isNearSeaGrass();
   }),
   TURTLE_EGG(var0 -> {
         return var0.getPositionProcessor().isNearTurtleEgg();
   }),
   SHULKER_BOX(var0 -> {
         PositionProcessor var10000x = var0.getPositionProcessor();

         if (!var10000x.isNearShulkerBox()) {
            var10000x = var0.getPositionProcessor();

            if (var10000x.getSinceNearShulkerBoxTicks() >= 60) {
               return false;
         }
      }

         return true;
   }),
   WATERLOGGED(var0 -> {
         if (ServerUtil.isHigherThan1_13()
         && (var0.getPositionProcessor().getSinceWaterLogTicks() < 30)) {
            return true;
      }

         return false;
   }),
   CLIMBABLE(var0 -> {
         PositionProcessor var10000x = var0.getPositionProcessor();

         if (!var10000x.isOnClimbable()) {
            var10000x = var0.getPositionProcessor();

            if (!var10000x.isNearClimbable()) {
               return false;
         }
      }

         return true;
   }),
   LIQUID(var0 -> {
         return var0.getPositionProcessor().getSinceLiquidTicks() < 25;
   }),
   GLASS_PANE(var0 -> {
         return var0.getPositionProcessor().isNearPane();
   }),
   FARMLAND(var0 -> {
         return var0.getPositionProcessor().getSinceNearFarmlandTicks() < 20;
   }),
   VEHICLE(var0 -> {
         return var0.getPositionProcessor().getSinceVehicleTicks() < 25;
   }),
   VOID(var0 -> {
         boolean var6;
         if (ServerUtil.isHigherThan1_18()) {
            var6 = var0.getPositionProcessor().getY() < -70.0;
      } else {
            var6 = var0.getPositionProcessor().getY() < 0.0;
      }

         return var6;
   });

   private final Function<PlayerData, Boolean> exception;
   private static final ExemptType[] Vulcan_X = new ExemptType[]{
      TPS,
      CHUNK,
      JOINED,
      CAKE,
      BAMBOO,
      HAPPY_GHAST,
      PACKET_EXPLOSION,
      ENTITY_CRAM_FIX,
      AROUND_SLIME,
      SIGN,
      PRESSURE_PLATE,
      SWIMMING,
      SWIMMING_JESUS,
      COLLIDING_HORIZONTALLY,
      DRIPSTONE,
      HIGH_FLY_SPEED,
      GLITCHED_BLOCKS_ABOVE,
      PROJECTILE_DAMAGE,
      CHEST,
      ATTACK_DAMAGE,
      SKULL,
      EXPLOSION,
      STAIRS,
      HIGH_LEVITATION,
      FENCE_GATE,
      POWDER_SNOW,
      DRAGON_DAMAGE,
      JUMP_BOOST_RAN_OUT,
      LAGGED_NEAR_GROUND,
      SNOW,
      NETHERITE_ARMOR,
      FAST_ZERO,
      JOINED_CHUNK_LOAD,
      NEAR_SOLID,
      CAMPFIRE,
      CANCELLED_MOVE,
      CARPET,
      FLOWER_POT,
      EMPTIED_BUCKET,
      END_ROD,
      HOPPER,
      CHAIN,
      DOOR,
      PICKED_UP_ITEM,
      ANVIL,
      LAGGED_NEAR_GROUND_MODERN,
      FULLY_SUBMERGED,
      RESPAWN,
      ICE,
      BED,
      SLAB,
      HIGH_JUMP_BOOST,
      LILY_PAD,
      HIGH_SPEED,
      WALL,
      SWEET_BERRIES,
      CONDUIT,
      PLACED_WEB,
      PISTON,
      CHORUS_FRUIT,
      ENDER_PEARL,
      NEAR_GROUND,
      SLEEPING,
      SOUL_SPEED,
      TRAPDOOR,
      FISHING_ROD,
      PLUGIN_LOAD,
      RIPTIDE,
      FIREWORK,
      SPECTATOR,
      CAULDRON,
      ENTITY_COLLISION,
      DEATH,
      DEPTH_STRIDER,
      LEVITATION,
      FROZEN,
      DIGGING,
      BLOCK_BREAK,
      PLACING,
      SERVER_POSITION,
      SERVER_POSITION_FAST,
      CANCELLED_PLACE,
      BLOCK_PLACE,
      BLOCK_PLACE_FAST,
      SWIMMING_ON_OLD_VERSION,
      FULLY_STUCK,
      PLACED_CLIMBABLE,
      PARTIALLY_STUCK,
      NOT_MOVING,
      PLACED_SLIME,
      FIREBALL,
      WORLD_CHANGE,
      FALL_DAMAGE,
      ILLEGAL_BLOCK,
      HONEY,
      SCAFFOLDING,
      HALF_BLOCK,
      SHULKER,
      GLIDING,
      ELYTRA,
      VELOCITY,
      DEAD,
      WEB,
      SOUL_SAND,
      CINEMATIC,
      FAST,
      LENIENT_SCAFFOLDING,
      WINDOW_CLICK,
      DROPPED_ITEM,
      CANCELLED_BREAK,
      MYTHIC_MOB,
      CREATIVE,
      AUTOCLICKER_NON_DIG,
      AUTOCLICKER,
      COLLIDING_VERTICALLY,
      SLOW_FALLING,
      BUBBLE_COLUMN,
      FENCE,
      JUMP_BOOST,
      FLIGHT,
      COMBO_MODE,
      DOLPHINS_GRACE,
      TELEPORT,
      SERVER_VERSION,
      KELP,
      CLIENT_VERSION,
      SLIME,
      BOAT,
      SEA_PICKLE,
      SEAGRASS,
      TURTLE_EGG,
      SHULKER_BOX,
      WATERLOGGED,
      CLIMBABLE,
      LIQUID,
      GLASS_PANE,
      FARMLAND,
      VEHICLE,
      VOID
   };
   private static String[] Vulcan_t = null;
   private static final long a = 119437859067946L;

   ExemptType(Function<PlayerData, Boolean> exception2) {
      this.exception = exception2;
   }

   public Function getException() {
      return this.exception;
   }

   static {
      String[] stringArray = new String[]{
         "DRIPSTONE",
         "EXPLOSION",
         "LILY_PAD",
         "TPS",
         "PISTON",
         "FAST_ZERO",
         "ENTITY_COLLISION",
         "VEHICLE",
         "ILLEGAL_BLOCK",
         "RIPTIDE",
         "SHULKER",
         "JUMP_BOOST_RAN_OUT",
         "DRAGON_DAMAGE",
         "CLIENT_VERSION",
         "DEPTH_STRIDER",
         "SERVER_POSITION_FAST",
         "LENIENT_SCAFFOLDING",
         "FISHING_ROD",
         "COMBO_MODE",
         "AUTOCLICKER_NON_DIG",
         "SWIMMING_JESUS",
         "CHUNK",
         "CONDUIT",
         "AROUND_SLIME",
         "PICKED_UP_ITEM",
         "HIGH_JUMP_BOOST",
         "HIGH_LEVITATION",
         "TELEPORT",
         "ENDER_PEARL",
         "SERVER_POSITION",
         "DEATH",
         "FIREWORK",
         "CAKE",
         "FARMLAND",
         "SKULL",
         "HALF_BLOCK",
         "CHAIN",
         "NEAR_GROUND",
         "HONEY",
         "WATERLOGGED",
         "SOUL_SPEED",
         "CANCELLED_BREAK",
         "SIGN",
         "VELOCITY",
         "SPECTATOR",
         "SLAB",
         "SERVER_VERSION",
         "POWDER_SNOW",
         "ICE",
         "ANVIL",
         "LEVITATION",
         "PACKET_EXPLOSION",
         "PLACING",
         "BLOCK_PLACE",
         "VOID",
         "CREATIVE",
         "FLIGHT",
         "COLLIDING_HORIZONTALLY",
         "STAIRS",
         "END_ROD",
         "EMPTIED_BUCKET",
         "DOOR",
         "CANCELLED_PLACE",
         "DEAD",
         "FULLY_SUBMERGED",
         "SEA_PICKLE",
         "ELYTRA",
         "ENTITY_CRAM_FIX",
         "CINEMATIC",
         "JOINED_CHUNK_LOAD",
         "JUMP_BOOST",
         "ATTACK_DAMAGE",
         "LIQUID",
         "GLASS_PANE",
         "BAMBOO",
         "SWIMMING",
         "FENCE_GATE",
         "MYTHIC_MOB",
         "NOT_MOVING",
         "DROPPED_ITEM",
         "FLOWER_POT",
         "SWEET_BERRIES",
         "FAST",
         "CAMPFIRE",
         "FROZEN",
         "SLOW_FALLING",
         "FENCE",
         "CLIMBABLE",
         "HAPPY_GHAST",
         "FULLY_STUCK",
         "BLOCK_BREAK",
         "FALL_DAMAGE",
         "SLEEPING",
         "SNOW",
         "SWIMMING_ON_OLD_VERSION",
         "PRESSURE_PLATE",
         "COLLIDING_VERTICALLY",
         "KELP",
         "JOINED",
         "HIGH_FLY_SPEED",
         "LAGGED_NEAR_GROUND_MODERN",
         "SCAFFOLDING",
         "HIGH_SPEED",
         "SEAGRASS",
         "SHULKER_BOX",
         "PLACED_CLIMBABLE",
         "TURTLE_EGG",
         "PROJECTILE_DAMAGE",
         "NETHERITE_ARMOR",
         "TRAPDOOR",
         "BOAT",
         "SOUL_SAND",
         "DOLPHINS_GRACE",
         "BED",
         "SLIME",
         "CHEST",
         "WINDOW_CLICK",
         "HOPPER",
         "BLOCK_PLACE_FAST",
         "RESPAWN",
         "FIREBALL",
         "PARTIALLY_STUCK",
         "PLACED_SLIME",
         "LAGGED_NEAR_GROUND",
         "GLIDING",
         "NEAR_SOLID",
         "WORLD_CHANGE",
         "WEB",
         "AUTOCLICKER",
         "BUBBLE_COLUMN",
         "WALL",
         "PLUGIN_LOAD",
         "CHORUS_FRUIT",
         "CARPET",
         "PLACED_WEB",
         "CAULDRON",
         "GLITCHED_BLOCKS_ABOVE",
         "DIGGING",
         "CANCELLED_MOVE"
      };
   }

   public static void setExemptTypeControlState(String[] stringArray2) {
      Vulcan_t = stringArray2;
   }

   // Legacy entry retained for reflective and external callers.
   public static void method_fab790515f6b(String[] stringArray2) {
      setExemptTypeControlState(stringArray2);
   }

   public static String[] getExemptTypeControlState() {
      return Vulcan_t;
   }

   // Legacy entry retained for reflective and external callers.
   public static String[] method_8dbdae2b50d3() {
      return getExemptTypeControlState();
   }

   private static RuntimeException a(RuntimeException runtimeException) {
      return runtimeException;
   }
}
