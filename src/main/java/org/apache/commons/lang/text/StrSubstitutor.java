package org.apache.commons.lang.text;
import org.apache.commons.lang.text.StrMatcher;
import org.apache.commons.lang.text.StrLookup;
import org.apache.commons.lang.text.StrBuilder;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Properties;

public class StrSubstitutor {
   public static final char DEFAULT_ESCAPE = '$';
   public static final StrMatcher DEFAULT_PREFIX;
   public static final StrMatcher DEFAULT_SUFFIX;
   private char escapeChar;
   private StrMatcher prefixMatcher;
   private StrMatcher suffixMatcher;
   private StrLookup variableResolver;
   private boolean enableSubstitutionInVariables;
   private static final long a = 88704396509735L;

   public static String method_741a4eeab534(Object var0, long var1, Map map2) {
      long var9 = var1;

      var9 = a ^ var9;
      long xorValue = var9 ^ 119769547652311L;

      return new StrSubstitutor(map2).method_7cbabe7022e4(var0, xorValue);
   }

   public static String method_32010152613b(Object var0, Map map3, long var2, String var4, String var5) {
      long var13 = var2;

      var13 = a ^ var13;
      long xorValue2 = var13 ^ 27921467592900L;

      return new StrSubstitutor(map3, var4, var5).method_7cbabe7022e4(var0, xorValue2);
   }

   public static String method_11582f06447e(long var0, Object var2, Properties properties) {
      long var9 = var0;

      var9 = a ^ var9;
      long xorValue3 = var9 ^ 27957140502303L;
      HashMap hashMap = new HashMap();
      Enumeration enumeration = properties.propertyNames();

      String var10000;
      while (true) {
         if (!enumeration.hasMoreElements()) {
            var10000 = method_741a4eeab534(var2, xorValue3, (Map)hashMap);
            break;
         }

         String var16 = (String)enumeration.nextElement();
         var10000 = properties.getProperty(var16);
         if (var9 < 0L) {
            break;
         }

         String var17 = var10000;
         hashMap.put(var16, var17);
      }

      return var10000;
   }

   public static String replaceSystemProperties(long var0, Object var2) {
      long var6 = var0;

      var6 = a ^ var6;
      long xorValue4 = var6 ^ 67072806255757L;

      return new StrSubstitutor(StrLookup.systemPropertiesLookup()).method_7cbabe7022e4(var2, xorValue4);
   }

   public StrSubstitutor() {
      this((StrLookup)null, DEFAULT_PREFIX, DEFAULT_SUFFIX, '$');
   }

   public StrSubstitutor(Map map) {
      this(prepareConstructorState53_0(map), map);
   }

   private StrSubstitutor(ConstructorState53_0 state, Map map) {
      this(state.argument0, state.argument1, state.argument2, state.argument3);
      Object[] objectArray = state.local_objectArray;
   }

   private static ConstructorState53_0 prepareConstructorState53_0(Map map) {
      Object[] objectArray = new Object[]{map};

      return new ConstructorState53_0(StrLookup.mapLookup((Map)objectArray[0]), DEFAULT_PREFIX, DEFAULT_SUFFIX, '$', objectArray);
   }

   private static final class ConstructorState53_0 {
      final org.apache.commons.lang.text.StrLookup argument0;
      final org.apache.commons.lang.text.StrMatcher argument1;
      final org.apache.commons.lang.text.StrMatcher argument2;
      final char argument3;
      final Object[] local_objectArray;
      ConstructorState53_0(org.apache.commons.lang.text.StrLookup argument0, org.apache.commons.lang.text.StrMatcher argument1, org.apache.commons.lang.text.StrMatcher argument2, char argument3, Object[] local_objectArray) {
         this.argument0 = argument0;
         this.argument1 = argument1;
         this.argument2 = argument2;
         this.argument3 = argument3;
         this.local_objectArray = local_objectArray;
      }
   }

   public StrSubstitutor(Map map4, String var2, String var3) {
      this(prepareConstructorState53_1(map4, var2, var3), map4, var2, var3);
   }

   private StrSubstitutor(ConstructorState53_1 state, Map map5, String var2, String var3) {
      this(state.argument0, state.argument1, state.argument2, state.argument3);
      Object[] local_var42 = state.local_var4;
   }

