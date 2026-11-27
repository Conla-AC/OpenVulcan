package org.apache.commons.lang.math;

import java.math.BigInteger;
import me.frep.vulcan.spigot.check.AbstractCheck;
import org.apache.commons.lang.text.StrBuilder;

public final class Fraction extends Number implements Comparable {
   private static final long serialVersionUID = 65382027393090L;
   public static final Fraction ZERO = new Fraction(0, 1);
   public static final Fraction ONE = new Fraction(1, 1);
   public static final Fraction ONE_HALF = new Fraction(1, 2);
   public static final Fraction ONE_THIRD = new Fraction(1, 3);
   public static final Fraction TWO_THIRDS = new Fraction(2, 3);
   public static final Fraction ONE_QUARTER = new Fraction(1, 4);
   public static final Fraction TWO_QUARTERS = new Fraction(2, 4);
   public static final Fraction THREE_QUARTERS = new Fraction(3, 4);
   public static final Fraction ONE_FIFTH = new Fraction(1, 5);
   public static final Fraction TWO_FIFTHS = new Fraction(2, 5);
   public static final Fraction THREE_FIFTHS = new Fraction(3, 5);
   public static final Fraction FOUR_FIFTHS = new Fraction(4, 5);
   private final int numerator;
   private final int denominator;
   private transient int hashCode = 0;
   private transient String toString = null;
   private transient String toProperString = null;
   private static final long a = 53564909471523L;

   private Fraction(int numerator3, int denominator2) {
      this.numerator = numerator3;
      this.denominator = denominator2;
   }

   public static Fraction method_2697be3096ba(long var0, int var2, int var3) {
      long var8 = var0;
      int var7 = var2;
      int var10 = var3;
      var8 = a ^ var8;
      Range.getRangeControlState();
      if (var10 == 0) {
         throw new ArithmeticException("The denominator must not be zero");
      }

      int var10000 = var10;
      if (var8 > 0L) {
         if (var10 >= 0) {
            return new Fraction(var7, var10);
         }

         var10000 = var7;
      }

      int miN_VALUE = Integer.MIN_VALUE;
      if (var8 > 0L) {
         if (var10000 == Integer.MIN_VALUE) {
            throw new ArithmeticException("overflow: can't negate");
         }

         var10000 = var10;
         miN_VALUE = Integer.MIN_VALUE;
      }

      if (var10000 == miN_VALUE) {
         throw new ArithmeticException("overflow: can't negate");
      }

      var7 = -var7;
      var10 = -var10;
      return new Fraction(var7, var10);
   }

   public static Fraction getFraction(int var0, int var1, int var2, int var3, int var4, int var5) {
      Range.getRangeControlState();
      if (var3 == 0) {
         throw new ArithmeticException("The denominator must not be zero");
      }

      int var20 = var3;
      if (var1 >= 0) {
         if (var3 < 0) {
            throw new ArithmeticException("The denominator must not be negative");
         }

         var20 = var2;
      }

      if (var1 >= 0) {
         if (var20 < 0) {
            throw new ArithmeticException("The numerator must not be negative");
         }

         var20 = var0;
      }

      long var18;
      if (var20 < 0) {
         var18 = (long)var0 * var3 - var2;
      } else {
         var18 = (long)var0 * var3 + var2;
      }

      long var22;
      int var21 = (var22 = var18 - -2147483648L) == 0L ? 0 : (var22 < 0L ? -1 : 1);
      if (var4 > 0) {
         if (var21 < 0) {
            throw new ArithmeticException("Numerator too large to represent as an Integer.");
         }

         long var23;
         var21 = (var23 = var18 - 2147483647L) == 0L ? 0 : (var23 < 0L ? -1 : 1);
      }

      if (var21 <= 0) {
         return new Fraction((int)var18, var3);
      }

      throw new ArithmeticException("Numerator too large to represent as an Integer.");
   }

