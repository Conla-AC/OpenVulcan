package org.apache.commons.lang;

import java.util.Iterator;
import java.util.NoSuchElementException;
import me.frep.vulcan.spigot.PermutedKeyState;

class CharRange$CharacterIterator implements Iterator {
   private char current;
   private final CharRange range;
   private boolean hasNext;
   private static final long a = PermutedKeyState.createTransform(972325779907304911L, -2404518882566098352L, null).advanceAndExtract(53596722808689L);

   private CharRange$CharacterIterator(CharRange charRange) {
      super();

      this.range = charRange;
      this.hasNext = true;

      if (CharRange.method_c48c64640bed(this.range)) {
         if (CharRange.method_c504bce8a24d(this.range) == 0) {
            if (CharRange.method_25e0ea2dbd6c(this.range) == '\uffff') {
               this.hasNext = false;
            } else {
               this.current = (char)(CharRange.method_25e0ea2dbd6c(this.range) + 1);
            }
         } else {
            this.current = 0;
         }
      } else {
         this.current = CharRange.method_c504bce8a24d(this.range);
      }
   }

   private void prepareNext(long var1) {
      long var7 = var1;
      var7 = a ^ var7;

      if (CharRange.method_c48c64640bed(this.range)) {
         if (this.current == '\uffff') {
            this.hasNext = false;
         } else {
            int var10000 = this.current + 1;

            if (var10000 == CharRange.method_c504bce8a24d(this.range)) {
               if (CharRange.method_25e0ea2dbd6c(this.range) == '\uffff') {
                  this.hasNext = false;
               } else {
                  this.current = (char)(CharRange.method_25e0ea2dbd6c(this.range) + 1);
               }
            } else {
               this.current++;
            }
         }
      } else {
         char current2 = this.current;

         if (current2 < CharRange.method_25e0ea2dbd6c(this.range)) {
            this.current++;
         } else {
            this.hasNext = false;
         }
      }
   }

   public boolean hasNext() {
      return this.hasNext;
   }

   public Object next() {
      long xorValue = (a ^ 71548984918858L) ^ 66286726608817L;
      if (!this.hasNext) {
         throw new NoSuchElementException();
      }

      char current3 = this.current;

      this.prepareNext(xorValue);
      return new Character(current3);
   }

   public void remove() {
      throw new UnsupportedOperationException();
   }

   CharRange$CharacterIterator(CharRange charRange, CharRange$1 charRange$1) {
      this(charRange);
   }

   private static NoSuchElementException a(NoSuchElementException noSuchElementException) {
      return noSuchElementException;
   }
}
