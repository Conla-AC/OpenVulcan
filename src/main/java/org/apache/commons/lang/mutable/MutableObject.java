package org.apache.commons.lang.mutable;

import java.io.Serializable;

public class MutableObject implements Mutable, Serializable {
   private static final long serialVersionUID = 86241875189L;
   private Object value;
   private static final long a = 101770785320009L;
   private static final String b = "null";

   public MutableObject() {
   }

   public MutableObject(Object value2) {
      this.value = value2;
   }

   public Object getValue(long var1) {
      return this.value;
   }

   public void setValue(Object value3) {
      
      this.value = value3;
   }

   public boolean equals(Object var1) {
      if (!(var1 instanceof MutableObject)) {
         return false;
      }

      Object value4 = ((MutableObject)var1).value;
      return this.value == value4 || this.value != null && this.value.equals(value4);
   }

   public int hashCode() {
      return this.value == null ? 0 : this.value.hashCode();
   }

   public String toString() {
      return this.value == null ? "null" : this.value.toString();
   }

   private static RuntimeException a(RuntimeException runtimeException) {
      return runtimeException;
   }
}
