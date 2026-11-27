package org.apache.commons.lang.builder;

import java.io.Serializable;
import java.lang.reflect.Array;
import java.util.Collection;
import java.util.Map;
import java.util.WeakHashMap;
import org.apache.commons.lang.ClassUtils;
import org.apache.commons.lang.ObjectUtils;

public abstract class ToStringStyle implements Serializable {
   // Pin the pre-rename default UID; restoring the binary class name must not change it.
   private static final long serialVersionUID = -4926522282101283573L;
   public static final ToStringStyle DEFAULT_STYLE = new ToStringStyle$DefaultToStringStyle();
   public static final ToStringStyle MULTI_LINE_STYLE = new ToStringStyle$MultiLineToStringStyle();
   public static final ToStringStyle NO_FIELD_NAMES_STYLE = new ToStringStyle$NoFieldNameToStringStyle();
   public static final ToStringStyle SHORT_PREFIX_STYLE = new ToStringStyle$ShortPrefixToStringStyle();
   public static final ToStringStyle SIMPLE_STYLE = new ToStringStyle$SimpleToStringStyle();
   private static final ThreadLocal REGISTRY = new ThreadLocal();
   private boolean useFieldNames = true;
   private boolean useClassName = true;
   private boolean useShortClassName = false;
   private boolean useIdentityHashCode = true;
   private String contentStart = "[";
   private String contentEnd = "]";
   private String fieldNameValueSeparator = "=";
   private boolean fieldSeparatorAtStart = false;
   private boolean fieldSeparatorAtEnd = false;
   private String fieldSeparator = ",";
   private String arrayStart = "{";
   private String arraySeparator = ",";
   private boolean arrayContentDetail = true;
   private String arrayEnd = "}";
   private boolean defaultFullDetail = true;
   private String nullText;
   private String sizeStartText;
   private String sizeEndText;
   private String summaryObjectStartText;
   private String summaryObjectEndText;
   private static String[] Vulcan_I = new String[]{null, null, null, null, null};
   private static final long a = 58586770058241L;

   static Map getRegistry() {
      return (Map)REGISTRY.get();
   }

   static boolean isRegistered(Object var0, long var1) {
      Map registry = getRegistry();
      return registry != null && registry.containsKey(var0);
   }

   static void register(long var0, Object var2) { if (var2 == null) { return; }

      Map registry = getRegistry();
      if (registry == null) {
         registry = new WeakHashMap();
         REGISTRY.set(registry);
      }

      registry.put(var2, null);
   }

   static void unregister(Object var0, long var1) {
      long var6 = var1;
      var6 = a ^ var6;
      if (var0 == null) { return; }

      Map registry = getRegistry();

      if (var6 > 0L) {
         if (registry == null) {
            return;
         }

         registry.remove(var0);
      }

      if (registry.isEmpty()) {
         REGISTRY.set(null);
      }
   }

   protected ToStringStyle() {
      this.nullText = "<null>";
      this.sizeStartText = "<size=";
      this.sizeEndText = ">";
      this.summaryObjectStartText = "<";
      this.summaryObjectEndText = ">";
   }

   public void appendSuper(StringBuffer stringBuffer, String var2, long var3) {
      long var9 = var3;
      var9 = a ^ var9;
      long xorValue = var9 ^ 15676604267241L;

      this.appendToString(stringBuffer, xorValue, var2);
   }

   public void appendToString(StringBuffer stringBuffer2, long var2, String var4) {
      long var11 = var2;

      var11 = a ^ var11;
      long xorValue2 = var11 ^ 37671565334351L;
      Object var15 = null;
      int var16 = var4.indexOf(this.contentStart) + this.contentStart.length();
      int var17 = var4.lastIndexOf(this.contentEnd);

      if (var11 > 0L && var16 == var17 || !(var16 >= 0) || !(var17 >= 0)) {
         return;
      }

      String var18 = var4.substring(var16, var17);

      Object[] objectArray = (Object[])var15;
      if (var11 > 0L) {
         if (this.fieldSeparatorAtStart) {
            this.removeLastFieldSeparator(xorValue2, stringBuffer2);
         }

         stringBuffer2.append(var18);

         Object[] objectArray2 = new Object[1];
         objectArray = objectArray2;
         objectArray2[0] = stringBuffer2;
      }

      Object[] objectArray3 = objectArray;
      this.appendFieldSeparator((StringBuffer)objectArray3[0]);
   }

   public void appendStart(StringBuffer stringBuffer3, long var2, Object var4) {
      long var10 = var2;

      var10 = a ^ var10;
      long xorValue3 = var10 ^ 56138757107752L;
      long xorValue4 = var10 ^ 37700287519757L;

      this.appendClassName(stringBuffer3, xorValue3, var4);

      this.appendIdentityHashCode(stringBuffer3, var4, xorValue4);

      this.appendContentStart(stringBuffer3);
      if (this.fieldSeparatorAtStart) {
         this.appendFieldSeparator(stringBuffer3);
      }
   }

   public void appendEnd(StringBuffer stringBuffer4, long var2, Object var4) {
      long var11 = var2;

      var11 = a ^ var11;
      long xorValue5 = var11 ^ 46251847513902L;
      long xorValue6 = var11 ^ 42318190957232L;
      if (!this.fieldSeparatorAtEnd) {
         this.removeLastFieldSeparator(xorValue6, stringBuffer4);
      }

      this.appendContentEnd(stringBuffer4);

      unregister(var4, xorValue5);
   }

   protected void removeLastFieldSeparator(long var1, StringBuffer stringBuffer5) {
      char var17;
      long var9 = var1;

      var9 = a ^ var9;
      int var12 = stringBuffer5.length();

      int fieldSeparatorLength = this.fieldSeparator.length();
      if (var12 <= 0) { return; }

      int var10000 = fieldSeparatorLength;
      if (var9 >= 0L) {
         if (fieldSeparatorLength <= 0) {
            return;
         }

         var10000 = var12;
      }

      if (var10000 < fieldSeparatorLength) { return; }

      byte var14 = 1;
      int var15 = 0;

      while (var15 < fieldSeparatorLength) {
         var17 = stringBuffer5.charAt(var12 - 1 - var15);
         if (var9 <= 0L) {
            if (var17 != 0) {
               stringBuffer5.setLength(var12 - fieldSeparatorLength);
            }
            return;
         }

         if (var17 != this.fieldSeparator.charAt(fieldSeparatorLength - 1 - var15)) {
            var14 = 0;

            break;
         }

         var15++;
      }

      var17 = (char)var14;

      if (var17 != 0) {
         stringBuffer5.setLength(var12 - fieldSeparatorLength);
      }
   }

   public void method_726a0667d0a6(long var1, StringBuffer stringBuffer6, String var4, Object var5, Boolean var6) {
      long var15 = var1;

      var15 = a ^ var15;
      long xorValue7 = var15 ^ 87626140849562L;
      long xorValue8 = var15 ^ 110448667869677L;
      long xorValue9 = var15 ^ 41712260979546L;

      this.appendFieldStart(stringBuffer6, xorValue7, var4);
      if (var5 == null) {
         this.appendNullText(stringBuffer6, var4);
         if (var15 < 0L) {
            return;
         }
      } else {
         boolean fullDetail = this.isFullDetail(xorValue9, var6);

         java.lang.Long var10007Arg0 = new Long(xorValue8);

         this.appendInternal(var10007Arg0, stringBuffer6, var4, var5, fullDetail);
      }

      this.appendFieldEnd(stringBuffer6, var4);
   }

   // Readable facade preserves dispatch through the legacy virtual entry.
   public void append(long var1, StringBuffer stringBuffer6, String var4, Object var5, Boolean var6) {
      method_726a0667d0a6(var1, stringBuffer6, var4, var5, var6);
   }

