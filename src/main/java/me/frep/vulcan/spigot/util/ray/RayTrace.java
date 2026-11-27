package me.frep.vulcan.spigot.util.ray;
import me.frep.vulcan.spigot.PermutedKeyState;

import java.lang.invoke.MethodHandles;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import me.frep.vulcan.spigot.check.AbstractCheck;
import org.bukkit.Effect;
import org.bukkit.World;
import org.bukkit.util.Vector;

public class RayTrace {
   Vector origin;
   Vector direction;
   private static int[] Vulcan_C;
   private static final long a = PermutedKeyState.createTransform(4669447658462190957L, -5905825261383969603L, MethodHandles.lookup().lookupClass()).advanceAndExtract(135225445208749L);

   public RayTrace(Vector vector, Vector vector2) {
      this.origin = vector;
      this.direction = vector2;
   }

   public static boolean intersects(Vector vector, Vector vector2, long var2, Vector vector3) {
      long var10 = var2;

      var10 = a ^ var10;
      int[] intArray = getRayTraceControlState();
      double var19;
      int var10000 = (var19 = vector.getX() - vector2.getX()) == 0.0 ? 0 : (var19 < 0.0 ? -1 : 1);
      if (intArray != null) {
         if (var10000 >= 0) {
            double var20;
            int var15 = (var20 = vector.getX() - vector3.getX()) == 0.0 ? 0 : (var20 < 0.0 ? -1 : 1);

            if (var10 > 0L && intArray != null) {
               if (var15 > 0) {
                  var10000 = 0;
                  return ((var10000 & 1) != 0);
               }

               double var21;
               var15 = (var21 = vector.getY() - vector2.getY()) == 0.0 ? 0 : (var21 < 0.0 ? -1 : 1);
            }

            if (var15 >= 0) {
               double var22;
               int var16 = (var22 = vector.getY() - vector3.getY()) == 0.0 ? 0 : (var22 < 0.0 ? -1 : 1);
               { if ((!(var10 >= 0L) || intArray == null)) {
                     if (var16 >= 0) {
                        double var24;
                        int var17 = (var24 = vector.getZ() - vector3.getZ()) == 0.0 ? 0 : (var24 < 0.0 ? -1 : 1);

                        if (!(var17 > 0)) {
                           var17 = 1;
                           return ((var17 & 1) != 0);
                        }
                     }
                     var16 = 0;
                     return ((var16 & 1) != 0);
                  }
                  { if (!(var16 > 0)) {
                        double var23;
                        var16 = (var23 = vector.getZ() - vector2.getZ()) == 0.0 ? 0 : (var23 < 0.0 ? -1 : 1);
                        if (var16 >= 0) {
                           double var24;
                           int var17 = (var24 = vector.getZ() - vector3.getZ()) == 0.0 ? 0 : (var24 < 0.0 ? -1 : 1);

                           if (!(var17 > 0)) {
                              var17 = 1;
                              return ((var17 & 1) != 0);
                           }
                        }
                        var16 = 0;
                        return ((var16 & 1) != 0);
                     } } }
            }

            var15 = 0;

            return ((var15 & 1) != 0);
         }

         var10000 = 0;
      }

      return ((var10000 & 1) != 0);
   }

   public Vector getPostion(double var1) {
      return this.origin.clone().add(this.direction.clone().multiply(var1));
   }

