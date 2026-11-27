package me.frep.vulcan.spigot;

import com.google.common.base.Predicate;
import com.google.common.collect.Maps;
import java.util.Map;
import me.frep.vulcan.spigot.check.AbstractCheck;
import me.frep.vulcan.spigot.util.nms.EnumFacing;
import me.frep.vulcan.spigot.util.nms.IStringSerializable;
import me.frep.vulcan.spigot.util.nms.FacingPlane;
import me.frep.vulcan.spigot.util.nms.Vec3i;

public enum FacingAxis implements Predicate, IStringSerializable {
   X("X", 0, "x", FacingPlane.HORIZONTAL),
   Y("Y", 1, "y", FacingPlane.VERTICAL),
   Z("Z", 2, "z", FacingPlane.HORIZONTAL);

   private static final Map<String, FacingAxis> Vulcan_i = Maps.newHashMap();
   private final String Vulcan_w;
   private final FacingPlane Vulcan_B;
   private static final FacingAxis[] Vulcan_P = new FacingAxis[]{X, Y, Z};
   private static final String Vulcan_V = "CL_00002321";
   private static final FacingAxis[] Vulcan_D = new FacingAxis[]{X, Y, Z};
   private static final long a = 90796296379156L;

   FacingAxis(String var3, int var4, String var5, FacingPlane facingPlane) {
      this.Vulcan_w = var5;
      this.Vulcan_B = facingPlane;
   }

   public static FacingAxis byName(String var0) {
      AbstractCheck[] abstractCheckArray = Vec3i.getVec3iControlState();
      Object var10000 = var0;
      if (abstractCheckArray != null) {
         if (var0 == null) {
            return null;
         }

         var10000 = Vulcan_i.get(var0.toLowerCase());
      }

      return (FacingAxis)var10000;
   }

   public String getName2() {
      return this.Vulcan_w;
   }

   public boolean isVertical() {
      return this.Vulcan_B == FacingPlane.VERTICAL;
   }

   public boolean isHorizontal() {
      return this.Vulcan_B == FacingPlane.HORIZONTAL;
   }

   @Override
   public String toString() {
      return this.Vulcan_w;
   }

   public boolean apply(EnumFacing enumFacing) {
      AbstractCheck[] abstractCheckArray = Vec3i.getVec3iControlState();

      if (abstractCheckArray != null && enumFacing == null) {
         return false;
      }

      return enumFacing.getAxis() == this;
   }

   public FacingPlane getPlane() {
      return this.Vulcan_B;
   }

   @Override
   public String getName() {
      return this.Vulcan_w;
   }

   @Override
   public boolean apply(Object enumFacing2) {
      return this.apply((EnumFacing)enumFacing2);
   }

   static {
      for (FacingAxis facingAxis : values()) {
         Vulcan_i.put(facingAxis.getName2().toLowerCase(), facingAxis);
      }
   }

   private static RuntimeException a(RuntimeException runtimeException) {
      return runtimeException;
   }
}