   public static Fraction getReducedFraction(int var0, long var1, int var3) {
      int var7 = var0;
      long var8 = var1;
      int var10 = var3;
      var8 = a ^ var8;
      long xorValue = var8 ^ 59550369117746L;
      Range.getRangeControlState();
      if (var10 == 0) {
         throw new ArithmeticException("The denominator must not be zero");
      }

      int var10000 = var7;
      if (var8 > 0L) {
         if (var7 == 0) {
            return ZERO;
         }

         var10000 = var10;
      }

      if (var10000 == Integer.MIN_VALUE) {
         var10000 = var7 & 1;
         if (!(var8 <= 0L)) {
            if (var10000 == 0) {
               var7 /= 2;
               var10 /= 2;
            }
            var10000 = var10;
         }
      } else {
         var10000 = var10;
      }

      if (var10000 < 0) {
         int var20 = var7;
         int miN_VALUE2 = Integer.MIN_VALUE;
         if (var8 > 0L) {
            if (var7 == Integer.MIN_VALUE) {
               throw new ArithmeticException("overflow: can't negate");
            }

            var20 = var10;
            miN_VALUE2 = Integer.MIN_VALUE;
         }

         if (var20 == miN_VALUE2) {
            throw new ArithmeticException("overflow: can't negate");
         }

         var7 = -var7;
         var10 = -var10;
      }

      java.lang.Integer var10004Arg1 = new Integer(var10);
      java.lang.Integer var10004Arg0 = new Integer(var7);

      int var14 = greatestCommonDivisor(var10004Arg0, var10004Arg1, xorValue);
      var7 /= var14;
      var10 /= var14;
      return new Fraction(var7, var10);
   }

   public static Fraction method_da117e4ea382(long var0, double var2) {
      long var7 = var0;
      double var9 = var2;
      var7 = a ^ var7;
      long xorValue2 = var7 ^ 55142898379318L;
      AbstractCheck[] abstractCheckArray = Range.getRangeControlState();
      int var14 = var9 < 0.0 ? -1 : 1;
      double var41 = Math.abs(var9);
      double var49;
      int var10000 = (var49 = var41 - 2.147483647E9) == 0.0 ? 0 : (var49 < 0.0 ? -1 : 1);
      if (var7 >= 0L) {
         if (var10000 > 0) {
            throw new ArithmeticException("The value must not be greater than Integer.MAX_VALUE or NaN");
         }

         var10000 = (Double.isNaN(var41) ? 1 : 0);
      }

      { if (var10000 == 0) {
            int var15 = (int)var41;
            var9 = var41 - var15;
            int var16 = 0;
            int var17 = 1;
            int var18 = 1;
            int var19 = 0;
            int var20 = 0;
            int var21 = 0;
            int var22 = (int)var9;
            int var23 = 0;
            double var24 = 1.0;
            double var26 = 0.0;
            double var28 = var9 - var22;
            double var30 = 0.0;
            double var34 = Double.MAX_VALUE;
            int var38 = 1;

            int var10001;
            {
               while (true) {
                  double var32 = var34;
                  var23 = (int)(var24 / var28);
                  var26 = var28;
                  var30 = var24 - var23 * var28;
                  var20 = var22 * var18 + var16;
                  var21 = var22 * var19 + var17;
                  double var36 = (double)var20 / var21;
                  var34 = Math.abs(var9 - var36);
                  var22 = var23;
                  var24 = var26;
                  var28 = var30;
                  var16 = var18;
                  var17 = var19;
                  var18 = var20;
                  var19 = var21;
                  var38++;
                  if (var32 > var34 && var21 <= 10000 && var21 > 0) {
                     if (var38 < 25) {
                        continue;
                     }

                     if (var7 <= 0L) {
                        break;
                     }
                  }

                  var10000 = var38;
                  var10001 = 25;

                  do {
                     if (var7 < 0L) {
                        java.lang.Integer var10004Arg0_ = null;
                        java.lang.Long var10004Arg1_ = null;
                        final int var10004Arg2_ = var10001;
                        var10004Arg1_ = new Long(xorValue2);
                        var10004Arg0_ = new Integer(var10000);
                        return getReducedFraction(var10004Arg0_, var10004Arg1_, var10004Arg2_);
                     }
                  } while (var7 <= 0L);

                  if (var38 == 25) {
                     throw new ArithmeticException("Unable to convert double to fraction");
                  }
                  break;
               }

               var10000 = (var16 + var15 * var17) * var14;
               var10001 = var17;
            }

            java.lang.Integer var10004Arg0_ = null;
            java.lang.Long var10004Arg1_ = null;
            final int var10004Arg2_ = var10001;
            var10004Arg1_ = new Long(xorValue2);
            var10004Arg0_ = new Integer(var10000);

            return getReducedFraction(var10004Arg0_, var10004Arg1_, var10004Arg2_);
         }

         throw new ArithmeticException("The value must not be greater than Integer.MAX_VALUE or NaN");
      }
   }

