/*
 * Decompiled with CFR 0.152.
 */
package org.apache.commons.lang.builder;

import org.apache.commons.lang.ArrayUtils;
import org.apache.commons.lang.builder.IDKey;
import org.apache.commons.lang.builder.ReflectionToStringBuilder;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.Collection;
import java.util.HashSet;
import java.util.Set;
import me.frep.vulcan.spigot.RuntimeSymbolResolver;

public class HashCodeBuilder {
   private static final ThreadLocal REGISTRY;
   private final int iConstant;
   private int iTotal = 0;
   static /* synthetic */ Class Vulcan_E;
   private static String[] Vulcan_V;
   private static final long a;
   private static final String[] b;

   static Set getRegistry() {
      return (Set)REGISTRY.get();
   }

   static boolean isRegistered(long l, Object object) {
      long l2 = l;

      l2 = a ^ l2;

      Set set = HashCodeBuilder.getRegistry();
      return set != null && set.contains(new IDKey(object));
   }

   /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
   private static void reflectionAppend(Object stringArray, long l, Class clazz, HashCodeBuilder recovered_f900bdbf00, boolean bl, String[] stringArray2) {
      Object[] objectArray = null;
      String[] stringArray3 = null;

      boolean skipRemainingFields = false;

      String[] stringArray4 = (String[])stringArray;
      long l2 = l;
      long l3 = l2 = a ^ l2;
      long l4 = l3 ^ 0x23C82CF13C0CL;
      long l5 = l3 ^ 0x227FAF517D50L;
      long l6 = l3 ^ 0x5E74064C97BDL;
      long l7 = l3 ^ 0x5BEF18B3000DL;
      long l8 = l3 ^ 0x1EF91F414FF6L;
      Object var27_17 = null;
      java.lang.Long objectArray2Arg0 = null;
      objectArray2Arg0 = new Long(l8);
      if (HashCodeBuilder.isRegistered(objectArray2Arg0, ((java.lang.Object) stringArray4))) {
         return;
      }
      try {
         java.lang.Long objectArray4Arg1 = null;
         objectArray4Arg1 = new Long(l5);
         HashCodeBuilder.register(((java.lang.Object) stringArray4), objectArray4Arg1);
         AccessibleObject[] accessibleObjectArray = clazz.getDeclaredFields();
         AccessibleObject.setAccessible(accessibleObjectArray, true);
         int n = 0;
         while (n < accessibleObjectArray.length) {
            int n2;

            AccessibleObject accessibleObject = accessibleObjectArray[n];
            Object v3 = var27_17;
            if (l2 < 0L) continue;
            stringArray3 = stringArray2;
            objectArray = (Object[])var27_17;
            if (l2 <= 0L) {
               skipRemainingFields = true; break;
            }
            if (skipRemainingFields) { break; }
            java.lang.String[] objectArray6Arg0 = null;
            java.lang.String objectArray6Arg1 = null;
            java.lang.Long objectArray6Arg2 = null;
            objectArray6Arg2 = new Long(l6);
            objectArray6Arg1 = ((Field)accessibleObject).getName();
            objectArray6Arg0 = stringArray3;
            if (!(ArrayUtils.contains((Object[])((java.lang.Object) objectArray6Arg0), ((java.lang.Object) objectArray6Arg1), objectArray6Arg2))) {
               n2 = ((Field)accessibleObject).getName().indexOf(36);

               if (n2 == -1) {
                  n2 = bl ? 1 : 0;

                  if (((n2 != 0 || !(Modifier.isTransient(((Field)accessibleObject).getModifiers()))) && !(Modifier.isStatic(((Field)accessibleObject).getModifiers())))) {
                     try {
                        Object object = ((Field)accessibleObject).get(stringArray4);

                        java.lang.Long objectArray8Arg1 = null;
                        objectArray8Arg1 = new Long(l4);

                        recovered_f900bdbf00.append((java.lang.Object)(object), (long)(objectArray8Arg1));
                     }
                     catch (IllegalAccessException illegalAccessException) {
                        throw new InternalError("Unexpected IllegalAccessException");
                     }
                  }
               }
            }
            ++n;
            v3 = var27_17;
         }
         if (!skipRemainingFields) {
            if (l2 <= 0L) return;
            stringArray3 = stringArray4;
         }
      }
      catch (Throwable throwable) {
         java.lang.Long objectArray10Arg1 = null;
         objectArray10Arg1 = new Long(l7);

         HashCodeBuilder.unregister(((java.lang.Object) stringArray4), objectArray10Arg1);
         throw throwable;
      }
      if (!skipRemainingFields) {
         Object[] objectArray12 = new Object[2];
         objectArray = objectArray12;
         objectArray12[1] = new Long(l7);
      }

      objectArray[0] = stringArray3;
      Object[] objectArray13 = objectArray;
      HashCodeBuilder.unregister(objectArray13[0], (Long)objectArray13[1]);
   }

