package me.frep.vulcan.spigot.data.processor;

import java.lang.invoke.MethodHandles;
import java.util.ArrayDeque;
import java.util.Collection;
import me.frep.vulcan.spigot.util.value.Values;
import me.frep.vulcan.spigot.PermutedKeyState;
import me.frep.vulcan.spigot.Vulcan;
import me.frep.vulcan.spigot.data.PlayerData;
import me.frep.vulcan.spigot.util.MathUtil;
import org.bukkit.util.Vector;

public class RotationProcessor {
   private final PlayerData data;
   private float yaw;
   private float pitch;
   private float lastYaw;
   private float lastPitch;
   private float deltaYaw;
   private float deltaPitch;
   private float lastDeltaYaw;
   private float lastDeltaPitch;
   private float yawAccel;
   private float pitchAccel;
   private float lastYawAccel;
   private float lastPitchAccel;
   private float rawMouseDeltaX;
   private float rawMouseDeltaY;
   private float fuckedPredictedPitch;
   private float fuckedPredictedYaw;
   private float lastFuckedPredictedPitch;
   private float lastFuckedPredictedYaw;
   private boolean invalidRate;
   private boolean invalidSensitivity;
   private boolean cinematic;
   private double finalSensitivity;
   private double mcpSensitivity;
   private final ArrayDeque sensitivitySamples = new ArrayDeque();
   private int sensitivity;
   private int lastRate;
   private int lastInvalidSensitivity;
   private int lastCinematic;
   private int mouseDeltaX;
   private int mouseDeltaY;
   private static int[] Vulcan_g;
   private static final long a = PermutedKeyState.createTransform(-8061935203601803200L, 2592152395433866133L, MethodHandles.lookup().lookupClass()).advanceAndExtract(131159419499331L);

   public RotationProcessor(PlayerData playerData) {
      this.data = playerData;
   }

   public void handle(float var1, float var2, long var3) {
      long var10 = var3;
      var10 = a ^ var10;
      long xorValue = var10 ^ 100290618353811L;
      long xorValue2 = var10 ^ 114449596434705L;
      this.lastYaw = this.yaw;
      this.lastPitch = this.pitch;
      this.yaw = var1;

      this.pitch = var2;
      this.lastDeltaYaw = this.deltaYaw;
      this.lastDeltaPitch = this.deltaPitch;
      this.deltaYaw = Math.abs(var1 - this.lastYaw);
      this.deltaPitch = Math.abs(var2 - this.lastPitch);
      this.lastPitchAccel = this.pitchAccel;
      this.lastYawAccel = this.yawAccel;
      this.yawAccel = Math.abs(this.deltaYaw - this.lastDeltaYaw);
      this.pitchAccel = Math.abs(this.deltaPitch - this.lastDeltaPitch);
      float var18 = (float)this.mcpSensitivity * 0.6F + 0.2F;
      float var19 = var18 * var18 * var18 * 1.2F;
      this.rawMouseDeltaX = this.deltaYaw / var19;
      this.rawMouseDeltaY = this.deltaPitch / var19;
      this.mouseDeltaX = (int)(this.deltaYaw / var19);
      this.mouseDeltaY = (int)(this.deltaPitch / var19);

      this.processCinematic((Long)xorValue);
      float var22 = this.deltaYaw * 1.073742F + (float)(this.deltaYaw + 0.15);
      float var23 = this.deltaPitch * 1.073742F - (float)(this.deltaPitch - 0.15);
      float var24 = Math.abs(this.deltaPitch - var23);
      float var25 = Math.abs(this.deltaYaw - var22);
      this.lastFuckedPredictedPitch = this.fuckedPredictedPitch;
      this.lastFuckedPredictedYaw = this.fuckedPredictedYaw;
      this.fuckedPredictedPitch = Math.abs(this.deltaPitch - var24);
      this.fuckedPredictedYaw = Math.abs(this.deltaYaw - var25);
      if (this.deltaPitch > 0.1 && this.deltaPitch < 25.0F) {
         this.processSensitivity((Long)xorValue2);
      }
   }

   public boolean hasValidSensitivity(long var1) {
      long var7 = var1;
      var7 = a ^ var7;
      return this.sensitivity > 0 && this.sensitivity < 200;
   }

   private void processCinematic(long var1) {
      long var7 = var1;
      var7 = a ^ var7;

      int ticks = Vulcan.INSTANCE.getTickManager().getTicks();
      float var11 = Math.abs(this.deltaYaw - this.lastDeltaYaw);
      float var12 = Math.abs(this.deltaPitch - this.lastDeltaPitch);
      float var13 = Math.abs(var11 - this.deltaYaw);

      float var14 = Math.abs(var12 - this.deltaPitch);
      if (var13 > 1.0 && var14 > 1.0) {
         this.lastRate = ticks;
      }

      if (this.deltaPitch < 20.0F && this.finalSensitivity < 0.0) {
         this.lastInvalidSensitivity = ticks;
      }

      if (this.invalidRate && this.invalidSensitivity) {
         this.lastCinematic = ticks;
      }

      this.invalidRate = ticks - this.lastRate > 3;
      this.invalidSensitivity = ticks - this.lastInvalidSensitivity < 3;
      this.cinematic = ticks - this.lastCinematic < 8;
   }

