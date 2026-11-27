package me.frep.vulcan.spigot.check.data;

import java.util.List;
import me.frep.vulcan.api.check.ICheckData;

public class CheckData implements ICheckData {
   private boolean enabled;
   private boolean punishable;
   private boolean broadcastPunishment;
   private boolean hotbarShuffle;
   private boolean randomRotation;
   private boolean Vulcan_j;
   private boolean Vulcan_m;
   private boolean Vulcan_z;
   private int maxViolations;
   private int alertInterval;
   private int minimumVlToNotify;
   private int maximumPing;
   private int randomRotationMinimumVl;
   private int hotbarShuffleMinimumVl;
   private int randomRotationInterval;
   private int hotbarShuffleInterval;
   private double minimumTps;
   private double maxBuffer;
   private double bufferDecay;
   private double bufferMultiple;
   private List<String> punishmentCommands;
   private String checkName;
   private static int Vulcan_b = 94;
   private static final long a = 23445596270639L;

   public CheckData(String checkName) {
      this.checkName = checkName;
   }

   @Override
   public String toString() {
      return "{checkName=" + this.checkName + " enabled=" + this.enabled + " punishable=" + this.punishable + " broadcastPunishment=" + this.broadcastPunishment + "}";
   }

   @Override
   public boolean isEnabled() {
      return this.enabled;
   }

   @Override
   public boolean isPunishable() {
      return this.punishable;
   }

   @Override
   public boolean isBroadcastPunishment() {
      return this.broadcastPunishment;
   }

   @Override
   public boolean isHotbarShuffle() {
      return this.hotbarShuffle;
   }

   @Override
   public boolean isRandomRotation() {
      return this.randomRotation;
   }

   @Override
   public int getMaxViolations() {
      return this.maxViolations;
   }

   @Override
   public int getAlertInterval() {
      return this.alertInterval;
   }

   @Override
   public int getMinimumVlToNotify() {
      return this.minimumVlToNotify;
   }

   @Override
   public int getMaxPing() {
      return this.maximumPing;
   }

   @Override
   public int getMinimumVlToRandomlyRotate() {
      return this.randomRotationMinimumVl;
   }

   @Override
   public int getMinimumVlToShuffleHotbar() {
      return this.hotbarShuffleMinimumVl;
   }

   @Override
   public double getMinimumTps() {
      return this.minimumTps;
   }

   @Override
   public double getMaxBuffer() {
      return this.maxBuffer;
   }

   @Override
   public double getBufferDecay() {
      return this.bufferDecay;
   }

   @Override
   public double getBufferMultiple() {
      return this.bufferMultiple;
   }

   @Override
   public List<String> getPunishmentCommands() {
      return this.punishmentCommands;
   }

   @Override
   public int getRandomRotationInterval() {
      return this.randomRotationInterval;
   }

   public boolean method_e10218415f2e() {
      return this.Vulcan_j;
   }

   public boolean method_00f182505dec() {
      return this.Vulcan_m;
   }

   public boolean method_7ce9b3728a5a() {
      return this.Vulcan_z;
   }

   public int getMaximumPing() {
      return this.maximumPing;
   }

   public int getRandomRotationMinimumVl() {
      return this.randomRotationMinimumVl;
   }

   public int getHotbarShuffleMinimumVl() {
      return this.hotbarShuffleMinimumVl;
   }

   public int getHotbarShuffleInterval() {
      return this.hotbarShuffleInterval;
   }

   public String getCheckName() {
      return this.checkName;
   }

   public void setEnabled(boolean enabled) {
      this.enabled = enabled;
   }

   public void setPunishable(boolean punishable) {
      this.punishable = punishable;
   }

   public void setBroadcastPunishment(boolean broadcastPunishment) {
      this.broadcastPunishment = broadcastPunishment;
   }

   public void setHotbarShuffle(boolean hotbarShuffle) {
      this.hotbarShuffle = hotbarShuffle;
   }

   public void setRandomRotation(boolean randomRotation) {
      this.randomRotation = randomRotation;
   }

   public void method_1173c48e35d2(boolean var1) {
      this.Vulcan_j = var1;
   }

   public void method_411645e75058(boolean var1) {
      this.Vulcan_m = var1;
   }

   public void method_da3c67f919b0(boolean var1) {
      this.Vulcan_z = var1;
   }

   public void setMaxViolations(int maxViolations) {
      this.maxViolations = maxViolations;
   }

   public void setAlertInterval(int alertInterval) {
      this.alertInterval = alertInterval;
   }

   public void setMinimumVlToNotify(int minimumVlToNotify) {
      this.minimumVlToNotify = minimumVlToNotify;
   }

   public void setMaximumPing(int maximumPing) {
      this.maximumPing = maximumPing;
   }

   public void setRandomRotationMinimumVl(int randomRotationMinimumVl) {
      this.randomRotationMinimumVl = randomRotationMinimumVl;
   }

   public void setHotbarShuffleMinimumVl(int hotbarShuffleMinimumVl) {
      this.hotbarShuffleMinimumVl = hotbarShuffleMinimumVl;
   }

   public void setRandomRotationInterval(int randomRotationInterval) {
      this.randomRotationInterval = randomRotationInterval;
   }

   public void setHotbarShuffleInterval(int hotbarShuffleInterval) {
      this.hotbarShuffleInterval = hotbarShuffleInterval;
   }

   public void setMinimumTps(double minimumTps) {
      this.minimumTps = minimumTps;
   }

   public void setMaxBuffer(double maxBuffer) {
      this.maxBuffer = maxBuffer;
   }

   public void setBufferDecay(double bufferDecay) {
      this.bufferDecay = bufferDecay;
   }

   public void setBufferMultiple(double bufferMultiple) {
      this.bufferMultiple = bufferMultiple;
   }

   public void setPunishmentCommands(List<String> punishmentCommands) {
      this.punishmentCommands = punishmentCommands;
   }

   public void setCheckName(String checkName) {
      this.checkName = checkName;
   }

   public static void setCheckDataControlState(int var0) {
      Vulcan_b = var0;
   }

   // Legacy entry retained for reflective and external callers.
   public static void method_ef8b0b0048ca(int var0) {
      setCheckDataControlState(var0);
   }

   public static int getCheckDataControlState() {
      return Vulcan_b;
   }

   // Legacy entry retained for reflective and external callers.
   public static int method_6c90c21adf55() {
      return getCheckDataControlState();
   }

   public static int method_d0201c10cc48() {
      return 0;
   }

   private static RuntimeException a(RuntimeException runtimeException) {
      return runtimeException;
   }
}