   private static ConstructorState53_1 prepareConstructorState53_1(Map map6, String var2, String var3) {
      Object[] objectArray2 = new Object[]{map6};

      return new ConstructorState53_1(StrLookup.mapLookup((Map)objectArray2[0]), var2, var3, '$', objectArray2);
   }

   private static final class ConstructorState53_1 {
      final org.apache.commons.lang.text.StrLookup argument0;
      final java.lang.String argument1;
      final java.lang.String argument2;
      final char argument3;
      final Object[] local_var4;
      ConstructorState53_1(org.apache.commons.lang.text.StrLookup argument0, java.lang.String argument1, java.lang.String argument2, char argument3, Object[] local_var4) {
         this.argument0 = argument0;
         this.argument1 = argument1;
         this.argument2 = argument2;
         this.argument3 = argument3;
         this.local_var4 = local_var4;
      }
   }

   public StrSubstitutor(Map map7, String var2, String var3, char var4) {
      this(prepareConstructorState53_2(map7, var2, var3, var4), map7, var2, var3, var4);
   }

   private StrSubstitutor(ConstructorState53_2 state, Map map8, String var2, String var3, char var4) {
      this(state.argument0, state.argument1, state.argument2, state.argument3);
      Object[] local_var52 = state.local_var5;
   }

   private static ConstructorState53_2 prepareConstructorState53_2(Map map9, String var2, String var3, char var4) {
      Object[] objectArray3 = new Object[]{map9};

      return new ConstructorState53_2(StrLookup.mapLookup((Map)objectArray3[0]), var2, var3, var4, objectArray3);
   }

   private static final class ConstructorState53_2 {
      final org.apache.commons.lang.text.StrLookup argument0;
      final java.lang.String argument1;
      final java.lang.String argument2;
      final char argument3;
      final Object[] local_var5;
      ConstructorState53_2(org.apache.commons.lang.text.StrLookup argument0, java.lang.String argument1, java.lang.String argument2, char argument3, Object[] local_var5) {
         this.argument0 = argument0;
         this.argument1 = argument1;
         this.argument2 = argument2;
         this.argument3 = argument3;
         this.local_var5 = local_var5;
      }
   }

   public StrSubstitutor(StrLookup strLookup) {
      this(strLookup, DEFAULT_PREFIX, DEFAULT_SUFFIX, '$');
   }

   public StrSubstitutor(StrLookup strLookup, String var2, String var3, char var4) {
      super();
      long xorValue5 = a ^ 107062973120884L;
      long xorValue6 = xorValue5 ^ 36435419520696L;
      long xorValue7 = xorValue5 ^ 29117205809600L;

      this.setVariableResolver(strLookup);

      this.setVariablePrefix(xorValue6, var2);

      this.method_807dcdb968d5(var3, xorValue7);

      this.setEscapeChar((((int)var4)));
   }

   public StrSubstitutor(StrLookup strLookup, StrMatcher strMatcher, StrMatcher strMatcher2, char var4) {
      super();
      long xorValue8 = a ^ 59728203350044L;
      long xorValue9 = xorValue8 ^ 112688227456103L;
      long xorValue10 = xorValue8 ^ 92521677119727L;

      this.setVariableResolver(strLookup);

      this.setVariablePrefixMatcher(xorValue9, strMatcher);

      this.setVariableSuffixMatcher(strMatcher2, xorValue10);

      this.setEscapeChar((((int)var4)));
   }

   public String method_01ae43622ede(long var1, String var3) {
      long var9 = var1;

      var9 = a ^ var9;
      long xorValue11 = var9 ^ 39948903291394L;
      StrBuilder strBuilder = new StrBuilder(var3);

      final int var10006Arg3 = var3.length();
      java.lang.Integer var10006Arg2 = new Integer(0);
      java.lang.Long var10006Arg1 = new Long(xorValue11);

      return !this.method_d102965fe2c4(strBuilder, var10006Arg1, var10006Arg2, var10006Arg3) ? var3 : strBuilder.toString();
   }

