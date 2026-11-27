package me.frep.vulcan.spigot.util.nms;
import me.frep.vulcan.spigot.util.nms.BlockPos;
import me.frep.vulcan.spigot.util.nms.EnumFacing;
import me.frep.vulcan.spigot.util.nms.MovingObjectPosition;
import me.frep.vulcan.spigot.util.nms.Vec3;
import me.frep.vulcan.spigot.util.nms.Vec3i;

import me.frep.vulcan.spigot.check.AbstractCheck;

public class AxisAlignedBB {
   public final double minX;
   public final double minY;
   public final double minZ;
   public final double maxX;
   public final double maxY;
   public final double maxZ;
   private static final long a = 102169147537528L;

   public AxisAlignedBB(double var1, double var3, double var5, double var7, double var9, double var11) {
      this.minX = Math.min(var1, var7);
      this.minY = Math.min(var3, var9);
      this.minZ = Math.min(var5, var11);
      this.maxX = Math.max(var1, var7);
      this.maxY = Math.max(var3, var9);
      this.maxZ = Math.max(var5, var11);
   }

   public AxisAlignedBB(BlockPos blockPos, BlockPos blockPos2) {
      this.minX = blockPos.getX();

      this.minY = blockPos.getY();

      this.minZ = blockPos.getZ();

      this.maxX = blockPos2.getX();

      this.maxY = blockPos2.getY();

      this.maxZ = blockPos2.getZ();
   }

