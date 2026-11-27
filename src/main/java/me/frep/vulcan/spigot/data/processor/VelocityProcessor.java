package me.frep.vulcan.spigot.data.processor;
import me.frep.vulcan.spigot.ConfirmationProcessor;
import me.frep.vulcan.spigot.PermutedKeyState;

import com.github.retrooper.packetevents.event.PacketSendEvent;
import com.github.retrooper.packetevents.util.Vector3d;
import com.github.retrooper.packetevents.util.Vector3f;
import com.github.retrooper.packetevents.wrapper.play.client.WrapperPlayClientClientTickEnd;
import com.github.retrooper.packetevents.wrapper.play.client.WrapperPlayClientPlayerFlying;
import com.github.retrooper.packetevents.wrapper.play.server.WrapperPlayServerEntityVelocity;
import com.github.retrooper.packetevents.wrapper.play.server.WrapperPlayServerExplosion;
import java.lang.invoke.MethodHandles;
import java.util.LinkedList;
import me.frep.vulcan.spigot.data.PlayerData;
import me.frep.vulcan.spigot.util.MathUtil;

public class VelocityProcessor {
   private final PlayerData data;
   private final LinkedList<Vector3d> queuedVelocities = new LinkedList<>();
   private final LinkedList<Vector3d> queuedExplosions = new LinkedList<>();
   private boolean hasQueuedVelocity = false;
   private boolean hasQueuedExplosion = false;
   private double maxQueuedVelocityXZ = 0.0;
   private double maxQueuedVelocityY = 0.0;
   private double velocityX = 0.0;
   private double velocityY = 0.0;
   private double velocityZ = 0.0;
   private double velocityXZ = 0.0;
   private double explosionX = 0.0;
   private double explosionY = 0.0;
   private double explosionZ = 0.0;
   private double explosionXZ = 0.0;
   private double totalExplosionY = 0.0;
   private double totalExplosionXZ = 0.0;
   private double retainedPositiveExplosionY = 0.0;
   private double retainedPositiveExplosionXZ = 0.0;
   private double lastEnqueuedVelocityY = 0.0;
   private int sinceVelocityTicks = 0;
   private int sinceExplosionTicks = 0;
   private int sinceVelocityEnqueueTicks = 0;
   private int sinceHighVelocityTicks = 1000;
   private static String[] Vulcan_w;
   private static final long a = PermutedKeyState.createTransform(-2001555553687553726L, -3725538194712242692L, MethodHandles.lookup().lookupClass()).advanceAndExtract(201816907124780L);

   public VelocityProcessor(PlayerData playerData) {
      this.data = playerData;
   }

   public void handleEntityVelocity(WrapperPlayServerEntityVelocity velocityPacket, PacketSendEvent sendEvent, long key) {
      WrapperPlayServerEntityVelocity queuedVelocityPacket = velocityPacket;

      long mixedKey = key;
      mixedKey = a ^ mixedKey;
      long enqueueKey = mixedKey ^ 138405390041283L;

      ConfirmationProcessor transactionProcessor = this.data.getConfirmationProcessor();
      final java.lang.Long boxedEnqueueKey = enqueueKey;
      final java.lang.Runnable enqueueVelocity = ((java.lang.Runnable) (() -> {
            this.lastEnqueuedVelocityY = queuedVelocityPacket.getVelocity().getY();
            this.sinceVelocityEnqueueTicks = 0;
            this.queuedVelocities.add(queuedVelocityPacket.getVelocity());
      }));
      transactionProcessor.runAfterLatestConfirmation((long)(boxedEnqueueKey), (java.lang.Runnable)(enqueueVelocity));
      sendEvent.getTasksAfterSend().add(((java.lang.Runnable) (() -> {
            long postSendKey = (a ^ 93868517590800L) ^ 64176856354942L;

            ConfirmationProcessor postSendProcessor = this.data.getConfirmationProcessor();
            java.lang.Long boxedPostSendKey = null;
            final java.lang.Boolean postSendFlag = false;
            boxedPostSendKey = postSendKey;

            postSendProcessor.sendConfirmation(boxedPostSendKey, postSendFlag);
      })));

      this.data.getConfirmationProcessor().queueConfirmationTask((java.lang.Runnable)((Runnable)(((java.lang.Runnable) (() -> {
            this.data.getPositionProcessor().queuePositionTask((java.lang.Runnable)((Runnable)(((java.lang.Runnable) (this.queuedVelocities::poll)))));
      })))));
   }