   public static Fraction method_b7a4b25f23b4(String var0, long var1) {
      long var6 = var1;
      var6 = a ^ var6;
      long xorValue3 = var6 ^ 125358170602540L;
      long xorValue4 = var6 ^ 21183934396317L;
      long xorValue5 = var6 ^ 99021768742470L;
      int var13 = (int)((var6 ^ 99021768742470L) >>> 48);
      int var14 = (int)(xorValue5 << 16 >>> 32);
      int var15 = (int)(xorValue5 << 48 >>> 48);
      Range.getRangeControlState();
      if (var0 == null) {
         throw new IllegalArgumentException("The string must not be null");
      }

      int var17 = var0.indexOf(46);
      if (var17 >= 0) {
         final double var10003Arg1 = Double.parseDouble(var0);
         java.lang.Long var10003Arg0 = new Long(xorValue3);

         return method_da117e4ea382(var10003Arg0, var10003Arg1);
      }

      var17 = var0.indexOf(32);
      if (var17 > 0) {
         int var30 = Integer.parseInt(var0.substring(0, var17));
         String var26 = var0.substring(var17 + 1);
         var17 = var26.indexOf(47);
         if (var17 < 0) {
            throw new NumberFormatException("The fraction could not be parsed as the format X Y/Z");
         }

         int var31 = Integer.parseInt(var26.substring(0, var17));
         int var20 = Integer.parseInt(var26.substring(var17 + 1));
         short var33 = (short)var13;

         java.lang.Integer var10007Arg4 = new Integer(var14);
         java.lang.Integer var10007Arg3 = new Integer(var20);
         java.lang.Integer var10007Arg2 = new Integer(var31);
         java.lang.Integer var10007Arg1 = new Integer(var33);
         java.lang.Integer var10007Arg0 = new Integer(var30);

         return getFraction(var10007Arg0, var10007Arg1, var10007Arg2, var10007Arg3, var10007Arg4, var15);
      }

      var17 = var0.indexOf(47);
      if (var17 < 0) {
         int var32 = Integer.parseInt(var0);

         final int var34Arg2 = 1;
         java.lang.Integer var34Arg1 = new Integer(var32);
         java.lang.Long var34Arg0 = new Long(xorValue4);

         return method_2697be3096ba(var34Arg0, var34Arg1, var34Arg2);
      }

      int var18 = Integer.parseInt(var0.substring(0, var17));
      int var19 = Integer.parseInt(var0.substring(var17 + 1));

      java.lang.Integer var10004Arg1__ = new Integer(var18);
      java.lang.Long var10004Arg0__ = new Long(xorValue4);

      return method_2697be3096ba(var10004Arg0__, var10004Arg1__, var19);
   }

   public int getNumerator() {
      return this.numerator;
   }

   public int getDenominator() {
      return this.denominator;
   }

   public int getProperNumerator() {
      return Math.abs(this.numerator % this.denominator);
   }

   public int getProperWhole() {
      return this.numerator / this.denominator;
   }

   public int intValue() {
      return this.numerator / this.denominator;
   }

   public long longValue() {
      return (long)this.numerator / this.denominator;
   }

   public float floatValue() {
      return (float)this.numerator / this.denominator;
   }

   public double doubleValue() {
      return (double)this.numerator / this.denominator;
   }

   public Fraction reduce(long var1) {
      long var7 = var1;
      var7 = a ^ var7;
      long xorValue6 = var7 ^ 74895644189697L;
      long xorValue7 = var7 ^ 36656201216948L;
      Range.getRangeControlState();
      if (this.numerator == 0) {
         return this.equals(ZERO) ? this : ZERO;
      }

      int var10000 = Math.abs(this.numerator);

      java.lang.Long var10004Slot2 = new Long(xorValue7);
      java.lang.Integer var10004Slot1 = new Integer(this.denominator);
      java.lang.Integer var10004Slot0 = new Integer(var10000);

      int var14 = greatestCommonDivisor(var10004Slot0, var10004Slot1, var10004Slot2);
      if (var14 == 1) {
         return this;
      }

      var10000 = this.numerator / var14;

      java.lang.Integer var10004Slot2__ = new Integer(this.denominator / var14);
      java.lang.Integer var10004Slot1__ = new Integer(var10000);
      java.lang.Long var10004Slot0__ = new Long(xorValue6);

      return method_2697be3096ba(var10004Slot0__, var10004Slot1__, var10004Slot2__);
   }

