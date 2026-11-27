package me.frep.vulcan.spigot.util.nms;
import me.frep.vulcan.spigot.FacingAxisDirection;
import me.frep.vulcan.spigot.FacingAxis;
import me.frep.vulcan.spigot.util.nms.IStringSerializable;
import me.frep.vulcan.spigot.util.nms.MathHelper;
import me.frep.vulcan.spigot.util.nms.FacingSwitchTable;
import me.frep.vulcan.spigot.util.nms.Vec3i;

import com.google.common.collect.Maps;
import java.util.Map;
import java.util.Random;
import me.frep.vulcan.spigot.check.AbstractCheck;

public enum EnumFacing implements IStringSerializable {
   DOWN(0, 1, -1, "down", FacingAxisDirection.NEGATIVE, FacingAxis.Y, new Vec3i(0, -1, 0)),
   UP(1, 0, -1, "up", FacingAxisDirection.POSITIVE, FacingAxis.Y, new Vec3i(0, 1, 0)),
   NORTH(2, 3, 2, "north", FacingAxisDirection.NEGATIVE, FacingAxis.Z, new Vec3i(0, 0, -1)),
   SOUTH(3, 2, 0, "south", FacingAxisDirection.POSITIVE, FacingAxis.Z, new Vec3i(0, 0, 1)),
   WEST(4, 5, 1, "west", FacingAxisDirection.NEGATIVE, FacingAxis.X, new Vec3i(-1, 0, 0)),
   EAST(5, 4, 3, "east", FacingAxisDirection.POSITIVE, FacingAxis.X, new Vec3i(1, 0, 0));

   private final int index;
   private final int opposite;
   private final int horizontalIndex;
   private final String name;
   private final FacingAxis axis;
   private final FacingAxisDirection axisDirection;
   private final Vec3i directionVec;
   private static final EnumFacing[] VALUES = new EnumFacing[6];
   private static final EnumFacing[] HORIZONTALS = new EnumFacing[4];
   private static final Map<String, EnumFacing> NAME_LOOKUP = Maps.newHashMap();
   private static final String __OBFID = "CL_00001201";
   private static final EnumFacing[] Vulcan_g = new EnumFacing[]{DOWN, UP, NORTH, SOUTH, WEST, EAST};
   private static final long a = 97654414313420L;

   EnumFacing(int index2, int opposite2, int horizontalIndex2, String name2, FacingAxisDirection axisDirection2, FacingAxis axis2, Vec3i vec3i) {
      this.index = index2;
      this.horizontalIndex = horizontalIndex2;
      this.opposite = opposite2;
      this.name = name2;
      this.axis = axis2;
      this.axisDirection = axisDirection2;
      this.directionVec = vec3i;
   }

   public int getIndex() {
      return this.index;
   }

   public int getHorizontalIndex() {
      return this.horizontalIndex;
   }

   public FacingAxisDirection getAxisDirection() {
      return this.axisDirection;
   }

   public EnumFacing getOpposite() {
      return getFront(this.opposite);
   }

   public EnumFacing rotateAround(FacingAxis facingAxis) {
      AbstractCheck[] abstractCheckArray = Vec3i.getVec3iControlState();
      switch (FacingSwitchTable.AXIS_LOOKUP[facingAxis.ordinal()]) {
         case 1:

         if (abstractCheckArray != null && this != WEST && this != EAST) {
            return this.rotateX();
         }

         return this;
         case 2:

         if (abstractCheckArray != null && this != UP && this != DOWN) {
            return this.rotateY();
         }

         return this;
         case 3:

         if (abstractCheckArray != null && this != NORTH && this != SOUTH) {
            return this.rotateZ();
         }

         return this;
         default:
         throw new IllegalStateException("Unable to get CW facing for axis " + facingAxis);
      }
   }

   public EnumFacing rotateY() {
      switch (FacingSwitchTable.FACING_LOOKUP[this.ordinal()]) {
         case 1:
         return EAST;
         case 2:
         return SOUTH;
         case 3:
         return WEST;
         case 4:
         return NORTH;
         default:
         throw new IllegalStateException("Unable to get Y-rotated facing of " + this);
      }
   }

   private EnumFacing rotateX() {
      switch (FacingSwitchTable.FACING_LOOKUP[this.ordinal()]) {
         case 1:
         return DOWN;
         case 2:
         case 4:
         default:
         throw new IllegalStateException("Unable to get X-rotated facing of " + this);
         case 3:
         return UP;
         case 5:
         return NORTH;
         case 6:
         return SOUTH;
      }
   }

   private EnumFacing rotateZ() {
      switch (FacingSwitchTable.FACING_LOOKUP[this.ordinal()]) {
         case 2:
         return DOWN;
         case 3:
         default:
         throw new IllegalStateException("Unable to get Z-rotated facing of " + this);
         case 4:
         return UP;
         case 5:
         return EAST;
         case 6:
         return WEST;
      }
   }