   public static int reflectionHashCode(int n, int n2, Object object, long l) {
      long l2 = l;
      long l3 = (l2 = a ^ l2) ^ 0x6C785A74168EL;

      java.lang.Object objectArrayArg6 = null;
      java.lang.Long objectArrayArg5 = new Long(l3);
      java.lang.Object objectArrayArg4 = null;
      java.lang.Boolean objectArrayArg3 = new Boolean(false);

      java.lang.Integer objectArrayArg1 = new Integer(n2);
      java.lang.Integer objectArrayArg0_ = new Integer(n);

      return HashCodeBuilder.method_bdea92d2c2d9(objectArrayArg0_, objectArrayArg1, object, objectArrayArg3, (Class)objectArrayArg4, objectArrayArg5, (String[])objectArrayArg6);
   }

   // Legacy entry retained for reflective and external callers.
   public static int method_0655d7747128(int n, int n2, Object object, long l) {
      return reflectionHashCode(n, n2, object, l);
   }

   public static int reflectionHashCode(int n, long l, int n2, Object object, boolean bl) {
      long l2 = l;

      long l3 = (l2 = a ^ l2) ^ 0x671C5D66BF8CL;

      java.lang.Object objectArrayArg6_ = null;
      java.lang.Long objectArrayArg5_ = new Long(l3);
      java.lang.Object objectArrayArg4_ = null;
      java.lang.Boolean objectArrayArg3_ = new Boolean(bl);

      java.lang.Integer objectArrayArg1_ = new Integer(n2);
      java.lang.Integer objectArrayArg0__ = new Integer(n);

      return HashCodeBuilder.method_bdea92d2c2d9(objectArrayArg0__, objectArrayArg1_, object, objectArrayArg3_, (Class)objectArrayArg4_, objectArrayArg5_, (String[])objectArrayArg6_);
   }

   // Legacy entry retained for reflective and external callers.
   public static int method_b70c74d6b0b9(int n, long l, int n2, Object object, boolean bl) {
      return reflectionHashCode(n, l, n2, object, bl);
   }

   public static int reflectionHashCode(int n, int n2, Object object, boolean bl, Class clazz, long l) {
      long l2 = l;
      long l3 = (l2 = a ^ l2) ^ 0x1FC21E2BB8BFL;

      java.lang.Object objectArrayArg6__ = null;
      java.lang.Long objectArrayArg5__ = new Long(l3);

      java.lang.Boolean objectArrayArg3__ = new Boolean(bl);

      java.lang.Integer objectArrayArg1__ = new Integer(n2);
      java.lang.Integer objectArrayArg0___ = new Integer(n);

      return HashCodeBuilder.method_bdea92d2c2d9(objectArrayArg0___, objectArrayArg1__, object, objectArrayArg3__, clazz, objectArrayArg5__, (String[])objectArrayArg6__);
   }

