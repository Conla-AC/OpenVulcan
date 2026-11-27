package me.frep.vulcan.spigot;

import java.lang.invoke.MethodHandles;
import java.util.ArrayList;
import java.util.List;
import me.frep.vulcan.spigot.check.AbstractCheck;

public class PendingConfirmation {
   private final int id;
   private final long timestamp;
   private final List<Runnable> tasks;
   private static AbstractCheck[] Vulcan_K;
   private static final long a = PermutedKeyState.createTransform(7742262101320047248L, 1434815517878984479L, MethodHandles.lookup().lookupClass()).advanceAndExtract(112722067604345L);

   public PendingConfirmation(int id2, long timestamp2) {
      super();

      this.id = id2;
      this.timestamp = timestamp2;
      this.tasks = new ArrayList<>();
   }

   public boolean addTask(Runnable runnable) {
      this.tasks.add(runnable);
      return true;
   }

   public void method_c12f9b1db1d5() {
      this.tasks.forEach(((java.util.function.Consumer<java.lang.Runnable>) (Runnable::run)));
   }

   // Readable facade preserves dispatch through the legacy virtual entry.
   public void runTasks() {
      method_c12f9b1db1d5();
   }

   public int getId() {
      return this.id;
   }

   public long getTimestamp() {
      return this.timestamp;
   }

   public List<Runnable> getTasks() {
      return this.tasks;
   }

   public static void setPendingConfirmationControlState(AbstractCheck[] abstractCheckArray) {
      Vulcan_K = abstractCheckArray;
   }

   // Legacy entry retained for reflective and external callers.
   public static void method_2c410b06010b(AbstractCheck[] abstractCheckArray) {
      setPendingConfirmationControlState(abstractCheckArray);
   }

   public static AbstractCheck[] getPendingConfirmationControlState() {
      return Vulcan_K;
   }

   // Legacy entry retained for reflective and external callers.
   public static AbstractCheck[] method_610b6e7c1922() {
      return getPendingConfirmationControlState();
   }

   private static RuntimeException a(RuntimeException runtimeException) {
      return runtimeException;
   }
}