   // Reconstructed directly from verified normal CFG; scratch variables preserve JVM slots.
   protected void appendInternal(long arg1, java.lang.StringBuffer arg3, java.lang.String arg4, java.lang.Object arg5, boolean arg6) {
      int __lI15 = 0;
      int __lI6 = 0;
      long __lJ1 = 0L;
      long __lJ11 = 0L;
      long __lJ17 = 0L;
      long __lJ19 = 0L;
      long __lJ21 = 0L;
      long __lJ23 = 0L;
      long __lJ25 = 0L;
      long __lJ27 = 0L;
      long __lJ29 = 0L;
      long __lJ31 = 0L;
      long __lJ33 = 0L;
      long __lJ35 = 0L;
      long __lJ37 = 0L;
      long __lJ39 = 0L;
      long __lJ41 = 0L;
      long __lJ43 = 0L;
      Object __lR0 = null;
      Object __lR13 = null;
      Object __lR14 = null;
      Object __lR16 = null;
      Object __lR3 = null;
      Object __lR4 = null;
      Object __lR45 = null;
      Object __lR46 = null;
      Object __lR47 = null;
      Object __lR48 = null;
      Object __lR49 = null;

      Object __lR50 = null;
      Object __lR51 = null;
      Object __lR52 = null;
      Object __lR53 = null;
      Object __lR54 = null;
      Object __lR55 = null;
      Object __lR56 = null;
      Object __lR57 = null;
      Object __lR58 = null;
      Object __lR59 = null;
      Object __lR60 = null;
      Object __lR61 = null;
      Object __lR62 = null;
      Object __lR63 = null;
      Object __lR64 = null;
      Object __lR65 = null;
      Object __lR66 = null;
      Object __lR67 = null;
      Object __lR68 = null;
      Object __lR69 = null;
      Object __lR70 = null;
      Object __lR71 = null;
      Object __lR72 = null;
      Object __lR73 = null;
      Object __lR74 = null;
      Object __lR75 = null;
      int __sI0 = 0;
      int __sI1 = 0;
      int __sI2 = 0;
      int __sI3 = 0;
      int __sI4 = 0;
      int __sI5 = 0;
      int __sI6 = 0;
      int __sI7 = 0;
      long __sJ0 = 0L;
      long __sJ1 = 0L;
      long __sJ2 = 0L;
      long __sJ3 = 0L;
      long __sJ4 = 0L;
      long __sJ5 = 0L;
      long __sJ6 = 0L;
      long __sJ7 = 0L;
      long __sJ8 = 0L;
      Object __sR0 = null;
      Object __sR1 = null;
      Object __sR2 = null;
      Object __sR3 = null;
      Object __sR4 = null;
      Object __sR5 = null;
      Object __sR6 = null;
      Object __sR7 = null;
      Object __sR8 = null;

      __lR0 = this;
      __lJ1 = arg1;
      __lR3 = arg3;
      __lR4 = arg4;

      __lI6 = (arg6 ? 1 : 0);
      int __block = 0;
      int __fault = -1;
      while (true) {
         try {
            switch (__block) {
               case 0: { // original instruction 0
                  __fault = 0;
                  __sJ0 = __lJ1;
                  __fault = 1;
                  __lJ11 = __sJ0;
                  __fault = 2;
                  __sR0 = __lR3;
                  __fault = 3;
                  __lR14 = __sR0;
                  __fault = 4;
                  __sR0 = __lR4;
                  __fault = 5;
                  __lR13 = __sR0;
                  __fault = 6;
                  __sR0 = arg5;
                  __fault = 7;
                  __lR16 = __sR0;
                  __fault = 8;
                  __sI0 = __lI6;
                  __fault = 9;
                  __lI15 = __sI0;
                  __fault = 10;
                  __sJ0 = org.apache.commons.lang.builder.ToStringStyle.a;
                  __fault = 11;
                  __sJ1 = __lJ11;
                  __fault = 12;
                  __sJ0 = __sJ0 ^ __sJ1;
                  __fault = 13;
                  __lJ11 = __sJ0;
                  __fault = 14;
                  __sJ0 = __lJ11;
                  __fault = 15;
                  long __shuffle15_0 = __sJ0;
                  __sJ1 = __shuffle15_0;

                  __fault = 16;
                  __sJ2 = 133600826819366L;
                  __fault = 17;
                  __sJ1 = __sJ1 ^ __sJ2;
                  __fault = 18;
                  __lJ17 = __sJ1;
                  __fault = 19;
                  long __shuffle19_0 = __sJ0;
                  __sJ1 = __shuffle19_0;

                  __fault = 20;
                  __sJ2 = 12869222722251L;
                  __fault = 21;
                  __sJ1 = __sJ1 ^ __sJ2;
                  __fault = 22;
                  __lJ19 = __sJ1;
                  __fault = 23;
                  long __shuffle23_0 = __sJ0;
                  __sJ1 = __shuffle23_0;

                  __fault = 24;
                  __sJ2 = 45718774979217L;
                  __fault = 25;
                  __sJ1 = __sJ1 ^ __sJ2;
                  __fault = 26;
                  __lJ21 = __sJ1;
                  __fault = 27;
                  long __shuffle27_0 = __sJ0;
                  __sJ1 = __shuffle27_0;

                  __fault = 28;
                  __sJ2 = 36950601960999L;
                  __fault = 29;
                  __sJ1 = __sJ1 ^ __sJ2;
                  __fault = 30;
                  __lJ23 = __sJ1;
                  __fault = 31;
                  long __shuffle31_0 = __sJ0;
                  __sJ1 = __shuffle31_0;

                  __fault = 32;
                  __sJ2 = 31473539310718L;
                  __fault = 33;
                  __sJ1 = __sJ1 ^ __sJ2;
                  __fault = 34;
                  __lJ25 = __sJ1;
                  __fault = 35;
                  long __shuffle35_0 = __sJ0;
                  __sJ1 = __shuffle35_0;

                  __fault = 36;
                  __sJ2 = 109343051550596L;
                  __fault = 37;
                  __sJ1 = __sJ1 ^ __sJ2;
                  __fault = 38;
                  __lJ27 = __sJ1;
                  __fault = 39;
                  long __shuffle39_0 = __sJ0;
                  __sJ1 = __shuffle39_0;

                  __fault = 40;
                  __sJ2 = 9264348286128L;
                  __fault = 41;
                  __sJ1 = __sJ1 ^ __sJ2;
                  __fault = 42;
                  __lJ29 = __sJ1;
                  __fault = 43;
                  long __shuffle43_0 = __sJ0;
                  __sJ1 = __shuffle43_0;

                  __fault = 44;
                  __sJ2 = 107932045405157L;
                  __fault = 45;
                  __sJ1 = __sJ1 ^ __sJ2;
                  __fault = 46;
                  __lJ31 = __sJ1;
                  __fault = 47;
                  long __shuffle47_0 = __sJ0;
                  __sJ1 = __shuffle47_0;

                  __fault = 48;
                  __sJ2 = 134435894311840L;
                  __fault = 49;
                  __sJ1 = __sJ1 ^ __sJ2;
                  __fault = 50;
                  __lJ33 = __sJ1;
                  __fault = 51;
                  long __shuffle51_0 = __sJ0;
                  __sJ1 = __shuffle51_0;

                  __fault = 52;
                  __sJ2 = 115933003729636L;
                  __fault = 53;
                  __sJ1 = __sJ1 ^ __sJ2;
                  __fault = 54;
                  __lJ35 = __sJ1;
                  __fault = 55;
                  long __shuffle55_0 = __sJ0;
                  __sJ1 = __shuffle55_0;

                  __fault = 56;
                  __sJ2 = 45383314232203L;
                  __fault = 57;
                  __sJ1 = __sJ1 ^ __sJ2;
                  __fault = 58;
                  __lJ37 = __sJ1;
                  __fault = 59;
                  long __shuffle59_0 = __sJ0;
                  __sJ1 = __shuffle59_0;

                  __fault = 60;
                  __sJ2 = 118068373656410L;
                  __fault = 61;
                  __sJ1 = __sJ1 ^ __sJ2;
                  __fault = 62;
                  __lJ39 = __sJ1;
                  __fault = 63;
                  long __shuffle63_0 = __sJ0;
                  __sJ1 = __shuffle63_0;

                  __fault = 64;
                  __sJ2 = 118255777313796L;
                  __fault = 65;
                  __sJ1 = __sJ1 ^ __sJ2;
                  __fault = 66;
                  __lJ41 = __sJ1;
                  __fault = 67;
                  long __shuffle67_0 = __sJ0;
                  __sJ1 = __shuffle67_0;

                  __fault = 68;
                  __sJ2 = 19942231075282L;
                  __fault = 69;
                  __sJ1 = __sJ1 ^ __sJ2;
                  __fault = 70;
                  __lJ43 = __sJ1;
                  __fault = 71;
                  __fault = 72;
                  __sR0 = null;
                  __fault = 73;
                  __lR45 = __sR0;
                  __fault = 74;
                  __sR0 = __lR16;
                  __fault = 75;
                  __sJ1 = __lJ41;
                  __fault = 76;
                  __sI2 = 2;
                  __fault = 77;
                  __sR2 = new java.lang.Object[__sI2];
                  __fault = 78;
                  long __shuffle78_1 = __sJ1;
                  Object __shuffle78_2 = __sR2;
                  __sR1 = __shuffle78_2;
                  __sJ2 = __shuffle78_1;
                  __sR3 = __shuffle78_2;

                  __fault = 79;
                  long __shuffle79_2 = __sJ2;
                  Object __shuffle79_3 = __sR3;
                  __sR2 = __shuffle79_3;
                  __sJ3 = __shuffle79_2;
                  __sR4 = __shuffle79_3;

                  __fault = 80;
                  __fault = 81;
                  __sR4 = null; // allocation is completed by its matching constructor below
                  __fault = 82;
                  long __shuffle82_3 = __sJ3;
                  Object __shuffle82_4 = __sR4;
                  __sR3 = __shuffle82_4;
                  __sJ4 = __shuffle82_3;
                  __sR5 = __shuffle82_4;

                  __fault = 83;
                  long __shuffle83_4 = __sJ4;
                  Object __shuffle83_5 = __sR5;
                  __sR4 = __shuffle83_5;
                  __sJ5 = __shuffle83_4;
                  __sR6 = __shuffle83_5;

                  __fault = 84;
                  __fault = 85;
                  Object __constructed85 = new java.lang.Long(__sJ5);
                  __sR3 = __constructed85;
                  __fault = 86;
                  __sI4 = 1;
                  __fault = 87;
                  Object __shuffle87_3 = __sR3;
                  int __shuffle87_4 = __sI4;
                  __sI3 = __shuffle87_4;
                  __sR4 = __shuffle87_3;

                  __fault = 88;
                  ((Object[])__sR2)[__sI3] = __sR4;
                  __fault = 89;
                  Object __shuffle89_0 = __sR0;
                  Object __shuffle89_1 = __sR1;
                  __sR0 = __shuffle89_1;
                  __sR1 = __shuffle89_0;
                  __sR2 = __shuffle89_1;

                  __fault = 90;
                  Object __shuffle90_1 = __sR1;

                  __sR1 = __sR2;
                  __sR2 = __shuffle90_1;

                  __fault = 91;
                  __sI3 = 0;
                  __fault = 92;
                  Object __shuffle92_2 = __sR2;
                  int __shuffle92_3 = __sI3;
                  __sI2 = __shuffle92_3;
                  __sR3 = __shuffle92_2;

                  __fault = 93;
                  ((Object[])__sR1)[__sI2] = __sR3;
                  __fault = 94;
                  __lR47 = __sR0;
                  __fault = 95;
                  __sR0 = __lR47;
                  __fault = 96;
                  __sI1 = 0;
                  __fault = 97;
                  __sR0 = ((Object[])__sR0)[__sI1];
                  __fault = 98;
                  __sR0 = __sR0;
                  __fault = 99;
                  __sR1 = __lR47;
                  __fault = 100;
                  __sI2 = 1;
                  __fault = 101;
                  __sR1 = ((Object[])__sR1)[__sI2];
                  __fault = 102;
                  __sR1 = ((java.lang.Long)__sR1);
                  __fault = 103;
                  __sJ1 = ((java.lang.Long)__sR1).longValue();
                  __fault = 104;
                  __sI0 = (org.apache.commons.lang.builder.ToStringStyle.isRegistered(__sR0, __sJ1) ? 1 : 0);
                  __fault = 105;
                  __block = (__sI0 == 0) ? 175 : 106; continue;
               }
               case 106: { // original instruction 106
                  __fault = 106;
                  __sR0 = __lR16;
                  __fault = 107;
                  __sI0 = (__sR0 instanceof java.lang.Number ? 1 : 0);
                  __fault = 108;
                  __block = (__sI0 != 0) ? 175 : 109; continue;
               }
               case 109: { // original instruction 109
                  __fault = 109;
                  __sR0 = __lR16;
                  __fault = 110;
                  __sI0 = (__sR0 instanceof java.lang.Boolean ? 1 : 0);
                  __fault = 111;
                  __block = (__sI0 != 0) ? 175 : 112; continue;
               }
               case 112: { // original instruction 112
                  __fault = 112;
                  __sR0 = __lR16;
                  __fault = 113;
                  __sI0 = (__sR0 instanceof java.lang.Character ? 1 : 0);
                  __fault = 114;
                  __sR1 = __lR45;
                  __fault = 115;
                  __sJ2 = __lJ11;
                  __fault = 116;
                  __sJ3 = 0L;
                  __fault = 117;
                  __sI2 = Long.compare(__sJ2, __sJ3);
                  __fault = 118;
                  __block = (__sI2 <= 0) ? 211 : 119; continue;
               }
               case 119: { // original instruction 119
                  __fault = 119;
                  __fault = 120;
                  __block = (__sI0 != 0) ? 175 : 121; continue;
               }
               case 121: { // original instruction 121
                  __fault = 121;
                  __sR0 = __lR0;
                  __fault = 122;
                  __sR1 = __lR14;
                  __fault = 123;
                  __sJ2 = __lJ27;
                  __fault = 124;
                  __sR3 = __lR13;
                  __fault = 125;
                  __sR4 = __lR16;
                  __fault = 126;
                  __sI5 = 4;
                  __fault = 127;
                  __sR5 = new java.lang.Object[__sI5];
                  __fault = 128;
                  Object __shuffle128_4 = __sR4;
                  Object __shuffle128_5 = __sR5;
                  __sR4 = __shuffle128_5;
                  __sR5 = __shuffle128_4;
                  __sR6 = __shuffle128_5;

                  __fault = 129;
                  Object __shuffle129_5 = __sR5;

                  __sR5 = __sR6;
                  __sR6 = __shuffle129_5;

                  __fault = 130;
                  __sI7 = 3;
                  __fault = 131;
                  Object __shuffle131_6 = __sR6;
                  int __shuffle131_7 = __sI7;
                  __sI6 = __shuffle131_7;
                  __sR7 = __shuffle131_6;

                  __fault = 132;
                  ((Object[])__sR5)[__sI6] = __sR7;
                  __fault = 133;
                  Object __shuffle133_3 = __sR3;
                  Object __shuffle133_4 = __sR4;
                  __sR3 = __shuffle133_4;
                  __sR4 = __shuffle133_3;
                  __sR5 = __shuffle133_4;

                  __fault = 134;
                  Object __shuffle134_4 = __sR4;

                  __sR4 = __sR5;
                  __sR5 = __shuffle134_4;

                  __fault = 135;
                  __sI6 = 2;
                  __fault = 136;
                  Object __shuffle136_5 = __sR5;
                  int __shuffle136_6 = __sI6;
                  __sI5 = __shuffle136_6;
                  __sR6 = __shuffle136_5;

                  __fault = 137;
                  ((Object[])__sR4)[__sI5] = __sR6;
                  __fault = 138;
                  long __shuffle138_2 = __sJ2;
                  Object __shuffle138_3 = __sR3;
                  __sR2 = __shuffle138_3;
                  __sJ3 = __shuffle138_2;
                  __sR4 = __shuffle138_3;

                  __fault = 139;
                  long __shuffle139_3 = __sJ3;
                  Object __shuffle139_4 = __sR4;
                  __sR3 = __shuffle139_4;
                  __sJ4 = __shuffle139_3;
                  __sR5 = __shuffle139_4;

                  __fault = 140;
                  __fault = 141;
                  __sR5 = null; // allocation is completed by its matching constructor below
                  __fault = 142;
                  long __shuffle142_4 = __sJ4;
                  Object __shuffle142_5 = __sR5;
                  __sR4 = __shuffle142_5;
                  __sJ5 = __shuffle142_4;
                  __sR6 = __shuffle142_5;

                  __fault = 143;
                  long __shuffle143_5 = __sJ5;
                  Object __shuffle143_6 = __sR6;
                  __sR5 = __shuffle143_6;
                  __sJ6 = __shuffle143_5;
                  __sR7 = __shuffle143_6;

                  __fault = 144;
                  __fault = 145;
                  Object __constructed145 = new java.lang.Long(__sJ6);
                  __sR4 = __constructed145;
                  __fault = 146;
                  __sI5 = 1;
                  __fault = 147;
                  Object __shuffle147_4 = __sR4;
                  int __shuffle147_5 = __sI5;
                  __sI4 = __shuffle147_5;
                  __sR5 = __shuffle147_4;

                  __fault = 148;
                  ((Object[])__sR3)[__sI4] = __sR5;
                  __fault = 149;
                  Object __shuffle149_1 = __sR1;
                  Object __shuffle149_2 = __sR2;
                  __sR1 = __shuffle149_2;
                  __sR2 = __shuffle149_1;
                  __sR3 = __shuffle149_2;

                  __fault = 150;
                  Object __shuffle150_2 = __sR2;

                  __sR2 = __sR3;
                  __sR3 = __shuffle150_2;

                  __fault = 151;
                  __sI4 = 0;
                  __fault = 152;
                  Object __shuffle152_3 = __sR3;
                  int __shuffle152_4 = __sI4;
                  __sI3 = __shuffle152_4;
                  __sR4 = __shuffle152_3;

                  __fault = 153;
                  ((Object[])__sR2)[__sI3] = __sR4;
                  __fault = 154;
                  __lR48 = __sR1;
                  __fault = 155;
                  __sR1 = __lR48;
                  __fault = 156;
                  __sI2 = 0;
                  __fault = 157;
                  __sR1 = ((Object[])__sR1)[__sI2];
                  __fault = 158;
                  __sR1 = ((java.lang.StringBuffer)__sR1);
                  __fault = 159;
                  __sR2 = __lR48;
                  __fault = 160;
                  __sI3 = 1;
                  __fault = 161;
                  __sR2 = ((Object[])__sR2)[__sI3];
                  __fault = 162;
                  __sR2 = ((java.lang.Long)__sR2);
                  __fault = 163;
                  __sJ2 = ((java.lang.Long)__sR2).longValue();
                  __fault = 164;
                  __sR3 = __lR48;
                  __fault = 165;
                  __sI4 = 2;
                  __fault = 166;
                  __sR3 = ((Object[])__sR3)[__sI4];
                  __fault = 167;
                  __sR3 = ((java.lang.String)__sR3);
                  __fault = 168;
                  __sR4 = __lR48;
                  __fault = 169;
                  __sI5 = 3;
                  __fault = 170;
                  __sR4 = ((Object[])__sR4)[__sI5];
                  __fault = 171;
                  __sR4 = __sR4;
                  __fault = 172;
                  ((org.apache.commons.lang.builder.ToStringStyle)__sR0).appendCyclicObject(((java.lang.StringBuffer)__sR1), __sJ2, ((java.lang.String)__sR3), __sR4);
                  __fault = 173;
                  return;
               }
               case 175: { // original instruction 175
                  __fault = 175;
                  __sJ0 = __lJ35;
                  __fault = 176;
                  __sR1 = __lR16;
                  __fault = 177;
                  __sI2 = 2;
                  __fault = 178;
                  __sR2 = new java.lang.Object[__sI2];
                  __fault = 179;
                  Object __shuffle179_1 = __sR1;
                  Object __shuffle179_2 = __sR2;
                  __sR1 = __shuffle179_2;
                  __sR2 = __shuffle179_1;
                  __sR3 = __shuffle179_2;

                  __fault = 180;
                  Object __shuffle180_2 = __sR2;

                  __sR2 = __sR3;
                  __sR3 = __shuffle180_2;

                  __fault = 181;
                  __sI4 = 1;
                  __fault = 182;
                  Object __shuffle182_3 = __sR3;
                  int __shuffle182_4 = __sI4;
                  __sI3 = __shuffle182_4;
                  __sR4 = __shuffle182_3;

                  __fault = 183;
                  ((Object[])__sR2)[__sI3] = __sR4;
                  __fault = 184;
                  long __shuffle184_0 = __sJ0;
                  Object __shuffle184_1 = __sR1;
                  __sR0 = __shuffle184_1;
                  __sJ1 = __shuffle184_0;
                  __sR2 = __shuffle184_1;

                  __fault = 185;
                  long __shuffle185_1 = __sJ1;
                  Object __shuffle185_2 = __sR2;
                  __sR1 = __shuffle185_2;
                  __sJ2 = __shuffle185_1;
                  __sR3 = __shuffle185_2;

                  __fault = 186;
                  __fault = 187;
                  __sR3 = null; // allocation is completed by its matching constructor below
                  __fault = 188;
                  long __shuffle188_2 = __sJ2;
                  Object __shuffle188_3 = __sR3;
                  __sR2 = __shuffle188_3;
                  __sJ3 = __shuffle188_2;
                  __sR4 = __shuffle188_3;

                  __fault = 189;
                  long __shuffle189_3 = __sJ3;
                  Object __shuffle189_4 = __sR4;
                  __sR3 = __shuffle189_4;
                  __sJ4 = __shuffle189_3;
                  __sR5 = __shuffle189_4;

                  __fault = 190;
                  __fault = 191;
                  Object __constructed191 = new java.lang.Long(__sJ4);
                  __sR2 = __constructed191;
                  __fault = 192;
                  __sI3 = 0;
                  __fault = 193;
                  Object __shuffle193_2 = __sR2;
                  int __shuffle193_3 = __sI3;
                  __sI2 = __shuffle193_3;
                  __sR3 = __shuffle193_2;

                  __fault = 194;
                  ((Object[])__sR1)[__sI2] = __sR3;
                  __fault = 195;
                  __lR49 = __sR0;
                  __fault = 196;
                  __sR0 = __lR49;
                  __fault = 197;
                  __sI1 = 0;
                  __fault = 198;
                  __sR0 = ((Object[])__sR0)[__sI1];
                  __fault = 199;
                  __sR0 = ((java.lang.Long)__sR0);
                  __fault = 200;
                  __sJ0 = ((java.lang.Long)__sR0).longValue();
                  __fault = 201;
                  __sR1 = __lR49;
                  __fault = 202;
                  __sI2 = 1;
                  __fault = 203;
                  __sR1 = ((Object[])__sR1)[__sI2];
                  __fault = 204;
                  __sR1 = __sR1;
                  __fault = 205;
                  org.apache.commons.lang.builder.ToStringStyle.register(__sJ0, __sR1);
                  __fault = 207;
                  __sR0 = __lR16;
                  __fault = 208;
                  __sI0 = (__sR0 instanceof java.util.Collection ? 1 : 0);
                  __fault = 209;
                  __sR1 = __lR45;
                  __block = 211; continue;
               }
               case 211: { // original instruction 211
                  __fault = 211;
                  __sJ2 = __lJ11;
                  __fault = 212;
                  __sJ3 = 0L;
                  __fault = 213;
                  __sI2 = Long.compare(__sJ2, __sJ3);
                  __fault = 214;
                  __block = (__sI2 < 0) ? 322 : 215; continue;
               }
               case 215: { // original instruction 215
                  __fault = 215;
                  __fault = 216;
                  __block = (__sI0 == 0) ? 318 : 217; continue;
               }
               case 217: { // original instruction 217
                  __fault = 217;
                  __sJ0 = __lJ11;
                  __fault = 218;
                  __sJ1 = 0L;
                  __fault = 219;
                  __sI0 = Long.compare(__sJ0, __sJ1);
                  __fault = 220;
                  __block = (__sI0 < 0) ? 310 : 221; continue;
               }
               case 221: { // original instruction 221
                  __fault = 221;
                  __sI0 = __lI15;
                  __fault = 222;
                  __block = (__sI0 == 0) ? 267 : 223; continue;
               }
               case 223: { // original instruction 223
                  __fault = 223;
                  __sR0 = __lR0;
                  __fault = 224;
                  __sR1 = __lR14;
                  __fault = 225;
                  __sR2 = __lR13;
                  __fault = 226;
                  __sR3 = __lR16;
                  __fault = 227;
                  __sR3 = ((java.util.Collection)__sR3);
                  __fault = 228;
                  __sI4 = 3;
                  __fault = 229;
                  __sR4 = new java.lang.Object[__sI4];
                  __fault = 230;
                  Object __shuffle230_3 = __sR3;
                  Object __shuffle230_4 = __sR4;
                  __sR3 = __shuffle230_4;
                  __sR4 = __shuffle230_3;
                  __sR5 = __shuffle230_4;

                  __fault = 231;
                  Object __shuffle231_4 = __sR4;

                  __sR4 = __sR5;
                  __sR5 = __shuffle231_4;

                  __fault = 232;
                  __sI6 = 2;
                  __fault = 233;
                  Object __shuffle233_5 = __sR5;
                  int __shuffle233_6 = __sI6;
                  __sI5 = __shuffle233_6;
                  __sR6 = __shuffle233_5;

                  __fault = 234;
                  ((Object[])__sR4)[__sI5] = __sR6;
                  __fault = 235;
                  Object __shuffle235_2 = __sR2;
                  Object __shuffle235_3 = __sR3;
                  __sR2 = __shuffle235_3;
                  __sR3 = __shuffle235_2;
                  __sR4 = __shuffle235_3;

                  __fault = 236;
                  Object __shuffle236_3 = __sR3;

                  __sR3 = __sR4;
                  __sR4 = __shuffle236_3;

                  __fault = 237;
                  __sI5 = 1;
                  __fault = 238;
                  Object __shuffle238_4 = __sR4;
                  int __shuffle238_5 = __sI5;
                  __sI4 = __shuffle238_5;
                  __sR5 = __shuffle238_4;

                  __fault = 239;
                  ((Object[])__sR3)[__sI4] = __sR5;
                  __fault = 240;
                  Object __shuffle240_1 = __sR1;
                  Object __shuffle240_2 = __sR2;
                  __sR1 = __shuffle240_2;
                  __sR2 = __shuffle240_1;
                  __sR3 = __shuffle240_2;

                  __fault = 241;
                  Object __shuffle241_2 = __sR2;

                  __sR2 = __sR3;
                  __sR3 = __shuffle241_2;

                  __fault = 242;
                  __sI4 = 0;
                  __fault = 243;
                  Object __shuffle243_3 = __sR3;
                  int __shuffle243_4 = __sI4;
                  __sI3 = __shuffle243_4;
                  __sR4 = __shuffle243_3;

                  __fault = 244;
                  ((Object[])__sR2)[__sI3] = __sR4;
                  __fault = 245;
                  __lR50 = __sR1;
                  __fault = 246;
                  __sR1 = __lR50;
                  __fault = 247;
                  __sI2 = 0;
                  __fault = 248;
                  __sR1 = ((Object[])__sR1)[__sI2];
                  __fault = 249;
                  __sR1 = ((java.lang.StringBuffer)__sR1);
                  __fault = 250;
                  __sR2 = __lR50;
                  __fault = 251;
                  __sI3 = 1;
                  __fault = 252;
                  __sR2 = ((Object[])__sR2)[__sI3];
                  __fault = 253;
                  __sR2 = ((java.lang.String)__sR2);
                  __fault = 254;
                  __sR3 = __lR50;
                  __fault = 255;
                  __sI4 = 2;
                  __fault = 256;
                  __sR3 = ((Object[])__sR3)[__sI4];
                  __fault = 257;
                  __sR3 = ((java.util.Collection)__sR3);
                  __fault = 258;
                  ((org.apache.commons.lang.builder.ToStringStyle)__sR0).appendDetail(((java.lang.StringBuffer)__sR1), ((java.lang.String)__sR2), ((java.util.Collection)__sR3));
                  __fault = 259;
                  __sR0 = __lR45;
                  __fault = 260;
                  __sJ1 = __lJ11;
                  __fault = 261;
                  __sJ2 = 0L;
                  __fault = 262;
                  __sI1 = Long.compare(__sJ1, __sJ2);
                  __fault = 263;
                  __block = (__sI1 <= 0) ? 1666 : 264; continue;
               }
               case 264: { // original instruction 264
                  __fault = 264;
                  __fault = 265;
                  __block = 1645; continue;
               }
               case 267: { // original instruction 267
                  __fault = 267;
                  __sR0 = __lR0;
                  __fault = 268;
                  __sR1 = __lR14;
                  __fault = 269;
                  __sR2 = __lR13;
                  __fault = 270;
                  __sR3 = __lR16;
                  __fault = 271;
                  __sR3 = ((java.util.Collection)__sR3);
                  __fault = 272;
                  __sI3 = ((java.util.Collection)__sR3).size();
                  __fault = 273;
                  __sI4 = 3;
                  __fault = 274;
                  __sR4 = new java.lang.Object[__sI4];
                  __fault = 275;
                  int __shuffle275_3 = __sI3;
                  Object __shuffle275_4 = __sR4;
                  __sR3 = __shuffle275_4;
                  __sI4 = __shuffle275_3;
                  __sR5 = __shuffle275_4;

                  __fault = 276;
                  int __shuffle276_4 = __sI4;

                  __sR4 = __sR5;
                  __sI5 = __shuffle276_4;

                  __fault = 277;
                  __sR6 = null; // allocation is completed by its matching constructor below
                  __fault = 278;
                  int __shuffle278_5 = __sI5;
                  Object __shuffle278_6 = __sR6;
                  __sR5 = __shuffle278_6;
                  __sI6 = __shuffle278_5;
                  __sR7 = __shuffle278_6;

                  __fault = 279;
                  int __shuffle279_6 = __sI6;

                  __sR6 = __sR7;
                  __sI7 = __shuffle279_6;

                  __fault = 280;
                  Object __constructed280 = new java.lang.Integer(__sI7);
                  __sR5 = __constructed280;
                  __fault = 281;
                  __sI6 = 2;
                  __fault = 282;
                  Object __shuffle282_5 = __sR5;
                  int __shuffle282_6 = __sI6;
                  __sI5 = __shuffle282_6;
                  __sR6 = __shuffle282_5;

                  __fault = 283;
                  ((Object[])__sR4)[__sI5] = __sR6;
                  __fault = 284;
                  Object __shuffle284_2 = __sR2;
                  Object __shuffle284_3 = __sR3;
                  __sR2 = __shuffle284_3;
                  __sR3 = __shuffle284_2;
                  __sR4 = __shuffle284_3;

                  __fault = 285;
                  Object __shuffle285_3 = __sR3;

                  __sR3 = __sR4;
                  __sR4 = __shuffle285_3;

                  __fault = 286;
                  __sI5 = 1;
                  __fault = 287;
                  Object __shuffle287_4 = __sR4;
                  int __shuffle287_5 = __sI5;
                  __sI4 = __shuffle287_5;
                  __sR5 = __shuffle287_4;

                  __fault = 288;
                  ((Object[])__sR3)[__sI4] = __sR5;
                  __fault = 289;
                  Object __shuffle289_1 = __sR1;
                  Object __shuffle289_2 = __sR2;
                  __sR1 = __shuffle289_2;
                  __sR2 = __shuffle289_1;
                  __sR3 = __shuffle289_2;

                  __fault = 290;
                  Object __shuffle290_2 = __sR2;

                  __sR2 = __sR3;
                  __sR3 = __shuffle290_2;

                  __fault = 291;
                  __sI4 = 0;
                  __fault = 292;
                  Object __shuffle292_3 = __sR3;
                  int __shuffle292_4 = __sI4;
                  __sI3 = __shuffle292_4;
                  __sR4 = __shuffle292_3;

                  __fault = 293;
                  ((Object[])__sR2)[__sI3] = __sR4;
                  __fault = 294;
                  __lR51 = __sR1;
                  __fault = 295;
                  __sR1 = __lR51;
                  __fault = 296;
                  __sI2 = 0;
                  __fault = 297;
                  __sR1 = ((Object[])__sR1)[__sI2];
                  __fault = 298;
                  __sR1 = ((java.lang.StringBuffer)__sR1);
                  __fault = 299;
                  __sR2 = __lR51;
                  __fault = 300;
                  __sI3 = 1;
                  __fault = 301;
                  __sR2 = ((Object[])__sR2)[__sI3];
                  __fault = 302;
                  __sR2 = ((java.lang.String)__sR2);
                  __fault = 303;
                  __sR3 = __lR51;
                  __fault = 304;
                  __sI4 = 2;
                  __fault = 305;
                  __sR3 = ((Object[])__sR3)[__sI4];
                  __fault = 306;
                  __sR3 = ((java.lang.Integer)__sR3);
                  __fault = 307;
                  __sI3 = ((java.lang.Integer)__sR3).intValue();
                  __fault = 308;
                  ((org.apache.commons.lang.builder.ToStringStyle)__sR0).appendSummarySize(((java.lang.StringBuffer)__sR1), ((java.lang.String)__sR2), __sI3);
                  __block = 310; continue;
               }
               case 310: { // original instruction 310
                  __fault = 310;
                  __sR0 = __lR45;
                  __fault = 311;
                  __sJ1 = __lJ11;
                  __fault = 312;
                  __sJ2 = 0L;
                  __fault = 313;
                  __sI1 = Long.compare(__sJ1, __sJ2);
                  __fault = 314;
                  __block = (__sI1 < 0) ? 1666 : 315; continue;
               }
               case 315: { // original instruction 315
                  __fault = 315;
                  __fault = 316;
                  __block = 1645; continue;
               }
               case 318: { // original instruction 318
                  __fault = 318;
                  __sR0 = __lR16;
                  __fault = 319;
                  __sI0 = (__sR0 instanceof java.util.Map ? 1 : 0);
                  __fault = 320;
                  __sR1 = __lR45;
                  __block = 322; continue;
               }
               case 322: { // original instruction 322
                  __fault = 322;
                  __sJ2 = __lJ11;
                  __fault = 323;
                  __sJ3 = 0L;
                  __fault = 324;
                  __sI2 = Long.compare(__sJ2, __sJ3);
                  __fault = 325;
                  __block = (__sI2 < 0) ? 433 : 326; continue;
               }
               case 326: { // original instruction 326
                  __fault = 326;
                  __fault = 327;
                  __block = (__sI0 == 0) ? 429 : 328; continue;
               }
               case 328: { // original instruction 328
                  __fault = 328;
                  __sJ0 = __lJ11;
                  __fault = 329;
                  __sJ1 = 0L;
                  __fault = 330;
                  __sI0 = Long.compare(__sJ0, __sJ1);
                  __fault = 331;
                  __block = (__sI0 < 0) ? 421 : 332; continue;
               }
               case 332: { // original instruction 332
                  __fault = 332;
                  __sI0 = __lI15;
                  __fault = 333;
                  __block = (__sI0 == 0) ? 378 : 334; continue;
               }
               case 334: { // original instruction 334
                  __fault = 334;
                  __sR0 = __lR0;
                  __fault = 335;
                  __sR1 = __lR14;
                  __fault = 336;
                  __sR2 = __lR13;
                  __fault = 337;
                  __sR3 = __lR16;
                  __fault = 338;
                  __sR3 = ((java.util.Map)__sR3);
                  __fault = 339;
                  __sI4 = 3;
                  __fault = 340;
                  __sR4 = new java.lang.Object[__sI4];
                  __fault = 341;
                  Object __shuffle341_3 = __sR3;
                  Object __shuffle341_4 = __sR4;
                  __sR3 = __shuffle341_4;
                  __sR4 = __shuffle341_3;
                  __sR5 = __shuffle341_4;

                  __fault = 342;
                  Object __shuffle342_4 = __sR4;

                  __sR4 = __sR5;
                  __sR5 = __shuffle342_4;

                  __fault = 343;
                  __sI6 = 2;
                  __fault = 344;
                  Object __shuffle344_5 = __sR5;
                  int __shuffle344_6 = __sI6;
                  __sI5 = __shuffle344_6;
                  __sR6 = __shuffle344_5;

                  __fault = 345;
                  ((Object[])__sR4)[__sI5] = __sR6;
                  __fault = 346;
                  Object __shuffle346_2 = __sR2;
                  Object __shuffle346_3 = __sR3;
                  __sR2 = __shuffle346_3;
                  __sR3 = __shuffle346_2;
                  __sR4 = __shuffle346_3;

                  __fault = 347;
                  Object __shuffle347_3 = __sR3;

                  __sR3 = __sR4;
                  __sR4 = __shuffle347_3;

                  __fault = 348;
                  __sI5 = 1;
                  __fault = 349;
                  Object __shuffle349_4 = __sR4;
                  int __shuffle349_5 = __sI5;
                  __sI4 = __shuffle349_5;
                  __sR5 = __shuffle349_4;

                  __fault = 350;
                  ((Object[])__sR3)[__sI4] = __sR5;
                  __fault = 351;
                  Object __shuffle351_1 = __sR1;
                  Object __shuffle351_2 = __sR2;
                  __sR1 = __shuffle351_2;
                  __sR2 = __shuffle351_1;
                  __sR3 = __shuffle351_2;

                  __fault = 352;
                  Object __shuffle352_2 = __sR2;

                  __sR2 = __sR3;
                  __sR3 = __shuffle352_2;

                  __fault = 353;
                  __sI4 = 0;
                  __fault = 354;
                  Object __shuffle354_3 = __sR3;
                  int __shuffle354_4 = __sI4;
                  __sI3 = __shuffle354_4;
                  __sR4 = __shuffle354_3;

                  __fault = 355;
                  ((Object[])__sR2)[__sI3] = __sR4;
                  __fault = 356;
                  __lR52 = __sR1;
                  __fault = 357;
                  __sR1 = __lR52;
                  __fault = 358;
                  __sI2 = 0;
                  __fault = 359;
                  __sR1 = ((Object[])__sR1)[__sI2];
                  __fault = 360;
                  __sR1 = ((java.lang.StringBuffer)__sR1);
                  __fault = 361;
                  __sR2 = __lR52;
                  __fault = 362;
                  __sI3 = 1;
                  __fault = 363;
                  __sR2 = ((Object[])__sR2)[__sI3];
                  __fault = 364;
                  __sR2 = ((java.lang.String)__sR2);
                  __fault = 365;
                  __sR3 = __lR52;
                  __fault = 366;
                  __sI4 = 2;
                  __fault = 367;
                  __sR3 = ((Object[])__sR3)[__sI4];
                  __fault = 368;
                  __sR3 = ((java.util.Map)__sR3);
                  __fault = 369;
                  ((org.apache.commons.lang.builder.ToStringStyle)__sR0).method_8a7243aa1bdb(((java.lang.StringBuffer)__sR1), ((java.lang.String)__sR2), ((java.util.Map)__sR3));
                  __fault = 370;
                  __sR0 = __lR45;
                  __fault = 371;
                  __sJ1 = __lJ11;
                  __fault = 372;
                  __sJ2 = 0L;
                  __fault = 373;
                  __sI1 = Long.compare(__sJ1, __sJ2);
                  __fault = 374;
                  __block = (__sI1 < 0) ? 1666 : 375; continue;
               }
               case 375: { // original instruction 375
                  __fault = 375;
                  __fault = 376;
                  __block = 1645; continue;
               }
               case 378: { // original instruction 378
                  __fault = 378;
                  __sR0 = __lR0;
                  __fault = 379;
                  __sR1 = __lR14;
                  __fault = 380;
                  __sR2 = __lR13;
                  __fault = 381;
                  __sR3 = __lR16;
                  __fault = 382;
                  __sR3 = ((java.util.Map)__sR3);
                  __fault = 383;
                  __sI3 = ((java.util.Map)__sR3).size();
                  __fault = 384;
                  __sI4 = 3;
                  __fault = 385;
                  __sR4 = new java.lang.Object[__sI4];
                  __fault = 386;
                  int __shuffle386_3 = __sI3;
                  Object __shuffle386_4 = __sR4;
                  __sR3 = __shuffle386_4;
                  __sI4 = __shuffle386_3;
                  __sR5 = __shuffle386_4;

                  __fault = 387;
                  int __shuffle387_4 = __sI4;

                  __sR4 = __sR5;
                  __sI5 = __shuffle387_4;

                  __fault = 388;
                  __sR6 = null; // allocation is completed by its matching constructor below
                  __fault = 389;
                  int __shuffle389_5 = __sI5;
                  Object __shuffle389_6 = __sR6;
                  __sR5 = __shuffle389_6;
                  __sI6 = __shuffle389_5;
                  __sR7 = __shuffle389_6;

                  __fault = 390;
                  int __shuffle390_6 = __sI6;

                  __sR6 = __sR7;
                  __sI7 = __shuffle390_6;

                  __fault = 391;
                  Object __constructed391 = new java.lang.Integer(__sI7);
                  __sR5 = __constructed391;
                  __fault = 392;
                  __sI6 = 2;
                  __fault = 393;
                  Object __shuffle393_5 = __sR5;
                  int __shuffle393_6 = __sI6;
                  __sI5 = __shuffle393_6;
                  __sR6 = __shuffle393_5;

                  __fault = 394;
                  ((Object[])__sR4)[__sI5] = __sR6;
                  __fault = 395;
                  Object __shuffle395_2 = __sR2;
                  Object __shuffle395_3 = __sR3;
                  __sR2 = __shuffle395_3;
                  __sR3 = __shuffle395_2;
                  __sR4 = __shuffle395_3;

                  __fault = 396;
                  Object __shuffle396_3 = __sR3;

                  __sR3 = __sR4;
                  __sR4 = __shuffle396_3;

                  __fault = 397;
                  __sI5 = 1;
                  __fault = 398;
                  Object __shuffle398_4 = __sR4;
                  int __shuffle398_5 = __sI5;
                  __sI4 = __shuffle398_5;
                  __sR5 = __shuffle398_4;

                  __fault = 399;
                  ((Object[])__sR3)[__sI4] = __sR5;
                  __fault = 400;
                  Object __shuffle400_1 = __sR1;
                  Object __shuffle400_2 = __sR2;
                  __sR1 = __shuffle400_2;
                  __sR2 = __shuffle400_1;
                  __sR3 = __shuffle400_2;

                  __fault = 401;
                  Object __shuffle401_2 = __sR2;

                  __sR2 = __sR3;
                  __sR3 = __shuffle401_2;

                  __fault = 402;
                  __sI4 = 0;
                  __fault = 403;
                  Object __shuffle403_3 = __sR3;
                  int __shuffle403_4 = __sI4;
                  __sI3 = __shuffle403_4;
                  __sR4 = __shuffle403_3;

                  __fault = 404;
                  ((Object[])__sR2)[__sI3] = __sR4;
                  __fault = 405;
                  __lR53 = __sR1;
                  __fault = 406;
                  __sR1 = __lR53;
                  __fault = 407;
                  __sI2 = 0;
                  __fault = 408;
                  __sR1 = ((Object[])__sR1)[__sI2];
                  __fault = 409;
                  __sR1 = ((java.lang.StringBuffer)__sR1);
                  __fault = 410;
                  __sR2 = __lR53;
                  __fault = 411;
                  __sI3 = 1;
                  __fault = 412;
                  __sR2 = ((Object[])__sR2)[__sI3];
                  __fault = 413;
                  __sR2 = ((java.lang.String)__sR2);
                  __fault = 414;
                  __sR3 = __lR53;
                  __fault = 415;
                  __sI4 = 2;
                  __fault = 416;
                  __sR3 = ((Object[])__sR3)[__sI4];
                  __fault = 417;
                  __sR3 = ((java.lang.Integer)__sR3);
                  __fault = 418;
                  __sI3 = ((java.lang.Integer)__sR3).intValue();
                  __fault = 419;
                  ((org.apache.commons.lang.builder.ToStringStyle)__sR0).appendSummarySize(((java.lang.StringBuffer)__sR1), ((java.lang.String)__sR2), __sI3);
                  __block = 421; continue;
               }
               case 421: { // original instruction 421
                  __fault = 421;
                  __sR0 = __lR45;
                  __fault = 422;
                  __sJ1 = __lJ11;
                  __fault = 423;
                  __sJ2 = 0L;
                  __fault = 424;
                  __sI1 = Long.compare(__sJ1, __sJ2);
                  __fault = 425;
                  __block = (__sI1 < 0) ? 1666 : 426; continue;
               }
               case 426: { // original instruction 426
                  __fault = 426;
                  __fault = 427;
                  __block = 1645; continue;
               }
               case 429: { // original instruction 429
                  __fault = 429;
                  __sR0 = __lR16;
                  __fault = 430;
                  __sI0 = (__sR0 instanceof long[] ? 1 : 0);
                  __fault = 431;
                  __sR1 = __lR45;
                  __block = 433; continue;
               }
               case 433: { // original instruction 433
                  __fault = 433;
                  __sJ2 = __lJ11;
                  __fault = 434;
                  __sJ3 = 0L;
                  __fault = 435;
                  __sI2 = Long.compare(__sJ2, __sJ3);
                  __fault = 436;
                  __block = (__sI2 <= 0) ? 557 : 437; continue;
               }
               case 437: { // original instruction 437
                  __fault = 437;
                  __fault = 438;
                  __block = (__sI0 == 0) ? 553 : 439; continue;
               }
               case 439: { // original instruction 439
                  __fault = 439;
                  __sJ0 = __lJ11;
                  __fault = 440;
                  __sJ1 = 0L;
                  __fault = 441;
                  __sI0 = Long.compare(__sJ0, __sJ1);
                  __fault = 442;
                  __block = (__sI0 <= 0) ? 545 : 443; continue;
               }
               case 443: { // original instruction 443
                  __fault = 443;
                  __sI0 = __lI15;
                  __fault = 444;
                  __block = (__sI0 == 0) ? 507 : 445; continue;
               }
               case 445: { // original instruction 445
                  __fault = 445;
                  __sR0 = __lR0;
                  __fault = 446;
                  __sR1 = __lR14;
                  __fault = 447;
                  __sJ2 = __lJ39;
                  __fault = 448;
                  __sR3 = __lR13;
                  __fault = 449;
                  __sR4 = __lR16;
                  __fault = 450;
                  __sR4 = ((long[])__sR4);
                  __fault = 451;
                  __sR4 = ((long[])__sR4);
                  __fault = 452;
                  __sI5 = 4;
                  __fault = 453;
                  __sR5 = new java.lang.Object[__sI5];
                  __fault = 454;
                  Object __shuffle454_4 = __sR4;
                  Object __shuffle454_5 = __sR5;
                  __sR4 = __shuffle454_5;
                  __sR5 = __shuffle454_4;
                  __sR6 = __shuffle454_5;

                  __fault = 455;
                  Object __shuffle455_5 = __sR5;

                  __sR5 = __sR6;
                  __sR6 = __shuffle455_5;

                  __fault = 456;
                  __sI7 = 3;
                  __fault = 457;
                  Object __shuffle457_6 = __sR6;
                  int __shuffle457_7 = __sI7;
                  __sI6 = __shuffle457_7;
                  __sR7 = __shuffle457_6;

                  __fault = 458;
                  ((Object[])__sR5)[__sI6] = __sR7;
                  __fault = 459;
                  Object __shuffle459_3 = __sR3;
                  Object __shuffle459_4 = __sR4;
                  __sR3 = __shuffle459_4;
                  __sR4 = __shuffle459_3;
                  __sR5 = __shuffle459_4;

                  __fault = 460;
                  Object __shuffle460_4 = __sR4;

                  __sR4 = __sR5;
                  __sR5 = __shuffle460_4;

                  __fault = 461;
                  __sI6 = 2;
                  __fault = 462;
                  Object __shuffle462_5 = __sR5;
                  int __shuffle462_6 = __sI6;
                  __sI5 = __shuffle462_6;
                  __sR6 = __shuffle462_5;

                  __fault = 463;
                  ((Object[])__sR4)[__sI5] = __sR6;
                  __fault = 464;
                  long __shuffle464_2 = __sJ2;
                  Object __shuffle464_3 = __sR3;
                  __sR2 = __shuffle464_3;
                  __sJ3 = __shuffle464_2;
                  __sR4 = __shuffle464_3;

                  __fault = 465;
                  long __shuffle465_3 = __sJ3;
                  Object __shuffle465_4 = __sR4;
                  __sR3 = __shuffle465_4;
                  __sJ4 = __shuffle465_3;
                  __sR5 = __shuffle465_4;

                  __fault = 466;
                  __fault = 467;
                  __sR5 = null; // allocation is completed by its matching constructor below
                  __fault = 468;
                  long __shuffle468_4 = __sJ4;
                  Object __shuffle468_5 = __sR5;
                  __sR4 = __shuffle468_5;
                  __sJ5 = __shuffle468_4;
                  __sR6 = __shuffle468_5;

                  __fault = 469;
                  long __shuffle469_5 = __sJ5;
                  Object __shuffle469_6 = __sR6;
                  __sR5 = __shuffle469_6;
                  __sJ6 = __shuffle469_5;
                  __sR7 = __shuffle469_6;

                  __fault = 470;
                  __fault = 471;
                  Object __constructed471 = new java.lang.Long(__sJ6);
                  __sR4 = __constructed471;
                  __fault = 472;
                  __sI5 = 1;
                  __fault = 473;
                  Object __shuffle473_4 = __sR4;
                  int __shuffle473_5 = __sI5;
                  __sI4 = __shuffle473_5;
                  __sR5 = __shuffle473_4;

                  __fault = 474;
                  ((Object[])__sR3)[__sI4] = __sR5;
                  __fault = 475;
                  Object __shuffle475_1 = __sR1;
                  Object __shuffle475_2 = __sR2;
                  __sR1 = __shuffle475_2;
                  __sR2 = __shuffle475_1;
                  __sR3 = __shuffle475_2;

                  __fault = 476;
                  Object __shuffle476_2 = __sR2;

                  __sR2 = __sR3;
                  __sR3 = __shuffle476_2;

                  __fault = 477;
                  __sI4 = 0;
                  __fault = 478;
                  Object __shuffle478_3 = __sR3;
                  int __shuffle478_4 = __sI4;
                  __sI3 = __shuffle478_4;
                  __sR4 = __shuffle478_3;

                  __fault = 479;
                  ((Object[])__sR2)[__sI3] = __sR4;
                  __fault = 480;
                  __lR54 = __sR1;
                  __fault = 481;
                  __sR1 = __lR54;
                  __fault = 482;
                  __sI2 = 0;
                  __fault = 483;
                  __sR1 = ((Object[])__sR1)[__sI2];
                  __fault = 484;
                  __sR1 = ((java.lang.StringBuffer)__sR1);
                  __fault = 485;
                  __sR2 = __lR54;
                  __fault = 486;
                  __sI3 = 1;
                  __fault = 487;
                  __sR2 = ((Object[])__sR2)[__sI3];
                  __fault = 488;
                  __sR2 = ((java.lang.Long)__sR2);
                  __fault = 489;
                  __sJ2 = ((java.lang.Long)__sR2).longValue();
                  __fault = 490;
                  __sR3 = __lR54;
                  __fault = 491;
                  __sI4 = 2;
                  __fault = 492;
                  __sR3 = ((Object[])__sR3)[__sI4];
                  __fault = 493;
                  __sR3 = ((java.lang.String)__sR3);
                  __fault = 494;
                  __sR4 = __lR54;
                  __fault = 495;
                  __sI5 = 3;
                  __fault = 496;
                  __sR4 = ((Object[])__sR4)[__sI5];
                  __fault = 497;
                  __sR4 = ((long[])__sR4);
                  __fault = 498;
                  ((org.apache.commons.lang.builder.ToStringStyle)__sR0).method_161a3f71b434(((java.lang.StringBuffer)__sR1), __sJ2, ((java.lang.String)__sR3), ((long[])__sR4));
                  __fault = 499;
                  __sR0 = __lR45;
                  __fault = 500;
                  __sJ1 = __lJ11;
                  __fault = 501;
                  __sJ2 = 0L;
                  __fault = 502;
                  __sI1 = Long.compare(__sJ1, __sJ2);
                  __fault = 503;
                  __block = (__sI1 <= 0) ? 1666 : 504; continue;
               }
               case 504: { // original instruction 504
                  __fault = 504;
                  __fault = 505;
                  __block = 1645; continue;
               }
               case 507: { // original instruction 507
                  __fault = 507;
                  __sR0 = __lR0;
                  __fault = 508;
                  __sR1 = __lR14;
                  __fault = 509;
                  __sR2 = __lR13;
                  __fault = 510;
                  __sR3 = __lR16;
                  __fault = 511;
                  __sR3 = ((long[])__sR3);
                  __fault = 512;
                  __sR3 = ((long[])__sR3);
                  __fault = 513;
                  __sI4 = 3;
                  __fault = 514;
                  __sR4 = new java.lang.Object[__sI4];
                  __fault = 515;
                  Object __shuffle515_3 = __sR3;
                  Object __shuffle515_4 = __sR4;
                  __sR3 = __shuffle515_4;
                  __sR4 = __shuffle515_3;
                  __sR5 = __shuffle515_4;

                  __fault = 516;
                  Object __shuffle516_4 = __sR4;

                  __sR4 = __sR5;
                  __sR5 = __shuffle516_4;

                  __fault = 517;
                  __sI6 = 2;
                  __fault = 518;
                  Object __shuffle518_5 = __sR5;
                  int __shuffle518_6 = __sI6;
                  __sI5 = __shuffle518_6;
                  __sR6 = __shuffle518_5;

                  __fault = 519;
                  ((Object[])__sR4)[__sI5] = __sR6;
                  __fault = 520;
                  Object __shuffle520_2 = __sR2;
                  Object __shuffle520_3 = __sR3;
                  __sR2 = __shuffle520_3;
                  __sR3 = __shuffle520_2;
                  __sR4 = __shuffle520_3;

                  __fault = 521;
                  Object __shuffle521_3 = __sR3;

                  __sR3 = __sR4;
                  __sR4 = __shuffle521_3;

                  __fault = 522;
                  __sI5 = 1;
                  __fault = 523;
                  Object __shuffle523_4 = __sR4;
                  int __shuffle523_5 = __sI5;
                  __sI4 = __shuffle523_5;
                  __sR5 = __shuffle523_4;

                  __fault = 524;
                  ((Object[])__sR3)[__sI4] = __sR5;
                  __fault = 525;
                  Object __shuffle525_1 = __sR1;
                  Object __shuffle525_2 = __sR2;
                  __sR1 = __shuffle525_2;
                  __sR2 = __shuffle525_1;
                  __sR3 = __shuffle525_2;

                  __fault = 526;
                  Object __shuffle526_2 = __sR2;

                  __sR2 = __sR3;
                  __sR3 = __shuffle526_2;

                  __fault = 527;
                  __sI4 = 0;
                  __fault = 528;
                  Object __shuffle528_3 = __sR3;
                  int __shuffle528_4 = __sI4;
                  __sI3 = __shuffle528_4;
                  __sR4 = __shuffle528_3;

                  __fault = 529;
                  ((Object[])__sR2)[__sI3] = __sR4;
                  __fault = 530;
                  __lR55 = __sR1;
                  __fault = 531;
                  __sR1 = __lR55;
                  __fault = 532;
                  __sI2 = 0;
                  __fault = 533;
                  __sR1 = ((Object[])__sR1)[__sI2];
                  __fault = 534;
                  __sR1 = ((java.lang.StringBuffer)__sR1);
                  __fault = 535;
                  __sR2 = __lR55;
                  __fault = 536;
                  __sI3 = 1;
                  __fault = 537;
                  __sR2 = ((Object[])__sR2)[__sI3];
                  __fault = 538;
                  __sR2 = ((java.lang.String)__sR2);
                  __fault = 539;
                  __sR3 = __lR55;
                  __fault = 540;
                  __sI4 = 2;
                  __fault = 541;
                  __sR3 = ((Object[])__sR3)[__sI4];
                  __fault = 542;
                  __sR3 = ((long[])__sR3);
                  __fault = 543;
                  ((org.apache.commons.lang.builder.ToStringStyle)__sR0).method_4b4075462831(((java.lang.StringBuffer)__sR1), ((java.lang.String)__sR2), ((long[])__sR3));
                  __block = 545; continue;
               }
               case 545: { // original instruction 545
                  __fault = 545;
                  __sR0 = __lR45;
                  __fault = 546;
                  __sJ1 = __lJ11;
                  __fault = 547;
                  __sJ2 = 0L;
                  __fault = 548;
                  __sI1 = Long.compare(__sJ1, __sJ2);
                  __fault = 549;
                  __block = (__sI1 <= 0) ? 1666 : 550; continue;
               }
               case 550: { // original instruction 550
                  __fault = 550;
                  __fault = 551;
                  __block = 1645; continue;
               }
               case 553: { // original instruction 553
                  __fault = 553;
                  __sR0 = __lR16;
                  __fault = 554;
                  __sI0 = (__sR0 instanceof int[] ? 1 : 0);
                  __fault = 555;
                  __sR1 = __lR45;
                  __block = 557; continue;
               }
               case 557: { // original instruction 557
                  __fault = 557;
                  __sJ2 = __lJ11;
                  __fault = 558;
                  __sJ3 = 0L;
                  __fault = 559;
                  __sI2 = Long.compare(__sJ2, __sJ3);
                  __fault = 560;
                  __block = (__sI2 < 0) ? 681 : 561; continue;
               }
               case 561: { // original instruction 561
                  __fault = 561;
                  __fault = 562;
                  __block = (__sI0 == 0) ? 677 : 563; continue;
               }
               case 563: { // original instruction 563
                  __fault = 563;
                  __sJ0 = __lJ11;
                  __fault = 564;
                  __sJ1 = 0L;
                  __fault = 565;
                  __sI0 = Long.compare(__sJ0, __sJ1);
                  __fault = 566;
                  __block = (__sI0 <= 0) ? 669 : 567; continue;
               }
               case 567: { // original instruction 567
                  __fault = 567;
                  __sI0 = __lI15;
                  __fault = 568;
                  __block = (__sI0 == 0) ? 631 : 569; continue;
               }
               case 569: { // original instruction 569
                  __fault = 569;
                  __sR0 = __lR0;
                  __fault = 570;
                  __sR1 = __lR14;
                  __fault = 571;
                  __sR2 = __lR13;
                  __fault = 572;
                  __sJ3 = __lJ17;
                  __fault = 573;
                  __sR4 = __lR16;
                  __fault = 574;
                  __sR4 = ((int[])__sR4);
                  __fault = 575;
                  __sR4 = ((int[])__sR4);
                  __fault = 576;
                  __sI5 = 4;
                  __fault = 577;
                  __sR5 = new java.lang.Object[__sI5];
                  __fault = 578;
                  Object __shuffle578_4 = __sR4;
                  Object __shuffle578_5 = __sR5;
                  __sR4 = __shuffle578_5;
                  __sR5 = __shuffle578_4;
                  __sR6 = __shuffle578_5;

                  __fault = 579;
                  Object __shuffle579_5 = __sR5;

                  __sR5 = __sR6;
                  __sR6 = __shuffle579_5;

                  __fault = 580;
                  __sI7 = 3;
                  __fault = 581;
                  Object __shuffle581_6 = __sR6;
                  int __shuffle581_7 = __sI7;
                  __sI6 = __shuffle581_7;
                  __sR7 = __shuffle581_6;

                  __fault = 582;
                  ((Object[])__sR5)[__sI6] = __sR7;
                  __fault = 583;
                  long __shuffle583_3 = __sJ3;
                  Object __shuffle583_4 = __sR4;
                  __sR3 = __shuffle583_4;
                  __sJ4 = __shuffle583_3;
                  __sR5 = __shuffle583_4;

                  __fault = 584;
                  long __shuffle584_4 = __sJ4;
                  Object __shuffle584_5 = __sR5;
                  __sR4 = __shuffle584_5;
                  __sJ5 = __shuffle584_4;
                  __sR6 = __shuffle584_5;

                  __fault = 585;
                  __fault = 586;
                  __sR6 = null; // allocation is completed by its matching constructor below
                  __fault = 587;
                  long __shuffle587_5 = __sJ5;
                  Object __shuffle587_6 = __sR6;
                  __sR5 = __shuffle587_6;
                  __sJ6 = __shuffle587_5;
                  __sR7 = __shuffle587_6;

                  __fault = 588;
                  long __shuffle588_6 = __sJ6;
                  Object __shuffle588_7 = __sR7;
                  __sR6 = __shuffle588_7;
                  __sJ7 = __shuffle588_6;
                  __sR8 = __shuffle588_7;

                  __fault = 589;
                  __fault = 590;
                  Object __constructed590 = new java.lang.Long(__sJ7);
                  __sR5 = __constructed590;
                  __fault = 591;
                  __sI6 = 2;
                  __fault = 592;
                  Object __shuffle592_5 = __sR5;
                  int __shuffle592_6 = __sI6;
                  __sI5 = __shuffle592_6;
                  __sR6 = __shuffle592_5;

                  __fault = 593;
                  ((Object[])__sR4)[__sI5] = __sR6;
                  __fault = 594;
                  Object __shuffle594_2 = __sR2;
                  Object __shuffle594_3 = __sR3;
                  __sR2 = __shuffle594_3;
                  __sR3 = __shuffle594_2;
                  __sR4 = __shuffle594_3;

                  __fault = 595;
                  Object __shuffle595_3 = __sR3;

                  __sR3 = __sR4;
                  __sR4 = __shuffle595_3;

                  __fault = 596;
                  __sI5 = 1;
                  __fault = 597;
                  Object __shuffle597_4 = __sR4;
                  int __shuffle597_5 = __sI5;
                  __sI4 = __shuffle597_5;
                  __sR5 = __shuffle597_4;

                  __fault = 598;
                  ((Object[])__sR3)[__sI4] = __sR5;
                  __fault = 599;
                  Object __shuffle599_1 = __sR1;
                  Object __shuffle599_2 = __sR2;
                  __sR1 = __shuffle599_2;
                  __sR2 = __shuffle599_1;
                  __sR3 = __shuffle599_2;

                  __fault = 600;
                  Object __shuffle600_2 = __sR2;

                  __sR2 = __sR3;
                  __sR3 = __shuffle600_2;

                  __fault = 601;
                  __sI4 = 0;
                  __fault = 602;
                  Object __shuffle602_3 = __sR3;
                  int __shuffle602_4 = __sI4;
                  __sI3 = __shuffle602_4;
                  __sR4 = __shuffle602_3;

                  __fault = 603;
                  ((Object[])__sR2)[__sI3] = __sR4;
                  __fault = 604;
                  __lR56 = __sR1;
                  __fault = 605;
                  __sR1 = __lR56;
                  __fault = 606;
                  __sI2 = 0;
                  __fault = 607;
                  __sR1 = ((Object[])__sR1)[__sI2];
                  __fault = 608;
                  __sR1 = ((java.lang.StringBuffer)__sR1);
                  __fault = 609;
                  __sR2 = __lR56;
                  __fault = 610;
                  __sI3 = 1;
                  __fault = 611;
                  __sR2 = ((Object[])__sR2)[__sI3];
                  __fault = 612;
                  __sR2 = ((java.lang.String)__sR2);
                  __fault = 613;
                  __sR3 = __lR56;
                  __fault = 614;
                  __sI4 = 2;
                  __fault = 615;
                  __sR3 = ((Object[])__sR3)[__sI4];
                  __fault = 616;
                  __sR3 = ((java.lang.Long)__sR3);
                  __fault = 617;
                  __sJ3 = ((java.lang.Long)__sR3).longValue();
                  __fault = 618;
                  __sR4 = __lR56;
                  __fault = 619;
                  __sI5 = 3;
                  __fault = 620;
                  __sR4 = ((Object[])__sR4)[__sI5];
                  __fault = 621;
                  __sR4 = ((int[])__sR4);
                  __fault = 622;
                  ((org.apache.commons.lang.builder.ToStringStyle)__sR0).method_bedf6ee754da(((java.lang.StringBuffer)__sR1), ((java.lang.String)__sR2), __sJ3, ((int[])__sR4));
                  __fault = 623;
                  __sR0 = __lR45;
                  __fault = 624;
                  __sJ1 = __lJ11;
                  __fault = 625;
                  __sJ2 = 0L;
                  __fault = 626;
                  __sI1 = Long.compare(__sJ1, __sJ2);
                  __fault = 627;
                  __block = (__sI1 <= 0) ? 1666 : 628; continue;
               }
               case 628: { // original instruction 628
                  __fault = 628;
                  __fault = 629;
                  __block = 1645; continue;
               }
               case 631: { // original instruction 631
                  __fault = 631;
                  __sR0 = __lR0;
                  __fault = 632;
                  __sR1 = __lR14;
                  __fault = 633;
                  __sR2 = __lR13;
                  __fault = 634;
                  __sR3 = __lR16;
                  __fault = 635;
                  __sR3 = ((int[])__sR3);
                  __fault = 636;
                  __sR3 = ((int[])__sR3);
                  __fault = 637;
                  __sI4 = 3;
                  __fault = 638;
                  __sR4 = new java.lang.Object[__sI4];
                  __fault = 639;
                  Object __shuffle639_3 = __sR3;
                  Object __shuffle639_4 = __sR4;
                  __sR3 = __shuffle639_4;
                  __sR4 = __shuffle639_3;
                  __sR5 = __shuffle639_4;

                  __fault = 640;
                  Object __shuffle640_4 = __sR4;

                  __sR4 = __sR5;
                  __sR5 = __shuffle640_4;

                  __fault = 641;
                  __sI6 = 2;
                  __fault = 642;
                  Object __shuffle642_5 = __sR5;
                  int __shuffle642_6 = __sI6;
                  __sI5 = __shuffle642_6;
                  __sR6 = __shuffle642_5;

                  __fault = 643;
                  ((Object[])__sR4)[__sI5] = __sR6;
                  __fault = 644;
                  Object __shuffle644_2 = __sR2;
                  Object __shuffle644_3 = __sR3;
                  __sR2 = __shuffle644_3;
                  __sR3 = __shuffle644_2;
                  __sR4 = __shuffle644_3;

                  __fault = 645;
                  Object __shuffle645_3 = __sR3;

                  __sR3 = __sR4;
                  __sR4 = __shuffle645_3;

                  __fault = 646;
                  __sI5 = 1;
                  __fault = 647;
                  Object __shuffle647_4 = __sR4;
                  int __shuffle647_5 = __sI5;
                  __sI4 = __shuffle647_5;
                  __sR5 = __shuffle647_4;

                  __fault = 648;
                  ((Object[])__sR3)[__sI4] = __sR5;
                  __fault = 649;
                  Object __shuffle649_1 = __sR1;
                  Object __shuffle649_2 = __sR2;
                  __sR1 = __shuffle649_2;
                  __sR2 = __shuffle649_1;
                  __sR3 = __shuffle649_2;

                  __fault = 650;
                  Object __shuffle650_2 = __sR2;

                  __sR2 = __sR3;
                  __sR3 = __shuffle650_2;

                  __fault = 651;
                  __sI4 = 0;
                  __fault = 652;
                  Object __shuffle652_3 = __sR3;
                  int __shuffle652_4 = __sI4;
                  __sI3 = __shuffle652_4;
                  __sR4 = __shuffle652_3;

                  __fault = 653;
                  ((Object[])__sR2)[__sI3] = __sR4;
                  __fault = 654;
                  __lR57 = __sR1;
                  __fault = 655;
                  __sR1 = __lR57;
                  __fault = 656;
                  __sI2 = 0;
                  __fault = 657;
                  __sR1 = ((Object[])__sR1)[__sI2];
                  __fault = 658;
                  __sR1 = ((java.lang.StringBuffer)__sR1);
                  __fault = 659;
                  __sR2 = __lR57;
                  __fault = 660;
                  __sI3 = 1;
                  __fault = 661;
                  __sR2 = ((Object[])__sR2)[__sI3];
                  __fault = 662;
                  __sR2 = ((java.lang.String)__sR2);
                  __fault = 663;
                  __sR3 = __lR57;
                  __fault = 664;
                  __sI4 = 2;
                  __fault = 665;
                  __sR3 = ((Object[])__sR3)[__sI4];
                  __fault = 666;
                  __sR3 = ((int[])__sR3);
                  __fault = 667;
                  ((org.apache.commons.lang.builder.ToStringStyle)__sR0).method_7fe391fcf872(((java.lang.StringBuffer)__sR1), ((java.lang.String)__sR2), ((int[])__sR3));
                  __block = 669; continue;
               }
               case 669: { // original instruction 669
                  __fault = 669;
                  __sR0 = __lR45;
                  __fault = 670;
                  __sJ1 = __lJ11;
                  __fault = 671;
                  __sJ2 = 0L;
                  __fault = 672;
                  __sI1 = Long.compare(__sJ1, __sJ2);
                  __fault = 673;
                  __block = (__sI1 < 0) ? 1666 : 674; continue;
               }
               case 674: { // original instruction 674
                  __fault = 674;
                  __fault = 675;
                  __block = 1645; continue;
               }
               case 677: { // original instruction 677
                  __fault = 677;
                  __sR0 = __lR16;
                  __fault = 678;
                  __sI0 = (__sR0 instanceof short[] ? 1 : 0);
                  __fault = 679;
                  __sR1 = __lR45;
                  __block = 681; continue;
               }
               case 681: { // original instruction 681
                  __fault = 681;
                  __sJ2 = __lJ11;
                  __fault = 682;
                  __sJ3 = 0L;
                  __fault = 683;
                  __sI2 = Long.compare(__sJ2, __sJ3);
                  __fault = 684;
                  __block = (__sI2 < 0) ? 805 : 685; continue;
               }
               case 685: { // original instruction 685
                  __fault = 685;
                  __fault = 686;
                  __block = (__sI0 == 0) ? 801 : 687; continue;
               }
               case 687: { // original instruction 687
                  __fault = 687;
                  __sJ0 = __lJ11;
                  __fault = 688;
                  __sJ1 = 0L;
                  __fault = 689;
                  __sI0 = Long.compare(__sJ0, __sJ1);
                  __fault = 690;
                  __block = (__sI0 < 0) ? 793 : 691; continue;
               }
               case 691: { // original instruction 691
                  __fault = 691;
                  __sI0 = __lI15;
                  __fault = 692;
                  __block = (__sI0 == 0) ? 755 : 693; continue;
               }
               case 693: { // original instruction 693
                  __fault = 693;
                  __sR0 = __lR0;
                  __fault = 694;
                  __sR1 = __lR14;
                  __fault = 695;
                  __sR2 = __lR13;
                  __fault = 696;
                  __sR3 = __lR16;
                  __fault = 697;
                  __sR3 = ((short[])__sR3);
                  __fault = 698;
                  __sR3 = ((short[])__sR3);
                  __fault = 699;
                  __sJ4 = __lJ33;
                  __fault = 700;
                  __sI5 = 4;
                  __fault = 701;
                  __sR5 = new java.lang.Object[__sI5];
                  __fault = 702;
                  long __shuffle702_4 = __sJ4;
                  Object __shuffle702_5 = __sR5;
                  __sR4 = __shuffle702_5;
                  __sJ5 = __shuffle702_4;
                  __sR6 = __shuffle702_5;

                  __fault = 703;
                  long __shuffle703_5 = __sJ5;
                  Object __shuffle703_6 = __sR6;
                  __sR5 = __shuffle703_6;
                  __sJ6 = __shuffle703_5;
                  __sR7 = __shuffle703_6;

                  __fault = 704;
                  __fault = 705;
                  __sR7 = null; // allocation is completed by its matching constructor below
                  __fault = 706;
                  long __shuffle706_6 = __sJ6;
                  Object __shuffle706_7 = __sR7;
                  __sR6 = __shuffle706_7;
                  __sJ7 = __shuffle706_6;
                  __sR8 = __shuffle706_7;

                  __fault = 707;
                  long __shuffle707_7 = __sJ7;
                  Object __shuffle707_8 = __sR8;
                  __sR7 = __shuffle707_8;
                  __sJ8 = __shuffle707_7;

                  __fault = 708;
                  __fault = 709;
                  Object __constructed709 = new java.lang.Long(__sJ8);
                  __sR6 = __constructed709;
                  __fault = 710;
                  __sI7 = 3;
                  __fault = 711;
                  Object __shuffle711_6 = __sR6;
                  int __shuffle711_7 = __sI7;
                  __sI6 = __shuffle711_7;
                  __sR7 = __shuffle711_6;

                  __fault = 712;
                  ((Object[])__sR5)[__sI6] = __sR7;
                  __fault = 713;
                  Object __shuffle713_3 = __sR3;
                  Object __shuffle713_4 = __sR4;
                  __sR3 = __shuffle713_4;
                  __sR4 = __shuffle713_3;
                  __sR5 = __shuffle713_4;

                  __fault = 714;
                  Object __shuffle714_4 = __sR4;

                  __sR4 = __sR5;
                  __sR5 = __shuffle714_4;

                  __fault = 715;
                  __sI6 = 2;
                  __fault = 716;
                  Object __shuffle716_5 = __sR5;
                  int __shuffle716_6 = __sI6;
                  __sI5 = __shuffle716_6;
                  __sR6 = __shuffle716_5;

                  __fault = 717;
                  ((Object[])__sR4)[__sI5] = __sR6;
                  __fault = 718;
                  Object __shuffle718_2 = __sR2;
                  Object __shuffle718_3 = __sR3;
                  __sR2 = __shuffle718_3;
                  __sR3 = __shuffle718_2;
                  __sR4 = __shuffle718_3;

                  __fault = 719;
                  Object __shuffle719_3 = __sR3;

                  __sR3 = __sR4;
                  __sR4 = __shuffle719_3;

                  __fault = 720;
                  __sI5 = 1;
                  __fault = 721;
                  Object __shuffle721_4 = __sR4;
                  int __shuffle721_5 = __sI5;
                  __sI4 = __shuffle721_5;
                  __sR5 = __shuffle721_4;

                  __fault = 722;
                  ((Object[])__sR3)[__sI4] = __sR5;
                  __fault = 723;
                  Object __shuffle723_1 = __sR1;
                  Object __shuffle723_2 = __sR2;
                  __sR1 = __shuffle723_2;
                  __sR2 = __shuffle723_1;
                  __sR3 = __shuffle723_2;

                  __fault = 724;
                  Object __shuffle724_2 = __sR2;

                  __sR2 = __sR3;
                  __sR3 = __shuffle724_2;

                  __fault = 725;
                  __sI4 = 0;
                  __fault = 726;
                  Object __shuffle726_3 = __sR3;
                  int __shuffle726_4 = __sI4;
                  __sI3 = __shuffle726_4;
                  __sR4 = __shuffle726_3;

                  __fault = 727;
                  ((Object[])__sR2)[__sI3] = __sR4;
                  __fault = 728;
                  __lR58 = __sR1;
                  __fault = 729;
                  __sR1 = __lR58;
                  __fault = 730;
                  __sI2 = 0;
                  __fault = 731;
                  __sR1 = ((Object[])__sR1)[__sI2];
                  __fault = 732;
                  __sR1 = ((java.lang.StringBuffer)__sR1);
                  __fault = 733;
                  __sR2 = __lR58;
                  __fault = 734;
                  __sI3 = 1;
                  __fault = 735;
                  __sR2 = ((Object[])__sR2)[__sI3];
                  __fault = 736;
                  __sR2 = ((java.lang.String)__sR2);
                  __fault = 737;
                  __sR3 = __lR58;
                  __fault = 738;
                  __sI4 = 2;
                  __fault = 739;
                  __sR3 = ((Object[])__sR3)[__sI4];
                  __fault = 740;
                  __sR3 = ((short[])__sR3);
                  __fault = 741;
                  __sR4 = __lR58;
                  __fault = 742;
                  __sI5 = 3;
                  __fault = 743;
                  __sR4 = ((Object[])__sR4)[__sI5];
                  __fault = 744;
                  __sR4 = ((java.lang.Long)__sR4);
                  __fault = 745;
                  __sJ4 = ((java.lang.Long)__sR4).longValue();
                  __fault = 746;
                  ((org.apache.commons.lang.builder.ToStringStyle)__sR0).method_f92e5bed44a1(((java.lang.StringBuffer)__sR1), ((java.lang.String)__sR2), ((short[])__sR3), __sJ4);
                  __fault = 747;
                  __sR0 = __lR45;
                  __fault = 748;
                  __sJ1 = __lJ11;
                  __fault = 749;
                  __sJ2 = 0L;
                  __fault = 750;
                  __sI1 = Long.compare(__sJ1, __sJ2);
                  __fault = 751;
                  __block = (__sI1 < 0) ? 1666 : 752; continue;
               }
               case 752: { // original instruction 752
                  __fault = 752;
                  __fault = 753;
                  __block = 1645; continue;
               }
               case 755: { // original instruction 755
                  __fault = 755;
                  __sR0 = __lR0;
                  __fault = 756;
                  __sR1 = __lR14;
                  __fault = 757;
                  __sR2 = __lR13;
                  __fault = 758;
                  __sR3 = __lR16;
                  __fault = 759;
                  __sR3 = ((short[])__sR3);
                  __fault = 760;
                  __sR3 = ((short[])__sR3);
                  __fault = 761;
                  __sI4 = 3;
                  __fault = 762;
                  __sR4 = new java.lang.Object[__sI4];
                  __fault = 763;
                  Object __shuffle763_3 = __sR3;
                  Object __shuffle763_4 = __sR4;
                  __sR3 = __shuffle763_4;
                  __sR4 = __shuffle763_3;
                  __sR5 = __shuffle763_4;

                  __fault = 764;
                  Object __shuffle764_4 = __sR4;

                  __sR4 = __sR5;
                  __sR5 = __shuffle764_4;

                  __fault = 765;
                  __sI6 = 2;
                  __fault = 766;
                  Object __shuffle766_5 = __sR5;
                  int __shuffle766_6 = __sI6;
                  __sI5 = __shuffle766_6;
                  __sR6 = __shuffle766_5;

                  __fault = 767;
                  ((Object[])__sR4)[__sI5] = __sR6;
                  __fault = 768;
                  Object __shuffle768_2 = __sR2;
                  Object __shuffle768_3 = __sR3;
                  __sR2 = __shuffle768_3;
                  __sR3 = __shuffle768_2;
                  __sR4 = __shuffle768_3;

                  __fault = 769;
                  Object __shuffle769_3 = __sR3;

                  __sR3 = __sR4;
                  __sR4 = __shuffle769_3;

                  __fault = 770;
                  __sI5 = 1;
                  __fault = 771;
                  Object __shuffle771_4 = __sR4;
                  int __shuffle771_5 = __sI5;
                  __sI4 = __shuffle771_5;
                  __sR5 = __shuffle771_4;

                  __fault = 772;
                  ((Object[])__sR3)[__sI4] = __sR5;
                  __fault = 773;
                  Object __shuffle773_1 = __sR1;
                  Object __shuffle773_2 = __sR2;
                  __sR1 = __shuffle773_2;
                  __sR2 = __shuffle773_1;
                  __sR3 = __shuffle773_2;

                  __fault = 774;
                  Object __shuffle774_2 = __sR2;

                  __sR2 = __sR3;
                  __sR3 = __shuffle774_2;

                  __fault = 775;
                  __sI4 = 0;
                  __fault = 776;
                  Object __shuffle776_3 = __sR3;
                  int __shuffle776_4 = __sI4;
                  __sI3 = __shuffle776_4;
                  __sR4 = __shuffle776_3;

                  __fault = 777;
                  ((Object[])__sR2)[__sI3] = __sR4;
                  __fault = 778;
                  __lR59 = __sR1;
                  __fault = 779;
                  __sR1 = __lR59;
                  __fault = 780;
                  __sI2 = 0;
                  __fault = 781;
                  __sR1 = ((Object[])__sR1)[__sI2];
                  __fault = 782;
                  __sR1 = ((java.lang.StringBuffer)__sR1);
                  __fault = 783;
                  __sR2 = __lR59;
                  __fault = 784;
                  __sI3 = 1;
                  __fault = 785;
                  __sR2 = ((Object[])__sR2)[__sI3];
                  __fault = 786;
                  __sR2 = ((java.lang.String)__sR2);
                  __fault = 787;
                  __sR3 = __lR59;
                  __fault = 788;
                  __sI4 = 2;
                  __fault = 789;
                  __sR3 = ((Object[])__sR3)[__sI4];
                  __fault = 790;
                  __sR3 = ((short[])__sR3);
                  __fault = 791;
                  ((org.apache.commons.lang.builder.ToStringStyle)__sR0).method_63117baac9ad(((java.lang.StringBuffer)__sR1), ((java.lang.String)__sR2), ((short[])__sR3));
                  __block = 793; continue;
               }
               case 793: { // original instruction 793
                  __fault = 793;
                  __sR0 = __lR45;
                  __fault = 794;
                  __sJ1 = __lJ11;
                  __fault = 795;
                  __sJ2 = 0L;
                  __fault = 796;
                  __sI1 = Long.compare(__sJ1, __sJ2);
                  __fault = 797;
                  __block = (__sI1 < 0) ? 1666 : 798; continue;
               }
               case 798: { // original instruction 798
                  __fault = 798;
                  __fault = 799;
                  __block = 1645; continue;
               }
               case 801: { // original instruction 801
                  __fault = 801;
                  __sR0 = __lR16;
                  __fault = 802;
                  __sI0 = (__sR0 instanceof byte[] ? 1 : 0);
                  __fault = 803;
                  __sR1 = __lR45;
                  __block = 805; continue;
               }
               case 805: { // original instruction 805
                  __fault = 805;
                  __sJ2 = __lJ11;
                  __fault = 806;
                  __sJ3 = 0L;
                  __fault = 807;
                  __sI2 = Long.compare(__sJ2, __sJ3);
                  __fault = 808;
                  __block = (__sI2 < 0) ? 929 : 809; continue;
               }
               case 809: { // original instruction 809
                  __fault = 809;
                  __fault = 810;
                  __block = (__sI0 == 0) ? 925 : 811; continue;
               }
               case 811: { // original instruction 811
                  __fault = 811;
                  __sJ0 = __lJ11;
                  __fault = 812;
                  __sJ1 = 0L;
                  __fault = 813;
                  __sI0 = Long.compare(__sJ0, __sJ1);
                  __fault = 814;
                  __block = (__sI0 < 0) ? 917 : 815; continue;
               }
               case 815: { // original instruction 815
                  __fault = 815;
                  __sI0 = __lI15;
                  __fault = 816;
                  __block = (__sI0 == 0) ? 879 : 817; continue;
               }
               case 817: { // original instruction 817
                  __fault = 817;
                  __sR0 = __lR0;
                  __fault = 818;
                  __sJ1 = __lJ29;
                  __fault = 819;
                  __sR2 = __lR14;
                  __fault = 820;
                  __sR3 = __lR13;
                  __fault = 821;
                  __sR4 = __lR16;
                  __fault = 822;
                  __sR4 = ((byte[])__sR4);
                  __fault = 823;
                  __sR4 = ((byte[])__sR4);
                  __fault = 824;
                  __sI5 = 4;
                  __fault = 825;
                  __sR5 = new java.lang.Object[__sI5];
                  __fault = 826;
                  Object __shuffle826_4 = __sR4;
                  Object __shuffle826_5 = __sR5;
                  __sR4 = __shuffle826_5;
                  __sR5 = __shuffle826_4;
                  __sR6 = __shuffle826_5;

                  __fault = 827;
                  Object __shuffle827_5 = __sR5;

                  __sR5 = __sR6;
                  __sR6 = __shuffle827_5;

                  __fault = 828;
                  __sI7 = 3;
                  __fault = 829;
                  Object __shuffle829_6 = __sR6;
                  int __shuffle829_7 = __sI7;
                  __sI6 = __shuffle829_7;
                  __sR7 = __shuffle829_6;

                  __fault = 830;
                  ((Object[])__sR5)[__sI6] = __sR7;
                  __fault = 831;
                  Object __shuffle831_3 = __sR3;
                  Object __shuffle831_4 = __sR4;
                  __sR3 = __shuffle831_4;
                  __sR4 = __shuffle831_3;
                  __sR5 = __shuffle831_4;

                  __fault = 832;
                  Object __shuffle832_4 = __sR4;

                  __sR4 = __sR5;
                  __sR5 = __shuffle832_4;

                  __fault = 833;
                  __sI6 = 2;
                  __fault = 834;
                  Object __shuffle834_5 = __sR5;
                  int __shuffle834_6 = __sI6;
                  __sI5 = __shuffle834_6;
                  __sR6 = __shuffle834_5;

                  __fault = 835;
                  ((Object[])__sR4)[__sI5] = __sR6;
                  __fault = 836;
                  Object __shuffle836_2 = __sR2;
                  Object __shuffle836_3 = __sR3;
                  __sR2 = __shuffle836_3;
                  __sR3 = __shuffle836_2;
                  __sR4 = __shuffle836_3;

                  __fault = 837;
                  Object __shuffle837_3 = __sR3;

                  __sR3 = __sR4;
                  __sR4 = __shuffle837_3;

                  __fault = 838;
                  __sI5 = 1;
                  __fault = 839;
                  Object __shuffle839_4 = __sR4;
                  int __shuffle839_5 = __sI5;
                  __sI4 = __shuffle839_5;
                  __sR5 = __shuffle839_4;

                  __fault = 840;
                  ((Object[])__sR3)[__sI4] = __sR5;
                  __fault = 841;
                  long __shuffle841_1 = __sJ1;
                  Object __shuffle841_2 = __sR2;
                  __sR1 = __shuffle841_2;
                  __sJ2 = __shuffle841_1;
                  __sR3 = __shuffle841_2;

                  __fault = 842;
                  long __shuffle842_2 = __sJ2;
                  Object __shuffle842_3 = __sR3;
                  __sR2 = __shuffle842_3;
                  __sJ3 = __shuffle842_2;
                  __sR4 = __shuffle842_3;

                  __fault = 843;
                  __fault = 844;
                  __sR4 = null; // allocation is completed by its matching constructor below
                  __fault = 845;
                  long __shuffle845_3 = __sJ3;
                  Object __shuffle845_4 = __sR4;
                  __sR3 = __shuffle845_4;
                  __sJ4 = __shuffle845_3;
                  __sR5 = __shuffle845_4;

                  __fault = 846;
                  long __shuffle846_4 = __sJ4;
                  Object __shuffle846_5 = __sR5;
                  __sR4 = __shuffle846_5;
                  __sJ5 = __shuffle846_4;
                  __sR6 = __shuffle846_5;

                  __fault = 847;
                  __fault = 848;
                  Object __constructed848 = new java.lang.Long(__sJ5);
                  __sR3 = __constructed848;
                  __fault = 849;
                  __sI4 = 0;
                  __fault = 850;
                  Object __shuffle850_3 = __sR3;
                  int __shuffle850_4 = __sI4;
                  __sI3 = __shuffle850_4;
                  __sR4 = __shuffle850_3;

                  __fault = 851;
                  ((Object[])__sR2)[__sI3] = __sR4;
                  __fault = 852;
                  __lR60 = __sR1;
                  __fault = 853;
                  __sR1 = __lR60;
                  __fault = 854;
                  __sI2 = 0;
                  __fault = 855;
                  __sR1 = ((Object[])__sR1)[__sI2];
                  __fault = 856;
                  __sR1 = ((java.lang.Long)__sR1);
                  __fault = 857;
                  __sJ1 = ((java.lang.Long)__sR1).longValue();
                  __fault = 858;
                  __sR2 = __lR60;
                  __fault = 859;
                  __sI3 = 1;
                  __fault = 860;
                  __sR2 = ((Object[])__sR2)[__sI3];
                  __fault = 861;
                  __sR2 = ((java.lang.StringBuffer)__sR2);
                  __fault = 862;
                  __sR3 = __lR60;
                  __fault = 863;
                  __sI4 = 2;
                  __fault = 864;
                  __sR3 = ((Object[])__sR3)[__sI4];
                  __fault = 865;
                  __sR3 = ((java.lang.String)__sR3);
                  __fault = 866;
                  __sR4 = __lR60;
                  __fault = 867;
                  __sI5 = 3;
                  __fault = 868;
                  __sR4 = ((Object[])__sR4)[__sI5];
                  __fault = 869;
                  __sR4 = ((byte[])__sR4);
                  __fault = 870;
                  ((org.apache.commons.lang.builder.ToStringStyle)__sR0).method_ff4c3e1d5f91(__sJ1, ((java.lang.StringBuffer)__sR2), ((java.lang.String)__sR3), ((byte[])__sR4));
                  __fault = 871;
                  __sR0 = __lR45;
                  __fault = 872;
                  __sJ1 = __lJ11;
                  __fault = 873;
                  __sJ2 = 0L;
                  __fault = 874;
                  __sI1 = Long.compare(__sJ1, __sJ2);
                  __fault = 875;
                  __block = (__sI1 <= 0) ? 1666 : 876; continue;
               }
               case 876: { // original instruction 876
                  __fault = 876;
                  __fault = 877;
                  __block = 1645; continue;
               }
               case 879: { // original instruction 879
                  __fault = 879;
                  __sR0 = __lR0;
                  __fault = 880;
                  __sR1 = __lR14;
                  __fault = 881;
                  __sR2 = __lR13;
                  __fault = 882;
                  __sR3 = __lR16;
                  __fault = 883;
                  __sR3 = ((byte[])__sR3);
                  __fault = 884;
                  __sR3 = ((byte[])__sR3);
                  __fault = 885;
                  __sI4 = 3;
                  __fault = 886;
                  __sR4 = new java.lang.Object[__sI4];
                  __fault = 887;
                  Object __shuffle887_3 = __sR3;
                  Object __shuffle887_4 = __sR4;
                  __sR3 = __shuffle887_4;
                  __sR4 = __shuffle887_3;
                  __sR5 = __shuffle887_4;

                  __fault = 888;
                  Object __shuffle888_4 = __sR4;

                  __sR4 = __sR5;
                  __sR5 = __shuffle888_4;

                  __fault = 889;
                  __sI6 = 2;
                  __fault = 890;
                  Object __shuffle890_5 = __sR5;
                  int __shuffle890_6 = __sI6;
                  __sI5 = __shuffle890_6;
                  __sR6 = __shuffle890_5;

                  __fault = 891;
                  ((Object[])__sR4)[__sI5] = __sR6;
                  __fault = 892;
                  Object __shuffle892_2 = __sR2;
                  Object __shuffle892_3 = __sR3;
                  __sR2 = __shuffle892_3;
                  __sR3 = __shuffle892_2;
                  __sR4 = __shuffle892_3;

                  __fault = 893;
                  Object __shuffle893_3 = __sR3;

                  __sR3 = __sR4;
                  __sR4 = __shuffle893_3;

                  __fault = 894;
                  __sI5 = 1;
                  __fault = 895;
                  Object __shuffle895_4 = __sR4;
                  int __shuffle895_5 = __sI5;
                  __sI4 = __shuffle895_5;
                  __sR5 = __shuffle895_4;

                  __fault = 896;
                  ((Object[])__sR3)[__sI4] = __sR5;
                  __fault = 897;
                  Object __shuffle897_1 = __sR1;
                  Object __shuffle897_2 = __sR2;
                  __sR1 = __shuffle897_2;
                  __sR2 = __shuffle897_1;
                  __sR3 = __shuffle897_2;

                  __fault = 898;
                  Object __shuffle898_2 = __sR2;

                  __sR2 = __sR3;
                  __sR3 = __shuffle898_2;

                  __fault = 899;
                  __sI4 = 0;
                  __fault = 900;
                  Object __shuffle900_3 = __sR3;
                  int __shuffle900_4 = __sI4;
                  __sI3 = __shuffle900_4;
                  __sR4 = __shuffle900_3;

                  __fault = 901;
                  ((Object[])__sR2)[__sI3] = __sR4;
                  __fault = 902;
                  __lR61 = __sR1;
                  __fault = 903;
                  __sR1 = __lR61;
                  __fault = 904;
                  __sI2 = 0;
                  __fault = 905;
                  __sR1 = ((Object[])__sR1)[__sI2];
                  __fault = 906;
                  __sR1 = ((java.lang.StringBuffer)__sR1);
                  __fault = 907;
                  __sR2 = __lR61;
                  __fault = 908;
                  __sI3 = 1;
                  __fault = 909;
                  __sR2 = ((Object[])__sR2)[__sI3];
                  __fault = 910;
                  __sR2 = ((java.lang.String)__sR2);
                  __fault = 911;
                  __sR3 = __lR61;
                  __fault = 912;
                  __sI4 = 2;
                  __fault = 913;
                  __sR3 = ((Object[])__sR3)[__sI4];
                  __fault = 914;
                  __sR3 = ((byte[])__sR3);
                  __fault = 915;
                  ((org.apache.commons.lang.builder.ToStringStyle)__sR0).method_bf0e3b30efd5(((java.lang.StringBuffer)__sR1), ((java.lang.String)__sR2), ((byte[])__sR3));
                  __block = 917; continue;
               }
               case 917: { // original instruction 917
                  __fault = 917;
                  __sR0 = __lR45;
                  __fault = 918;
                  __sJ1 = __lJ11;
                  __fault = 919;
                  __sJ2 = 0L;
                  __fault = 920;
                  __sI1 = Long.compare(__sJ1, __sJ2);
                  __fault = 921;
                  __block = (__sI1 <= 0) ? 1666 : 922; continue;
               }
               case 922: { // original instruction 922
                  __fault = 922;
                  __fault = 923;
                  __block = 1645; continue;
               }
               case 925: { // original instruction 925
                  __fault = 925;
                  __sR0 = __lR16;
                  __fault = 926;
                  __sI0 = (__sR0 instanceof char[] ? 1 : 0);
                  __fault = 927;
                  __sR1 = __lR45;
                  __block = 929; continue;
               }
               case 929: { // original instruction 929
                  __fault = 929;
                  __sJ2 = __lJ11;
                  __fault = 930;
                  __sJ3 = 0L;
                  __fault = 931;
                  __sI2 = Long.compare(__sJ2, __sJ3);
                  __fault = 932;
                  __block = (__sI2 < 0) ? 1053 : 933; continue;
               }
               case 933: { // original instruction 933
                  __fault = 933;
                  __fault = 934;
                  __block = (__sI0 == 0) ? 1049 : 935; continue;
               }
               case 935: { // original instruction 935
                  __fault = 935;
                  __sJ0 = __lJ11;
                  __fault = 936;
                  __sJ1 = 0L;
                  __fault = 937;
                  __sI0 = Long.compare(__sJ0, __sJ1);
                  __fault = 938;
                  __block = (__sI0 < 0) ? 1041 : 939; continue;
               }
               case 939: { // original instruction 939
                  __fault = 939;
                  __sI0 = __lI15;
                  __fault = 940;
                  __block = (__sI0 == 0) ? 1003 : 941; continue;
               }
               case 941: { // original instruction 941
                  __fault = 941;
                  __sR0 = __lR0;
                  __fault = 942;
                  __sR1 = __lR14;
                  __fault = 943;
                  __sR2 = __lR13;
                  __fault = 944;
                  __sR3 = __lR16;
                  __fault = 945;
                  __sR3 = ((char[])__sR3);
                  __fault = 946;
                  __sR3 = ((char[])__sR3);
                  __fault = 947;
                  __sJ4 = __lJ31;
                  __fault = 948;
                  __sI5 = 4;
                  __fault = 949;
                  __sR5 = new java.lang.Object[__sI5];
                  __fault = 950;
                  long __shuffle950_4 = __sJ4;
                  Object __shuffle950_5 = __sR5;
                  __sR4 = __shuffle950_5;
                  __sJ5 = __shuffle950_4;
                  __sR6 = __shuffle950_5;

                  __fault = 951;
                  long __shuffle951_5 = __sJ5;
                  Object __shuffle951_6 = __sR6;
                  __sR5 = __shuffle951_6;
                  __sJ6 = __shuffle951_5;
                  __sR7 = __shuffle951_6;

                  __fault = 952;
                  __fault = 953;
                  __sR7 = null; // allocation is completed by its matching constructor below
                  __fault = 954;
                  long __shuffle954_6 = __sJ6;
                  Object __shuffle954_7 = __sR7;
                  __sR6 = __shuffle954_7;
                  __sJ7 = __shuffle954_6;
                  __sR8 = __shuffle954_7;

                  __fault = 955;
                  long __shuffle955_7 = __sJ7;
                  Object __shuffle955_8 = __sR8;
                  __sR7 = __shuffle955_8;
                  __sJ8 = __shuffle955_7;

                  __fault = 956;
                  __fault = 957;
                  Object __constructed957 = new java.lang.Long(__sJ8);
                  __sR6 = __constructed957;
                  __fault = 958;
                  __sI7 = 3;
                  __fault = 959;
                  Object __shuffle959_6 = __sR6;
                  int __shuffle959_7 = __sI7;
                  __sI6 = __shuffle959_7;
                  __sR7 = __shuffle959_6;

                  __fault = 960;
                  ((Object[])__sR5)[__sI6] = __sR7;
                  __fault = 961;
                  Object __shuffle961_3 = __sR3;
                  Object __shuffle961_4 = __sR4;
                  __sR3 = __shuffle961_4;
                  __sR4 = __shuffle961_3;
                  __sR5 = __shuffle961_4;

                  __fault = 962;
                  Object __shuffle962_4 = __sR4;

                  __sR4 = __sR5;
                  __sR5 = __shuffle962_4;

                  __fault = 963;
                  __sI6 = 2;
                  __fault = 964;
                  Object __shuffle964_5 = __sR5;
                  int __shuffle964_6 = __sI6;
                  __sI5 = __shuffle964_6;
                  __sR6 = __shuffle964_5;

                  __fault = 965;
                  ((Object[])__sR4)[__sI5] = __sR6;
                  __fault = 966;
                  Object __shuffle966_2 = __sR2;
                  Object __shuffle966_3 = __sR3;
                  __sR2 = __shuffle966_3;
                  __sR3 = __shuffle966_2;
                  __sR4 = __shuffle966_3;

                  __fault = 967;
                  Object __shuffle967_3 = __sR3;

                  __sR3 = __sR4;
                  __sR4 = __shuffle967_3;

                  __fault = 968;
                  __sI5 = 1;
                  __fault = 969;
                  Object __shuffle969_4 = __sR4;
                  int __shuffle969_5 = __sI5;
                  __sI4 = __shuffle969_5;
                  __sR5 = __shuffle969_4;

                  __fault = 970;
                  ((Object[])__sR3)[__sI4] = __sR5;
                  __fault = 971;
                  Object __shuffle971_1 = __sR1;
                  Object __shuffle971_2 = __sR2;
                  __sR1 = __shuffle971_2;
                  __sR2 = __shuffle971_1;
                  __sR3 = __shuffle971_2;

                  __fault = 972;
                  Object __shuffle972_2 = __sR2;

                  __sR2 = __sR3;
                  __sR3 = __shuffle972_2;

                  __fault = 973;
                  __sI4 = 0;
                  __fault = 974;
                  Object __shuffle974_3 = __sR3;
                  int __shuffle974_4 = __sI4;
                  __sI3 = __shuffle974_4;
                  __sR4 = __shuffle974_3;

                  __fault = 975;
                  ((Object[])__sR2)[__sI3] = __sR4;
                  __fault = 976;
                  __lR62 = __sR1;
                  __fault = 977;
                  __sR1 = __lR62;
                  __fault = 978;
                  __sI2 = 0;
                  __fault = 979;
                  __sR1 = ((Object[])__sR1)[__sI2];
                  __fault = 980;
                  __sR1 = ((java.lang.StringBuffer)__sR1);
                  __fault = 981;
                  __sR2 = __lR62;
                  __fault = 982;
                  __sI3 = 1;
                  __fault = 983;
                  __sR2 = ((Object[])__sR2)[__sI3];
                  __fault = 984;
                  __sR2 = ((java.lang.String)__sR2);
                  __fault = 985;
                  __sR3 = __lR62;
                  __fault = 986;
                  __sI4 = 2;
                  __fault = 987;
                  __sR3 = ((Object[])__sR3)[__sI4];
                  __fault = 988;
                  __sR3 = ((char[])__sR3);
                  __fault = 989;
                  __sR4 = __lR62;
                  __fault = 990;
                  __sI5 = 3;
                  __fault = 991;
                  __sR4 = ((Object[])__sR4)[__sI5];
                  __fault = 992;
                  __sR4 = ((java.lang.Long)__sR4);
                  __fault = 993;
                  __sJ4 = ((java.lang.Long)__sR4).longValue();
                  __fault = 994;
                  ((org.apache.commons.lang.builder.ToStringStyle)__sR0).method_46f60eca5c74(((java.lang.StringBuffer)__sR1), ((java.lang.String)__sR2), ((char[])__sR3), __sJ4);
                  __fault = 995;
                  __sR0 = __lR45;
                  __fault = 996;
                  __sJ1 = __lJ11;
                  __fault = 997;
                  __sJ2 = 0L;
                  __fault = 998;
                  __sI1 = Long.compare(__sJ1, __sJ2);
                  __fault = 999;
                  __block = (__sI1 <= 0) ? 1666 : 1000; continue;
               }
               case 1000: { // original instruction 1000
                  __fault = 1000;
                  __fault = 1001;
                  __block = 1645; continue;
               }
               case 1003: { // original instruction 1003
                  __fault = 1003;
                  __sR0 = __lR0;
                  __fault = 1004;
                  __sR1 = __lR14;
                  __fault = 1005;
                  __sR2 = __lR13;
                  __fault = 1006;
                  __sR3 = __lR16;
                  __fault = 1007;
                  __sR3 = ((char[])__sR3);
                  __fault = 1008;
                  __sR3 = ((char[])__sR3);
                  __fault = 1009;
                  __sI4 = 3;
                  __fault = 1010;
                  __sR4 = new java.lang.Object[__sI4];
                  __fault = 1011;
                  Object __shuffle1011_3 = __sR3;
                  Object __shuffle1011_4 = __sR4;
                  __sR3 = __shuffle1011_4;
                  __sR4 = __shuffle1011_3;
                  __sR5 = __shuffle1011_4;

                  __fault = 1012;
                  Object __shuffle1012_4 = __sR4;

                  __sR4 = __sR5;
                  __sR5 = __shuffle1012_4;

                  __fault = 1013;
                  __sI6 = 2;
                  __fault = 1014;
                  Object __shuffle1014_5 = __sR5;
                  int __shuffle1014_6 = __sI6;
                  __sI5 = __shuffle1014_6;
                  __sR6 = __shuffle1014_5;

                  __fault = 1015;
                  ((Object[])__sR4)[__sI5] = __sR6;
                  __fault = 1016;
                  Object __shuffle1016_2 = __sR2;
                  Object __shuffle1016_3 = __sR3;
                  __sR2 = __shuffle1016_3;
                  __sR3 = __shuffle1016_2;
                  __sR4 = __shuffle1016_3;

                  __fault = 1017;
                  Object __shuffle1017_3 = __sR3;

                  __sR3 = __sR4;
                  __sR4 = __shuffle1017_3;

                  __fault = 1018;
                  __sI5 = 1;
                  __fault = 1019;
                  Object __shuffle1019_4 = __sR4;
                  int __shuffle1019_5 = __sI5;
                  __sI4 = __shuffle1019_5;
                  __sR5 = __shuffle1019_4;

                  __fault = 1020;
                  ((Object[])__sR3)[__sI4] = __sR5;
                  __fault = 1021;
                  Object __shuffle1021_1 = __sR1;
                  Object __shuffle1021_2 = __sR2;
                  __sR1 = __shuffle1021_2;
                  __sR2 = __shuffle1021_1;
                  __sR3 = __shuffle1021_2;

                  __fault = 1022;
                  Object __shuffle1022_2 = __sR2;

                  __sR2 = __sR3;
                  __sR3 = __shuffle1022_2;

                  __fault = 1023;
                  __sI4 = 0;
                  __fault = 1024;
                  Object __shuffle1024_3 = __sR3;
                  int __shuffle1024_4 = __sI4;
                  __sI3 = __shuffle1024_4;
                  __sR4 = __shuffle1024_3;

                  __fault = 1025;
                  ((Object[])__sR2)[__sI3] = __sR4;
                  __fault = 1026;
                  __lR63 = __sR1;
                  __fault = 1027;
                  __sR1 = __lR63;
                  __fault = 1028;
                  __sI2 = 0;
                  __fault = 1029;
                  __sR1 = ((Object[])__sR1)[__sI2];
                  __fault = 1030;
                  __sR1 = ((java.lang.StringBuffer)__sR1);
                  __fault = 1031;
                  __sR2 = __lR63;
                  __fault = 1032;
                  __sI3 = 1;
                  __fault = 1033;
                  __sR2 = ((Object[])__sR2)[__sI3];
                  __fault = 1034;
                  __sR2 = ((java.lang.String)__sR2);
                  __fault = 1035;
                  __sR3 = __lR63;
                  __fault = 1036;
                  __sI4 = 2;
                  __fault = 1037;
                  __sR3 = ((Object[])__sR3)[__sI4];
                  __fault = 1038;
                  __sR3 = ((char[])__sR3);
                  __fault = 1039;
                  ((org.apache.commons.lang.builder.ToStringStyle)__sR0).method_e17e067ec85b(((java.lang.StringBuffer)__sR1), ((java.lang.String)__sR2), ((char[])__sR3));
                  __block = 1041; continue;
               }
               case 1041: { // original instruction 1041
                  __fault = 1041;
                  __sR0 = __lR45;
                  __fault = 1042;
                  __sJ1 = __lJ11;
                  __fault = 1043;
                  __sJ2 = 0L;
                  __fault = 1044;
                  __sI1 = Long.compare(__sJ1, __sJ2);
                  __fault = 1045;
                  __block = (__sI1 <= 0) ? 1666 : 1046; continue;
               }
               case 1046: { // original instruction 1046
                  __fault = 1046;
                  __fault = 1047;
                  __block = 1645; continue;
               }
               case 1049: { // original instruction 1049
                  __fault = 1049;
                  __sR0 = __lR16;
                  __fault = 1050;
                  __sI0 = (__sR0 instanceof double[] ? 1 : 0);
                  __fault = 1051;
                  __sR1 = __lR45;
                  __block = 1053; continue;
               }
               case 1053: { // original instruction 1053
                  __fault = 1053;
                  __sJ2 = __lJ11;
                  __fault = 1054;
                  __sJ3 = 0L;
                  __fault = 1055;
                  __sI2 = Long.compare(__sJ2, __sJ3);
                  __fault = 1056;
                  __block = (__sI2 <= 0) ? 1177 : 1057; continue;
               }
               case 1057: { // original instruction 1057
                  __fault = 1057;
                  __fault = 1058;
                  __block = (__sI0 == 0) ? 1173 : 1059; continue;
               }
               case 1059: { // original instruction 1059
                  __fault = 1059;
                  __sJ0 = __lJ11;
                  __fault = 1060;
                  __sJ1 = 0L;
                  __fault = 1061;
                  __sI0 = Long.compare(__sJ0, __sJ1);
                  __fault = 1062;
                  __block = (__sI0 <= 0) ? 1165 : 1063; continue;
               }
               case 1063: { // original instruction 1063
                  __fault = 1063;
                  __sI0 = __lI15;
                  __fault = 1064;
                  __block = (__sI0 == 0) ? 1127 : 1065; continue;
               }
               case 1065: { // original instruction 1065
                  __fault = 1065;
                  __sR0 = __lR0;
                  __fault = 1066;
                  __sR1 = __lR14;
                  __fault = 1067;
                  __sR2 = __lR13;
                  __fault = 1068;
                  __sR3 = __lR16;
                  __fault = 1069;
                  __sR3 = ((double[])__sR3);
                  __fault = 1070;
                  __sR3 = ((double[])__sR3);
                  __fault = 1071;
                  __sJ4 = __lJ37;
                  __fault = 1072;
                  __sI5 = 4;
                  __fault = 1073;
                  __sR5 = new java.lang.Object[__sI5];
                  __fault = 1074;
                  long __shuffle1074_4 = __sJ4;
                  Object __shuffle1074_5 = __sR5;
                  __sR4 = __shuffle1074_5;
                  __sJ5 = __shuffle1074_4;
                  __sR6 = __shuffle1074_5;

                  __fault = 1075;
                  long __shuffle1075_5 = __sJ5;
                  Object __shuffle1075_6 = __sR6;
                  __sR5 = __shuffle1075_6;
                  __sJ6 = __shuffle1075_5;
                  __sR7 = __shuffle1075_6;

                  __fault = 1076;
                  __fault = 1077;
                  __sR7 = null; // allocation is completed by its matching constructor below
                  __fault = 1078;
                  long __shuffle1078_6 = __sJ6;
                  Object __shuffle1078_7 = __sR7;
                  __sR6 = __shuffle1078_7;
                  __sJ7 = __shuffle1078_6;
                  __sR8 = __shuffle1078_7;

                  __fault = 1079;
                  long __shuffle1079_7 = __sJ7;
                  Object __shuffle1079_8 = __sR8;
                  __sR7 = __shuffle1079_8;
                  __sJ8 = __shuffle1079_7;

                  __fault = 1080;
                  __fault = 1081;
                  Object __constructed1081 = new java.lang.Long(__sJ8);
                  __sR6 = __constructed1081;
                  __fault = 1082;
                  __sI7 = 3;
                  __fault = 1083;
                  Object __shuffle1083_6 = __sR6;
                  int __shuffle1083_7 = __sI7;
                  __sI6 = __shuffle1083_7;
                  __sR7 = __shuffle1083_6;

                  __fault = 1084;
                  ((Object[])__sR5)[__sI6] = __sR7;
                  __fault = 1085;
                  Object __shuffle1085_3 = __sR3;
                  Object __shuffle1085_4 = __sR4;
                  __sR3 = __shuffle1085_4;
                  __sR4 = __shuffle1085_3;
                  __sR5 = __shuffle1085_4;

                  __fault = 1086;
                  Object __shuffle1086_4 = __sR4;

                  __sR4 = __sR5;
                  __sR5 = __shuffle1086_4;

                  __fault = 1087;
                  __sI6 = 2;
                  __fault = 1088;
                  Object __shuffle1088_5 = __sR5;
                  int __shuffle1088_6 = __sI6;
                  __sI5 = __shuffle1088_6;
                  __sR6 = __shuffle1088_5;

                  __fault = 1089;
                  ((Object[])__sR4)[__sI5] = __sR6;
                  __fault = 1090;
                  Object __shuffle1090_2 = __sR2;
                  Object __shuffle1090_3 = __sR3;
                  __sR2 = __shuffle1090_3;
                  __sR3 = __shuffle1090_2;
                  __sR4 = __shuffle1090_3;

                  __fault = 1091;
                  Object __shuffle1091_3 = __sR3;

                  __sR3 = __sR4;
                  __sR4 = __shuffle1091_3;

                  __fault = 1092;
                  __sI5 = 1;
                  __fault = 1093;
                  Object __shuffle1093_4 = __sR4;
                  int __shuffle1093_5 = __sI5;
                  __sI4 = __shuffle1093_5;
                  __sR5 = __shuffle1093_4;

                  __fault = 1094;
                  ((Object[])__sR3)[__sI4] = __sR5;
                  __fault = 1095;
                  Object __shuffle1095_1 = __sR1;
                  Object __shuffle1095_2 = __sR2;
                  __sR1 = __shuffle1095_2;
                  __sR2 = __shuffle1095_1;
                  __sR3 = __shuffle1095_2;

                  __fault = 1096;
                  Object __shuffle1096_2 = __sR2;

                  __sR2 = __sR3;
                  __sR3 = __shuffle1096_2;

                  __fault = 1097;
                  __sI4 = 0;
                  __fault = 1098;
                  Object __shuffle1098_3 = __sR3;
                  int __shuffle1098_4 = __sI4;
                  __sI3 = __shuffle1098_4;
                  __sR4 = __shuffle1098_3;

                  __fault = 1099;
                  ((Object[])__sR2)[__sI3] = __sR4;
                  __fault = 1100;
                  __lR64 = __sR1;
                  __fault = 1101;
                  __sR1 = __lR64;
                  __fault = 1102;
                  __sI2 = 0;
                  __fault = 1103;
                  __sR1 = ((Object[])__sR1)[__sI2];
                  __fault = 1104;
                  __sR1 = ((java.lang.StringBuffer)__sR1);
                  __fault = 1105;
                  __sR2 = __lR64;
                  __fault = 1106;
                  __sI3 = 1;
                  __fault = 1107;
                  __sR2 = ((Object[])__sR2)[__sI3];
                  __fault = 1108;
                  __sR2 = ((java.lang.String)__sR2);
                  __fault = 1109;
                  __sR3 = __lR64;
                  __fault = 1110;
                  __sI4 = 2;
                  __fault = 1111;
                  __sR3 = ((Object[])__sR3)[__sI4];
                  __fault = 1112;
                  __sR3 = ((double[])__sR3);
                  __fault = 1113;
                  __sR4 = __lR64;
                  __fault = 1114;
                  __sI5 = 3;
                  __fault = 1115;
                  __sR4 = ((Object[])__sR4)[__sI5];
                  __fault = 1116;
                  __sR4 = ((java.lang.Long)__sR4);
                  __fault = 1117;
                  __sJ4 = ((java.lang.Long)__sR4).longValue();
                  __fault = 1118;
                  ((org.apache.commons.lang.builder.ToStringStyle)__sR0).method_a02858cd9f97(((java.lang.StringBuffer)__sR1), ((java.lang.String)__sR2), ((double[])__sR3), __sJ4);
                  __fault = 1119;
                  __sR0 = __lR45;
                  __fault = 1120;
                  __sJ1 = __lJ11;
                  __fault = 1121;
                  __sJ2 = 0L;
                  __fault = 1122;
                  __sI1 = Long.compare(__sJ1, __sJ2);
                  __fault = 1123;
                  __block = (__sI1 <= 0) ? 1666 : 1124; continue;
               }
               case 1124: { // original instruction 1124
                  __fault = 1124;
                  __fault = 1125;
                  __block = 1645; continue;
               }
               case 1127: { // original instruction 1127
                  __fault = 1127;
                  __sR0 = __lR0;
                  __fault = 1128;
                  __sR1 = __lR14;
                  __fault = 1129;
                  __sR2 = __lR13;
                  __fault = 1130;
                  __sR3 = __lR16;
                  __fault = 1131;
                  __sR3 = ((double[])__sR3);
                  __fault = 1132;
                  __sR3 = ((double[])__sR3);
                  __fault = 1133;
                  __sI4 = 3;
                  __fault = 1134;
                  __sR4 = new java.lang.Object[__sI4];
                  __fault = 1135;
                  Object __shuffle1135_3 = __sR3;
                  Object __shuffle1135_4 = __sR4;
                  __sR3 = __shuffle1135_4;
                  __sR4 = __shuffle1135_3;
                  __sR5 = __shuffle1135_4;

                  __fault = 1136;
                  Object __shuffle1136_4 = __sR4;

                  __sR4 = __sR5;
                  __sR5 = __shuffle1136_4;

                  __fault = 1137;
                  __sI6 = 2;
                  __fault = 1138;
                  Object __shuffle1138_5 = __sR5;
                  int __shuffle1138_6 = __sI6;
                  __sI5 = __shuffle1138_6;
                  __sR6 = __shuffle1138_5;

                  __fault = 1139;
                  ((Object[])__sR4)[__sI5] = __sR6;
                  __fault = 1140;
                  Object __shuffle1140_2 = __sR2;
                  Object __shuffle1140_3 = __sR3;
                  __sR2 = __shuffle1140_3;
                  __sR3 = __shuffle1140_2;
                  __sR4 = __shuffle1140_3;

                  __fault = 1141;
                  Object __shuffle1141_3 = __sR3;

                  __sR3 = __sR4;
                  __sR4 = __shuffle1141_3;

                  __fault = 1142;
                  __sI5 = 1;
                  __fault = 1143;
                  Object __shuffle1143_4 = __sR4;
                  int __shuffle1143_5 = __sI5;
                  __sI4 = __shuffle1143_5;
                  __sR5 = __shuffle1143_4;

                  __fault = 1144;
                  ((Object[])__sR3)[__sI4] = __sR5;
                  __fault = 1145;
                  Object __shuffle1145_1 = __sR1;
                  Object __shuffle1145_2 = __sR2;
                  __sR1 = __shuffle1145_2;
                  __sR2 = __shuffle1145_1;
                  __sR3 = __shuffle1145_2;

                  __fault = 1146;
                  Object __shuffle1146_2 = __sR2;

                  __sR2 = __sR3;
                  __sR3 = __shuffle1146_2;

                  __fault = 1147;
                  __sI4 = 0;
                  __fault = 1148;
                  Object __shuffle1148_3 = __sR3;
                  int __shuffle1148_4 = __sI4;
                  __sI3 = __shuffle1148_4;
                  __sR4 = __shuffle1148_3;

                  __fault = 1149;
                  ((Object[])__sR2)[__sI3] = __sR4;
                  __fault = 1150;
                  __lR65 = __sR1;
                  __fault = 1151;
                  __sR1 = __lR65;
                  __fault = 1152;
                  __sI2 = 0;
                  __fault = 1153;
                  __sR1 = ((Object[])__sR1)[__sI2];
                  __fault = 1154;
                  __sR1 = ((java.lang.StringBuffer)__sR1);
                  __fault = 1155;
                  __sR2 = __lR65;
                  __fault = 1156;
                  __sI3 = 1;
                  __fault = 1157;
                  __sR2 = ((Object[])__sR2)[__sI3];
                  __fault = 1158;
                  __sR2 = ((java.lang.String)__sR2);
                  __fault = 1159;
                  __sR3 = __lR65;
                  __fault = 1160;
                  __sI4 = 2;
                  __fault = 1161;
                  __sR3 = ((Object[])__sR3)[__sI4];
                  __fault = 1162;
                  __sR3 = ((double[])__sR3);
                  __fault = 1163;
                  ((org.apache.commons.lang.builder.ToStringStyle)__sR0).method_a3d397ef3c34(((java.lang.StringBuffer)__sR1), ((java.lang.String)__sR2), ((double[])__sR3));
                  __block = 1165; continue;
               }
               case 1165: { // original instruction 1165
                  __fault = 1165;
                  __sR0 = __lR45;
                  __fault = 1166;
                  __sJ1 = __lJ11;
                  __fault = 1167;
                  __sJ2 = 0L;
                  __fault = 1168;
                  __sI1 = Long.compare(__sJ1, __sJ2);
                  __fault = 1169;
                  __block = (__sI1 <= 0) ? 1666 : 1170; continue;
               }
               case 1170: { // original instruction 1170
                  __fault = 1170;
                  __fault = 1171;
                  __block = 1645; continue;
               }
               case 1173: { // original instruction 1173
                  __fault = 1173;
                  __sR0 = __lR16;
                  __fault = 1174;
                  __sI0 = (__sR0 instanceof float[] ? 1 : 0);
                  __fault = 1175;
                  __sR1 = __lR45;
                  __block = 1177; continue;
               }
               case 1177: { // original instruction 1177
                  __fault = 1177;
                  __sJ2 = __lJ11;
                  __fault = 1178;
                  __sJ3 = 0L;
                  __fault = 1179;
                  __sI2 = Long.compare(__sJ2, __sJ3);
                  __fault = 1180;
                  __block = (__sI2 < 0) ? 1301 : 1181; continue;
               }
               case 1181: { // original instruction 1181
                  __fault = 1181;
                  __fault = 1182;
                  __block = (__sI0 == 0) ? 1297 : 1183; continue;
               }
               case 1183: { // original instruction 1183
                  __fault = 1183;
                  __sJ0 = __lJ11;
                  __fault = 1184;
                  __sJ1 = 0L;
                  __fault = 1185;
                  __sI0 = Long.compare(__sJ0, __sJ1);
                  __fault = 1186;
                  __block = (__sI0 < 0) ? 1289 : 1187; continue;
               }
               case 1187: { // original instruction 1187
                  __fault = 1187;
                  __sI0 = __lI15;
                  __fault = 1188;
                  __block = (__sI0 == 0) ? 1251 : 1189; continue;
               }
               case 1189: { // original instruction 1189
                  __fault = 1189;
                  __sR0 = __lR0;
                  __fault = 1190;
                  __sR1 = __lR14;
                  __fault = 1191;
                  __sJ2 = __lJ21;
                  __fault = 1192;
                  __sR3 = __lR13;
                  __fault = 1193;
                  __sR4 = __lR16;
                  __fault = 1194;
                  __sR4 = ((float[])__sR4);
                  __fault = 1195;
                  __sR4 = ((float[])__sR4);
                  __fault = 1196;
                  __sI5 = 4;
                  __fault = 1197;
                  __sR5 = new java.lang.Object[__sI5];
                  __fault = 1198;
                  Object __shuffle1198_4 = __sR4;
                  Object __shuffle1198_5 = __sR5;
                  __sR4 = __shuffle1198_5;
                  __sR5 = __shuffle1198_4;
                  __sR6 = __shuffle1198_5;

                  __fault = 1199;
                  Object __shuffle1199_5 = __sR5;

                  __sR5 = __sR6;
                  __sR6 = __shuffle1199_5;

                  __fault = 1200;
                  __sI7 = 3;
                  __fault = 1201;
                  Object __shuffle1201_6 = __sR6;
                  int __shuffle1201_7 = __sI7;
                  __sI6 = __shuffle1201_7;
                  __sR7 = __shuffle1201_6;

                  __fault = 1202;
                  ((Object[])__sR5)[__sI6] = __sR7;
                  __fault = 1203;
                  Object __shuffle1203_3 = __sR3;
                  Object __shuffle1203_4 = __sR4;
                  __sR3 = __shuffle1203_4;
                  __sR4 = __shuffle1203_3;
                  __sR5 = __shuffle1203_4;

                  __fault = 1204;
                  Object __shuffle1204_4 = __sR4;

                  __sR4 = __sR5;
                  __sR5 = __shuffle1204_4;

                  __fault = 1205;
                  __sI6 = 2;
                  __fault = 1206;
                  Object __shuffle1206_5 = __sR5;
                  int __shuffle1206_6 = __sI6;
                  __sI5 = __shuffle1206_6;
                  __sR6 = __shuffle1206_5;

                  __fault = 1207;
                  ((Object[])__sR4)[__sI5] = __sR6;
                  __fault = 1208;
                  long __shuffle1208_2 = __sJ2;
                  Object __shuffle1208_3 = __sR3;
                  __sR2 = __shuffle1208_3;
                  __sJ3 = __shuffle1208_2;
                  __sR4 = __shuffle1208_3;

                  __fault = 1209;
                  long __shuffle1209_3 = __sJ3;
                  Object __shuffle1209_4 = __sR4;
                  __sR3 = __shuffle1209_4;
                  __sJ4 = __shuffle1209_3;
                  __sR5 = __shuffle1209_4;

                  __fault = 1210;
                  __fault = 1211;
                  __sR5 = null; // allocation is completed by its matching constructor below
                  __fault = 1212;
                  long __shuffle1212_4 = __sJ4;
                  Object __shuffle1212_5 = __sR5;
                  __sR4 = __shuffle1212_5;
                  __sJ5 = __shuffle1212_4;
                  __sR6 = __shuffle1212_5;

                  __fault = 1213;
                  long __shuffle1213_5 = __sJ5;
                  Object __shuffle1213_6 = __sR6;
                  __sR5 = __shuffle1213_6;
                  __sJ6 = __shuffle1213_5;
                  __sR7 = __shuffle1213_6;

                  __fault = 1214;
                  __fault = 1215;
                  Object __constructed1215 = new java.lang.Long(__sJ6);
                  __sR4 = __constructed1215;
                  __fault = 1216;
                  __sI5 = 1;
                  __fault = 1217;
                  Object __shuffle1217_4 = __sR4;
                  int __shuffle1217_5 = __sI5;
                  __sI4 = __shuffle1217_5;
                  __sR5 = __shuffle1217_4;

                  __fault = 1218;
                  ((Object[])__sR3)[__sI4] = __sR5;
                  __fault = 1219;
                  Object __shuffle1219_1 = __sR1;
                  Object __shuffle1219_2 = __sR2;
                  __sR1 = __shuffle1219_2;
                  __sR2 = __shuffle1219_1;
                  __sR3 = __shuffle1219_2;

                  __fault = 1220;
                  Object __shuffle1220_2 = __sR2;

                  __sR2 = __sR3;
                  __sR3 = __shuffle1220_2;

                  __fault = 1221;
                  __sI4 = 0;
                  __fault = 1222;
                  Object __shuffle1222_3 = __sR3;
                  int __shuffle1222_4 = __sI4;
                  __sI3 = __shuffle1222_4;
                  __sR4 = __shuffle1222_3;

                  __fault = 1223;
                  ((Object[])__sR2)[__sI3] = __sR4;
                  __fault = 1224;
                  __lR66 = __sR1;
                  __fault = 1225;
                  __sR1 = __lR66;
                  __fault = 1226;
                  __sI2 = 0;
                  __fault = 1227;
                  __sR1 = ((Object[])__sR1)[__sI2];
                  __fault = 1228;
                  __sR1 = ((java.lang.StringBuffer)__sR1);
                  __fault = 1229;
                  __sR2 = __lR66;
                  __fault = 1230;
                  __sI3 = 1;
                  __fault = 1231;
                  __sR2 = ((Object[])__sR2)[__sI3];
                  __fault = 1232;
                  __sR2 = ((java.lang.Long)__sR2);
                  __fault = 1233;
                  __sJ2 = ((java.lang.Long)__sR2).longValue();
                  __fault = 1234;
                  __sR3 = __lR66;
                  __fault = 1235;
                  __sI4 = 2;
                  __fault = 1236;
                  __sR3 = ((Object[])__sR3)[__sI4];
                  __fault = 1237;
                  __sR3 = ((java.lang.String)__sR3);
                  __fault = 1238;
                  __sR4 = __lR66;
                  __fault = 1239;
                  __sI5 = 3;
                  __fault = 1240;
                  __sR4 = ((Object[])__sR4)[__sI5];
                  __fault = 1241;
                  __sR4 = ((float[])__sR4);
                  __fault = 1242;
                  ((org.apache.commons.lang.builder.ToStringStyle)__sR0).method_b012e15fe050(((java.lang.StringBuffer)__sR1), __sJ2, ((java.lang.String)__sR3), ((float[])__sR4));
                  __fault = 1243;
                  __sR0 = __lR45;
                  __fault = 1244;
                  __sJ1 = __lJ11;
                  __fault = 1245;
                  __sJ2 = 0L;
                  __fault = 1246;
                  __sI1 = Long.compare(__sJ1, __sJ2);
                  __fault = 1247;
                  __block = (__sI1 <= 0) ? 1666 : 1248; continue;
               }
               case 1248: { // original instruction 1248
                  __fault = 1248;
                  __fault = 1249;
                  __block = 1645; continue;
               }
               case 1251: { // original instruction 1251
                  __fault = 1251;
                  __sR0 = __lR0;
                  __fault = 1252;
                  __sR1 = __lR14;
                  __fault = 1253;
                  __sR2 = __lR13;
                  __fault = 1254;
                  __sR3 = __lR16;
                  __fault = 1255;
                  __sR3 = ((float[])__sR3);
                  __fault = 1256;
                  __sR3 = ((float[])__sR3);
                  __fault = 1257;
                  __sI4 = 3;
                  __fault = 1258;
                  __sR4 = new java.lang.Object[__sI4];
                  __fault = 1259;
                  Object __shuffle1259_3 = __sR3;
                  Object __shuffle1259_4 = __sR4;
                  __sR3 = __shuffle1259_4;
                  __sR4 = __shuffle1259_3;
                  __sR5 = __shuffle1259_4;

                  __fault = 1260;
                  Object __shuffle1260_4 = __sR4;

                  __sR4 = __sR5;
                  __sR5 = __shuffle1260_4;

                  __fault = 1261;
                  __sI6 = 2;
                  __fault = 1262;
                  Object __shuffle1262_5 = __sR5;
                  int __shuffle1262_6 = __sI6;
                  __sI5 = __shuffle1262_6;
                  __sR6 = __shuffle1262_5;

                  __fault = 1263;
                  ((Object[])__sR4)[__sI5] = __sR6;
                  __fault = 1264;
                  Object __shuffle1264_2 = __sR2;
                  Object __shuffle1264_3 = __sR3;
                  __sR2 = __shuffle1264_3;
                  __sR3 = __shuffle1264_2;
                  __sR4 = __shuffle1264_3;

                  __fault = 1265;
                  Object __shuffle1265_3 = __sR3;

                  __sR3 = __sR4;
                  __sR4 = __shuffle1265_3;

                  __fault = 1266;
                  __sI5 = 1;
                  __fault = 1267;
                  Object __shuffle1267_4 = __sR4;
                  int __shuffle1267_5 = __sI5;
                  __sI4 = __shuffle1267_5;
                  __sR5 = __shuffle1267_4;

                  __fault = 1268;
                  ((Object[])__sR3)[__sI4] = __sR5;
                  __fault = 1269;
                  Object __shuffle1269_1 = __sR1;
                  Object __shuffle1269_2 = __sR2;
                  __sR1 = __shuffle1269_2;
                  __sR2 = __shuffle1269_1;
                  __sR3 = __shuffle1269_2;

                  __fault = 1270;
                  Object __shuffle1270_2 = __sR2;

                  __sR2 = __sR3;
                  __sR3 = __shuffle1270_2;

                  __fault = 1271;
                  __sI4 = 0;
                  __fault = 1272;
                  Object __shuffle1272_3 = __sR3;
                  int __shuffle1272_4 = __sI4;
                  __sI3 = __shuffle1272_4;
                  __sR4 = __shuffle1272_3;

                  __fault = 1273;
                  ((Object[])__sR2)[__sI3] = __sR4;
                  __fault = 1274;
                  __lR67 = __sR1;
                  __fault = 1275;
                  __sR1 = __lR67;
                  __fault = 1276;
                  __sI2 = 0;
                  __fault = 1277;
                  __sR1 = ((Object[])__sR1)[__sI2];
                  __fault = 1278;
                  __sR1 = ((java.lang.StringBuffer)__sR1);
                  __fault = 1279;
                  __sR2 = __lR67;
                  __fault = 1280;
                  __sI3 = 1;
                  __fault = 1281;
                  __sR2 = ((Object[])__sR2)[__sI3];
                  __fault = 1282;
                  __sR2 = ((java.lang.String)__sR2);
                  __fault = 1283;
                  __sR3 = __lR67;
                  __fault = 1284;
                  __sI4 = 2;
                  __fault = 1285;
                  __sR3 = ((Object[])__sR3)[__sI4];
                  __fault = 1286;
                  __sR3 = ((float[])__sR3);
                  __fault = 1287;
                  ((org.apache.commons.lang.builder.ToStringStyle)__sR0).method_aa1ca376e087(((java.lang.StringBuffer)__sR1), ((java.lang.String)__sR2), ((float[])__sR3));
                  __block = 1289; continue;
               }
               case 1289: { // original instruction 1289
                  __fault = 1289;
                  __sR0 = __lR45;
                  __fault = 1290;
                  __sJ1 = __lJ11;
                  __fault = 1291;
                  __sJ2 = 0L;
                  __fault = 1292;
                  __sI1 = Long.compare(__sJ1, __sJ2);
                  __fault = 1293;
                  __block = (__sI1 <= 0) ? 1666 : 1294; continue;
               }
               case 1294: { // original instruction 1294
                  __fault = 1294;
                  __fault = 1295;
                  __block = 1645; continue;
               }
               case 1297: { // original instruction 1297
                  __fault = 1297;
                  __sR0 = __lR16;
                  __fault = 1298;
                  __sI0 = (__sR0 instanceof boolean[] ? 1 : 0);
                  __fault = 1299;
                  __sR1 = __lR45;
                  __block = 1301; continue;
               }
               case 1301: { // original instruction 1301
                  __fault = 1301;
                  __sJ2 = __lJ11;
                  __fault = 1302;
                  __sJ3 = 0L;
                  __fault = 1303;
                  __sI2 = Long.compare(__sJ2, __sJ3);
                  __fault = 1304;
                  __block = (__sI2 < 0) ? 1430 : 1305; continue;
               }
               case 1305: { // original instruction 1305
                  __fault = 1305;
                  __fault = 1306;
                  __block = (__sI0 == 0) ? 1421 : 1307; continue;
               }
               case 1307: { // original instruction 1307
                  __fault = 1307;
                  __sJ0 = __lJ11;
                  __fault = 1308;
                  __sJ1 = 0L;
                  __fault = 1309;
                  __sI0 = Long.compare(__sJ0, __sJ1);
                  __fault = 1310;
                  __block = (__sI0 <= 0) ? 1413 : 1311; continue;
               }
               case 1311: { // original instruction 1311
                  __fault = 1311;
                  __sI0 = __lI15;
                  __fault = 1312;
                  __block = (__sI0 == 0) ? 1375 : 1313; continue;
               }
               case 1313: { // original instruction 1313
                  __fault = 1313;
                  __sR0 = __lR0;
                  __fault = 1314;
                  __sR1 = __lR14;
                  __fault = 1315;
                  __sJ2 = __lJ43;
                  __fault = 1316;
                  __sR3 = __lR13;
                  __fault = 1317;
                  __sR4 = __lR16;
                  __fault = 1318;
                  __sR4 = ((boolean[])__sR4);
                  __fault = 1319;
                  __sR4 = ((boolean[])__sR4);
                  __fault = 1320;
                  __sI5 = 4;
                  __fault = 1321;
                  __sR5 = new java.lang.Object[__sI5];
                  __fault = 1322;
                  Object __shuffle1322_4 = __sR4;
                  Object __shuffle1322_5 = __sR5;
                  __sR4 = __shuffle1322_5;
                  __sR5 = __shuffle1322_4;
                  __sR6 = __shuffle1322_5;

                  __fault = 1323;
                  Object __shuffle1323_5 = __sR5;

                  __sR5 = __sR6;
                  __sR6 = __shuffle1323_5;

                  __fault = 1324;
                  __sI7 = 3;
                  __fault = 1325;
                  Object __shuffle1325_6 = __sR6;
                  int __shuffle1325_7 = __sI7;
                  __sI6 = __shuffle1325_7;
                  __sR7 = __shuffle1325_6;

                  __fault = 1326;
                  ((Object[])__sR5)[__sI6] = __sR7;
                  __fault = 1327;
                  Object __shuffle1327_3 = __sR3;
                  Object __shuffle1327_4 = __sR4;
                  __sR3 = __shuffle1327_4;
                  __sR4 = __shuffle1327_3;
                  __sR5 = __shuffle1327_4;

                  __fault = 1328;
                  Object __shuffle1328_4 = __sR4;

                  __sR4 = __sR5;
                  __sR5 = __shuffle1328_4;

                  __fault = 1329;
                  __sI6 = 2;
                  __fault = 1330;
                  Object __shuffle1330_5 = __sR5;
                  int __shuffle1330_6 = __sI6;
                  __sI5 = __shuffle1330_6;
                  __sR6 = __shuffle1330_5;

                  __fault = 1331;
                  ((Object[])__sR4)[__sI5] = __sR6;
                  __fault = 1332;
                  long __shuffle1332_2 = __sJ2;
                  Object __shuffle1332_3 = __sR3;
                  __sR2 = __shuffle1332_3;
                  __sJ3 = __shuffle1332_2;
                  __sR4 = __shuffle1332_3;

                  __fault = 1333;
                  long __shuffle1333_3 = __sJ3;
                  Object __shuffle1333_4 = __sR4;
                  __sR3 = __shuffle1333_4;
                  __sJ4 = __shuffle1333_3;
                  __sR5 = __shuffle1333_4;

                  __fault = 1334;
                  __fault = 1335;
                  __sR5 = null; // allocation is completed by its matching constructor below
                  __fault = 1336;
                  long __shuffle1336_4 = __sJ4;
                  Object __shuffle1336_5 = __sR5;
                  __sR4 = __shuffle1336_5;
                  __sJ5 = __shuffle1336_4;
                  __sR6 = __shuffle1336_5;

                  __fault = 1337;
                  long __shuffle1337_5 = __sJ5;
                  Object __shuffle1337_6 = __sR6;
                  __sR5 = __shuffle1337_6;
                  __sJ6 = __shuffle1337_5;
                  __sR7 = __shuffle1337_6;

                  __fault = 1338;
                  __fault = 1339;
                  Object __constructed1339 = new java.lang.Long(__sJ6);
                  __sR4 = __constructed1339;
                  __fault = 1340;
                  __sI5 = 1;
                  __fault = 1341;
                  Object __shuffle1341_4 = __sR4;
                  int __shuffle1341_5 = __sI5;
                  __sI4 = __shuffle1341_5;
                  __sR5 = __shuffle1341_4;

                  __fault = 1342;
                  ((Object[])__sR3)[__sI4] = __sR5;
                  __fault = 1343;
                  Object __shuffle1343_1 = __sR1;
                  Object __shuffle1343_2 = __sR2;
                  __sR1 = __shuffle1343_2;
                  __sR2 = __shuffle1343_1;
                  __sR3 = __shuffle1343_2;

                  __fault = 1344;
                  Object __shuffle1344_2 = __sR2;

                  __sR2 = __sR3;
                  __sR3 = __shuffle1344_2;

                  __fault = 1345;
                  __sI4 = 0;
                  __fault = 1346;
                  Object __shuffle1346_3 = __sR3;
                  int __shuffle1346_4 = __sI4;
                  __sI3 = __shuffle1346_4;
                  __sR4 = __shuffle1346_3;

                  __fault = 1347;
                  ((Object[])__sR2)[__sI3] = __sR4;
                  __fault = 1348;
                  __lR68 = __sR1;
                  __fault = 1349;
                  __sR1 = __lR68;
                  __fault = 1350;
                  __sI2 = 0;
                  __fault = 1351;
                  __sR1 = ((Object[])__sR1)[__sI2];
                  __fault = 1352;
                  __sR1 = ((java.lang.StringBuffer)__sR1);
                  __fault = 1353;
                  __sR2 = __lR68;
                  __fault = 1354;
                  __sI3 = 1;
                  __fault = 1355;
                  __sR2 = ((Object[])__sR2)[__sI3];
                  __fault = 1356;
                  __sR2 = ((java.lang.Long)__sR2);
                  __fault = 1357;
                  __sJ2 = ((java.lang.Long)__sR2).longValue();
                  __fault = 1358;
                  __sR3 = __lR68;
                  __fault = 1359;
                  __sI4 = 2;
                  __fault = 1360;
                  __sR3 = ((Object[])__sR3)[__sI4];
                  __fault = 1361;
                  __sR3 = ((java.lang.String)__sR3);
                  __fault = 1362;
                  __sR4 = __lR68;
                  __fault = 1363;
                  __sI5 = 3;
                  __fault = 1364;
                  __sR4 = ((Object[])__sR4)[__sI5];
                  __fault = 1365;
                  __sR4 = ((boolean[])__sR4);
                  __fault = 1366;
                  ((org.apache.commons.lang.builder.ToStringStyle)__sR0).method_52e2f141788f(((java.lang.StringBuffer)__sR1), __sJ2, ((java.lang.String)__sR3), ((boolean[])__sR4));
                  __fault = 1367;
                  __sR0 = __lR45;
                  __fault = 1368;
                  __sJ1 = __lJ11;
                  __fault = 1369;
                  __sJ2 = 0L;
                  __fault = 1370;
                  __sI1 = Long.compare(__sJ1, __sJ2);
                  __fault = 1371;
                  __block = (__sI1 <= 0) ? 1666 : 1372; continue;
               }
               case 1372: { // original instruction 1372
                  __fault = 1372;
                  __fault = 1373;
                  __block = 1645; continue;
               }
               case 1375: { // original instruction 1375
                  __fault = 1375;
                  __sR0 = __lR0;
                  __fault = 1376;
                  __sR1 = __lR14;
                  __fault = 1377;
                  __sR2 = __lR13;
                  __fault = 1378;
                  __sR3 = __lR16;
                  __fault = 1379;
                  __sR3 = ((boolean[])__sR3);
                  __fault = 1380;
                  __sR3 = ((boolean[])__sR3);
                  __fault = 1381;
                  __sI4 = 3;
                  __fault = 1382;
                  __sR4 = new java.lang.Object[__sI4];
                  __fault = 1383;
                  Object __shuffle1383_3 = __sR3;
                  Object __shuffle1383_4 = __sR4;
                  __sR3 = __shuffle1383_4;
                  __sR4 = __shuffle1383_3;
                  __sR5 = __shuffle1383_4;

                  __fault = 1384;
                  Object __shuffle1384_4 = __sR4;

                  __sR4 = __sR5;
                  __sR5 = __shuffle1384_4;

                  __fault = 1385;
                  __sI6 = 2;
                  __fault = 1386;
                  Object __shuffle1386_5 = __sR5;
                  int __shuffle1386_6 = __sI6;
                  __sI5 = __shuffle1386_6;
                  __sR6 = __shuffle1386_5;

                  __fault = 1387;
                  ((Object[])__sR4)[__sI5] = __sR6;
                  __fault = 1388;
                  Object __shuffle1388_2 = __sR2;
                  Object __shuffle1388_3 = __sR3;
                  __sR2 = __shuffle1388_3;
                  __sR3 = __shuffle1388_2;
                  __sR4 = __shuffle1388_3;

                  __fault = 1389;
                  Object __shuffle1389_3 = __sR3;

                  __sR3 = __sR4;
                  __sR4 = __shuffle1389_3;

                  __fault = 1390;
                  __sI5 = 1;
                  __fault = 1391;
                  Object __shuffle1391_4 = __sR4;
                  int __shuffle1391_5 = __sI5;
                  __sI4 = __shuffle1391_5;
                  __sR5 = __shuffle1391_4;

                  __fault = 1392;
                  ((Object[])__sR3)[__sI4] = __sR5;
                  __fault = 1393;
                  Object __shuffle1393_1 = __sR1;
                  Object __shuffle1393_2 = __sR2;
                  __sR1 = __shuffle1393_2;
                  __sR2 = __shuffle1393_1;
                  __sR3 = __shuffle1393_2;

                  __fault = 1394;
                  Object __shuffle1394_2 = __sR2;

                  __sR2 = __sR3;
                  __sR3 = __shuffle1394_2;

                  __fault = 1395;
                  __sI4 = 0;
                  __fault = 1396;
                  Object __shuffle1396_3 = __sR3;
                  int __shuffle1396_4 = __sI4;
                  __sI3 = __shuffle1396_4;
                  __sR4 = __shuffle1396_3;

                  __fault = 1397;
                  ((Object[])__sR2)[__sI3] = __sR4;
                  __fault = 1398;
                  __lR69 = __sR1;
                  __fault = 1399;
                  __sR1 = __lR69;
                  __fault = 1400;
                  __sI2 = 0;
                  __fault = 1401;
                  __sR1 = ((Object[])__sR1)[__sI2];
                  __fault = 1402;
                  __sR1 = ((java.lang.StringBuffer)__sR1);
                  __fault = 1403;
                  __sR2 = __lR69;
                  __fault = 1404;
                  __sI3 = 1;
                  __fault = 1405;
                  __sR2 = ((Object[])__sR2)[__sI3];
                  __fault = 1406;
                  __sR2 = ((java.lang.String)__sR2);
                  __fault = 1407;
                  __sR3 = __lR69;
                  __fault = 1408;
                  __sI4 = 2;
                  __fault = 1409;
                  __sR3 = ((Object[])__sR3)[__sI4];
                  __fault = 1410;
                  __sR3 = ((boolean[])__sR3);
                  __fault = 1411;
                  ((org.apache.commons.lang.builder.ToStringStyle)__sR0).method_9a3dfa69b263(((java.lang.StringBuffer)__sR1), ((java.lang.String)__sR2), ((boolean[])__sR3));
                  __block = 1413; continue;
               }
               case 1413: { // original instruction 1413
                  __fault = 1413;
                  __sR0 = __lR45;
                  __fault = 1414;
                  __sJ1 = __lJ11;
                  __fault = 1415;
                  __sJ2 = 0L;
                  __fault = 1416;
                  __sI1 = Long.compare(__sJ1, __sJ2);
                  __fault = 1417;
                  __block = (__sI1 <= 0) ? 1666 : 1418; continue;
               }
               case 1418: { // original instruction 1418
                  __fault = 1418;
                  __fault = 1419;
                  __block = 1645; continue;
               }
               case 1421: { // original instruction 1421
                  __fault = 1421;
                  __sR0 = __lR16;
                  __fault = 1422;
                  __sR0 = __sR0.getClass();
                  __fault = 1423;
                  __sI0 = (((java.lang.Class)__sR0).isArray() ? 1 : 0);
                  __fault = 1424;
                  __sJ1 = __lJ11;
                  __fault = 1425;
                  __sJ2 = 0L;
                  __fault = 1426;
                  __sI1 = Long.compare(__sJ1, __sJ2);
                  __fault = 1427;
                  __block = (__sI1 < 0) ? 1548 : 1428; continue;
               }
               case 1428: { // original instruction 1428
                  __fault = 1428;
                  __sR1 = __lR45;
                  __block = 1430; continue;
               }
               case 1430: { // original instruction 1430
                  __fault = 1430;
                  __fault = 1431;
                  __block = (__sI0 == 0) ? 1546 : 1432; continue;
               }
               case 1432: { // original instruction 1432
                  __fault = 1432;
                  __sJ0 = __lJ11;
                  __fault = 1433;
                  __sJ1 = 0L;
                  __fault = 1434;
                  __sI0 = Long.compare(__sJ0, __sJ1);
                  __fault = 1435;
                  __block = (__sI0 < 0) ? 1538 : 1436; continue;
               }
               case 1436: { // original instruction 1436
                  __fault = 1436;
                  __sI0 = __lI15;
                  __fault = 1437;
                  __block = (__sI0 == 0) ? 1500 : 1438; continue;
               }
               case 1438: { // original instruction 1438
                  __fault = 1438;
                  __sR0 = __lR0;
                  __fault = 1439;
                  __sR1 = __lR14;
                  __fault = 1440;
                  __sJ2 = __lJ23;
                  __fault = 1441;
                  __sR3 = __lR13;
                  __fault = 1442;
                  __sR4 = __lR16;
                  __fault = 1443;
                  __sR4 = ((java.lang.Object[])__sR4);
                  __fault = 1444;
                  __sR4 = ((java.lang.Object[])__sR4);
                  __fault = 1445;
                  __sI5 = 4;
                  __fault = 1446;
                  __sR5 = new java.lang.Object[__sI5];
                  __fault = 1447;
                  Object __shuffle1447_4 = __sR4;
                  Object __shuffle1447_5 = __sR5;
                  __sR4 = __shuffle1447_5;
                  __sR5 = __shuffle1447_4;
                  __sR6 = __shuffle1447_5;

                  __fault = 1448;
                  Object __shuffle1448_5 = __sR5;

                  __sR5 = __sR6;
                  __sR6 = __shuffle1448_5;

                  __fault = 1449;
                  __sI7 = 3;
                  __fault = 1450;
                  Object __shuffle1450_6 = __sR6;
                  int __shuffle1450_7 = __sI7;
                  __sI6 = __shuffle1450_7;
                  __sR7 = __shuffle1450_6;

                  __fault = 1451;
                  ((Object[])__sR5)[__sI6] = __sR7;
                  __fault = 1452;
                  Object __shuffle1452_3 = __sR3;
                  Object __shuffle1452_4 = __sR4;
                  __sR3 = __shuffle1452_4;
                  __sR4 = __shuffle1452_3;
                  __sR5 = __shuffle1452_4;

                  __fault = 1453;
                  Object __shuffle1453_4 = __sR4;

                  __sR4 = __sR5;
                  __sR5 = __shuffle1453_4;

                  __fault = 1454;
                  __sI6 = 2;
                  __fault = 1455;
                  Object __shuffle1455_5 = __sR5;
                  int __shuffle1455_6 = __sI6;
                  __sI5 = __shuffle1455_6;
                  __sR6 = __shuffle1455_5;

                  __fault = 1456;
                  ((Object[])__sR4)[__sI5] = __sR6;
                  __fault = 1457;
                  long __shuffle1457_2 = __sJ2;
                  Object __shuffle1457_3 = __sR3;
                  __sR2 = __shuffle1457_3;
                  __sJ3 = __shuffle1457_2;
                  __sR4 = __shuffle1457_3;

                  __fault = 1458;
                  long __shuffle1458_3 = __sJ3;
                  Object __shuffle1458_4 = __sR4;
                  __sR3 = __shuffle1458_4;
                  __sJ4 = __shuffle1458_3;
                  __sR5 = __shuffle1458_4;

                  __fault = 1459;
                  __fault = 1460;
                  __sR5 = null; // allocation is completed by its matching constructor below
                  __fault = 1461;
                  long __shuffle1461_4 = __sJ4;
                  Object __shuffle1461_5 = __sR5;
                  __sR4 = __shuffle1461_5;
                  __sJ5 = __shuffle1461_4;
                  __sR6 = __shuffle1461_5;

                  __fault = 1462;
                  long __shuffle1462_5 = __sJ5;
                  Object __shuffle1462_6 = __sR6;
                  __sR5 = __shuffle1462_6;
                  __sJ6 = __shuffle1462_5;
                  __sR7 = __shuffle1462_6;

                  __fault = 1463;
                  __fault = 1464;
                  Object __constructed1464 = new java.lang.Long(__sJ6);
                  __sR4 = __constructed1464;
                  __fault = 1465;
                  __sI5 = 1;
                  __fault = 1466;
                  Object __shuffle1466_4 = __sR4;
                  int __shuffle1466_5 = __sI5;
                  __sI4 = __shuffle1466_5;
                  __sR5 = __shuffle1466_4;

                  __fault = 1467;
                  ((Object[])__sR3)[__sI4] = __sR5;
                  __fault = 1468;
                  Object __shuffle1468_1 = __sR1;
                  Object __shuffle1468_2 = __sR2;
                  __sR1 = __shuffle1468_2;
                  __sR2 = __shuffle1468_1;
                  __sR3 = __shuffle1468_2;

                  __fault = 1469;
                  Object __shuffle1469_2 = __sR2;

                  __sR2 = __sR3;
                  __sR3 = __shuffle1469_2;

                  __fault = 1470;
                  __sI4 = 0;
                  __fault = 1471;
                  Object __shuffle1471_3 = __sR3;
                  int __shuffle1471_4 = __sI4;
                  __sI3 = __shuffle1471_4;
                  __sR4 = __shuffle1471_3;

                  __fault = 1472;
                  ((Object[])__sR2)[__sI3] = __sR4;
                  __fault = 1473;
                  __lR70 = __sR1;
                  __fault = 1474;
                  __sR1 = __lR70;
                  __fault = 1475;
                  __sI2 = 0;
                  __fault = 1476;
                  __sR1 = ((Object[])__sR1)[__sI2];
                  __fault = 1477;
                  __sR1 = ((java.lang.StringBuffer)__sR1);
                  __fault = 1478;
                  __sR2 = __lR70;
                  __fault = 1479;
                  __sI3 = 1;
                  __fault = 1480;
                  __sR2 = ((Object[])__sR2)[__sI3];
                  __fault = 1481;
                  __sR2 = ((java.lang.Long)__sR2);
                  __fault = 1482;
                  __sJ2 = ((java.lang.Long)__sR2).longValue();
                  __fault = 1483;
                  __sR3 = __lR70;
                  __fault = 1484;
                  __sI4 = 2;
                  __fault = 1485;
                  __sR3 = ((Object[])__sR3)[__sI4];
                  __fault = 1486;
                  __sR3 = ((java.lang.String)__sR3);
                  __fault = 1487;
                  __sR4 = __lR70;
                  __fault = 1488;
                  __sI5 = 3;
                  __fault = 1489;
                  __sR4 = ((Object[])__sR4)[__sI5];
                  __fault = 1490;
                  __sR4 = ((java.lang.Object[])__sR4);
                  __fault = 1491;
                  ((org.apache.commons.lang.builder.ToStringStyle)__sR0).method_ba51f3029a22(((java.lang.StringBuffer)__sR1), __sJ2, ((java.lang.String)__sR3), ((java.lang.Object[])__sR4));
                  __fault = 1492;
                  __sR0 = __lR45;
                  __fault = 1493;
                  __sJ1 = __lJ11;
                  __fault = 1494;
                  __sJ2 = 0L;
                  __fault = 1495;
                  __sI1 = Long.compare(__sJ1, __sJ2);
                  __fault = 1496;
                  __block = (__sI1 <= 0) ? 1666 : 1497; continue;
               }
               case 1497: { // original instruction 1497
                  __fault = 1497;
                  __fault = 1498;
                  __block = 1645; continue;
               }
               case 1500: { // original instruction 1500
                  __fault = 1500;
                  __sR0 = __lR0;
                  __fault = 1501;
                  __sR1 = __lR14;
                  __fault = 1502;
                  __sR2 = __lR13;
                  __fault = 1503;
                  __sR3 = __lR16;
                  __fault = 1504;
                  __sR3 = ((java.lang.Object[])__sR3);
                  __fault = 1505;
                  __sR3 = ((java.lang.Object[])__sR3);
                  __fault = 1506;
                  __sI4 = 3;
                  __fault = 1507;
                  __sR4 = new java.lang.Object[__sI4];
                  __fault = 1508;
                  Object __shuffle1508_3 = __sR3;
                  Object __shuffle1508_4 = __sR4;
                  __sR3 = __shuffle1508_4;
                  __sR4 = __shuffle1508_3;
                  __sR5 = __shuffle1508_4;

                  __fault = 1509;
                  Object __shuffle1509_4 = __sR4;

                  __sR4 = __sR5;
                  __sR5 = __shuffle1509_4;

                  __fault = 1510;
                  __sI6 = 2;
                  __fault = 1511;
                  Object __shuffle1511_5 = __sR5;
                  int __shuffle1511_6 = __sI6;
                  __sI5 = __shuffle1511_6;
                  __sR6 = __shuffle1511_5;

                  __fault = 1512;
                  ((Object[])__sR4)[__sI5] = __sR6;
                  __fault = 1513;
                  Object __shuffle1513_2 = __sR2;
                  Object __shuffle1513_3 = __sR3;
                  __sR2 = __shuffle1513_3;
                  __sR3 = __shuffle1513_2;
                  __sR4 = __shuffle1513_3;

                  __fault = 1514;
                  Object __shuffle1514_3 = __sR3;

                  __sR3 = __sR4;
                  __sR4 = __shuffle1514_3;

                  __fault = 1515;
                  __sI5 = 1;
                  __fault = 1516;
                  Object __shuffle1516_4 = __sR4;
                  int __shuffle1516_5 = __sI5;
                  __sI4 = __shuffle1516_5;
                  __sR5 = __shuffle1516_4;

                  __fault = 1517;
                  ((Object[])__sR3)[__sI4] = __sR5;
                  __fault = 1518;
                  Object __shuffle1518_1 = __sR1;
                  Object __shuffle1518_2 = __sR2;
                  __sR1 = __shuffle1518_2;
                  __sR2 = __shuffle1518_1;
                  __sR3 = __shuffle1518_2;

                  __fault = 1519;
                  Object __shuffle1519_2 = __sR2;

                  __sR2 = __sR3;
                  __sR3 = __shuffle1519_2;

                  __fault = 1520;
                  __sI4 = 0;
                  __fault = 1521;
                  Object __shuffle1521_3 = __sR3;
                  int __shuffle1521_4 = __sI4;
                  __sI3 = __shuffle1521_4;
                  __sR4 = __shuffle1521_3;

                  __fault = 1522;
                  ((Object[])__sR2)[__sI3] = __sR4;
                  __fault = 1523;
                  __lR71 = __sR1;
                  __fault = 1524;
                  __sR1 = __lR71;
                  __fault = 1525;
                  __sI2 = 0;
                  __fault = 1526;
                  __sR1 = ((Object[])__sR1)[__sI2];
                  __fault = 1527;
                  __sR1 = ((java.lang.StringBuffer)__sR1);
                  __fault = 1528;
                  __sR2 = __lR71;
                  __fault = 1529;
                  __sI3 = 1;
                  __fault = 1530;
                  __sR2 = ((Object[])__sR2)[__sI3];
                  __fault = 1531;
                  __sR2 = ((java.lang.String)__sR2);
                  __fault = 1532;
                  __sR3 = __lR71;
                  __fault = 1533;
                  __sI4 = 2;
                  __fault = 1534;
                  __sR3 = ((Object[])__sR3)[__sI4];
                  __fault = 1535;
                  __sR3 = ((java.lang.Object[])__sR3);
                  __fault = 1536;
                  ((org.apache.commons.lang.builder.ToStringStyle)__sR0).method_55fb2212ff97(((java.lang.StringBuffer)__sR1), ((java.lang.String)__sR2), ((java.lang.Object[])__sR3));
                  __block = 1538; continue;
               }
               case 1538: { // original instruction 1538
                  __fault = 1538;
                  __sR0 = __lR45;
                  __fault = 1539;
                  __sJ1 = __lJ11;
                  __fault = 1540;
                  __sJ2 = 0L;
                  __fault = 1541;
                  __sI1 = Long.compare(__sJ1, __sJ2);
                  __fault = 1542;
                  __block = (__sI1 < 0) ? 1666 : 1543; continue;
               }
               case 1543: { // original instruction 1543
                  __fault = 1543;
                  __fault = 1544;
                  __block = 1645; continue;
               }
               case 1546: { // original instruction 1546
                  __fault = 1546;
                  __sI0 = __lI15;
                  __block = 1548; continue;
               }
               case 1548: { // original instruction 1548
                  __fault = 1548;
                  __block = (__sI0 == 0) ? 1592 : 1549; continue;
               }
               case 1549: { // original instruction 1549
                  __fault = 1549;
                  __sR0 = __lR0;
                  __fault = 1550;
                  __sR1 = __lR14;
                  __fault = 1551;
                  __sR2 = __lR13;
                  __fault = 1552;
                  __sR3 = __lR16;
                  __fault = 1553;
                  __sI4 = 3;
                  __fault = 1554;
                  __sR4 = new java.lang.Object[__sI4];
                  __fault = 1555;
                  Object __shuffle1555_3 = __sR3;
                  Object __shuffle1555_4 = __sR4;
                  __sR3 = __shuffle1555_4;
                  __sR4 = __shuffle1555_3;
                  __sR5 = __shuffle1555_4;

                  __fault = 1556;
                  Object __shuffle1556_4 = __sR4;

                  __sR4 = __sR5;
                  __sR5 = __shuffle1556_4;

                  __fault = 1557;
                  __sI6 = 2;
                  __fault = 1558;
                  Object __shuffle1558_5 = __sR5;
                  int __shuffle1558_6 = __sI6;
                  __sI5 = __shuffle1558_6;
                  __sR6 = __shuffle1558_5;

                  __fault = 1559;
                  ((Object[])__sR4)[__sI5] = __sR6;
                  __fault = 1560;
                  Object __shuffle1560_2 = __sR2;
                  Object __shuffle1560_3 = __sR3;
                  __sR2 = __shuffle1560_3;
                  __sR3 = __shuffle1560_2;
                  __sR4 = __shuffle1560_3;

                  __fault = 1561;
                  Object __shuffle1561_3 = __sR3;

                  __sR3 = __sR4;
                  __sR4 = __shuffle1561_3;

                  __fault = 1562;
                  __sI5 = 1;
                  __fault = 1563;
                  Object __shuffle1563_4 = __sR4;
                  int __shuffle1563_5 = __sI5;
                  __sI4 = __shuffle1563_5;
                  __sR5 = __shuffle1563_4;

                  __fault = 1564;
                  ((Object[])__sR3)[__sI4] = __sR5;
                  __fault = 1565;
                  Object __shuffle1565_1 = __sR1;
                  Object __shuffle1565_2 = __sR2;
                  __sR1 = __shuffle1565_2;
                  __sR2 = __shuffle1565_1;
                  __sR3 = __shuffle1565_2;

                  __fault = 1566;
                  Object __shuffle1566_2 = __sR2;

                  __sR2 = __sR3;
                  __sR3 = __shuffle1566_2;

                  __fault = 1567;
                  __sI4 = 0;
                  __fault = 1568;
                  Object __shuffle1568_3 = __sR3;
                  int __shuffle1568_4 = __sI4;
                  __sI3 = __shuffle1568_4;
                  __sR4 = __shuffle1568_3;

                  __fault = 1569;
                  ((Object[])__sR2)[__sI3] = __sR4;
                  __fault = 1570;
                  __lR72 = __sR1;
                  __fault = 1571;
                  __sR1 = __lR72;
                  __fault = 1572;
                  __sI2 = 0;
                  __fault = 1573;
                  __sR1 = ((Object[])__sR1)[__sI2];
                  __fault = 1574;
                  __sR1 = ((java.lang.StringBuffer)__sR1);
                  __fault = 1575;
                  __sR2 = __lR72;
                  __fault = 1576;
                  __sI3 = 1;
                  __fault = 1577;
                  __sR2 = ((Object[])__sR2)[__sI3];
                  __fault = 1578;
                  __sR2 = ((java.lang.String)__sR2);
                  __fault = 1579;
                  __sR3 = __lR72;
                  __fault = 1580;
                  __sI4 = 2;
                  __fault = 1581;
                  __sR3 = ((Object[])__sR3)[__sI4];
                  __fault = 1582;
                  __sR3 = __sR3;
                  __fault = 1583;
                  ((org.apache.commons.lang.builder.ToStringStyle)__sR0).method_c8eda2999f51(((java.lang.StringBuffer)__sR1), ((java.lang.String)__sR2), __sR3);
                  __fault = 1584;
                  __sR0 = __lR45;
                  __fault = 1585;
                  __sJ1 = __lJ11;
                  __fault = 1586;
                  __sJ2 = 0L;
                  __fault = 1587;
                  __sI1 = Long.compare(__sJ1, __sJ2);
                  __fault = 1588;
                  __block = (__sI1 <= 0) ? 1666 : 1589; continue;
               }
               case 1589: { // original instruction 1589
                  __fault = 1589;
                  __fault = 1590;
                  __block = 1645; continue;
               }
               case 1592: { // original instruction 1592
                  __fault = 1592;
                  __sR0 = __lR0;
                  __fault = 1593;
                  __sR1 = __lR14;
                  __fault = 1594;
                  __sJ2 = __lJ19;
                  __fault = 1595;
                  __sR3 = __lR13;
                  __fault = 1596;
                  __sR4 = __lR16;
                  __fault = 1597;
                  __sI5 = 4;
                  __fault = 1598;
                  __sR5 = new java.lang.Object[__sI5];
                  __fault = 1599;
                  Object __shuffle1599_4 = __sR4;
                  Object __shuffle1599_5 = __sR5;
                  __sR4 = __shuffle1599_5;
                  __sR5 = __shuffle1599_4;
                  __sR6 = __shuffle1599_5;

                  __fault = 1600;
                  Object __shuffle1600_5 = __sR5;

                  __sR5 = __sR6;
                  __sR6 = __shuffle1600_5;

                  __fault = 1601;
                  __sI7 = 3;
                  __fault = 1602;
                  Object __shuffle1602_6 = __sR6;
                  int __shuffle1602_7 = __sI7;
                  __sI6 = __shuffle1602_7;
                  __sR7 = __shuffle1602_6;

                  __fault = 1603;
                  ((Object[])__sR5)[__sI6] = __sR7;
                  __fault = 1604;
                  Object __shuffle1604_3 = __sR3;
                  Object __shuffle1604_4 = __sR4;
                  __sR3 = __shuffle1604_4;
                  __sR4 = __shuffle1604_3;
                  __sR5 = __shuffle1604_4;

                  __fault = 1605;
                  Object __shuffle1605_4 = __sR4;

                  __sR4 = __sR5;
                  __sR5 = __shuffle1605_4;

                  __fault = 1606;
                  __sI6 = 2;
                  __fault = 1607;
                  Object __shuffle1607_5 = __sR5;
                  int __shuffle1607_6 = __sI6;
                  __sI5 = __shuffle1607_6;
                  __sR6 = __shuffle1607_5;

                  __fault = 1608;
                  ((Object[])__sR4)[__sI5] = __sR6;
                  __fault = 1609;
                  long __shuffle1609_2 = __sJ2;
                  Object __shuffle1609_3 = __sR3;
                  __sR2 = __shuffle1609_3;
                  __sJ3 = __shuffle1609_2;
                  __sR4 = __shuffle1609_3;

                  __fault = 1610;
                  long __shuffle1610_3 = __sJ3;
                  Object __shuffle1610_4 = __sR4;
                  __sR3 = __shuffle1610_4;
                  __sJ4 = __shuffle1610_3;
                  __sR5 = __shuffle1610_4;

                  __fault = 1611;
                  __fault = 1612;
                  __sR5 = null; // allocation is completed by its matching constructor below
                  __fault = 1613;
                  long __shuffle1613_4 = __sJ4;
                  Object __shuffle1613_5 = __sR5;
                  __sR4 = __shuffle1613_5;
                  __sJ5 = __shuffle1613_4;
                  __sR6 = __shuffle1613_5;

                  __fault = 1614;
                  long __shuffle1614_5 = __sJ5;
                  Object __shuffle1614_6 = __sR6;
                  __sR5 = __shuffle1614_6;
                  __sJ6 = __shuffle1614_5;
                  __sR7 = __shuffle1614_6;

                  __fault = 1615;
                  __fault = 1616;
                  Object __constructed1616 = new java.lang.Long(__sJ6);
                  __sR4 = __constructed1616;
                  __fault = 1617;
                  __sI5 = 1;
                  __fault = 1618;
                  Object __shuffle1618_4 = __sR4;
                  int __shuffle1618_5 = __sI5;
                  __sI4 = __shuffle1618_5;
                  __sR5 = __shuffle1618_4;

                  __fault = 1619;
                  ((Object[])__sR3)[__sI4] = __sR5;
                  __fault = 1620;
                  Object __shuffle1620_1 = __sR1;
                  Object __shuffle1620_2 = __sR2;
                  __sR1 = __shuffle1620_2;
                  __sR2 = __shuffle1620_1;
                  __sR3 = __shuffle1620_2;

                  __fault = 1621;
                  Object __shuffle1621_2 = __sR2;

                  __sR2 = __sR3;
                  __sR3 = __shuffle1621_2;

                  __fault = 1622;
                  __sI4 = 0;
                  __fault = 1623;
                  Object __shuffle1623_3 = __sR3;
                  int __shuffle1623_4 = __sI4;
                  __sI3 = __shuffle1623_4;
                  __sR4 = __shuffle1623_3;

                  __fault = 1624;
                  ((Object[])__sR2)[__sI3] = __sR4;
                  __fault = 1625;
                  __lR73 = __sR1;
                  __fault = 1626;
                  __sR1 = __lR73;
                  __fault = 1627;
                  __sI2 = 0;
                  __fault = 1628;
                  __sR1 = ((Object[])__sR1)[__sI2];
                  __fault = 1629;
                  __sR1 = ((java.lang.StringBuffer)__sR1);
                  __fault = 1630;
                  __sR2 = __lR73;
                  __fault = 1631;
                  __sI3 = 1;
                  __fault = 1632;
                  __sR2 = ((Object[])__sR2)[__sI3];
                  __fault = 1633;
                  __sR2 = ((java.lang.Long)__sR2);
                  __fault = 1634;
                  __sJ2 = ((java.lang.Long)__sR2).longValue();
                  __fault = 1635;
                  __sR3 = __lR73;
                  __fault = 1636;
                  __sI4 = 2;
                  __fault = 1637;
                  __sR3 = ((Object[])__sR3)[__sI4];
                  __fault = 1638;
                  __sR3 = ((java.lang.String)__sR3);
                  __fault = 1639;
                  __sR4 = __lR73;
                  __fault = 1640;
                  __sI5 = 3;
                  __fault = 1641;
                  __sR4 = ((Object[])__sR4)[__sI5];
                  __fault = 1642;
                  __sR4 = __sR4;
                  __fault = 1643;
                  ((org.apache.commons.lang.builder.ToStringStyle)__sR0).appendSummary(((java.lang.StringBuffer)__sR1), __sJ2, ((java.lang.String)__sR3), __sR4);
                  __block = 1645; continue;
               }
               case 1645: { // original instruction 1645
                  __fault = 1645;
                  __sR0 = __lR16;
                  __fault = 1646;
                  __sJ1 = __lJ25;
                  __fault = 1647;
                  __sI2 = 2;
                  __fault = 1648;
                  __sR2 = new java.lang.Object[__sI2];
                  __fault = 1649;
                  long __shuffle1649_1 = __sJ1;
                  Object __shuffle1649_2 = __sR2;
                  __sR1 = __shuffle1649_2;
                  __sJ2 = __shuffle1649_1;
                  __sR3 = __shuffle1649_2;

                  __fault = 1650;
                  long __shuffle1650_2 = __sJ2;
                  Object __shuffle1650_3 = __sR3;
                  __sR2 = __shuffle1650_3;
                  __sJ3 = __shuffle1650_2;
                  __sR4 = __shuffle1650_3;

                  __fault = 1651;
                  __fault = 1652;
                  __sR4 = null; // allocation is completed by its matching constructor below
                  __fault = 1653;
                  long __shuffle1653_3 = __sJ3;
                  Object __shuffle1653_4 = __sR4;
                  __sR3 = __shuffle1653_4;
                  __sJ4 = __shuffle1653_3;
                  __sR5 = __shuffle1653_4;

                  __fault = 1654;
                  long __shuffle1654_4 = __sJ4;
                  Object __shuffle1654_5 = __sR5;
                  __sR4 = __shuffle1654_5;
                  __sJ5 = __shuffle1654_4;
                  __sR6 = __shuffle1654_5;

                  __fault = 1655;
                  __fault = 1656;
                  Object __constructed1656 = new java.lang.Long(__sJ5);
                  __sR3 = __constructed1656;
                  __fault = 1657;
                  __sI4 = 1;
                  __fault = 1658;
                  Object __shuffle1658_3 = __sR3;
                  int __shuffle1658_4 = __sI4;
                  __sI3 = __shuffle1658_4;
                  __sR4 = __shuffle1658_3;

                  __fault = 1659;
                  ((Object[])__sR2)[__sI3] = __sR4;
                  __fault = 1660;
                  Object __shuffle1660_0 = __sR0;
                  Object __shuffle1660_1 = __sR1;
                  __sR0 = __shuffle1660_1;
                  __sR1 = __shuffle1660_0;
                  __sR2 = __shuffle1660_1;

                  __fault = 1661;
                  Object __shuffle1661_1 = __sR1;

                  __sR1 = __sR2;
                  __sR2 = __shuffle1661_1;

                  __fault = 1662;
                  __sI3 = 0;
                  __fault = 1663;
                  Object __shuffle1663_2 = __sR2;
                  int __shuffle1663_3 = __sI3;
                  __sI2 = __shuffle1663_3;
                  __sR3 = __shuffle1663_2;

                  __fault = 1664;
                  ((Object[])__sR1)[__sI2] = __sR3;
                  __block = 1666; continue;
               }
               case 1666: { // original instruction 1666
                  __fault = 1666;
                  __lR74 = __sR0;
                  __fault = 1667;
                  __sR0 = __lR74;
                  __fault = 1668;
                  __sI1 = 0;
                  __fault = 1669;
                  __sR0 = ((Object[])__sR0)[__sI1];
                  __fault = 1670;
                  __sR0 = __sR0;
                  __fault = 1671;
                  __sR1 = __lR74;
                  __fault = 1672;
                  __sI2 = 1;
                  __fault = 1673;
                  __sR1 = ((Object[])__sR1)[__sI2];
                  __fault = 1674;
                  __sR1 = ((java.lang.Long)__sR1);
                  __fault = 1675;
                  __sJ1 = ((java.lang.Long)__sR1).longValue();
                  __fault = 1676;
                  org.apache.commons.lang.builder.ToStringStyle.unregister(__sR0, __sJ1);
                  __fault = 1677;
                  __block = 1715; continue;
               }
               case 1679: { // original instruction 1679
                  __fault = 1679;
                  __lR46 = __sR0;
                  __fault = 1681;
                  __sR0 = __lR16;
                  __fault = 1682;
                  __sJ1 = __lJ25;
                  __fault = 1683;
                  __sI2 = 2;
                  __fault = 1684;
                  __sR2 = new java.lang.Object[__sI2];
                  __fault = 1685;
                  long __shuffle1685_1 = __sJ1;
                  Object __shuffle1685_2 = __sR2;
                  __sR1 = __shuffle1685_2;
                  __sJ2 = __shuffle1685_1;
                  __sR3 = __shuffle1685_2;

                  __fault = 1686;
                  long __shuffle1686_2 = __sJ2;
                  Object __shuffle1686_3 = __sR3;
                  __sR2 = __shuffle1686_3;
                  __sJ3 = __shuffle1686_2;
                  __sR4 = __shuffle1686_3;

                  __fault = 1687;
                  __fault = 1688;
                  __sR4 = null; // allocation is completed by its matching constructor below
                  __fault = 1689;
                  long __shuffle1689_3 = __sJ3;
                  Object __shuffle1689_4 = __sR4;
                  __sR3 = __shuffle1689_4;
                  __sJ4 = __shuffle1689_3;
                  __sR5 = __shuffle1689_4;

                  __fault = 1690;
                  long __shuffle1690_4 = __sJ4;
                  Object __shuffle1690_5 = __sR5;
                  __sR4 = __shuffle1690_5;
                  __sJ5 = __shuffle1690_4;
                  __sR6 = __shuffle1690_5;

                  __fault = 1691;
                  __fault = 1692;
                  Object __constructed1692 = new java.lang.Long(__sJ5);
                  __sR3 = __constructed1692;
                  __fault = 1693;
                  __sI4 = 1;
                  __fault = 1694;
                  Object __shuffle1694_3 = __sR3;
                  int __shuffle1694_4 = __sI4;
                  __sI3 = __shuffle1694_4;
                  __sR4 = __shuffle1694_3;

                  __fault = 1695;
                  ((Object[])__sR2)[__sI3] = __sR4;
                  __fault = 1696;
                  Object __shuffle1696_0 = __sR0;
                  Object __shuffle1696_1 = __sR1;
                  __sR0 = __shuffle1696_1;
                  __sR1 = __shuffle1696_0;
                  __sR2 = __shuffle1696_1;

                  __fault = 1697;
                  Object __shuffle1697_1 = __sR1;

                  __sR1 = __sR2;
                  __sR2 = __shuffle1697_1;

                  __fault = 1698;
                  __sI3 = 0;
                  __fault = 1699;
                  Object __shuffle1699_2 = __sR2;
                  int __shuffle1699_3 = __sI3;
                  __sI2 = __shuffle1699_3;
                  __sR3 = __shuffle1699_2;

                  __fault = 1700;
                  ((Object[])__sR1)[__sI2] = __sR3;
                  __fault = 1701;
                  __lR75 = __sR0;
                  __fault = 1702;
                  __sR0 = __lR75;
                  __fault = 1703;
                  __sI1 = 0;
                  __fault = 1704;
                  __sR0 = ((Object[])__sR0)[__sI1];
                  __fault = 1705;
                  __sR0 = __sR0;
                  __fault = 1706;
                  __sR1 = __lR75;
                  __fault = 1707;
                  __sI2 = 1;
                  __fault = 1708;
                  __sR1 = ((Object[])__sR1)[__sI2];
                  __fault = 1709;
                  __sR1 = ((java.lang.Long)__sR1);
                  __fault = 1710;
                  __sJ1 = ((java.lang.Long)__sR1).longValue();
                  __fault = 1711;
                  org.apache.commons.lang.builder.ToStringStyle.unregister(__sR0, __sJ1);
                  __fault = 1712;
                  __sR0 = __lR46;
                  __fault = 1713;
                  throw (Throwable)__sR0;
               }
               case 1715: { // original instruction 1715
                  __fault = 1715;
                  return;
               }
               default: throw new AssertionError("Unreachable reconstructed block " + __block);
            }
         } catch (Throwable __error) {
            if (__fault >= 206 && __fault < 1644) { __sR0 = __error; __block = 1679; continue; }
            if (__fault >= 1678 && __fault < 1680) { __sR0 = __error; __block = 1679; continue; }
            throw org.apache.commons.lang.builder.ToStringStyle.<RuntimeException>__rethrowRecovered35(__error);
         }
      }
   }

