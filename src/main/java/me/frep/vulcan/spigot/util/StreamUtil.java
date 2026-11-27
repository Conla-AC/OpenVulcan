package me.frep.vulcan.spigot.util;

import java.util.Collection;
import java.util.function.Predicate;

public final class StreamUtil {
   private static final long a = 75675950775154L;
   private static final String b = "This is a utility class and cannot be instantiated";

   public static boolean anyMatch(Collection collection, Predicate predicate, long var2) {
      if (predicate == null) {
         return false;
      }

      for (Object var13 : collection) {
         if (predicate.test(var13)) {
            return true;
         }
      }

      return false;
   }

   public static boolean allMatch(Collection collection2, Predicate predicate2, long var2) {
      long var7 = var2;
      var7 = a ^ var7;

      if (predicate2 == null) {
         return false;
      }

      for (Object var13 : collection2) {
         boolean var10000 = predicate2.test(var13);

         if (!var10000) {
            return false;
         }
      }

      return true;
   }

   private StreamUtil() {
      throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
   }

   private static UnsupportedOperationException a(UnsupportedOperationException unsupportedOperationException) {
      return unsupportedOperationException;
   }
}
