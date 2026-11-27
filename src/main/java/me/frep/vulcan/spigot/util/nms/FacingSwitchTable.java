package me.frep.vulcan.spigot.util.nms;
import me.frep.vulcan.spigot.FacingAxis;
import me.frep.vulcan.spigot.util.nms.EnumFacing;
import me.frep.vulcan.spigot.util.nms.FacingPlane;

final class FacingSwitchTable {
   static final int[] AXIS_LOOKUP;
   static final int[] FACING_LOOKUP;
   static final int[] PLANE_LOOKUP;
   private static final String __OBFID;

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static {
      // Strings verified from the original initializer; keep business initialization below.
      __OBFID = "CL_00002322";
      PLANE_LOOKUP = new int[FacingPlane.values().length];
      
            try {
               PLANE_LOOKUP[FacingPlane.HORIZONTAL.ordinal()] = 1;
            } catch (NoSuchFieldError noSuchFieldError) {
            }
      
            try {
               PLANE_LOOKUP[FacingPlane.VERTICAL.ordinal()] = 2;
            } catch (NoSuchFieldError noSuchFieldError2) {
            }
      
            FACING_LOOKUP = new int[EnumFacing.values().length];
      
            try {
               FACING_LOOKUP[EnumFacing.NORTH.ordinal()] = 1;
            } catch (NoSuchFieldError noSuchFieldError3) {
            }
      
            try {
               FACING_LOOKUP[EnumFacing.EAST.ordinal()] = 2;
            } catch (NoSuchFieldError noSuchFieldError4) {
            }
      
            try {
               FACING_LOOKUP[EnumFacing.SOUTH.ordinal()] = 3;
            } catch (NoSuchFieldError noSuchFieldError5) {
            }
      
            try {
               FACING_LOOKUP[EnumFacing.WEST.ordinal()] = 4;
            } catch (NoSuchFieldError noSuchFieldError6) {
            }
      
            try {
               FACING_LOOKUP[EnumFacing.UP.ordinal()] = 5;
            } catch (NoSuchFieldError noSuchFieldError7) {
            }
      
            try {
               FACING_LOOKUP[EnumFacing.DOWN.ordinal()] = 6;
            } catch (NoSuchFieldError noSuchFieldError8) {
            }
      
            AXIS_LOOKUP = new int[FacingAxis.values().length];
      
            try {
               AXIS_LOOKUP[FacingAxis.X.ordinal()] = 1;
            } catch (NoSuchFieldError noSuchFieldError9) {
            }
      
            try {
               AXIS_LOOKUP[FacingAxis.Y.ordinal()] = 2;
            } catch (NoSuchFieldError noSuchFieldError10) {
            }
      
            try {
               AXIS_LOOKUP[FacingAxis.Z.ordinal()] = 3;
            } catch (NoSuchFieldError noSuchFieldError11) {
            }
   }
}
