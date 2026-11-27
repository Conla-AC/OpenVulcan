package me.frep.vulcan.spigot.util.boundingbox;
import me.frep.vulcan.spigot.PermutedKeyState;

import java.lang.invoke.MethodHandles;
import java.util.Collection;
import java.util.LinkedList;
import java.util.function.Predicate;
import org.bukkit.Location;
import org.bukkit.World;
import me.frep.vulcan.spigot.util.BlockUtil;
import me.frep.vulcan.spigot.util.StreamUtil;
import me.frep.vulcan.spigot.util.nms.EnumFacing;
import me.frep.vulcan.spigot.util.reach.MovingPoint;
import me.frep.vulcan.spigot.util.reach.Point;

public final class BoundingBox {
   private double minX;
   private double minY;
   private double minZ;
   private double maxX;
   private double maxY;
   private double maxZ;
   private final long timestamp;
   private static String[] Vulcan_m;
   private static final long a = PermutedKeyState.createTransform(-6996883224713859751L, -806633740277851543L, MethodHandles.lookup().lookupClass()).advanceAndExtract(41387610955254L);

   public BoundingBox(double var1, double var3, double var5) {
      this(var1, var1, var3, var3, var5, var5);
   }

   public BoundingBox(double var1, double var3, double var5, double var7, double var9, double var11) {
      this.timestamp = System.currentTimeMillis();
      if (var1 < var3) {
         this.minX = var1;
         this.maxX = var3;
      } else {
         this.minX = var3;
         this.maxX = var1;
      }

      if (var5 < var7) {
         this.minY = var5;
         this.maxY = var7;
      } else {
         this.minY = var7;
         this.maxY = var5;
      }

      if (var9 < var11) {
         this.minZ = var9;
         this.maxZ = var11;
      } else {
         this.minZ = var11;
         this.maxZ = var9;
      }
   }

   public double method_44f46fd41dae(Location location) {
      return Math.sqrt(
         Math.min(Math.pow(location.getX() - this.minX, 2.0), Math.pow(location.getX() - this.maxX, 2.0))
         + Math.min(Math.pow(location.getZ() - this.minZ, 2.0), Math.pow(location.getZ() - this.maxZ, 2.0))
      );
   }

   // Readable facade preserves dispatch through the legacy virtual entry.
   public double distanceToNearestHorizontalCorner(Location location) {
      return method_44f46fd41dae(location);
   }

   public double distance(double var1, double var3) {
      double var13 = Math.min(Math.pow(var1 - this.minX, 2.0), Math.pow(var1 - this.maxX, 2.0));
      double var15 = Math.min(Math.pow(var3 - this.minZ, 2.0), Math.pow(var3 - this.maxZ, 2.0));
      return Math.sqrt(var13 + var15);
   }

   public double method_98c984f4d0ab(BoundingBox boundingBox) {
      double var7 = Math.min(Math.pow(boundingBox.minX - this.minX, 2.0), Math.pow(boundingBox.maxX - this.maxX, 2.0));
      double var9 = Math.min(Math.pow(boundingBox.minZ - this.minZ, 2.0), Math.pow(boundingBox.maxZ - this.maxZ, 2.0));
      return Math.sqrt(var7 + var9);
   }

   public BoundingBox add(BoundingBox boundingBox) {
      this.minX = this.minX + boundingBox.minX;
      this.minY = this.minY + boundingBox.minY;
      this.minZ = this.minZ + boundingBox.minZ;
      this.maxX = this.maxX + boundingBox.maxX;
      this.maxY = this.maxY + boundingBox.maxY;
      this.maxZ = this.maxZ + boundingBox.maxZ;
      return this;
   }

   public BoundingBox move(double var1, double var3, double var5) {
      this.minX += var1;
      this.minY += var3;
      this.minZ += var5;
      this.maxX += var1;
      this.maxY += var3;
      this.maxZ += var5;
      return this;
   }

   public BoundingBox expand(double var1, double var3, double var5) {
      this.minX -= var1;
      this.minY -= var3;
      this.minZ -= var5;
      this.maxX += var1;
      this.maxY += var3;
      this.maxZ += var5;
      return this;
   }