   public String method_5c0c232f1134(String var1, int var2, int var3, long var4) {
      long var10 = var4;
      var10 = a ^ var10;
      long xorValue12 = var10 ^ 124826930019468L;
      long xorValue13 = var10 ^ 106670941321509L;
      if (var1 == null) {
         return null;
      }

      StrBuilder strBuilder = new StrBuilder(var3);

      java.lang.Long var10006Slot3 = new Long(xorValue12);
      java.lang.Integer var10006Slot2 = new Integer(var3);
      java.lang.Integer var10006Slot1 = new Integer(var2);

      StrBuilder strBuilder2 = strBuilder.method_73b0f2fad2d7(var1, var10006Slot1, var10006Slot2, var10006Slot3);

      java.lang.Integer var10006Slot3______ = new Integer(var3);
      java.lang.Integer var10006Slot2______ = new Integer(0);
      java.lang.Long var10006Slot1______ = new Long(xorValue13);

      return !this.method_d102965fe2c4(strBuilder2, var10006Slot1______, var10006Slot2______, var10006Slot3______)
      ? var1.substring(var2, var2 + var3)
      : strBuilder2.toString();
   }

   public String method_465b563f7f22(long var1, char[] charArray) {
      long var9 = var1;

      var9 = a ^ var9;
      long xorValue14 = var9 ^ 89734090066122L;
      long xorValue15 = var9 ^ 84008801760849L;

      StrBuilder strBuilder2 = new StrBuilder(charArray.length).method_d7307b374cbb(charArray, xorValue14);

      final int length2 = charArray.length;
      java.lang.Integer var10006Arg2_ = new Integer(0);
      java.lang.Long var10006Arg1_ = new Long(xorValue15);

      this.method_d102965fe2c4(strBuilder2, var10006Arg1_, var10006Arg2_, length2);
      return strBuilder2.toString();
   }

   public String method_d26fa53e979c(char[] charArray2, int var2, long var3, int var5) {
      long var12 = var3;

      var12 = a ^ var12;
      long xorValue16 = var12 ^ 50375767908481L;
      long xorValue17 = var12 ^ 107762485888915L;
      if (charArray2 == null) {
         return null;
      }

      StrBuilder strBuilder = new StrBuilder(var5);

      java.lang.Integer var10006Slot3_ = new Integer(var5);
      java.lang.Long var10006Slot2_ = new Long(xorValue17);
      java.lang.Integer var10006Slot1_ = new Integer(var2);
      java.lang.Object var10006Slot0_ = charArray2;

      StrBuilder strBuilder2 = strBuilder.method_97aa77e333f8((char[])var10006Slot0_, var10006Slot1_, var10006Slot2_, var10006Slot3_);

      java.lang.Integer var10006Slot3_______ = new Integer(var5);
      java.lang.Integer var10006Slot2_______ = new Integer(0);
      java.lang.Long var10006Slot1_______ = new Long(xorValue16);

      this.method_d102965fe2c4(strBuilder2, var10006Slot1_______, var10006Slot2_______, var10006Slot3_______);
      return strBuilder2.toString();
   }

   public String method_36a95aec5147(long var1, StringBuffer stringBuffer) {
      long var9 = var1;

      var9 = a ^ var9;
      long xorValue18 = var9 ^ 1439464387571L;
      long xorValue19 = var9 ^ 132122528413757L;
      int var13 = (int)((var9 ^ 132122528413757L) >>> 48);
      int var14 = (int)(xorValue19 << 16 >>> 32);
      int var15 = (int)(xorValue19 << 48 >>> 48);
      StrBuilder strBuilder = new StrBuilder(stringBuffer.length());
      short var21 = (short)var13;

      java.lang.Integer var10006Slot2__ = new Integer(var15);

      java.lang.Integer var10006Slot1__ = new Integer(var14);
      java.lang.Integer var10006Slot0__ = new Integer(var21);

      StrBuilder strBuilder2 = strBuilder.method_80b47f8f16d1(var10006Slot0__, var10006Slot1__, var10006Slot2__, stringBuffer);

      java.lang.Integer var10006Slot3________ = new Integer(strBuilder2.length());
      java.lang.Integer var10006Slot2________ = new Integer(0);
      java.lang.Long var10006Slot1________ = new Long(xorValue18);

      this.method_d102965fe2c4(strBuilder2, var10006Slot1________, var10006Slot2________, var10006Slot3________);
      return strBuilder2.toString();
   }

