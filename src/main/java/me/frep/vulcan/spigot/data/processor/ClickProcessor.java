package me.frep.vulcan.spigot.data.processor;
import me.frep.vulcan.spigot.PermutedKeyState;

import java.lang.invoke.MethodHandles;
import java.util.Collection;
import me.frep.vulcan.spigot.check.AbstractCheck;
import me.frep.vulcan.spigot.data.PlayerData;
import me.frep.vulcan.spigot.exempt.type.ExemptType;
import me.frep.vulcan.spigot.util.MathUtil;
import me.frep.vulcan.spigot.exempt.ExemptProcessor;
import me.frep.vulcan.spigot.util.type.EvictingList;

public class ClickProcessor {
   private final PlayerData data;
   private long lastSwing = -1L;
   private long delay;
   private long lastInteractEntity = System.currentTimeMillis();
   private long Vulcan_j = System.currentTimeMillis();
   private long Vulcan_T = System.currentTimeMillis();
   private final EvictingList samples = new EvictingList(20);
   private double cps;
   private double kurtosis;
   private static AbstractCheck[] Vulcan_q;
   private static final long a = PermutedKeyState.createTransform(1787422590049822980L, 8395081302273968106L, MethodHandles.lookup().lookupClass()).advanceAndExtract(81598725826121L);

   public ClickProcessor(PlayerData playerData) {
      this.data = playerData;
   }

   public void handleArmAnimation(long var1) {
      long var7 = var1;
      var7 = a ^ var7;
      long xorValue = var7 ^ 87150162750671L;
      long xorValue2 = var7 ^ 66406240938501L;
      long xorValue3 = var7 ^ 75961970805370L;

      ExemptProcessor exemptProcessor = this.data.getExemptProcessor();
      ExemptType exemptType = ExemptType.AUTOCLICKER_NON_DIG;

      if (exemptProcessor.isExempt((Long)xorValue2, exemptType)) { return; }

      long lastSwing2 = System.currentTimeMillis();
      if (this.lastSwing > 0L) {
         this.delay = lastSwing2 - this.lastSwing;
         this.samples.add(this.delay);

         if (this.samples.isFull((Long)xorValue3)) {
            final java.lang.Long var21Arg0 = xorValue;

            this.cps = MathUtil.getCps(var21Arg0, (Collection)((java.lang.Object) this.samples));
         }
      }

      this.lastSwing = lastSwing2;
   }

   public PlayerData getData() {
      return this.data;
   }

   public long getLastSwing() {
      return this.lastSwing;
   }

   public long getDelay() {
      return this.delay;
   }

   public long getLastInteractEntity() {
      return this.lastInteractEntity;
   }

   public long method_ebc1f8cbde92() {
      return this.Vulcan_j;
   }

   public long method_976aa0125785() {
      return this.Vulcan_T;
   }

   public EvictingList getSamples() {
      return this.samples;
   }

   public double getCps() {
      return this.cps;
   }

   public double getKurtosis() {
      return this.kurtosis;
   }

   public void setLastSwing(long lastSwing3) {
      this.lastSwing = lastSwing3;
   }

   public void setDelay(long delay2) {
      this.delay = delay2;
   }

   public void setLastInteractEntity(long lastInteractEntity2) {
      this.lastInteractEntity = lastInteractEntity2;
   }

   public void method_06ebb690ab46(long var1) {
      this.Vulcan_j = var1;
   }

   public void method_4ed6ced0fe11(long var1) {
      this.Vulcan_T = var1;
   }

   public void setCps(double var1) {
      this.cps = var1;
   }

   public void setKurtosis(double var1) {
      this.kurtosis = var1;
   }

   public static void setClickProcessorControlState(AbstractCheck[] abstractCheckArray) {
      Vulcan_q = abstractCheckArray;
   }

   // Legacy entry retained for reflective and external callers.
   public static void method_ec9d2456a419(AbstractCheck[] abstractCheckArray) {
      setClickProcessorControlState(abstractCheckArray);
   }

   public static AbstractCheck[] getClickProcessorControlState() {
      return Vulcan_q;
   }

   // Legacy entry retained for reflective and external callers.
   public static AbstractCheck[] method_64adef89d896() {
      return getClickProcessorControlState();
   }

   static {
      getClickProcessorControlState();
   }

   private static RuntimeException a(RuntimeException runtimeException) {
      return runtimeException;
   }
}
