package org.apache.commons.lang.enums;

import java.io.Serializable;
import java.lang.reflect.InvocationTargetException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import me.frep.vulcan.spigot.RuntimeSymbolResolver;
import me.frep.vulcan.spigot.check.AbstractCheck;
import org.apache.commons.lang.ClassUtils;
import org.apache.commons.lang.StringUtils;

public abstract class Enum implements Comparable, Serializable {
   private static final long serialVersionUID = -487045951170455942L;
   private static final Map EMPTY_MAP = Collections.unmodifiableMap(new HashMap(0));
   private static Map cEnumClasses = new WeakHashMap();
   private final String iName;
   private final transient int iHashCode;
   protected transient String iToString;
   static Class Vulcan_J;
   static Class Vulcan_N;
   private static AbstractCheck[] Vulcan_z = new AbstractCheck[5];
   private static final long a = 128308829922460L;

   protected Enum(String iName2) {
      super();

      long xorValue = (a ^ 90747538828005L) ^ 7854627269966L;
      getEnumControlState();

      this.iToString = null;

      this.init(iName2, xorValue);
      this.iName = iName2;

      this.iHashCode = 7 + this.getEnumClass().hashCode() + 3 * iName2.hashCode();
   }

   private void init(String var1, long var2) {
      long var9 = var2;
      var9 = a ^ var9;
      long xorValue2 = var9 ^ 16773589974597L;
      long xorValue3 = var9 ^ 53550653425269L;
      getEnumControlState();

      if (StringUtils.isEmpty(xorValue2, var1)) {
         throw new IllegalArgumentException("The Enum name must not be empty or null");
      }

      Class enumClass = this.getEnumClass();
      if (enumClass == null) {
         throw new IllegalArgumentException("getEnumClass() must not be null");
      }

      Class javaType = this.getClass();
      boolean var18 = false;

      while (javaType != null) {
         Class javaType2;
         if (Vulcan_J == null) {
            javaType2 = Vulcan_J = method_25fd9d34f8bb("ac.vulcan.anticheat.Vulcan_c");
         } else {
            javaType2 = Vulcan_J;
         }

         if (javaType == javaType2) {
            break;
         }

         if (Vulcan_N == null) {
            javaType2 = Vulcan_N = method_25fd9d34f8bb("ac.vulcan.anticheat.Vulcan_s");
         } else {
            javaType2 = Vulcan_N;
         }

         if (javaType == javaType2) {
            break;
         }

         if (javaType == enumClass) {
            var18 = true;
            break;
         }

         javaType = javaType.getSuperclass();
      }

      if (!var18) {
         throw new IllegalArgumentException("getEnumClass() must return a superclass of this class");
      }

      Class javaType3;
      if (Vulcan_J == null) {
         javaType3 = Vulcan_J = method_25fd9d34f8bb("ac.vulcan.anticheat.Vulcan_c");
      } else {
         javaType3 = Vulcan_J;
      }

      Enum$Entry enum$Entry;
      synchronized (javaType3) {
         enum$Entry = (Enum$Entry)cEnumClasses.get(enumClass);
         if (enum$Entry == null) {
            enum$Entry = createEntry(enumClass, xorValue3);
            WeakHashMap cEnumClasses2 = new WeakHashMap();
            cEnumClasses2.putAll(cEnumClasses);
            cEnumClasses2.put(enumClass, enum$Entry);
            cEnumClasses = cEnumClasses2;
         }
      }

      if (enum$Entry.map.containsKey(var1)) {
         throw new IllegalArgumentException("The Enum name must be unique, '" + var1 + "' has already been added");
      }

      enum$Entry.map.put(var1, this);
      enum$Entry.list.add(this);
   }

   protected Object readResolve(long xorValue4) {
      xorValue4 = a ^ xorValue4;
      getEnumControlState();

      Enum$Entry enum$Entry2 = (Enum$Entry)cEnumClasses.get(this.getEnumClass());
      if (enum$Entry2 == null) {
         return null;
      }

      return enum$Entry2.map.get(this.getName());
   }

   protected static Enum getEnum(long var0, Class javaType4, String var3) {
      long var8 = var0;

      var8 = a ^ var8;
      long xorValue5 = var8 ^ 53889019247507L;
      getEnumControlState();

      Enum$Entry entry = getEntry(xorValue5, javaType4);
      return entry == null ? null : (Enum)entry.map.get(var3);
   }

   protected static Map getEnumMap(Class javaType5, long var1) {
      long var6 = var1;
      var6 = a ^ var6;
      long xorValue6 = var6 ^ 121206462863167L;
      getEnumControlState();

      Enum$Entry entry2 = getEntry(xorValue6, javaType5);
      return entry2 == null ? EMPTY_MAP : entry2.unmodifiableMap;
   }

   protected static List getEnumList(Class javaType6, long var1) {
      long var7 = var1;
      var7 = a ^ var7;
      long xorValue7 = var7 ^ 123309453750206L;
      getEnumControlState();

      Enum$Entry entry3 = getEntry(xorValue7, javaType6);
      return entry3 == null ? Collections.EMPTY_LIST : entry3.unmodifiableList;
   }

   protected static Iterator iterator(long var0, Class javaType7) {
      long var7 = var0;

      var7 = a ^ var7;
      long xorValue8 = var7 ^ 127231600153516L;

      return getEnumList(javaType7, xorValue8).iterator();
   }