   public String method_6df9ca90fa03(StringBuffer stringBuffer2, int var2, int var3, long var4) {
      long var11 = var4;
      var11 = a ^ var11;
      long xorValue20 = var11 ^ 69030389958677L;
      long xorValue21 = var11 ^ 52202921567540L;
      if (stringBuffer2 == null) {
         return null;
      }

      StrBuilder strBuilder = new StrBuilder(var3);

      java.lang.Integer var10006Slot3___ = new Integer(var3);
      java.lang.Long var10006Slot2___ = new Long(xorValue21);
      java.lang.Integer var10006Slot1___ = new Integer(var2);

      StrBuilder strBuilder2 = strBuilder.method_bf17e1e60ec7(stringBuffer2, var10006Slot1___, var10006Slot2___, var10006Slot3___);

      java.lang.Integer var10006Slot3_________ = new Integer(var3);
      java.lang.Integer var10006Slot2_________ = new Integer(0);
      java.lang.Long var10006Slot1_________ = new Long(xorValue20);

      this.method_d102965fe2c4(strBuilder2, var10006Slot1_________, var10006Slot2_________, var10006Slot3_________);
      return strBuilder2.toString();
   }

   public String replace(long var1, StrBuilder strBuilder) {
      long var9 = var1;

      var9 = a ^ var9;
      long xorValue22 = var9 ^ 54977687408099L;
      long xorValue23 = var9 ^ 48515179327223L;

      StrBuilder strBuilder4 = new StrBuilder(strBuilder.length()).method_82d57c0eef23(strBuilder, xorValue23);

      final int strBuilder4Length = strBuilder4.length();
      java.lang.Integer var10006Arg2__ = new Integer(0);
      java.lang.Long var10006Arg1__ = new Long(xorValue22);

      this.method_d102965fe2c4(strBuilder4, var10006Arg1__, var10006Arg2__, strBuilder4Length);
      return strBuilder4.toString();
   }

   public String method_f238aa4c06ae(StrBuilder strBuilder, int var2, int var3, long var4) {
      long var13 = var4;
      var13 = a ^ var13;
      long xorValue24 = var13 ^ 139782328200934L;
      long xorValue25 = var13 ^ 83773207104383L;
      if (strBuilder == null) {
         return null;
      }

      StrBuilder strBuilder3 = new StrBuilder(var3);

      java.lang.Integer var10006Slot3____ = new Integer(var3);
      java.lang.Integer var10006Slot2____ = new Integer(var2);

      java.lang.Long var10006Slot0____ = new Long(xorValue24);

      StrBuilder strBuilder4 = strBuilder3.method_85b09d54db31(var10006Slot0____, strBuilder, var10006Slot2____, var10006Slot3____);

      java.lang.Integer var10006Slot3__________ = new Integer(var3);
      java.lang.Integer var10006Slot2__________ = new Integer(0);
      java.lang.Long var10006Slot1__________ = new Long(xorValue25);

      this.method_d102965fe2c4(strBuilder4, var10006Slot1__________, var10006Slot2__________, var10006Slot3__________);
      return strBuilder4.toString();
   }

   public String method_7cbabe7022e4(Object var1, long var2) {
      long var8 = var2;
      var8 = a ^ var8;
      long xorValue26 = var8 ^ 39567437857792L;
      long xorValue27 = var8 ^ 2507264377780L;
      if (var1 == null) {
         return null;
      }

      StrBuilder strBuilder2 = new StrBuilder().method_0403f648e3c4(var1, xorValue27);

      final int strBuilder2Length = strBuilder2.length();
      java.lang.Integer var10006Arg2___ = new Integer(0);
      java.lang.Long var10006Arg1___ = new Long(xorValue26);

      this.method_d102965fe2c4(strBuilder2, var10006Arg1___, var10006Arg2___, strBuilder2Length);
      return strBuilder2.toString();
   }

