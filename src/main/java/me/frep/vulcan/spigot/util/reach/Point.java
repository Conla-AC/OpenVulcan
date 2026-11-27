package me.frep.vulcan.spigot.util.reach;
import me.frep.vulcan.spigot.util.nms.MathHelper;

import org.bukkit.block.BlockFace;
import org.bukkit.util.Vector;

public class Point {
   private final double x;
   private final double y;
   private final double z;
   private static int[] Vulcan_i = null;
   private static final long a = 77497669385607L;

   public Point(double var1, double var3, double var5) {
      super();

      if (var1 == -0.0) {
         var1 = 0.0;
      }

      if (var3 == -0.0) {
         var3 = 0.0;
      }

      if (var5 == -0.0) {
         var5 = 0.0;
      }

      this.x = var1;
      this.y = var3;
      this.z = var5;
   }

   public Point(Point recovered_72e791760b) {
      this(recovered_72e791760b.getX(), recovered_72e791760b.getY(), recovered_72e791760b.getZ());
   }

   public Point(Vector vector) {
      this(vector.getX(), vector.getY(), vector.getZ());
   }

   public Point subtractReverse(Point point) {
      return new Point(point.x - this.x, point.y - this.y, point.z - this.z);
   }

   public Point normalize(long var1) {
      double var9 = MathHelper.sqrt_double((Double)(this.x * this.x + this.y * this.y + this.z * this.z));
      return var9 < 1.0E-4
      ? new Point(0.0, 0.0, 0.0)
      : new Point(this.x / var9, this.y / var9, this.z / var9);
   }

   public double dotProduct(Point point) {
      return this.x * point.x + this.y * point.y + this.z * point.z;
   }

   public Point crossProduct(Point point) {
      return new Point(
         this.y * point.z - this.z * point.y,
         this.z * point.x - this.x * point.z,
         this.x * point.y - this.y * point.x
      );
   }

   public Point method_dd23655eb5c4(Point point) {
      double var10001 = point.x;
      double var10002 = point.y;

      final java.lang.Double var10005Arg2 = point.z;
      java.lang.Double var10005Arg1 = var10002;
      java.lang.Double var10005Arg0 = var10001;

      return this.subtract(var10005Arg0, var10005Arg1, var10005Arg2);
   }

   public Point subtract(double var1, double var3, double var5) {
      double var10001 = -var1;
      double var10002 = -var3;

      final java.lang.Double var10005Arg2_ = -var5;
      java.lang.Double var10005Arg1_ = var10002;
      java.lang.Double var10005Arg0_ = var10001;

      return this.addVector(var10005Arg0_, var10005Arg1_, var10005Arg2_);
   }

   public Point add(Point point) {
      double var10001 = point.x;
      double var10002 = point.y;

      final java.lang.Double var10005Arg2__ = point.z;
      java.lang.Double var10005Arg1__ = var10002;
      java.lang.Double var10005Arg0__ = var10001;

      return this.addVector(var10005Arg0__, var10005Arg1__, var10005Arg2__);
   }

   public Point addVector(double var1, double var3, double var5) {
      return new Point(this.x + var1, this.y + var3, this.z + var5);
   }

   public double distanceTo(Point point) {
      double var7 = point.x - this.x;
      double var9 = point.y - this.y;
      double var11 = point.z - this.z;

      return MathHelper.sqrt_double((Double)(var7 * var7 + var9 * var9 + var11 * var11));
   }

   public double distanceXZTo(Point point) {
      double var7 = point.x - this.x;
      double var9 = point.z - this.z;

      return MathHelper.sqrt_double((Double)(var7 * var7 + var9 * var9));
   }

   public double squareDistanceTo(Point point) {
      double var7 = point.x - this.x;
      double var9 = point.y - this.y;
      double var11 = point.z - this.z;
      return var7 * var7 + var9 * var9 + var11 * var11;
   }

   public double squareDistanceXZTo(Point point) {
      double var7 = point.x - this.x;
      double var9 = point.z - this.z;
      return var7 * var7 + var9 * var9;
   }

   public double squareDistanceYTo(Point point) {
      return point.y - this.y;
   }

   public double lengthVector() {
      return MathHelper.sqrt_double((Double)(this.x * this.x + this.y * this.y + this.z * this.z));
   }

   public double lengthSquared() {
      return this.x * this.x + this.y * this.y + this.z * this.z;
   }

   public double lengthXZSquared() {
      return this.x * this.x + this.z * this.z;
   }

   public Point getRelative(BlockFace blockFace) {
      return new Point(this.x + blockFace.getModX(), this.y + blockFace.getModY(), this.z + blockFace.getModZ());
   }

   public Point getIntermediateWithXValue(Point point, long var2, double var4) {
      long var11 = var2;

      var11 = a ^ var11;

      double var16 = point.x - this.x;
      double var18 = point.y - this.y;
      double var20 = point.z - this.z;
      if (var16 * var16 < 1.0E-7F) {
         return null;
      }

      double var22 = (var4 - this.x) / var16;
      double var27;
      int var25 = (var27 = var22 - 0.0) == 0.0 ? 0 : (var27 < 0.0 ? -1 : 1);
      if (var11 > 0L) {
         if (var25 < 0) {
            return null;
         }

         double var28;
         var25 = (var28 = var22 - 1.0) == 0.0 ? 0 : (var28 < 0.0 ? -1 : 1);
      }

      return var25 <= 0 ? new Point(this.x + var16 * var22, this.y + var18 * var22, this.z + var20 * var22) : null;
   }

