package org.apache.commons.lang.builder;

import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.Collection;
import org.apache.commons.lang.ArrayUtils;

public class EqualsBuilder {
   private boolean isEquals = true;
   private static final long a = 133139490841729L;
   private static final String b = "Unexpected IllegalAccessException";

   public static boolean method_e212465aa809(long var0, Object var2, Object var3) {
      long var7 = var0;

      var7 = a ^ var7;
      long xorValue = var7 ^ 28341340890957L;

      final java.lang.Object var10007Arg4 = null;
      final java.lang.Object var10007Arg5 = null;
      java.lang.Boolean var10007Arg2 = new Boolean(false);

      return reflectionEquals((java.lang.Object)(var2), (java.lang.Object)(var3), (boolean)(var10007Arg2), (long)(xorValue), (java.lang.Class)((Class)var10007Arg4), (java.lang.String[])((String[])var10007Arg5));
   }

   public static boolean reflectionEquals(Object var0, Object var1, Collection collection, long var3) {
      long var9 = var3;
      var9 = a ^ var9;
      long xorValue2 = var9 ^ 51696830182189L;
      long xorValue3 = var9 ^ 32761204925094L;

      return reflectionEquals((java.lang.Object)(var0), (java.lang.Object)(var1), (java.lang.String[])(ReflectionToStringBuilder.method_6bc2db1d25af(xorValue3, collection)), (long)(xorValue2));
   }

   // Legacy entry retained for reflective and external callers.
   public static boolean method_5aca63fd4d7c(Object var0, Object var1, Collection collection, long var3) {
      return reflectionEquals(var0, var1, collection, var3);
   }

   public static boolean reflectionEquals(Object var0, Object var1, String[] stringArray, long var3) {
      long var10 = var3;
      var10 = a ^ var10;
      long xorValue4 = var10 ^ 119215268832492L;

      final java.lang.Object var10007Arg4_ = null;

      java.lang.Boolean var10007Arg2_ = new Boolean(false);

      return reflectionEquals((java.lang.Object)(var0), (java.lang.Object)(var1), (boolean)(var10007Arg2_), (long)(xorValue4), (java.lang.Class)((Class)var10007Arg4_), (java.lang.String[])(stringArray));
   }

   // Legacy entry retained for reflective and external callers.
   public static boolean method_ff7541db7f4d(Object var0, Object var1, String[] stringArray, long var3) {
      return reflectionEquals(var0, var1, stringArray, var3);
   }

   public static boolean method_825de05f7bed(long var0, Object var2, Object var3, boolean var4) {
      long var11 = var0;

      var11 = a ^ var11;
      long xorValue5 = var11 ^ 137223504364250L;

      final java.lang.Object var10007Arg4__ = null;
      final java.lang.Object var10007Arg5__ = null;
      java.lang.Boolean var10007Arg2__ = new Boolean(var4);

      return reflectionEquals((java.lang.Object)(var2), (java.lang.Object)(var3), (boolean)(var10007Arg2__), (long)(xorValue5), (java.lang.Class)((Class)var10007Arg4__), (java.lang.String[])((String[])var10007Arg5__));
   }