   protected void appendCyclicObject(StringBuffer stringBuffer7, long var2, String var4, Object var5) {
      long var13 = var2;

      var13 = a ^ var13;
      long xorValue10 = var13 ^ 77070365431707L;

      ObjectUtils.method_c12f9b1db1d5(xorValue10, stringBuffer7, var5);
   }

   protected void method_c8eda2999f51(StringBuffer stringBuffer8, String var2, Object var3) {
      stringBuffer8.append(var3);
   }

   protected void appendDetail(StringBuffer stringBuffer9, String var2, Collection collection) {
      stringBuffer9.append(collection);
   }

   protected void method_8a7243aa1bdb(StringBuffer stringBuffer10, String var2, Map map) {
      stringBuffer10.append(map);
   }

   protected void appendSummary(StringBuffer stringBuffer11, long var2, String var4, Object var5) {
      long var11 = var2;

      var11 = a ^ var11;
      long xorValue11 = var11 ^ 25192068871974L;
      stringBuffer11.append(this.summaryObjectStartText);
      final java.lang.Class javaType = var5.getClass();

      stringBuffer11.append(this.getShortClassName(javaType, xorValue11));
      stringBuffer11.append(this.summaryObjectEndText);
   }

   public void method_de180fe1a74a(StringBuffer stringBuffer12, String var2, long var3, long var5) {
      long var15 = var5;
      var15 = a ^ var15;
      long xorValue12 = var15 ^ 124393927347487L;

      this.appendFieldStart(stringBuffer12, xorValue12, var2);

      this.method_8ea46bcca95f(stringBuffer12, var2, var3);

      this.appendFieldEnd(stringBuffer12, var2);
   }

