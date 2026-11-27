package me.frep.vulcan.spigot.check.impl.movement.entityspeed;

import com.github.retrooper.packetevents.event.PacketEvent;
import me.frep.vulcan.spigot.util.PlayerUtil;
import me.frep.vulcan.spigot.util.ServerUtil;
import me.frep.vulcan.spigot.data.processor.ActionProcessor;
import me.frep.vulcan.spigot.SchedulerUtil;
import me.frep.vulcan.spigot.check.AbstractCheck;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.config.Config;
import me.frep.vulcan.spigot.data.PlayerData;
import org.bukkit.attribute.Attribute;
import org.bukkit.entity.Boat;
import org.bukkit.entity.Camel;
import org.bukkit.entity.Donkey;
import org.bukkit.entity.Horse;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Llama;
import org.bukkit.entity.Mule;
import org.bukkit.entity.Pig;
import org.bukkit.entity.SkeletonHorse;
import org.bukkit.entity.Strider;
import org.bukkit.entity.TraderLlama;
import org.bukkit.entity.ZombieHorse;
import org.bukkit.event.Event;
import org.bukkit.potion.PotionEffectType;

@CheckInfo(name = "Entity Speed", type = 'A', complexType = "Limit", description = "Riding an entity too quickly.")
public class EntitySpeedA extends AbstractCheck {
   private int sinceSpeedTicks;
   private static String Vulcan_F = null;
   private static final long b = 23132442535232L;

   public EntitySpeedA(PlayerData playerData) {
      super(playerData);

      this.sinceSpeedTicks = 10000;
   }