   public boolean checkAllBlocks(World world, long var2, Predicate predicate) {
      java.lang.Object[] objectArray;

      long var10 = var2;

      var10 = a ^ var10;
      long xorValue = var10 ^ 100827804780732L;
      long xorValue2 = var10 ^ 12142159412537L;
      int var18 = (int)Math.floor(this.minX);
      int var19 = (int)Math.ceil(this.maxX);
      int var20 = (int)Math.floor(this.minY);
      int var21 = (int)Math.ceil(this.maxY);
      int var22 = (int)Math.floor(this.minZ);
      int var23 = (int)Math.ceil(this.maxZ);
      Object var17 = null;
      LinkedList linkedList = new LinkedList();
      java.lang.Long var10007Slot0 = null;

      java.lang.Integer var10007Slot2 = null;
      java.lang.Integer var10007Slot3 = null;
      java.lang.Integer var10007Slot4 = var22;
      var10007Slot3 = var20;
      var10007Slot2 = var18;

      var10007Slot0 = xorValue2;

      linkedList.add(BlockUtil.getBlockTypeASync(var10007Slot0, world, var10007Slot2, var10007Slot3, var10007Slot4));
      int var25 = var18;

      int var10000;

      do {
         if (var25 >= var19 && var10 >= 0L) {
            Object[] objectArray2 = new Object[]{null, predicate, xorValue};
            objectArray = objectArray2;
            objectArray2[0] = linkedList;
            break;
         }

         var10000 = var20;
         if (var10 <= 0L) {
            setBoundingBoxControlState((java.lang.String[])(new String[1]));

            return ((var10000 & 1) != 0);
         }

         int var26 = var20;

         while (var26 < var21) {
            int var27 = var22;

            while (var27 < var23) {
               java.lang.Long var10007Slot0_ = null;

               java.lang.Integer var10007Slot2_ = null;
               java.lang.Integer var10007Slot3_ = null;
               java.lang.Integer var10007Slot4_ = var27;
               var10007Slot3_ = var26;
               var10007Slot2_ = var25;

               var10007Slot0_ = xorValue2;

               linkedList.add(BlockUtil.getBlockTypeASync(var10007Slot0_, world, var10007Slot2_, var10007Slot3_, var10007Slot4_));
               var27++;
            }

            var26++;
         }

         var25++;
         objectArray = (Object[])var17;
      } while (var10 >= 0L);

      Object[] objectArray3 = objectArray;
      var10000 = (StreamUtil.allMatch((Collection)objectArray3[0], (Predicate)objectArray3[1], (Long)objectArray3[2]) ? 1 : 0);

      if (var10 <= 0L) {
         setBoundingBoxControlState((java.lang.String[])(new String[1]));
      }

      return ((var10000 & 1) != 0);
   }

   public double middleX() {
      return (this.minX + this.maxX) / 2.0;
   }

   public double middleY() {
      return (this.minY + this.maxY) / 2.0;
   }

   public double middleZ() {
      return (this.minZ + this.maxZ) / 2.0;
   }

   private boolean isVecInYZ(Point point, long var2) {
      long var9 = var2;
      var9 = a ^ var9;

      if (point != null) {
         double var18;
         int var10000 = (var18 = point.getY() - this.minY) == 0.0 ? 0 : (var18 < 0.0 ? -1 : 1);
         if (var9 >= 0L) {
            if (var10000 < 0) {
               return false;
            }

            double var19;
            var10000 = (var19 = point.getY() - this.maxY) == 0.0 ? 0 : (var19 < 0.0 ? -1 : 1);
         }

         if (var9 >= 0L) {
            if (var10000 > 0) {
               return false;
            }

            double var20;
            var10000 = (var20 = point.getZ() - this.minZ) == 0.0 ? 0 : (var20 < 0.0 ? -1 : 1);
         }

         if (var9 > 0L) {
            if (var10000 < 0) {
               return false;
            }

            double var21;
            var10000 = (var21 = point.getZ() - this.maxZ) == 0.0 ? 0 : (var21 < 0.0 ? -1 : 1);
         }

         if (var10000 <= 0) {
            return true;
         }
      }

      return false;
   }

