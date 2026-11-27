package ac.vulcan.anticheat;

import me.frep.vulcan.spigot.RuntimeSymbolResolver;

public class ClassPresence {
   private static String[] Vulcan_N;

   public static boolean method_d102965fe2c4(String className) {
      try {
         Class.forName(RuntimeSymbolResolver.a(className));
         return true;
      } catch (ClassNotFoundException classNotFoundException) {
         return false;
      }
   }

   public static void setClassPresenceControlState(String[] stringArray) {
      Vulcan_N = stringArray;
   }

   // Legacy entry retained for reflective and external callers.
   public static void method_ec30a06d1119(String[] stringArray) {
      setClassPresenceControlState(stringArray);
   }

   public static String[] getClassPresenceControlState() {
      return Vulcan_N;
   }

   // Legacy entry retained for reflective and external callers.
   public static String[] method_6d6a5aad3dd2() {
      return getClassPresenceControlState();
   }
}