   /*
     * Enabled aggressive block sorting
     */
   public static int method_bdea92d2c2d9(int n, int n2, Object object, boolean bl, Class clazz, long l, String[] stringArray) {
      long l2 = l;

      long l3 = (l2 = a ^ l2) ^ 0x56AFF05C809FL;
      if (object == null) {
         throw new IllegalArgumentException("The object to build a hash code for must not be null");
      }
      HashCodeBuilder recovered_f900bdbf00 = new HashCodeBuilder(n, n2);
      Class<?> clazz3 = object.getClass();

      java.lang.Long objectArrayArg1___ = null;
      java.lang.Class objectArrayArg2___ = null;

      java.lang.Boolean objectArrayArg4___ = null;

      objectArrayArg4___ = new Boolean(bl);

      objectArrayArg2___ = clazz3;
      objectArrayArg1___ = new Long(l3);

      HashCodeBuilder.reflectionAppend(object, objectArrayArg1___, objectArrayArg2___, recovered_f900bdbf00, objectArrayArg4___, stringArray);
      while (true) {
         Object object3;
         if (clazz3.getSuperclass() != null && clazz3 != clazz) {
            clazz3 = clazz3.getSuperclass();
            object3 = object;
         } else {
            object3 = recovered_f900bdbf00;
            if (l2 >= 0L) {
               return ((HashCodeBuilder)object3).toHashCode();
            }
         }

         Class<?> clazz4 = clazz3;
         java.lang.Object objectArray4Arg0_ = null;
         java.lang.Long objectArray4Arg1_ = null;
         java.lang.Class objectArray4Arg2 = null;

         java.lang.Boolean objectArray4Arg4 = null;

         objectArray4Arg4 = new Boolean(bl);

         objectArray4Arg2 = clazz4;
         objectArray4Arg1_ = new Long(l3);
         objectArray4Arg0_ = object3;

         HashCodeBuilder.reflectionAppend(objectArray4Arg0_, objectArray4Arg1_, objectArray4Arg2, recovered_f900bdbf00, objectArray4Arg4, stringArray);
      }
   }

   public static int method_3791941251f1(Object object, long l) {
      long l2 = l;
      long l3 = (l2 = a ^ l2) ^ 0x18A41181F951L;

      java.lang.Object objectArrayArg6___ = null;
      java.lang.Long objectArrayArg5____ = new Long(l3);
      java.lang.Object objectArrayArg4____ = null;
      java.lang.Boolean objectArrayArg3____ = new Boolean(false);

      java.lang.Integer objectArrayArg1____ = new Integer(37);
      java.lang.Integer objectArrayArg0_____ = new Integer(17);

      return HashCodeBuilder.method_bdea92d2c2d9(objectArrayArg0_____, objectArrayArg1____, object, objectArrayArg3____, (Class)objectArrayArg4____, objectArrayArg5____, (String[])objectArrayArg6___);
   }

   public static int reflectionHashCode(Object object, boolean bl, long l) {
      long l2 = l;
      long l3 = (l2 = a ^ l2) ^ 0x600FF80C2E3AL;

      java.lang.Object objectArrayArg6____ = null;
      java.lang.Long objectArrayArg5_____ = new Long(l3);
      java.lang.Object objectArrayArg4_____ = null;
      java.lang.Boolean objectArrayArg3_____ = new Boolean(bl);

      java.lang.Integer objectArrayArg1_____ = new Integer(37);
      java.lang.Integer objectArrayArg0______ = new Integer(17);

      return HashCodeBuilder.method_bdea92d2c2d9(objectArrayArg0______, objectArrayArg1_____, object, objectArrayArg3_____, (Class)objectArrayArg4_____, objectArrayArg5_____, (String[])objectArrayArg6____);
   }

   // Legacy entry retained for reflective and external callers.
   public static int method_880afd0f6db8(Object object, boolean bl, long l) {
      return reflectionHashCode(object, bl, l);
   }

   public static int reflectionHashCode(long l, Object object, Collection collection) {
      long l2 = l;

      long l3 = l2 = a ^ l2;
      long l4 = l3 ^ 0x7D972B9647ABL;
      long l5 = l3 ^ 0x1AE8EB4E79AAL;

      java.lang.Long objectArrayArg0_______ = new Long(l5);

      java.lang.String[] objectArray3Arg2 = ReflectionToStringBuilder.method_6bc2db1d25af(objectArrayArg0_______, collection);
      java.lang.Long objectArray3Arg1 = new Long(l4);

      return HashCodeBuilder.reflectionHashCode((java.lang.Object)(object), (long)(objectArray3Arg1), (java.lang.String[])(objectArray3Arg2));
   }

   // Legacy entry retained for reflective and external callers.
   public static int method_5a08897da6f3(long l, Object object, Collection collection) {
      return reflectionHashCode(l, object, collection);
   }

