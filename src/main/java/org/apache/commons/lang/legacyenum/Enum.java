package org.apache.commons.lang.legacyenum;

import java.io.Serializable;
import java.lang.reflect.InvocationTargetException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import me.frep.vulcan.spigot.RuntimeSymbolResolver;
import org.apache.commons.lang.ClassUtils;
import org.apache.commons.lang.StringUtils;

/** @deprecated */
public abstract class Enum implements Comparable, Serializable {
   private static final long serialVersionUID = -487045951170455942L;
   private static final Map EMPTY_MAP = Collections.unmodifiableMap(new HashMap(0));
   private static Map cEnumClasses = new WeakHashMap();
   private final String iName;
   private final transient int iHashCode;
   protected transient String iToString;
   static Class Vulcan_c;
   static Class Vulcan_F;
   private static int Vulcan_Z = 0;
   private static final long a = 40147612344188L;

   protected Enum(String iName2) {
      super();
      long xorValue = a ^ 22461189807874L;
      long xorValue2 = xorValue ^ 735292338581L;
      int var4 = (int)((xorValue ^ 735292338581L) >>> 32);
      int var5 = (int)(xorValue2 << 32 >>> 48);
      int var6 = (int)(xorValue2 << 48 >>> 48);

      this.iToString = null;

      final int var10007Arg2 = (int)((short)var6);

      java.lang.Integer var10007Arg1 = new Integer(var5);
      java.lang.Integer var10007Arg0 = new Integer(var4);

      this.init(var10007Arg0, var10007Arg1, var10007Arg2, iName2);
      this.iName = iName2;

      this.iHashCode = 7 + this.getEnumClass().hashCode() + 3 * iName2.hashCode();
   }

   private void init(int var1, int var2, int var3, String var4) {
      long xorValue3 = ((long)var1 << 32 | (long)var2 << 48 >>> 32 | (long)var3 << 48 >>> 48) ^ a;
      long xorValue4 = xorValue3 ^ 40530586019231L;
      long xorValue5 = xorValue3 ^ 85950627616633L;

      if (StringUtils.isEmpty(xorValue5, var4)) {
         throw new IllegalArgumentException("The Enum name must not be empty or null");
      }

      Class enumClass = this.getEnumClass();
      if (enumClass == null) {
         throw new IllegalArgumentException("getEnumClass() must not be null");
      }

      Class javaType = this.getClass();
      boolean var22 = false;

      while (javaType != null) {
         Class javaType2;
         if (Vulcan_c == null) {
            javaType2 = Vulcan_c = method_5a38decd11e5("ac.vulcan.anticheat.Vulcan_su");
         } else {
            javaType2 = Vulcan_c;
         }

         if (javaType == javaType2) {
            break;
         }

         if (Vulcan_F == null) {
            javaType2 = Vulcan_F = method_5a38decd11e5("ac.vulcan.anticheat.Vulcan_sg");
         } else {
            javaType2 = Vulcan_F;
         }

         if (javaType == javaType2) {
            break;
         }

         if (javaType == enumClass) {
            var22 = true;
            break;
         }

         javaType = javaType.getSuperclass();
      }

      if (!var22) {
         throw new IllegalArgumentException("getEnumClass() must return a superclass of this class");
      }

      Class javaType3;
      if (Vulcan_c == null) {
         javaType3 = Vulcan_c = method_5a38decd11e5("ac.vulcan.anticheat.Vulcan_su");
      } else {
         javaType3 = Vulcan_c;
      }

      Enum$Entry enum$Entry;
      synchronized (javaType3) {
         enum$Entry = (Enum$Entry)cEnumClasses.get(enumClass);
         if (enum$Entry == null) {
            enum$Entry = createEntry(xorValue4, enumClass);
            WeakHashMap cEnumClasses2 = new WeakHashMap();
            cEnumClasses2.putAll(cEnumClasses);
            cEnumClasses2.put(enumClass, enum$Entry);
            cEnumClasses = cEnumClasses2;
         }
      }

      if (enum$Entry.map.containsKey(var4)) {
         throw new IllegalArgumentException("The Enum name must be unique, '" + var4 + "' has already been added");
      }

      enum$Entry.map.put(var4, this);
      enum$Entry.list.add(this);
   }

   protected Object readResolve(long var1, char var3) {
      Enum$Entry enum$Entry2 = (Enum$Entry)cEnumClasses.get(this.getEnumClass());
      if (enum$Entry2 == null) {
         return null;
      }

      return enum$Entry2.map.get(this.getName());
   }

