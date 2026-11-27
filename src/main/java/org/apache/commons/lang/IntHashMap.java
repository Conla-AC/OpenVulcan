package org.apache.commons.lang;

class IntHashMap {
   private transient IntHashMap$Entry[] table;
   private transient int count;
   private int threshold;
   private final float loadFactor;
   private static final long a = 116233327196544L;

   public IntHashMap() {
      this(20, 0.75F);
   }

   public IntHashMap(int var1) {
      this(var1, 0.75F);
   }

   public IntHashMap(int var1, float loadFactor2) {
      if (var1 < 0) {
         StringBuffer stringBuffer = new StringBuffer();

         throw new IllegalArgumentException(stringBuffer.append("Illegal Capacity: ").append(var1).toString());
      }

      if (loadFactor2 <= 0.0F) {
         throw new IllegalArgumentException("Illegal Load: " + loadFactor2);
      }

      if (var1 == 0) {
         var1 = 1;
      }

      this.loadFactor = loadFactor2;
      this.table = new IntHashMap$Entry[var1];
      this.threshold = (int)(var1 * loadFactor2);
   }

   public int size() {
      return this.count;
   }

   public boolean isEmpty(long var1) {
      return this.count == 0;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   public boolean contains(long var1, Object var3) {
      long var8 = var1;

      var8 = a ^ var8;
      byte var11 = 102;
      if (var3 == null) {
         throw new NullPointerException();
      }

      IntHashMap$Entry[] table2 = this.table;
      int length2 = table2.length;

      while (true) {
         if (length2-- <= 0 && var8 > 0L) {
            return false;
         }
         IntHashMap$Entry intHashMap$Entry = table2[length2];

         while (true) {
            boolean advanceEntryIteration = false;

            byte var16;
            if (intHashMap$Entry != null) {
               if (var8 >= 0L) {
                  var16 = (byte)(intHashMap$Entry.value.equals(var3) ? 1 : 0);
                  if (var8 > 0L) {
                     if (var16 != 0) {
                        return true;
                     }

                     intHashMap$Entry = intHashMap$Entry.next;

                     continue;
                  }
               } else {
                  continue;
               }
            } else {
               var16 = var11;
            }

            while (var8 < 0L) {
               if (var16 != 0) { advanceEntryIteration = true; break; }

               var16 = var11;
            }
            if (advanceEntryIteration) { continue; }

            if (var16 != 0) {
               break;
            }

            if (var8 > 0L) {
               return false;
            }

            intHashMap$Entry = table2[length2];
         }
      }
   }

   public boolean containsValue(Object var1, long var2) {
      long var8 = var2;
      var8 = a ^ var8;
      long xorValue = var8 ^ 78931934005315L;

      return this.contains(xorValue, var1);
   }

   public boolean containsKey(long var1, int var3) {
      long var9 = var1;

      var9 = a ^ var9;

      IntHashMap$Entry[] table3 = this.table;

      int var14 = (var3 & 2147483647) % table3.length;
      IntHashMap$Entry intHashMap$Entry2 = table3[var14];

      while (intHashMap$Entry2 != null || var9 <= 0L) {
         if (var9 >= 0L) {
            if (intHashMap$Entry2.hash == var3) {
               return true;
            }

            intHashMap$Entry2 = intHashMap$Entry2.next;
         }
      }

      return false;
   }

   public Object get(int var1, long var2) {
      long var8 = var2;
      var8 = a ^ var8;

      IntHashMap$Entry[] table4 = this.table;

      int var14 = (var1 & 2147483647) % table4.length;
      IntHashMap$Entry intHashMap$Entry3 = table4[var14];

      while (intHashMap$Entry3 != null || var8 <= 0L) {
         if (var8 > 0L) {
            if (intHashMap$Entry3.hash == var1) {
               return intHashMap$Entry3.value;
            }

            intHashMap$Entry3 = intHashMap$Entry3.next;
         }
      }

      return null;
   }

   protected void rehash(int var1, int var2) {
      int length3 = this.table.length;
      IntHashMap$Entry[] table5 = this.table;
      int var14 = length3 * 2 + 1;

      IntHashMap$Entry[] table6 = new IntHashMap$Entry[var14];
      this.threshold = (int)(var14 * this.loadFactor);
      this.table = table6;
      int var16 = length3;

      while (var16-- > 0 || var1 <= 0) {
         IntHashMap$Entry intHashMap$Entry4 = table5[var16];

         while (intHashMap$Entry4 != null) {
            IntHashMap$Entry intHashMap$Entry5 = intHashMap$Entry4;
            intHashMap$Entry4 = intHashMap$Entry4.next;
            int var19 = (intHashMap$Entry5.hash & 2147483647) % var14;
            intHashMap$Entry5.next = table6[var19];
            table6[var19] = intHashMap$Entry5;
            if (var2 > 0) {
               break;
            }
         }
      }
   }

   public Object put(long var1, int var3, Object value2) {
      long var10 = var1;

      var10 = a ^ var10;
      long xorValue2 = var10 ^ 77461321712919L;
      int var13 = (int)((var10 ^ 77461321712919L) >>> 32);
      int var14 = (int)(xorValue2 << 32 >>> 32);
      IntHashMap$Entry[] table7 = this.table;

      byte var15 = 0;
      int var18 = (var3 & 2147483647) % table7.length;
      IntHashMap$Entry intHashMap$Entry6 = table7[var18];

      while (intHashMap$Entry6 != null) {
         if (var10 > 0L) {
            if (intHashMap$Entry6.hash == var3) {
               Object value3 = intHashMap$Entry6.value;
               intHashMap$Entry6.value = value2;
               return value3;
            }

            intHashMap$Entry6 = intHashMap$Entry6.next;
         }
      }

      int count2 = var15;
      if (var10 > 0L && var10 > 0L) {
         if (this.count >= this.threshold) {
            java.lang.Integer var10004Arg0 = null;

            var10004Arg0 = new Integer(var13);

            this.rehash(var10004Arg0, var14);
            table7 = this.table;
            var18 = (var3 & 2147483647) % table7.length;
         }

         intHashMap$Entry6 = new IntHashMap$Entry(var3, var3, value2, table7[var18]);
         table7[var18] = intHashMap$Entry6;

         count2 = this.count + 1;
      }

      this.count = count2;
      return null;
   }

   public Object remove(long var1, int var3) {
      long var9 = var1;

      var9 = a ^ var9;
      IntHashMap$Entry[] table8 = this.table;

      int var14 = (var3 & 2147483647) % table8.length;
      IntHashMap$Entry intHashMap$Entry7 = table8[var14];

      IntHashMap$Entry intHashMap$Entry8 = null;

      while (intHashMap$Entry7 != null || var9 <= 0L) {
         if (var9 >= 0L) {
            if (intHashMap$Entry7.hash == var3) {
               IntHashMap$Entry intHashMap$Entry9 = intHashMap$Entry8;
               if (var9 > 0L) {
                  if (intHashMap$Entry8 == null) {
                     table8[var14] = intHashMap$Entry7.next;
                  } else {
                     intHashMap$Entry9 = intHashMap$Entry8;
                     intHashMap$Entry9.next = intHashMap$Entry7.next;
                  }
                  this.count--;
               } else {
                  intHashMap$Entry9.next = intHashMap$Entry7.next;
               }

               Object value4 = intHashMap$Entry7.value;
               intHashMap$Entry7.value = null;
               return value4;
            }

            intHashMap$Entry8 = intHashMap$Entry7;
            intHashMap$Entry7 = intHashMap$Entry7.next;
         }
      }

      return null;
   }

   public synchronized void clear(long var1) {
      long var7 = var1;
      var7 = a ^ var7;
      IntHashMap$Entry[] table9 = this.table;

      int length4 = table9.length;

      while (--length4 >= 0) {
         table9[length4] = null;
      }

      this.count = 0;
   }

   private static IllegalArgumentException a(IllegalArgumentException illegalArgumentException) {
      return illegalArgumentException;
   }
}