   public Fraction invert(long var1) {
      long var7 = var1;
      var7 = a ^ var7;
      Range.getRangeControlState();
      if (this.numerator == 0) {
         throw new ArithmeticException("Unable to invert zero.");
      }

      if (var7 > 0L && this.numerator == Integer.MIN_VALUE) {
         throw new ArithmeticException("overflow: can't negate numerator");
      }

      return this.numerator < 0 ? new Fraction(-this.denominator, -this.numerator) : new Fraction(this.denominator, this.numerator);
   }

   public Fraction negate(long var1) {
      Range.getRangeControlState();
      if (this.numerator == Integer.MIN_VALUE) {
         throw new ArithmeticException("overflow: too large to negate");
      }

      return new Fraction(-this.numerator, this.denominator);
   }

   public Fraction abs(long var1) {
      long var7 = var1;
      var7 = a ^ var7;
      long xorValue8 = var7 ^ 127321227951174L;
      Range.getRangeControlState();
      if (this.numerator >= 0) {
         return this;
      }

      return this.negate(xorValue8);
   }

   public Fraction pow(int var1, int var2, long var3) {
      long xorValue9 = ((long)var1 << 56 | var3 << 8 >>> 8) ^ a;
      long xorValue10 = xorValue9 ^ 94693624221357L;
      long xorValue11 = xorValue9 ^ 53564909471523L;
      int var17 = (int)((xorValue9 ^ 53564909471523L) >>> 56);
      long var18 = xorValue11 << 8 >>> 8;
      long xorValue12 = xorValue9 ^ 116937708569515L;
      Range.getRangeControlState();
      if (var2 == 1) {
         return this;
      }

      if (var2 == 0) {
         return ONE;
      }

      if (var2 < 0) { if (var2 == Integer.MIN_VALUE) {
            Fraction fraction = this.invert(xorValue12);
            byte var39 = (byte)var17;

            java.lang.Long var46Slot2 = new Long(var18);
            java.lang.Integer var46Slot1 = new Integer(2);
            java.lang.Integer var46Slot0 = new Integer(var39);

            fraction = fraction.pow(var46Slot0, var46Slot1, var46Slot2);
            int var40 = -(var2 / 2);
            byte var43 = (byte)var17;

            java.lang.Long var46Slot2_ = new Long(var18);
            java.lang.Integer var46Slot1_ = new Integer(var40);
            java.lang.Integer var46Slot0_ = new Integer(var43);

            return fraction.pow(var46Slot0_, var46Slot1_, var46Slot2_);
         }

         Fraction fraction2 = this.invert(xorValue12);
         int var38 = -var2;
         byte var42 = (byte)var17;

         java.lang.Integer var45Arg1 = new Integer(var38);
         java.lang.Integer var45Arg0 = new Integer(var42);

         return fraction2.pow(var45Arg0, var45Arg1, var18);
      }

      Fraction fraction3 = this.multiplyBy(this, xorValue10);
      if (var2 % 2 == 0) {
         int var37 = var2 / 2;
         byte var41 = (byte)var17;

         java.lang.Integer var44Arg1 = new Integer(var37);
         java.lang.Integer var44Arg0 = new Integer(var41);

         return fraction3.pow(var44Arg0, var44Arg1, var18);
      }

      int var36 = var2 / 2;
      byte var10003 = (byte)var17;

      java.lang.Integer var10005Arg1 = new Integer(var36);
      java.lang.Integer var10005Arg0 = new Integer(var10003);

      return fraction3.pow(var10005Arg0, var10005Arg1, var18).multiplyBy(this, xorValue10);
   }

