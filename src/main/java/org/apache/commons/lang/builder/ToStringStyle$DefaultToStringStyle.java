package org.apache.commons.lang.builder;

final class ToStringStyle$DefaultToStringStyle extends ToStringStyle {
   private static final long serialVersionUID = 1L;

   private Object readResolve() {
      return ToStringStyle.DEFAULT_STYLE;
   }
}
