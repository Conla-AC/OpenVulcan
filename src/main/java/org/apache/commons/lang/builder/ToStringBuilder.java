package org.apache.commons.lang.builder;
import org.apache.commons.lang.BooleanUtils;
import org.apache.commons.lang.ObjectUtils;

public class ToStringBuilder {
   private static volatile ToStringStyle defaultStyle = ToStringStyle.DEFAULT_STYLE;
   private final StringBuffer buffer;
   private final Object object;
   private final ToStringStyle style;
   private static final long b = 58288877188077L;
   private static final String c = "The style must not be null";

   public static ToStringStyle getDefaultStyle() {
      return defaultStyle;
   }

   public static void setDefaultStyle(long var0, ToStringStyle toStringStyle) {
      if (toStringStyle == null) {
         throw new IllegalArgumentException("The style must not be null");
      }

      defaultStyle = toStringStyle;
   }

   public static String reflectionToString(Object var0) {
      return ReflectionToStringBuilder.method_e941610a0dfc(var0);
   }

   // Legacy entry retained for reflective and external callers.
   public static String method_4f9b37cd9bc9(Object var0) {
      return reflectionToString(var0);
   }

   public static String reflectionToString(Object var0, ToStringStyle toStringStyle) {
      return ReflectionToStringBuilder.toString(var0, toStringStyle);
   }

   // Legacy entry retained for reflective and external callers.
   public static String method_59c2fa49f8a1(Object var0, ToStringStyle toStringStyle) {
      return reflectionToString(var0, toStringStyle);
   }

   public static String reflectionToString(Object var0, ToStringStyle toStringStyle, boolean var2) {
      final boolean var10006Arg3 = false;
      final java.lang.Object var10006Arg4 = null;
      java.lang.Boolean var10006Arg2 = new Boolean(var2);

      return ReflectionToStringBuilder.method_898ee11e4119(var0, toStringStyle, var10006Arg2, var10006Arg3, (Class)var10006Arg4);
   }

   public static String method_dc6730215781(Object var0, ToStringStyle toStringStyle, boolean var2, Class javaType) {
      final boolean var10006Arg3_ = false;

      java.lang.Boolean var10006Arg2_ = new Boolean(var2);

      return ReflectionToStringBuilder.method_898ee11e4119(var0, toStringStyle, var10006Arg2_, var10006Arg3_, javaType);
   }

   public ToStringBuilder(Object var1) {
      this(var1, null, null);
   }

   public ToStringBuilder(Object var1, ToStringStyle toStringStyle) {
      this(var1, toStringStyle, null);
   }

   public ToStringBuilder(Object object2, ToStringStyle toStringStyle, StringBuffer buffer2) {
      super();

      long xorValue = (b ^ 93943454974326L) ^ 119989046723259L;

      if (toStringStyle == null) {
         toStringStyle = getDefaultStyle();
      }

      if (buffer2 == null) {
         buffer2 = new StringBuffer(512);
      }

      this.buffer = buffer2;
      this.style = toStringStyle;
      this.object = object2;

      toStringStyle.appendStart(buffer2, xorValue, object2);
   }

   public ToStringBuilder method_e75b2c7f73b2(boolean var1, long var2) {
      long var8 = var2;
      var8 = b ^ var8;
      long xorValue2 = var8 ^ 116438962894612L;

      final java.lang.Object var10006Arg2__ = null;

      java.lang.Long var10006Arg0__ = new Long(xorValue2);

      this.style.method_7c2358857c66(var10006Arg0__, this.buffer, (String)var10006Arg2__, var1);
      return this;
   }

   public ToStringBuilder method_ac7d88fc4955(boolean[] booleanArray, long var2) {
      long var8 = var2;
      var8 = b ^ var8;
      long xorValue3 = var8 ^ 62197941549453L;

      this.style.append((long)(xorValue3), (java.lang.StringBuffer)(this.buffer), (java.lang.String)((String)null), (boolean[])(booleanArray), (java.lang.Boolean)((Boolean)null));
      return this;
   }