   protected void method_8ea46bcca95f(StringBuffer stringBuffer13, String var2, long var3) {
      stringBuffer13.append(var3);
   }

   public void method_8e002d680cab(long var1, StringBuffer stringBuffer14, String var4, int var5) {
      long var10 = var1;

      var10 = a ^ var10;
      long xorValue13 = var10 ^ 46358505332050L;

      this.appendFieldStart(stringBuffer14, xorValue13, var4);

      this.method_4ed6ced0fe11(stringBuffer14, var4, var5);

      this.appendFieldEnd(stringBuffer14, var4);
   }

   protected void method_4ed6ced0fe11(StringBuffer stringBuffer15, String var2, int var3) {
      stringBuffer15.append(var3);
   }

   public void method_69384d0846eb(StringBuffer stringBuffer16, String var2, int var3, long var4) {
      long var11 = var4;
      var11 = a ^ var11;
      long xorValue14 = var11 ^ 59733633958942L;

      this.appendFieldStart(stringBuffer16, xorValue14, var2);

      this.method_3b59fec30e80(stringBuffer16, var2, var3);

      this.appendFieldEnd(stringBuffer16, var2);
   }

   protected void method_3b59fec30e80(StringBuffer stringBuffer17, String var2, int var3) {
      stringBuffer17.append(var3);
   }

