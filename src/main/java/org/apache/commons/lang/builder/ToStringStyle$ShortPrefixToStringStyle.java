package org.apache.commons.lang.builder;

final class ToStringStyle$ShortPrefixToStringStyle extends ToStringStyle {
   private static final long serialVersionUID = 1L;

   ToStringStyle$ShortPrefixToStringStyle() {
      
      this.setUseShortClassName(true);
      
      this.setUseIdentityHashCode(false);
   }

   private Object readResolve() {
      return ToStringStyle.SHORT_PREFIX_STYLE;
   }
}