   public ToStringBuilder method_e99b92db43be(long var1, int var3) {
      long var9 = var1;

      var9 = b ^ var9;
      long xorValue4 = var9 ^ 24814970119337L;

      final java.lang.Object var10006Arg2___ = null;

      java.lang.Long var10006Arg1___ = new Long(xorValue4);

      this.style.method_62577993e7f6(this.buffer, var10006Arg1___, (String)var10006Arg2___, var3);
      return this;
   }

   public ToStringBuilder method_3a5269af36ca(long var1, byte[] byteArray) {
      long var8 = var1;

      var8 = b ^ var8;
      long xorValue5 = var8 ^ 59959291361183L;

      this.style.append((java.lang.StringBuffer)(this.buffer), (java.lang.String)((String)null), (byte[])(byteArray), (long)(xorValue5), (java.lang.Boolean)((Boolean)null));
      return this;
   }

   public ToStringBuilder method_ee4476c28652(int var1, long var2) {
      long var9 = var2;
      var9 = b ^ var9;
      long xorValue6 = var9 ^ 131251672523766L;

      java.lang.Long var10006Arg2____ = new Long(xorValue6);
      java.lang.Object var10006Arg1____ = null;

      this.style.method_8cee39884617(this.buffer, (String)var10006Arg1____, var10006Arg2____, var1);
      return this;
   }

   public ToStringBuilder method_5a430762592f(char[] charArray, long var2) {
      long var8 = var2;
      var8 = b ^ var8;
      long xorValue7 = var8 ^ 7517938271244L;

      this.style.append((java.lang.StringBuffer)(this.buffer), (long)(xorValue7), (java.lang.String)((String)null), (char[])(charArray), (java.lang.Boolean)((Boolean)null));
      return this;
   }

   public ToStringBuilder method_331aca9be883(double var1, long var3) {
      long var11 = var3;
      var11 = b ^ var11;
      long xorValue8 = var11 ^ 72479362508304L;

      final java.lang.Object var10006Arg2_____ = null;

      java.lang.Long var10006Arg0_____ = new Long(xorValue8);

      this.style.method_c8a0fe7bd2e9(var10006Arg0_____, this.buffer, (String)var10006Arg2_____, var1);
      return this;
   }

   public ToStringBuilder method_0fd119d519d5(double[] doubleArray, long var2) {
      long var9 = var2;
      var9 = b ^ var9;
      long xorValue9 = var9 ^ 39538128838844L;

      this.style.append((java.lang.StringBuffer)(this.buffer), (java.lang.String)((String)null), (long)(xorValue9), (double[])(doubleArray), (java.lang.Boolean)((Boolean)null));
      return this;
   }

   public ToStringBuilder method_dfbbc7e71bb5(long var1, float var3) {
      long var8 = var1;

      var8 = b ^ var8;
      long xorValue10 = var8 ^ 82803542742369L;

      java.lang.Float var10006Arg2______ = new Float(var3);
      java.lang.Object var10006Arg1______ = null;

      this.style.method_5e6f36dc045c(this.buffer, (String)var10006Arg1______, var10006Arg2______, xorValue10);
      return this;
   }

   public ToStringBuilder method_9ae335f30994(long var1, float[] floatArray) {
      long var9 = var1;

      var9 = b ^ var9;
      long xorValue11 = var9 ^ 70541516005705L;

      this.style.append(xorValue11, this.buffer, (String)null, floatArray, (Boolean)null);
      return this;
   }

   // Readable facade preserves dispatch through the legacy virtual entry.
   public ToStringBuilder append(long var1, float[] floatArray) {
      return method_9ae335f30994(var1, floatArray);
   }

   public ToStringBuilder method_47f0049c5fbe(long var1, int var3) {
      long var9 = var1;

      var9 = b ^ var9;
      long xorValue12 = var9 ^ 55136444330352L;

      final java.lang.Object var10006Arg2_______ = null;

      java.lang.Long var10006Arg0_______ = new Long(xorValue12);

      this.style.method_8e002d680cab(var10006Arg0_______, this.buffer, (String)var10006Arg2_______, var3);
      return this;
   }

