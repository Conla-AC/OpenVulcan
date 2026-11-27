package org.apache.commons.lang;

class IntHashMap$Entry {
   final int hash;
   final int key;
   Object value;
   IntHashMap$Entry next;

   protected IntHashMap$Entry(int hash2, int key2, Object value2, IntHashMap$Entry next2) {
      this.hash = hash2;
      this.key = key2;
      this.value = value2;
      this.next = next2;
   }
}