   public Point getIntermediateWithYValue(Point point, double var2, long var4) {
      long var12 = var4;
      var12 = a ^ var12;

      double var16 = point.x - this.x;
      double var18 = point.y - this.y;
      double var20 = point.z - this.z;
      if (var18 * var18 < 1.0E-7F) {
         return null;
      }

      double var22 = (var2 - this.y) / var18;
      double var27;
      int var25 = (var27 = var22 - 0.0) == 0.0 ? 0 : (var27 < 0.0 ? -1 : 1);
      if (var12 >= 0L) {
         if (var25 < 0) {
            return null;
         }

         double var28;
         var25 = (var28 = var22 - 1.0) == 0.0 ? 0 : (var28 < 0.0 ? -1 : 1);
      }

      return var25 <= 0 ? new Point(this.x + var16 * var22, this.y + var18 * var22, this.z + var20 * var22) : null;
   }

   public Point getIntermediateWithZValue(long var1, Point point, double var4) {
      long var10 = var1;

      var10 = a ^ var10;

      double var16 = point.x - this.x;
      double var18 = point.y - this.y;
      double var20 = point.z - this.z;
      if (var20 * var20 < 1.0E-7F) {
         return null;
      }

      double var22 = (var4 - this.z) / var20;
      double var27;
      int var25 = (var27 = var22 - 0.0) == 0.0 ? 0 : (var27 < 0.0 ? -1 : 1);
      if (var10 >= 0L) {
         if (var25 < 0) {
            return null;
         }

         double var28;
         var25 = (var28 = var22 - 1.0) == 0.0 ? 0 : (var28 < 0.0 ? -1 : 1);
      }

      return var25 <= 0 ? new Point(this.x + var16 * var22, this.y + var18 * var22, this.z + var20 * var22) : null;
   }

   public Point rotatePitch(long var1, float var3) {
      float var12 = MathHelper.cos((Float)var3);

      float var13 = MathHelper.sin((Float)var3);

      double var16 = this.y * var12 + this.z * var13;
      double var18 = this.z * var12 - this.y * var13;
      return new Point(this.x, var16, var18);
   }

   public Point rotateYaw(float var1, long var2) {
      float var12 = MathHelper.cos((Float)var1);

      float var13 = MathHelper.sin((Float)var1);
      double var14 = this.x * var12 + this.z * var13;

      double var18 = this.z * var12 - this.x * var13;
      return new Point(var14, this.y, var18);
   }

   public Vector toVector() {
      return new Vector(this.x, this.y, this.z);
   }

   public int getBlockX(long var1) {
      long var7 = var1;
      var7 = a ^ var7;
      long xorValue = var7 ^ 66343505159752L;

      final java.lang.Long var10003Arg1 = xorValue;
      java.lang.Double var10003Arg0 = this.x;

      return MathHelper.floor_double(var10003Arg0, var10003Arg1);
   }

   public int getBlockY(long var1) {
      long var7 = var1;
      var7 = a ^ var7;
      long xorValue2 = var7 ^ 115273450229836L;

      final java.lang.Long var10003Arg1_ = xorValue2;
      java.lang.Double var10003Arg0_ = this.y;

      return MathHelper.floor_double(var10003Arg0_, var10003Arg1_);
   }

   public int getBlockZ(long var1) {
      long var7 = var1;
      var7 = a ^ var7;
      long xorValue3 = var7 ^ 7143283929455L;

      final java.lang.Long var10003Arg1__ = xorValue3;
      java.lang.Double var10003Arg0__ = this.z;

      return MathHelper.floor_double(var10003Arg0__, var10003Arg1__);
   }

   public Point scale(double var1) {
      final java.lang.Double var10005Arg2___ = var1;
      java.lang.Double var10005Arg1___ = var1;
      java.lang.Double var10005Arg0___ = var1;

      return this.mul(var10005Arg0___, var10005Arg1___, var10005Arg2___);
   }

   public Point mul(double var1, double var3, double var5) {
      return new Point(this.x * var1, this.y * var3, this.z * var5);
   }

   public double dot(Point point) {
      return this.x * point.x + this.y * point.y + this.z * point.z;
   }

   public float angle(Point point) {
      double var10000 = this.dot(point);

      double var10001 = this.lengthVector();

      double var7 = var10000 / (var10001 * point.lengthVector());
      return (float)Math.acos(var7);
   }

   @Override
   public String toString() {
      return ("" + "Point{x=" + this.x + ", y=" + this.y + ", z=" + this.z + '}');
   }

   public double getX() {
      return this.x;
   }

   public double getY() {
      return this.y;
   }

   public double getZ() {
      return this.z;
   }

   public static void setPointControlState(int[] intArray) {
      Vulcan_i = intArray;
   }

   // Legacy entry retained for reflective and external callers.
   public static void method_deb0b2c69a50(int[] intArray) {
      setPointControlState(intArray);
   }

   public static int[] getPointControlState() {
      return Vulcan_i;
   }

   // Legacy entry retained for reflective and external callers.
   public static int[] method_eacf443eeb2e() {
      return getPointControlState();
   }

   private static RuntimeException a(RuntimeException runtimeException) {
      return runtimeException;
   }
}
