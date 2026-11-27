package org.apache.commons.lang;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

public class LocaleUtils {
   private static List cAvailableLocaleList;
   private static Set cAvailableLocaleSet;
   private static final Map cLanguagesByCountry = Collections.synchronizedMap(new HashMap());
   private static final Map cCountriesByLanguage = Collections.synchronizedMap(new HashMap());
   private static final long a = 106786350687100L;

   public static Locale toLocale(int var0, int var1, String var2, int var3) {
      byte var13 = 102;
      if (var2 == null) {
         return null;
      }

      int var14 = var2.length();
      byte var10001 = var13;
      if (var3 <= 0) {
         var10001 = 2;
      }

      if (var14 != var10001 && var14 != 5 && var14 < 7) {
         throw new IllegalArgumentException("Invalid locale format: " + var2);
      }

      char var15 = var2.charAt(0);
      char var16 = var2.charAt(1);
      int var19 = var15;
      byte var21 = 97;
      if (var0 >= 0) {
         if (var15 < 'a') {
            throw new IllegalArgumentException("Invalid locale format: " + var2);
         }

         var19 = var15;
         var21 = 122;
      }

      if (var1 > 0) {
         if (var19 > var21) {
            throw new IllegalArgumentException("Invalid locale format: " + var2);
         }

         var19 = var16;
         var21 = 97;
      }

      if (var1 >= 0) {
         if (var19 < var21) {
            throw new IllegalArgumentException("Invalid locale format: " + var2);
         }

         var19 = var16;
         var21 = 122;
      }

      if (var3 < 0) {
         if (var19 > var21) {
            throw new IllegalArgumentException("Invalid locale format: " + var2);
         }

         var19 = var14;
         var21 = 2;
      }

      if (var19 == var21) {
         return new Locale(var2, "");
      }

      var19 = var2.charAt(2);
      var21 = var13;
      if (var0 >= 0) {
         var21 = 95;
      }

      if (var19 != var21) {
         throw new IllegalArgumentException("Invalid locale format: " + var2);
      }

      char var17 = var2.charAt(3);
      byte var22 = var13;
      if (var1 >= 0) {
         var22 = 95;
      }

      if (var17 == var22) {
         return new Locale(var2.substring(0, 2), "", var2.substring(4));
      }

      char var18 = var2.charAt(4);
      int var20 = var17;
      byte var23 = 65;
      if (var1 >= 0) {
         if (var17 < 'A') {
            throw new IllegalArgumentException("Invalid locale format: " + var2);
         }

         var20 = var17;
         var23 = 90;
      }

      if (var1 > 0) {
         if (var20 > var23) {
            throw new IllegalArgumentException("Invalid locale format: " + var2);
         }

         var20 = var18;
         var23 = 65;
      }

      if (var3 < 0) {
         if (var20 < var23) {
            throw new IllegalArgumentException("Invalid locale format: " + var2);
         }

         var20 = var18;
         var23 = 90;
      }

      if (var0 >= 0) {
         if (var20 > var23) {
            throw new IllegalArgumentException("Invalid locale format: " + var2);
         }

         var20 = var14;
         var23 = 5;
      }

      if (var20 == var23) {
         return new Locale(var2.substring(0, 2), var2.substring(3, 5));
      }

      var20 = var2.charAt(5);
      var23 = 95;

      if (var20 != var23) {
         throw new IllegalArgumentException("Invalid locale format: " + var2);
      }

      return new Locale(var2.substring(0, 2), var2.substring(3, 5), var2.substring(6));
   }

   public static List localeLookupList(Locale locale2, long var1) {
      long var6 = var1;
      var6 = a ^ var6;
      long xorValue = var6 ^ 105878326501957L;

      return method_a16f4a9302db(locale2, locale2, xorValue);
   }