   private static int greatestCommonDivisor(int var0, int var1, long var2) {
      int var9 = var0;
      int var10 = var1;
      long var7 = var2;
      var7 = a ^ var7;
      AbstractCheck[] abstractCheckArray = Range.getRangeControlState();
      if (Math.abs(var9) > 1) {
         int var10000 = Math.abs(var10);
         if (var7 > 0L) {
            if (var10000 <= 1) {
               return 1;
            }

            var10000 = var9;
         }

         if (var7 >= 0L) {
            if (var10000 > 0) {
               var9 = -var9;
            }

            var10000 = var10;
         }

         if (var10000 > 0) {
            var10 = -var10;
         }

         int var12 = 0;

         {
            {
               byte var10001;
               while (true) {
                  if ((var9 & 1) == 0) {
                     var10000 = var10 & 1;

                     if (var10000 == 0) {
                        var10000 = var12;
                        var10001 = 31;
                        if (var7 <= 0L) {
                           break;
                        }

                        if (var12 < 31) {
                           var9 /= 2;
                           var10 /= 2;
                           var12++;
                           continue;
                        }
                     }
                  }

                  if (var7 < 0L) {
                     var10000 = -(var9 / 2);
                     int var13Continuation1 = var10000;
                     while (true) {
                        while (true) {
                           if ((var13Continuation1 & 1) == 0) {
                              var13Continuation1 /= 2;
                              break;
                           }

                           if (var13Continuation1 > 0) {
                              var9 = -var13Continuation1;
                           } else {
                              var10 = var13Continuation1;

                              var13Continuation1 = (var10 - var9) / 2;
                           }

                           if (var13Continuation1 == 0) {
                              break;
                           }
                        }
                     }
                  }

                  var10000 = var12;
                  var10001 = 31;
                  break;
               }

               if (var7 >= 0L) {
                  if (var10000 == var10001) {
                     throw new ArithmeticException("overflow: gcd is 2^31");
                  }

                  var10000 = var9 & 1;
                  var10001 = 1;
               }

               if (var10000 == var10001) {
                  var10000 = var10;
                  {
                     int var13 = var10000;
                     while (true) {
                        while (true) {
                           if ((var13 & 1) == 0) {
                              var13 /= 2;
                              break;
                           }

                           if (var13 > 0) {
                              var9 = -var13;
                              if (!(var7 <= 0L)) {
                                 var13 = (var10 - var9) / 2;
                              }
                           } else {
                              var10 = var13;

                              var13 = (var10 - var9) / 2;
                           }

                           if (var13 == 0) {
                              if (var7 >= 0L) {
                                 return -var9 * (1 << var12);
                              }
                              break;
                           }
                        }
                     }
                  }
               }
            }

            var10000 = -(var9 / 2);
         }

         int var13 = var10000;

         while (true) {
            while (true) {
               if ((var13 & 1) == 0) {
                  var13 /= 2;
                  break;
               }

               if (var13 > 0) {
                  var9 = -var13;
                  if (!(var7 <= 0L)) {
                     var13 = (var10 - var9) / 2;
                  }
               } else {
                  var10 = var13;

                  var13 = (var10 - var9) / 2;
               }

               if (var13 == 0) {
                  if (var7 >= 0L) {
                     return -var9 * (1 << var12);
                  }
                  break;
               }
            }
         }
      } else {
         return 1;
      }
   }

   private static int mulAndCheck(int var0, long var1, int var3) {
      Range.getRangeControlState();
      long var12 = (long)var0 * var3;
      if (var12 >= -2147483648L && var12 <= 2147483647L) {
         return (int)var12;
      }

      throw new ArithmeticException("overflow: mul");
   }

   private static int mulPosAndCheck(int var0, int var1, long var2) {
      Range.getRangeControlState();
      long var12 = (long)var0 * var1;
      if (var12 > 2147483647L) {
         throw new ArithmeticException("overflow: mulPos");
      }

      return (int)var12;
   }

   private static int addAndCheck(int var0, int var1, long var2) {
      Range.getRangeControlState();
      long var12 = (long)var0 + var1;
      if (var12 >= -2147483648L && var12 <= 2147483647L) {
         return (int)var12;
      }

      throw new ArithmeticException("overflow: add");
   }

   private static int subAndCheck(long var0, int var2, int var3) {
      Range.getRangeControlState();
      long var12 = (long)var2 - var3;
      if (var12 >= -2147483648L && var12 <= 2147483647L) {
         return (int)var12;
      }

      throw new ArithmeticException("overflow: add");
   }

   public Fraction add(long var1, Fraction fraction) {
      long var9 = var1;

      var9 = a ^ var9;
      long xorValue13 = var9 ^ 54598842699373L;

      final boolean var10005Arg2_ = true;
      java.lang.Long var10005Arg1_ = new Long(xorValue13);

      return this.addSub(fraction, var10005Arg1_, var10005Arg2_);
   }

   public Fraction subtract(Fraction fraction, long var2) {
      long var8 = var2;
      var8 = a ^ var8;
      long xorValue14 = var8 ^ 110485305483534L;

      final boolean var10005Arg2__ = false;
      java.lang.Long var10005Arg1__ = new Long(xorValue14);

      return this.addSub(fraction, var10005Arg1__, var10005Arg2__);
   }