   private boolean isVecInXZ(Point point, long var2) {
      long var8 = var2;
      var8 = a ^ var8;

      if (point != null) {
         double var18;
         int var10000 = (var18 = point.getX() - this.minX) == 0.0 ? 0 : (var18 < 0.0 ? -1 : 1);
         if (var8 >= 0L) {
            if (var10000 < 0) {
               return false;
            }

            double var19;
            var10000 = (var19 = point.getX() - this.maxX) == 0.0 ? 0 : (var19 < 0.0 ? -1 : 1);
         }

         if (var8 > 0L) {
            if (var10000 > 0) {
               return false;
            }

            double var20;
            var10000 = (var20 = point.getZ() - this.minZ) == 0.0 ? 0 : (var20 < 0.0 ? -1 : 1);
         }

         if (var8 > 0L) {
            if (var10000 < 0) {
               return false;
            }

            double var21;
            var10000 = (var21 = point.getZ() - this.maxZ) == 0.0 ? 0 : (var21 < 0.0 ? -1 : 1);
         }

         if (var10000 <= 0) {
            return true;
         }
      }

      return false;
   }

   private boolean isVecInXY(long var1, Point point) {
      long var8 = var1;

      var8 = a ^ var8;

      if (point != null) {
         double var18;
         int var10000 = (var18 = point.getX() - this.minX) == 0.0 ? 0 : (var18 < 0.0 ? -1 : 1);
         if (var8 >= 0L) {
            if (var10000 < 0) {
               return false;
            }

            double var19;
            var10000 = (var19 = point.getX() - this.maxX) == 0.0 ? 0 : (var19 < 0.0 ? -1 : 1);
         }

         if (var8 >= 0L) {
            if (var10000 > 0) {
               return false;
            }

            double var20;
            var10000 = (var20 = point.getY() - this.minY) == 0.0 ? 0 : (var20 < 0.0 ? -1 : 1);
         }

         if (var8 > 0L) {
            if (var10000 < 0) {
               return false;
            }

            double var21;
            var10000 = (var21 = point.getY() - this.maxY) == 0.0 ? 0 : (var21 < 0.0 ? -1 : 1);
         }

         if (var10000 <= 0) {
            return true;
         }
      }

      return false;
   }