   private static Enum$Entry getEntry(long var0, Class javaType8) {
      long var7 = var0;

      var7 = a ^ var7;
      getEnumControlState();
      if (javaType8 == null) {
         throw new IllegalArgumentException("The Enum Class must not be null");
      }

      Object var10000;
      if (Vulcan_J == null) {
         var10000 = Vulcan_J = method_25fd9d34f8bb("ac.vulcan.anticheat.Vulcan_c");
      } else {
         var10000 = Vulcan_J;
      }

      if (var7 >= 0L) {
         if (!((Class<?>)var10000).isAssignableFrom(javaType8)) {
            throw new IllegalArgumentException("The Class must be a subclass of Enum");
         }

         var10000 = cEnumClasses.get(javaType8);
      }

      Enum$Entry entry4 = (Enum$Entry)var10000;
      if (entry4 == null) {
         try {
            String name = javaType8.getName();
            ClassLoader classLoader = javaType8.getClassLoader();

            Class.forName(RuntimeSymbolResolver.a(name), true, classLoader);
            entry4 = (Enum$Entry)cEnumClasses.get(javaType8);
         } catch (Exception exception) {
         }
      }

      return entry4;
   }

   private static Enum$Entry createEntry(Class javaType9, long var1) {
      getEnumControlState();
      Enum$Entry enum$Entry3 = new Enum$Entry();

      for (Class superclass = javaType9.getSuperclass(); superclass != null; superclass = superclass.getSuperclass()) {
         Class javaType10;
         if (Vulcan_J == null) {
            javaType10 = Vulcan_J = method_25fd9d34f8bb("ac.vulcan.anticheat.Vulcan_c");
         } else {
            javaType10 = Vulcan_J;
         }

         if (superclass == javaType10) {
            break;
         }

         if (Vulcan_N == null) {
            javaType10 = Vulcan_N = method_25fd9d34f8bb("ac.vulcan.anticheat.Vulcan_s");
         } else {
            javaType10 = Vulcan_N;
         }

         if (superclass == javaType10) {
            break;
         }

         Enum$Entry enum$Entry4 = (Enum$Entry)cEnumClasses.get(superclass);
         if (enum$Entry4 != null) {
            enum$Entry3.list.addAll(enum$Entry4.list);
            enum$Entry3.map.putAll(enum$Entry4.map);
            break;
         }
      }

      return enum$Entry3;
   }

   public final String getName() {
      return this.iName;
   }

   public Class getEnumClass() {
      return this.getClass();
   }

   public final boolean equals(Object var1) {
      getEnumControlState();
      if (var1 == this) {
         return true;
      }

      if (var1 == null) {
         return false;
      }

      if (var1.getClass() == this.getClass()) {
         return this.iName.equals(((Enum)var1).iName);
      }

      if (!var1.getClass().getName().equals(this.getClass().getName())) {
         return false;
      }

      return this.iName.equals(this.getNameInOtherClassLoader(var1));
   }

   public final int hashCode() {
      return this.iHashCode;
   }

   public int compareTo(Object var1) {
      long xorValue9 = (a ^ 24277293861200L) ^ 26221558945547L;
      getEnumControlState();
      if (var1 == this) {
         return 0;
      }

      if (var1.getClass() != this.getClass()) { if (var1.getClass().getName().equals(this.getClass().getName())) {
            return this.iName.compareTo(this.getNameInOtherClassLoader(var1));
         }

         StringBuffer stringBuffer = new StringBuffer().append("Different enum class '");
         final java.lang.Class javaType11 = var1.getClass();

         throw new ClassCastException(stringBuffer.append(ClassUtils.method_56ecbb28e387(javaType11, xorValue9)).append("'").toString());
      }

      return this.iName.compareTo(((Enum)var1).iName);
   }

   private String getNameInOtherClassLoader(Object var1) {
      try {
         Class owner = var1.getClass();

         return (String)owner.getMethod(RuntimeSymbolResolver.b("getName", owner, null), null).invoke(var1, null);
      } catch (NoSuchMethodException noSuchMethodException) {
      } catch (IllegalAccessException illegalAccessException) {
      } catch (InvocationTargetException invocationTargetException) {
      }

      throw new IllegalStateException("This should not happen");
   }

   public String toString() {
      long xorValue10 = (a ^ 135079715332538L) ^ 135342535229409L;
      getEnumControlState();
      if (this.iToString == null) {
         String var6 = ClassUtils.method_56ecbb28e387(this.getEnumClass(), xorValue10);
         StringBuffer stringBuffer2 = new StringBuffer().append(var6).append("[");

         this.iToString = stringBuffer2.append(this.getName()).append("]").toString();
      }

      return this.iToString;
   }

   static Class method_25fd9d34f8bb(String className) {
      try {
         return Class.forName(RuntimeSymbolResolver.a(className));
      } catch (ClassNotFoundException classNotFoundException) {
         throw new NoClassDefFoundError(classNotFoundException.getMessage());
      }
   }

   public static void setEnumControlState(AbstractCheck[] abstractCheckArray) {
      Vulcan_z = abstractCheckArray;
   }

   // Legacy entry retained for reflective and external callers.
   public static void method_5c82c9f5fb72(AbstractCheck[] abstractCheckArray) {
      setEnumControlState(abstractCheckArray);
   }

   public static AbstractCheck[] getEnumControlState() {
      return Vulcan_z;
   }

   // Legacy entry retained for reflective and external callers.
   public static AbstractCheck[] method_efddcd40645f() {
      return getEnumControlState();
   }

   private static Exception a(Exception exception2) {
      return exception2;
   }
}