   public boolean method_1ecf3bd10635(StringBuffer stringBuffer3, long var2) {
      long var8 = var2;
      var8 = a ^ var8;
      long xorValue28 = var8 ^ 107437963583908L;
      int var11 = (int)((var8 ^ 107437963583908L) >>> 32);
      int var12 = (int)(xorValue28 << 32 >>> 48);
      int var13 = (int)(xorValue28 << 48 >>> 48);
      if (stringBuffer3 == null) {
         return false;
      }

      int var10004 = stringBuffer3.length();
      short var10006 = (short)var12;
      char var10007 = (char)var13;

      java.lang.Integer var10008Arg4 = new Integer(var10007);
      java.lang.Integer var10008Arg3 = new Integer(var10006);
      java.lang.Integer var10008Arg2 = new Integer(0);

      java.lang.Integer var10008Arg0 = new Integer(var11);

      return this.method_74546ed9c1f6(var10008Arg0, stringBuffer3, var10008Arg2, var10008Arg3, var10008Arg4, var10004);
   }

   public boolean method_74546ed9c1f6(int var1, StringBuffer stringBuffer4, int var3, int var4, int var5, int var6) {
      long xorValue29 = ((long)var1 << 32 | (long)var4 << 48 >>> 32 | (long)var5 << 48 >>> 48) ^ a;
      long xorValue30 = xorValue29 ^ 9877097342499L;
      long xorValue31 = xorValue29 ^ 27804068940546L;
      if (stringBuffer4 == null) {
         return false;
      }

      StrBuilder strBuilder = new StrBuilder(var6);

      java.lang.Integer var10006Slot3_____ = new Integer(var6);
      java.lang.Long var10006Slot2_____ = new Long(xorValue31);
      java.lang.Integer var10006Slot1_____ = new Integer(var3);

      StrBuilder strBuilder2 = strBuilder.method_bf17e1e60ec7(stringBuffer4, var10006Slot1_____, var10006Slot2_____, var10006Slot3_____);

      java.lang.Integer var10006Slot3___________ = new Integer(var6);
      java.lang.Integer var10006Slot2___________ = new Integer(0);
      java.lang.Long var10006Slot1___________ = new Long(xorValue30);

      if (!this.method_d102965fe2c4(strBuilder2, var10006Slot1___________, var10006Slot2___________, var10006Slot3___________)) {
         return false;
      }

      stringBuffer4.replace(var3, var3 + var6, strBuilder2.toString());
      return true;
   }

   public boolean replaceIn(StrBuilder strBuilder, long var2) {
      long var9 = var2;
      var9 = a ^ var9;
      long xorValue32 = var9 ^ 93069479502182L;
      if (strBuilder == null) {
         return false;
      }

      final int strBuilderLength = strBuilder.length();
      java.lang.Integer var10006Arg2____ = new Integer(0);
      java.lang.Long var10006Arg1____ = new Long(xorValue32);

      return this.method_d102965fe2c4(strBuilder, var10006Arg1____, var10006Arg2____, strBuilderLength);
   }

   public boolean method_357416407161(StrBuilder strBuilder, int var2, long var3, int var5) {
      long var11 = var3;

      var11 = a ^ var11;
      long xorValue33 = var11 ^ 129653265251421L;
      if (strBuilder == null) {
         return false;
      }

      java.lang.Integer var10006Arg2_____ = new Integer(var2);
      java.lang.Long var10006Arg1_____ = new Long(xorValue33);

      return this.method_d102965fe2c4(strBuilder, var10006Arg1_____, var10006Arg2_____, var5);
   }

   protected boolean method_d102965fe2c4(StrBuilder strBuilder, long var2, int var4, int var5) {
      long var13 = var2;

      var13 = a ^ var13;
      long xorValue34 = var13 ^ 104273899594383L;

      final java.lang.Object var10007Arg4 = null;
      java.lang.Long var10007Arg2 = new Long(xorValue34);
      java.lang.Integer var10007Arg1 = new Integer(var4);

      return this.substitute(strBuilder, var10007Arg1, var10007Arg2, var5, (List)var10007Arg4) > 0;
   }

