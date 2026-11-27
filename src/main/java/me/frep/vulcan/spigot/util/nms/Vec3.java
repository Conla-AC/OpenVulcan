package me.frep.vulcan.spigot.util.nms;
import me.frep.vulcan.spigot.util.nms.MathHelper;
import me.frep.vulcan.spigot.util.nms.Vec3i;

import me.frep.vulcan.spigot.check.AbstractCheck;

public class Vec3 {
   public final double xCoord;
   public final double yCoord;
   public final double zCoord;
   private static final String __OBFID = "CL_00000612";
   private static final long a = 37023622633408L;

   public static String spigot() {
      return "%%__USER__%%";
   }

   public static String nonce() {
      return "%%__NONCE__%%";
   }

   public static String resource() {
      return "%%__RESOURCE__%%";
   }

   public Vec3(double d, double d2, double d3) {
      AbstractCheck[] checks = Vec3i.getVec3iControlState();
      if (checks != null) {
         if (d == 0.0) {
            d = 0.0;
         }
         if (d2 == 0.0) {
            d2 = 0.0;
         }
         if (d3 == 0.0) {
            d3 = 0.0;
         }
      } else if (d == 0.0) {
         // The original sentinel-null path normalizes z based on x, not z.
         d3 = 0.0;
      }
      this.xCoord = d;
      this.yCoord = d2;
      this.zCoord = d3;
   }

   public Vec3 subtractReverse(Vec3 vec3) {
      return new Vec3(vec3.xCoord - this.xCoord, vec3.yCoord - this.yCoord, vec3.zCoord - this.zCoord);
   }

   public Vec3 normalize(long var1) {
      double var9 = MathHelper.sqrt_double((Double)(this.xCoord * this.xCoord + this.yCoord * this.yCoord + this.zCoord * this.zCoord));
      return var9 < 1.0E-4
      ? new Vec3(0.0, 0.0, 0.0)
      : new Vec3(this.xCoord / var9, this.yCoord / var9, this.zCoord / var9);
   }

   public double dotProduct(Vec3 vec3) {
      return this.xCoord * vec3.xCoord + this.yCoord * vec3.yCoord + this.zCoord * vec3.zCoord;
   }

   public Vec3 crossProduct(Vec3 vec3) {
      return new Vec3(
         this.yCoord * vec3.zCoord - this.zCoord * vec3.yCoord,
         this.zCoord * vec3.xCoord - this.xCoord * vec3.zCoord,
         this.xCoord * vec3.yCoord - this.yCoord * vec3.xCoord
      );
   }

   public Vec3 method_5d6de23d688c(Vec3 vec3) {
      double xCoord2 = vec3.xCoord;
      double yCoord2 = vec3.yCoord;

      final java.lang.Double zCoord2 = vec3.zCoord;
      java.lang.Double var10005Arg1 = yCoord2;
      java.lang.Double var10005Arg0 = xCoord2;

      return this.subtract(var10005Arg0, var10005Arg1, zCoord2);
   }

   // Readable facade preserves dispatch through the legacy virtual entry.
   public Vec3 subtract(Vec3 vec3) {
      return method_5d6de23d688c(vec3);
   }

   public Vec3 subtract(double var1, double var3, double var5) {
      double var10001 = -var1;
      double var10002 = -var3;

      final java.lang.Double var10005Arg2_ = -var5;
      java.lang.Double var10005Arg1_ = var10002;
      java.lang.Double var10005Arg0_ = var10001;

      return this.addVector(var10005Arg0_, var10005Arg1_, var10005Arg2_);
   }

   public Vec3 add(Vec3 vec3) {
      double xCoord3 = vec3.xCoord;
      double yCoord3 = vec3.yCoord;

      final java.lang.Double zCoord3 = vec3.zCoord;
      java.lang.Double var10005Arg1__ = yCoord3;
      java.lang.Double var10005Arg0__ = xCoord3;

      return this.addVector(var10005Arg0__, var10005Arg1__, zCoord3);
   }

   public Vec3 addVector(double var1, double var3, double var5) {
      return new Vec3(this.xCoord + var1, this.yCoord + var3, this.zCoord + var5);
   }

   public double distanceTo(Vec3 vec3) {
      double var7 = vec3.xCoord - this.xCoord;
      double var9 = vec3.yCoord - this.yCoord;
      double var11 = vec3.zCoord - this.zCoord;

      return MathHelper.sqrt_double((Double)(var7 * var7 + var9 * var9 + var11 * var11));
   }

   public double squareDistanceTo(Vec3 vec3) {
      double var7 = vec3.xCoord - this.xCoord;
      double var9 = vec3.yCoord - this.yCoord;
      double var11 = vec3.zCoord - this.zCoord;
      return var7 * var7 + var9 * var9 + var11 * var11;
   }

   public double lengthVector() {
      return MathHelper.sqrt_double((Double)(this.xCoord * this.xCoord + this.yCoord * this.yCoord + this.zCoord * this.zCoord));
   }

