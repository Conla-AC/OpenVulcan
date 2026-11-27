package me.frep.vulcan.spigot;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

public abstract class IterationAwareList extends WrappedListBase {
   public IterationAwareList(List list) {
      super(list);
   }

   public abstract void method_2e9495423dc4(Object[] objectArray);

   @Override
   public int size() {
      return this.Vulcan_V.size();
   }

   @Override
   public boolean isEmpty() {
      return this.Vulcan_V.isEmpty();
   }

   @Override
   public boolean contains(Object var1) {
      return this.Vulcan_V.contains(var1);
   }

   @Override
   public Iterator iterator() {
      this.method_2e9495423dc4(new Object[0]);
      return this.listIterator();
   }

   @Override
   public Object[] toArray() {
      return this.Vulcan_V.toArray();
   }

   @Override
   public boolean add(Object var1) {
      return this.Vulcan_V.add(var1);
   }

   @Override
   public boolean remove(Object var1) {
      return this.Vulcan_V.remove(var1);
   }

   @Override
   public boolean addAll(Collection collection) {
      return this.Vulcan_V.addAll(collection);
   }

   @Override
   public boolean addAll(int var1, Collection collection2) {
      return this.Vulcan_V.addAll(var1, collection2);
   }

   @Override
   public void clear() {
      this.Vulcan_V.clear();
   }

   @Override
   public Object get(int var1) {
      return this.Vulcan_V.get(var1);
   }

   @Override
   public Object set(int var1, Object var2) {
      return this.Vulcan_V.set(var1, var2);
   }

   @Override
   public void add(int var1, Object var2) {
      this.Vulcan_V.add(var1, var2);
   }

   @Override
   public Object remove(int var1) {
      return this.Vulcan_V.remove(var1);
   }

   @Override
   public int indexOf(Object var1) {
      return this.Vulcan_V.indexOf(var1);
   }

   @Override
   public int lastIndexOf(Object var1) {
      return this.Vulcan_V.lastIndexOf(var1);
   }

   @Override
   public ListIterator listIterator() {
      return this.Vulcan_V.listIterator();
   }

   @Override
   public ListIterator listIterator(int var1) {
      return this.Vulcan_V.listIterator(var1);
   }

   @Override
   public List subList(int var1, int var2) {
      return this.Vulcan_V.subList(var1, var2);
   }

   @Override
   public boolean retainAll(Collection collection3) {
      return this.Vulcan_V.retainAll(collection3);
   }

   @Override
   public boolean removeAll(Collection collection4) {
      return this.Vulcan_V.removeAll(collection4);
   }

   @Override
   public boolean containsAll(Collection collection5) {
      return this.Vulcan_V.containsAll(collection5);
   }

   @Override
   public Object[] toArray(Object[] objectArray2) {
      return this.Vulcan_V.toArray(objectArray2);
   }
}
