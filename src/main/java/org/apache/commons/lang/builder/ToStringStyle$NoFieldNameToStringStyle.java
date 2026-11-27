package org.apache.commons.lang.builder;

final class ToStringStyle$NoFieldNameToStringStyle extends ToStringStyle {
   private static final long serialVersionUID = 1L;

   ToStringStyle$NoFieldNameToStringStyle() {
      
      this.setUseFieldNames(false);
   }

   private Object readResolve() {
      return ToStringStyle.NO_FIELD_NAMES_STYLE;
   }
}
