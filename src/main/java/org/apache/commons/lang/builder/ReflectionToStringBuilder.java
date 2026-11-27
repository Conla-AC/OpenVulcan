package org.apache.commons.lang.builder;
import org.apache.commons.lang.ArrayUtils;
import org.apache.commons.lang.builder.ToStringStyle;
import org.apache.commons.lang.builder.ToStringBuilder;

import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;

public class ReflectionToStringBuilder extends ToStringBuilder {
   private boolean appendStatics = false;
   private boolean appendTransients = false;
   private String[] excludeFieldNames;
   private Class upToClass = null;
   private static final long a = 20988093294567L;

   public static String method_e941610a0dfc(Object var0) {
      final boolean var10006Arg3 = false;
      final java.lang.Object var10006Arg4 = null;
      java.lang.Boolean var10006Arg2 = new Boolean(false);
      java.lang.Object toStringStyle2 = null;

      return method_898ee11e4119(var0, (ToStringStyle)toStringStyle2, var10006Arg2, var10006Arg3, (Class)var10006Arg4);
   }

   public static String toString(Object var0, ToStringStyle toStringStyle) {
      final boolean var10006Arg3_ = false;
      final java.lang.Object var10006Arg4_ = null;
      java.lang.Boolean var10006Arg2_ = new Boolean(false);

      return method_898ee11e4119(var0, toStringStyle, var10006Arg2_, var10006Arg3_, (Class)var10006Arg4_);
   }

   public static String method_b28ef42f614b(Object var0, ToStringStyle toStringStyle, boolean var2) {
      final boolean var10006Arg3__ = false;
      final java.lang.Object var10006Arg4__ = null;
      java.lang.Boolean var10006Arg2__ = new Boolean(var2);

      return method_898ee11e4119(var0, toStringStyle, var10006Arg2__, var10006Arg3__, (Class)var10006Arg4__);
   }

   public static String method_93c3edbdf074(Object var0, ToStringStyle toStringStyle, boolean var2, boolean var3) {
      final java.lang.Object var10006Arg4___ = null;
      java.lang.Boolean var10006Arg2___ = new Boolean(var2);

      return method_898ee11e4119(var0, toStringStyle, var10006Arg2___, var3, (Class)var10006Arg4___);
   }

   public static String method_898ee11e4119(Object var0, ToStringStyle toStringStyle, boolean var2, boolean var3, Class javaType) {
      return new ReflectionToStringBuilder(var0, toStringStyle, null, javaType, var2, var3).toString();
   }

   /** @deprecated */
   public static String method_11582f06447e(Object var0, ToStringStyle toStringStyle, boolean var2, Class javaType2) {
      return new ReflectionToStringBuilder(var0, toStringStyle, null, javaType2, var2).toString();
   }

   public static String toStringExclude(long var0, Object var2, String var3) {
      long var7 = var0;

      var7 = a ^ var7;
      long xorValue = var7 ^ 101956531323683L;

      return toStringExclude((long)(xorValue), (java.lang.Object)(var2), (java.lang.String[])(new String[]{var3}));
   }

   public static String method_ec84099636b9(Object var0, long var1, Collection collection) {
      long var9 = var1;

      var9 = a ^ var9;
      long xorValue2 = var9 ^ 49979465668144L;
      long xorValue3 = var9 ^ 88601603148116L;

      return toStringExclude((long)(xorValue2), (java.lang.Object)(var0), (java.lang.String[])(method_6bc2db1d25af(xorValue3, collection)));
   }

   static String[] method_6bc2db1d25af(long var0, Collection collection2) {
      long var7 = var0;

      var7 = a ^ var7;
      long xorValue4 = var7 ^ 44628045493630L;

      return toNoNullStringArray(xorValue4, collection2.toArray());
   }

   static String[] toNoNullStringArray(long var0, Object[] objectArray) {
      long var7 = var0;

      var7 = a ^ var7;
      java.util.List list = new ArrayList(objectArray.length);

      int var11 = 0;

      while (true) {
         Object var10000;
         if (var11 < objectArray.length) {
            var10000 = objectArray;
            if (var7 > 0L) {
               var10000 = objectArray[var11];
            }
         } else {
            var10000 = list;
            if (var7 > 0L) {
               return (String[])list.toArray(ArrayUtils.EMPTY_STRING_ARRAY);
            }
         }

         Object var12 = var10000;
         if (var7 >= 0L) {
            if (var12 != null) {
               list.add(var12.toString());
            }

            var11++;
         }
      }
   }