   public ToStringBuilder method_440d8b2a51c8(long var1, int[] intArray) {
      long var8 = var1;

      var8 = b ^ var8;
      long xorValue13 = var8 ^ 61141696482810L;

      this.style.append((java.lang.StringBuffer)(this.buffer), (java.lang.String)((String)null), (int[])(intArray), (java.lang.Boolean)((Boolean)null), (long)(xorValue13));
      return this;
   }

   public ToStringBuilder method_b709c7ef2dd2(long var1, long var3) {
      long var11 = var3;
      var11 = b ^ var11;
      long xorValue14 = var11 ^ 2228586414931L;

      java.lang.Long var10006Arg2________ = new Long(var1);
      java.lang.Object var10006Arg1________ = null;

      this.style.method_de180fe1a74a(this.buffer, (String)var10006Arg1________, var10006Arg2________, xorValue14);
      return this;
   }

   public ToStringBuilder method_4e08dce3e523(long[] longArray, long var2) {
      long var9 = var2;
      var9 = b ^ var9;
      long xorValue15 = var9 ^ 37666859752962L;

      this.style.append((java.lang.StringBuffer)(this.buffer), (long)(xorValue15), (java.lang.String)((String)null), (long[])(longArray), (java.lang.Boolean)((Boolean)null));
      return this;
   }

   public ToStringBuilder method_d32ae089a342(long var1, Object var3) {
      long var9 = var1;

      var9 = b ^ var9;
      long xorValue16 = var9 ^ 12003083476712L;

      this.style.append((long)(xorValue16), (java.lang.StringBuffer)(this.buffer), (java.lang.String)((String)null), (java.lang.Object)(var3), (java.lang.Boolean)((Boolean)null));
      return this;
   }

   public ToStringBuilder method_4dfc13d5c013(Object[] objectArray, long var2) {
      long var9 = var2;
      var9 = b ^ var9;
      long xorValue17 = var9 ^ 15561417565834L;

      this.style.append((java.lang.StringBuffer)(this.buffer), (java.lang.String)((String)null), (java.lang.Object[])(objectArray), (java.lang.Boolean)((Boolean)null), (long)(xorValue17));
      return this;
   }

   // Readable facade preserves dispatch through the legacy virtual entry.
   public ToStringBuilder append(Object[] objectArray, long var2) {
      return method_4dfc13d5c013(objectArray, var2);
   }

   public ToStringBuilder method_7ab02c59a6d3(int var1, long var2) {
      long var8 = var2;
      var8 = b ^ var8;
      long xorValue18 = var8 ^ 33252496950873L;

      java.lang.Integer var10006Arg2_________ = new Integer(var1);
      java.lang.Object var10006Arg1_________ = null;

      this.style.method_69384d0846eb(this.buffer, (String)var10006Arg1_________, var10006Arg2_________, xorValue18);
      return this;
   }

   public ToStringBuilder method_28a1b6764f87(long var1, short[] shortArray) {
      long var8 = var1;

      var8 = b ^ var8;
      long xorValue19 = var8 ^ 48291028340114L;

      this.style.append((long)(xorValue19), (java.lang.StringBuffer)(this.buffer), (java.lang.String)((String)null), (short[])(shortArray), (java.lang.Boolean)((Boolean)null));
      return this;
   }

   public ToStringBuilder append(String var1, long var2, boolean var4) {
      long var10 = var2;

      var10 = b ^ var10;
      long xorValue20 = var10 ^ 126731867642740L;

      java.lang.Long var10006Arg0__________ = new Long(xorValue20);

      this.style.method_7c2358857c66(var10006Arg0__________, this.buffer, var1, var4);
      return this;
   }