   public Vec3 getIntermediateWithXValue(Vec3 vec3, long var2, double var4) {
      long var11 = var2;

      var11 = a ^ var11;
      AbstractCheck[] abstractCheckArray = Vec3i.getVec3iControlState();
      double var16 = vec3.xCoord - this.xCoord;

      double var18 = vec3.yCoord - this.yCoord;
      double var20 = vec3.zCoord - this.zCoord;
      double var25 = var16 * var16;
      double var10001 = 1.0E-7F;
      if (abstractCheckArray != null) {
         if (var25 < 1.0E-7F) {
            return null;
         }

         var25 = var4 - this.xCoord;
         var10001 = var16;
      }

      double var22 = var25 / var10001;
      double var28;
      int var26 = (var28 = var22 - 0.0) == 0.0 ? 0 : (var28 < 0.0 ? -1 : 1);
      if (var11 >= 0L && abstractCheckArray != null) {
         if (var26 < 0) {
            return null;
         }

         double var29;
         var26 = (var29 = var22 - 1.0) == 0.0 ? 0 : (var29 < 0.0 ? -1 : 1);
      }

      return var26 <= 0 ? new Vec3(this.xCoord + var16 * var22, this.yCoord + var18 * var22, this.zCoord + var20 * var22) : null;
   }

   public Vec3 getIntermediateWithYValue(Vec3 vec3, double var2, long var4) {
      long var13 = var4;
      var13 = a ^ var13;
      AbstractCheck[] abstractCheckArray = Vec3i.getVec3iControlState();
      double var16 = vec3.xCoord - this.xCoord;

      double var18 = vec3.yCoord - this.yCoord;
      double var20 = vec3.zCoord - this.zCoord;
      double var25 = var18 * var18;
      double var10001 = 1.0E-7F;
      if (abstractCheckArray != null) {
         if (var25 < 1.0E-7F) {
            return null;
         }

         var25 = var2 - this.yCoord;
         var10001 = var18;
      }

      double var22 = var25 / var10001;
      double var28;
      int var26 = (var28 = var22 - 0.0) == 0.0 ? 0 : (var28 < 0.0 ? -1 : 1);
      if (var13 >= 0L && abstractCheckArray != null) {
         if (var26 < 0) {
            return null;
         }

         double var29;
         var26 = (var29 = var22 - 1.0) == 0.0 ? 0 : (var29 < 0.0 ? -1 : 1);
      }

      return var26 <= 0 ? new Vec3(this.xCoord + var16 * var22, this.yCoord + var18 * var22, this.zCoord + var20 * var22) : null;
   }

   public Vec3 getIntermediateWithZValue(Vec3 vec3, long var2, double var4) {
      long var10 = var2;

      var10 = a ^ var10;
      double var16 = vec3.xCoord - this.xCoord;
      AbstractCheck[] abstractCheckArray = Vec3i.getVec3iControlState();
      double var18 = vec3.yCoord - this.yCoord;

      double var20 = vec3.zCoord - this.zCoord;
      double var25 = var20 * var20;
      double var10001 = 1.0E-7F;
      if (abstractCheckArray != null) {
         if (var25 < 1.0E-7F) {
            return null;
         }

         var25 = var4 - this.zCoord;
         var10001 = var20;
      }

      double var22 = var25 / var10001;
      double var28;
      int var26 = (var28 = var22 - 0.0) == 0.0 ? 0 : (var28 < 0.0 ? -1 : 1);
      if (var10 >= 0L && abstractCheckArray != null) {
         if (var26 < 0) {
            return null;
         }

         double var29;
         var26 = (var29 = var22 - 1.0) == 0.0 ? 0 : (var29 < 0.0 ? -1 : 1);
      }

      return var26 <= 0 ? new Vec3(this.xCoord + var16 * var22, this.yCoord + var18 * var22, this.zCoord + var20 * var22) : null;
   }

   @Override
   public String toString() {
      return ("" + "(" + this.xCoord + ", " + this.yCoord + ", " + this.zCoord + ")");
   }

   public Vec3 rotatePitch(float var1) {
      float var7 = MathHelper.cos((Float)var1);

      float var8 = MathHelper.sin((Float)var1);

      double var11 = this.yCoord * var7 + this.zCoord * var8;
      double var13 = this.zCoord * var7 - this.yCoord * var8;
      return new Vec3(this.xCoord, var11, var13);
   }

   public Vec3 rotateYaw(float var1) {
      float var7 = MathHelper.cos((Float)var1);

      float var8 = MathHelper.sin((Float)var1);
      double var9 = this.xCoord * var7 + this.zCoord * var8;

      double var13 = this.zCoord * var7 - this.xCoord * var8;
      return new Vec3(var9, this.yCoord, var13);
   }

   public double getXCoord() {
      return this.xCoord;
   }

   public double getYCoord() {
      return this.yCoord;
   }

   public double getZCoord() {
      return this.zCoord;
   }

   private static RuntimeException a(RuntimeException runtimeException) {
      return runtimeException;
   }
}