   public AxisAlignedBB addCoord(double var1, long var3, double var5, double var7) {
      double var36;
      double var37;
      double var38;
      double var39;

      AbstractCheck[] abstractCheckArray;
      double var22;
      double var24;
      double minZ2;
      double maxX2;
      double maxY2;
      double var32;
      long var34;
      int var35;
      AbstractCheck[] abstractCheckArray2;
      {
         var34 = var3;
         var34 = a ^ var34;
         AbstractCheck[] abstractCheckArray3 = Vec3i.getVec3iControlState();
         var22 = this.minX;
         var24 = this.minY;
         minZ2 = this.minZ;
         abstractCheckArray = abstractCheckArray3;
         maxX2 = this.maxX;
         maxY2 = this.maxY;
         var32 = this.maxZ;
         double var40;
         var35 = (var40 = var1 - 0.0) == 0.0 ? 0 : (var40 < 0.0 ? -1 : 1);
         if (abstractCheckArray != null) {
            if (var35 < 0) {
               var36 = var22 + var1;
               if (!(var34 <= 0L)) {
                  var22 = var36;
                  var36 = var5;
               }

               double var42;
               var35 = (var42 = var36 - 0.0) == 0.0 ? 0 : (var42 < 0.0 ? -1 : 1);
               abstractCheckArray2 = abstractCheckArray;
            } else {
               double var41;
               var35 = (var41 = var1 - 0.0) == 0.0 ? 0 : (var41 < 0.0 ? -1 : 1);
               abstractCheckArray2 = abstractCheckArray;
               if (!(var34 <= 0L)) {
                  if (var35 > 0) {
                     maxX2 += var1;
                  }
                  var36 = var5;
                  double var42;
                  var35 = (var42 = var36 - 0.0) == 0.0 ? 0 : (var42 < 0.0 ? -1 : 1);
                  abstractCheckArray2 = abstractCheckArray;
               }
            }
         } else {
            abstractCheckArray2 = abstractCheckArray;
            if (!(var34 <= 0L)) {
               abstractCheckArray2 = abstractCheckArray;
            }
         }
      }

      {
         {
            {
               {
                  {
                     if (var34 > 0L) {
                        if (abstractCheckArray2 != null) {
                           if (var35 < 0) {
                              var37 = var24 + var5;
                              var24 = var37;
                              if (abstractCheckArray == null) {
                                 double var43;
                                 var35 = (var43 = var5 - 0.0) == 0.0 ? 0 : (var43 < 0.0 ? -1 : 1);
                                 abstractCheckArray2 = abstractCheckArray;

                                 abstractCheckArray2 = abstractCheckArray;

                                 if (var35 <= 0) {
                                    return new AxisAlignedBB(var22, var24, minZ2, maxX2, maxY2, var32);
                                 }
                                 var38 = var32;
                                 var39 = var7;
                                 var38 += var39;
                                 var32 = var38;
                                 return new AxisAlignedBB(var22, var24, minZ2, maxX2, maxY2, var32);
                              }
                           } else {
                              double var43;
                              var35 = (var43 = var5 - 0.0) == 0.0 ? 0 : (var43 < 0.0 ? -1 : 1);
                              abstractCheckArray2 = abstractCheckArray;

                              if (abstractCheckArray2 == null) {
                                 abstractCheckArray2 = abstractCheckArray;
                                 if (abstractCheckArray2 != null) {
                                    if (var35 < 0) {
                                       minZ2 += var7;
                                       if (var34 > 0L && abstractCheckArray != null) {
                                          return new AxisAlignedBB(var22, var24, minZ2, maxX2, maxY2, var32);
                                       }
                                    }

                                    var38 = var7;

                                    var39 = 0.0;
                                    if (abstractCheckArray == null) {
                                       var38 += var39;
                                       var32 = var38;
                                       return new AxisAlignedBB(var22, var24, minZ2, maxX2, maxY2, var32);
                                    }

                                    double var45Continuation2;
                                    var35 = (var45Continuation2 = var7 - 0.0) == 0.0 ? 0 : (var45Continuation2 < 0.0 ? -1 : 1);
                                 }
                                 if (var35 <= 0) {
                                    return new AxisAlignedBB(var22, var24, minZ2, maxX2, maxY2, var32);
                                 }
                                 var38 = var32;
                                 var39 = var7;
                                 var38 += var39;
                                 var32 = var38;
                                 return new AxisAlignedBB(var22, var24, minZ2, maxX2, maxY2, var32);
                              }
                              if (var35 > 0) {
                                 maxY2 += var5;
                              }
                           }
                        } else {
                           abstractCheckArray2 = abstractCheckArray;

                           if (abstractCheckArray2 == null) {
                              abstractCheckArray2 = abstractCheckArray;
                              if (abstractCheckArray2 != null) {
                                 if (var35 < 0) {
                                    minZ2 += var7;
                                    if (var34 > 0L && abstractCheckArray != null) {
                                       return new AxisAlignedBB(var22, var24, minZ2, maxX2, maxY2, var32);
                                    }
                                 }

                                 var38 = var7;

                                 var39 = 0.0;
                                 if (abstractCheckArray == null) {
                                    var38 += var39;
                                    var32 = var38;
                                    return new AxisAlignedBB(var22, var24, minZ2, maxX2, maxY2, var32);
                                 }

                                 double var45Continuation3;
                                 var35 = (var45Continuation3 = var7 - 0.0) == 0.0 ? 0 : (var45Continuation3 < 0.0 ? -1 : 1);
                              }
                              if (var35 <= 0) {
                                 return new AxisAlignedBB(var22, var24, minZ2, maxX2, maxY2, var32);
                              }
                              var38 = var32;
                              var39 = var7;
                              var38 += var39;
                              var32 = var38;
                              return new AxisAlignedBB(var22, var24, minZ2, maxX2, maxY2, var32);
                           }
                           if (var35 > 0) {
                              maxY2 += var5;
                           }
                        }
                     } else {
                        if (abstractCheckArray2 != null) {
                           if (var35 < 0) {
                              minZ2 += var7;
                           }

                           var38 = var7;

                           var32 = var38;
                           return new AxisAlignedBB(var22, var24, minZ2, maxX2, maxY2, var32);
                        }
                        if (var35 <= 0) {
                           return new AxisAlignedBB(var22, var24, minZ2, maxX2, maxY2, var32);
                        }
                        var38 = var32;
                        var39 = var7;
                        var38 += var39;
                        var32 = var38;
                        return new AxisAlignedBB(var22, var24, minZ2, maxX2, maxY2, var32);
                     }
                  }

                  var37 = var7;

                  double var44;
                  var35 = (var44 = var37 - 0.0) == 0.0 ? 0 : (var44 < 0.0 ? -1 : 1);
               }

               abstractCheckArray2 = abstractCheckArray;
            }

            if (abstractCheckArray2 != null) {
               if (var35 < 0) {
                  minZ2 += var7;
                  if (var34 > 0L && abstractCheckArray != null) {
                     return new AxisAlignedBB(var22, var24, minZ2, maxX2, maxY2, var32);
                  }
               }

               var38 = var7;

               var39 = 0.0;
               if (abstractCheckArray == null) {
                  var38 += var39;
                  var32 = var38;
                  return new AxisAlignedBB(var22, var24, minZ2, maxX2, maxY2, var32);
               }

               double var45;
               var35 = (var45 = var7 - 0.0) == 0.0 ? 0 : (var45 < 0.0 ? -1 : 1);
            }

            if (var35 <= 0) {
               return new AxisAlignedBB(var22, var24, minZ2, maxX2, maxY2, var32);
            }

            var38 = var32;
            var39 = var7;
         }

         var38 += var39;
      }

      var32 = var38;
      return new AxisAlignedBB(var22, var24, minZ2, maxX2, maxY2, var32);
   }

