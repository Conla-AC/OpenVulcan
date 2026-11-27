package org.apache.commons.lang.legacyenum;

import java.util.Iterator;
import java.util.List;
import java.util.Map;
import me.frep.vulcan.spigot.PermutedKeyState;

/** @deprecated */
public class EnumUtils {
   private static final long a = PermutedKeyState.createTransform(-690993428251268377L, -7998919358425895098L, null).advanceAndExtract(162209592908921L);

   public static Enum getEnum(Class javaType, long var1, String var3) {
      long var7 = var1;

      var7 = a ^ var7;
      long xorValue = var7 ^ 31625163587314L;

      return Enum.getEnum(javaType, xorValue, var3);
   }

   public static ValuedEnum method_dcae242bd70b(Class javaType2, int var1, long var2) {
      long var9 = var2;
      var9 = a ^ var9;
      long xorValue2 = var9 ^ 112346167018493L;

      java.lang.Integer var10004Arg1 = new Integer(var1);

      return (ValuedEnum)ValuedEnum.getEnum(javaType2, var10004Arg1, xorValue2);
   }

   public static Map getEnumMap(Class javaType3, long var1) {
      long var7 = var1;
      var7 = a ^ var7;
      long xorValue3 = var7 ^ 46129261944243L;

      return Enum.getEnumMap(javaType3, xorValue3);
   }

   public static List getEnumList(long var0, Class javaType4) {
      long var6 = var0;

      var6 = a ^ var6;
      long xorValue4 = var6 ^ 77057585316233L;

      return Enum.getEnumList(javaType4, xorValue4);
   }

   public static Iterator iterator(Class javaType5, long var1) {
      long var6 = var1;
      var6 = a ^ var6;
      long xorValue5 = var6 ^ 100448016906521L;

      return Enum.getEnumList(javaType5, xorValue5).iterator();
   }
}
