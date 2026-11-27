package org.apache.commons.lang.builder;
import org.apache.commons.lang.builder.ToStringStyle;

import me.frep.vulcan.spigot.PermutedKeyState;

final class ToStringStyle$SimpleToStringStyle extends ToStringStyle {
   private static final long serialVersionUID = 1L;
   private static final long b = PermutedKeyState.createTransform(1721286405543189033L, -1540504811150250473L, null).advanceAndExtract(23052772445743L);

   ToStringStyle$SimpleToStringStyle() {
      long l;
      long l2 = l = b ^ 0x6226285EB1CFL;
      long l3 = l2 ^ 0x4006962855F3L;
      long l4 = l2 ^ 0x47B1D851DE4CL;

      this.setUseClassName(false);

      this.setUseIdentityHashCode(false);

      this.setUseFieldNames(false);

      java.lang.Long objectArray4Arg1 = new Long(l3);

      this.setContentStart("", objectArray4Arg1);

      java.lang.Long objectArray6Arg1 = new Long(l4);

      this.setContentEnd("", objectArray6Arg1);
   }

   private Object readResolve() {
      return ToStringStyle.SIMPLE_STYLE;
   }
}