   public AxisAlignedBB expand(double var1, double var3, double var5) {
      double var17 = this.minX - var1;
      double var19 = this.minY - var3;
      double var21 = this.minZ - var5;
      double var23 = this.maxX + var1;
      double var25 = this.maxY + var3;
      double var27 = this.maxZ + var5;
      return new AxisAlignedBB(var17, var19, var21, var23, var25, var27);
   }

   public static String spigot() {
      return "%%__USER__%%";
   }

   public static String nonce() {
      return "%%__NONCE__%%";
   }

   public static String resource() {
      return "%%__RESOURCE__%%";
   }

   public AxisAlignedBB union(AxisAlignedBB axisAlignedBB) {
      double var7 = Math.min(this.minX, axisAlignedBB.minX);
      double var9 = Math.min(this.minY, axisAlignedBB.minY);
      double var11 = Math.min(this.minZ, axisAlignedBB.minZ);
      double var13 = Math.max(this.maxX, axisAlignedBB.maxX);
      double var15 = Math.max(this.maxY, axisAlignedBB.maxY);
      double var17 = Math.max(this.maxZ, axisAlignedBB.maxZ);
      return new AxisAlignedBB(var7, var9, var11, var13, var15, var17);
   }

   public static AxisAlignedBB fromBounds(double var0, double var2, double var4, double var6, double var8, double var10) {
      double var27 = Math.min(var0, var6);
      double var29 = Math.min(var2, var8);
      double var31 = Math.min(var4, var10);
      double var33 = Math.max(var0, var6);
      double var35 = Math.max(var2, var8);
      double var37 = Math.max(var4, var10);
      return new AxisAlignedBB(var27, var29, var31, var33, var35, var37);
   }

   public AxisAlignedBB offset(double var1, double var3, double var5) {
      return new AxisAlignedBB(
         this.minX + var1, this.minY + var3, this.minZ + var5, this.maxX + var1, this.maxY + var3, this.maxZ + var5
      );
   }

   public double calculateXOffset(long var1, AxisAlignedBB axisAlignedBB, double var4) {
      int var20;
      long var10 = var1;

      double var12 = var4;
      var10 = a ^ var10;
      AbstractCheck[] abstractCheckArray = Vec3i.getVec3iControlState();
      double var10000 = axisAlignedBB.maxY;
      if (abstractCheckArray != null) {
         if (axisAlignedBB.maxY > this.minY
            && axisAlignedBB.minY < this.maxY && axisAlignedBB.maxZ > this.minZ && axisAlignedBB.minZ < this.maxZ) {
            double var23;
            var20 = (var23 = var12 - 0.0) == 0.0 ? 0 : (var23 < 0.0 ? -1 : 1);
            {
               if (var20 > 0) {
                  double var24;
                  var20 = (var24 = axisAlignedBB.maxX - this.minX) == 0.0 ? 0 : (var24 < 0.0 ? -1 : 1);
                  if ((!(var10 < 0L) && abstractCheckArray != null)) {
                     if (var20 <= 0) {
                        double var16 = this.minX - axisAlignedBB.maxX;
                        double var21;

                        if (var16 < var12) {
                           var21 = var16;
                           var12 = var21;
                        }

                        if (var10 > 0L && abstractCheckArray != null) {
                           return var12;
                        }
                     }

                     double var25;
                     var20 = (var25 = var12 - 0.0) == 0.0 ? 0 : (var25 < 0.0 ? -1 : 1);
                  }
               } else {
                  double var25;
                  var20 = (var25 = var12 - 0.0) == 0.0 ? 0 : (var25 < 0.0 ? -1 : 1);
               }
            }

            if (var20 < 0 && axisAlignedBB.minX >= this.maxX) {
               double var19 = this.maxX - axisAlignedBB.minX;

               if (var19 > var12) {
                  var12 = var19;
               }
            }

            return var12;
         }

         var10000 = var12;
      }

      return var10000;
   }

