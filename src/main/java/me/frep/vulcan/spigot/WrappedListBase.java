package me.frep.vulcan.spigot;

import java.util.List;

public abstract class WrappedListBase implements List {
   protected final List Vulcan_V;

   public WrappedListBase(List list) {
      this.Vulcan_V = list;
   }

   public List getBase() {
      return this.Vulcan_V;
   }
}