   public boolean isOnLine(Vector vector, long var2) {
      int[] intArray2;

      long var8 = var2;
      var8 = a ^ var8;
      int[] intArray4 = getRayTraceControlState();
      double var12 = (vector.getX() - this.origin.getX()) / this.direction.getX();
      int[] intArray3 = intArray4;
      double var16;
      int var15 = (var16 = vector.getBlockY() - (this.origin.getY() + var12 * this.direction.getY())) == 0.0 ? 0 : (var16 < 0.0 ? -1 : 1);
      if (intArray3 != null) {
         if (var15 == 0) {
            double var17;
            var15 = (var17 = vector.getBlockZ() - (this.origin.getZ() + var12 * this.direction.getZ())) == 0.0 ? 0 : (var17 < 0.0 ? -1 : 1);
            intArray2 = intArray3;
            if (!(var8 <= 0L)) {
               if ((var15 == 0)) {
                  return true;
               }
               var15 = 0;

               intArray2 = intArray3;
            }
         } else {
            var15 = 0;

            intArray2 = intArray3;
         }
      } else {
         intArray2 = intArray3;
      }

      if (intArray2 == null) {
         AbstractCheck.setControlSentinel(true);
      }

      return ((var15 & 1) != 0);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   public List method_cafe7a21c362(double var1, double var3, long var5) {
      java.util.ArrayList arrayList;

      long var15 = var5;
      var15 = a ^ var15;
      int[] intArray5 = getRayTraceControlState();
      ArrayList arrayList2 = new ArrayList();
      double var19 = 0.0;

      while (true) {
         boolean advanceSampleIteration = false;

         if (var19 <= var1) {
            arrayList = arrayList2;
            if (intArray5 == null) {
               break;
            }

            final java.lang.Double var21Arg0 = var19;
            arrayList2.add(this.getPostion(var21Arg0));
            var19 += var3;

            continue;
         }

         while (var15 < 0L) {
            if (intArray5 != null) { advanceSampleIteration = true; break; }
         }
         if (advanceSampleIteration) { continue; }

         arrayList = arrayList2;
         break;
      }

      return arrayList;
   }

   // Readable facade preserves dispatch through the legacy virtual entry.
   public List samplePositions(double var1, double var3, long var5) {
      return method_cafe7a21c362(var1, var3, var5);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   public List traverse(double var1, double var3, long var5, double var7) {
      java.util.ArrayList arrayList3;

      long var17 = var5;

      var17 = a ^ var17;
      int[] intArray6 = getRayTraceControlState();
      ArrayList arrayList4 = new ArrayList();

      double var23 = var1;

      while (true) {
         boolean advanceSampleIteration = false;

         if (var23 <= var3) {
            arrayList3 = arrayList4;
            if (intArray6 == null) {
               break;
            }

            final java.lang.Double var25Arg0 = var23;
            arrayList4.add(this.getPostion(var25Arg0));
            var23 += var7;

            continue;
         }

         while (var17 < 0L) {
            if (intArray6 != null) { advanceSampleIteration = true; break; }
         }
         if (advanceSampleIteration) { continue; }

         arrayList3 = arrayList4;
         break;
      }

      return arrayList3;
   }

   public List getBlocks(World world, long var2, double var4, double var6) {
      World world2 = world;
      long var13 = var2;

      var13 = a ^ var13;
      long xorValue = var13 ^ 6597459408020L;
      getRayTraceControlState();
      ArrayList blocks = new ArrayList();

      final java.lang.Long var10006Arg2 = xorValue;
      java.lang.Double var10006Arg1 = var6;
      java.lang.Double var10006Arg0 = var4;

      this.samplePositions((double)(var10006Arg0), (double)(var10006Arg1), (long)(var10006Arg2))
      .stream()
      .filter(((java.util.function.Predicate<org.bukkit.util.Vector>) (var1x -> var1x.toLocation(world2).getBlock().getType().isSolid())))
      .forEach(((java.util.function.Consumer<org.bukkit.util.Vector>) (var2x -> blocks.add(var2x.toLocation(world2).getBlock()))));
      return blocks;
   }

   public Vector positionOfIntersection(Vector vector, Vector vector2, long var3, double var5, double var7) {
      org.bukkit.util.Vector vector3;

      long var15 = var3;

      var15 = a ^ var15;
      long xorValue2 = var15 ^ 82367842923453L;
      long xorValue3 = var15 ^ 76062937678735L;
      int[] intArray7 = getRayTraceControlState();
      java.lang.Double var10006Arg0_ = null;
      java.lang.Double var10006Arg1_ = null;
      final java.lang.Long var10006Arg2_ = xorValue2;
      var10006Arg1_ = var7;
      var10006Arg0_ = var5;

      List list = this.samplePositions((double)(var10006Arg0_), (double)(var10006Arg1_), (long)(var10006Arg2_));

      Iterator iterator2 = list.iterator();

      while (true) {
         if (iterator2.hasNext()) {
            Vector vector6 = (Vector)iterator2.next();
            vector3 = vector6;
            if (intArray7 == null) {
               break;
            }

            if (intersects(vector6, vector, (Long)xorValue3, vector2)) {
               vector3 = vector6;
               break;
            }

            continue;
         }

         return null;
      }

      return vector3;
   }

   public boolean method_4bd3d2e297f0(Vector vector, Vector vector2, double var3, long var5, double var7) {
      boolean var32;

      long var15 = var5;

      var15 = a ^ var15;
      long xorValue4 = var15 ^ 137120894535954L;
      long xorValue5 = var15 ^ 126933334554912L;
      int[] intArray8 = getRayTraceControlState();
      java.lang.Double var10006Arg0__ = null;
      java.lang.Double var10006Arg1__ = null;
      final java.lang.Long var10006Arg2__ = xorValue4;
      var10006Arg1__ = var7;
      var10006Arg0__ = var3;

      List list2 = this.samplePositions((double)(var10006Arg0__), (double)(var10006Arg1__), (long)(var10006Arg2__));

      Iterator iterator3 = list2.iterator();

      while (true) {
         if (iterator3.hasNext()) {
            Vector vector5 = (Vector)iterator3.next();

            var32 = intersects(vector5, vector, (Long)xorValue5, vector2);

            if (var15 > 0L && intArray8 == null) {
               break;
            }

            if (intArray8 == null) {
               return var32;
            }

            if (var32) {
               return true;
            }

            continue;
         }

         var32 = false;
         break;
      }

      return var32;
   }

   // Readable facade preserves dispatch through the legacy virtual entry.
   public boolean intersectsAlongRay(Vector vector, Vector vector2, double var3, long var5, double var7) {
      return method_4bd3d2e297f0(vector, vector2, var3, var5, var7);
   }

   public void highlight(World world, long var2, double var4, double var6) {
      long var12 = var2;

      var12 = a ^ var12;
      long xorValue6 = var12 ^ 66955119812405L;
      int[] intArray9 = getRayTraceControlState();
      java.lang.Double var10006Arg0___ = null;
      java.lang.Double var10006Arg1___ = null;
      final java.lang.Long var10006Arg2___ = xorValue6;
      var10006Arg1___ = var6;
      var10006Arg0___ = var4;

      Iterator iterator4 = this.samplePositions((double)(var10006Arg0___), (double)(var10006Arg1___), (long)(var10006Arg2___)).iterator();

      while (iterator4.hasNext()) {
         Vector vector = (Vector)iterator4.next();
         world.playEffect(vector.toLocation(world), Effect.ENDEREYE_LAUNCH, 5);
         if (intArray9 == null) {
            break;
         }
      }
   }

   public static void setRayTraceControlState(int[] intArray10) {
      Vulcan_C = intArray10;
   }

   // Legacy entry retained for reflective and external callers.
   public static void method_0fc21f7a3473(int[] intArray10) {
      setRayTraceControlState(intArray10);
   }

   public static int[] getRayTraceControlState() {
      return Vulcan_C;
   }

   // Legacy entry retained for reflective and external callers.
   public static int[] method_93a561e3a4c3() {
      return getRayTraceControlState();
   }

   static {
      if (getRayTraceControlState() == null) {
         setRayTraceControlState((int[])(new int[3]));
      }
   }

   private static RuntimeException a(RuntimeException runtimeException) {
      return runtimeException;
   }
}