   private Fraction addSub(Fraction fraction, long var2, boolean var4) {
      long var9 = var2;

      var9 = a ^ var9;
      long xorValue15 = var9 ^ 31666643749871L;
      long xorValue16 = var9 ^ 132357968618895L;
      long xorValue17 = var9 ^ 87260025729221L;
      long xorValue18 = var9 ^ 86407259351203L;
      long xorValue19 = var9 ^ 31025628252180L;
      long xorValue20 = var9 ^ 129689407756574L;
      AbstractCheck[] abstractCheckArray = Range.getRangeControlState();
      if (fraction == null) {
         throw new IllegalArgumentException("The fraction must not be null");
      }

      int var10000 = this.numerator;
      if (var9 > 0L) {
         if (this.numerator == 0) {
            Fraction fraction3;
            if (var4) {
               fraction3 = fraction;
            } else {
               fraction3 = fraction.negate(xorValue17);
            }

            return fraction3;
         }

         var10000 = fraction.numerator;
      }

      if (var10000 == 0) {
         return this;
      }

      var10000 = this.denominator;
      int denominator4 = fraction.denominator;
      Object[] objectArray = new Object[]{null, null, new Long(xorValue19)};
      objectArray[1] = new Integer(denominator4);
      objectArray[0] = new Integer(var10000);
      Object[] objectArray2 = objectArray;
      int var26 = greatestCommonDivisor((Integer)objectArray2[0], (Integer)objectArray2[1], (Long)objectArray2[2]);
      { if (var26 == 1) {
            var10000 = this.numerator;
            objectArray = new Object[]{null, null, new Integer(fraction.denominator)};
            objectArray[1] = new Long(xorValue18);
            objectArray[0] = new Integer(var10000);
            Object[] objectArray3 = objectArray;
            int var43 = mulAndCheck((Integer)objectArray3[0], (Long)objectArray3[1], (Integer)objectArray3[2]);
            var10000 = fraction.numerator;
            objectArray = new Object[]{null, null, new Integer(this.denominator)};
            objectArray[1] = new Long(xorValue18);
            objectArray[0] = new Integer(var10000);
            Object[] objectArray4 = objectArray;
            int var44 = mulAndCheck((Integer)objectArray4[0], (Long)objectArray4[1], (Integer)objectArray4[2]);

            int var53;
            if (var4) {
               java.lang.Integer var10006Arg1 = new Integer(var44);
               java.lang.Integer var10006Arg0 = new Integer(var43);

               var53 = addAndCheck(var10006Arg0, var10006Arg1, xorValue16);
            } else {
               java.lang.Integer var60Arg1 = new Integer(var43);
               java.lang.Long var60Arg0 = new Long(xorValue20);

               var53 = subAndCheck(var60Arg0, var60Arg1, var44);
            }

            int denominator6 = fraction.denominator;

            java.lang.Integer var61Arg1 = new Integer(denominator6);
            java.lang.Integer var61Arg0 = new Integer(this.denominator);

            Fraction fraction4 = new Fraction(var53, mulPosAndCheck(var61Arg0, var61Arg1, xorValue15));
            return fraction4;
         }
         {
            BigInteger bigInteger;
            {
               BigInteger bigInteger2 = BigInteger.valueOf(this.numerator).multiply(BigInteger.valueOf(fraction.denominator / var26));
               BigInteger bigInteger3 = BigInteger.valueOf(fraction.numerator).multiply(BigInteger.valueOf(this.denominator / var26));
               bigInteger = var4 ? bigInteger2.add(bigInteger3) : bigInteger2.subtract(bigInteger3);
               int var30 = bigInteger.mod(BigInteger.valueOf(var26)).intValue();
               Object[] objectArray5 = abstractCheckArray;
               if (var9 >= 0L) {
                  if (var30 == 0) {
                     var10000 = var26;
                  } else {
                     objectArray = new Object[]{null, null, new Long(xorValue19)};
                     objectArray5 = objectArray;
                     objectArray[1] = new Integer(var26);
                     objectArray5[0] = new Integer(var30);
                     Object[] objectArray6 = objectArray5;
                     var10000 = greatestCommonDivisor((Integer)objectArray6[0], (Integer)objectArray6[1], (Long)objectArray6[2]);
                  }
               } else {
                  objectArray5[0] = new Integer(var30);
                  Object[] objectArray6 = objectArray5;
                  var10000 = greatestCommonDivisor((Integer)objectArray6[0], (Integer)objectArray6[1], (Long)objectArray6[2]);
               }
            }

            int var31 = var10000;
            BigInteger bigInteger4 = bigInteger.divide(BigInteger.valueOf(var31));
            if (bigInteger4.bitLength() > 31) {
               throw new ArithmeticException("overflow: numerator too large after multiply");
            }

            int var10002 = bigInteger4.intValue();
            int var10003 = this.denominator / var26;
            int var56 = fraction.denominator / var31;

            java.lang.Integer var10007Arg1_ = new Integer(var56);
            java.lang.Integer var10007Arg0_ = new Integer(var10003);

            return new Fraction(var10002, mulPosAndCheck(var10007Arg0_, var10007Arg1_, xorValue15));
         } }
   }