   public MovingPoint calculateIntercept(Point point, Point point2, long var3) {
      long var11 = var3;
      var11 = a ^ var11;
      long xorValue3 = var11 ^ 94791915010801L;
      long xorValue4 = var11 ^ 129598566700006L;
      long xorValue5 = var11 ^ 116417411382135L;
      long xorValue6 = var11 ^ 82970304584754L;
      long xorValue7 = var11 ^ 34625135168899L;
      long xorValue8 = var11 ^ 137956524549121L;
      double var10000 ;

      final java.lang.Double minX2 = this.minX;
      java.lang.Long var10006Arg1 = xorValue7;

      Point point5 = point.getIntermediateWithXValue(point2, var10006Arg1, minX2);

      java.lang.Double maxX2 = this.maxX;
      java.lang.Long var10005Slot1 = xorValue7;

      Point point6 = point.getIntermediateWithXValue(point2, var10005Slot1, maxX2);
      double var10002 = this.minY;

      java.lang.Long var10005Slot2_ = xorValue4;
      java.lang.Double var10005Slot1_ = var10002;

      Point point7 = point.getIntermediateWithYValue(point2, var10005Slot1_, var10005Slot2_);
      var10002 = this.maxY;

      java.lang.Long var10005Slot2__ = xorValue4;
      java.lang.Double var10005Slot1__ = var10002;

      Point point8 = point.getIntermediateWithYValue(point2, var10005Slot1__, var10005Slot2__);

      java.lang.Double minZ2 = this.minZ;
      java.lang.Long var10005Slot0___ = xorValue6;

      Point point9 = point.getIntermediateWithZValue(var10005Slot0___, point2, minZ2);

      java.lang.Double maxZ2 = this.maxZ;
      java.lang.Long var10005Slot0____ = xorValue6;

      Point point10 = point.getIntermediateWithZValue(var10005Slot0____, point2, maxZ2);

      if (!this.isVecInYZ(point5, (Long)xorValue8)) {
         point5 = null;
      }

      if (!this.isVecInYZ(point6, (Long)xorValue8)) {
         point6 = null;
      }

      if (!this.isVecInXZ(point7, (Long)xorValue5)) {
         point7 = null;
      }

      if (!this.isVecInXZ(point8, (Long)xorValue5)) {
         point8 = null;
      }

      if (!this.isVecInXY((Long)xorValue3, point9)) {
         point9 = null;
      }

      if (!this.isVecInXY((Long)xorValue3, point10)) {
         point10 = null;
      }

      Point point11 = null;
      if (point5 != null) {
         point11 = point5;
      }

      if (point6 != null) {
         if (point11 != null) {
            var10000 = point.squareDistanceTo(point6);
            final me.frep.vulcan.spigot.util.reach.Point point112 = point11;
            if (var10000 < point.squareDistanceTo(point112)) {
               point11 = point6;
            }
         } else {
            point11 = point6;
         }
      }

      if (point7 != null) {
         if (point11 != null) {
            var10000 = point.squareDistanceTo(point7);
            final me.frep.vulcan.spigot.util.reach.Point point113 = point11;
            if (var10000 < point.squareDistanceTo(point113)) {
               point11 = point7;
            }
         } else {
            point11 = point7;
         }
      }

      if (point8 != null) {
         if (point11 != null) {
            var10000 = point.squareDistanceTo(point8);
            final me.frep.vulcan.spigot.util.reach.Point point114 = point11;
            if (var10000 < point.squareDistanceTo(point114)) {
               point11 = point8;
            }
         } else {
            point11 = point8;
         }
      }

      if (point9 != null) {
         if (point11 != null) {
            var10000 = point.squareDistanceTo(point9);
            final me.frep.vulcan.spigot.util.reach.Point point115 = point11;
            if (var10000 < point.squareDistanceTo(point115)) {
               point11 = point9;
            }
         } else {
            point11 = point9;
         }
      }

      if (point10 != null) {
         if (point11 != null) {
            var10000 = point.squareDistanceTo(point10);
            final me.frep.vulcan.spigot.util.reach.Point point116 = point11;
            if (var10000 < point.squareDistanceTo(point116)) {
               point11 = point10;
            }
         } else {
            point11 = point10;
         }
      }

      if (point11 == null) {
         return null;
      }

      EnumFacing enumFacing;
      if (point11 == point5) {
         enumFacing = EnumFacing.WEST;
      } else if (point11 == point6) {
         enumFacing = EnumFacing.EAST;
      } else if (point11 == point7) {
         enumFacing = EnumFacing.DOWN;
      } else if (point11 == point8) {
         enumFacing = EnumFacing.UP;
      } else if (point11 == point9) {
         enumFacing = EnumFacing.NORTH;
      } else {
         enumFacing = EnumFacing.SOUTH;
      }

      return new MovingPoint(point11, enumFacing);
   }

   public BoundingBox cloneBB() {
      return new BoundingBox(this.minX, this.maxX, this.minY, this.maxY, this.minZ, this.maxZ);
   }

   public double getMinX() {
      return this.minX;
   }

   public double getMinY() {
      return this.minY;
   }

   public double getMinZ() {
      return this.minZ;
   }

   public double getMaxX() {
      return this.maxX;
   }

   public double getMaxY() {
      return this.maxY;
   }

   public double getMaxZ() {
      return this.maxZ;
   }

   public long getTimestamp() {
      return this.timestamp;
   }

   public void setMinX(double var1) {
      this.minX = var1;
   }

   public void setMinY(double var1) {
      this.minY = var1;
   }

   public void setMinZ(double var1) {
      this.minZ = var1;
   }

   public void setMaxX(double var1) {
      this.maxX = var1;
   }

   public void setMaxY(double var1) {
      this.maxY = var1;
   }

   public void setMaxZ(double var1) {
      this.maxZ = var1;
   }

   public static void setBoundingBoxControlState(String[] stringArray) {
      Vulcan_m = stringArray;
   }

   // Legacy entry retained for reflective and external callers.
   public static void method_a7bcd5a441c8(String[] stringArray) {
      setBoundingBoxControlState(stringArray);
   }

   public static String[] getBoundingBoxControlState() {
      return Vulcan_m;
   }

   // Legacy entry retained for reflective and external callers.
   public static String[] method_e55d3d68106e() {
      return getBoundingBoxControlState();
   }

   private static RuntimeException a(RuntimeException runtimeException) {
      return runtimeException;
   }
}
