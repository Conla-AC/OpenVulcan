package me.frep.vulcan.spigot.util.nms;
import me.frep.vulcan.spigot.util.nms.MathHelper;
import me.frep.vulcan.spigot.util.nms.Vec3;
import me.frep.vulcan.spigot.PermutedKeyState;

import java.lang.invoke.MethodHandles;
import me.frep.vulcan.spigot.check.AbstractCheck;

public class Vec3i implements Comparable {
   public static final Vec3i NULL_VECTOR;
   private final int x;
   private final int y;
   private final int z;
   private static final String __OBFID;
   private static AbstractCheck[] Vulcan_p;
   private static final long a = PermutedKeyState.createTransform(-2873802695128395466L, 4347500518307052627L, MethodHandles.lookup().lookupClass()).advanceAndExtract(128600198617230L);

   public Vec3i(int var1, int var2, int var3) {
      this.x = var1;
      this.y = var2;
      this.z = var3;
   }

   public Vec3i(double d, double d2, double d3) {
      this(prepareConstructorState53_0(d, d2, d3), d, d2, d3);
   }

   private Vec3i(ConstructorState53_0 state, double d, double d2, double d3) {
      this(state.argument0, state.argument1, state.argument2);
      long l2 = state.local_l2;
      Object[] objectArray = state.local_objectArray;
      Object[] objectArray2 = state.local_objectArray2;
      Object[] objectArray3 = state.local_objectArray3;
      Object[] objectArray4 = state.local_objectArray4;
      Object[] objectArray5 = state.local_objectArray5;
      Object[] objectArray6 = state.local_objectArray6;
   }

   private static ConstructorState53_0 prepareConstructorState53_0(double d, double d2, double d3) {
      long l2 = (a ^ 0x1DB7626E2F8EL) ^ 0x3A45413CD825L;
      Object[] objectArray = new Object[2];
      objectArray[1] = l2;
      objectArray[0] = d;

      Object[] objectArray3 = new Object[2];
      objectArray3[1] = l2;
      objectArray3[0] = d2;

      Object[] objectArray5 = new Object[2];
      objectArray5[1] = l2;
      objectArray5[0] = d3;

      return new ConstructorState53_0(MathHelper.floor_double((Double)objectArray[0], (Long)objectArray[1]), MathHelper.floor_double((Double)objectArray3[0], (Long)objectArray3[1]), MathHelper.floor_double((Double)objectArray5[0], (Long)objectArray5[1]), l2, objectArray, objectArray, objectArray3, objectArray3, objectArray5, objectArray5);
   }

   private static final class ConstructorState53_0 {
      final int argument0;
      final int argument1;
      final int argument2;
      final long local_l2;
      final Object[] local_objectArray;
      final Object[] local_objectArray2;
      final Object[] local_objectArray3;
      final Object[] local_objectArray4;
      final Object[] local_objectArray5;
      final Object[] local_objectArray6;
      ConstructorState53_0(int argument0, int argument1, int argument2, long local_l2, Object[] local_objectArray, Object[] local_objectArray2, Object[] local_objectArray3, Object[] local_objectArray4, Object[] local_objectArray5, Object[] local_objectArray6) {
         this.argument0 = argument0;
         this.argument1 = argument1;
         this.argument2 = argument2;
         this.local_l2 = local_l2;
         this.local_objectArray = local_objectArray;
         this.local_objectArray2 = local_objectArray2;
         this.local_objectArray3 = local_objectArray3;
         this.local_objectArray4 = local_objectArray4;
         this.local_objectArray5 = local_objectArray5;
         this.local_objectArray6 = local_objectArray6;
      }
   }

   @Override
   public boolean equals(Object var1) {
      AbstractCheck[] abstractCheckArray = getVec3iControlState();
      Object var10000 = this;
      if (abstractCheckArray != null) {
         if (this == var1) {
            return true;
         }

         var10000 = var1;
      }

      if (abstractCheckArray != null) {
         if (!(var10000 instanceof Vec3i)) {
            return false;
         }

         var10000 = var1;
      }

      Vec3i vec3i = (Vec3i)var10000;

      int var12 = this.getX();

      int var10001 = vec3i.getX();
      if (abstractCheckArray != null) {
         if (var12 != var10001) {
            return false;
         }

         var12 = this.getY();

         var10001 = vec3i.getY();
      }

      if (abstractCheckArray != null) {
         if (var12 != var10001) {
            return false;
         }

         var12 = this.getZ();

         var10001 = vec3i.getZ();
      }

      return var12 == var10001;
   }