   public void handleExplosion(long key, WrapperPlayServerExplosion explosionPacket, PacketSendEvent sendEvent) {
      long mixedKey = key;
      WrapperPlayServerExplosion queuedExplosionPacket = explosionPacket;

      mixedKey = a ^ mixedKey;
      long enqueueKey = mixedKey ^ 11860831394830L;

      Vector3f playerMotion = queuedExplosionPacket.getPlayerMotion();
      if (((playerMotion == null || ((playerMotion.getX() == 0.0F && playerMotion.getY() == 0.0F) && playerMotion.getZ() == 0.0F)) || queuedExplosionPacket.getKnockback() == null)) { return; }

      this.data.getConfirmationProcessor().runAfterLatestConfirmation((long)((Long)enqueueKey), (java.lang.Runnable)((Runnable)(((java.lang.Runnable) (() -> this.queuedExplosions.add(queuedExplosionPacket.getKnockback()))))));
      sendEvent.getTasksAfterSend().add(((java.lang.Runnable) (() -> {
            long postSendKey = (a ^ 83209231863089L) ^ 40323462552159L;

            ConfirmationProcessor postSendProcessor = this.data.getConfirmationProcessor();
            java.lang.Long boxedPostSendKey = null;
            final java.lang.Boolean postSendFlag = false;
            boxedPostSendKey = postSendKey;

            postSendProcessor.sendConfirmation(boxedPostSendKey, postSendFlag);
      })));

      this.data.getConfirmationProcessor().queueConfirmationTask((java.lang.Runnable)((Runnable)(((java.lang.Runnable) (() -> {
            this.data.getPositionProcessor().queuePositionTask((java.lang.Runnable)((Runnable)(((java.lang.Runnable) (this.queuedExplosions::poll)))));
      })))));
   }

   public void handleFlying(long key, WrapperPlayClientPlayerFlying flyingPacket) {
      long mixedKey = key;

      mixedKey = a ^ mixedKey;
      this.hasQueuedVelocity = !this.queuedVelocities.isEmpty();
      this.hasQueuedExplosion = !this.queuedExplosions.isEmpty();

      for (Vector3d queuedVelocity : ((java.lang.Iterable<Vector3d>) (java.lang.Iterable<?>) this.queuedVelocities)) {
         this.velocityX = queuedVelocity.getX();
         this.velocityY = queuedVelocity.getY();
         this.velocityZ = queuedVelocity.getZ();
         this.velocityXZ = Math.hypot(this.velocityX, this.velocityZ);
         this.maxQueuedVelocityY = Math.max(this.maxQueuedVelocityY, queuedVelocity.getY());
         double previousMaxVelocityXZ = this.maxQueuedVelocityXZ;
         double queuedVelocityX = queuedVelocity.getX();
         java.lang.Double boxedVelocityX = null;
         final java.lang.Double boxedVelocityZ = queuedVelocity.getZ();
         boxedVelocityX = queuedVelocityX;

         this.maxQueuedVelocityXZ = Math.max(previousMaxVelocityXZ, MathUtil.hypot(boxedVelocityX, boxedVelocityZ));
         if (this.maxQueuedVelocityXZ > 0.75) {
            this.sinceHighVelocityTicks = 0;
         }
      }

      this.totalExplosionY = 0.0;
      this.totalExplosionXZ = 0.0;

      for (Vector3d queuedExplosion : ((java.lang.Iterable<Vector3d>) (java.lang.Iterable<?>) this.queuedExplosions)) {
         this.explosionX = queuedExplosion.getX();
         this.explosionY = queuedExplosion.getY();
         this.explosionZ = queuedExplosion.getZ();
         this.explosionXZ = Math.hypot(this.explosionX, this.explosionZ);
         this.totalExplosionY = this.totalExplosionY + this.explosionY;
         this.totalExplosionXZ = this.totalExplosionXZ + this.explosionXZ;
      }

      if (this.totalExplosionY > 0.0) {
         this.retainedPositiveExplosionY = this.totalExplosionY;
      }

      if (this.totalExplosionXZ > 0.0) {
         this.retainedPositiveExplosionXZ = this.totalExplosionXZ;
      }

      if (flyingPacket.isOnGround()) {
         this.retainedPositiveExplosionY = 0.0;
      }

      if (this.hasQueuedVelocity) {
         this.sinceVelocityTicks = 0;
      } else {
         this.sinceVelocityTicks++;
      }

      if (this.hasQueuedExplosion) {
         this.sinceExplosionTicks = 0;
      } else {
         this.sinceExplosionTicks++;
      }

      this.sinceVelocityEnqueueTicks++;
      this.sinceHighVelocityTicks++;
   }