   public static int reflectionHashCode(Object object, long l, String[] stringArray) {
      long l2 = l;

      long l3 = (l2 = a ^ l2) ^ 0x2FBDF94C42ACL;

      java.lang.Long objectArrayArg5______ = new Long(l3);
      java.lang.Object objectArrayArg4______ = null;
      java.lang.Boolean objectArrayArg3______ = new Boolean(false);

      java.lang.Integer objectArrayArg1_______ = new Integer(37);
      java.lang.Integer objectArrayArg0________ = new Integer(17);

      return HashCodeBuilder.method_bdea92d2c2d9(objectArrayArg0________, objectArrayArg1_______, object, objectArrayArg3______, (Class)objectArrayArg4______, objectArrayArg5______, stringArray);
   }

   // Legacy entry retained for reflective and external callers.
   public static int method_071488ce93fa(Object object, long l, String[] stringArray) {
      return reflectionHashCode(object, l, stringArray);
   }

   /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
   static void register(Object object, long l) {
      Class clazz;

      long l2 = l;
      l2 = a ^ l2;
      Object[] objectArray = null;
      if (Vulcan_E == null) {
         clazz = Vulcan_E = HashCodeBuilder.method_c4b6b6b7726e("ac.vulcan.anticheat.Vulcan_o");
      } else {
         clazz = Vulcan_E;
      }

      synchronized (clazz) {
         Object[] objectArray3 = objectArray;
         if (l2 >= 0L) {
            Object[] objectArray4;
            objectArray3 = objectArray4 = new Object[]{};
         }
         if (HashCodeBuilder.getRegistry() == null) {
            REGISTRY.set(new HashSet());
         }
         // ** MonitorExit[var10_6] (shouldn't be in output)

         HashCodeBuilder.getRegistry().add(new IDKey(object));
         return;
      }
   }

   /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
   static void unregister(Object object, long l) {
      Class clazz;

      long l2 = l;
      l2 = a ^ l2;

      Set set = HashCodeBuilder.getRegistry();
      if (set == null) return;
      set.remove(new IDKey(object));
      if (Vulcan_E == null) {
         clazz = Vulcan_E = HashCodeBuilder.method_c4b6b6b7726e("ac.vulcan.anticheat.Vulcan_o");
      } else {
         clazz = Vulcan_E;
      }

      synchronized (clazz) {
         Set set2 = HashCodeBuilder.getRegistry();
         if (l2 > 0L) {
            set2 = set = set2;
         }
         if (set2 == null || l2 < 0L || !set.isEmpty()) return;
         REGISTRY.set(null);
         // ** MonitorExit[var11_7] (shouldn't be in output)
         return;
      }
   }

   public HashCodeBuilder() {
      this.iConstant = 37;
      this.iTotal = 17;
   }

   public HashCodeBuilder(int n, int n2) {
      if (n == 0) {
         throw new IllegalArgumentException("HashCodeBuilder requires a non zero initial value");
      }
      if (n % 2 == 0) {
         throw new IllegalArgumentException("HashCodeBuilder requires an odd initial value");
      }
      if (n2 == 0) {
         throw new IllegalArgumentException("HashCodeBuilder requires a non zero multiplier");
      }
      if (n2 % 2 == 0) {
         throw new IllegalArgumentException("HashCodeBuilder requires an odd multiplier");
      }
      this.iConstant = n2;
      this.iTotal = n;
   }

   public HashCodeBuilder method_142f73876017(boolean bl, long l) {
      long l2 = l;
      l2 = a ^ l2;
      this.iTotal = this.iTotal * this.iConstant + (bl ? 0 : 1);
      return this;
   }

   // Readable facade preserves dispatch through the legacy virtual entry.
   public HashCodeBuilder append(boolean bl, long l) {
      return method_142f73876017(bl, l);
   }

   public HashCodeBuilder method_2fe4cb3c2c96(long l, boolean[] blArray) {
      long l2 = l;

      long l3 = (l2 = a ^ l2) ^ 0x62C575535DFBL;
      int n = 0;
      while (n < blArray.length) {
         if (l2 < 0L) continue;
         java.lang.Boolean objectArrayArg0_________ = null;
         java.lang.Long objectArrayArg1________ = null;
         objectArrayArg1________ = new Long(l3);
         objectArrayArg0_________ = new Boolean(blArray[n]);

         this.append((boolean)(objectArrayArg0_________), (long)(objectArrayArg1________));
         ++n;
      }
      return this;
   }