   public void method_62577993e7f6(StringBuffer stringBuffer18, long var2, String var4, int var5) {
      long var10 = var2;

      var10 = a ^ var10;
      long xorValue15 = var10 ^ 25605266334164L;

      this.appendFieldStart(stringBuffer18, xorValue15, var4);

      this.method_ce37ec8b21e3(stringBuffer18, var4, var5);

      this.appendFieldEnd(stringBuffer18, var4);
   }

   protected void method_ce37ec8b21e3(StringBuffer stringBuffer19, String var2, int var3) {
      stringBuffer19.append(var3);
   }

   public void method_8cee39884617(StringBuffer stringBuffer20, String var2, long var3, int var5) {
      long var10 = var3;

      var10 = a ^ var10;
      long xorValue16 = var10 ^ 65448628701929L;

      this.appendFieldStart(stringBuffer20, xorValue16, var2);

      this.method_3bec7495237b(stringBuffer20, var2, var5);

      this.appendFieldEnd(stringBuffer20, var2);
   }

   protected void method_3bec7495237b(StringBuffer stringBuffer21, String var2, int var3) {
      stringBuffer21.append((char)var3);
   }

   public void method_c8a0fe7bd2e9(long var1, StringBuffer stringBuffer22, String var4, double var5) {
      long var13 = var1;

      var13 = a ^ var13;
      long xorValue17 = var13 ^ 62070392864990L;

      this.appendFieldStart(stringBuffer22, xorValue17, var4);

      this.method_d0c659bde917(stringBuffer22, var4, var5);

      this.appendFieldEnd(stringBuffer22, var4);
   }