   public EnumFacing rotateYCCW() {
      switch (FacingSwitchTable.FACING_LOOKUP[this.ordinal()]) {
         case 1:
         return WEST;
         case 2:
         return NORTH;
         case 3:
         return EAST;
         case 4:
         return SOUTH;
         default:
         throw new IllegalStateException("Unable to get CCW facing of " + this);
      }
   }

   public int getFrontOffsetX() {
      AbstractCheck[] abstractCheckArray = Vec3i.getVec3iControlState();

      if (abstractCheckArray != null && this.axis != FacingAxis.X) {
         return 0;
      }

      return this.axisDirection.getOffset();
   }

   public int getFrontOffsetY() {
      AbstractCheck[] abstractCheckArray = Vec3i.getVec3iControlState();

      if (abstractCheckArray != null && this.axis != FacingAxis.Y) {
         return 0;
      }

      return this.axisDirection.getOffset();
   }

   public int getFrontOffsetZ() {
      AbstractCheck[] abstractCheckArray = Vec3i.getVec3iControlState();

      if (abstractCheckArray != null && this.axis != FacingAxis.Z) {
         return 0;
      }

      return this.axisDirection.getOffset();
   }

   public String getName2() {
      return this.name;
   }

   public FacingAxis getAxis() {
      return this.axis;
   }

   public static EnumFacing byName(String var0) {
      AbstractCheck[] abstractCheckArray = Vec3i.getVec3iControlState();
      Object var10000 = var0;
      if (abstractCheckArray != null) {
         if (var0 == null) {
            return null;
         }

         var10000 = NAME_LOOKUP.get(var0.toLowerCase());
      }

      return (EnumFacing)var10000;
   }

   public static EnumFacing getFront(int var0) {
      long var3 = 0x192B38E266A4L;
      EnumFacing[] enumFacingArray = VALUES;
      int var10001 = var0 % VALUES.length;

      final java.lang.Long var10004Arg1 = var3;
      java.lang.Integer var10004Arg0 = var10001;

      return enumFacingArray[MathHelper.abs_int(var10004Arg0, var10004Arg1)];
   }

   public static EnumFacing getHorizontal(int var0) {
      long var3 = 0x192B38E266A4L;
      EnumFacing[] enumFacingArray = HORIZONTALS;
      int var10001 = var0 % HORIZONTALS.length;

      final java.lang.Long var10004Arg1_ = var3;
      java.lang.Integer var10004Arg0_ = var10001;

      return enumFacingArray[MathHelper.abs_int(var10004Arg0_, var10004Arg1_)];
   }

   public static EnumFacing fromAngle(double var0) {
      long var4 = 0x504287D719A6L;
      double var10000 = var0 / 90.0 + 0.5;

      final java.lang.Long var10003Arg1 = var4;
      java.lang.Double var10003Arg0 = var10000;

      return getHorizontal(MathHelper.floor_double(var10003Arg0, var10003Arg1) & 3);
   }

   public static EnumFacing random(Random random2) {
      return values()[random2.nextInt(values().length)];
   }

   public static EnumFacing getFacingFromVector(float x, float y, float z) {
      AbstractCheck[] checks = Vec3i.getVec3iControlState();
      EnumFacing bestFacing = NORTH;
      // Preserve Float.MIN_VALUE: replacing it with -infinity changes ties/NaN.
      float bestDot = Float.MIN_VALUE;
      for (EnumFacing facing : values()) {
         if (checks == null) {
            return facing;
         }
         Vec3i direction = facing.directionVec;
         float dot = x * direction.getX() + y * direction.getY() + z * direction.getZ();
         if (dot > bestDot) {
            bestDot = dot;
            bestFacing = facing;
         }
      }
      return bestFacing;
   }

   // Legacy entry retained for reflective and external callers.
   public static EnumFacing func_176737_a(float x, float y, float z) {
      return getFacingFromVector(x, y, z);
   }

   @Override
   public String toString() {
      return this.name;
   }

   @Override
   public String getName() {
      return this.name;
   }

   public Vec3i getDirectionVec() {
      return this.directionVec;
   }

   static {
      for (EnumFacing enumFacing4 : values()) {
         VALUES[enumFacing4.index] = enumFacing4;
         if (enumFacing4.getAxis().isHorizontal()) {
            HORIZONTALS[enumFacing4.horizontalIndex] = enumFacing4;
         }

         NAME_LOOKUP.put(enumFacing4.getName2().toLowerCase(), enumFacing4);
      }
   }

   private static IllegalStateException a(IllegalStateException illegalStateException) {
      return illegalStateException;
   }
}
