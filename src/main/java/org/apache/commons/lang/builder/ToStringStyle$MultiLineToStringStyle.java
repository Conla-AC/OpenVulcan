package org.apache.commons.lang.builder;
import org.apache.commons.lang.builder.ToStringStyle;
import org.apache.commons.lang.SystemUtils;

import me.frep.vulcan.spigot.PermutedKeyState;

final class ToStringStyle$MultiLineToStringStyle extends ToStringStyle {
   private static final long serialVersionUID = 1L;
   private static final long b = PermutedKeyState.createTransform(8304165282602537983L, 6245400946542795296L, null).advanceAndExtract(16412907454649L);

   ToStringStyle$MultiLineToStringStyle() {
      long l;
      long l2 = l = b ^ 0x29F4566394B3L;
      long l3 = l2 ^ 0x2ED2D8D79A8FL;
      long l4 = l2 ^ 0x4473BB0CF25BL;
      long l5 = l2 ^ 0x296596AE1130L;

      java.lang.Long objectArrayArg1 = new Long(l3);

      this.setContentStart("[", objectArrayArg1);

      java.lang.Long objectArray3Arg1 = new Long(l4);
      java.lang.String objectArray3Arg0 = SystemUtils.LINE_SEPARATOR + "  ";

      this.setFieldSeparator(objectArray3Arg0, objectArray3Arg1);

      this.setFieldSeparatorAtStart(true);

      java.lang.Long objectArray6Arg1 = new Long(l5);
      java.lang.String objectArray6Arg0 = SystemUtils.LINE_SEPARATOR + "]";

      this.setContentEnd(objectArray6Arg0, objectArray6Arg1);
   }

   private Object readResolve() {
      return ToStringStyle.MULTI_LINE_STYLE;
   }
}