   public double calculateYOffset(AxisAlignedBB axisAlignedBB, long var2, double var4) {
      int var20;

      long var11 = var2;
      double var13 = var4;
      var11 = a ^ var11;
      AbstractCheck[] abstractCheckArray = Vec3i.getVec3iControlState();
      double var10000 = axisAlignedBB.maxX;
      if (abstractCheckArray != null) {
         if (axisAlignedBB.maxX > this.minX
            && axisAlignedBB.minX < this.maxX && axisAlignedBB.maxZ > this.minZ && axisAlignedBB.minZ < this.maxZ) {
            double var23;
            var20 = (var23 = var13 - 0.0) == 0.0 ? 0 : (var23 < 0.0 ? -1 : 1);
            {
               if (var20 > 0) {
                  double var24;
                  var20 = (var24 = axisAlignedBB.maxY - this.minY) == 0.0 ? 0 : (var24 < 0.0 ? -1 : 1);
                  if ((!(var11 <= 0L) && abstractCheckArray != null)) {
                     if (var20 <= 0) {
                        double var16 = this.minY - axisAlignedBB.maxY;
                        double var21;

                        if (var16 < var13) {
                           var21 = var16;
                           var13 = var21;
                        }

                        return var13;
                     }

                     double var25;
                     var20 = (var25 = var13 - 0.0) == 0.0 ? 0 : (var25 < 0.0 ? -1 : 1);
                  }
               } else {
                  double var25;
                  var20 = (var25 = var13 - 0.0) == 0.0 ? 0 : (var25 < 0.0 ? -1 : 1);
               }
            }

            if (var20 < 0 && axisAlignedBB.minY >= this.maxY) {
               double var19 = this.maxY - axisAlignedBB.minY;

               if (var19 > var13) {
                  var13 = var19;
               }
            }

            return var13;
         }

         var10000 = var13;
      }

      return var10000;
   }

   public double calculateZOffset(long var1, AxisAlignedBB axisAlignedBB, double var4) {
      int var20;
      long var10 = var1;

      double var13 = var4;
      var10 = a ^ var10;
      AbstractCheck[] abstractCheckArray = Vec3i.getVec3iControlState();
      double var10000 = axisAlignedBB.maxX;
      if (abstractCheckArray != null) {
         if (axisAlignedBB.maxX > this.minX
            && axisAlignedBB.minX < this.maxX && axisAlignedBB.maxY > this.minY && axisAlignedBB.minY < this.maxY) {
            double var23;
            var20 = (var23 = var13 - 0.0) == 0.0 ? 0 : (var23 < 0.0 ? -1 : 1);
            {
               if (var20 > 0) {
                  double var24;
                  var20 = (var24 = axisAlignedBB.maxZ - this.minZ) == 0.0 ? 0 : (var24 < 0.0 ? -1 : 1);
                  if ((!(var10 <= 0L) && abstractCheckArray != null)) {
                     if (var20 <= 0) {
                        double var16 = this.minZ - axisAlignedBB.maxZ;
                        double var21;

                        if (var16 < var13) {
                           var21 = var16;
                           var13 = var21;
                        }

                        return var13;
                     }

                     double var25;
                     var20 = (var25 = var13 - 0.0) == 0.0 ? 0 : (var25 < 0.0 ? -1 : 1);
                  }
               } else {
                  double var25;
                  var20 = (var25 = var13 - 0.0) == 0.0 ? 0 : (var25 < 0.0 ? -1 : 1);
               }
            }

            if (var20 < 0 && axisAlignedBB.minZ >= this.maxZ) {
               double var19 = this.maxZ - axisAlignedBB.minZ;

               if (var19 > var13) {
                  var13 = var19;
               }
            }

            return var13;
         }

         var10000 = var13;
      }

      return var10000;
   }