   // Readable facade preserves dispatch through the legacy virtual entry.
   public HashCodeBuilder append(long l, boolean[] blArray) {
      return method_2fe4cb3c2c96(l, blArray);
   }

   public HashCodeBuilder append(int n) {
      this.iTotal = this.iTotal * this.iConstant + n;
      return this;
   }

   public HashCodeBuilder method_2fd72ab32732(byte[] byArray, long l) {
      long l2 = l;
      l2 = a ^ l2;
      if (byArray == null) {
         this.iTotal *= this.iConstant;
      } else {
         int n = 0;
         while (n < byArray.length) {
            if (l2 < 0L) continue;

            this.append((((int)byArray[n])));
            ++n;
         }
      }
      return this;
   }

   // Readable facade preserves dispatch through the legacy virtual entry.
   public HashCodeBuilder append(byte[] byArray, long l) {
      return method_2fd72ab32732(byArray, l);
   }

   public HashCodeBuilder method_4da53394c97a(int n) {
      this.iTotal = this.iTotal * this.iConstant + n;
      return this;
   }

   public HashCodeBuilder method_5fe08fc5e674(long l, char[] cArray) {
      long l2 = l;

      l2 = a ^ l2;
      if (cArray == null) {
         this.iTotal *= this.iConstant;
      } else {
         int n = 0;
         while (n < cArray.length) {
            if (l2 < 0L) continue;

            this.method_4da53394c97a((((int)cArray[n])));
            ++n;
         }
      }
      return this;
   }

   // Readable facade preserves dispatch through the legacy virtual entry.
   public HashCodeBuilder append(long l, char[] cArray) {
      return method_5fe08fc5e674(l, cArray);
   }

   public HashCodeBuilder method_b9e78ce46a56(double d) {
      java.lang.Long objectArrayArg0__________ = new Long(Double.doubleToLongBits(d));

      return this.append((long)(objectArrayArg0__________));
   }

   // Readable facade preserves dispatch through the legacy virtual entry.
   public HashCodeBuilder append(double d) {
      return method_b9e78ce46a56(d);
   }

   public HashCodeBuilder method_78360d5559b6(long l, double[] dArray) {
      long l2 = l;

      l2 = a ^ l2;
      if (dArray == null) {
         this.iTotal *= this.iConstant;
      } else {
         int n = 0;
         while (n < dArray.length) {
            if (l2 <= 0L) continue;
            java.lang.Double objectArrayArg0___________ = null;
            objectArrayArg0___________ = new Double(dArray[n]);

            this.append((double)(objectArrayArg0___________));
            ++n;
         }
      }
      return this;
   }

   // Readable facade preserves dispatch through the legacy virtual entry.
   public HashCodeBuilder append(long l, double[] dArray) {
      return method_78360d5559b6(l, dArray);
   }

   public HashCodeBuilder method_53c12b50785d(float f) {
      this.iTotal = this.iTotal * this.iConstant + Float.floatToIntBits(f);
      return this;
   }

   // Readable facade preserves dispatch through the legacy virtual entry.
   public HashCodeBuilder append(float f) {
      return method_53c12b50785d(f);
   }

   public HashCodeBuilder method_9853a6c8f1bf(float[] fArray, long l) {
      long l2 = l;
      l2 = a ^ l2;
      if (fArray == null) {
         this.iTotal *= this.iConstant;
      } else {
         int n = 0;
         while (n < fArray.length) {
            if (l2 <= 0L) continue;
            final float objectArrayArg0 = fArray[n];
            this.append((float)(objectArrayArg0));
            ++n;
         }
      }
      return this;
   }

   // Readable facade preserves dispatch through the legacy virtual entry.
   public HashCodeBuilder append(float[] fArray, long l) {
      return method_9853a6c8f1bf(fArray, l);
   }

   public HashCodeBuilder method_001bd0f4f3a9(int n) {
      this.iTotal = this.iTotal * this.iConstant + n;
      return this;
   }