   private int substitute(StrBuilder strBuilder, int var2, long var3, int var5, List list) {
      long var11 = var3;

      List list2 = list;
      var11 = a ^ var11;
      long xorValue35 = var11 ^ 17818603989393L;
      long xorValue36 = var11 ^ 137969173361418L;
      long xorValue37 = var11 ^ 45500837561670L;
      long xorValue38 = var11 ^ 88704396509735L;
      long xorValue39 = var11 ^ 104273899594383L;
      long xorValue40 = var11 ^ 12220176743593L;
      long xorValue41 = var11 ^ 902903174439L;

      StrMatcher variablePrefixMatcher = this.getVariablePrefixMatcher();

      StrMatcher variableSuffixMatcher = this.getVariableSuffixMatcher();

      char escapeChar2 = this.getEscapeChar();
      byte var31 = 0;
      byte var35 = 0;
      boolean var36 = false;
      int var37 = 0;
      char[] buffer2 = strBuilder.buffer;
      int var39 = var2 + var5;
      int var40 = var2;

      int var69;
      while (true) {
         boolean advanceSubstitutionIteration = false;
         boolean stopSubstitution = false;

         for (var69 = var40; var69 < var39 || var11 < 0L; var69 = var31) {
            java.lang.Object var10007Slot0 = null;
            java.lang.Integer var10007Slot1 = null;
            java.lang.Integer var10007Slot2 = null;
            java.lang.Long var10007Slot3 = null;
            java.lang.Integer var10007Slot4 = new Integer(var39);
            var10007Slot3 = new Long(xorValue41);
            var10007Slot2 = new Integer(var2);
            var10007Slot1 = new Integer(var40);
            var10007Slot0 = buffer2;

            int match = variablePrefixMatcher.isMatch((char[])var10007Slot0, var10007Slot1, var10007Slot2, var10007Slot3, var10007Slot4);
            var69 = match;

            while (true) {
               boolean advanceSubstitutionIteration2 = false;

               if (var11 < 0L) { stopSubstitution = true; break; }

               int var10001 = var31;
               if (var11 > 0L) {
                  if (var69 == 0) {
                     var40++;

                     advanceSubstitutionIteration = true; break;
                  }

                  var69 = var40;

                  var10001 = var31;
               }

               if (var11 > 0L) {
                  var10001 = var2;
               }

               if (var69 > var10001 && buffer2[var40 - 1] == escapeChar2) {
                  var10001 = var40 - 1;
                  java.lang.Integer var10004Arg0 = null;

                  var10004Arg0 = new Integer(var10001);

                  strBuilder.deleteCharAt(var10004Arg0, xorValue40);
                  buffer2 = strBuilder.buffer;
                  var37--;
                  var36 = true;
                  var39--;

                  advanceSubstitutionIteration = true; break;
               }

               int var42 = var40;
               var40 += match;
               int var43 = 0;
               int var44 = 0;

               while (true) {
                  int var70 = var40;

                  while (true) {
                     if (var70 >= var39) { advanceSubstitutionIteration = true; break; }

                     var69 = (this.isEnableSubstitutionInVariables() ? 1 : 0);
                     if (var11 <= 0L) { advanceSubstitutionIteration2 = true; break; }

                     if (var69 != 0) {
                        java.lang.Object var10007Slot0_ = null;
                        java.lang.Integer var10007Slot1_ = null;
                        java.lang.Integer var10007Slot2_ = null;
                        java.lang.Long var10007Slot3_ = null;
                        java.lang.Integer var10007Slot4_ = new Integer(var39);
                        var10007Slot3_ = new Long(xorValue41);
                        var10007Slot2_ = new Integer(var2);
                        var10007Slot1_ = new Integer(var40);
                        var10007Slot0_ = buffer2;

                        var69 = var43 = variablePrefixMatcher.isMatch(
                           (char[])var10007Slot0_, var10007Slot1_, var10007Slot2_, var10007Slot3_, var10007Slot4_
                        );

                        if (var69 != 0) {
                           var44++;
                           var40 += var43;
                           var69 = var31;

                           break;
                        }
                     }

                     java.lang.Object var10007Slot0__ = null;
                     java.lang.Integer var10007Slot1__ = null;
                     java.lang.Integer var10007Slot2__ = null;
                     java.lang.Long var10007Slot3__ = null;
                     java.lang.Integer var10007Slot4__ = new Integer(var39);
                     var10007Slot3__ = new Long(xorValue41);
                     var10007Slot2__ = new Integer(var2);
                     var10007Slot1__ = new Integer(var40);
                     var10007Slot0__ = buffer2;

                     var69 = variableSuffixMatcher.isMatch((char[])var10007Slot0__, var10007Slot1__, var10007Slot2__, var10007Slot3__, var10007Slot4__);

                     var43 = var69;
                     var69 = var43;

                     if (var69 == 0) {
                        var40++;
                        var70 = var31;

                        break;
                     }

                     var69 = var44;

                     if (var69 == 0) {
                        String var45 = new String(buffer2, var42 + match, var40 - var42 - match);

                        if (this.isEnableSubstitutionInVariables()) {
                           StrBuilder strBuilder3 = new StrBuilder(var45);

                           java.lang.Long var10006Arg1______ = null;
                           java.lang.Integer var10006Arg2______ = null;
                           final int strBuilder3Length = strBuilder3.length();
                           var10006Arg2______ = new Integer(0);
                           var10006Arg1______ = new Long(xorValue39);

                           this.method_d102965fe2c4(strBuilder3, var10006Arg1______, var10006Arg2______, strBuilder3Length);
                           var45 = strBuilder3.toString();
                        }

                        var40 += var43;
                        int var67 = var40;

                        if (list2 == null) {
                           list2 = new ArrayList();
                           list2.add(new String(buffer2, var2, var5));
                        }

                        this.checkCyclicSubstitution(var45, xorValue35, list2);
                        list2.add(var45);

                        java.lang.String var10007Slot0___ = null;

                        java.lang.Integer var10007Slot2___ = null;
                        java.lang.Long var10007Slot3___ = null;
                        java.lang.Integer var10007Slot4___ = new Integer(var67);
                        var10007Slot3___ = new Long(xorValue36);
                        var10007Slot2___ = new Integer(var42);

                        var10007Slot0___ = var45;

                        String var47 = this.resolveVariable(
                           var10007Slot0___, strBuilder, var10007Slot2___, var10007Slot3___, var10007Slot4___
                        );

                        if (var47 != null) {
                           int var48 = var47.length();
                           java.lang.Integer var74Arg0 = null;
                           java.lang.Integer var74Arg1 = null;

                           var74Arg1 = new Integer(var67);
                           var74Arg0 = new Integer(var42);

                           strBuilder.replace(var74Arg0, var74Arg1, xorValue37, var47);
                           var36 = true;

                           java.lang.Integer var10007Slot1____ = null;
                           java.lang.Long var10007Slot2____ = null;
                           java.lang.Integer var10007Slot3____ = new Integer(var48);
                           java.util.List list3 = list2;
                           var10007Slot2____ = new Long(xorValue38);
                           var10007Slot1____ = new Integer(var42);

                           int var49 = this.substitute(
                              strBuilder, var10007Slot1____, var10007Slot2____, var10007Slot3____, list3
                           );
                           var49 += var48 - (var67 - var42);
                           var40 += var49;
                           var39 += var49;
                           var37 += var49;
                           buffer2 = strBuilder.buffer;
                        }

                        list2.remove(list2.size() - 1);

                        advanceSubstitutionIteration = true; break;
                     }

                     var44--;
                     var40 += var43;
                     var69 = var31;

                     break;
                  }
                  if (advanceSubstitutionIteration2 || advanceSubstitutionIteration) { break; }
               }
               if (advanceSubstitutionIteration2) { continue; }

               if (advanceSubstitutionIteration) { break; }
            }
            if (stopSubstitution || advanceSubstitutionIteration) { break; }
         }
         if (stopSubstitution) { break; }

         if (advanceSubstitutionIteration) { continue; }

         var69 = var35;
         break;
      }

      if (var69 != 0) {
         return var36 ? 1 : 0;
      }

      return var37;
   }