   public boolean intersectsWith(long var1, AxisAlignedBB axisAlignedBB) {
      long var9 = var1;

      var9 = a ^ var9;
      AbstractCheck[] abstractCheckArray = Vec3i.getVec3iControlState();
      double var13;
      int var10000 = (var13 = axisAlignedBB.maxX - this.minX) == 0.0 ? 0 : (var13 < 0.0 ? -1 : 1);
      if (abstractCheckArray != null) {
         if (var10000 <= 0) {
            return false;
         }

         double var14;
         var10000 = (var14 = axisAlignedBB.minX - this.maxX) == 0.0 ? 0 : (var14 < 0.0 ? -1 : 1);
      }

      if (var9 >= 0L && abstractCheckArray != null) {
         if (var10000 >= 0) {
            return false;
         }

         double var15;
         var10000 = (var15 = axisAlignedBB.maxY - this.minY) == 0.0 ? 0 : (var15 < 0.0 ? -1 : 1);
      }

      if (abstractCheckArray != null) {
         if (var10000 > 0) {
            double var16;
            var10000 = (var16 = axisAlignedBB.minY - this.maxY) == 0.0 ? 0 : (var16 < 0.0 ? -1 : 1);

            if (var10000 < 0) {
               double var17;
               int var20 = (var17 = axisAlignedBB.maxZ - this.minZ) == 0.0 ? 0 : (var17 < 0.0 ? -1 : 1);

               if (var20 > 0) {
                  double var18;
                  var10000 = (var18 = axisAlignedBB.minZ - this.maxZ) == 0.0 ? 0 : (var18 < 0.0 ? -1 : 1);

                  if (var10000 < 0) {
                     return true;
                  }
               }

               var20 = 0;

               return ((var20 & 1) != 0);
            }
         }

         var10000 = 0;
      }

      return ((var10000 & 1) != 0);
   }

   public boolean isVecInside(Vec3 vec3, long var2) {
      long var9 = var2;
      var9 = a ^ var9;
      AbstractCheck[] abstractCheckArray = Vec3i.getVec3iControlState();
      double var13;
      int var10000 = (var13 = vec3.xCoord - this.minX) == 0.0 ? 0 : (var13 < 0.0 ? -1 : 1);
      if (abstractCheckArray != null) {
         if (var10000 <= 0) {
            return false;
         }

         double var14;
         var10000 = (var14 = vec3.xCoord - this.maxX) == 0.0 ? 0 : (var14 < 0.0 ? -1 : 1);
      }

      if (var9 >= 0L && abstractCheckArray != null) {
         if (var10000 >= 0) {
            return false;
         }

         double var15;
         var10000 = (var15 = vec3.yCoord - this.minY) == 0.0 ? 0 : (var15 < 0.0 ? -1 : 1);
      }

      if (abstractCheckArray != null) {
         if (var10000 > 0) {
            double var16;
            var10000 = (var16 = vec3.yCoord - this.maxY) == 0.0 ? 0 : (var16 < 0.0 ? -1 : 1);

            if (var10000 < 0) {
               double var17;
               int var20 = (var17 = vec3.zCoord - this.minZ) == 0.0 ? 0 : (var17 < 0.0 ? -1 : 1);

               if (var20 > 0) {
                  double var18;
                  var10000 = (var18 = vec3.zCoord - this.maxZ) == 0.0 ? 0 : (var18 < 0.0 ? -1 : 1);

                  if (var10000 < 0) {
                     return true;
                  }
               }

               var20 = 0;

               return ((var20 & 1) != 0);
            }
         }

         var10000 = 0;
      }

      return ((var10000 & 1) != 0);
   }

   public double getAverageEdgeLength() {
      double var5 = this.maxX - this.minX;
      double var7 = this.maxY - this.minY;
      double var9 = this.maxZ - this.minZ;
      return (var5 + var7 + var9) / 3.0;
   }

   public AxisAlignedBB contract(double var1, double var3, double var5) {
      double var17 = this.minX + var1;
      double var19 = this.minY + var3;
      double var21 = this.minZ + var5;
      double var23 = this.maxX - var1;
      double var25 = this.maxY - var3;
      double var27 = this.maxZ - var5;
      return new AxisAlignedBB(var17, var19, var21, var23, var25, var27);
   }

