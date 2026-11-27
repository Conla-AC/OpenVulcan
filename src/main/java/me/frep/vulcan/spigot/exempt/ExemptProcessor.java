package me.frep.vulcan.spigot.exempt;
import me.frep.vulcan.spigot.PermutedKeyState;

import java.lang.invoke.MethodHandles;
import java.util.function.Function;
import me.frep.vulcan.spigot.check.AbstractCheck;
import me.frep.vulcan.spigot.data.PlayerData;
import me.frep.vulcan.spigot.exempt.type.ExemptType;

public class ExemptProcessor {
   private final PlayerData data;
   private static int[] Vulcan_E;
   private static final long a = PermutedKeyState.createTransform(-7206269642565536974L, -4438779260580535903L, MethodHandles.lookup().lookupClass()).advanceAndExtract(189332469813600L);

   public boolean method_ccbb08cd3b3d(long var1, ExemptType exemptType) {
      long var9 = var1;

      var9 = a ^ var9;
      getExemptProcessorControlState();
      return (Boolean)exemptType.getException().apply(this.data);
   }

   // Readable facade preserves dispatch through the legacy virtual entry.
   public boolean isExempt(long var1, ExemptType exemptType) {
      return method_ccbb08cd3b3d(var1, exemptType);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   public boolean method_2024fca3b7f8(long var1, ExemptType[] exemptTypeArray) {
      boolean var21;
      long var9 = var1;

      var9 = a ^ var9;
      long xorValue = var9 ^ 101797235974488L;
      int[] intArray = getExemptProcessorControlState();

      int length2 = exemptTypeArray.length;
      int var16 = 0;

      while (true) {
         boolean advanceEntryIteration = false;

         if (var16 < length2) {
            ExemptType exemptType = exemptTypeArray[var16];

            if (var9 >= 0L && intArray != null) {
               var21 = this.isExempt((Long)xorValue, exemptType);

               if (var21) {
                  return true;
               }

               var16++;
            }

            while (true) {
               if (intArray != null) { advanceEntryIteration = true; break; }

               int var22 = 0;
               if (var9 > 0L) {
                  var22 = 0;

                  AbstractCheck.setControlSentinel(((var22 & 1) != 0));
                  break;
               }

               return false;
            }
            if (advanceEntryIteration) { continue; }
         }

         var21 = false;
         break;
      }

      return var21;
   }

   // Readable facade preserves dispatch through the legacy virtual entry.
   public boolean isAnyExempt(long var1, ExemptType[] exemptTypeArray) {
      return method_2024fca3b7f8(var1, exemptTypeArray);
   }

   public boolean isExempt(Function function2) {
      return (Boolean)function2.apply(this.data);
   }

   public ExemptProcessor(PlayerData playerData) {
      this.data = playerData;
   }

   public static void setExemptProcessorControlState(int[] intArray2) {
      Vulcan_E = intArray2;
   }

   // Legacy entry retained for reflective and external callers.
   public static void method_756b5ef651af(int[] intArray2) {
      setExemptProcessorControlState(intArray2);
   }

   public static int[] getExemptProcessorControlState() {
      return Vulcan_E;
   }

   // Legacy entry retained for reflective and external callers.
   public static int[] method_21e839301ff7() {
      return getExemptProcessorControlState();
   }

   static {
      if (getExemptProcessorControlState() == null) {
         setExemptProcessorControlState((int[])(new int[5]));
      }
   }

   private static RuntimeException a(RuntimeException runtimeException) {
      return runtimeException;
   }
}