   private void checkCyclicSubstitution(String var1, long var2, List list4) {
      long var10 = var2;

      var10 = a ^ var10;
      long xorValue42 = var10 ^ 84845672135706L;
      long xorValue43 = var10 ^ 44262818102530L;
      long xorValue44 = var10 ^ 70320471150221L;
      if (!(list4.contains(var1))) { return; }

      StrBuilder strBuilder = new StrBuilder(256);

      strBuilder.method_3b70779378b4(xorValue42, "Infinite loop in property interpolation of ");

      strBuilder.method_0403f648e3c4(list4.remove(0), xorValue44);

      strBuilder.method_3b70779378b4(xorValue42, ": ");

      strBuilder.method_55905071bb12((Collection)((java.lang.Object) list4), "->", xorValue43);
      throw new IllegalStateException(strBuilder.toString());
   }

   protected String resolveVariable(String var1, StrBuilder strBuilder, int var3, long var4, int var6) {
      long var15 = var4;
      var15 = a ^ var15;
      long xorValue45 = var15 ^ 33678024405286L;

      StrLookup variableResolver2 = this.getVariableResolver();
      if (variableResolver2 == null) {
         return null;
      }

      return variableResolver2.lookup(var1, xorValue45);
   }

   public char getEscapeChar() {
      return this.escapeChar;
   }