   protected void method_d0c659bde917(StringBuffer stringBuffer23, String var2, double var3) {
      stringBuffer23.append(var3);
   }

   public void method_5e6f36dc045c(StringBuffer stringBuffer24, String var2, float var3, long var4) {
      long var10 = var4;
      var10 = a ^ var10;
      long xorValue18 = var10 ^ 10888447287362L;

      this.appendFieldStart(stringBuffer24, xorValue18, var2);

      this.method_e7fe8df01356(stringBuffer24, var2, var3);

      this.appendFieldEnd(stringBuffer24, var2);
   }

   protected void method_e7fe8df01356(StringBuffer stringBuffer25, String var2, float var3) {
      stringBuffer25.append(var3);
   }

   public void method_7c2358857c66(long var1, StringBuffer stringBuffer26, String var4, boolean var5) {
      long var11 = var1;

      var11 = a ^ var11;
      long xorValue19 = var11 ^ 79151492281467L;

      this.appendFieldStart(stringBuffer26, xorValue19, var4);

      this.method_7b3a28bc9a13(stringBuffer26, var4, var5);

      this.appendFieldEnd(stringBuffer26, var4);
   }

   protected void method_7b3a28bc9a13(StringBuffer stringBuffer27, String var2, boolean var3) {
      stringBuffer27.append(var3);
   }