   public void handleClientTickEnd(WrapperPlayClientClientTickEnd tickEndPacket) {
   }

   public PlayerData getData() {
      return this.data;
   }

   public LinkedList<Vector3d> getQueuedVelocities() {
      return this.queuedVelocities;
   }

   public LinkedList<Vector3d> getQueuedExplosions() {
      return this.queuedExplosions;
   }

   public boolean hasQueuedVelocity() {
      return this.hasQueuedVelocity;
   }

   public boolean hasQueuedExplosion() {
      return this.hasQueuedExplosion;
   }

   public double getMaxQueuedVelocityXZ() {
      return this.maxQueuedVelocityXZ;
   }

   public double getMaxQueuedVelocityY() {
      return this.maxQueuedVelocityY;
   }

   public double getVelocityX() {
      return this.velocityX;
   }

   public double getVelocityY() {
      return this.velocityY;
   }

   public double getVelocityZ() {
      return this.velocityZ;
   }

   public double getVelocityXZ() {
      return this.velocityXZ;
   }

   public double getExplosionX() {
      return this.explosionX;
   }

   public double getExplosionY() {
      return this.explosionY;
   }

   public double getExplosionZ() {
      return this.explosionZ;
   }

   public double getExplosionXZ() {
      return this.explosionXZ;
   }

   public double getTotalExplosionY() {
      return this.totalExplosionY;
   }

   public double getTotalExplosionXZ() {
      return this.totalExplosionXZ;
   }

   public double getRetainedPositiveExplosionY() {
      return this.retainedPositiveExplosionY;
   }

   public double getRetainedPositiveExplosionXZ() {
      return this.retainedPositiveExplosionXZ;
   }

   public double getLastEnqueuedVelocityY() {
      return this.lastEnqueuedVelocityY;
   }

   public int getSinceVelocityTicks() {
      return this.sinceVelocityTicks;
   }

   public int getSinceExplosionTicks() {
      return this.sinceExplosionTicks;
   }

   public int getSinceVelocityEnqueueTicks() {
      return this.sinceVelocityEnqueueTicks;
   }

   public int getSinceHighVelocityTicks() {
      return this.sinceHighVelocityTicks;
   }

   public static void setVelocityProcessorControlState(String[] stringArray) {
      Vulcan_w = stringArray;
   }

   // Legacy entry retained for reflective and external callers.
   public static void method_2bb6df7c83ce(String[] stringArray) {
      setVelocityProcessorControlState(stringArray);
   }

   public static String[] getVelocityProcessorControlState() {
      return Vulcan_w;
   }

   // Legacy entry retained for reflective and external callers.
   public static String[] method_59079eb980ef() {
      return getVelocityProcessorControlState();
   }

   private static RuntimeException a(RuntimeException runtimeException) {
      return runtimeException;
   }
}