   public MovingObjectPosition calculateIntercept(Vec3 vec3, Vec3 vec32, long var3) {
      long var9 = var3;
      var9 = a ^ var9;
      long xorValue = var9 ^ 49431198572763L;
      long xorValue2 = var9 ^ 140573206297436L;
      long xorValue3 = var9 ^ 7709586357670L;
      long xorValue4 = var9 ^ 97404702007896L;
      long xorValue5 = var9 ^ 58049972152732L;
      long xorValue6 = var9 ^ 90227067711217L;

      java.lang.Double minX2 = this.minX;
      java.lang.Long var10005Slot1 = xorValue3;

      Vec3 vec36 = vec3.getIntermediateWithXValue(vec32, var10005Slot1, minX2);

      java.lang.Double maxX3 = this.maxX;
      java.lang.Long var10005Slot1_ = xorValue3;

      Vec3 vec37 = vec3.getIntermediateWithXValue(vec32, var10005Slot1_, maxX3);
      double var10002 = this.minY;

      java.lang.Long var10005Slot2__ = xorValue5;
      java.lang.Double var10005Slot1__ = var10002;

      Vec3 vec38 = vec3.getIntermediateWithYValue(vec32, var10005Slot1__, var10005Slot2__);
      var10002 = this.maxY;

      java.lang.Long var10005Slot2___ = xorValue5;
      java.lang.Double var10005Slot1___ = var10002;

      Vec3 vec39 = vec3.getIntermediateWithYValue(vec32, var10005Slot1___, var10005Slot2___);

      java.lang.Double minZ3 = this.minZ;
      java.lang.Long var10005Slot1____ = xorValue;

      Vec3 vec310 = vec3.getIntermediateWithZValue(vec32, var10005Slot1____, minZ3);
      AbstractCheck[] abstractCheckArray = Vec3i.getVec3iControlState();

      final java.lang.Double maxZ2 = this.maxZ;
      java.lang.Long var10006Arg1 = xorValue;

      Vec3 vec311 = vec3.getIntermediateWithZValue(vec32, var10006Arg1, maxZ2);

      boolean var58 = this.isVecInYZ((Long)xorValue4, vec36);
      if (abstractCheckArray != null) {
         if (!var58) {
            vec36 = null;
         }

         var58 = this.isVecInYZ((Long)xorValue4, vec37);
      }

      if (abstractCheckArray != null) {
         if (!var58) {
            vec37 = null;
         }

         var58 = this.isVecInXZ(vec38, (Long)xorValue2);
      }

      if (abstractCheckArray != null) {
         if (!var58) {
            vec38 = null;
         }

         var58 = this.isVecInXZ(vec39, (Long)xorValue2);
      }

      if (abstractCheckArray != null) {
         if (!var58) {
            vec39 = null;
         }

         var58 = this.isVecInXY((Long)xorValue6, vec310);
      }

      if (abstractCheckArray != null) {
         if (!var58) {
            vec310 = null;
         }

         var58 = this.isVecInXY((Long)xorValue6, vec311);
      }

      if (!var58) {
         vec311 = null;
      }

      Vec3 vec312 = null;
      Vec3 vec313 = vec36;
      if (abstractCheckArray == null) {
         vec312 = vec313;
      } else { if (vec36 != null) {
            vec313 = vec36;
            vec312 = vec313;
         } }

      me.frep.vulcan.spigot.util.nms.Vec3 vec33 = vec37;
      if (abstractCheckArray != null) {
         if (vec37 != null) {
            Vec3 vec314 = vec312;
            if (vec312 != null) {
               vec33 = vec3;
               double var62 = vec3.squareDistanceTo(vec37);
               final me.frep.vulcan.spigot.util.nms.Vec3 vec3122 = vec312;
               if (var62 < vec3.squareDistanceTo(vec3122)) {
                  vec314 = vec37;
                  vec312 = vec314;
               }
            } else {
               vec314 = vec37;
               vec312 = vec314;
            }
         }
         vec33 = vec38;
      }

      if (abstractCheckArray != null) {
         if (vec33 != null) {
            Vec3 vec315 = vec312;
            if (vec312 != null) {
               vec33 = vec3;
               double var64 = vec3.squareDistanceTo(vec38);
               final me.frep.vulcan.spigot.util.nms.Vec3 vec3123 = vec312;
               if (var64 < vec3.squareDistanceTo(vec3123)) {
                  vec315 = vec38;
                  vec312 = vec315;
               }
            } else {
               vec315 = vec38;
               vec312 = vec315;
            }
         }
         vec33 = vec39;
      }

      if (abstractCheckArray != null) {
         if (vec33 != null) {
            Vec3 vec316 = vec312;
            if (vec312 != null) {
               vec33 = vec3;
               double var66 = vec3.squareDistanceTo(vec39);
               final me.frep.vulcan.spigot.util.nms.Vec3 vec3124 = vec312;
               if (var66 < vec3.squareDistanceTo(vec3124)) {
                  vec316 = vec39;
                  vec312 = vec316;
               }
            } else {
               vec316 = vec39;
               vec312 = vec316;
            }
         }
         vec33 = vec310;
      }

      if (abstractCheckArray != null) {
         if (vec33 != null) {
            Vec3 vec317 = vec312;
            if (vec312 != null) {
               vec33 = vec3;
               double var68 = vec3.squareDistanceTo(vec310);
               final me.frep.vulcan.spigot.util.nms.Vec3 vec3125 = vec312;
               if (var68 < vec3.squareDistanceTo(vec3125)) {
                  vec317 = vec310;
                  vec312 = vec317;
               }
            } else {
               vec317 = vec310;
               vec312 = vec317;
            }
         }
         vec33 = vec311;
      }

      if (abstractCheckArray != null) {
         if (vec33 != null) {
            Vec3 vec318 = vec312;
            if (vec312 != null) {
               vec33 = vec3;
               double var70 = vec3.squareDistanceTo(vec311);
               final me.frep.vulcan.spigot.util.nms.Vec3 vec3126 = vec312;
               if (var70 < vec3.squareDistanceTo(vec3126)) {
                  vec318 = vec311;
                  vec312 = vec318;
               }
            } else {
               vec318 = vec311;
               vec312 = vec318;
            }
         }
         vec33 = vec312;
      }

      if (vec33 == null) {
         return null;
      }

      EnumFacing enumFacing;
      {
         Vec3 vec319 = vec312;
         Vec3 vec320 = vec36;
         if (abstractCheckArray != null) {
            if (vec312 == vec36) {
               enumFacing = EnumFacing.WEST;
               {
                  MovingObjectPosition movingObjectPosition = new MovingObjectPosition(vec312, enumFacing);

                  return movingObjectPosition;
               }
            }

            vec319 = vec312;
            vec320 = vec37;
         }

         if (abstractCheckArray != null) {
            if (vec319 == vec320) {
               enumFacing = EnumFacing.EAST;
               {
                  MovingObjectPosition movingObjectPosition = new MovingObjectPosition(vec312, enumFacing);

                  return movingObjectPosition;
               }
            }

            vec319 = vec312;
            vec320 = vec38;
         }

         if (abstractCheckArray != null) {
            if (vec319 == vec320) {
               enumFacing = EnumFacing.DOWN;
               {
                  MovingObjectPosition movingObjectPosition = new MovingObjectPosition(vec312, enumFacing);

                  return movingObjectPosition;
               }
            }

            vec319 = vec312;
            vec320 = vec39;
         }

         if (abstractCheckArray != null) {
            if (vec319 == vec320) {
               enumFacing = EnumFacing.UP;
               {
                  MovingObjectPosition movingObjectPosition = new MovingObjectPosition(vec312, enumFacing);

                  return movingObjectPosition;
               }
            }

            vec319 = vec312;
            vec320 = vec310;
         }

         if (vec319 == vec320) {
            enumFacing = EnumFacing.NORTH;
         } else {
            enumFacing = EnumFacing.SOUTH;
         }
      }

      MovingObjectPosition movingObjectPosition = new MovingObjectPosition(vec312, enumFacing);
      if (abstractCheckArray == null) {
         AbstractCheck.setControlSentinel(true);
      }

      return movingObjectPosition;
   }