   public ToStringBuilder method_68f5af42cc13(String var1, long var2, boolean[] booleanArray2) {
      long var9 = var2;

      var9 = b ^ var9;
      long xorValue21 = var9 ^ 87448938560457L;

      this.style.append((long)(xorValue21), (java.lang.StringBuffer)(this.buffer), (java.lang.String)(var1), (boolean[])(booleanArray2), (java.lang.Boolean)((Boolean)null));
      return this;
   }

   public ToStringBuilder method_e18052f1ed4a(String var1, boolean[] booleanArray3, long var3, boolean var5) {
      long var11 = var3;

      var11 = b ^ var11;
      long xorValue22 = var11 ^ 124869191576160L;
      long xorValue23 = var11 ^ 48511305741305L;

      java.lang.Long var10008Arg0 = new Long(xorValue22);

      this.style.append((long)(xorValue23), (java.lang.StringBuffer)(this.buffer), (java.lang.String)(var1), (boolean[])(booleanArray3), (java.lang.Boolean)(BooleanUtils.method_dcb7879f918d(var10008Arg0, var5)));
      return this;
   }

   public ToStringBuilder method_5ff594a14b36(String var1, long var2, int var4) {
      long var10 = var2;

      var10 = b ^ var10;
      long xorValue24 = var10 ^ 44121535312549L;

      java.lang.Long var10006Arg1___________ = new Long(xorValue24);

      this.style.method_62577993e7f6(this.buffer, var10006Arg1___________, var1, var4);
      return this;
   }

   public ToStringBuilder method_19e4084fff9d(long var1, String var3, byte[] byteArray2) {
      long var11 = var1;

      var11 = b ^ var11;
      long xorValue25 = var11 ^ 55783749058032L;

      this.style.append((java.lang.StringBuffer)(this.buffer), (java.lang.String)(var3), (byte[])(byteArray2), (long)(xorValue25), (java.lang.Boolean)((Boolean)null));
      return this;
   }

   public ToStringBuilder method_74cf244c19c2(String var1, long var2, byte[] byteArray3, boolean var5) {
      long var13 = var2;

      var13 = b ^ var13;
      long xorValue26 = var13 ^ 37230074645119L;
      long xorValue27 = var13 ^ 75596604518685L;

      java.lang.Long var10007Arg0 = new Long(xorValue26);

      this.style.append((java.lang.StringBuffer)(this.buffer), (java.lang.String)(var1), (byte[])(byteArray3), (long)(xorValue27), (java.lang.Boolean)(BooleanUtils.method_dcb7879f918d(var10007Arg0, var5)));
      return this;
   }

   public ToStringBuilder method_9a29518efcd8(String var1, int var2, long var3) {
      long var10 = var3;
      var10 = b ^ var10;
      long xorValue28 = var10 ^ 65604052712978L;

      java.lang.Long var10006Arg2____________ = new Long(xorValue28);

      this.style.method_8cee39884617(this.buffer, var1, var10006Arg2____________, var2);
      return this;
   }

   public ToStringBuilder method_938621fa400a(String var1, long var2, char[] charArray2) {
      long var11 = var2;

      var11 = b ^ var11;
      long xorValue29 = var11 ^ 75150840461119L;

      this.style.append((java.lang.StringBuffer)(this.buffer), (long)(xorValue29), (java.lang.String)(var1), (char[])(charArray2), (java.lang.Boolean)((Boolean)null));
      return this;
   }

   public ToStringBuilder method_ba8a7c17862d(long var1, String var3, char[] charArray3, boolean var5) {
      long var11 = var1;

      var11 = b ^ var11;
      long xorValue30 = var11 ^ 26204372786574L;
      long xorValue31 = var11 ^ 61652067868583L;

      java.lang.Long var10008Arg0_ = new Long(xorValue30);

      this.style.append((java.lang.StringBuffer)(this.buffer), (long)(xorValue31), (java.lang.String)(var3), (char[])(charArray3), (java.lang.Boolean)(BooleanUtils.method_dcb7879f918d(var10008Arg0_, var5)));
      return this;
   }

