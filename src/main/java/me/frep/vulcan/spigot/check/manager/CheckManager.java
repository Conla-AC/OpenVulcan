package me.frep.vulcan.spigot.check.manager;

import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.List;
import me.frep.vulcan.spigot.util.ServerUtil;
import me.frep.vulcan.spigot.Vulcan;
import me.frep.vulcan.spigot.check.AbstractCheck;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.check.impl.combat.aim.AimA;
import me.frep.vulcan.spigot.check.impl.combat.aim.AimB;
import me.frep.vulcan.spigot.check.impl.combat.aim.AimC;
import me.frep.vulcan.spigot.check.impl.combat.aim.AimD;
import me.frep.vulcan.spigot.check.impl.combat.aim.AimE;
import me.frep.vulcan.spigot.check.impl.combat.aim.AimF;
import me.frep.vulcan.spigot.check.impl.combat.aim.AimG;
import me.frep.vulcan.spigot.check.impl.combat.aim.AimH;
import me.frep.vulcan.spigot.check.impl.combat.aim.AimI;
import me.frep.vulcan.spigot.check.impl.combat.aim.AimK;
import me.frep.vulcan.spigot.check.impl.combat.aim.AimL;
import me.frep.vulcan.spigot.check.impl.combat.aim.AimN;
import me.frep.vulcan.spigot.check.impl.combat.aim.AimO;
import me.frep.vulcan.spigot.check.impl.combat.aim.AimP;
import me.frep.vulcan.spigot.check.impl.combat.aim.AimQ;
import me.frep.vulcan.spigot.check.impl.combat.aim.AimS;
import me.frep.vulcan.spigot.check.impl.combat.aim.AimU;
import me.frep.vulcan.spigot.check.impl.combat.aim.AimW;
import me.frep.vulcan.spigot.check.impl.combat.aim.AimX;
import me.frep.vulcan.spigot.check.impl.combat.aim.AimY;
import me.frep.vulcan.spigot.check.impl.combat.autoblock.AutoBlockA;
import me.frep.vulcan.spigot.check.impl.combat.autoblock.AutoBlockB;
import me.frep.vulcan.spigot.check.impl.combat.autoblock.AutoBlockC;
import me.frep.vulcan.spigot.check.impl.combat.autoblock.AutoBlockD;
import me.frep.vulcan.spigot.check.impl.combat.autoclicker.AutoClickerA;
import me.frep.vulcan.spigot.check.impl.combat.autoclicker.AutoClickerB;
import me.frep.vulcan.spigot.check.impl.combat.autoclicker.AutoClickerC;
import me.frep.vulcan.spigot.check.impl.combat.autoclicker.AutoClickerD;
import me.frep.vulcan.spigot.check.impl.combat.autoclicker.AutoClickerE;
import me.frep.vulcan.spigot.check.impl.combat.autoclicker.AutoClickerF;
import me.frep.vulcan.spigot.check.impl.combat.autoclicker.AutoClickerG;
import me.frep.vulcan.spigot.check.impl.combat.autoclicker.AutoClickerH;
import me.frep.vulcan.spigot.check.impl.combat.autoclicker.AutoClickerI;
import me.frep.vulcan.spigot.check.impl.combat.autoclicker.AutoClickerJ;
import me.frep.vulcan.spigot.check.impl.combat.autoclicker.AutoClickerK;
import me.frep.vulcan.spigot.check.impl.combat.autoclicker.AutoClickerL;
import me.frep.vulcan.spigot.check.impl.combat.autoclicker.AutoClickerM;
import me.frep.vulcan.spigot.check.impl.combat.autoclicker.AutoClickerN;
import me.frep.vulcan.spigot.check.impl.combat.autoclicker.AutoClickerO;
import me.frep.vulcan.spigot.check.impl.combat.autoclicker.AutoClickerP;
import me.frep.vulcan.spigot.check.impl.combat.autoclicker.AutoClickerQ;
import me.frep.vulcan.spigot.check.impl.combat.autoclicker.AutoClickerR;
import me.frep.vulcan.spigot.check.impl.combat.autoclicker.AutoClickerS;
import me.frep.vulcan.spigot.check.impl.combat.autoclicker.AutoClickerT;
import me.frep.vulcan.spigot.check.impl.combat.criticals.CriticalsA;
import me.frep.vulcan.spigot.check.impl.combat.criticals.CriticalsB;
import me.frep.vulcan.spigot.check.impl.combat.fastbow.FastBowA;
import me.frep.vulcan.spigot.check.impl.combat.hitbox.HitboxA;
import me.frep.vulcan.spigot.check.impl.combat.hitbox.HitboxB;
import me.frep.vulcan.spigot.check.impl.combat.killaura.KillAuraA;
import me.frep.vulcan.spigot.check.impl.combat.killaura.KillAuraB;
import me.frep.vulcan.spigot.check.impl.combat.killaura.KillAuraC;
import me.frep.vulcan.spigot.check.impl.combat.killaura.KillAuraD;
import me.frep.vulcan.spigot.check.impl.combat.killaura.KillAuraJ;
import me.frep.vulcan.spigot.check.impl.combat.killaura.KillAuraK;
import me.frep.vulcan.spigot.check.impl.combat.killaura.KillAuraL;
import me.frep.vulcan.spigot.check.impl.combat.reach.ReachA;
import me.frep.vulcan.spigot.check.impl.combat.reach.ReachB;
import me.frep.vulcan.spigot.check.impl.combat.velocity.VelocityA;
import me.frep.vulcan.spigot.check.impl.combat.velocity.VelocityB;
import me.frep.vulcan.spigot.check.impl.combat.velocity.VelocityC;
import me.frep.vulcan.spigot.check.impl.combat.velocity.VelocityD;
import me.frep.vulcan.spigot.check.impl.movement.antilevitation.AntiLevitationA;
import me.frep.vulcan.spigot.check.impl.movement.boatfly.BoatFlyA;
import me.frep.vulcan.spigot.check.impl.movement.boatfly.BoatFlyB;
import me.frep.vulcan.spigot.check.impl.movement.boatfly.BoatFlyC;
import me.frep.vulcan.spigot.check.impl.movement.elytra.ElytraA;
import me.frep.vulcan.spigot.check.impl.movement.elytra.ElytraB;
import me.frep.vulcan.spigot.check.impl.movement.elytra.ElytraC;
import me.frep.vulcan.spigot.check.impl.movement.elytra.ElytraF;
import me.frep.vulcan.spigot.check.impl.movement.elytra.ElytraG;
import me.frep.vulcan.spigot.check.impl.movement.elytra.ElytraI;
import me.frep.vulcan.spigot.check.impl.movement.elytra.ElytraK;
import me.frep.vulcan.spigot.check.impl.movement.elytra.ElytraL;
import me.frep.vulcan.spigot.check.impl.movement.elytra.ElytraM;
import me.frep.vulcan.spigot.check.impl.movement.elytra.ElytraN;
import me.frep.vulcan.spigot.check.impl.movement.entityflight.EntityFlightA;
import me.frep.vulcan.spigot.check.impl.movement.entityflight.EntityFlightB;
import me.frep.vulcan.spigot.check.impl.movement.entityspeed.EntitySpeedA;
import me.frep.vulcan.spigot.check.impl.movement.fastclimb.FastClimbA;
import me.frep.vulcan.spigot.check.impl.movement.flight.FlightA;
import me.frep.vulcan.spigot.check.impl.movement.flight.FlightB;
import me.frep.vulcan.spigot.check.impl.movement.flight.FlightC;
import me.frep.vulcan.spigot.check.impl.movement.flight.FlightD;
import me.frep.vulcan.spigot.check.impl.movement.flight.FlightE;
import me.frep.vulcan.spigot.check.impl.movement.flight.FlightF;
import me.frep.vulcan.spigot.check.impl.movement.jesus.JesusA;
import me.frep.vulcan.spigot.check.impl.movement.jesus.JesusB;
import me.frep.vulcan.spigot.check.impl.movement.jesus.JesusC;
import me.frep.vulcan.spigot.check.impl.movement.jesus.JesusD;
import me.frep.vulcan.spigot.check.impl.movement.jesus.JesusE;
import me.frep.vulcan.spigot.check.impl.movement.jump.JumpA;
import me.frep.vulcan.spigot.check.impl.movement.jump.JumpB;
import me.frep.vulcan.spigot.check.impl.movement.jump.JumpC;
import me.frep.vulcan.spigot.check.impl.movement.motion.MotionA;
import me.frep.vulcan.spigot.check.impl.movement.motion.MotionB;
import me.frep.vulcan.spigot.check.impl.movement.motion.MotionC;
import me.frep.vulcan.spigot.check.impl.movement.motion.MotionE;
import me.frep.vulcan.spigot.check.impl.movement.nosaddle.NoSaddleA;
import me.frep.vulcan.spigot.check.impl.movement.noslow.NoSlowA;
import me.frep.vulcan.spigot.check.impl.movement.noslow.NoSlowB;
import me.frep.vulcan.spigot.check.impl.movement.noslow.NoSlowC;
import me.frep.vulcan.spigot.check.impl.movement.speed.SpeedA;
import me.frep.vulcan.spigot.check.impl.movement.speed.SpeedB;
import me.frep.vulcan.spigot.check.impl.movement.speed.SpeedC;
import me.frep.vulcan.spigot.check.impl.movement.speed.SpeedD;
import me.frep.vulcan.spigot.check.impl.movement.speed.SpeedE;
import me.frep.vulcan.spigot.check.impl.movement.sprint.SprintA;
import me.frep.vulcan.spigot.check.impl.movement.step.StepA;
import me.frep.vulcan.spigot.check.impl.movement.step.StepC;
import me.frep.vulcan.spigot.check.impl.movement.strafe.StrafeA;
import me.frep.vulcan.spigot.check.impl.movement.vclip.VClipA;
import me.frep.vulcan.spigot.check.impl.movement.wallclimb.WallClimbA;
import me.frep.vulcan.spigot.check.impl.player.airplace.AirPlaceA;
import me.frep.vulcan.spigot.check.impl.player.badpackets.BadPackets5;
import me.frep.vulcan.spigot.check.impl.player.badpackets.BadPackets6;
import me.frep.vulcan.spigot.check.impl.player.badpackets.BadPackets7;
import me.frep.vulcan.spigot.check.impl.player.badpackets.BadPackets8;
import me.frep.vulcan.spigot.check.impl.player.badpackets.BadPackets9;
import me.frep.vulcan.spigot.check.impl.player.badpackets.BadPacketsA;
import me.frep.vulcan.spigot.check.impl.player.badpackets.BadPacketsB;
import me.frep.vulcan.spigot.check.impl.player.badpackets.BadPacketsC;
import me.frep.vulcan.spigot.check.impl.player.badpackets.BadPacketsD;
import me.frep.vulcan.spigot.check.impl.player.badpackets.BadPacketsE;
import me.frep.vulcan.spigot.check.impl.player.badpackets.BadPacketsF;
import me.frep.vulcan.spigot.check.impl.player.badpackets.BadPacketsG;
import me.frep.vulcan.spigot.check.impl.player.badpackets.BadPacketsH;
import me.frep.vulcan.spigot.check.impl.player.badpackets.BadPacketsI;
import me.frep.vulcan.spigot.check.impl.player.badpackets.BadPacketsJ;
import me.frep.vulcan.spigot.check.impl.player.badpackets.BadPacketsK;
import me.frep.vulcan.spigot.check.impl.player.badpackets.BadPacketsM;
import me.frep.vulcan.spigot.check.impl.player.badpackets.BadPacketsN;
import me.frep.vulcan.spigot.check.impl.player.badpackets.BadPacketsO;
import me.frep.vulcan.spigot.check.impl.player.badpackets.BadPacketsP;
import me.frep.vulcan.spigot.check.impl.player.badpackets.BadPacketsQ;
import me.frep.vulcan.spigot.check.impl.player.badpackets.BadPacketsR;
import me.frep.vulcan.spigot.check.impl.player.badpackets.BadPacketsT;
import me.frep.vulcan.spigot.check.impl.player.badpackets.BadPacketsV;
import me.frep.vulcan.spigot.check.impl.player.badpackets.BadPacketsW;
import me.frep.vulcan.spigot.check.impl.player.badpackets.BadPacketsX;
import me.frep.vulcan.spigot.check.impl.player.badpackets.BadPacketsY;
import me.frep.vulcan.spigot.check.impl.player.badpackets.BadPacketsZ;
import me.frep.vulcan.spigot.check.impl.player.baritone.BaritoneA;
import me.frep.vulcan.spigot.check.impl.player.baritone.BaritoneB;
import me.frep.vulcan.spigot.check.impl.player.fastbreak.FastBreakA;
import me.frep.vulcan.spigot.check.impl.player.fastplace.FastPlaceA;
import me.frep.vulcan.spigot.check.impl.player.ghosthand.GhostHandA;
import me.frep.vulcan.spigot.check.impl.player.groundspoof.GroundSpoofA;
import me.frep.vulcan.spigot.check.impl.player.groundspoof.GroundSpoofB;
import me.frep.vulcan.spigot.check.impl.player.groundspoof.GroundSpoofC;
import me.frep.vulcan.spigot.check.impl.player.improbable.ImprobableA;
import me.frep.vulcan.spigot.check.impl.player.improbable.ImprobableB;
import me.frep.vulcan.spigot.check.impl.player.improbable.ImprobableC;
import me.frep.vulcan.spigot.check.impl.player.improbable.ImprobableD;
import me.frep.vulcan.spigot.check.impl.player.improbable.ImprobableE;
import me.frep.vulcan.spigot.check.impl.player.improbable.ImprobableF;
import me.frep.vulcan.spigot.check.impl.player.invalid.InvalidA;
import me.frep.vulcan.spigot.check.impl.player.invalid.InvalidB;
import me.frep.vulcan.spigot.check.impl.player.invalid.InvalidC;
import me.frep.vulcan.spigot.check.impl.player.invalid.InvalidE;
import me.frep.vulcan.spigot.check.impl.player.invalid.InvalidF;
import me.frep.vulcan.spigot.check.impl.player.invalid.InvalidI;
import me.frep.vulcan.spigot.check.impl.player.invalid.InvalidJ;
import me.frep.vulcan.spigot.check.impl.player.scaffold.ScaffoldA;
import me.frep.vulcan.spigot.check.impl.player.scaffold.ScaffoldB;
import me.frep.vulcan.spigot.check.impl.player.scaffold.ScaffoldC;
import me.frep.vulcan.spigot.check.impl.player.scaffold.ScaffoldD;
import me.frep.vulcan.spigot.check.impl.player.scaffold.ScaffoldE;
import me.frep.vulcan.spigot.check.impl.player.scaffold.ScaffoldF;
import me.frep.vulcan.spigot.check.impl.player.scaffold.ScaffoldG;
import me.frep.vulcan.spigot.check.impl.player.scaffold.ScaffoldH;
import me.frep.vulcan.spigot.check.impl.player.scaffold.ScaffoldI;
import me.frep.vulcan.spigot.check.impl.player.scaffold.ScaffoldJ;
import me.frep.vulcan.spigot.check.impl.player.scaffold.ScaffoldK;
import me.frep.vulcan.spigot.check.impl.player.scaffold.ScaffoldM;
import me.frep.vulcan.spigot.check.impl.player.scaffold.ScaffoldN;
import me.frep.vulcan.spigot.check.impl.player.timer.TimerA;
import me.frep.vulcan.spigot.check.impl.player.timer.TimerD;
import me.frep.vulcan.spigot.check.impl.player.tower.TowerA;
import me.frep.vulcan.spigot.config.Config;
import me.frep.vulcan.spigot.data.PlayerData;