   @Override
   public void handlePacket(PacketEvent packetEvent, long xorInput) {
      long xorValue = xorInput ^ 39099180204543L;
      long xorValue2 = xorInput ^ 79999139719249L;
      long xorValue3 = xorInput ^ 40146742852912L;

      if (!(this.isVehicleMoveEvent(packetEvent, (Long)xorValue))
         || ServerUtil.isLowerThan1_9() || this.data.getPlayer() == null) { return; }

      boolean var18 = this.data.getPositionProcessor().getSinceVehicleNearLiquidTicks() < 100;

      boolean var19 = this.data.getPositionProcessor().getSinceVehicleNearSlimeTicks() < 100;

      boolean var20 = this.data.getPositionProcessor().getSinceVehicleNearBubbleColumnTicks() < 100;

      boolean var21 = this.data.getPositionProcessor().getSinceVehicleNearIceTicks() < 100;

      if ((this.data.getPositionProcessor().getSinceVehicleNearPistonTicks() < 40)) {
         return;
      }

      int vehicleTicks = this.data.getPositionProcessor().getVehicleTicks();

      double vehicleDeltaXZ = this.data.getPositionProcessor().getVehicleDeltaXZ();

      boolean var26 = this.data.getPositionProcessor().getVehicleY() % 0.015625 == 0.0;

      if (this.data.getPlayer().getVehicle() instanceof LivingEntity) {
         final org.bukkit.entity.LivingEntity vehicle = ((LivingEntity)this.data.getPlayer().getVehicle());
         final java.lang.Long var54Arg1 = xorValue2;
         if (PlayerUtil.getSpeed(vehicle, var54Arg1) > 0) {
            this.sinceSpeedTicks = 0;
         } else {
            this.sinceSpeedTicks++;
         }
      }

      if (this.data.getPlayer().getVehicle() != null && this.data.getPlayer().getVehicle() instanceof Horse) {
         Horse horse = (Horse)this.data.getPlayer().getVehicle();
         if (horse == null || horse.hasMetadata("PROCOSMETICS_ENTITY") || horse.isLeashed()) {
            return;
         }

         double var278 = horse.getAttribute(Attribute.GENERIC_MOVEMENT_SPEED).getBaseValue() * 2.25 + 0.1;
         if (horse.hasPotionEffect(PotionEffectType.SPEED)) {
            final java.lang.Long var58Arg1 = xorValue2;
            var278 += PlayerUtil.getSpeed((LivingEntity)((java.lang.Object) horse), var58Arg1) * 0.5;
         }

         if (this.data.getActionProcessor().isHasSpeed()) {
            ActionProcessor actionProcessor = this.data.getActionProcessor();

            var278 += actionProcessor.getSpeedAmplifier() * 0.085;
         }

         if (!var26) {
            var278 += 0.175F;
         }

         if (!this.data.getActionProcessor().isHasSpeed()
            && this.data.getActionProcessor().method_74546ed9c1f6()
            && this.data.getActionProcessor().method_d9c87e547811() > 0) {
            ActionProcessor actionProcessor2 = this.data.getActionProcessor();

            var278 += actionProcessor2.method_d9c87e547811() * 0.085F;
         }

         if (this.sinceSpeedTicks < 20 && this.sinceSpeedTicks > 0) {
            var278 += 0.5;
         }

         double var287 = vehicleDeltaXZ - var278;
         boolean var296 = var287 > Config.Vulcan_Qh;
         if (((!(var296) || var21) || !(vehicleTicks > 10))) {
            this.decayBuffer();
         } else { if (this.increaseBuffer() > this.MAX_BUFFER) {
               this.fail((Long)xorValue3, ("[Horse] speed=" + vehicleDeltaXZ + " maxSpeed=" + var278 + " diff=" + var287));
               if (Config.ENTITY_SPEED_A_KICKOUT) {
                  SchedulerUtil.runTask((Runnable)(((java.lang.Runnable) (() -> {
                        this.data.getPlayer().leaveVehicle();
                  }))));
               }

               return;
            } }

         return;
      }

      if (ServerUtil.isHigherThan1_12() && this.data.getPlayer().getVehicle() instanceof Mule) {
         Mule mule = (Mule)this.data.getPlayer().getVehicle();
         if (mule == null || mule.isLeashed()) {
            return;
         }

         double var277 = mule.getAttribute(Attribute.GENERIC_MOVEMENT_SPEED).getBaseValue() * 2.25 + 0.1;
         if (mule.hasPotionEffect(PotionEffectType.SPEED)) {
            final java.lang.Long var78Arg1 = xorValue2;
            var277 += PlayerUtil.getSpeed((LivingEntity)((java.lang.Object) mule), var78Arg1) * 0.5;
         }

         if (this.data.getActionProcessor().isHasSpeed()) {
            ActionProcessor actionProcessor3 = this.data.getActionProcessor();

            var277 += actionProcessor3.getSpeedAmplifier() * 0.085;
         }

         if (!var26) {
            var277 += 0.175F;
         }

         if (!this.data.getActionProcessor().isHasSpeed()
            && this.data.getActionProcessor().method_74546ed9c1f6()
            && this.data.getActionProcessor().method_d9c87e547811() > 0) {
            ActionProcessor actionProcessor4 = this.data.getActionProcessor();

            var277 += actionProcessor4.method_d9c87e547811() * 0.085F;
         }

         if (this.sinceSpeedTicks < 20 && this.sinceSpeedTicks > 0) {
            var277 += 0.5;
         }

         double var286 = vehicleDeltaXZ - var277;
         boolean var295 = var286 > Config.Vulcan_Qh;
         if (((!(var295) || var21) || !(vehicleTicks > 10))) {
            this.decayBuffer();
         } else { if (this.increaseBuffer() > this.MAX_BUFFER) {
               this.fail((Long)xorValue3, ("[Mule] speed=" + vehicleDeltaXZ + " maxSpeed=" + var277 + " diff=" + var286));
               if (Config.ENTITY_SPEED_A_KICKOUT) {
                  SchedulerUtil.runTask((Runnable)(((java.lang.Runnable) (() -> {
                        this.data.getPlayer().leaveVehicle();
                  }))));
               }

               return;
            } }

         return;
      }

      if (ServerUtil.isHigherThan1_12() && this.data.getPlayer().getVehicle() instanceof Donkey) {
         Donkey donkey = (Donkey)this.data.getPlayer().getVehicle();
         if (donkey == null || donkey.isLeashed()) {
            return;
         }

         double var276 = donkey.getAttribute(Attribute.GENERIC_MOVEMENT_SPEED).getBaseValue() * 2.25 + 0.1;
         if (donkey.hasPotionEffect(PotionEffectType.SPEED)) {
            final java.lang.Long var98Arg1 = xorValue2;
            var276 += PlayerUtil.getSpeed((LivingEntity)((java.lang.Object) donkey), var98Arg1) * 0.5;
         }

         if (this.data.getActionProcessor().isHasSpeed()) {
            ActionProcessor actionProcessor5 = this.data.getActionProcessor();

            var276 += actionProcessor5.getSpeedAmplifier() * 0.085;
         }

         if (!var26) {
            var276 += 0.175F;
         }

         if (!this.data.getActionProcessor().isHasSpeed()
            && this.data.getActionProcessor().method_74546ed9c1f6()
            && this.data.getActionProcessor().method_d9c87e547811() > 0) {
            ActionProcessor actionProcessor6 = this.data.getActionProcessor();

            var276 += actionProcessor6.method_d9c87e547811() * 0.085F;
         }

         if (this.sinceSpeedTicks < 20 && this.sinceSpeedTicks > 0) {
            var276 += 0.5;
         }

         double var285 = vehicleDeltaXZ - var276;
         boolean var294 = var285 > Config.Vulcan_Qh;
         if (((!(var294) || var21) || !(vehicleTicks > 10))) {
            this.decayBuffer();
         } else { if (this.increaseBuffer() > this.MAX_BUFFER) {
               this.fail((Long)xorValue3, ("[Donkey] speed=" + vehicleDeltaXZ + " maxSpeed=" + var276 + " diff=" + var285));
               if (Config.ENTITY_SPEED_A_KICKOUT) {
                  SchedulerUtil.runTask((Runnable)(((java.lang.Runnable) (() -> {
                        this.data.getPlayer().leaveVehicle();
                  }))));
               }

               return;
            } }

         return;
      }

      if (ServerUtil.isHigherThan1_12() && this.data.getPlayer().getVehicle() instanceof ZombieHorse) {
         ZombieHorse zombieHorse = (ZombieHorse)this.data.getPlayer().getVehicle();
         if (zombieHorse == null || zombieHorse.isLeashed()) {
            return;
         }

         double var275 = zombieHorse.getAttribute(Attribute.GENERIC_MOVEMENT_SPEED).getBaseValue() * 2.25 + 0.1;
         if (zombieHorse.hasPotionEffect(PotionEffectType.SPEED)) {
            final java.lang.Long var118Arg1 = xorValue2;
            var275 += PlayerUtil.getSpeed((LivingEntity)((java.lang.Object) zombieHorse), var118Arg1) * 0.5;
         }

         if (this.data.getActionProcessor().isHasSpeed()) {
            ActionProcessor actionProcessor7 = this.data.getActionProcessor();

            var275 += actionProcessor7.getSpeedAmplifier() * 0.085;
         }

         if (!var26) {
            var275 += 0.175F;
         }

         if (!this.data.getActionProcessor().isHasSpeed()
            && this.data.getActionProcessor().method_74546ed9c1f6()
            && this.data.getActionProcessor().method_d9c87e547811() > 0) {
            ActionProcessor actionProcessor8 = this.data.getActionProcessor();

            var275 += actionProcessor8.method_d9c87e547811() * 0.085F;
         }

         if (this.sinceSpeedTicks < 20 && this.sinceSpeedTicks > 0) {
            var275 += 0.5;
         }

         double var284 = vehicleDeltaXZ - var275;
         boolean var293 = var284 > Config.Vulcan_Qh;
         if (((!(var293) || var21) || !(vehicleTicks > 10))) {
            this.decayBuffer();
         } else { if (this.increaseBuffer() > this.MAX_BUFFER) {
               this.fail((Long)xorValue3, ("[Zombie Horse] speed=" + vehicleDeltaXZ + " maxSpeed=" + var275 + " diff=" + var284));
               if (Config.ENTITY_SPEED_A_KICKOUT) {
                  SchedulerUtil.runTask((Runnable)(((java.lang.Runnable) (() -> {
                        this.data.getPlayer().leaveVehicle();
                  }))));
               }

               return;
            } }

         return;
      }

      if (ServerUtil.isHigherThan1_12() && this.data.getPlayer().getVehicle() instanceof SkeletonHorse) {
         SkeletonHorse skeletonHorse = (SkeletonHorse)this.data.getPlayer().getVehicle();
         if (skeletonHorse == null || skeletonHorse.isLeashed()) {
            return;
         }

         double var274 = skeletonHorse.getAttribute(Attribute.GENERIC_MOVEMENT_SPEED).getBaseValue() * 2.25 + 0.1;
         if (skeletonHorse.hasPotionEffect(PotionEffectType.SPEED)) {
            final java.lang.Long var138Arg1 = xorValue2;
            var274 += PlayerUtil.getSpeed((LivingEntity)((java.lang.Object) skeletonHorse), var138Arg1) * 0.15;
         }

         if (this.data.getActionProcessor().isHasSpeed()) {
            ActionProcessor actionProcessor9 = this.data.getActionProcessor();

            var274 += actionProcessor9.getSpeedAmplifier() * 0.065;
         }

         if (!var26) {
            var274 += 0.175F;
         }

         if (!this.data.getActionProcessor().isHasSpeed()
            && this.data.getActionProcessor().method_74546ed9c1f6()
            && this.data.getActionProcessor().method_d9c87e547811() > 0) {
            ActionProcessor actionProcessor10 = this.data.getActionProcessor();

            var274 += actionProcessor10.method_d9c87e547811() * 0.0625F;
         }

         if (this.data.getPositionProcessor().getSinceVehicleNearLiquidTicks() < 20) {
            var274 += 0.3;
         }

         if (this.sinceSpeedTicks < 20 && this.sinceSpeedTicks > 0) {
            var274 += 0.5;
         }

         double var283 = vehicleDeltaXZ - var274;
         boolean var292 = var283 > Config.Vulcan_Qh;
         if (((!(var292) || var21) || !(vehicleTicks > 10))) {
            this.decayBuffer();
         } else { if (this.increaseBuffer() > this.MAX_BUFFER) {
               this.fail((Long)xorValue3, ("[Skeleton Horse] speed=" + vehicleDeltaXZ + " maxSpeed=" + var274 + " diff=" + var283));
               if (Config.ENTITY_SPEED_A_KICKOUT) {
                  SchedulerUtil.runTask((Runnable)(((java.lang.Runnable) (() -> {
                        this.data.getPlayer().leaveVehicle();
                  }))));
               }

               return;
            } }

         return;
      }

      if (this.data.getPlayer().getVehicle() != null && this.data.getPlayer().getVehicle() instanceof Boat) {
         double var264 = 0.65;
         if (var18) {
            var264 += 0.15;
         }

         double var29 = vehicleDeltaXZ - var264;
         boolean var31 = var29 > Config.Vulcan_Qh;
         if (((((!(var31) || var21) || var20) || var19) || !(vehicleTicks > 5))) {
            this.decayBuffer();
         } else { if (this.increaseBuffer() > this.MAX_BUFFER) {
               this.fail((Long)xorValue3, ("[Boat] deltaXZ=" + vehicleDeltaXZ + " max=" + var264 + " diff=" + var29));
               if (Config.ENTITY_SPEED_A_KICKOUT) {
                  SchedulerUtil.runTask((Runnable)(((java.lang.Runnable) (() -> {
                        this.data.getPlayer().leaveVehicle();
                  }))));
               }

               return;
            } }

         return;
      }

      if (this.data.getPlayer().getVehicle() != null && this.data.getPlayer().getVehicle() instanceof Pig) {
         Pig pig = (Pig)this.data.getPlayer().getVehicle();
         if (pig == null || pig.isLeashed()) {
            return;
         }

         double var273 = pig.getAttribute(Attribute.GENERIC_MOVEMENT_SPEED).getBaseValue() * 2.25 + 0.1;
         if (pig.hasPotionEffect(PotionEffectType.SPEED)) {
            final java.lang.Long var166Arg1 = xorValue2;
            var273 += PlayerUtil.getSpeed((LivingEntity)((java.lang.Object) pig), var166Arg1) * 0.5;
         }

         if (!this.data.getActionProcessor().isHasSpeed()
            && this.data.getActionProcessor().method_74546ed9c1f6()
            && this.data.getActionProcessor().method_d9c87e547811() > 0) {
            ActionProcessor actionProcessor11 = this.data.getActionProcessor();

            var273 += actionProcessor11.method_d9c87e547811() * 0.0625F;
         }

         if (this.sinceSpeedTicks < 20 && this.sinceSpeedTicks > 0) {
            var273 += 0.5;
         }

         double var282 = vehicleDeltaXZ - var273;
         boolean var291 = var282 > Config.Vulcan_Qh;
         if ((((!(var291) || var21) || !(vehicleTicks > 10)) || !(var26))) {
            this.decayBuffer();
         } else { if (this.increaseBuffer() > this.MAX_BUFFER) {
               this.fail((Long)xorValue3, ("[Pig] speed=" + vehicleDeltaXZ + " maxSpeed=" + var273 + " diff=" + var282));
               if (Config.ENTITY_SPEED_A_KICKOUT) {
                  SchedulerUtil.runTask((Runnable)(((java.lang.Runnable) (() -> {
                        this.data.getPlayer().leaveVehicle();
                  }))));
               }

               return;
            } }

         return;
      }

      if (ServerUtil.isHigherThan1_16() && this.data.getPlayer().getVehicle() instanceof Strider) {
         Strider strider = (Strider)this.data.getPlayer().getVehicle();
         if (strider == null || strider.isLeashed()) {
            return;
         }

         double var272 = strider.getAttribute(Attribute.GENERIC_MOVEMENT_SPEED).getBaseValue() * 2.25 + 0.1;
         if (strider.hasPotionEffect(PotionEffectType.SPEED)) {
            final java.lang.Long var182Arg1 = xorValue2;
            var272 += PlayerUtil.getSpeed((LivingEntity)((java.lang.Object) strider), var182Arg1) * 0.15;
         }

         if (this.data.getActionProcessor().isHasSpeed()) {
            ActionProcessor actionProcessor12 = this.data.getActionProcessor();

            var272 += actionProcessor12.getSpeedAmplifier() * 0.065;
         }

         if (!var26) {
            var272 += 0.175F;
         }

         if (!this.data.getActionProcessor().isHasSpeed()
            && this.data.getActionProcessor().method_74546ed9c1f6()
            && this.data.getActionProcessor().method_d9c87e547811() > 0) {
            ActionProcessor actionProcessor13 = this.data.getActionProcessor();

            var272 += actionProcessor13.method_d9c87e547811() * 0.085F;
         }

         if (this.sinceSpeedTicks < 20 && this.sinceSpeedTicks > 0) {
            var272 += 0.5;
         }

         double var281 = vehicleDeltaXZ - var272;
         boolean var290 = var281 > Config.Vulcan_Qh;
         if (((!(var290) || var21) || !(vehicleTicks > 10))) {
            this.decayBuffer();
         } else { if (this.increaseBuffer() > this.MAX_BUFFER) {
               this.fail((Long)xorValue3, ("[Strider] speed=" + vehicleDeltaXZ + " maxSpeed=" + var272 + " diff=" + var281));
               if (Config.ENTITY_SPEED_A_KICKOUT) {
                  SchedulerUtil.runTask((Runnable)(((java.lang.Runnable) (() -> {
                        this.data.getPlayer().leaveVehicle();
                  }))));
               }

               return;
            } }

         return;
      }

      if (ServerUtil.isHigherThan1_11() && this.data.getPlayer().getVehicle() instanceof Llama) {
         Llama llama = (Llama)this.data.getPlayer().getVehicle();
         if (llama == null || llama.isLeashed()) {
            return;
         }

         double var271 = llama.getAttribute(Attribute.GENERIC_MOVEMENT_SPEED).getBaseValue() * 2.25 + 0.1;
         if (llama.hasPotionEffect(PotionEffectType.SPEED)) {
            final java.lang.Long var202Arg1 = xorValue2;
            var271 += PlayerUtil.getSpeed((LivingEntity)((java.lang.Object) llama), var202Arg1) * 0.45;
         }

         if (this.data.getActionProcessor().isHasSpeed()) {
            ActionProcessor actionProcessor14 = this.data.getActionProcessor();

            var271 += actionProcessor14.getSpeedAmplifier() * 0.085;
         }

         if (!var26) {
            var271 += 0.175F;
         }

         if (!this.data.getActionProcessor().isHasSpeed()
            && this.data.getActionProcessor().method_74546ed9c1f6()
            && this.data.getActionProcessor().method_d9c87e547811() > 0) {
            ActionProcessor actionProcessor15 = this.data.getActionProcessor();

            var271 += actionProcessor15.method_d9c87e547811() * 0.085F;
         }

         if (this.sinceSpeedTicks < 20 && this.sinceSpeedTicks > 0) {
            var271 += 0.5;
         }

         double var280 = vehicleDeltaXZ - var271;
         boolean var289 = var280 > Config.Vulcan_Qh;
         if (((!(var289) || var21) || !(vehicleTicks > 10))) {
            this.decayBuffer();
         } else { if (this.increaseBuffer() > this.MAX_BUFFER) {
               this.fail((Long)xorValue3, ("[Llama] speed=" + vehicleDeltaXZ + " maxSpeed=" + var271 + " diff=" + var280));
               if (Config.ENTITY_SPEED_A_KICKOUT) {
                  SchedulerUtil.runTask((Runnable)(((java.lang.Runnable) (() -> {
                        this.data.getPlayer().leaveVehicle();
                  }))));
               }

               return;
            } }

         return;
      }

      if (ServerUtil.isHigherThan1_11() && this.data.getPlayer().getVehicle() instanceof TraderLlama) {
         TraderLlama traderLlama = (TraderLlama)this.data.getPlayer().getVehicle();
         if (traderLlama == null || traderLlama.isLeashed()) {
            return;
         }

         double var270 = traderLlama.getAttribute(Attribute.GENERIC_MOVEMENT_SPEED).getBaseValue() * 2.25 + 0.1;
         if (traderLlama.hasPotionEffect(PotionEffectType.SPEED)) {
            final java.lang.Long var222Arg1 = xorValue2;
            var270 += PlayerUtil.getSpeed((LivingEntity)((java.lang.Object) traderLlama), var222Arg1) * 0.15;
         }

         if (this.data.getActionProcessor().isHasSpeed()) {
            ActionProcessor actionProcessor16 = this.data.getActionProcessor();

            var270 += actionProcessor16.getSpeedAmplifier() * 0.065;
         }

         if (!var26) {
            var270 += 0.175F;
         }

         if (!this.data.getActionProcessor().isHasSpeed()
            && this.data.getActionProcessor().method_74546ed9c1f6()
            && this.data.getActionProcessor().method_d9c87e547811() > 0) {
            ActionProcessor actionProcessor17 = this.data.getActionProcessor();

            var270 += actionProcessor17.method_d9c87e547811() * 0.0625F;
         }

         if (this.sinceSpeedTicks < 20 && this.sinceSpeedTicks > 0) {
            var270 += 0.5;
         }

         double var279 = vehicleDeltaXZ - var270;
         boolean var288 = var279 > Config.Vulcan_Qh;
         if (((!(var288) || var21) || !(vehicleTicks > 10))) {
            this.decayBuffer();
         } else { if (this.increaseBuffer() > this.MAX_BUFFER) {
               this.fail((Long)xorValue3, ("[TraderLlama] speed=" + vehicleDeltaXZ + " maxSpeed=" + var270 + " diff=" + var279));
               if (Config.ENTITY_SPEED_A_KICKOUT) {
                  SchedulerUtil.runTask((Runnable)(((java.lang.Runnable) (() -> {
                        this.data.getPlayer().leaveVehicle();
                  }))));
               }

               return;
            } }

         return;
      }

      if ((!(ServerUtil.isHigherThan1_11()) || !(this.data.getPlayer().getVehicle() instanceof Camel))) { return; }

      Camel camel = (Camel)this.data.getPlayer().getVehicle();
      if (camel == null || camel.isLeashed()) {
         return;
      }

      double var28 = camel.getAttribute(Attribute.GENERIC_MOVEMENT_SPEED).getBaseValue() * 2.25 + 0.45;
      if (camel.hasPotionEffect(PotionEffectType.SPEED)) {
         final java.lang.Long var242Arg1 = xorValue2;
         var28 += PlayerUtil.getSpeed((LivingEntity)((java.lang.Object) camel), var242Arg1) * 0.45;
      }

      if (this.data.getActionProcessor().isHasSpeed()) {
         ActionProcessor actionProcessor18 = this.data.getActionProcessor();

         var28 += actionProcessor18.getSpeedAmplifier() * 0.085;
      }

      if (!var26) {
         var28 += 0.175F;
      }

      if (!this.data.getActionProcessor().isHasSpeed()
         && this.data.getActionProcessor().method_74546ed9c1f6()
         && this.data.getActionProcessor().method_d9c87e547811() > 0) {
         ActionProcessor actionProcessor19 = this.data.getActionProcessor();

         var28 += actionProcessor19.method_d9c87e547811() * 0.085F;
      }

      if (this.sinceSpeedTicks < 20 && this.sinceSpeedTicks > 0) {
         var28 += 0.5;
      }

      if (camel.isDashing()) {
         var28 += 0.25;
      }

      double var30 = vehicleDeltaXZ - var28;
      boolean var32 = var30 > Config.Vulcan_Qh;
      if (((!(var32) || var21) || !(vehicleTicks > 10))) {
         this.decayBuffer();
      } else { if (this.increaseBuffer() > this.MAX_BUFFER) {
            this.fail((Long)xorValue3, ("[Camel] speed=" + vehicleDeltaXZ + " maxSpeed=" + var28 + " diff=" + var30));
            if (Config.ENTITY_SPEED_A_KICKOUT) {
               SchedulerUtil.runTask((Runnable)(((java.lang.Runnable) (() -> {
                     this.data.getPlayer().leaveVehicle();
               }))));
            }
         } }
   }

   @Override
   public void handleBukkitEvent(long var1, Event event2) {
   }

   public static void setEntitySpeedAControlState(String var0) {
      Vulcan_F = var0;
   }

   // Legacy entry retained for reflective and external callers.
   public static void method_7c8653b81114(String var0) {
      setEntitySpeedAControlState(var0);
   }

   public static String getEntitySpeedAControlState() {
      return Vulcan_F;
   }

   // Legacy entry retained for reflective and external callers.
   public static String method_8eb7882541a3() {
      return getEntitySpeedAControlState();
   }

   private static RuntimeException a(RuntimeException runtimeException) {
      return runtimeException;
   }
}