   public ToStringBuilder method_602a2604cc08(String var1, long var2, double var4) {
      long var11 = var2;

      var11 = b ^ var11;
      long xorValue32 = var11 ^ 959336595119L;

      java.lang.Long var10006Arg0_____________ = new Long(xorValue32);

      this.style.method_c8a0fe7bd2e9(var10006Arg0_____________, this.buffer, var1, var4);
      return this;
   }

   public ToStringBuilder method_68b4eb363263(long var1, String var3, double[] doubleArray2) {
      long var11 = var1;

      var11 = b ^ var11;
      long xorValue33 = var11 ^ 37243630613169L;

      this.style.append((java.lang.StringBuffer)(this.buffer), (java.lang.String)(var3), (long)(xorValue33), (double[])(doubleArray2), (java.lang.Boolean)((Boolean)null));
      return this;
   }

   public ToStringBuilder method_53b983312fc9(String var1, double[] doubleArray3, long var3, boolean var5) {
      long var11 = var3;

      var11 = b ^ var11;
      long xorValue34 = var11 ^ 43612427637394L;
      long xorValue35 = var11 ^ 131650416010062L;

      java.lang.Long var10008Arg0__ = new Long(xorValue34);

      this.style.append((java.lang.StringBuffer)(this.buffer), (java.lang.String)(var1), (long)(xorValue35), (double[])(doubleArray3), (java.lang.Boolean)(BooleanUtils.method_dcb7879f918d(var10008Arg0__, var5)));
      return this;
   }

   public ToStringBuilder method_0174dfced139(String var1, int var2, int var3, int var4, float var5) {
      long xorValue36 = (((long)var2 << 32 | (long)var3 << 40 >>> 32 | (long)var4 << 56 >>> 56) ^ b) ^ 4796951814213L;

      java.lang.Float var10006Arg2______________ = new Float(var5);

      this.style.method_5e6f36dc045c(this.buffer, var1, var10006Arg2______________, xorValue36);
      return this;
   }

   public ToStringBuilder method_87646f63c84b(long var1, String var3, float[] floatArray2) {
      long var9 = var1;

      var9 = b ^ var9;
      long xorValue37 = var9 ^ 100757912240003L;

      this.style.append(xorValue37, this.buffer, var3, floatArray2, (Boolean)null);
      return this;
   }

   // Readable facade preserves dispatch through the legacy virtual entry.
   public ToStringBuilder append(long var1, String var3, float[] floatArray2) {
      return method_87646f63c84b(var1, var3, floatArray2);
   }

   public ToStringBuilder method_aa115d887c1c(String var1, long var2, float[] floatArray3, boolean var5) {
      long var11 = var2;

      var11 = b ^ var11;
      long xorValue38 = var11 ^ 80260056585484L;
      long xorValue39 = var11 ^ 63762289938226L;

      java.lang.Long var10008Arg0___ = new Long(xorValue38);

      this.style.append(xorValue39, this.buffer, var1, floatArray3, BooleanUtils.method_dcb7879f918d(var10008Arg0___, var5));
      return this;
   }

   // Readable facade preserves dispatch through the legacy virtual entry.
   public ToStringBuilder append(String var1, long var2, float[] floatArray3, boolean var5) {
      return method_aa115d887c1c(var1, var2, floatArray3, var5);
   }

   public ToStringBuilder method_46d8fed96dfc(String var1, int var2, long var3) {
      long var10 = var3;
      var10 = b ^ var10;
      long xorValue40 = var10 ^ 57058468430649L;

      java.lang.Long var10006Arg0_______________ = new Long(xorValue40);

      this.style.method_8e002d680cab(var10006Arg0_______________, this.buffer, var1, var2);
      return this;
   }

   public ToStringBuilder method_7262b9b6af41(long var1, String var3, int[] intArray2) {
      long var9 = var1;

      var9 = b ^ var9;
      long xorValue41 = var9 ^ 120976732348097L;

      this.style.append((java.lang.StringBuffer)(this.buffer), (java.lang.String)(var3), (int[])(intArray2), (java.lang.Boolean)((Boolean)null), (long)(xorValue41));
      return this;
   }