   public static List method_a16f4a9302db(Locale locale3, Locale locale4, long var2) {
      long var9 = var2;
      var9 = a ^ var9;
      ArrayList arrayList = new ArrayList(4);

      if (locale3 != null) {
         arrayList.add(locale3);
         int var10000 = locale3.getVariant().length();
         if (var9 > 0L) {
            if (var10000 > 0) {
               arrayList.add(new Locale(locale3.getLanguage(), locale3.getCountry()));
            }

            var10000 = locale3.getCountry().length();
         }

         if (var10000 > 0) {
            arrayList.add(new Locale(locale3.getLanguage(), ""));
         }

         var10000 = (arrayList.contains(locale4) ? 1 : 0);

         if (var9 > 0L && var10000 == 0) {
            arrayList.add(locale4);
         }
      }

      return Collections.unmodifiableList(arrayList);
   }

   public static List availableLocaleList(long var0) {
      long var5 = var0;
      var5 = a ^ var5;
      long xorValue2 = var5 ^ 70065582883673L;
      if (cAvailableLocaleList == null) {
         initAvailableLocaleList(xorValue2);
      }

      return cAvailableLocaleList;
   }

   private static synchronized void initAvailableLocaleList(long var0) { if (cAvailableLocaleList != null) { return; }

      List list = Arrays.asList(Locale.getAvailableLocales());
      cAvailableLocaleList = Collections.unmodifiableList(list);
   }

   public static Set availableLocaleSet(long var0) {
      long var5 = var0;
      var5 = a ^ var5;
      long xorValue3 = var5 ^ 10728942116064L;
      if (cAvailableLocaleSet == null) {
         initAvailableLocaleSet(xorValue3);
      }

      return cAvailableLocaleSet;
   }

   private static synchronized void initAvailableLocaleSet(long var0) {
      long var5 = var0;
      var5 = a ^ var5;
      long xorValue4 = var5 ^ 65851757042315L;
      if (cAvailableLocaleSet == null) {
         cAvailableLocaleSet = Collections.unmodifiableSet(new HashSet(availableLocaleList(xorValue4)));
      }
   }

   public static boolean isAvailableLocale(long var0, Locale locale5) {
      long var6 = var0;

      var6 = a ^ var6;
      long xorValue5 = var6 ^ 64020247045935L;

      return availableLocaleList(xorValue5).contains(locale5);
   }

   public static List languagesByCountry(String var0, long var1) {
      long var7 = var1;
      var7 = a ^ var7;
      long xorValue6 = var7 ^ 114912713787531L;

      List list2 = (List)cLanguagesByCountry.get(var0);
      if (list2 == null) {
         if (var0 == null) {
            list2 = Collections.EMPTY_LIST;
         } else {
            list2 = new ArrayList();

            List list3 = availableLocaleList(xorValue6);

            for (int var14 = 0; var14 < list3.size(); var14++) {
               Locale locale6 = (Locale)list3.get(var14);
               if (var0.equals(locale6.getCountry()) && locale6.getVariant().length() == 0) {
                  list2.add(locale6);
               }
            }

            list2 = Collections.unmodifiableList(list2);
         }

         cLanguagesByCountry.put(var0, list2);
      }

      return list2;
   }

   public static List countriesByLanguage(String var0, long var1) {
      long var6 = var1;
      var6 = a ^ var6;
      long xorValue7 = var6 ^ 110295020528406L;

      List list4 = (List)cCountriesByLanguage.get(var0);
      if (list4 == null) {
         if (var0 == null) {
            list4 = Collections.EMPTY_LIST;
         } else {
            list4 = new ArrayList();

            List list5 = availableLocaleList(xorValue7);

            for (int var14 = 0; var14 < list5.size(); var14++) {
               Locale locale7 = (Locale)list5.get(var14);
               if (var0.equals(locale7.getLanguage()) && locale7.getCountry().length() != 0 && locale7.getVariant().length() == 0) {
                  list4.add(locale7);
               }
            }

            list4 = Collections.unmodifiableList(list4);
         }

         cCountriesByLanguage.put(var0, list4);
      }

      return list4;
   }

   private static IllegalArgumentException a(IllegalArgumentException illegalArgumentException) {
      return illegalArgumentException;
   }
}
