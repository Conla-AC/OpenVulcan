package me.frep.vulcan.spigot.util.type;

import java.lang.invoke.MethodHandles;
import java.util.Deque;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;
import me.frep.vulcan.spigot.PermutedKeyState;

public final class EvictingMap extends HashMap {
   // Keep the previous rebuilt stream UID; old binary-name streams require the checked migration tool.
   private static final long serialVersionUID = -4665227503411203777L;
   private final int Vulcan_K;
   private final Deque Vulcan_m = new LinkedList();
   private static final long a = PermutedKeyState.createTransform(3280054671367876887L, 5373726151647366316L, MethodHandles.lookup().lookupClass()).advanceAndExtract(248646192195489L);

   @Override
   public boolean remove(Object var1, Object var2) {
      this.Vulcan_m.remove(var1);
      return super.remove(var1, var2);
   }

   @Override
   public Object putIfAbsent(Object var1, Object var2) {
      long xorValue = (a ^ 33482018073509L) ^ 26493262559070L;
      if (!this.Vulcan_m.contains(var1) || !this.get(var1).equals(var2)) {
         this.evictOldestIfFull((long)((Long)xorValue));
      }

      return super.putIfAbsent(var1, var2);
   }

   @Override
   public Object put(Object var1, Object var2) {
      long xorValue2 = (a ^ 25970540076329L) ^ 19745820312018L;

      this.evictOldestIfFull((long)((Long)xorValue2));
      this.Vulcan_m.addLast(var1);
      return super.put(var1, var2);
   }

   @Override
   public void putAll(Map map) {
      map.forEach(((java.util.function.BiConsumer<java.lang.Object, java.lang.Object>) (this::put)));
   }

   @Override
   public void clear() {
      this.Vulcan_m.clear();
      super.clear();
   }

   @Override
   public Object remove(Object var1) {
      this.Vulcan_m.remove(var1);
      return super.remove(var1);
   }

   private boolean method_5711ecb63fab(long var1) {
      long var7 = var1;
      var7 = a ^ var7;
      if (this.Vulcan_m.size() >= this.Vulcan_K) {
         Object var10 = this.Vulcan_m.removeFirst();
         this.remove(var10);
         return true;
      }

      return false;
   }

   // Readable facade preserves dispatch through the legacy virtual entry.
   private boolean evictOldestIfFull(long var1) {
      return method_5711ecb63fab(var1);
   }

   public EvictingMap(int var1) {
      this.Vulcan_K = var1;
   }

   public int getSize() {
      return this.Vulcan_K;
   }

   private static RuntimeException a(RuntimeException runtimeException) {
      return runtimeException;
   }
}
