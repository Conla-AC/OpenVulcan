package org.apache.commons.lang.time;

import java.util.Calendar;
import java.util.Iterator;
import java.util.NoSuchElementException;
import me.frep.vulcan.spigot.PermutedKeyState;

class DateUtils$DateIterator implements Iterator {
   private final Calendar endFinal;
   private final Calendar spot;
   private static final long a = PermutedKeyState.createTransform(4384666921779869064L, 8740219823356661681L, null).advanceAndExtract(182102206832473L);

   DateUtils$DateIterator(Calendar spot2, Calendar endFinal2) {
      this.endFinal = endFinal2;
      this.spot = spot2;
      this.spot.add(5, -1);
   }

   public boolean hasNext() {
      return this.spot.before(this.endFinal);
   }

   public Object next() {
      if (this.spot.equals(this.endFinal)) {
         throw new NoSuchElementException();
      }

      this.spot.add(5, 1);
      return this.spot.clone();
   }

   public void remove() {
      throw new UnsupportedOperationException();
   }

   private static NoSuchElementException a(NoSuchElementException noSuchElementException) {
      return noSuchElementException;
   }
}
