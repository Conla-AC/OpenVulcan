package org.apache.commons.lang.enums;

import java.util.Iterator;
import java.util.List;
import java.util.Map;
import me.frep.vulcan.spigot.PermutedKeyState;

public class EnumUtils {
   private static final long a = PermutedKeyState.createTransform(-2824583046142632465L, -1269691711935393641L, null).advanceAndExtract(198322180319450L);

   public static Enum method_c532057a32af(Class javaType, String var1, long var2) {
      long var8 = var2;
      var8 = a ^ var8;
      long xorValue = var8 ^ 71035132725405L;

      return Enum.getEnum(xorValue, javaType, var1);
   }

   public static ValuedEnum getEnum(Class javaType2, int var1, long var2) {
      long var9 = var2;
      var9 = a ^ var9;
      long xorValue2 = var9 ^ 120502024339607L;

      java.lang.Integer var10004Arg1 = new Integer(var1);

      return (ValuedEnum)ValuedEnum.getEnum(javaType2, var10004Arg1, xorValue2);
   }

   public static Map getEnumMap(Class javaType3, long var1) {
      long var7 = var1;
      var7 = a ^ var7;
      long xorValue3 = var7 ^ 30837707147471L;

      return Enum.getEnumMap(javaType3, xorValue3);
   }

   public static List getEnumList(long var0, Class javaType4) {
      long var6 = var0;

      var6 = a ^ var6;
      long xorValue4 = var6 ^ 38327863798500L;

      return Enum.getEnumList(javaType4, xorValue4);
   }

   public static Iterator iterator(long var0, Class javaType5) {
      long var6 = var0;

      var6 = a ^ var6;
      long xorValue5 = var6 ^ 78054149586010L;

      return Enum.getEnumList(javaType5, xorValue5).iterator();
   }
}