public class CheckManager {
   public static final List CONSTRUCTORS = new ArrayList();
   public static final Class[] CHECKS = new Class[]{
      AimA.class,
      AimB.class,
      AimC.class,
      AimD.class,
      AimE.class,
      AimF.class,
      AimG.class,
      AimH.class,
      AimI.class,
      AimK.class,
      AimL.class,
      AimN.class,
      AimO.class,
      AimP.class,
      AimQ.class,
      AimS.class,
      AimU.class,
      AimW.class,
      AimX.class,
      AimY.class,
      AutoBlockA.class,
      AutoBlockB.class,
      AutoBlockC.class,
      AutoBlockD.class,
      AutoClickerA.class,
      AutoClickerB.class,
      AutoClickerC.class,
      AutoClickerD.class,
      AutoClickerE.class,
      AutoClickerF.class,
      AutoClickerG.class,
      AutoClickerH.class,
      AutoClickerI.class,
      AutoClickerJ.class,
      AutoClickerK.class,
      AutoClickerL.class,
      AutoClickerM.class,
      AutoClickerN.class,
      AutoClickerO.class,
      AutoClickerP.class,
      AutoClickerQ.class,
      AutoClickerR.class,
      AutoClickerS.class,
      AutoClickerT.class,
      FastBowA.class,
      HitboxA.class,
      HitboxB.class,
      KillAuraA.class,
      KillAuraB.class,
      KillAuraC.class,
      KillAuraD.class,
      KillAuraJ.class,
      KillAuraK.class,
      KillAuraL.class,
      ReachA.class,
      ReachB.class,
      VelocityA.class,
      VelocityB.class,
      VelocityC.class,
      VelocityD.class,
      BoatFlyA.class,
      BoatFlyB.class,
      BoatFlyC.class,
      AntiLevitationA.class,
      NoSaddleA.class,
      EntitySpeedA.class,
      EntityFlightA.class,
      EntityFlightB.class,
      GhostHandA.class,
      ElytraA.class,
      ElytraB.class,
      ElytraC.class,
      ElytraF.class,
      ElytraG.class,
      ElytraI.class,
      ElytraK.class,
      ElytraL.class,
      ElytraM.class,
      ElytraN.class,
      CriticalsA.class,
      CriticalsB.class,
      FastClimbA.class,
      FlightA.class,
      FlightB.class,
      FlightC.class,
      FlightD.class,
      FlightE.class,
      FlightF.class,
      JesusA.class,
      JesusB.class,
      JesusC.class,
      JesusD.class,
      JesusE.class,
      JumpA.class,
      JumpB.class,
      JumpC.class,
      MotionA.class,
      MotionB.class,
      MotionC.class,
      MotionE.class,
      NoSlowA.class,
      NoSlowB.class,
      NoSlowC.class,
      SpeedA.class,
      SpeedB.class,
      SpeedC.class,
      SpeedD.class,
      SpeedE.class,
      StepA.class,
      StepC.class,
      SprintA.class,
      StrafeA.class,
      WallClimbA.class,
      BaritoneA.class,
      BaritoneB.class,
      BadPackets5.class,
      BadPackets6.class,
      BadPackets7.class,
      BadPackets8.class,
      BadPackets9.class,
      BadPacketsA.class,
      BadPacketsB.class,
      BadPacketsC.class,
      BadPacketsD.class,
      BadPacketsE.class,
      BadPacketsF.class,
      BadPacketsG.class,
      BadPacketsH.class,
      BadPacketsI.class,
      BadPacketsJ.class,
      BadPacketsK.class,
      BadPacketsM.class,
      BadPacketsN.class,
      BadPacketsO.class,
      BadPacketsP.class,
      BadPacketsQ.class,
      BadPacketsR.class,
      BadPacketsT.class,
      BadPacketsV.class,
      BadPacketsW.class,
      BadPacketsX.class,
      BadPacketsY.class,
      BadPacketsZ.class,
      FastPlaceA.class,
      FastBreakA.class,
      GroundSpoofA.class,
      GroundSpoofB.class,
      GroundSpoofC.class,
      ImprobableA.class,
      ImprobableB.class,
      ImprobableC.class,
      ImprobableD.class,
      ImprobableE.class,
      ImprobableF.class,
      InvalidA.class,
      InvalidB.class,
      InvalidC.class,
      InvalidE.class,
      InvalidF.class,
      InvalidI.class,
      InvalidJ.class,
      VClipA.class,
      AirPlaceA.class,
      ScaffoldA.class,
      ScaffoldB.class,
      ScaffoldC.class,
      ScaffoldD.class,
      ScaffoldE.class,
      ScaffoldF.class,
      ScaffoldG.class,
      ScaffoldH.class,
      ScaffoldI.class,
      ScaffoldJ.class,
      ScaffoldK.class,
      ScaffoldM.class,
      ScaffoldN.class,
      TimerA.class,
      TimerD.class,
      TowerA.class
   };
   private static String[] Vulcan_G = new String[]{null, null};
   private static final long a = 68699860624524L;