   private boolean isVecInYZ(long var1, Vec3 vec3) {
      long var8 = var1;

      var8 = a ^ var8;
      AbstractCheck[] abstractCheckArray = Vec3i.getVec3iControlState();

      if (abstractCheckArray != null && vec3 == null) {
         return false;
      }

      double var14;
      int var13 = (var14 = vec3.yCoord - this.minY) == 0.0 ? 0 : (var14 < 0.0 ? -1 : 1);

      if (var8 > 0L && abstractCheckArray != null) {
         if (var13 < 0) {
            return false;
         }

         double var15;
         var13 = (var15 = vec3.yCoord - this.maxY) == 0.0 ? 0 : (var15 < 0.0 ? -1 : 1);
      }

      if (var8 >= 0L && abstractCheckArray != null) {
         if (var13 > 0) {
            return false;
         }

         double var16;
         var13 = (var16 = vec3.zCoord - this.minZ) == 0.0 ? 0 : (var16 < 0.0 ? -1 : 1);
      }

      if (var8 > 0L && abstractCheckArray != null) {
         if (var13 < 0) {
            return false;
         }

         double var17;
         var13 = (var17 = vec3.zCoord - this.maxZ) == 0.0 ? 0 : (var17 < 0.0 ? -1 : 1);
      }

      return (boolean)(abstractCheckArray == null ? var13 : var13 <= 0);
   }

