package org.apache.commons.lang.builder;

public class StandardToStringStyle extends ToStringStyle {
   private static final long serialVersionUID = 1L;

   public boolean isUseClassName() {
      
      return super.isUseClassName();
   }

   public void setUseClassName(boolean var1) {
      
      super.setUseClassName(var1);
   }

   public boolean isUseShortClassName() {
      
      return super.isUseShortClassName();
   }

   /** @deprecated */
   public boolean isShortClassName() {
      
      return super.isUseShortClassName();
   }

   public void setUseShortClassName(boolean var1) {
      
      super.setUseShortClassName(var1);
   }

   /** @deprecated */
   public void setShortClassName(boolean var1) {
      
      super.setUseShortClassName(var1);
   }

   public boolean isUseIdentityHashCode() {
      
      return super.isUseIdentityHashCode();
   }

   public void setUseIdentityHashCode(boolean var1) {
      
      super.setUseIdentityHashCode(var1);
   }

   public boolean isUseFieldNames() {
      
      return super.isUseFieldNames();
   }

   public void setUseFieldNames(boolean var1) {
      
      super.setUseFieldNames(var1);
   }

   public boolean isDefaultFullDetail() {
      
      return super.isDefaultFullDetail();
   }

   public void setDefaultFullDetail(boolean var1) {
      
      super.setDefaultFullDetail(var1);
   }

   public boolean isArrayContentDetail() {
      
      return super.isArrayContentDetail();
   }

   public void setArrayContentDetail(boolean var1) {
      
      super.setArrayContentDetail(var1);
   }

   public String getArrayStart() {
      
      return super.getArrayStart();
   }

   public void setArrayStart(long xorInput, String var3) {
      
      long xorValue = xorInput ^ 0L;
      
      super.setArrayStart(xorValue, var3);
   }

   public String getArrayEnd() {
      
      return super.getArrayEnd();
   }

   public void setArrayEnd(String var1, long xorInput2) {
      
      long xorValue2 = xorInput2 ^ 0L;
      
      super.setArrayEnd(var1, xorValue2);
   }

   public String getArraySeparator() {
      
      return super.getArraySeparator();
   }

   public void setArraySeparator(long xorInput3, String var3) {
      
      long xorValue3 = xorInput3 ^ 0L;
      
      super.setArraySeparator(xorValue3, var3);
   }

   public String getContentStart() {
      
      return super.getContentStart();
   }

   public void setContentStart(String var1, long xorInput4) {
      
      long xorValue4 = xorInput4 ^ 0L;
      
      super.setContentStart(var1, xorValue4);
   }

   public String getContentEnd() {
      
      return super.getContentEnd();
   }

   public void setContentEnd(String var1, long xorInput5) {
      
      long xorValue5 = xorInput5 ^ 0L;
      
      super.setContentEnd(var1, xorValue5);
   }

   public String getFieldNameValueSeparator() {
      
      return super.getFieldNameValueSeparator();
   }

   public void setFieldNameValueSeparator(long xorInput6, String var3) {
      
      long xorValue6 = xorInput6 ^ 0L;
      
      super.setFieldNameValueSeparator(xorValue6, var3);
   }

   public String getFieldSeparator() {
      
      return super.getFieldSeparator();
   }

   public void setFieldSeparator(String var1, long xorInput7) {
      
      long xorValue7 = xorInput7 ^ 0L;
      
      super.setFieldSeparator(var1, xorValue7);
   }

   public boolean isFieldSeparatorAtStart() {
      
      return super.isFieldSeparatorAtStart();
   }

   public void setFieldSeparatorAtStart(boolean var1) {
      
      super.setFieldSeparatorAtStart(var1);
   }

   public boolean isFieldSeparatorAtEnd() {
      
      return super.isFieldSeparatorAtEnd();
   }

   public void setFieldSeparatorAtEnd(boolean var1) {
      
      super.setFieldSeparatorAtEnd(var1);
   }

   public String getNullText() {
      
      return super.getNullText();
   }

   public void setNullText(String var1, long xorInput8) {
      
      long xorValue8 = xorInput8 ^ 0L;
      
      super.setNullText(var1, xorValue8);
   }

   public String getSizeStartText() {
      
      return super.getSizeStartText();
   }

   public void setSizeStartText(long xorInput9, String var3) {
      
      long xorValue9 = xorInput9 ^ 0L;
      
      super.setSizeStartText(xorValue9, var3);
   }

   public String getSizeEndText() {
      
      return super.getSizeEndText();
   }

   public void setSizeEndText(String var1, long xorInput10) {
      
      long xorValue10 = xorInput10 ^ 0L;
      
      super.setSizeEndText(var1, xorValue10);
   }

   public String getSummaryObjectStartText() {
      
      return super.getSummaryObjectStartText();
   }

   public void setSummaryObjectStartText(String var1, long xorInput11) {
      
      long xorValue11 = xorInput11 ^ 0L;
      
      super.setSummaryObjectStartText(var1, xorValue11);
   }

   public String getSummaryObjectEndText() {
      
      return super.getSummaryObjectEndText();
   }

   public void setSummaryObjectEndText(long xorInput12, String var3) {
      
      long xorValue12 = xorInput12 ^ 0L;
      
      super.setSummaryObjectEndText(xorValue12, var3);
   }
}
