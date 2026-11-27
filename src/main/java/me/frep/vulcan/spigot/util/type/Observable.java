package me.frep.vulcan.spigot.util.type;
import me.frep.vulcan.spigot.ValueChangeObserver;

import java.util.HashSet;
import java.util.Set;

public final class Observable {
   private final Set<ValueChangeObserver> observers = new HashSet<>();
   private Object value;

   public Observable(Object value2) {
      this.value = value2;
   }

   public Object get() {
      return this.value;
   }

   public void set(Object var1) {
      Object value3 = var1;
      Object value4 = this.value;
      this.value = value3;
      this.observers.forEach(((java.util.function.Consumer<me.frep.vulcan.spigot.ValueChangeObserver>) (var2 -> var2.handle(new Object[]{value4, value3}))));
   }

   public ValueChangeObserver observe(ValueChangeObserver valueChangeObserver) {
      
      this.observers.add(valueChangeObserver);
      return valueChangeObserver;
   }

   public void unobserve(ValueChangeObserver valueChangeObserver2) {
      
      this.observers.remove(valueChangeObserver2);
   }
}