   public Fraction multiplyBy(Fraction fraction, long var2) {
      long var8 = var2;
      var8 = a ^ var8;
      long xorValue21 = var8 ^ 7952929705423L;
      long xorValue22 = var8 ^ 93875527904899L;
      long xorValue23 = var8 ^ 8525225692724L;
      long xorValue24 = var8 ^ 1504395312933L;
      Range.getRangeControlState();
      if (fraction == null) {
         throw new IllegalArgumentException("The fraction must not be null");
      }
      if (this.numerator != 0 && fraction.numerator != 0) {
         int var10000 = this.numerator;
         int var10001 = fraction.denominator;

         java.lang.Long var10004Slot2_ = new Long(xorValue23);
         java.lang.Integer var10004Slot1_ = new Integer(var10001);
         java.lang.Integer var10004Slot0_ = new Integer(var10000);

         int var20 = greatestCommonDivisor(var10004Slot0_, var10004Slot1_, var10004Slot2_);
         var10000 = fraction.numerator;
         var10001 = this.denominator;

         java.lang.Long var10004Slot2___ = new Long(xorValue23);
         java.lang.Integer var10004Slot1___ = new Integer(var10001);
         java.lang.Integer var10004Slot0___ = new Integer(var10000);

         int var21 = greatestCommonDivisor(var10004Slot0___, var10004Slot1___, var10004Slot2___);
         var10000 = this.numerator / var20;

         java.lang.Integer var10004Slot2____ = new Integer(fraction.numerator / var21);
         java.lang.Long var10004Slot1____ = new Long(xorValue22);
         java.lang.Integer var10004Slot0____ = new Integer(var10000);

         var10000 = mulAndCheck(var10004Slot0____, var10004Slot1____, var10004Slot2____);
         var10001 = this.denominator / var21;
         int var10002 = fraction.denominator / var20;

         java.lang.Integer var10005Arg1___ = new Integer(var10002);
         java.lang.Integer var10005Arg0___ = new Integer(var10001);

         java.lang.Integer var10004Slot2_____ = new Integer(mulPosAndCheck(var10005Arg0___, var10005Arg1___, xorValue21));
         java.lang.Long var10004Slot1_____ = new Long(xorValue24);
         java.lang.Integer var10004Slot0_____ = new Integer(var10000);

         return getReducedFraction(var10004Slot0_____, var10004Slot1_____, var10004Slot2_____);
      }

      return ZERO;
   }

   public Fraction divideBy(Fraction fraction, long var2) {
      long var9 = var2;
      var9 = a ^ var9;
      long xorValue25 = var9 ^ 87060733372876L;
      long xorValue26 = var9 ^ 126904830469322L;
      Range.getRangeControlState();
      if (fraction == null) {
         throw new IllegalArgumentException("The fraction must not be null");
      }

      if (fraction.numerator == 0) {
         throw new ArithmeticException("The fraction to divide by must not be zero");
      }

      return this.multiplyBy(fraction.invert(xorValue26), xorValue25);
   }

   public boolean equals(Object var1) {
      Range.getRangeControlState();
      if (var1 == this) {
         return true;
      }

      if (!(var1 instanceof Fraction)) {
         return false;
      }

      Fraction fraction = (Fraction)var1;

      int numerator2 = this.getNumerator();

      if (numerator2 == fraction.getNumerator()) {
         numerator2 = this.getDenominator();

         if (numerator2 == fraction.getDenominator()) {
            return true;
         }
      }

      return false;
   }

   public int hashCode() {
      Range.getRangeControlState();
      if (this.hashCode == 0) {
         int var10001 = 37 * (629 + this.getNumerator());

         this.hashCode = var10001 + this.getDenominator();
      }

      return this.hashCode;
   }

   public int compareTo(Object var1) {
      Range.getRangeControlState();
      Fraction fraction = (Fraction)var1;
      if (this == fraction || this.numerator == fraction.numerator && this.denominator == fraction.denominator) {
         return 0;
      }

      long var6 = (long)this.numerator * fraction.denominator;
      long var8 = (long)fraction.numerator * this.denominator;
      if (var6 == var8) {
         return 0;
      }

      return var6 < var8 ? -1 : 1;
   }