   public HashCodeBuilder method_a0d513e75aa2(long l, int[] nArray) {
      long l2 = l;

      l2 = a ^ l2;
      if (nArray == null) {
         this.iTotal *= this.iConstant;
      } else {
         int n = 0;
         while (n < nArray.length) {
            if (l2 <= 0L) continue;

            this.method_001bd0f4f3a9(nArray[n]);
            ++n;
         }
      }
      return this;
   }

   // Readable facade preserves dispatch through the legacy virtual entry.
   public HashCodeBuilder append(long l, int[] nArray) {
      return method_a0d513e75aa2(l, nArray);
   }

   public HashCodeBuilder method_91d3e827825f(long l) {
      this.iTotal = this.iTotal * this.iConstant + (int)(l ^ l >> 32);
      return this;
   }

   // Readable facade preserves dispatch through the legacy virtual entry.
   public HashCodeBuilder append(long l) {
      return method_91d3e827825f(l);
   }

   public HashCodeBuilder method_bbbf260480ae(long l, long[] lArray) {
      long l2 = l;

      l2 = a ^ l2;
      if (lArray == null) {
         this.iTotal *= this.iConstant;
      } else {
         int n = 0;
         while (n < lArray.length) {
            if (l2 < 0L) continue;
            java.lang.Long objectArrayArg0____________ = null;
            objectArrayArg0____________ = new Long(lArray[n]);

            this.append((long)(objectArrayArg0____________));
            ++n;
         }
      }
      return this;
   }

   // Readable facade preserves dispatch through the legacy virtual entry.
   public HashCodeBuilder append(long l, long[] lArray) {
      return method_bbbf260480ae(l, lArray);
   }

   public HashCodeBuilder method_8c5fbb4b31e3(Object object, long l) {
      long l2 = l;
      long l3 = l2 = a ^ l2;
      long l4 = l3 ^ 0x5EE26ECBE0D1L;
      long l5 = l3 ^ 0x5ACDE708DC7BL;
      long l6 = l3 ^ 0x10AD5B784459L;
      long l7 = l3 ^ 0x103AE1745722L;
      long l8 = l3 ^ 0x4F839D4B828CL;
      long l9 = l3 ^ 0x1FF6461C81C0L;
      long l10 = l3 ^ 0x7BC72EC3F62FL;
      long l11 = l3 ^ 0x2A10BD9B0A55L;
      long l12 = l3 ^ 0x3A8F4898FB08L;
      if (object == null) {
         this.iTotal *= this.iConstant;
      } else if (object.getClass().isArray()) {
         if (object instanceof long[]) {
            long[] objectArrayArg1_________ = (long[])object;
            java.lang.Long objectArrayArg0_____________ = new Long(l8);

            this.append((long)(objectArrayArg0_____________), (long[])(objectArrayArg1_________));
         } else if (object instanceof int[]) {
            int[] objectArrayArg1__________ = (int[])object;
            java.lang.Long objectArrayArg0______________ = new Long(l5);

            this.append((long)(objectArrayArg0______________), (int[])(objectArrayArg1__________));
         } else if (object instanceof short[]) {
            java.lang.Long objectArrayArg1___________ = new Long(l9);
            short[] objectArrayArg0_______________ = (short[])object;

            this.append((short[])(objectArrayArg0_______________), (long)(objectArrayArg1___________));
         } else if (object instanceof char[]) {
            char[] objectArrayArg1____________ = (char[])object;
            java.lang.Long objectArrayArg0________________ = new Long(l12);

            this.append((long)(objectArrayArg0________________), (char[])(objectArrayArg1____________));
         } else if (object instanceof byte[]) {
            java.lang.Long objectArrayArg1_____________ = new Long(l4);
            byte[] objectArrayArg0_________________ = (byte[])object;

            this.append((byte[])(objectArrayArg0_________________), (long)(objectArrayArg1_____________));
         } else if (object instanceof double[]) {
            double[] objectArrayArg1______________ = (double[])object;
            java.lang.Long objectArrayArg0__________________ = new Long(l10);

            this.append((long)(objectArrayArg0__________________), (double[])(objectArrayArg1______________));
         } else if (object instanceof float[]) {
            java.lang.Long objectArrayArg1_______________ = new Long(l7);
            float[] objectArrayArg0___________________ = (float[])object;

            this.append((float[])(objectArrayArg0___________________), (long)(objectArrayArg1_______________));
         } else if (object instanceof boolean[]) {
            boolean[] objectArrayArg1________________ = (boolean[])object;
            java.lang.Long objectArrayArg0____________________ = new Long(l6);

            this.append((long)(objectArrayArg0____________________), (boolean[])(objectArrayArg1________________));
         } else {
            java.lang.Long objectArrayArg1_________________ = new Long(l11);
            java.lang.Object[] objectArrayArg0_____________________ = (Object[])object;

            this.append((java.lang.Object[])(objectArrayArg0_____________________), (long)(objectArrayArg1_________________));
         }
      } else {
         this.iTotal = this.iTotal * this.iConstant + object.hashCode();
      }
      return this;
   }

