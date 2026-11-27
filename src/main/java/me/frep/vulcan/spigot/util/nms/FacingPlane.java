package me.frep.vulcan.spigot.util.nms;
import me.frep.vulcan.spigot.util.nms.EnumFacing;
import me.frep.vulcan.spigot.util.nms.FacingSwitchTable;
import me.frep.vulcan.spigot.util.nms.Vec3i;

import com.google.common.base.Predicate;
import com.google.common.collect.Iterators;
import java.util.Iterator;
import java.util.Random;
import me.frep.vulcan.spigot.check.AbstractCheck;

public enum FacingPlane implements Predicate, Iterable {
   HORIZONTAL("HORIZONTAL", 0),
   VERTICAL("VERTICAL", 1);

   private static final FacingPlane[] Vulcan_i = new FacingPlane[]{HORIZONTAL, VERTICAL};
   private static final String Vulcan_j = "CL_00002319";
   private static final FacingPlane[] Vulcan_a = new FacingPlane[]{HORIZONTAL, VERTICAL};
   private static final long a = 19484153045288L;

   FacingPlane(String var3, int var4) {
   }

   public EnumFacing[] facings() {
      AbstractCheck[] abstractCheckArray = Vec3i.getVec3iControlState();
      int var10000 = FacingSwitchTable.PLANE_LOOKUP[this.ordinal()];
      if (abstractCheckArray != null) {
         switch (var10000) {
            case 1:
            var10000 = 4;
            break;
            case 2:
            return new EnumFacing[]{EnumFacing.UP, EnumFacing.DOWN};
            default:
            throw new Error("Someone's been tampering with the universe!");
         }
      }

      EnumFacing[] enumFacingArray = new EnumFacing[var10000];
      enumFacingArray[0] = EnumFacing.NORTH;
      enumFacingArray[1] = EnumFacing.EAST;
      enumFacingArray[2] = EnumFacing.SOUTH;
      enumFacingArray[3] = EnumFacing.WEST;
      return enumFacingArray;
   }

   public EnumFacing random(Random random2) {
      EnumFacing[] enumFacingArray = this.facings();
      return enumFacingArray[random2.nextInt(enumFacingArray.length)];
   }

   public boolean apply(EnumFacing enumFacing) {
      AbstractCheck[] abstractCheckArray = Vec3i.getVec3iControlState();

      if (abstractCheckArray != null && enumFacing == null) {
         return false;
      }

      return enumFacing.getAxis().getPlane() == this;
   }

   @Override
   public Iterator iterator() {
      return Iterators.forArray(this.facings());
   }

   @Override
   public boolean apply(Object enumFacing2) {
      return this.apply((EnumFacing)enumFacing2);
   }

   static {
   }

   private static RuntimeException a(RuntimeException runtimeException) {
      return runtimeException;
   }
}