   public String toString() {
      long xorValue27 = a ^ 95733419438574L;
      long xorValue28 = xorValue27 ^ 104821768088190L;
      long xorValue29 = xorValue27 ^ 47116795706965L;
      Range.getRangeControlState();
      if (this.toString == null) {
         StrBuilder strBuilder = new StrBuilder(32);

         java.lang.Integer var10005Slot1 = new Integer(this.getNumerator());
         java.lang.Long var10005Slot0 = new Long(xorValue29);

         strBuilder = strBuilder.method_e90d8bbded4e(var10005Slot0, var10005Slot1);

         java.lang.Long var10005Slot1__ = new Long(xorValue28);
         java.lang.Integer var10005Slot0__ = new Integer(47);

         strBuilder = strBuilder.method_c030eca8aad1(var10005Slot0__, var10005Slot1__);

         java.lang.Integer var10005Slot1___ = new Integer(this.getDenominator());
         java.lang.Long var10005Slot0___ = new Long(xorValue29);

         this.toString = strBuilder.method_e90d8bbded4e(var10005Slot0___, var10005Slot1___).toString();
      }

      return this.toString;
   }

   public String toProperString(long var1) {
      long var7 = var1;
      var7 = a ^ var7;
      long xorValue30 = var7 ^ 118124297432571L;
      long xorValue31 = var7 ^ 33953718680016L;
      Range.getRangeControlState();
      if (this.toProperString == null) {
         if (this.numerator == 0) {
            this.toProperString = "0";
         } else if (this.numerator == this.denominator) {
            this.toProperString = "1";
         } else if (this.numerator == -1 * this.denominator) {
            this.toProperString = "-1";
         } else if ((this.numerator > 0 ? -this.numerator : this.numerator) < -this.denominator) {
            int properNumerator = this.getProperNumerator();
            if (properNumerator == 0) {
               this.toProperString = Integer.toString(this.getProperWhole());
            } else {
               StrBuilder strBuilder = new StrBuilder(32);

               java.lang.Integer var10005Slot1_ = new Integer(this.getProperWhole());
               java.lang.Long var10005Slot0_ = new Long(xorValue31);

               strBuilder = strBuilder.method_e90d8bbded4e(var10005Slot0_, var10005Slot1_);

               java.lang.Long var10005Slot1____ = new Long(xorValue30);
               java.lang.Integer var10005Slot0____ = new Integer(32);

               strBuilder = strBuilder.method_c030eca8aad1(var10005Slot0____, var10005Slot1____);

               java.lang.Integer var10005Slot1_____ = new Integer(properNumerator);
               java.lang.Long var10005Slot0_____ = new Long(xorValue31);

               strBuilder = strBuilder.method_e90d8bbded4e(var10005Slot0_____, var10005Slot1_____);

               java.lang.Long var10005Slot1______ = new Long(xorValue30);
               java.lang.Integer var10005Slot0______ = new Integer(47);

               strBuilder = strBuilder.method_c030eca8aad1(var10005Slot0______, var10005Slot1______);

               java.lang.Integer var10005Slot1_______ = new Integer(this.getDenominator());
               java.lang.Long var10005Slot0_______ = new Long(xorValue31);

               this.toProperString = strBuilder.method_e90d8bbded4e(var10005Slot0_______, var10005Slot1_______).toString();
            }
         } else {
            StrBuilder strBuilder2 = new StrBuilder(32);

            java.lang.Integer var41Slot1 = new Integer(this.getNumerator());
            java.lang.Long var41Slot0 = new Long(xorValue31);

            strBuilder2 = strBuilder2.method_e90d8bbded4e(var41Slot0, var41Slot1);

            java.lang.Long var41Slot1_ = new Long(xorValue30);
            java.lang.Integer var41Slot0_ = new Integer(47);

            strBuilder2 = strBuilder2.method_c030eca8aad1(var41Slot0_, var41Slot1_);

            java.lang.Integer var41Slot1__ = new Integer(this.getDenominator());
            java.lang.Long var41Slot0__ = new Long(xorValue31);

            this.toProperString = strBuilder2.method_e90d8bbded4e(var41Slot0__, var41Slot1__).toString();
         }
      }

      return this.toProperString;
   }

   private static ArithmeticException a(ArithmeticException arithmeticException) {
      return arithmeticException;
   }
}
