package me.frep.vulcan.spigot.util.type;
import me.frep.vulcan.spigot.PermutedKeyState;

import java.lang.invoke.MethodHandles;
import java.util.Collection;
import java.util.LinkedList;

public final class EvictingList extends LinkedList {
   // Preserve the source97 default serialization identity after restoring method names.
   private static final long serialVersionUID = -3537109399109947499L;
   // Logical name: maxSize. Storage name retained for default Java serialization.
   private final int Vulcan_G;
   private static String[] Vulcan_W;
   private static final long a = PermutedKeyState.createTransform(378934651756498392L, -7563748370227032393L, MethodHandles.lookup().lookupClass()).advanceAndExtract(8768450501184L);

   public EvictingList(int var1) {
      this.Vulcan_G = var1;
   }

   public EvictingList(Collection collection, int var2) {
      super(collection);
      this.Vulcan_G = var2;
   }

   @Override
   public boolean add(Object var1) {
      if (this.size() >= this.getMaxSize()) {
         this.removeFirst();
      }

      return super.add(var1);
   }

   public boolean isFull(long var1) {
      long var7 = var1;
      var7 = a ^ var7;

      return this.size() >= this.getMaxSize();
   }

   public int getMaxSize() {
      return this.Vulcan_G;
   }

   public static void setEvictingListControlState(String[] stringArray) {
      Vulcan_W = stringArray;
   }

   // Legacy entry retained for reflective and external callers.
   public static void method_ec30a06d1119(String[] stringArray) {
      setEvictingListControlState(stringArray);
   }

   public static String[] getEvictingListControlState() {
      return Vulcan_W;
   }

   // Legacy entry retained for reflective and external callers.
   public static String[] method_ace44fc24215() {
      return getEvictingListControlState();
   }

   private static RuntimeException a(RuntimeException runtimeException) {
      return runtimeException;
   }
}