   public static boolean reflectionEquals(long var0, Object var2, Object var3, boolean var4, Class javaType) {
      long var10 = var0;

      var10 = a ^ var10;
      long xorValue6 = var10 ^ 80955154133918L;

      final java.lang.Object var10007Arg5___ = null;
      java.lang.Boolean var10007Arg2___ = new Boolean(var4);

      return reflectionEquals((java.lang.Object)(var2), (java.lang.Object)(var3), (boolean)(var10007Arg2___), (long)(xorValue6), (java.lang.Class)(javaType), (java.lang.String[])((String[])var10007Arg5___));
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   public static boolean reflectionEquals(Object var0, Object var1, boolean var2, long var3, Class javaType2, String[] stringArray2) {
      long var11 = var3;

      var11 = a ^ var11;
      long xorValue7 = var11 ^ 66872687621399L;
      Object var19 = null;
      if (var0 == var1) {
         return true;
      }

      Object var10000 = var0;
      if (var11 > 0L) {
         if (var0 == null) {
            return false;
         }

         var10000 = var1;
      }

      if (var10000 != null) {
         Class javaType3;

         Class javaType4 = var0.getClass();
         Class javaType5 = var1.getClass();
         boolean instance = javaType4.isInstance(var1);
         if (var11 >= 0L) {
            if (instance) {
               javaType3 = javaType4;
               if (var11 > 0L && !javaType5.isInstance(var0)) {
                  javaType3 = javaType5;
               }
            } else {
               instance = javaType5.isInstance(var0);
               if (!instance) {
                  return false;
               }
               javaType3 = javaType5;
               if (var11 >= 0L && !javaType4.isInstance(var1)) {
                  javaType3 = javaType4;
               }
            }
         } else {
            if (!instance) {
               return false;
            }
            javaType3 = javaType5;
         }

         EqualsBuilder equalsBuilder = new EqualsBuilder();

         try {
            java.lang.Class javaType6 = null;
            java.lang.Long var10008Arg3 = null;

            var10008Arg3 = new Long(xorValue7);
            javaType6 = javaType3;

            reflectionAppend(var0, var1, javaType6, var10008Arg3, equalsBuilder, var2, stringArray2);
         } catch (IllegalArgumentException illegalArgumentException) {
            return false;
         }

         do {
            try {
               while (javaType3.getSuperclass() != null) {
                  Object var31 = javaType3;
                  Object var10001 = javaType2;
                  Object[] objectArray = (Object[])var19;
                  if (var11 >= 0L) {
                     if (javaType3 == javaType2) {
                        break;
                     }

                     javaType3 = javaType3.getSuperclass();
                     var31 = var0;
                     var10001 = var1;
                     Object[] objectArray2 = new Object[]{null, null, null, null, equalsBuilder, new Boolean(var2), stringArray2};
                     objectArray2[3] = new Long(xorValue7);
                     objectArray = objectArray2;
                     objectArray2[2] = javaType3;
                  }

                  objectArray[1] = var10001;
                  objectArray[0] = var31;
                  Object[] objectArray3 = objectArray;
                  reflectionAppend(
                     objectArray3[0], objectArray3[1], (Class)objectArray3[2], (Long)objectArray3[3], (EqualsBuilder)objectArray3[4], (Boolean)objectArray3[5], (String[])objectArray3[6]
                  );
               }
            } catch (IllegalArgumentException illegalArgumentException2) {
               return false;
            }
         } while (var11 <= 0L);

         return equalsBuilder.isEquals();
      }

      return false;
   }

   // Legacy entry retained for reflective and external callers.
   public static boolean method_8dfe7a094fea(Object var0, Object var1, boolean var2, long var3, Class javaType2, String[] stringArray2) {
      return reflectionEquals(var0, var1, var2, var3, javaType2, stringArray2);
   }

   private static void reflectionAppend(Object var0, Object var1, Class javaType7, long var3, EqualsBuilder equalsBuilder, boolean var6, String[] stringArray3) {
      boolean var31;

      long var15 = var3;

      byte var11 = (byte)(var6 ? 1 : 0);

      var15 = a ^ var15;
      long xorValue8 = var15 ^ 64785860086783L;
      long xorValue9 = var15 ^ 116514642300129L;
      Field[] declaredFields = javaType7.getDeclaredFields();
      AccessibleObject.setAccessible(declaredFields, true);

      int var25 = 0;

      while (var25 < declaredFields.length && equalsBuilder.isEquals || var15 <= 0L) {
         Field field = declaredFields[var25];
         if (var15 >= 0L) {
            final java.lang.String name = field.getName();

            if (!ArrayUtils.contains((Object[])((java.lang.Object) stringArray3), ((java.lang.Object) name), xorValue8)) {
               int var10000 = field.getName().indexOf(36);
               if (var10000 == -1) {
                  var10000 = var11;
                  if (var10000 == 0) {
                     var31 = Modifier.isTransient(field.getModifiers());
                     if (!(var15 <= 0L)) {
                        if (!(var31)) {
                           var31 = Modifier.isStatic(field.getModifiers());
                           if (!var31) {
                              try {
                                 equalsBuilder.method_07f2050a58f8(field.get(var0), xorValue9, field.get(var1));
                              } catch (IllegalAccessException illegalAccessException) {
                                 throw new InternalError("Unexpected IllegalAccessException");
                              }
                           }
                        }
                     } else {
                        if (!var31) {
                           try {
                              equalsBuilder.method_07f2050a58f8(field.get(var0), xorValue9, field.get(var1));
                           } catch (IllegalAccessException illegalAccessException) {
                              throw new InternalError("Unexpected IllegalAccessException");
                           }
                        }
                     }
                  } else {
                     var31 = Modifier.isStatic(field.getModifiers());

                     if (!var31) {
                        try {
                           equalsBuilder.method_07f2050a58f8(field.get(var0), xorValue9, field.get(var1));
                        } catch (IllegalAccessException illegalAccessException) {
                           throw new InternalError("Unexpected IllegalAccessException");
                        }
                     }
                  }
               }
            }

            var25++;
         }
      }
   }

   public EqualsBuilder appendSuper(long var1, boolean isEquals2) {
      if (!this.isEquals) {
         return this;
      }

      this.isEquals = isEquals2;
      return this;
   }

   public EqualsBuilder method_07f2050a58f8(Object var1, long var2, Object var4) {
      long var10 = var2;

      var10 = a ^ var10;
      long xorValue10 = var10 ^ 25934347938502L;
      long xorValue11 = var10 ^ 125362863779987L;
      long xorValue12 = var10 ^ 46549786456987L;
      long xorValue13 = var10 ^ 72874892713102L;
      long xorValue14 = var10 ^ 131862449544167L;
      long xorValue15 = var10 ^ 121223239524375L;
      long xorValue16 = var10 ^ 111901256576308L;
      long xorValue17 = var10 ^ 139572099822798L;
      long xorValue18 = var10 ^ 129170819721660L;

      if (!this.isEquals) {
         return this;
      }

      Object var10000 = var1;
      if (var10 > 0L) {
         if (var1 == var4) {
            return this;
         }

         var10000 = var1;
      }

      {
         if (var10 > 0L) {
            if (var10000 != null) {
               var10000 = var4;
               if (var10000 != null) {
                  Class javaType8 = var1.getClass();
                  var10000 = javaType8;

                  if (!javaType8.isArray()) {
                     this.isEquals = var1.equals(var4);
                     return this;
                  }

                  var10000 = var1.getClass();

                  if (var10000 != var4.getClass()) {
                     this.setEquals(false);
                     return this;
                  }

                  var10000 = var1;

                  boolean var47 = var10000 instanceof long[];

                  if (var47) {
                     var10000 = this.append((long[])((((long[])var1))), (long)(xorValue15), (long[])((((long[])var4))));

                     return this;
                  }

                  var47 = var1 instanceof int[];

                  if (var47) {
                     var10000 = this.append((long)(xorValue16), (int[])((((int[])var1))), (int[])((((int[])var4))));

                     return this;
                  }

                  var47 = var1 instanceof short[];

                  if (var47) {
                     var10000 = this.append((short[])((((short[])var1))), (short[])((((short[])var4))), (long)(xorValue17));

                     return this;
                  }

                  var47 = var1 instanceof char[];

                  if (var47) {
                     var10000 = this.append((char[])((((char[])var1))), (long)(xorValue11), (char[])((((char[])var4))));

                     return this;
                  }

                  var47 = var1 instanceof byte[];

                  if (var47) {
                     var10000 = this.append((byte[])((((byte[])var1))), (long)(xorValue10), (byte[])((((byte[])var4))));

                     return this;
                  }

                  var47 = var1 instanceof double[];

                  if (var47) {
                     var10000 = this.append((long)(xorValue13), (double[])((((double[])var1))), (double[])((((double[])var4))));

                     return this;
                  }

                  var47 = var1 instanceof float[];

                  if (var47) {
                     var10000 = this.append((((float[])var1)), xorValue14, (((float[])var4)));

                     return this;
                  }

                  var47 = var1 instanceof boolean[];

                  if (var47) {
                     var10000 = this.append((boolean[])((((boolean[])var1))), (long)(xorValue18), (boolean[])((((boolean[])var4))));
                  } else {
                     this.append((java.lang.Object[])((((Object[])var1))), (long)(xorValue12), (java.lang.Object[])((((Object[])var4))));
                  }

                  return this;
               }
            }
         } else {
            if (var10000 != null) {
               Class javaType8 = var1.getClass();
               var10000 = javaType8;

               if (var10000 != var4.getClass()) {
                  return this;
               }

               var10000 = var1;

               boolean var47 = var10000 instanceof long[];

               if (var10 >= 0L) {
                  if (var47) {
                     var10000 = this.append((short[])((((short[])var1))), (short[])((((short[])var4))), (long)(xorValue17));

                     return (EqualsBuilder)var10000;
                  }

                  var47 = var1 instanceof char[];
               }

               if (var10 >= 0L) {
                  if (var47) {
                     var10000 = this.append((char[])((((char[])var1))), (long)(xorValue11), (char[])((((char[])var4))));
                     if (var10 <= 0L) {
                        return (EqualsBuilder)var10000;
                     }

                     return this;
                  }

                  var47 = var1 instanceof byte[];
               }

               if (var10 > 0L) {
                  if (var47) {
                     var10000 = this.append((byte[])((((byte[])var1))), (long)(xorValue10), (byte[])((((byte[])var4))));

                     return this;
                  }

                  var47 = var1 instanceof double[];
               }

               if (var10 > 0L) {
                  if (var47) {
                     var10000 = this.append((long)(xorValue13), (double[])((((double[])var1))), (double[])((((double[])var4))));

                     return this;
                  }

                  var47 = var1 instanceof float[];
               }

               if (var47) {
                  var10000 = this.append((((float[])var1)), xorValue14, (((float[])var4)));
                  if (var10 <= 0L) {
                     return (EqualsBuilder)var10000;
                  }

                  return this;
               }

               var47 = var1 instanceof boolean[];

               if (var47) {
                  var10000 = this.append((boolean[])((((boolean[])var1))), (long)(xorValue18), (boolean[])((((boolean[])var4))));
                  if (var10 < 0L) {
                     return (EqualsBuilder)var10000;
                  }
               } else {
                  this.append((java.lang.Object[])((((Object[])var1))), (long)(xorValue12), (java.lang.Object[])((((Object[])var4))));
               }

               return this;
            }
         }
      }

      this.setEquals(false);
      return this;
   }

   public EqualsBuilder method_de3af1a05705(long var1, long var3, long var5) {
      if (!this.isEquals) {
         return this;
      }

      this.isEquals = var1 == var3;
      return this;
   }

   public EqualsBuilder method_cbddbc195cf1(int var1, long var2, int var4) {
      if (!this.isEquals) {
         return this;
      }

      this.isEquals = var1 == var4;
      return this;
   }

   public EqualsBuilder method_227cceb02568(int var1, int var2, long var3) {
      if (!this.isEquals) {
         return this;
      }

      this.isEquals = var1 == var2;
      return this;
   }

   public EqualsBuilder method_7d209da2cc09(int var1, int var2, long var3) {
      if (!this.isEquals) {
         return this;
      }

      this.isEquals = var1 == var2;
      return this;
   }

   public EqualsBuilder method_f32c7572dde6(long var1, int var3, int var4) {
      if (!this.isEquals) {
         return this;
      }

      this.isEquals = var3 == var4;
      return this;
   }

   public EqualsBuilder method_f408b372a93d(double var1, long var3, double var5) {
      long var13 = var3;

      var13 = a ^ var13;
      long xorValue19 = var13 ^ 41208065328234L;
      if (!this.isEquals) {
         return this;
      }

      long var10001 = Double.doubleToLongBits(var1);
      long var10002 = Double.doubleToLongBits(var5);

      java.lang.Long var10005Arg1 = new Long(var10002);
      java.lang.Long var10005Arg0 = new Long(var10001);

      return this.method_de3af1a05705(var10005Arg0, var10005Arg1, xorValue19);
   }

   // Readable facade preserves dispatch through the legacy virtual entry.
   public EqualsBuilder append(double var1, long var3, double var5) {
      return method_f408b372a93d(var1, var3, var5);
   }

   public EqualsBuilder method_ded76acb5a91(float var1, float var2, long var3) {
      long var10 = var3;
      var10 = a ^ var10;
      long xorValue20 = var10 ^ 96782797940424L;
      if (!this.isEquals) {
         return this;
      }

      int var10001 = Float.floatToIntBits(var1);

      final int var10005Arg2_ = Float.floatToIntBits(var2);
      java.lang.Long var10005Arg1_ = new Long(xorValue20);
      java.lang.Integer var10005Arg0_ = new Integer(var10001);

      return this.method_cbddbc195cf1(var10005Arg0_, var10005Arg1_, var10005Arg2_);
   }

   // Readable facade preserves dispatch through the legacy virtual entry.
   public EqualsBuilder append(float var1, float var2, long var3) {
      return method_ded76acb5a91(var1, var2, var3);
   }

   public EqualsBuilder method_a44406f79e91(boolean var1, long var2, boolean var4) {
      if (!this.isEquals) {
         return this;
      }

      this.isEquals = var1 == var4;
      return this;
   }

   public EqualsBuilder method_08c5510cdd7a(Object[] objectArray4, long var2, Object[] objectArray5) {
      long var11 = var2;

      var11 = a ^ var11;
      long xorValue21 = var11 ^ 46549786456987L;
      Object var15 = null;
      if (!this.isEquals) {
         return this;
      }

      Object[] objectArray6 = objectArray4;
      if (var11 > 0L) {
         if (objectArray4 == objectArray5) {
            return this;
         }

         objectArray6 = objectArray4;
      }

      {
         if (var11 > 0L) {
            if (objectArray6 != null) {
               objectArray6 = objectArray5;
               if (objectArray6 != null) {
                  objectArray6 = objectArray4;
                  int length2 = objectArray6.length;
                  Object[] objectArray7 = (Object[])var15;

                  objectArray7 = objectArray5;

                  if (length2 != objectArray7.length) {
                     this.setEquals(false);
                     return this;
                  }
                  for (int var16 = 0; var16 < objectArray4.length; var16++) {
                     if (!this.isEquals) {
                        break;
                     }

                     this.method_07f2050a58f8(objectArray4[var16], xorValue21, objectArray5[var16]);
                  }
                  return this;
               }
            }
         } else {
            if (objectArray6 != null) {
               objectArray6 = objectArray4;
               int length2 = objectArray6.length;
               Object[] objectArray7 = (Object[])var15;
               if (var11 >= 0L) {
                  objectArray7 = objectArray5;
               }
               if (length2 != objectArray7.length) {
                  this.setEquals(false);
                  return this;
               }
               for (int var16 = 0; var16 < objectArray4.length; var16++) {
                  if (!this.isEquals) {
                     break;
                  }

                  this.method_07f2050a58f8(objectArray4[var16], xorValue21, objectArray5[var16]);
               }
               return this;
            }
         }
      }

      this.setEquals(false);
      return this;
   }

   // Readable facade preserves dispatch through the legacy virtual entry.
   public EqualsBuilder append(Object[] objectArray4, long var2, Object[] objectArray5) {
      return method_08c5510cdd7a(objectArray4, var2, objectArray5);
   }

   public EqualsBuilder method_26e4380f2ffd(long[] longArray, long var2, long[] longArray2) {
      long var11 = var2;

      var11 = a ^ var11;
      long xorValue22 = var11 ^ 79772428477493L;

      if (!this.isEquals) {
         return this;
      }

      long[] longArray3 = longArray;
      if (var11 >= 0L) {
         if (longArray == longArray2) {
            return this;
         }

         longArray3 = longArray;
      }

      {
         if (var11 >= 0L) {
            if (longArray3 != null) {
               longArray3 = longArray2;
               if (longArray3 != null) {
                  longArray3 = longArray;
                  if (longArray3.length != longArray2.length) {
                     this.setEquals(false);
                     return this;
                  }
                  for (int var16 = 0; var16 < longArray.length; var16++) {
                     if (!this.isEquals) {
                        break;
                     }

                     long var10001 = longArray[var16];
                     long var10002 = longArray2[var16];
                     java.lang.Long var10005Arg0__ = null;
                     java.lang.Long var10005Arg1__ = null;

                     var10005Arg1__ = new Long(var10002);
                     var10005Arg0__ = new Long(var10001);

                     this.method_de3af1a05705(var10005Arg0__, var10005Arg1__, xorValue22);
                  }
                  return this;
               }
            }
         } else {
            if (longArray3 != null) {
               longArray3 = longArray;
               if (longArray3.length != longArray2.length) {
                  this.setEquals(false);
                  return this;
               }
               for (int var16 = 0; var16 < longArray.length; var16++) {
                  if (!this.isEquals) {
                     break;
                  }

                  long var10001 = longArray[var16];
                  long var10002 = longArray2[var16];
                  java.lang.Long var10005Arg0__ = null;
                  java.lang.Long var10005Arg1__ = null;

                  var10005Arg1__ = new Long(var10002);
                  var10005Arg0__ = new Long(var10001);

                  this.method_de3af1a05705(var10005Arg0__, var10005Arg1__, xorValue22);
               }
               return this;
            }
         }
      }

      this.setEquals(false);
      return this;
   }

   // Readable facade preserves dispatch through the legacy virtual entry.
   public EqualsBuilder append(long[] longArray, long var2, long[] longArray2) {
      return method_26e4380f2ffd(longArray, var2, longArray2);
   }

   public EqualsBuilder method_6fb7ea22219b(long var1, int[] intArray, int[] intArray2) {
      long var11 = var1;

      var11 = a ^ var11;
      long xorValue23 = var11 ^ 105528592078931L;

      if (!this.isEquals) {
         return this;
      }

      int[] intArray3 = intArray;
      if (var11 >= 0L) {
         if (intArray == intArray2) {
            return this;
         }

         intArray3 = intArray;
      }

      {
         if (var11 >= 0L) {
            if (intArray3 != null) {
               intArray3 = intArray2;
               if (intArray3 != null) {
                  intArray3 = intArray;
                  if (intArray3.length != intArray2.length) {
                     this.setEquals(false);
                     return this;
                  }
                  for (int var16 = 0; var16 < intArray.length; var16++) {
                     if (!this.isEquals) {
                        break;
                     }

                     int var10001 = intArray[var16];
                     java.lang.Integer var10005Arg0___ = null;
                     java.lang.Long var10005Arg1___ = null;
                     final int var10005Arg2___ = intArray2[var16];
                     var10005Arg1___ = new Long(xorValue23);
                     var10005Arg0___ = new Integer(var10001);

                     this.method_cbddbc195cf1(var10005Arg0___, var10005Arg1___, var10005Arg2___);
                  }
                  return this;
               }
            }
         } else {
            if (intArray3 != null) {
               intArray3 = intArray;
               if (intArray3.length != intArray2.length) {
                  this.setEquals(false);
                  return this;
               }
               for (int var16 = 0; var16 < intArray.length; var16++) {
                  if (!this.isEquals) {
                     break;
                  }

                  int var10001 = intArray[var16];
                  java.lang.Integer var10005Arg0___ = null;
                  java.lang.Long var10005Arg1___ = null;
                  final int var10005Arg2___ = intArray2[var16];
                  var10005Arg1___ = new Long(xorValue23);
                  var10005Arg0___ = new Integer(var10001);

                  this.method_cbddbc195cf1(var10005Arg0___, var10005Arg1___, var10005Arg2___);
               }
               return this;
            }
         }
      }

      this.setEquals(false);
      return this;
   }

   // Readable facade preserves dispatch through the legacy virtual entry.
   public EqualsBuilder append(long var1, int[] intArray, int[] intArray2) {
      return method_6fb7ea22219b(var1, intArray, intArray2);
   }

   public EqualsBuilder method_15ed11419509(short[] shortArray, short[] shortArray2, long var3) {
      long var10 = var3;
      var10 = a ^ var10;
      long xorValue24 = var10 ^ 120191354921434L;
      if (!this.isEquals || shortArray == shortArray2) {
         return this;
      }

      if (shortArray != null && shortArray2 != null) {
         if (shortArray.length != shortArray2.length) {
            this.setEquals(false);
            return this;
         }
         for (int var16 = 0; var16 < shortArray.length && this.isEquals; var16++) {
            short var10001 = shortArray[var16];
            short var10002 = shortArray2[var16];
            java.lang.Integer var10005Arg0____ = null;
            java.lang.Integer var10005Arg1____ = null;

            var10005Arg1____ = new Integer(var10002);
            var10005Arg0____ = new Integer(var10001);

            this.method_227cceb02568(var10005Arg0____, var10005Arg1____, xorValue24);
         }
      } else {
         this.setEquals(false);
      }
      return this;
   }

   // Readable facade preserves dispatch through the legacy virtual entry.
   public EqualsBuilder append(short[] shortArray, short[] shortArray2, long var3) {
      return method_15ed11419509(shortArray, shortArray2, var3);
   }

   public EqualsBuilder method_6dc0cdafa7b9(char[] charArray, long var2, char[] charArray2) {
      long var10 = var2;

      var10 = a ^ var10;
      long xorValue25 = var10 ^ 122354739890554L;

      if (!this.isEquals) {
         return this;
      }

      char[] charArray3 = charArray;
      if (var10 > 0L) {
         if (charArray == charArray2) {
            return this;
         }

         charArray3 = charArray;
      }

      {
         if (var10 > 0L) {
            if (charArray3 != null) {
               charArray3 = charArray2;
               if (charArray3 != null) {
                  charArray3 = charArray;
                  if (charArray3.length != charArray2.length) {
                     this.setEquals(false);
                     return this;
                  }
                  for (int var16 = 0; var16 < charArray.length; var16++) {
                     if (!this.isEquals) {
                        break;
                     }

                     char var10001 = charArray[var16];
                     char var10002 = charArray2[var16];
                     java.lang.Integer var10005Arg0_____ = null;
                     java.lang.Integer var10005Arg1_____ = null;

                     var10005Arg1_____ = new Integer(var10002);
                     var10005Arg0_____ = new Integer(var10001);

                     this.method_7d209da2cc09(var10005Arg0_____, var10005Arg1_____, xorValue25);
                  }
                  return this;
               }
            }
         } else {
            if (charArray3 != null) {
               charArray3 = charArray;
               if (charArray3.length != charArray2.length) {
                  this.setEquals(false);
                  return this;
               }
               for (int var16 = 0; var16 < charArray.length; var16++) {
                  if (!this.isEquals) {
                     break;
                  }

                  char var10001 = charArray[var16];
                  char var10002 = charArray2[var16];
                  java.lang.Integer var10005Arg0_____ = null;
                  java.lang.Integer var10005Arg1_____ = null;

                  var10005Arg1_____ = new Integer(var10002);
                  var10005Arg0_____ = new Integer(var10001);

                  this.method_7d209da2cc09(var10005Arg0_____, var10005Arg1_____, xorValue25);
               }
               return this;
            }
         }
      }

      this.setEquals(false);
      return this;
   }

   // Readable facade preserves dispatch through the legacy virtual entry.
   public EqualsBuilder append(char[] charArray, long var2, char[] charArray2) {
      return method_6dc0cdafa7b9(charArray, var2, charArray2);
   }

   public EqualsBuilder method_6bf99c2993ab(byte[] byteArray, long var2, byte[] byteArray2) {
      long var9 = var2;

      var9 = a ^ var9;
      long xorValue26 = var9 ^ 106025164082193L;

      if (!this.isEquals) {
         return this;
      }

      byte[] byteArray3 = byteArray;
      if (var9 >= 0L) {
         if (byteArray == byteArray2) {
            return this;
         }

         byteArray3 = byteArray;
      }

      {
         if (var9 >= 0L) {
            if (byteArray3 != null) {
               byteArray3 = byteArray2;
               { if (var9 <= 0L) {
                     if (byteArray3.length != byteArray2.length) {
                        this.setEquals(false);
                        return this;
                     }
                     for (int var16 = 0; var16 < byteArray.length; var16++) {
                        if (!this.isEquals) {
                           break;
                        }

                        byte var10002 = byteArray[var16];
                        java.lang.Long var10005Arg0______ = null;
                        java.lang.Integer var10005Arg1______ = null;
                        final int var10005Arg2______ = (int)byteArray2[var16];
                        var10005Arg1______ = new Integer(var10002);
                        var10005Arg0______ = new Long(xorValue26);

                        this.method_f32c7572dde6(var10005Arg0______, var10005Arg1______, var10005Arg2______);
                     }
                     return this;
                  }
                  { if (byteArray3 != null) {
                        byteArray3 = byteArray;
                        if (byteArray3.length != byteArray2.length) {
                           this.setEquals(false);
                           return this;
                        }
                        for (int var16 = 0; var16 < byteArray.length; var16++) {
                           if (!this.isEquals) {
                              break;
                           }

                           byte var10002 = byteArray[var16];
                           java.lang.Long var10005Arg0______ = null;
                           java.lang.Integer var10005Arg1______ = null;
                           final int var10005Arg2______ = (int)byteArray2[var16];
                           var10005Arg1______ = new Integer(var10002);
                           var10005Arg0______ = new Long(xorValue26);

                           this.method_f32c7572dde6(var10005Arg0______, var10005Arg1______, var10005Arg2______);
                        }
                        return this;
                     } } }
            }
         } else {
            if (byteArray3 != null) {
               byteArray3 = byteArray;
               if (byteArray3.length != byteArray2.length) {
                  this.setEquals(false);
                  return this;
               }
               for (int var16 = 0; var16 < byteArray.length; var16++) {
                  if (!this.isEquals) {
                     break;
                  }

                  byte var10002 = byteArray[var16];
                  java.lang.Long var10005Arg0______ = null;
                  java.lang.Integer var10005Arg1______ = null;
                  final int var10005Arg2______ = (int)byteArray2[var16];
                  var10005Arg1______ = new Integer(var10002);
                  var10005Arg0______ = new Long(xorValue26);

                  this.method_f32c7572dde6(var10005Arg0______, var10005Arg1______, var10005Arg2______);
               }
               return this;
            }
         }
      }

      this.setEquals(false);
      return this;
   }

   // Readable facade preserves dispatch through the legacy virtual entry.
   public EqualsBuilder append(byte[] byteArray, long var2, byte[] byteArray2) {
      return method_6bf99c2993ab(byteArray, var2, byteArray2);
   }

   public EqualsBuilder method_4ba8030ceb49(long var1, double[] doubleArray, double[] doubleArray2) {
      long var10 = var1;

      var10 = a ^ var10;
      long xorValue27 = var10 ^ 62564744804423L;

      if (!this.isEquals) {
         return this;
      }

      double[] doubleArray3 = doubleArray;
      if (var10 >= 0L) {
         if (doubleArray == doubleArray2) {
            return this;
         }

         doubleArray3 = doubleArray;
      }

      {
         if (var10 > 0L) {
            if (doubleArray3 != null) {
               doubleArray3 = doubleArray2;
               if (doubleArray3 != null) {
                  doubleArray3 = doubleArray;
                  if (doubleArray3.length != doubleArray2.length) {
                     this.setEquals(false);
                     return this;
                  }
                  for (int var16 = 0; var16 < doubleArray.length; var16++) {
                     if (!this.isEquals) {
                        break;
                     }

                     double var10001 = doubleArray[var16];
                     java.lang.Double var10005Arg0_______ = null;
                     java.lang.Long var10005Arg1_______ = null;
                     final double var10005Arg2_______ = doubleArray2[var16];
                     var10005Arg1_______ = new Long(xorValue27);
                     var10005Arg0_______ = new Double(var10001);

                     this.append((double)(var10005Arg0_______), (long)(var10005Arg1_______), (double)(var10005Arg2_______));
                  }
                  return this;
               }
            }
         } else {
            if (doubleArray3 != null) {
               doubleArray3 = doubleArray;
               if (doubleArray3.length != doubleArray2.length) {
                  this.setEquals(false);
                  return this;
               }
               for (int var16 = 0; var16 < doubleArray.length; var16++) {
                  if (!this.isEquals) {
                     break;
                  }

                  double var10001 = doubleArray[var16];
                  java.lang.Double var10005Arg0_______ = null;
                  java.lang.Long var10005Arg1_______ = null;
                  final double var10005Arg2_______ = doubleArray2[var16];
                  var10005Arg1_______ = new Long(xorValue27);
                  var10005Arg0_______ = new Double(var10001);

                  this.append((double)(var10005Arg0_______), (long)(var10005Arg1_______), (double)(var10005Arg2_______));
               }
               return this;
            }
         }
      }

      this.setEquals(false);
      return this;
   }

   // Readable facade preserves dispatch through the legacy virtual entry.
   public EqualsBuilder append(long var1, double[] doubleArray, double[] doubleArray2) {
      return method_4ba8030ceb49(var1, doubleArray, doubleArray2);
   }

   public EqualsBuilder append(float[] floatArray, long var2, float[] floatArray2) {
      long var10 = var2;

      var10 = a ^ var10;
      long xorValue28 = var10 ^ 119576900250825L;

      if (!this.isEquals) {
         return this;
      }

      float[] floatArray3 = floatArray;
      if (var10 > 0L) {
         if (floatArray == floatArray2) {
            return this;
         }

         floatArray3 = floatArray;
      }

      {
         if (var10 > 0L) {
            if (floatArray3 != null) {
               floatArray3 = floatArray2;
               if (floatArray3 != null) {
                  floatArray3 = floatArray;
                  if (floatArray3.length != floatArray2.length) {
                     this.setEquals(false);
                     return this;
                  }
                  for (int var16 = 0; var16 < floatArray.length; var16++) {
                     if (!this.isEquals) {
                        break;
                     }

                     float var10001 = floatArray[var16];
                     float var10002 = floatArray2[var16];
                     java.lang.Float var10005Arg0________ = null;
                     java.lang.Float var10005Arg1________ = null;

                     var10005Arg1________ = new Float(var10002);
                     var10005Arg0________ = new Float(var10001);

                     this.append((float)(var10005Arg0________), (float)(var10005Arg1________), (long)(xorValue28));
                  }
                  return this;
               }
            }
         } else {
            if (floatArray3 != null) {
               floatArray3 = floatArray;
               if (floatArray3.length != floatArray2.length) {
                  this.setEquals(false);
                  return this;
               }
               for (int var16 = 0; var16 < floatArray.length; var16++) {
                  if (!this.isEquals) {
                     break;
                  }

                  float var10001 = floatArray[var16];
                  float var10002 = floatArray2[var16];
                  java.lang.Float var10005Arg0________ = null;
                  java.lang.Float var10005Arg1________ = null;

                  var10005Arg1________ = new Float(var10002);
                  var10005Arg0________ = new Float(var10001);

                  this.append((float)(var10005Arg0________), (float)(var10005Arg1________), (long)(xorValue28));
               }
               return this;
            }
         }
      }

      this.setEquals(false);
      return this;
   }

   public EqualsBuilder method_0555f11ae9d6(boolean[] booleanArray, long var2, boolean[] booleanArray2) {
      long var10 = var2;

      var10 = a ^ var10;
      long xorValue29 = var10 ^ 9022408418814L;

      if (!this.isEquals) {
         return this;
      }

      boolean[] booleanArray3 = booleanArray;
      if (var10 >= 0L) {
         if (booleanArray == booleanArray2) {
            return this;
         }

         booleanArray3 = booleanArray;
      }

      {
         if (var10 >= 0L) {
            if (booleanArray3 != null) {
               booleanArray3 = booleanArray2;
               if (booleanArray3 != null) {
                  booleanArray3 = booleanArray;
                  if (booleanArray3.length != booleanArray2.length) {
                     this.setEquals(false);
                     return this;
                  }
                  for (int var16 = 0; var16 < booleanArray.length; var16++) {
                     if (!this.isEquals) {
                        break;
                     }

                     boolean var10001 = booleanArray[var16];
                     java.lang.Boolean var10005Arg0_________ = null;
                     java.lang.Long var10005Arg1_________ = null;
                     final boolean var10005Arg2_________ = booleanArray2[var16];
                     var10005Arg1_________ = new Long(xorValue29);
                     var10005Arg0_________ = new Boolean(var10001);

                     this.method_a44406f79e91(var10005Arg0_________, var10005Arg1_________, var10005Arg2_________);
                  }
                  return this;
               }
            }
         } else {
            if (booleanArray3 != null) {
               booleanArray3 = booleanArray;
               if (booleanArray3.length != booleanArray2.length) {
                  this.setEquals(false);
                  return this;
               }
               for (int var16 = 0; var16 < booleanArray.length; var16++) {
                  if (!this.isEquals) {
                     break;
                  }

                  boolean var10001 = booleanArray[var16];
                  java.lang.Boolean var10005Arg0_________ = null;
                  java.lang.Long var10005Arg1_________ = null;
                  final boolean var10005Arg2_________ = booleanArray2[var16];
                  var10005Arg1_________ = new Long(xorValue29);
                  var10005Arg0_________ = new Boolean(var10001);

                  this.method_a44406f79e91(var10005Arg0_________, var10005Arg1_________, var10005Arg2_________);
               }
               return this;
            }
         }
      }

      this.setEquals(false);
      return this;
   }

   // Readable facade preserves dispatch through the legacy virtual entry.
   public EqualsBuilder append(boolean[] booleanArray, long var2, boolean[] booleanArray2) {
      return method_0555f11ae9d6(booleanArray, var2, booleanArray2);
   }

   public boolean isEquals() {
      return this.isEquals;
   }

   protected void setEquals(boolean isEquals3) {
      this.isEquals = isEquals3;
   }

   public void reset() {
      this.isEquals = true;
   }

   private static Exception a(Exception exception2) {
      return exception2;
   }
}