   private void processSensitivity(long var1) {
      long var7 = var1;
      var7 = a ^ var7;
      long xorValue3 = var7 ^ 90658017487022L;
      long xorValue4 = var7 ^ 24660448171542L;
      long xorValue5 = var7 ^ 140131622855112L;

      double deltaPitch2 = this.deltaPitch;

      final java.lang.Double lastDeltaPitch2 = (double)this.lastDeltaPitch;
      java.lang.Double var10005Arg1 = deltaPitch2;
      java.lang.Long var10005Arg0 = xorValue3;

      float gcd = (float)MathUtil.getGcd(var10005Arg0, var10005Arg1, lastDeltaPitch2);
      double var17 = Math.cbrt(0.8333 * gcd);

      double finalSensitivity2 = (1.666 * var17 - 0.3333) * 200.0;
      this.finalSensitivity = finalSensitivity2;
      this.sensitivitySamples.add((int)finalSensitivity2);
      if (this.sensitivitySamples.size() != 40) { return; }

      final java.lang.Long var24Arg1 = xorValue5;
      this.sensitivity = MathUtil.getMode((Collection)((java.lang.Object) this.sensitivitySamples), var24Arg1);

      if (this.hasValidSensitivity((Long)xorValue4)) {
         this.mcpSensitivity = (Double)Values.SENSITIVITY_MCP_VALUES.get(this.sensitivity);
      }

      this.sensitivitySamples.clear();
   }

   public boolean hasTooLowSensitivity(long var1) {
      long var7 = var1;
      var7 = a ^ var7;
      return this.sensitivity >= 0 && this.sensitivity < 50;
   }

   public float getMovementAngle() {
      double deltaX = this.data.getPositionProcessor().getDeltaX();

      double deltaZ = this.data.getPositionProcessor().getDeltaZ();
      Vector vector = new Vector(deltaX, 0.0, deltaZ);
      Vector vector2 = new Vector(
         -Math.sin(this.yaw * (float) Math.PI / 180.0F) * 1.0 * 0.5, 0.0, Math.cos(this.yaw * (float) Math.PI / 180.0F) * 1.0 * 0.5
      );
      return vector.angle(vector2);
   }

   public PlayerData getData() {
      return this.data;
   }

   public float getYaw() {
      return this.yaw;
   }

   public float getPitch() {
      return this.pitch;
   }

   public float getLastYaw() {
      return this.lastYaw;
   }

   public float getLastPitch() {
      return this.lastPitch;
   }

   public float getDeltaYaw() {
      return this.deltaYaw;
   }

   public float getDeltaPitch() {
      return this.deltaPitch;
   }

   public float getLastDeltaYaw() {
      return this.lastDeltaYaw;
   }

   public float getLastDeltaPitch() {
      return this.lastDeltaPitch;
   }

   public float getYawAccel() {
      return this.yawAccel;
   }

   public float getPitchAccel() {
      return this.pitchAccel;
   }

   public float getLastYawAccel() {
      return this.lastYawAccel;
   }

   public float getLastPitchAccel() {
      return this.lastPitchAccel;
   }

   public float getRawMouseDeltaX() {
      return this.rawMouseDeltaX;
   }

   public float getRawMouseDeltaY() {
      return this.rawMouseDeltaY;
   }

   public float getFuckedPredictedPitch() {
      return this.fuckedPredictedPitch;
   }

   public float getFuckedPredictedYaw() {
      return this.fuckedPredictedYaw;
   }

   public float getLastFuckedPredictedPitch() {
      return this.lastFuckedPredictedPitch;
   }

   public float getLastFuckedPredictedYaw() {
      return this.lastFuckedPredictedYaw;
   }

   public boolean isInvalidRate() {
      return this.invalidRate;
   }

   public boolean isInvalidSensitivity() {
      return this.invalidSensitivity;
   }

   public boolean isCinematic() {
      return this.cinematic;
   }

   public double getFinalSensitivity() {
      return this.finalSensitivity;
   }

   public double getMcpSensitivity() {
      return this.mcpSensitivity;
   }

   public ArrayDeque getSensitivitySamples() {
      return this.sensitivitySamples;
   }

   public int getSensitivity() {
      return this.sensitivity;
   }

   public int getLastRate() {
      return this.lastRate;
   }

   public int getLastInvalidSensitivity() {
      return this.lastInvalidSensitivity;
   }

   public int getLastCinematic() {
      return this.lastCinematic;
   }

   public int getMouseDeltaX() {
      return this.mouseDeltaX;
   }

   public int getMouseDeltaY() {
      return this.mouseDeltaY;
   }

   public static void setRotationProcessorControlState(int[] intArray) {
      Vulcan_g = intArray;
   }

   // Legacy entry retained for reflective and external callers.
   public static void method_ad191f997170(int[] intArray) {
      setRotationProcessorControlState(intArray);
   }

   public static int[] getRotationProcessorControlState() {
      return Vulcan_g;
   }

   // Legacy entry retained for reflective and external callers.
   public static int[] method_42adf2bbe2e0() {
      return getRotationProcessorControlState();
   }

   private static RuntimeException a(RuntimeException runtimeException) {
      return runtimeException;
   }
}