   protected static Enum getEnum(Class javaType4, long var1, String var3) {
      long var7 = var1;

      var7 = a ^ var7;
      long xorValue6 = var7 ^ 18665865836104L;

      Enum$Entry entry = getEntry(javaType4, xorValue6);
      return entry == null ? null : (Enum)entry.map.get(var3);
   }

   protected static Map getEnumMap(Class javaType5, long var1) {
      long var7 = var1;
      var7 = a ^ var7;
      long xorValue7 = var7 ^ 16924227279258L;

      Enum$Entry entry2 = getEntry(javaType5, xorValue7);
      return entry2 == null ? EMPTY_MAP : entry2.unmodifiableMap;
   }

   protected static List getEnumList(Class javaType6, long var1) {
      long var7 = var1;
      var7 = a ^ var7;
      long xorValue8 = var7 ^ 90828867840590L;

      Enum$Entry entry3 = getEntry(javaType6, xorValue8);
      return entry3 == null ? Collections.EMPTY_LIST : entry3.unmodifiableList;
   }

   protected static Iterator iterator(Class javaType7, long var1) {
      long var7 = var1;
      var7 = a ^ var7;
      long xorValue9 = var7 ^ 101253982630186L;

      return getEnumList(javaType7, xorValue9).iterator();
   }

   private static Enum$Entry getEntry(Class javaType8, long var1) {
      long var7 = var1;
      var7 = a ^ var7;
      if (javaType8 == null) {
         throw new IllegalArgumentException("The Enum Class must not be null");
      }

      Object var10000;
      if (Vulcan_c == null) {
         var10000 = Vulcan_c = method_5a38decd11e5("ac.vulcan.anticheat.Vulcan_su");
      } else {
         var10000 = Vulcan_c;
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

   private static Enum$Entry createEntry(long var0, Class javaType9) {
      Enum$Entry enum$Entry3 = new Enum$Entry();

      for (Class superclass = javaType9.getSuperclass(); superclass != null; superclass = superclass.getSuperclass()) {
         Class javaType10;
         if (Vulcan_c == null) {
            javaType10 = Vulcan_c = method_5a38decd11e5("ac.vulcan.anticheat.Vulcan_su");
         } else {
            javaType10 = Vulcan_c;
         }

         if (superclass == javaType10) {
            break;
         }

         if (Vulcan_F == null) {
            javaType10 = Vulcan_F = method_5a38decd11e5("ac.vulcan.anticheat.Vulcan_sg");
         } else {
            javaType10 = Vulcan_F;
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
      long xorValue10 = (a ^ 21670399793525L) ^ 72883374341326L;
      if (var1 == this) {
         return 0;
      }

      if (var1.getClass() != this.getClass()) { if (var1.getClass().getName().equals(this.getClass().getName())) {
            return this.iName.compareTo(this.getNameInOtherClassLoader(var1));
         }

         StringBuffer stringBuffer = new StringBuffer().append("Different enum class '");
         final java.lang.Class javaType11 = var1.getClass();

         throw new ClassCastException(stringBuffer.append(ClassUtils.method_56ecbb28e387(javaType11, xorValue10)).append("'").toString());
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
      long xorValue11 = (a ^ 132643163494399L) ^ 45490540130884L;
      if (this.iToString == null) {
         String var6 = ClassUtils.method_56ecbb28e387(this.getEnumClass(), xorValue11);
         StringBuffer stringBuffer2 = new StringBuffer().append(var6).append("[");

         this.iToString = stringBuffer2.append(this.getName()).append("]").toString();
      }

      return this.iToString;
   }

   static Class method_5a38decd11e5(String className) {
      try {
         return Class.forName(RuntimeSymbolResolver.a(className));
      } catch (ClassNotFoundException classNotFoundException) {
         throw new NoClassDefFoundError(classNotFoundException.getMessage());
      }
   }

   public static void setEnumControlState(int var0) {
      Vulcan_Z = var0;
   }

   // Legacy entry retained for reflective and external callers.
   public static void method_f88ae302949c(int var0) {
      setEnumControlState(var0);
   }

   public static int getEnumControlState() {
      return Vulcan_Z;
   }

   // Legacy entry retained for reflective and external callers.
   public static int method_4f5224d00278() {
      return getEnumControlState();
   }

   public static int method_c2a866ef5962() {
      return 7;
   }

   private static Exception a(Exception exception2) {
      return exception2;
   }
}