   public static String toStringExclude(long var0, Object var2, String[] stringArray) {
      long var7 = var0;

      var7 = a ^ var7;
      long xorValue5 = var7 ^ 10735456078267L;
      ReflectionToStringBuilder reflectionToStringBuilder = new ReflectionToStringBuilder(var2);

      return reflectionToStringBuilder.setExcludeFieldNames(xorValue5, stringArray).toString();
   }

   // Legacy entry retained for reflective and external callers.
   public static String method_796ead56d64e(long var0, Object var2, String[] stringArray) {
      return toStringExclude(var0, var2, stringArray);
   }

   public ReflectionToStringBuilder(Object var1) {
      super(var1);
   }

   public ReflectionToStringBuilder(Object var1, ToStringStyle toStringStyle) {
      super(var1, toStringStyle);
   }

   public ReflectionToStringBuilder(Object var1, ToStringStyle toStringStyle, StringBuffer stringBuffer2) {
      super(var1, toStringStyle, stringBuffer2);
   }

   /** @deprecated */
   public ReflectionToStringBuilder(Object object, ToStringStyle recovered_8be627bd9d, StringBuffer stringBuffer, Class clazz, boolean bl) {
      this(prepareConstructorState53_0(object, recovered_8be627bd9d, stringBuffer, clazz, bl), object, recovered_8be627bd9d, stringBuffer, clazz, bl);
   }

   private ReflectionToStringBuilder(ConstructorState53_0 state, Object object, ToStringStyle recovered_8be627bd9d, StringBuffer stringBuffer, Class clazz, boolean bl) {
      super(state.argument0, state.argument1, state.argument2);
      long l2 = state.local_l2;

      this.appendStatics = false;
      this.appendTransients = false;
      this.upToClass = null;

      java.lang.Long objectArrayArg0 = new Long(l2);

      this.setUpToClass(objectArrayArg0, clazz);

      this.setAppendTransients(bl);
   }

   private static ConstructorState53_0 prepareConstructorState53_0(Object object, ToStringStyle recovered_8be627bd9d, StringBuffer stringBuffer, Class clazz, boolean bl) {
      long l2 = (a ^ 0x2E81ABE65FE9L) ^ 0x7735B7F77F2FL;

      return new ConstructorState53_0(object, recovered_8be627bd9d, stringBuffer, l2);
   }

   private static final class ConstructorState53_0 {
      final java.lang.Object argument0;
      final org.apache.commons.lang.builder.ToStringStyle argument1;
      final java.lang.StringBuffer argument2;
      final long local_l2;
      ConstructorState53_0(java.lang.Object argument0, org.apache.commons.lang.builder.ToStringStyle argument1, java.lang.StringBuffer argument2, long local_l2) {
         this.argument0 = argument0;
         this.argument1 = argument1;
         this.argument2 = argument2;
         this.local_l2 = local_l2;
      }
   }

   public ReflectionToStringBuilder(Object var1, ToStringStyle toStringStyle, StringBuffer stringBuffer3, Class javaType3, boolean var5, boolean var6) {
      this(prepareConstructorState53_1(var1, toStringStyle, stringBuffer3, javaType3, var5, var6), var1, toStringStyle, stringBuffer3, javaType3, var5, var6);
   }

   private ReflectionToStringBuilder(ConstructorState53_1 state, Object var1, ToStringStyle toStringStyle, StringBuffer stringBuffer4, Class javaType4, boolean var5, boolean var6) {
      super(state.argument0, state.argument1, state.argument2);
      long local_var92 = state.local_var9;

      this.appendStatics = false;
      this.appendTransients = false;
      this.upToClass = null;

      this.setUpToClass(local_var92, javaType4);

      this.setAppendTransients(var5);

      this.setAppendStatics(var6);
   }

   private static ConstructorState53_1 prepareConstructorState53_1(Object var1, ToStringStyle toStringStyle, StringBuffer stringBuffer5, Class javaType5, boolean var5, boolean var6) {
      long xorValue6 = (a ^ 81214472135492L) ^ 18043892794242L;

      return new ConstructorState53_1(var1, toStringStyle, stringBuffer5, xorValue6);
   }