   public void method_614c5a39b8a6(StringBuffer stringBuffer28, String var2, Object[] objectArray4, Boolean var4, long var5) {
      long var14 = var5;
      var14 = a ^ var14;
      long xorValue20 = var14 ^ 63254204702760L;
      long xorValue21 = var14 ^ 7239924127353L;
      long xorValue22 = var14 ^ 119607417051321L;

      this.appendFieldStart(stringBuffer28, xorValue21, var2);
      if (objectArray4 == null) {
         this.appendNullText(stringBuffer28, var2);
      } else {
         if (this.isFullDetail(xorValue22, var4)) {
            this.method_ba51f3029a22(stringBuffer28, xorValue20, var2, objectArray4);
         } else {
            this.method_55fb2212ff97(stringBuffer28, var2, objectArray4);
         }
      }

      this.appendFieldEnd(stringBuffer28, var2);
   }

   // Readable facade preserves dispatch through the legacy virtual entry.
   public void append(StringBuffer stringBuffer28, String var2, Object[] objectArray4, Boolean var4, long var5) {
      method_614c5a39b8a6(stringBuffer28, var2, objectArray4, var4, var5);
   }

   protected void method_ba51f3029a22(StringBuffer stringBuffer29, long var2, String var4, Object[] objectArray5) {
      long var11 = var2;

      var11 = a ^ var11;
      long xorValue23 = var11 ^ 36950601960999L;
      stringBuffer29.append(this.arrayStart);
      int var18 = 0;

      while (var18 < objectArray5.length) {
         Object var19 = objectArray5[var18];
         if (var18 > 0) {
            stringBuffer29.append(this.arraySeparator);
         }

         if (var11 >= 0L) {
            if (var19 == null) {
               this.appendNullText(stringBuffer29, var4);
               if (var11 <= 0L) {
                  continue;
               }
            } else {
               java.lang.Long var10007Arg0_ = null;

               final boolean arrayContentDetail2 = this.arrayContentDetail;
               var10007Arg0_ = new Long(xorValue23);

               this.appendInternal(var10007Arg0_, stringBuffer29, var4, var19, arrayContentDetail2);
            }
         }

         var18++;
      }

      stringBuffer29.append(this.arrayEnd);
   }

   protected void reflectionAppendArrayDetail(StringBuffer stringBuffer30, String var2, long var3, Object var5) {
      long var13 = var3;

      var13 = a ^ var13;
      long xorValue24 = var13 ^ 30172849415424L;

      stringBuffer30.append(this.arrayStart);
      int length2 = Array.getLength(var5);

      for (int var19 = 0; var19 < length2; var19++) {
         Object var20 = Array.get(var5, var19);
         if (var19 > 0) {
            stringBuffer30.append(this.arraySeparator);
         }

         if (var20 == null) {
            this.appendNullText(stringBuffer30, var2);
         } else {
            java.lang.Long var10007Arg0__ = null;

            final boolean arrayContentDetail3 = this.arrayContentDetail;
            var10007Arg0__ = new Long(xorValue24);

            this.appendInternal(var10007Arg0__, stringBuffer30, var2, var20, arrayContentDetail3);
         }
      }

      stringBuffer30.append(this.arrayEnd);
   }

   protected void method_55fb2212ff97(StringBuffer stringBuffer31, String var2, Object[] objectArray6) {
      this.appendSummarySize(stringBuffer31, var2, objectArray6.length);
   }