   // Readable facade preserves dispatch through the legacy virtual entry.
   public HashCodeBuilder append(Object object, long l) {
      return method_8c5fbb4b31e3(object, l);
   }

   public HashCodeBuilder method_0b02e2508be1(Object[] objectArray, long l) {
      long l2 = l;
      long l3 = (l2 = a ^ l2) ^ 0x2A10BD9B0A55L;
      if (objectArray == null) {
         this.iTotal *= this.iConstant;
      } else {
         for (int i = 0; i < objectArray.length; ++i) {
            java.lang.Object objectArray3Arg0_ = null;
            java.lang.Long objectArray3Arg1_ = null;
            objectArray3Arg1_ = new Long(l3);
            objectArray3Arg0_ = objectArray[i];

            this.append((java.lang.Object)(objectArray3Arg0_), (long)(objectArray3Arg1_));
         }
      }
      return this;
   }

   // Readable facade preserves dispatch through the legacy virtual entry.
   public HashCodeBuilder append(Object[] objectArray, long l) {
      return method_0b02e2508be1(objectArray, l);
   }

   public HashCodeBuilder method_6a66527f3162(int n) {
      this.iTotal = this.iTotal * this.iConstant + n;
      return this;
   }

   public HashCodeBuilder method_fbde3ceb1138(short[] sArray, long l) {
      long l2 = l;
      l2 = a ^ l2;
      if (sArray == null) {
         this.iTotal *= this.iConstant;
      } else {
         int n = 0;
         while (n < sArray.length) {
            if (l2 <= 0L) continue;

            this.method_6a66527f3162((((int)sArray[n])));
            ++n;
         }
      }
      return this;
   }

   // Readable facade preserves dispatch through the legacy virtual entry.
   public HashCodeBuilder append(short[] sArray, long l) {
      return method_fbde3ceb1138(sArray, l);
   }

   public HashCodeBuilder appendSuper(int n) {
      this.iTotal = this.iTotal * this.iConstant + n;
      return this;
   }

   public int toHashCode() {
      return this.iTotal;
   }

   public int hashCode() {
      return this.toHashCode();
   }

   static /* synthetic */ Class method_c4b6b6b7726e(String string) {
      try {
         return Class.forName(RuntimeSymbolResolver.a(string));
      }
      catch (ClassNotFoundException classNotFoundException) {
         throw new NoClassDefFoundError(classNotFoundException.getMessage());
      }
   }

   static {
      Vulcan_V = null;
      a = 107282786698369L;
      b = new String[]{"HashCodeBuilder requires a non zero initial value", "HashCodeBuilder requires a non zero multiplier", "ac.vulcan.anticheat.Vulcan_o", "The object to build a hash code for must not be null", "HashCodeBuilder requires an odd multiplier", "Unexpected IllegalAccessException", "ac.vulcan.anticheat.Vulcan_o", "HashCodeBuilder requires an odd initial value"};
      REGISTRY = new ThreadLocal();
   }

   public static void setHashCodeBuilderControlState(String[] stringArray) {
      Vulcan_V = stringArray;
   }

   // Legacy entry retained for reflective and external callers.
   public static void method_35ddd558d193(String[] stringArray) {
      setHashCodeBuilderControlState(stringArray);
   }

   public static String[] getHashCodeBuilderControlState() {
      return Vulcan_V;
   }

   // Legacy entry retained for reflective and external callers.
   public static String[] method_7982f2e20136() {
      return getHashCodeBuilderControlState();
   }

   private static Exception a(Exception exception) {
      return exception;
   }
}