   private static final class ConstructorState53_1 {
      final java.lang.Object argument0;
      final org.apache.commons.lang.builder.ToStringStyle argument1;
      final java.lang.StringBuffer argument2;
      final long local_var9;
      ConstructorState53_1(java.lang.Object argument0, org.apache.commons.lang.builder.ToStringStyle argument1, java.lang.StringBuffer argument2, long local_var9) {
         this.argument0 = argument0;
         this.argument1 = argument1;
         this.argument2 = argument2;
         this.local_var9 = local_var9;
      }
   }

   protected boolean accept(long var1, Field field) {
      return (((field.getName().indexOf(36) == -1 && (!(Modifier.isTransient(field.getModifiers())) || this.isAppendTransients())) && (!(Modifier.isStatic(field.getModifiers())) || this.isAppendStatics())) && (this.getExcludeFieldNames() == null || !(Arrays.binarySearch(this.getExcludeFieldNames(), field.getName()) >= 0)));
   }

   protected void appendFieldsIn(long var1, Class javaType6) {
      long var9 = var1;

      var9 = a ^ var9;
      long xorValue7 = var9 ^ 84850850645101L;
      long xorValue8 = var9 ^ 51968199021165L;
      long xorValue9 = var9 ^ 100542138152435L;
      if (javaType6.isArray()) {
         this.reflectionAppendArray(xorValue9, this.getObject());
      } else {
         Field[] declaredFields = javaType6.getDeclaredFields();
         AccessibleObject.setAccessible(declaredFields, true);

         for (int var19 = 0; var19 < declaredFields.length; var19++) {
            Field field2 = declaredFields[var19];
            String name = field2.getName();

            if (this.accept(xorValue8, field2)) {
               try {
                  Object value = this.getValue(field2);

                  this.method_1f32101b6330(name, xorValue7, value);
               } catch (IllegalAccessException illegalAccessException) {
                  throw new InternalError("Unexpected IllegalAccessException: " + illegalAccessException.getMessage());
               }
            }
         }
      }
   }

   public String[] getExcludeFieldNames() {
      return this.excludeFieldNames;
   }

   public Class getUpToClass() {
      return this.upToClass;
   }

   protected Object getValue(Field field3) throws IllegalAccessException {
      return field3.get(this.getObject());
   }

   public boolean isAppendStatics() {
      return this.appendStatics;
   }

   public boolean isAppendTransients() {
      return this.appendTransients;
   }

   public ToStringBuilder reflectionAppendArray(long var1, Object var3) {
      long var9 = var1;

      var9 = a ^ var9;
      long xorValue10 = var9 ^ 108858085053000L;

      this.getStyle().reflectionAppendArrayDetail(this.getStringBuffer(), (String)null, xorValue10, var3);
      return this;
   }

   public void setAppendStatics(boolean appendStatics2) {
      this.appendStatics = appendStatics2;
   }

   public void setAppendTransients(boolean appendTransients2) {
      this.appendTransients = appendTransients2;
   }

   public ReflectionToStringBuilder setExcludeFieldNames(long var1, String[] stringArray2) {
      long var8 = var1;

      var8 = a ^ var8;
      long xorValue11 = var8 ^ 84401439999958L;

      this.excludeFieldNames = toNoNullStringArray(xorValue11, (Object[])((java.lang.Object) stringArray2));
      Arrays.sort(this.excludeFieldNames);
      return this;
   }

   public void setUpToClass(long var1, Class upToClass2) {
      if (upToClass2 != null) {
         Object object2 = this.getObject();
         if (object2 != null && !upToClass2.isInstance(object2)) {
            throw new IllegalArgumentException("Specified class is not a superclass of the object");
         }
      }

      this.upToClass = upToClass2;
   }

   public String toString() {
      long xorValue12 = (a ^ 83278334330017L) ^ 132205666388172L;

      if (this.getObject() == null) {
         return this.getStyle().getNullText();
      }

      Class javaType7 = this.getObject().getClass();

      this.appendFieldsIn(xorValue12, javaType7);

      while (javaType7.getSuperclass() != null) {
         if (javaType7 == this.getUpToClass()) {
            break;
         }

         javaType7 = javaType7.getSuperclass();

         this.appendFieldsIn(xorValue12, javaType7);
      }

      return super.toString();
   }

   private static Exception a(Exception exception) {
      return exception;
   }
}