   @Override
   public int hashCode() {
      int var10000 = this.getY();

      var10000 = (var10000 + this.getZ() * 31) * 31;

      return var10000 + this.getX();
   }

   public int compareTo(Vec3i vec3i, long var2) {
      long var9 = var2;
      var9 = a ^ var9;
      AbstractCheck[] abstractCheckArray = getVec3iControlState();

      int var10000 = this.getY();

      int var10001 = vec3i.getY();
      if (abstractCheckArray != null) {
         if (var10000 == var10001) {
            int var23 = this.getZ();
            if (var9 >= 0L) {
               int var25 = vec3i.getZ();

               if (var23 == var25) {
                  var10000 = this.getX();

                  return var10000 - vec3i.getX();
               }

               var23 = this.getZ();

               var25 = vec3i.getZ();

               var23 -= var25;
            }

            return var23;
         }

         var10000 = this.getY();

         var10001 = vec3i.getY();
      }

      return var10000 - var10001;
   }

   public int getX() {
      return this.x;
   }

   public int getY() {
      return this.y;
   }

   public int getZ() {
      return this.z;
   }

   public Vec3i crossProduct(Vec3i vec3i) {
      int var10002 = this.getY();

      var10002 *= vec3i.getZ();

      int var10003 = this.getZ();

      var10002 -= var10003 * vec3i.getY();

      var10003 = this.getZ();

      var10003 *= vec3i.getX();

      int var10004 = this.getX();

      var10003 -= var10004 * vec3i.getZ();

      var10004 = this.getX();

      var10004 *= vec3i.getY();

      int var10005 = this.getY();

      return new Vec3i(var10002, var10003, var10004 - var10005 * vec3i.getX());
   }

   public double distanceSq(double var1, double var3, double var5) {
      double var17 = this.getX() - var1;

      double var19 = this.getY() - var3;

      double var21 = this.getZ() - var5;
      return var17 * var17 + var19 * var19 + var21 * var21;
   }

   public double distanceSqToCenter(double var1, double var3, double var5) {
      double var17 = this.getX() + 0.5 - var1;

      double var19 = this.getY() + 0.5 - var3;

      double var21 = this.getZ() + 0.5 - var5;
      return var17 * var17 + var19 * var19 + var21 * var21;
   }

   public double method_df804602e5c8(Vec3 vec3) {
      double xcoord = vec3.getXCoord();

      double ycoord = vec3.getYCoord();

      final java.lang.Double zCoord = vec3.getZCoord();
      java.lang.Double ycoord2 = ycoord;
      java.lang.Double xcoord2 = xcoord;

      return this.distanceSq(xcoord2, ycoord2, zCoord);
   }

   @Override
   public int compareTo(Object vec3i2) {
      long xorValue = (a ^ 113406777802132L) ^ 2737292127185L;

      return this.compareTo((((Vec3i)vec3i2)), (Long)xorValue);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static {
      // Strings verified from the original initializer; keep business initialization below.
      if (getVec3iControlState() == null) {
         setVec3iControlState((me.frep.vulcan.spigot.check.AbstractCheck[])(new AbstractCheck[4]));
      }
      __OBFID = "CL_00002315";
      NULL_VECTOR = new Vec3i(0, 0, 0);
   }

   public static void setVec3iControlState(AbstractCheck[] abstractCheckArray) {
      Vulcan_p = abstractCheckArray;
   }

   // Legacy entry retained for reflective and external callers.
   public static void method_2c410b06010b(AbstractCheck[] abstractCheckArray) {
      setVec3iControlState(abstractCheckArray);
   }

   public static AbstractCheck[] getVec3iControlState() {
      return Vulcan_p;
   }

   // Legacy entry retained for reflective and external callers.
   public static AbstractCheck[] method_fcabbac61875() {
      return getVec3iControlState();
   }

   private static RuntimeException a(RuntimeException runtimeException) {
      return runtimeException;
   }
}