   public void setEscapeChar(int escapeChar3) {
      this.escapeChar = (char)escapeChar3;
   }

   public StrMatcher getVariablePrefixMatcher() {
      return this.prefixMatcher;
   }

   public StrSubstitutor setVariablePrefixMatcher(long var1, StrMatcher strMatcher) {
      if (strMatcher == null) {
         throw new IllegalArgumentException("Variable prefix matcher must not be null!");
      }

      this.prefixMatcher = strMatcher;
      return this;
   }

   public StrSubstitutor method_9dd33e065f08(int var1, long var2) {
      long var9 = var2;
      var9 = a ^ var9;
      long xorValue46 = var9 ^ 138448370460293L;

      return this.setVariablePrefixMatcher(xorValue46, StrMatcher.charMatcher(var1));
   }

   public StrSubstitutor setVariablePrefix(long var1, String var3) {
      long var8 = var1;

      var8 = a ^ var8;
      long xorValue47 = var8 ^ 71459998288272L;
      long xorValue48 = var8 ^ 54445704549622L;

      return this.setVariablePrefixMatcher(xorValue47, StrMatcher.stringMatcher(xorValue48, var3));
   }

   public StrMatcher getVariableSuffixMatcher() {
      return this.suffixMatcher;
   }

   public StrSubstitutor setVariableSuffixMatcher(StrMatcher strMatcher, long var2) {
      if (strMatcher == null) {
         throw new IllegalArgumentException("Variable suffix matcher must not be null!");
      }

      this.suffixMatcher = strMatcher;
      return this;
   }

   public StrSubstitutor setVariableSuffix(int var1, long var2) {
      long var8 = var2;
      var8 = a ^ var8;
      long xorValue49 = var8 ^ 29636155522490L;

      return this.setVariableSuffixMatcher(StrMatcher.charMatcher(var1), xorValue49);
   }

   public StrSubstitutor method_807dcdb968d5(String var1, long var2) {
      long var9 = var2;
      var9 = a ^ var9;
      long xorValue50 = var9 ^ 11942297617294L;
      long xorValue51 = var9 ^ 81357941205600L;
      if (var1 == null) {
         throw new IllegalArgumentException("Variable suffix must not be null!");
      }

      return this.setVariableSuffixMatcher(StrMatcher.stringMatcher(xorValue50, var1), xorValue51);
   }

   public StrLookup getVariableResolver() {
      return this.variableResolver;
   }

   public void setVariableResolver(StrLookup strLookup) {
      this.variableResolver = strLookup;
   }

   public boolean isEnableSubstitutionInVariables() {
      return this.enableSubstitutionInVariables;
   }

   public void setEnableSubstitutionInVariables(boolean enableSubstitutionInVariables2) {
      this.enableSubstitutionInVariables = enableSubstitutionInVariables2;
   }

   static {
      long var10 = 125311620909882L;
      final long var12Arg0 = var10;
      final java.lang.String var12Arg1 = "${";
      DEFAULT_PREFIX = StrMatcher.stringMatcher(var12Arg0, "${");
      final long var13Arg0__ = var10;
      final java.lang.String var13Arg1 = "}";
      DEFAULT_SUFFIX = StrMatcher.stringMatcher(var13Arg0__, "}");
   }

   private static IllegalStateException a(IllegalStateException illegalStateException) {
      return illegalStateException;
   }
}