   private boolean isVecInXZ(Vec3 vec3, long var2) {
      long var8 = var2;
      var8 = a ^ var8;
      AbstractCheck[] abstractCheckArray = Vec3i.getVec3iControlState();

      if (abstractCheckArray != null && vec3 == null) {
         return false;
      }

      double var14;
      int var13 = (var14 = vec3.xCoord - this.minX) == 0.0 ? 0 : (var14 < 0.0 ? -1 : 1);

      if (var8 >= 0L && abstractCheckArray != null) {
         if (var13 < 0) {
            return false;
         }

         double var15;
         var13 = (var15 = vec3.xCoord - this.maxX) == 0.0 ? 0 : (var15 < 0.0 ? -1 : 1);
      }

      if (var8 > 0L && abstractCheckArray != null) {
         if (var13 > 0) {
            return false;
         }

         double var16;
         var13 = (var16 = vec3.zCoord - this.minZ) == 0.0 ? 0 : (var16 < 0.0 ? -1 : 1);
      }

      if (var8 > 0L && abstractCheckArray != null) {
         if (var13 < 0) {
            return false;
         }

         double var17;
         var13 = (var17 = vec3.zCoord - this.maxZ) == 0.0 ? 0 : (var17 < 0.0 ? -1 : 1);
      }

      return (boolean)(abstractCheckArray == null ? var13 : var13 <= 0);
   }

   private boolean isVecInXY(long var1, Vec3 vec3) {
      long var9 = var1;

      var9 = a ^ var9;
      AbstractCheck[] abstractCheckArray = Vec3i.getVec3iControlState();

      if (abstractCheckArray != null && vec3 == null) {
         return false;
      }

      double var14;
      int var13 = (var14 = vec3.xCoord - this.minX) == 0.0 ? 0 : (var14 < 0.0 ? -1 : 1);

      if (var9 > 0L && abstractCheckArray != null) {
         if (var13 < 0) {
            return false;
         }

         double var15;
         var13 = (var15 = vec3.xCoord - this.maxX) == 0.0 ? 0 : (var15 < 0.0 ? -1 : 1);
      }

      if (var9 >= 0L && abstractCheckArray != null) {
         if (var13 > 0) {
            return false;
         }

         double var16;
         var13 = (var16 = vec3.yCoord - this.minY) == 0.0 ? 0 : (var16 < 0.0 ? -1 : 1);
      }

      if (var9 >= 0L && abstractCheckArray != null) {
         if (var13 < 0) {
            return false;
         }

         double var17;
         var13 = (var17 = vec3.yCoord - this.maxY) == 0.0 ? 0 : (var17 < 0.0 ? -1 : 1);
      }

      return (boolean)(abstractCheckArray == null ? var13 : var13 <= 0);
   }

   @Override
   public String toString() {
      return ("" + "box[" + this.minX + ", " + this.minY + ", " + this.minZ + " -> " + this.maxX + ", " + this.maxY + ", " + this.maxZ + "]");
   }

   public boolean func_181656_b(long var1) {
      AbstractCheck[] abstractCheckArray = Vec3i.getVec3iControlState();
      boolean var10000 = Double.isNaN(this.minX);
      if (abstractCheckArray != null) {
         if (!var10000) {
            var10000 = Double.isNaN(this.minY);

            if (!var10000) {
               var10000 = Double.isNaN(this.minZ);

               if (!var10000) {
                  var10000 = Double.isNaN(this.maxX);

                  if (!var10000) {
                     var10000 = Double.isNaN(this.maxY);

                     if (!var10000) {
                        var10000 = Double.isNaN(this.maxZ);

                        if (!var10000) {
                           return false;
                        }
                     }
                  }
               }
            }
         }

         var10000 = true;
      }

      return var10000;
   }

   private static RuntimeException a(RuntimeException runtimeException) {
      return runtimeException;
   }
}