   public ToStringBuilder method_2210e83357ca(String var1, int[] intArray3, long var3, boolean var5) {
      long var10 = var3;

      var10 = b ^ var10;
      long xorValue42 = var10 ^ 14692403008353L;
      long xorValue43 = var10 ^ 77261846987663L;

      java.lang.Long var10007Arg0_ = new Long(xorValue42);

      this.style.append((java.lang.StringBuffer)(this.buffer), (java.lang.String)(var1), (int[])(intArray3), (java.lang.Boolean)(BooleanUtils.method_dcb7879f918d(var10007Arg0_, var5)), (long)(xorValue43));
      return this;
   }

   public ToStringBuilder method_9288e5eb7304(String var1, long var2, long var4) {
      long var12 = var4;
      var12 = b ^ var12;
      long xorValue44 = var12 ^ 21798465843035L;

      java.lang.Long var10006Arg2________________ = new Long(var2);

      this.style.method_de180fe1a74a(this.buffer, var1, var10006Arg2________________, xorValue44);
      return this;
   }

   public ToStringBuilder method_fa05385d7649(String var1, long var2, long[] longArray2) {
      long var9 = var2;

      var9 = b ^ var9;
      long xorValue45 = var9 ^ 77205079634849L;

      this.style.append((java.lang.StringBuffer)(this.buffer), (long)(xorValue45), (java.lang.String)(var1), (long[])(longArray2), (java.lang.Boolean)((Boolean)null));
      return this;
   }

   public ToStringBuilder method_62c60e1804b9(long var1, String var3, long[] longArray3, boolean var5) {
      long var10 = var1;

      var10 = b ^ var10;
      long xorValue46 = var10 ^ 46678236645259L;
      long xorValue47 = var10 ^ 17961577511832L;

      java.lang.Long var10008Arg0____ = new Long(xorValue46);

      this.style.append((java.lang.StringBuffer)(this.buffer), (long)(xorValue47), (java.lang.String)(var3), (long[])(longArray3), (java.lang.Boolean)(BooleanUtils.method_dcb7879f918d(var10008Arg0____, var5)));
      return this;
   }

   public ToStringBuilder method_1f32101b6330(String var1, long var2, Object var4) {
      long var10 = var2;

      var10 = b ^ var10;
      long xorValue48 = var10 ^ 51874030735521L;

      this.style.append((long)(xorValue48), (java.lang.StringBuffer)(this.buffer), (java.lang.String)(var1), (java.lang.Object)(var4), (java.lang.Boolean)((Boolean)null));
      return this;
   }

   public ToStringBuilder method_ca6371466da1(String var1, Object var2, long var3, boolean var5) {
      long var13 = var3;

      var13 = b ^ var13;
      long xorValue49 = var13 ^ 17627362860069L;
      long xorValue50 = var13 ^ 51283445881876L;

      java.lang.Long var10008Arg0_____ = new Long(xorValue49);

      this.style.append((long)(xorValue50), (java.lang.StringBuffer)(this.buffer), (java.lang.String)(var1), (java.lang.Object)(var2), (java.lang.Boolean)(BooleanUtils.method_dcb7879f918d(var10008Arg0_____, var5)));
      return this;
   }

   public ToStringBuilder method_51ae7fe090a1(long var1, String var3, Object[] objectArray2) {
      long var10 = var1;

      var10 = b ^ var10;
      long xorValue51 = var10 ^ 70062070147226L;

      this.style.append((java.lang.StringBuffer)(this.buffer), (java.lang.String)(var3), (java.lang.Object[])(objectArray2), (java.lang.Boolean)((Boolean)null), (long)(xorValue51));
      return this;
   }

   // Readable facade preserves dispatch through the legacy virtual entry.
   public ToStringBuilder append(long var1, String var3, Object[] objectArray2) {
      return method_51ae7fe090a1(var1, var3, objectArray2);
   }

