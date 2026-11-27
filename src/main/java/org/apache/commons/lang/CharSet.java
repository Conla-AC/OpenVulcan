package org.apache.commons.lang;

import java.io.Serializable;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import me.frep.vulcan.spigot.PermutedKeyState;

public class CharSet implements Serializable {
   private static final long serialVersionUID = 5947847346149275958L;
   public static final CharSet EMPTY;
   public static final CharSet ASCII_ALPHA;
   public static final CharSet ASCII_ALPHA_LOWER;
   public static final CharSet ASCII_ALPHA_UPPER;
   public static final CharSet ASCII_NUMERIC;
   protected static final Map COMMON;
   private final Set set;
   private static final long a = PermutedKeyState.createTransform(-2209725506866454617L, 850670678600821799L, null).advanceAndExtract(235383492900713L);

   public static CharSet getInstance(String var0, long var1) {
      long var6 = var1;
      var6 = a ^ var6;

      Object var10 = COMMON.get(var0);
      return var10 != null ? (CharSet)var10 : new CharSet(var0);
   }

   public static CharSet method_8a5310e52f30(String[] stringArray, long var1) {
      long var7 = var1;
      var7 = a ^ var7;
      return stringArray == null ? null : new CharSet(stringArray);
   }

   protected CharSet(String var1) {
      super();

      long xorValue = (a ^ 98080757299459L) ^ 18561577063012L;

      this.set = Collections.synchronizedSet(new HashSet());

      this.add(xorValue, var1);
   }

   protected CharSet(String[] stringArray2) {
      super();

      long xorValue2 = (a ^ 3880496293196L) ^ 81720327917099L;

      this.set = Collections.synchronizedSet(new HashSet());
      int length2 = stringArray2.length;

      for (int var8 = 0; var8 < length2; var8++) {
         this.add(xorValue2, stringArray2[var8]);
      }
   }

   protected void add(long var1, String var3) {
      long var9 = var1;

      var9 = a ^ var9;
      { if (var3 == null) { return; }
         {
            int var11 = var3.length();
            int var12 = 0;

            while (var12 < var11) {
               {
                  int var13 = var11 - var12;
                  int var10000 = var13;
                  byte var10001 = 4;
                  if (var9 >= 0L) {
                     if (var13 >= 4) {
                        var10000 = var3.charAt(var12);
                        var10001 = 94;
                        if (!(var9 <= 0L)) {
                           if (var10000 == 94) {
                              var10000 = var3.charAt(var12 + 2);
                              var10001 = 45;

                              if (var10000 == 45) {
                                 char var24 = var3.charAt(var12 + 1);
                                 java.lang.Integer var10004Arg0 = null;
                                 final int var10004Arg1 = (int)var3.charAt(var12 + 3);
                                 var10004Arg0 = new Integer(var24);

                                 this.set.add(CharRange.isNotIn(var10004Arg0, var10004Arg1));
                                 var12 += 4;

                                 continue;
                              }
                           }
                           var10000 = var13;
                           var10001 = 3;
                        }
                     } else {
                        var10000 = var13;
                        var10001 = 3;
                     }
                  }

                  {
                     if (var9 >= 0L) {
                        if (var10000 >= var10001) {
                           var10000 = var3.charAt(var12 + 1);
                           var10001 = 45;

                           if (var10000 == 45) {
                              char var25 = var3.charAt(var12);
                              java.lang.Integer var26Arg0 = null;
                              final int var26Arg1 = (int)var3.charAt(var12 + 2);
                              var26Arg0 = new Integer(var25);

                              this.set.add(CharRange.isIn(var26Arg0, var26Arg1));
                              var12 += 3;

                              continue;
                           }
                        }

                        var10000 = var13;

                        var10001 = 2;
                     }
                     if (var10000 >= var10001) {
                        char var21 = var3.charAt(var12);
                        if (!(var9 < 0L)) {
                           if (var21 == '^') {
                              final int var16Arg0 = (int)var3.charAt(var12 + 1);
                              this.set.add(CharRange.isNot(var16Arg0));
                              var12 += 2;

                              continue;
                           }
                           final int var17Arg0 = (int)var3.charAt(var12);
                           this.set.add(CharRange.is(var17Arg0));
                        }
                     } else {
                        final int var17Arg0 = (int)var3.charAt(var12);
                        this.set.add(CharRange.is(var17Arg0));
                     }
                  }

                  var12++;
               }

               if (var9 < 0L) {
                  break;
               }
            }
         } }
   }

   public CharRange[] getCharRanges() {
      return ((org.apache.commons.lang.CharRange[]) this.set.toArray(new CharRange[this.set.size()]));
   }

   public boolean contains(long var1, int var3) {
      long var8 = var1;

      var8 = a ^ var8;
      long xorValue3 = var8 ^ 137279146678291L;
      Iterator setIterator = this.set.iterator();

      while (setIterator.hasNext()) {
         CharRange charRange = (CharRange)setIterator.next();
         java.lang.Integer var10004Arg0_ = null;

         var10004Arg0_ = new Integer(var3);

         boolean var10000 = charRange.method_afaed3ece28f(var10004Arg0_, xorValue3);

         if (var10000) {
            return true;
         }
      }

      return false;
   }

   public boolean equals(Object var1) {
      if (var1 == this) {
         return true;
      }

      if (!(var1 instanceof CharSet)) {
         return false;
      }

      CharSet charSet = (CharSet)var1;
      return this.set.equals(charSet.set);
   }

   public int hashCode() {
      return 89 + this.set.hashCode();
   }

   public String toString() {
      return this.set.toString();
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static {
      // Strings verified from the original initializer; keep business initialization below.
      String[] decodedStrings = new String[]{"a-zA-Z", "A-Za-z", "a-z", "A-Z", "0-9", "A-Z", "a-zA-Z", "0-9", "a-z"};
      EMPTY = new CharSet((String)null);
      ASCII_ALPHA = new CharSet(decodedStrings[6]);
      ASCII_ALPHA_LOWER = new CharSet(decodedStrings[8]);
      ASCII_ALPHA_UPPER = new CharSet(decodedStrings[5]);
      ASCII_NUMERIC = new CharSet(decodedStrings[7]);
      COMMON = Collections.synchronizedMap(new HashMap());
      COMMON.put(null, EMPTY);
      COMMON.put("", EMPTY);
      COMMON.put(decodedStrings[0], ASCII_ALPHA);
      COMMON.put(decodedStrings[1], ASCII_ALPHA);
      COMMON.put(decodedStrings[2], ASCII_ALPHA_LOWER);
      COMMON.put(decodedStrings[3], ASCII_ALPHA_UPPER);
      COMMON.put(decodedStrings[4], ASCII_NUMERIC);
   }

   private static RuntimeException a(RuntimeException runtimeException) {
      return runtimeException;
   }
}