   public static List<AbstractCheck> loadChecks(PlayerData playerData, long var1) {
      long var7 = var1;
      var7 = a ^ var7;
      long xorValue = var7 ^ 117883716381064L;
      int var9 = (int)((var7 ^ 117883716381064L) >>> 32);
      int var10 = (int)(xorValue << 32 >>> 32);
      getCheckManagerControlState();
      ArrayList<AbstractCheck> arrayList = new ArrayList<>();

      for (Constructor constructor : ((java.lang.Iterable<Constructor>) (java.lang.Iterable<?>) CONSTRUCTORS)) {
         try {
            arrayList.add((AbstractCheck)constructor.newInstance(playerData));
         } catch (Exception exception) {
            String var10000 = "Failed to load checks for ";

            java.lang.Integer var10004Arg0 = null;
            final java.lang.String var10004Arg1 = (var10000 + playerData.getUsername());
            final java.lang.Integer var10004Arg2 = var10;
            var10004Arg0 = var9;

            ServerUtil.logError(var10004Arg0, var10004Arg1, var10004Arg2);
            exception.printStackTrace();
         }
      }

      return arrayList;
   }

   public static void setup(long var0) {
      long var5 = var0;
      var5 = a ^ var5;
      long xorValue2 = var5 ^ 8300548492871L;
      long xorValue3 = var5 ^ 51743356120544L;
      int var9 = (int)((var5 ^ 51743356120544L) >>> 32);
      int var10 = (int)(xorValue3 << 32 >>> 32);
      Class[] checks2 = CHECKS;
      getCheckManagerControlState();

      for (Class javaType : checks2) {
         if (!javaType.isAnnotationPresent(CheckInfo.class)) {
            java.lang.Integer var10004Arg0_ = null;
            final java.lang.String var10004Arg1_ = "Failed to load check of class " + javaType.getSimpleName() + " [CheckInfo not present]";
            final java.lang.Integer var10004Arg2_ = var10;
            var10004Arg0_ = var9;

            ServerUtil.logError(var10004Arg0_, var10004Arg1_, var10004Arg2_);
         } else {
            CheckInfo checkInfo = ((CheckInfo) javaType.getAnnotation(CheckInfo.class));
            String var17 = (checkInfo.name() + checkInfo.type()).replace(" ", "");
            if (Vulcan.INSTANCE.method_4e4356ff6d51()
               && method_1ecf3bd10635(javaType, (Long)xorValue2)) {
               Vulcan.INSTANCE
               .log(
                  "Did not load " + var17 + " because currently incompatible on Folia! We are working on this and it will be fixed in a future update!"
               );
               continue;
            }

            if ((Boolean)Config.ENABLED_CHECKS.get(var17)) {
               try {
                  CONSTRUCTORS.add(javaType.getConstructor(PlayerData.class));
               } catch (NoSuchMethodException noSuchMethodException) {
                  noSuchMethodException.printStackTrace();
               }
            }
         }
      }
   }

   private static boolean method_1ecf3bd10635(Class javaType2, long var1) {
      getCheckManagerControlState();
      return javaType2 == BoatFlyA.class
      || javaType2 == BoatFlyB.class
      || javaType2 == BoatFlyC.class
      || javaType2 == EntityFlightA.class
      || javaType2 == EntityFlightB.class
      || javaType2 == EntitySpeedA.class
      || javaType2 == NoSaddleA.class;
   }

   public static void setCheckManagerControlState(String[] stringArray) {
      Vulcan_G = stringArray;
   }

   // Legacy entry retained for reflective and external callers.
   public static void method_7016834d07a4(String[] stringArray) {
      setCheckManagerControlState(stringArray);
   }

   public static String[] getCheckManagerControlState() {
      return Vulcan_G;
   }

   // Legacy entry retained for reflective and external callers.
   public static String[] method_deb98439cd28() {
      return getCheckManagerControlState();
   }

   private static Exception a(Exception exception2) {
      return exception2;
   }
}