   public void method_8a09d0bb986f(StringBuffer stringBuffer32, long var2, String var4, long[] longArray, Boolean var6) {
      long var13 = var2;

      var13 = a ^ var13;
      long xorValue25 = var13 ^ 82723101977016L;
      long xorValue26 = var13 ^ 36702938441592L;
      long xorValue27 = var13 ^ 69082479051412L;
      Object var23 = null;

      this.appendFieldStart(stringBuffer32, xorValue25, var4);
      if (longArray == null) {
         this.appendNullText(stringBuffer32, var4);
         if (var13 <= 0L) {
            return;
         }
      } else {
         Object[] objectArray7 = (Object[])var23;
         if (var13 >= 0L) {
            if (this.isFullDetail(xorValue26, var6)) {
               this.method_161a3f71b434(stringBuffer32, xorValue27, var4, longArray);
               if (var13 <= 0L) {
                  return;
               }
            } else {
               Object[] objectArray8 = new Object[]{null, var4, longArray};
               objectArray7 = objectArray8;
               objectArray8[0] = stringBuffer32;
               Object[] objectArray9 = objectArray7;
               this.method_4b4075462831((StringBuffer)objectArray9[0], (String)objectArray9[1], (long[])objectArray9[2]);
            }
         } else {
            Object[] objectArray9 = objectArray7;
            this.method_4b4075462831((StringBuffer)objectArray9[0], (String)objectArray9[1], (long[])objectArray9[2]);
         }
      }

      this.appendFieldEnd(stringBuffer32, var4);
   }

   // Readable facade preserves dispatch through the legacy virtual entry.
   public void append(StringBuffer stringBuffer32, long var2, String var4, long[] longArray, Boolean var6) {
      method_8a09d0bb986f(stringBuffer32, var2, var4, longArray, var6);
   }

   protected void method_161a3f71b434(StringBuffer stringBuffer33, long var2, String var4, long[] longArray2) {
      long var13 = var2;

      var13 = a ^ var13;

      stringBuffer33.append(this.arrayStart);
      int var16 = 0;

      while (true) {
         if (var16 >= longArray2.length) {
            stringBuffer33.append(this.arrayEnd);
            if (var13 > 0L) {
               return;
            }
         }

         if (var16 > 0) {
            stringBuffer33.append(this.arraySeparator);
         }

         this.method_8ea46bcca95f(stringBuffer33, var4, longArray2[var16]);
         var16++;
      }
   }

   protected void method_4b4075462831(StringBuffer stringBuffer34, String var2, long[] longArray3) {
      this.appendSummarySize(stringBuffer34, var2, longArray3.length);
   }

   public void method_59667dda3802(StringBuffer stringBuffer35, String var2, int[] intArray, Boolean var4, long var5) {
      long var13 = var5;
      var13 = a ^ var13;
      long xorValue28 = var13 ^ 102310742556181L;
      long xorValue29 = var13 ^ 63798993519941L;
      long xorValue30 = var13 ^ 88354806336389L;

      this.appendFieldStart(stringBuffer35, xorValue29, var2);
      if (intArray == null) {
         this.appendNullText(stringBuffer35, var2);
      } else {
         if (this.isFullDetail(xorValue30, var4)) {
            this.method_bedf6ee754da(stringBuffer35, var2, xorValue28, intArray);
         } else {
            this.method_7fe391fcf872(stringBuffer35, var2, intArray);
         }
      }

      this.appendFieldEnd(stringBuffer35, var2);
   }

   // Readable facade preserves dispatch through the legacy virtual entry.
   public void append(StringBuffer stringBuffer35, String var2, int[] intArray, Boolean var4, long var5) {
      method_59667dda3802(stringBuffer35, var2, intArray, var4, var5);
   }

   protected void method_bedf6ee754da(StringBuffer stringBuffer36, String var2, long var3, int[] intArray2) {
      long var12 = var3;

      var12 = a ^ var12;
      stringBuffer36.append(this.arrayStart);

      int var16 = 0;

      while (true) {
         if (var16 >= intArray2.length) {
            stringBuffer36.append(this.arrayEnd);
            if (var12 >= 0L) {
               return;
            }
         }

         if (var16 > 0) {
            stringBuffer36.append(this.arraySeparator);
         }

         this.method_4ed6ced0fe11(stringBuffer36, var2, intArray2[var16]);
         var16++;
      }
   }

   protected void method_7fe391fcf872(StringBuffer stringBuffer37, String var2, int[] intArray3) {
      this.appendSummarySize(stringBuffer37, var2, intArray3.length);
   }

   public void method_faf46c35252c(long var1, StringBuffer stringBuffer38, String var4, short[] shortArray, Boolean var6) {
      long var14 = var1;

      var14 = a ^ var14;
      long xorValue31 = var14 ^ 15575555972585L;
      long xorValue32 = var14 ^ 110464947917609L;
      long xorValue33 = var14 ^ 117543293312575L;
      Object var23 = null;

      this.appendFieldStart(stringBuffer38, xorValue31, var4);
      if (shortArray == null) {
         this.appendNullText(stringBuffer38, var4);
         if (var14 <= 0L) {
            return;
         }
      } else {
         Object[] objectArray10 = (Object[])var23;
         if (var14 >= 0L) {
            if (this.isFullDetail(xorValue32, var6)) {
               this.method_f92e5bed44a1(stringBuffer38, var4, shortArray, xorValue33);
               if (var14 <= 0L) {
                  return;
               }
            } else {
               Object[] objectArray11 = new Object[]{null, var4, shortArray};
               objectArray10 = objectArray11;
               objectArray11[0] = stringBuffer38;
               Object[] objectArray12 = objectArray10;
               this.method_63117baac9ad((StringBuffer)objectArray12[0], (String)objectArray12[1], (short[])objectArray12[2]);
            }
         } else {
            Object[] objectArray12 = objectArray10;
            this.method_63117baac9ad((StringBuffer)objectArray12[0], (String)objectArray12[1], (short[])objectArray12[2]);
         }
      }

      this.appendFieldEnd(stringBuffer38, var4);
   }

   // Readable facade preserves dispatch through the legacy virtual entry.
   public void append(long var1, StringBuffer stringBuffer38, String var4, short[] shortArray, Boolean var6) {
      method_faf46c35252c(var1, stringBuffer38, var4, shortArray, var6);
   }

   protected void method_f92e5bed44a1(StringBuffer stringBuffer39, String var2, short[] shortArray2, long var4) {
      long var10 = var4;
      var10 = a ^ var10;

      stringBuffer39.append(this.arrayStart);
      int var16 = 0;

      while (true) {
         if (var16 >= shortArray2.length) {
            stringBuffer39.append(this.arrayEnd);
            if (var10 >= 0L) {
               return;
            }
         }

         if (var16 > 0) {
            stringBuffer39.append(this.arraySeparator);
         }

         this.method_3b59fec30e80(stringBuffer39, var2, (((int)shortArray2[var16])));
         var16++;
      }
   }

   protected void method_63117baac9ad(StringBuffer stringBuffer40, String var2, short[] shortArray3) {
      this.appendSummarySize(stringBuffer40, var2, shortArray3.length);
   }

   public void method_02770f516353(StringBuffer stringBuffer41, String var2, byte[] byteArray, long var4, Boolean var6) {
      long var11 = var4;

      var11 = a ^ var11;
      long xorValue34 = var11 ^ 22003625160393L;
      long xorValue35 = var11 ^ 3191337802255L;
      long xorValue36 = var11 ^ 138946331992073L;
      Object var23 = null;

      this.appendFieldStart(stringBuffer41, xorValue34, var2);
      if (byteArray == null) {
         this.appendNullText(stringBuffer41, var2);
         if (var11 < 0L) {
            return;
         }
      } else {
         Object[] objectArray13 = (Object[])var23;
         if (var11 >= 0L) {
            if (this.isFullDetail(xorValue36, var6)) {
               this.method_ff4c3e1d5f91(xorValue35, stringBuffer41, var2, byteArray);
               if (var11 <= 0L) {
                  return;
               }
            } else {
               Object[] objectArray14 = new Object[]{null, var2, byteArray};
               objectArray13 = objectArray14;
               objectArray14[0] = stringBuffer41;
               Object[] objectArray15 = objectArray13;
               this.method_bf0e3b30efd5((StringBuffer)objectArray15[0], (String)objectArray15[1], (byte[])objectArray15[2]);
            }
         } else {
            Object[] objectArray15 = objectArray13;
            this.method_bf0e3b30efd5((StringBuffer)objectArray15[0], (String)objectArray15[1], (byte[])objectArray15[2]);
         }
      }

      this.appendFieldEnd(stringBuffer41, var2);
   }

   // Readable facade preserves dispatch through the legacy virtual entry.
   public void append(StringBuffer stringBuffer41, String var2, byte[] byteArray, long var4, Boolean var6) {
      method_02770f516353(stringBuffer41, var2, byteArray, var4, var6);
   }

   protected void method_ff4c3e1d5f91(long var1, StringBuffer stringBuffer42, String var4, byte[] byteArray2) {
      long var13 = var1;

      var13 = a ^ var13;

      stringBuffer42.append(this.arrayStart);
      int var16 = 0;

      while (true) {
         if (var16 >= byteArray2.length) {
            stringBuffer42.append(this.arrayEnd);
            if (var13 >= 0L) {
               return;
            }
         }

         if (var16 > 0) {
            stringBuffer42.append(this.arraySeparator);
         }

         this.method_ce37ec8b21e3(stringBuffer42, var4, (((int)byteArray2[var16])));
         var16++;
      }
   }

   protected void method_bf0e3b30efd5(StringBuffer stringBuffer43, String var2, byte[] byteArray3) {
      this.appendSummarySize(stringBuffer43, var2, byteArray3.length);
   }

   public void method_2e9495423dc4(StringBuffer stringBuffer44, long var2, String var4, char[] charArray, Boolean var6) {
      long var15 = var2;

      var15 = a ^ var15;
      long xorValue37 = var15 ^ 104286974449538L;
      long xorValue38 = var15 ^ 37906405393425L;
      long xorValue39 = var15 ^ 57745240824130L;
      Object var23 = null;

      this.appendFieldStart(stringBuffer44, xorValue37, var4);
      if (charArray == null) {
         this.appendNullText(stringBuffer44, var4);
         if (var15 <= 0L) {
            return;
         }
      } else {
         Object[] objectArray16 = (Object[])var23;
         if (var15 >= 0L) {
            if (this.isFullDetail(xorValue39, var6)) {
               this.method_46f60eca5c74(stringBuffer44, var4, charArray, xorValue38);
            } else {
               Object[] objectArray17 = new Object[]{null, var4, charArray};
               objectArray16 = objectArray17;
               objectArray17[0] = stringBuffer44;
               Object[] objectArray18 = objectArray16;
               this.method_e17e067ec85b((StringBuffer)objectArray18[0], (String)objectArray18[1], (char[])objectArray18[2]);
            }
         } else {
            Object[] objectArray18 = objectArray16;
            this.method_e17e067ec85b((StringBuffer)objectArray18[0], (String)objectArray18[1], (char[])objectArray18[2]);
         }
      }

      this.appendFieldEnd(stringBuffer44, var4);
   }

   // Readable facade preserves dispatch through the legacy virtual entry.
   public void append(StringBuffer stringBuffer44, long var2, String var4, char[] charArray, Boolean var6) {
      method_2e9495423dc4(stringBuffer44, var2, var4, charArray, var6);
   }

   protected void method_46f60eca5c74(StringBuffer stringBuffer45, String var2, char[] charArray2, long var4) {
      long var11 = var4;
      var11 = a ^ var11;

      stringBuffer45.append(this.arrayStart);
      int var16 = 0;

      while (true) {
         if (var16 >= charArray2.length) {
            stringBuffer45.append(this.arrayEnd);
            if (var11 >= 0L) {
               return;
            }
         }

         if (var16 > 0) {
            stringBuffer45.append(this.arraySeparator);
         }

         this.method_3bec7495237b(stringBuffer45, var2, (((int)charArray2[var16])));
         var16++;
      }
   }

   protected void method_e17e067ec85b(StringBuffer stringBuffer46, String var2, char[] charArray3) {
      this.appendSummarySize(stringBuffer46, var2, charArray3.length);
   }

   public void method_06ebb690ab46(StringBuffer stringBuffer47, String var2, long var3, double[] doubleArray, Boolean var6) {
      long var14 = var3;

      var14 = a ^ var14;
      long xorValue40 = var14 ^ 25047619538826L;
      long xorValue41 = var14 ^ 36320002516087L;
      long xorValue42 = var14 ^ 82830597630647L;
      Object var23 = null;

      this.appendFieldStart(stringBuffer47, xorValue41, var2);
      if (doubleArray == null) {
         this.appendNullText(stringBuffer47, var2);
         if (var14 < 0L) {
            return;
         }
      } else {
         Object[] objectArray19 = (Object[])var23;
         if (var14 > 0L) {
            if (this.isFullDetail(xorValue42, var6)) {
               this.method_a02858cd9f97(stringBuffer47, var2, doubleArray, xorValue40);
            } else {
               Object[] objectArray20 = new Object[]{null, var2, doubleArray};
               objectArray19 = objectArray20;
               objectArray20[0] = stringBuffer47;
               Object[] objectArray21 = objectArray19;
               this.method_a3d397ef3c34((StringBuffer)objectArray21[0], (String)objectArray21[1], (double[])objectArray21[2]);
            }
         } else {
            Object[] objectArray21 = objectArray19;
            this.method_a3d397ef3c34((StringBuffer)objectArray21[0], (String)objectArray21[1], (double[])objectArray21[2]);
         }
      }

      this.appendFieldEnd(stringBuffer47, var2);
   }

   // Readable facade preserves dispatch through the legacy virtual entry.
   public void append(StringBuffer stringBuffer47, String var2, long var3, double[] doubleArray, Boolean var6) {
      method_06ebb690ab46(stringBuffer47, var2, var3, doubleArray, var6);
   }

   protected void method_a02858cd9f97(StringBuffer stringBuffer48, String var2, double[] doubleArray2, long var4) {
      long var11 = var4;
      var11 = a ^ var11;

      stringBuffer48.append(this.arrayStart);
      int var16 = 0;

      while (true) {
         if (var16 >= doubleArray2.length) {
            stringBuffer48.append(this.arrayEnd);
            if (var11 > 0L) {
               return;
            }
         }

         if (var16 > 0) {
            stringBuffer48.append(this.arraySeparator);
         }

         this.method_d0c659bde917(stringBuffer48, var2, doubleArray2[var16]);
         var16++;
      }
   }

   protected void method_a3d397ef3c34(StringBuffer stringBuffer49, String var2, double[] doubleArray3) {
      this.appendSummarySize(stringBuffer49, var2, doubleArray3.length);
   }

   public void append(long var1, StringBuffer stringBuffer50, String var4, float[] floatArray, Boolean var6) {
      long var12 = var1;

      var12 = a ^ var12;
      long xorValue43 = var12 ^ 60477954174322L;
      long xorValue44 = var12 ^ 123334741909L;
      long xorValue45 = var12 ^ 116829013066069L;
      Object var23 = null;

      this.appendFieldStart(stringBuffer50, xorValue44, var4);
      if (floatArray == null) {
         this.appendNullText(stringBuffer50, var4);
         if (var12 < 0L) {
            return;
         }
      } else {
         Object[] objectArray22 = (Object[])var23;
         if (var12 >= 0L) {
            if (this.isFullDetail(xorValue45, var6)) {
               this.method_b012e15fe050(stringBuffer50, xorValue43, var4, floatArray);
            } else {
               Object[] objectArray23 = new Object[]{null, var4, floatArray};
               objectArray22 = objectArray23;
               objectArray23[0] = stringBuffer50;
               Object[] objectArray24 = objectArray22;
               this.method_aa1ca376e087((StringBuffer)objectArray24[0], (String)objectArray24[1], (float[])objectArray24[2]);
            }
         } else {
            Object[] objectArray24 = objectArray22;
            this.method_aa1ca376e087((StringBuffer)objectArray24[0], (String)objectArray24[1], (float[])objectArray24[2]);
         }
      }

      this.appendFieldEnd(stringBuffer50, var4);
   }

   protected void method_b012e15fe050(StringBuffer stringBuffer51, long var2, String var4, float[] floatArray2) {
      long var11 = var2;

      var11 = a ^ var11;

      stringBuffer51.append(this.arrayStart);
      int var16 = 0;

      while (true) {
         if (var16 >= floatArray2.length) {
            stringBuffer51.append(this.arrayEnd);
            if (var11 > 0L) {
               return;
            }
         }

         if (var16 > 0) {
            stringBuffer51.append(this.arraySeparator);
         }

         this.method_e7fe8df01356(stringBuffer51, var4, floatArray2[var16]);
         var16++;
      }
   }

   protected void method_aa1ca376e087(StringBuffer stringBuffer52, String var2, float[] floatArray3) {
      this.appendSummarySize(stringBuffer52, var2, floatArray3.length);
   }

   public void method_c5804d4998a8(long var1, StringBuffer stringBuffer53, String var4, boolean[] booleanArray, Boolean var6) {
      long var14 = var1;

      var14 = a ^ var14;
      long xorValue46 = var14 ^ 49004825332786L;
      long xorValue47 = var14 ^ 77842988974834L;
      long xorValue48 = var14 ^ 35441672805782L;
      Object var23 = null;

      this.appendFieldStart(stringBuffer53, xorValue46, var4);
      if (booleanArray == null) {
         this.appendNullText(stringBuffer53, var4);
         if (var14 <= 0L) {
            return;
         }
      } else {
         Object[] objectArray25 = (Object[])var23;
         if (var14 >= 0L) {
            if (this.isFullDetail(xorValue47, var6)) {
               this.method_52e2f141788f(stringBuffer53, xorValue48, var4, booleanArray);
            } else {
               Object[] objectArray26 = new Object[]{null, var4, booleanArray};
               objectArray25 = objectArray26;
               objectArray26[0] = stringBuffer53;
               Object[] objectArray27 = objectArray25;
               this.method_9a3dfa69b263((StringBuffer)objectArray27[0], (String)objectArray27[1], (boolean[])objectArray27[2]);
            }
         } else {
            Object[] objectArray27 = objectArray25;
            this.method_9a3dfa69b263((StringBuffer)objectArray27[0], (String)objectArray27[1], (boolean[])objectArray27[2]);
         }
      }

      this.appendFieldEnd(stringBuffer53, var4);
   }

   // Readable facade preserves dispatch through the legacy virtual entry.
   public void append(long var1, StringBuffer stringBuffer53, String var4, boolean[] booleanArray, Boolean var6) {
      method_c5804d4998a8(var1, stringBuffer53, var4, booleanArray, var6);
   }

   protected void method_52e2f141788f(StringBuffer stringBuffer54, long var2, String var4, boolean[] booleanArray2) {
      long var11 = var2;

      var11 = a ^ var11;
      stringBuffer54.append(this.arrayStart);

      int var16 = 0;

      while (true) {
         if (var16 >= booleanArray2.length) {
            stringBuffer54.append(this.arrayEnd);
            if (var11 >= 0L) {
               return;
            }
         }

         if (var16 > 0) {
            stringBuffer54.append(this.arraySeparator);
         }

         this.method_7b3a28bc9a13(stringBuffer54, var4, booleanArray2[var16]);
         var16++;
      }
   }

   protected void method_9a3dfa69b263(StringBuffer stringBuffer55, String var2, boolean[] booleanArray3) {
      this.appendSummarySize(stringBuffer55, var2, booleanArray3.length);
   }

   protected void appendClassName(StringBuffer stringBuffer56, long var2, Object var4) {
      long var9 = var2;

      var9 = a ^ var9;
      long xorValue49 = var9 ^ 25010247654213L;
      long xorValue50 = var9 ^ 96593979121741L;
      if (!(this.useClassName)) { return; }

      register(xorValue50, var4);
      if (this.useShortClassName) {
         final java.lang.Class javaType2 = var4.getClass();

         stringBuffer56.append(this.getShortClassName(javaType2, xorValue49));
      } else {
         stringBuffer56.append(var4.getClass().getName());
      }
   }

   protected void appendIdentityHashCode(StringBuffer stringBuffer57, Object var2, long var3) {
      long var9 = var3;
      var9 = a ^ var9;
      long xorValue51 = var9 ^ 77640446905448L;

      if ((!(this.isUseIdentityHashCode()) || var2 == null)) { return; }

      register(xorValue51, var2);
      stringBuffer57.append('@');
      stringBuffer57.append(Integer.toHexString(System.identityHashCode(var2)));
   }

   protected void appendContentStart(StringBuffer stringBuffer58) {
      stringBuffer58.append(this.contentStart);
   }

   protected void appendContentEnd(StringBuffer stringBuffer59) {
      stringBuffer59.append(this.contentEnd);
   }

   protected void appendNullText(StringBuffer stringBuffer60, String var2) {
      stringBuffer60.append(this.nullText);
   }

   protected void appendFieldSeparator(StringBuffer stringBuffer61) {
      stringBuffer61.append(this.fieldSeparator);
   }

   protected void appendFieldStart(StringBuffer stringBuffer62, long var2, String var4) { if ((!(this.useFieldNames) || var4 == null)) { return; }

      stringBuffer62.append(var4);
      stringBuffer62.append(this.fieldNameValueSeparator);
   }

   protected void appendFieldEnd(StringBuffer stringBuffer63, String var2) {
      this.appendFieldSeparator(stringBuffer63);
   }

   protected void appendSummarySize(StringBuffer stringBuffer64, String var2, int var3) {
      stringBuffer64.append(this.sizeStartText);
      stringBuffer64.append(var3);
      stringBuffer64.append(this.sizeEndText);
   }

   protected boolean isFullDetail(long var1, Boolean var3) {
      return var3 == null ? this.defaultFullDetail : var3;
   }

   protected String getShortClassName(Class javaType3, long var2) {
      long var9 = var2;
      var9 = a ^ var9;
      long xorValue52 = var9 ^ 115263789387147L;

      return ClassUtils.method_56ecbb28e387(javaType3, xorValue52);
   }

   protected boolean isUseClassName() {
      return this.useClassName;
   }

   protected void setUseClassName(boolean useClassName2) {
      this.useClassName = useClassName2;
   }

   protected boolean isUseShortClassName() {
      return this.useShortClassName;
   }

   /** @deprecated */
   protected boolean isShortClassName() {
      return this.useShortClassName;
   }

   protected void setUseShortClassName(boolean useShortClassName2) {
      this.useShortClassName = useShortClassName2;
   }

   /** @deprecated */
   protected void setShortClassName(boolean useShortClassName3) {
      this.useShortClassName = useShortClassName3;
   }

   protected boolean isUseIdentityHashCode() {
      return this.useIdentityHashCode;
   }

   protected void setUseIdentityHashCode(boolean useIdentityHashCode2) {
      this.useIdentityHashCode = useIdentityHashCode2;
   }

   protected boolean isUseFieldNames() {
      return this.useFieldNames;
   }

   protected void setUseFieldNames(boolean useFieldNames2) {
      this.useFieldNames = useFieldNames2;
   }

   protected boolean isDefaultFullDetail() {
      return this.defaultFullDetail;
   }

   protected void setDefaultFullDetail(boolean defaultFullDetail2) {
      this.defaultFullDetail = defaultFullDetail2;
   }

   protected boolean isArrayContentDetail() {
      return this.arrayContentDetail;
   }

   protected void setArrayContentDetail(boolean arrayContentDetail4) {
      this.arrayContentDetail = arrayContentDetail4;
   }

   protected String getArrayStart() {
      return this.arrayStart;
   }

   protected void setArrayStart(long var1, String var3) {
      String arrayStart2 = var3;
      if (arrayStart2 == null) {
         arrayStart2 = "";
      }

      this.arrayStart = arrayStart2;
   }

   protected String getArrayEnd() {
      return this.arrayEnd;
   }

   protected void setArrayEnd(String var1, long var2) {
      String arrayEnd2 = var1;
      if (arrayEnd2 == null) {
         arrayEnd2 = "";
      }

      this.arrayEnd = arrayEnd2;
   }

   protected String getArraySeparator() {
      return this.arraySeparator;
   }

   protected void setArraySeparator(long var1, String var3) {
      String arraySeparator2 = var3;
      if (arraySeparator2 == null) {
         arraySeparator2 = "";
      }

      this.arraySeparator = arraySeparator2;
   }

   protected String getContentStart() {
      return this.contentStart;
   }

   protected void setContentStart(String var1, long var2) {
      String contentStart2 = var1;

      if (var2 < 0L) { return; }

      if (contentStart2 == null) {
         contentStart2 = "";
      }

      this.contentStart = contentStart2;
   }

   protected String getContentEnd() {
      return this.contentEnd;
   }

   protected void setContentEnd(String var1, long var2) {
      String contentEnd2 = var1;

      if (var2 < 0L) { return; }

      if (contentEnd2 == null) {
         contentEnd2 = "";
      }

      this.contentEnd = contentEnd2;
   }

   protected String getFieldNameValueSeparator() {
      return this.fieldNameValueSeparator;
   }

   protected void setFieldNameValueSeparator(long var1, String var3) {
      String fieldNameValueSeparator2 = var3;
      if (fieldNameValueSeparator2 == null) {
         fieldNameValueSeparator2 = "";
      }

      this.fieldNameValueSeparator = fieldNameValueSeparator2;
   }

   protected String getFieldSeparator() {
      return this.fieldSeparator;
   }

   protected void setFieldSeparator(String var1, long var2) {
      String fieldSeparator2 = var1;

      if (var2 < 0L) { return; }

      if (fieldSeparator2 == null) {
         fieldSeparator2 = "";
      }

      this.fieldSeparator = fieldSeparator2;
   }

   protected boolean isFieldSeparatorAtStart() {
      return this.fieldSeparatorAtStart;
   }

   protected void setFieldSeparatorAtStart(boolean fieldSeparatorAtStart2) {
      this.fieldSeparatorAtStart = fieldSeparatorAtStart2;
   }

   protected boolean isFieldSeparatorAtEnd() {
      return this.fieldSeparatorAtEnd;
   }

   protected void setFieldSeparatorAtEnd(boolean fieldSeparatorAtEnd2) {
      this.fieldSeparatorAtEnd = fieldSeparatorAtEnd2;
   }

   protected String getNullText() {
      return this.nullText;
   }

   protected void setNullText(String var1, long var2) {
      String nullText2 = var1;
      if (nullText2 == null) {
         nullText2 = "";
      }

      this.nullText = nullText2;
   }

   protected String getSizeStartText() {
      return this.sizeStartText;
   }

   protected void setSizeStartText(long var1, String var3) {
      String sizeStartText2 = var3;
      if (sizeStartText2 == null) {
         sizeStartText2 = "";
      }

      this.sizeStartText = sizeStartText2;
   }

   protected String getSizeEndText() {
      return this.sizeEndText;
   }

   protected void setSizeEndText(String var1, long var2) {
      String sizeEndText2 = var1;
      if (sizeEndText2 == null) {
         sizeEndText2 = "";
      }

      this.sizeEndText = sizeEndText2;
   }

   protected String getSummaryObjectStartText() {
      return this.summaryObjectStartText;
   }

   protected void setSummaryObjectStartText(String var1, long var2) {
      String summaryObjectStartText2 = var1;
      if (summaryObjectStartText2 == null) {
         summaryObjectStartText2 = "";
      }

      this.summaryObjectStartText = summaryObjectStartText2;
   }

   protected String getSummaryObjectEndText() {
      return this.summaryObjectEndText;
   }

   protected void setSummaryObjectEndText(long var1, String var3) {
      String summaryObjectEndText2 = var3;
      if (summaryObjectEndText2 == null) {
         summaryObjectEndText2 = "";
      }

      this.summaryObjectEndText = summaryObjectEndText2;
   }

   public static void setToStringStyleControlState(String[] stringArray) {
      Vulcan_I = stringArray;
   }

   // Legacy entry retained for reflective and external callers.
   public static void method_39ee2a2ef8ee(String[] stringArray) {
      setToStringStyleControlState(stringArray);
   }

   public static String[] getToStringStyleControlState() {
      return Vulcan_I;
   }

   // Legacy entry retained for reflective and external callers.
   public static String[] method_400b16277ed4() {
      return getToStringStyleControlState();
   }

   private static RuntimeException a(RuntimeException runtimeException) {
      return runtimeException;
   }

   @SuppressWarnings("unchecked")
   private static <E extends Throwable> RuntimeException __rethrowRecovered35(Throwable failure) throws E { throw (E)failure; }
}