   public ToStringBuilder method_9a810b859256(String var1, Object[] objectArray3, long var3, boolean var5) {
      long var10 = var3;

      var10 = b ^ var10;
      long xorValue52 = var10 ^ 15100439067321L;
      long xorValue53 = var10 ^ 134346888083819L;

      java.lang.Long var10007Arg0__ = new Long(xorValue52);

      this.style.append((java.lang.StringBuffer)(this.buffer), (java.lang.String)(var1), (java.lang.Object[])(objectArray3), (java.lang.Boolean)(BooleanUtils.method_dcb7879f918d(var10007Arg0__, var5)), (long)(xorValue53));
      return this;
   }

   // Readable facade preserves dispatch through the legacy virtual entry.
   public ToStringBuilder append(String var1, Object[] objectArray3, long var3, boolean var5) {
      return method_9a810b859256(var1, objectArray3, var3, var5);
   }

   public ToStringBuilder method_b37122dc53ba(String var1, int var2, long var3) {
      long var9 = var3;
      var9 = b ^ var9;
      long xorValue54 = var9 ^ 84110955705245L;

      java.lang.Integer var10006Arg2_________________ = new Integer(var2);

      this.style.method_69384d0846eb(this.buffer, var1, var10006Arg2_________________, xorValue54);
      return this;
   }

   public ToStringBuilder method_b4f6a6a76e98(long var1, String var3, short[] shortArray2) {
      long var10 = var1;

      var10 = b ^ var10;
      long xorValue55 = var10 ^ 75232831098418L;

      this.style.append((long)(xorValue55), (java.lang.StringBuffer)(this.buffer), (java.lang.String)(var3), (short[])(shortArray2), (java.lang.Boolean)((Boolean)null));
      return this;
   }

   public ToStringBuilder method_c7dfc1c9e52e(String var1, short[] shortArray3, boolean var3, long var4) {
      long var12 = var4;
      var12 = b ^ var12;
      long xorValue56 = var12 ^ 91372020975405L;
      long xorValue57 = var12 ^ 48576692375407L;

      java.lang.Long var10008Arg0______ = new Long(xorValue56);

      this.style.append((long)(xorValue57), (java.lang.StringBuffer)(this.buffer), (java.lang.String)(var1), (short[])(shortArray3), (java.lang.Boolean)(BooleanUtils.method_dcb7879f918d(var10008Arg0______, var3)));
      return this;
   }

   public ToStringBuilder appendAsObjectToString(Object var1, long var2) {
      long var8 = var2;
      var8 = b ^ var8;
      long xorValue58 = var8 ^ 80935811307493L;

      ObjectUtils.method_c12f9b1db1d5(xorValue58, this.getStringBuffer(), var1);
      return this;
   }

   public ToStringBuilder appendSuper(long var1, String var3) {
      long var9 = var1;

      var9 = b ^ var9;
      long xorValue59 = var9 ^ 120117431148301L;

      this.style.appendSuper(this.buffer, var3, xorValue59);
      return this;
   }

   public ToStringBuilder appendToString(String var1, long var2) {
      long var8 = var2;
      var8 = b ^ var8;
      long xorValue60 = var8 ^ 84346138650798L;
      if (var1 != null) {
         this.style.appendToString(this.buffer, xorValue60, var1);
      }

      return this;
   }

   public Object getObject() {
      return this.object;
   }

   public StringBuffer getStringBuffer() {
      return this.buffer;
   }

   public ToStringStyle getStyle() {
      return this.style;
   }

   public String toString() {
      long xorValue61 = (b ^ 121360763055348L) ^ 97226304735977L;

      if (this.getObject() == null) {
         StringBuffer stringBuffer = this.getStringBuffer();

         ToStringStyle style2 = this.getStyle();

         stringBuffer.append(style2.getNullText());
      } else {
         StringBuffer stringBuffer2 = this.getStringBuffer();

         this.style.appendEnd(stringBuffer2, xorValue61, this.getObject());
      }

      return this.getStringBuffer().toString();
   }

   private static IllegalArgumentException a(IllegalArgumentException illegalArgumentException) {
      return illegalArgumentException;
   }
}
